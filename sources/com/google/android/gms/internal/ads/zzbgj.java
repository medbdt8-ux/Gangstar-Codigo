package com.google.android.gms.internal.ads;

import androidx.work.WorkRequest;

/* JADX INFO: loaded from: classes6.dex */
public final class zzbgj {
    public static final zzbge zza = zzbge.zzb("gads:app_permissions_caching_expiry_ms:expiry", 60000);
    public static final zzbge zzb = zzbge.zzb("gads:audio_caching_expiry_ms:expiry", 5000);
    public static final zzbge zzc = zzbge.zzb("gads:battery_caching_expiry_ms:expiry", WorkRequest.MIN_BACKOFF_MILLIS);
    public static final zzbge zzd = zzbge.zzb("gads:device_info_caching_expiry_ms:expiry", 300000);
    public static final zzbge zze = zzbge.zzb("gads:hsdp_caching_expiry_ms:expiry", 600000);
    public static final zzbge zzf = zzbge.zzb("gads:memory_caching_expiry_ms:expiry", 5000);
    public static final zzbge zzg = zzbge.zzb("gads:sdk_environment_caching_expiry_ms:expiry", 600000);
    public static final zzbge zzh = zzbge.zzb("gads:telephony_caching_expiry_ms:expiry", 5000);
}
