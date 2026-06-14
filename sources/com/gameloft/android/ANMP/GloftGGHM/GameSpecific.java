package com.gameloft.android.ANMP.GloftGGHM;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.GLES10;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import androidx.webkit.internal.AssetHelper;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.JNIBridge;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.UtilsNetworkStateReceiver;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class GameSpecific {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static GameSpecific f19332a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Activity f19333b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f19334c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f19335d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f19336e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f19337f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f19338g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f19339h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static SharedPreferences f19340i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static DisplayMetrics f19341j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static SensorManager f19342k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f19343l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f19344m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f19345n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f19346o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final SensorEventListener f19347p = new b();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19349b;

        /* JADX INFO: renamed from: com.gameloft.android.ANMP.GloftGGHM.GameSpecific$a$a, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0281a implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0281a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                GameSpecific.f19346o = true;
            }
        }

        a(String str, String str2) {
            this.f19348a = str;
            this.f19349b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            new AlertDialog.Builder(GameSpecific.f19333b).setMessage(this.f19348a).setPositiveButton(this.f19349b, new DialogInterfaceOnClickListenerC0281a()).show();
            Looper.loop();
        }
    }

    class b implements SensorEventListener {
        b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            int rotation = GameSpecific.f19333b.getWindowManager().getDefaultDisplay().getRotation();
            if (GameSpecific.f19345n || rotation == 0) {
                float[] fArr = sensorEvent.values;
                GameSpecific.nativeAccelerator(fArr[1] * (-0.101936795f), -(fArr[0] * (-0.101936795f)), fArr[2] * (-0.101936795f));
                return;
            }
            if (rotation == 1) {
                float[] fArr2 = sensorEvent.values;
                GameSpecific.nativeAccelerator(fArr2[0] * (-0.101936795f), fArr2[1] * (-0.101936795f), fArr2[2] * (-0.101936795f));
            } else if (rotation == 2) {
                float[] fArr3 = sensorEvent.values;
                GameSpecific.nativeAccelerator(fArr3[1] * (-0.101936795f), fArr3[0] * (-0.101936795f), fArr3[2] * (-0.101936795f));
            } else if (rotation == 3) {
                float[] fArr4 = sensorEvent.values;
                GameSpecific.nativeAccelerator(fArr4[0] * (-0.101936795f), fArr4[1] * (-0.101936795f), fArr4[2] * (-0.101936795f));
            } else {
                float[] fArr5 = sensorEvent.values;
                GameSpecific.nativeAccelerator(fArr5[0] * (-0.101936795f), fArr5[1] * (-0.101936795f), fArr5[2] * (-0.101936795f));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GameSpecific(android.app.Activity r6) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.GameSpecific.<init>(android.app.Activity):void");
    }

    public static int GetFirmwareApi() {
        return Build.VERSION.SDK_INT;
    }

    public static String GetInforReference(String str) {
        if (SUtils.getApplicationContext() == null) {
            return "";
        }
        SharedPreferences sharedPreferences = SUtils.getApplicationContext().getSharedPreferences("PreferencesGSgame", 0);
        f19340i = sharedPreferences;
        return sharedPreferences.getString(str, "");
    }

    public static String GetPhoneCPUArch() {
        return f19336e;
    }

    public static String GetPhoneCPUName() {
        return f19335d;
    }

    public static String GetPhoneCPUPart() {
        return f19337f;
    }

    public static String GetPhoneFirmware() {
        return Build.VERSION.RELEASE;
    }

    public static String GetPhoneGPUName() {
        if (f19334c == "") {
            f19334c = GLES10.glGetString(7937);
        }
        return f19334c;
    }

    public static String GetPhoneRegionFormat() {
        return Locale.getDefault().toString();
    }

    public static int GetXperiaSlideout() {
        return 0;
    }

    public static native void NativeSetActivity(Activity activity);

    public static void ResetMessage(String str, String str2) {
        new Thread(new a(str, str2)).start();
    }

    public static void SetInforReference(String str, String str2) {
        if (SUtils.getApplicationContext() != null) {
            SharedPreferences sharedPreferences = SUtils.getApplicationContext().getSharedPreferences("PreferencesGSgame", 0);
            f19340i = sharedPreferences;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        }
    }

    public static void SetXperiaJoypad(int i10) {
    }

    public static void androidSetRequestedOrientation(int i10) {
        if (i10 == 1) {
            f19333b.setRequestedOrientation(11);
        }
    }

    public static void checkNetworkStateChanged() {
        try {
            JNIBridge.SetConnectionType(UtilsNetworkStateReceiver.CheckConnectionType(SUtils.getApplicationContext()));
        } catch (Exception unused) {
        }
    }

    public static void enableAccelerometer(int i10) {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = f19342k;
        if (sensorManager == null || (sensorEventListener = f19347p) == null) {
            return;
        }
        if (i10 == 1) {
            f19343l = true;
            sensorManager.registerListener(sensorEventListener, sensorManager.getDefaultSensor(1), 3);
        } else {
            f19343l = false;
            sensorManager.unregisterListener(sensorEventListener);
        }
    }

    public static int hasAccelerometer() {
        return f19344m ? 1 : 0;
    }

    public static boolean isAutoLoginGoogle() {
        if (!f19339h) {
            SharedPreferences.Editor editorEdit = f19340i.edit();
            editorEdit.putBoolean("isautoLoginGoogleGS", true);
            editorEdit.commit();
        }
        return f19339h;
    }

    public static boolean isInFullScreenAd() {
        return false;
    }

    public static boolean isLargeScreenDevice() {
        DisplayMetrics displayMetrics = f19341j;
        float f10 = displayMetrics.heightPixels / displayMetrics.ydpi;
        float f11 = displayMetrics.widthPixels / displayMetrics.xdpi;
        return Math.sqrt((double) ((f11 * f11) + (f10 * f10))) >= 6.5d;
    }

    public static int isResetAgeGiftRecieved() {
        return f19346o ? 1 : 0;
    }

    public static boolean isRestrictedProfileInEffect() {
        return f19338g;
    }

    public static int isXperia() {
        return 0;
    }

    public static native void nativeAccelerator(float f10, float f11, float f12);

    public static native void nativeTrackPermissions(String str, int i10);

    public static boolean shouldShowRequestPermissionAcount() {
        return GetInforReference("GamePermission_Acount") == "";
    }

    public static boolean shouldShowRequestPermissionLocation() {
        return GetInforReference("GamePermission_Location") == "";
    }

    public static void showInviteFaceFriends(int i10, String str, String str2) {
    }

    public static void showShareDialog(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        f19333b.startActivity(Intent.createChooser(intent, null));
    }

    public void pause() {
        SensorManager sensorManager = f19342k;
        if (sensorManager == null || !f19343l) {
            return;
        }
        sensorManager.unregisterListener(f19347p);
    }

    public void resume() {
        SensorManager sensorManager = f19342k;
        if (sensorManager == null || !f19343l) {
            return;
        }
        sensorManager.registerListener(f19347p, sensorManager.getDefaultSensor(1), 3);
    }
}
