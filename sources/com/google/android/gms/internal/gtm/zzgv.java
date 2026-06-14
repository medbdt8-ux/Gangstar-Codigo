package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class zzgv implements zzha {
    private static zzgv zza;
    private static final Object zzb = new Object();
    private static final Set<String> zzc = new HashSet(Arrays.asList("GET", "HEAD", "POST", "PUT"));
    private final zzic zzd;
    private final zzhc zze;

    private zzgv(Context context) {
        zzhc zzhcVarZzb = zzhc.zzb(context);
        zzic zzicVar = new zzic();
        this.zze = zzhcVarZzb;
        this.zzd = zzicVar;
    }

    public static zzha zza(Context context) {
        zzgv zzgvVar;
        synchronized (zzb) {
            try {
                if (zza == null) {
                    zza = new zzgv(context);
                }
                zzgvVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgvVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzha
    public final boolean zzb(String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map, @Nullable String str4) {
        if (str2 != null && !zzc.contains(str2)) {
            zzhl.zze(String.format("Unsupport http method %s. Drop the hit.", str2));
            return false;
        }
        if (zzhs.zza().zzd() || this.zzd.zza()) {
            this.zze.zzf(str, str2, str3, map, str4);
            return true;
        }
        zzhl.zze("Too many hits sent too quickly (rate throttled).");
        return false;
    }
}
