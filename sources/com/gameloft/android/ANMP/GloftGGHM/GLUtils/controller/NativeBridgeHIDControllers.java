package com.gameloft.android.ANMP.GloftGGHM.GLUtils.controller;

/* JADX INFO: loaded from: classes5.dex */
public class NativeBridgeHIDControllers {
    public static native void NativeControllerConnected(String str);

    public static native void NativeControllerDisconnected();

    public static native void NativeHandleInputEvents(int i10, double d10);

    public static void NativeListenerRegistered(int i10) {
        StandardHIDController.StartControllerListener(i10);
    }

    public static void NativeListenerUnRegistered() {
        StandardHIDController.StopControllerListener();
    }
}
