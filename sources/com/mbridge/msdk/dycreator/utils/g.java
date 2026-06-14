package com.mbridge.msdk.dycreator.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f42024a = false;

    public static void a(String str) {
        if (f42024a) {
            new SecurityManager();
            Log.e(new Throwable().getStackTrace()[1].getFileName(), str);
        }
    }
}
