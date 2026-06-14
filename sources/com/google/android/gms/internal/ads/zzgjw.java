package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public final class zzgjw {
    @SuppressLint({"RestrictedApi"})
    public static zzgjv zza(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new zzgjx(new zzgkn(context));
    }
}
