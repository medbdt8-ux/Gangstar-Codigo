package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzfwv {
    private static zzfwv zza;
    private final String zzb;
    private final SharedPreferences zzc;

    private zzfwv(Context context) {
        this.zzb = context.getPackageName();
        this.zzc = context.getSharedPreferences("paid_storage_sp", 0);
    }

    static zzfwv zza(Context context) {
        if (zza == null) {
            zza = new zzfwv(context);
        }
        return zza;
    }

    final void zzb(String str, Object obj) throws IOException {
        boolean zCommit;
        if (obj instanceof String) {
            zCommit = this.zzc.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            zCommit = this.zzc.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else if (obj instanceof Boolean) {
            zCommit = this.zzc.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        } else {
            if (!(obj instanceof Integer)) {
                String strValueOf = String.valueOf(obj.getClass());
                String str2 = this.zzb;
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 33 + String.valueOf(str2).length());
                sb2.append("Unexpected object class ");
                sb2.append(strValueOf);
                sb2.append(" for app ");
                sb2.append(str2);
                Log.e("GpidLifecycleSPHandler", sb2.toString());
                String str3 = this.zzb;
                StringBuilder sb3 = new StringBuilder(str.length() + 25 + String.valueOf(str3).length());
                sb3.append("Failed to store ");
                sb3.append(str);
                sb3.append(" for app ");
                sb3.append(str3);
                throw new IOException(sb3.toString());
            }
            zCommit = this.zzc.edit().putInt(str, ((Integer) obj).intValue()).commit();
        }
        if (zCommit) {
            return;
        }
        String str32 = this.zzb;
        StringBuilder sb32 = new StringBuilder(str.length() + 25 + String.valueOf(str32).length());
        sb32.append("Failed to store ");
        sb32.append(str);
        sb32.append(" for app ");
        sb32.append(str32);
        throw new IOException(sb32.toString());
    }

    final String zzc(String str, String str2) {
        return this.zzc.getString(str, null);
    }

    final long zzd(String str, long j10) {
        return this.zzc.getLong(str, -1L);
    }

    final boolean zze(String str, boolean z10) {
        return this.zzc.getBoolean(str, true);
    }

    final void zzf(String str) throws IOException {
        if (this.zzc.edit().remove(str).commit()) {
            return;
        }
        String str2 = this.zzb;
        StringBuilder sb2 = new StringBuilder(str.length() + 26 + String.valueOf(str2).length());
        sb2.append("Failed to remove ");
        sb2.append(str);
        sb2.append(" for app ");
        sb2.append(str2);
        throw new IOException(sb2.toString());
    }

    final boolean zzg(String str) {
        return this.zzc.contains(str);
    }
}
