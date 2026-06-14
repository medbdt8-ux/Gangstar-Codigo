package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.view.Surface;

/* JADX INFO: loaded from: classes5.dex */
public class JNIBridge {
    public static native void NativeAudioFocusChanged(boolean z10);

    public static native void NativeHandleLaunchURL(String str);

    public static native void NativeInit();

    public static native void NativeInitAndroidMain();

    public static native void NativeKeyAction(int i10, boolean z10, long j10);

    public static native void NativeOnHingeAngleValueChanged(float f10);

    public static native void NativeOnKeyboardHideCallback();

    public static native void NativeOnPause();

    public static native void NativeOnResume();

    public static native void NativeOnThermalStatusChanged(int i10);

    public static native void NativeOnTouch(int i10, float f10, float f11, int i11);

    public static native void NativeSendKeyboardData(String str, int i10);

    public static native void NativeSurfaceChanged(Surface surface, int i10, int i11);

    public static native void NativeUserMusicIsPlaying(boolean z10);

    public static native void NativeVolumeAction(boolean z10);

    public static native void NotifyLowBattery();

    public static native void NotifyTrimMemory(int i10);

    public static native void SetBatteryInfo(boolean z10, boolean z11, boolean z12, int i10);

    public static native void SetConnectionType(int i10);

    public static native void SetUserLocation(int i10, double d10, double d11, float f10, String str);

    public static native void SetWifiScannerResult(int i10, String str);
}
