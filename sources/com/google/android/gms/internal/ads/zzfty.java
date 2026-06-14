package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public interface zzfty {
    static String zzb(File file, String str, zzfuc zzfucVar) {
        return new File(file, str).getPath();
    }

    default String zza(File file, String str) {
        return zzb(file, str, zzfuc.zza);
    }
}
