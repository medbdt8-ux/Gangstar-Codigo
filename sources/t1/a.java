package t1;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.controller.StandardHIDController;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.JNIBridge;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public boolean OnGenericMotionEvent(MotionEvent motionEvent) {
        return StandardHIDController.HandleMotionEvent(motionEvent);
    }

    public boolean OnKeyDown(int i10, KeyEvent keyEvent) {
        if (StandardHIDController.HandleInputEventPressed(keyEvent)) {
            return true;
        }
        if (i10 == 4 || i10 == 82) {
            JNIBridge.NativeKeyAction(i10, true, keyEvent.getEventTime());
            return true;
        }
        String overriddenSetting = SUtils.getOverriddenSetting("/sdcard/Android/obb/com.gameloft.android.ANMP.GloftGGHM/qaTestingConfigs.txt", "LANGUAGE_WITH_VOLUME");
        if (overriddenSetting != null && overriddenSetting.equals("1") && (i10 == 25 || i10 == 24)) {
            JNIBridge.NativeVolumeAction(i10 == 24);
        }
        return false;
    }

    public boolean OnKeyUp(int i10, KeyEvent keyEvent) {
        if (StandardHIDController.HandleInputEventReleased(keyEvent)) {
            return true;
        }
        if (i10 == 4 || i10 == 82) {
            JNIBridge.NativeKeyAction(i10, false, keyEvent.getEventTime());
            return true;
        }
        String overriddenSetting = SUtils.getOverriddenSetting(SUtils.getSDFolder() + "/qaTestingConfigs.txt", "LANGUAGE_WITH_VOLUME");
        String overriddenSetting2 = SUtils.getOverriddenSetting(SUtils.getSDFolder() + "/qaTestingConfigs.txt", "OUTPUT_AF_REVISION");
        if (overriddenSetting == null) {
            overriddenSetting = SUtils.getOverriddenSetting(SUtils.getOBBFolder() + "/qaTestingConfigs.txt", "LANGUAGE_WITH_VOLUME");
        }
        if (overriddenSetting2 == null) {
            overriddenSetting2 = SUtils.getOverriddenSetting(SUtils.getOBBFolder() + "/qaTestingConfigs.txt", "OUTPUT_AF_REVISION");
        }
        if (i10 == 25 || i10 == 24) {
            if (overriddenSetting != null && overriddenSetting.equals("1") && overriddenSetting2 != null && overriddenSetting2.equals("1")) {
                SUtils.ShowToastMessage("AF Revision: 6.9.6.", 300);
                JNIBridge.NativeVolumeAction(i10 == 24);
                return false;
            }
            if (overriddenSetting != null && overriddenSetting.equals("1")) {
                JNIBridge.NativeVolumeAction(i10 == 24);
                return false;
            }
            if (overriddenSetting2 != null && overriddenSetting2.equals("1")) {
                SUtils.ShowToastMessage("AF Revision: 6.9.6.", 300);
            }
        }
        return false;
    }

    public boolean OnTouchEvent(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        int actionMasked = motionEvent.getActionMasked();
        int i10 = 0;
        if (actionMasked == 0) {
            JNIBridge.NativeOnTouch(0, motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), pointerId);
        } else if (actionMasked == 1) {
            JNIBridge.NativeOnTouch(2, motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), pointerId);
        } else if (actionMasked == 2) {
            int pointerCount = motionEvent.getPointerCount();
            while (i10 < pointerCount) {
                JNIBridge.NativeOnTouch(1, motionEvent.getX(i10), motionEvent.getY(i10), motionEvent.getPointerId(i10));
                i10++;
            }
        } else if (actionMasked != 3) {
            if (actionMasked != 5) {
                if (actionMasked != 6) {
                    return false;
                }
                JNIBridge.NativeOnTouch(2, motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), pointerId);
            }
            JNIBridge.NativeOnTouch(0, motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), pointerId);
        } else {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i10 < pointerCount2) {
                JNIBridge.NativeOnTouch(3, motionEvent.getX(i10), motionEvent.getY(i10), motionEvent.getPointerId(i10));
                i10++;
            }
        }
        return true;
    }

    public void StartDispatcher(Context context) {
    }
}
