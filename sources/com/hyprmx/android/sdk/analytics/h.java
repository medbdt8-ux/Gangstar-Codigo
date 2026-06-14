package com.hyprmx.android.sdk.analytics;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class h {
    public static /* synthetic */ String a(int i10) {
        if (i10 == 1) {
            return "android.permission.CAMERA";
        }
        if (i10 == 2) {
            return "android.permission.WRITE_CALENDAR";
        }
        if (i10 == 3) {
            return "android.permission.RECORD_AUDIO";
        }
        throw null;
    }

    public static /* synthetic */ String b(int i10) {
        if (i10 == 1) {
            return "camera_permission";
        }
        if (i10 == 2) {
            return "calendar_permission";
        }
        if (i10 == 3) {
            return "microphone_permission";
        }
        throw null;
    }
}
