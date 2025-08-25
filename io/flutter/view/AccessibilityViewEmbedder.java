package io.flutter.view;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent.PointerCoords;
import android.view.MotionEvent.PointerProperties;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.accessibility.AccessibilityRecord;
import g.a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

@a
class AccessibilityViewEmbedder {
    private static final String TAG = "AccessibilityBridge";
    private final Map embeddedViewToDisplayBounds;
    private final SparseArray flutterIdToOrigin;
    private int nextFlutterId;
    private final Map originToFlutterId;
    private final l reflectionAccessors;
    private final View rootAccessibilityView;

    public AccessibilityViewEmbedder(View view0, int v) {
        this.reflectionAccessors = new l();
        this.flutterIdToOrigin = new SparseArray();
        this.rootAccessibilityView = view0;
        this.nextFlutterId = v;
        this.originToFlutterId = new HashMap();
        this.embeddedViewToDisplayBounds = new HashMap();
    }

    private void addChildrenToFlutterNode(AccessibilityNodeInfo accessibilityNodeInfo0, View view0, AccessibilityNodeInfo accessibilityNodeInfo1) {
        int v2;
        Long long0;
        int v = 0;
        while(v < accessibilityNodeInfo0.getChildCount()) {
            Method method0 = this.reflectionAccessors.f;
            Field field0 = this.reflectionAccessors.e;
            Method method1 = this.reflectionAccessors.d;
            if(method1 == null && (field0 == null || method0 == null)) {
            label_23:
                long0 = null;
            }
            else {
                if(method1 == null) {
                    try {
                        long0 = (Long)method0.invoke(field0.get(accessibilityNodeInfo0), v);
                        long0.getClass();
                        goto label_24;
                    }
                    catch(IllegalAccessException illegalAccessException1) {
                        Log.w("AccessibilityBridge", "Failed to access longArrayGetIndex method or the childNodeId field.", illegalAccessException1);
                    }
                    catch(InvocationTargetException | ArrayIndexOutOfBoundsException invocationTargetException1) {
                        Log.w("AccessibilityBridge", "The longArrayGetIndex method threw an exception when invoked.", invocationTargetException1);
                    }
                }
                else {
                    try {
                        long0 = (Long)method1.invoke(accessibilityNodeInfo0, v);
                        goto label_24;
                    }
                    catch(IllegalAccessException illegalAccessException0) {
                        Log.w("AccessibilityBridge", "Failed to access getChildId method.", illegalAccessException0);
                    }
                    catch(InvocationTargetException invocationTargetException0) {
                        Log.w("AccessibilityBridge", "The getChildId method threw an exception when invoked.", invocationTargetException0);
                    }
                }
                goto label_23;
            }
        label_24:
            if(long0 != null) {
                int v1 = (int)(((long)long0) >> 0x20);
                m m0 = new m(view0, v1);
                if(this.originToFlutterId.containsKey(m0)) {
                    v2 = (int)(((Integer)this.originToFlutterId.get(m0)));
                }
                else {
                    v2 = this.nextFlutterId;
                    this.nextFlutterId = v2 + 1;
                    this.cacheVirtualIdMappings(view0, v1, v2);
                }
                accessibilityNodeInfo1.addChild(this.rootAccessibilityView, v2);
            }
            ++v;
        }
    }

    private void cacheVirtualIdMappings(View view0, int v, int v1) {
        m m0 = new m(view0, v);
        this.originToFlutterId.put(m0, v1);
        this.flutterIdToOrigin.put(v1, m0);
    }

    private AccessibilityNodeInfo convertToFlutterNode(AccessibilityNodeInfo accessibilityNodeInfo0, int v, View view0) {
        AccessibilityNodeInfo accessibilityNodeInfo1 = AccessibilityNodeInfo.obtain(this.rootAccessibilityView, v);
        accessibilityNodeInfo1.setPackageName("kzs.th000.tsdm_client");
        accessibilityNodeInfo1.setSource(this.rootAccessibilityView, v);
        accessibilityNodeInfo1.setClassName(accessibilityNodeInfo0.getClassName());
        Rect rect0 = (Rect)this.embeddedViewToDisplayBounds.get(view0);
        this.copyAccessibilityFields(accessibilityNodeInfo0, accessibilityNodeInfo1);
        this.setFlutterNodesTranslateBounds(accessibilityNodeInfo0, rect0, accessibilityNodeInfo1);
        this.addChildrenToFlutterNode(accessibilityNodeInfo0, view0, accessibilityNodeInfo1);
        this.setFlutterNodeParent(accessibilityNodeInfo0, view0, accessibilityNodeInfo1);
        return accessibilityNodeInfo1;
    }

    private void copyAccessibilityFields(AccessibilityNodeInfo accessibilityNodeInfo0, AccessibilityNodeInfo accessibilityNodeInfo1) {
        accessibilityNodeInfo1.setAccessibilityFocused(accessibilityNodeInfo0.isAccessibilityFocused());
        accessibilityNodeInfo1.setCheckable(accessibilityNodeInfo0.isCheckable());
        accessibilityNodeInfo1.setChecked(accessibilityNodeInfo0.isChecked());
        accessibilityNodeInfo1.setContentDescription(accessibilityNodeInfo0.getContentDescription());
        accessibilityNodeInfo1.setEnabled(accessibilityNodeInfo0.isEnabled());
        accessibilityNodeInfo1.setClickable(accessibilityNodeInfo0.isClickable());
        accessibilityNodeInfo1.setFocusable(accessibilityNodeInfo0.isFocusable());
        accessibilityNodeInfo1.setFocused(accessibilityNodeInfo0.isFocused());
        accessibilityNodeInfo1.setLongClickable(accessibilityNodeInfo0.isLongClickable());
        accessibilityNodeInfo1.setMovementGranularities(accessibilityNodeInfo0.getMovementGranularities());
        accessibilityNodeInfo1.setPassword(accessibilityNodeInfo0.isPassword());
        accessibilityNodeInfo1.setScrollable(accessibilityNodeInfo0.isScrollable());
        accessibilityNodeInfo1.setSelected(accessibilityNodeInfo0.isSelected());
        accessibilityNodeInfo1.setText(accessibilityNodeInfo0.getText());
        accessibilityNodeInfo1.setVisibleToUser(accessibilityNodeInfo0.isVisibleToUser());
        accessibilityNodeInfo1.setEditable(accessibilityNodeInfo0.isEditable());
        accessibilityNodeInfo1.setCanOpenPopup(accessibilityNodeInfo0.canOpenPopup());
        accessibilityNodeInfo1.setCollectionInfo(accessibilityNodeInfo0.getCollectionInfo());
        accessibilityNodeInfo1.setCollectionItemInfo(accessibilityNodeInfo0.getCollectionItemInfo());
        accessibilityNodeInfo1.setContentInvalid(accessibilityNodeInfo0.isContentInvalid());
        accessibilityNodeInfo1.setDismissable(accessibilityNodeInfo0.isDismissable());
        accessibilityNodeInfo1.setInputType(accessibilityNodeInfo0.getInputType());
        accessibilityNodeInfo1.setLiveRegion(accessibilityNodeInfo0.getLiveRegion());
        accessibilityNodeInfo1.setMultiLine(accessibilityNodeInfo0.isMultiLine());
        accessibilityNodeInfo1.setRangeInfo(accessibilityNodeInfo0.getRangeInfo());
        accessibilityNodeInfo1.setError(accessibilityNodeInfo0.getError());
        accessibilityNodeInfo1.setMaxTextLength(accessibilityNodeInfo0.getMaxTextLength());
        int v = Build.VERSION.SDK_INT;
        if(v >= 23) {
            accessibilityNodeInfo1.setContextClickable(accessibilityNodeInfo0.isContextClickable());
        }
        if(v >= 24) {
            accessibilityNodeInfo1.setDrawingOrder(accessibilityNodeInfo0.getDrawingOrder());
            accessibilityNodeInfo1.setImportantForAccessibility(accessibilityNodeInfo0.isImportantForAccessibility());
        }
        if(v >= 26) {
            accessibilityNodeInfo1.setAvailableExtraData(accessibilityNodeInfo0.getAvailableExtraData());
            accessibilityNodeInfo1.setHintText(accessibilityNodeInfo0.getHintText());
            accessibilityNodeInfo1.setShowingHintText(accessibilityNodeInfo0.isShowingHintText());
        }
    }

    public AccessibilityNodeInfo createAccessibilityNodeInfo(int v) {
        m m0 = (m)this.flutterIdToOrigin.get(v);
        if(m0 == null) {
            return null;
        }
        View view0 = m0.a;
        if(!this.embeddedViewToDisplayBounds.containsKey(view0)) {
            return null;
        }
        if(view0.getAccessibilityNodeProvider() == null) {
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo0 = view0.getAccessibilityNodeProvider().createAccessibilityNodeInfo(m0.b);
        return accessibilityNodeInfo0 == null ? null : this.convertToFlutterNode(accessibilityNodeInfo0, v, view0);
    }

    public Integer getRecordFlutterId(View view0, AccessibilityRecord accessibilityRecord0) {
        Long long0 = l.a(this.reflectionAccessors, accessibilityRecord0);
        if(long0 == null) {
            return null;
        }
        m m0 = new m(view0, ((int)(((long)long0) >> 0x20)));
        return (Integer)this.originToFlutterId.get(m0);
    }

    public AccessibilityNodeInfo getRootNode(View view0, int v, Rect rect0) {
        Long long0;
        AccessibilityNodeInfo accessibilityNodeInfo0 = view0.createAccessibilityNodeInfo();
        Method method0 = this.reflectionAccessors.a;
        if(method0 == null) {
            long0 = null;
        }
        else {
            try {
                long0 = (Long)method0.invoke(accessibilityNodeInfo0);
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.w("AccessibilityBridge", "Failed to access getSourceNodeId method.", illegalAccessException0);
                long0 = null;
            }
            catch(InvocationTargetException invocationTargetException0) {
                Log.w("AccessibilityBridge", "The getSourceNodeId method threw an exception when invoked.", invocationTargetException0);
                long0 = null;
            }
        }
        if(long0 == null) {
            return null;
        }
        this.embeddedViewToDisplayBounds.put(view0, rect0);
        this.cacheVirtualIdMappings(view0, ((int)(((long)long0) >> 0x20)), v);
        return this.convertToFlutterNode(accessibilityNodeInfo0, v, view0);
    }

    public boolean onAccessibilityHoverEvent(int v, MotionEvent motionEvent0) {
        m m0 = (m)this.flutterIdToOrigin.get(v);
        if(m0 == null) {
            return false;
        }
        View view0 = m0.a;
        Rect rect0 = (Rect)this.embeddedViewToDisplayBounds.get(view0);
        int v2 = motionEvent0.getPointerCount();
        MotionEvent.PointerProperties[] arr_motionEvent$PointerProperties = new MotionEvent.PointerProperties[v2];
        MotionEvent.PointerCoords[] arr_motionEvent$PointerCoords = new MotionEvent.PointerCoords[v2];
        for(int v1 = 0; v1 < motionEvent0.getPointerCount(); ++v1) {
            MotionEvent.PointerProperties motionEvent$PointerProperties0 = new MotionEvent.PointerProperties();
            arr_motionEvent$PointerProperties[v1] = motionEvent$PointerProperties0;
            motionEvent0.getPointerProperties(v1, motionEvent$PointerProperties0);
            MotionEvent.PointerCoords motionEvent$PointerCoords0 = new MotionEvent.PointerCoords();
            motionEvent0.getPointerCoords(v1, motionEvent$PointerCoords0);
            MotionEvent.PointerCoords motionEvent$PointerCoords1 = new MotionEvent.PointerCoords(motionEvent$PointerCoords0);
            arr_motionEvent$PointerCoords[v1] = motionEvent$PointerCoords1;
            motionEvent$PointerCoords1.x -= (float)rect0.left;
            motionEvent$PointerCoords1.y -= (float)rect0.top;
        }
        return view0.dispatchGenericMotionEvent(MotionEvent.obtain(motionEvent0.getDownTime(), motionEvent0.getEventTime(), motionEvent0.getAction(), motionEvent0.getPointerCount(), arr_motionEvent$PointerProperties, arr_motionEvent$PointerCoords, motionEvent0.getMetaState(), motionEvent0.getButtonState(), motionEvent0.getXPrecision(), motionEvent0.getYPrecision(), motionEvent0.getDeviceId(), motionEvent0.getEdgeFlags(), motionEvent0.getSource(), motionEvent0.getFlags()));
    }

    public boolean performAction(int v, int v1, Bundle bundle0) {
        m m0 = (m)this.flutterIdToOrigin.get(v);
        if(m0 == null) {
            return false;
        }
        AccessibilityNodeProvider accessibilityNodeProvider0 = m0.a.getAccessibilityNodeProvider();
        return accessibilityNodeProvider0 == null ? false : accessibilityNodeProvider0.performAction(m0.b, v1, bundle0);
    }

    public View platformViewOfNode(int v) {
        m m0 = (m)this.flutterIdToOrigin.get(v);
        return m0 == null ? null : m0.a;
    }

    public boolean requestSendAccessibilityEvent(View view0, View view1, AccessibilityEvent accessibilityEvent0) {
        AccessibilityEvent accessibilityEvent1 = AccessibilityEvent.obtain(accessibilityEvent0);
        Long long0 = l.a(this.reflectionAccessors, accessibilityEvent0);
        if(long0 != null) {
            long v = (long)long0;
            m m0 = new m(view0, ((int)(v >> 0x20)));
            Integer integer0 = (Integer)this.originToFlutterId.get(m0);
            if(integer0 == null) {
                int v1 = this.nextFlutterId;
                this.nextFlutterId = v1 + 1;
                this.cacheVirtualIdMappings(view0, ((int)(v >> 0x20)), v1);
                integer0 = v1;
            }
            accessibilityEvent1.setSource(this.rootAccessibilityView, ((int)integer0));
            accessibilityEvent1.setClassName(accessibilityEvent0.getClassName());
            accessibilityEvent1.setPackageName(accessibilityEvent0.getPackageName());
            for(int v2 = 0; v2 < accessibilityEvent1.getRecordCount(); ++v2) {
                AccessibilityRecord accessibilityRecord0 = accessibilityEvent1.getRecord(v2);
                Long long1 = l.a(this.reflectionAccessors, accessibilityRecord0);
                if(long1 == null) {
                    return false;
                }
                m m1 = new m(view0, ((int)(((long)long1) >> 0x20)));
                if(!this.originToFlutterId.containsKey(m1)) {
                    return false;
                }
                int v3 = (int)(((Integer)this.originToFlutterId.get(m1)));
                accessibilityRecord0.setSource(this.rootAccessibilityView, v3);
            }
            return this.rootAccessibilityView.getParent().requestSendAccessibilityEvent(view1, accessibilityEvent1);
        }
        return false;
    }

    private void setFlutterNodeParent(AccessibilityNodeInfo accessibilityNodeInfo0, View view0, AccessibilityNodeInfo accessibilityNodeInfo1) {
        Long long0;
        Method method0 = this.reflectionAccessors.b;
        if(method0 == null) {
        label_10:
            Long long1 = null;
            if(Build.VERSION.SDK_INT < 26) {
                Log.w("AccessibilityBridge", "Unexpected Android version. Unable to find the parent ID.");
            }
            else {
                AccessibilityNodeInfo accessibilityNodeInfo2 = AccessibilityNodeInfo.obtain(accessibilityNodeInfo0);
                Parcel parcel0 = Parcel.obtain();
                parcel0.setDataPosition(0);
                accessibilityNodeInfo2.writeToParcel(parcel0, 0);
                parcel0.setDataPosition(0);
                long v = parcel0.readLong();
                if(l.b(0, v)) {
                    parcel0.readInt();
                }
                if(l.b(1, v)) {
                    parcel0.readLong();
                }
                if(l.b(2, v)) {
                    parcel0.readInt();
                }
                if(l.b(3, v)) {
                    long1 = parcel0.readLong();
                }
                parcel0.recycle();
            }
            long0 = long1;
        }
        else {
            try {
                long0 = (Long)method0.invoke(accessibilityNodeInfo0);
                long0.getClass();
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.w("AccessibilityBridge", "Failed to access getParentNodeId method.", illegalAccessException0);
                goto label_10;
            }
            catch(InvocationTargetException invocationTargetException0) {
                Log.w("AccessibilityBridge", "The getParentNodeId method threw an exception when invoked.", invocationTargetException0);
                goto label_10;
            }
        }
        if(long0 != null) {
            m m0 = new m(view0, ((int)(((long)long0) >> 0x20)));
            Integer integer0 = (Integer)this.originToFlutterId.get(m0);
            if(integer0 != null) {
                accessibilityNodeInfo1.setParent(this.rootAccessibilityView, ((int)integer0));
            }
        }
    }

    private void setFlutterNodesTranslateBounds(AccessibilityNodeInfo accessibilityNodeInfo0, Rect rect0, AccessibilityNodeInfo accessibilityNodeInfo1) {
        Rect rect1 = new Rect();
        accessibilityNodeInfo0.getBoundsInParent(rect1);
        accessibilityNodeInfo1.setBoundsInParent(rect1);
        Rect rect2 = new Rect();
        accessibilityNodeInfo0.getBoundsInScreen(rect2);
        rect2.offset(rect0.left, rect0.top);
        accessibilityNodeInfo1.setBoundsInScreen(rect2);
    }
}

