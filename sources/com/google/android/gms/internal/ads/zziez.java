package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zziez {
    public static zziez zzb(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new zzieu(cls.getSimpleName()) : new zziew(cls.getSimpleName());
    }

    public abstract void zza(String str);
}
