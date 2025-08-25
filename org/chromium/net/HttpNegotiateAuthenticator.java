package org.chromium.net;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.util.Log;
import java.io.IOException;
import m3.g;
import org.chromium.base.ThreadUtils;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class HttpNegotiateAuthenticator {
    class GetAccountsCallback implements AccountManagerCallback {
        private final RequestData mRequestData;

        public GetAccountsCallback(RequestData httpNegotiateAuthenticator$RequestData0) {
            this.mRequestData = httpNegotiateAuthenticator$RequestData0;
        }

        @Override  // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture accountManagerFuture0) {
            Account[] arr_account;
            try {
                arr_account = (Account[])accountManagerFuture0.getResult();
            }
            catch(OperationCanceledException | AuthenticatorException | IOException operationCanceledException0) {
                Log.w("cr_net_auth", "ERR_UNEXPECTED: Error while attempting to retrieve accounts.", operationCanceledException0);
                HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -9, null);
                return;
            }
            if(arr_account.length == 0) {
                Log.w("cr_net_auth", "ERR_MISSING_AUTH_CREDENTIALS: No account provided for the kerberos authentication. Please verify the configuration policies and that the CONTACTS runtime permission is granted. ");
                HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -341, null);
                return;
            }
            if(arr_account.length > 1) {
                g.g("net_auth", "ERR_MISSING_AUTH_CREDENTIALS: Found %d accounts eligible for the kerberos authentication. Please fix the configuration by providing a single account.", ((int)arr_account.length));
                HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -341, null);
                return;
            }
            if(HttpNegotiateAuthenticator.this.lacksPermission(h.g, "android.permission.USE_CREDENTIALS", true)) {
                Log.e("cr_net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: USE_CREDENTIALS permission not granted. Aborting authentication.");
                HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -343, null);
                return;
            }
            this.mRequestData.account = arr_account[0];
            this.mRequestData.accountManager.getAuthToken(arr_account[0], this.mRequestData.authTokenType, this.mRequestData.options, true, new GetTokenCallback(HttpNegotiateAuthenticator.this, this.mRequestData), new Handler(ThreadUtils.a().getLooper()));
        }
    }

    class GetTokenCallback implements AccountManagerCallback {
        private final RequestData mRequestData;

        public GetTokenCallback(RequestData httpNegotiateAuthenticator$RequestData0) {
            this.mRequestData = httpNegotiateAuthenticator$RequestData0;
        }

        @Override  // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture accountManagerFuture0) {
            Bundle bundle0;
            try {
                bundle0 = (Bundle)accountManagerFuture0.getResult();
            }
            catch(OperationCanceledException | AuthenticatorException | IOException operationCanceledException0) {
                Log.w("cr_net_auth", "ERR_UNEXPECTED: Error while attempting to obtain a token.", operationCanceledException0);
                HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -9, null);
                return;
            }
            if(bundle0.containsKey("intent")) {
                h.C(h.g, new BroadcastReceiver() {
                    @Override  // android.content.BroadcastReceiver
                    public void onReceive(Context context0, Intent intent0) {
                        h.g.unregisterReceiver(this);
                        AccountManager accountManager0 = GetTokenCallback.this.mRequestData.accountManager;
                        Account account0 = GetTokenCallback.this.mRequestData.account;
                        String s = GetTokenCallback.this.mRequestData.authTokenType;
                        Bundle bundle0 = GetTokenCallback.this.mRequestData.options;
                        RequestData httpNegotiateAuthenticator$RequestData0 = GetTokenCallback.this.mRequestData;
                        accountManager0.getAuthToken(account0, s, bundle0, true, new GetTokenCallback(HttpNegotiateAuthenticator.this, httpNegotiateAuthenticator$RequestData0), null);
                    }
                }, new IntentFilter("android.accounts.LOGIN_ACCOUNTS_CHANGED"));
                return;
            }
            HttpNegotiateAuthenticator.this.processResult(bundle0, this.mRequestData);
        }
    }

    interface Natives {
        void setResult(long arg1, HttpNegotiateAuthenticator arg2, int arg3, String arg4);
    }

    static class RequestData {
        public Account account;
        public AccountManager accountManager;
        public String authTokenType;
        public long nativeResultObject;
        public Bundle options;

    }

    static final boolean $assertionsDisabled = false;
    private static final String TAG = "net_auth";
    private final String mAccountType;
    private Bundle mSpnegoContext;

    public HttpNegotiateAuthenticator(String s) {
        this.mAccountType = s;
    }

    @CalledByNative
    public static HttpNegotiateAuthenticator create(String s) {
        return new HttpNegotiateAuthenticator(s);
    }

    @CalledByNative
    public void getNextAuthToken(long v, String s, String s1, boolean z) {
        Context context0 = h.g;
        RequestData httpNegotiateAuthenticator$RequestData0 = new RequestData();
        httpNegotiateAuthenticator$RequestData0.authTokenType = "SPNEGO:HOSTBASED:" + s;
        httpNegotiateAuthenticator$RequestData0.accountManager = AccountManager.get(context0);
        httpNegotiateAuthenticator$RequestData0.nativeResultObject = v;
        Bundle bundle0 = new Bundle();
        httpNegotiateAuthenticator$RequestData0.options = bundle0;
        if(s1 != null) {
            bundle0.putString("incomingAuthToken", s1);
        }
        Bundle bundle1 = this.mSpnegoContext;
        if(bundle1 != null) {
            httpNegotiateAuthenticator$RequestData0.options.putBundle("spnegoContext", bundle1);
        }
        httpNegotiateAuthenticator$RequestData0.options.putBoolean("canDelegate", z);
        this.requestTokenWithoutActivity(context0, httpNegotiateAuthenticator$RequestData0, new String[]{"SPNEGO"});
    }

    public boolean lacksPermission(Context context0, String s, boolean z) {
        return !z || Build.VERSION.SDK_INT < 23 ? context0.checkPermission(s, Process.myPid(), Process.myUid()) != 0 : false;
    }

    private void processResult(Bundle bundle0, RequestData httpNegotiateAuthenticator$RequestData0) {
        int v;
        this.mSpnegoContext = bundle0.getBundle("spnegoContext");
        switch(bundle0.getInt("spnegoResult", 1)) {
            case 0: {
                v = 0;
                break;
            }
            case 2: {
                v = -3;
                break;
            }
            case 3: {
                v = -342;
                break;
            }
            case 4: {
                v = -320;
                break;
            }
            case 5: {
                v = -338;
                break;
            }
            case 6: {
                v = -339;
                break;
            }
            case 7: {
                v = -341;
                break;
            }
            case 8: {
                v = -344;
                break;
            }
            case 9: {
                v = -329;
                break;
            }
            default: {
                v = -9;
            }
        }
        HttpNegotiateAuthenticatorJni.get().setResult(httpNegotiateAuthenticator$RequestData0.nativeResultObject, this, v, bundle0.getString("authtoken"));
    }

    private void requestTokenWithActivity(Context context0, Activity activity0, RequestData httpNegotiateAuthenticator$RequestData0, String[] arr_s) {
        String s = Build.VERSION.SDK_INT >= 23 ? "android.permission.MANAGE_ACCOUNTS" : "android.permission.GET_ACCOUNTS";
        if(this.lacksPermission(context0, s, Build.VERSION.SDK_INT < 23)) {
            g.a("net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: %s permission not granted. Aborting authentication", s);
            HttpNegotiateAuthenticatorJni.get().setResult(httpNegotiateAuthenticator$RequestData0.nativeResultObject, this, -343, null);
            return;
        }
        AccountManager accountManager0 = httpNegotiateAuthenticator$RequestData0.accountManager;
        String s1 = httpNegotiateAuthenticator$RequestData0.authTokenType;
        Bundle bundle0 = httpNegotiateAuthenticator$RequestData0.options;
        GetTokenCallback httpNegotiateAuthenticator$GetTokenCallback0 = new GetTokenCallback(this, httpNegotiateAuthenticator$RequestData0);
        Handler handler0 = new Handler(ThreadUtils.a().getLooper());
        accountManager0.getAuthTokenByFeatures(this.mAccountType, s1, arr_s, activity0, null, bundle0, httpNegotiateAuthenticator$GetTokenCallback0, handler0);
    }

    private void requestTokenWithoutActivity(Context context0, RequestData httpNegotiateAuthenticator$RequestData0, String[] arr_s) {
        if(this.lacksPermission(context0, "android.permission.GET_ACCOUNTS", true)) {
            Log.e("cr_net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: GET_ACCOUNTS permission not granted. Aborting authentication.");
            HttpNegotiateAuthenticatorJni.get().setResult(httpNegotiateAuthenticator$RequestData0.nativeResultObject, this, -343, null);
            return;
        }
        AccountManager accountManager0 = httpNegotiateAuthenticator$RequestData0.accountManager;
        GetAccountsCallback httpNegotiateAuthenticator$GetAccountsCallback0 = new GetAccountsCallback(this, httpNegotiateAuthenticator$RequestData0);
        Handler handler0 = new Handler(ThreadUtils.a().getLooper());
        accountManager0.getAccountsByTypeAndFeatures(this.mAccountType, arr_s, httpNegotiateAuthenticator$GetAccountsCallback0, handler0);
    }
}

