package org.chromium.net;

import android.util.Log;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import org.chromium.base.annotations.CalledByNative;

public class AndroidKeyStore {
    private static final String TAG = "AndroidKeyStore";

    @CalledByNative
    private static byte[] encryptWithPrivateKey(PrivateKey privateKey0, String s, byte[] arr_b) {
        Cipher cipher0;
        try {
            cipher0 = Cipher.getInstance(s);
        }
        catch(NoSuchAlgorithmException | NoSuchPaddingException noSuchAlgorithmException0) {
            Log.e("cr_AndroidKeyStore", "Cipher " + s + " not supported: " + noSuchAlgorithmException0);
            return null;
        }
        try {
            cipher0.init(1, privateKey0);
            return cipher0.doFinal(arr_b);
        }
        catch(Exception exception0) {
            Log.e("cr_AndroidKeyStore", "Exception while encrypting input with " + s + " and " + privateKey0.getAlgorithm() + " private key (" + privateKey0.getClass().getName() + "): " + exception0);
            return null;
        }
    }

    @CalledByNative
    private static String getPrivateKeyClassName(PrivateKey privateKey0) {
        return privateKey0.getClass().getName();
    }

    @CalledByNative
    private static boolean privateKeySupportsCipher(PrivateKey privateKey0, String s) {
        try {
            Cipher.getInstance(s).init(1, privateKey0);
            return true;
        }
        catch(NoSuchAlgorithmException exception0) {
            Log.e("cr_AndroidKeyStore", "Exception while checking support for " + s + ": " + exception0);
        }
        catch(NoSuchPaddingException | InvalidKeyException | Exception unused_ex) {
        }
        return false;
    }

    @CalledByNative
    private static boolean privateKeySupportsSignature(PrivateKey privateKey0, String s) {
        try {
            Signature.getInstance(s).initSign(privateKey0);
            return true;
        }
        catch(NoSuchAlgorithmException exception0) {
            Log.e("cr_AndroidKeyStore", "Exception while checking support for " + s + ": " + exception0);
        }
        catch(InvalidKeyException | Exception unused_ex) {
        }
        return false;
    }

    @CalledByNative
    private static byte[] signWithPrivateKey(PrivateKey privateKey0, String s, byte[] arr_b) {
        Signature signature0;
        try {
            signature0 = Signature.getInstance(s);
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
            Log.e("cr_AndroidKeyStore", "Signature algorithm " + s + " not supported: " + noSuchAlgorithmException0);
            return null;
        }
        try {
            signature0.initSign(privateKey0);
            signature0.update(arr_b);
            return signature0.sign();
        }
        catch(Exception exception0) {
            Log.e("cr_AndroidKeyStore", "Exception while signing message with " + s + " and " + privateKey0.getAlgorithm() + " private key (" + privateKey0.getClass().getName() + "): " + exception0);
            return null;
        }
    }
}

