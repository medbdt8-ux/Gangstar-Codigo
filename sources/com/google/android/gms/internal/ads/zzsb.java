package com.google.android.gms.internal.ads;

import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public final class zzsb {
    public static final boolean zza;

    static {
        boolean z10 = false;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            }
        }
        zza = z10;
    }
}
