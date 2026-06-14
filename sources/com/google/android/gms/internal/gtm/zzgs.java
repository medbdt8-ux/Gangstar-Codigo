package com.google.android.gms.internal.gtm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.WorkRequest;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
@ShowFirstParty
public final class zzgs {
    private final Context zza;
    private final Random zzb;
    private final String zzc;

    public zzgs(Context context, String str) {
        Random random = new Random();
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzc = (String) Preconditions.checkNotNull(str);
        this.zzb = random;
    }

    private final long zzg(long j10, long j11) {
        long jMax = Math.max(0L, zzh().getLong("FORBIDDEN_COUNT", 0L));
        return (long) (this.zzb.nextFloat() * (j10 + ((long) ((jMax / ((jMax + Math.max(0L, r0.getLong("SUCCESSFUL_COUNT", 0L))) + 1)) * (j11 - j10)))));
    }

    private final SharedPreferences zzh() {
        Context context = this.zza;
        String strValueOf = String.valueOf(this.zzc);
        return context.getSharedPreferences(strValueOf.length() != 0 ? "v5_gtmContainerRefreshPolicy_".concat(strValueOf) : new String("v5_gtmContainerRefreshPolicy_"), 0);
    }

    public final long zza() {
        if (Math.max(0L, zzh().getLong("FORBIDDEN_COUNT", 0L)) == 0) {
            return 0L;
        }
        return zzg(WorkRequest.MIN_BACKOFF_MILLIS, 600000L) + WorkRequest.MIN_BACKOFF_MILLIS;
    }

    public final long zzb() {
        return zzg(7200000L, 259200000L) + 43200000;
    }

    public final long zzc() {
        return zzg(600000L, SignalManager.TWENTY_FOUR_HOURS_MILLIS) + 3600000;
    }

    @SuppressLint({"CommitPrefEdits"})
    public final void zzd() {
        SharedPreferences sharedPreferencesZzh = zzh();
        long j10 = sharedPreferencesZzh.getLong("FORBIDDEN_COUNT", 0L);
        long j11 = sharedPreferencesZzh.getLong("SUCCESSFUL_COUNT", 0L);
        SharedPreferences.Editor editorEdit = sharedPreferencesZzh.edit();
        long jMin = j10 == 0 ? 3L : Math.min(10L, j10 + 1);
        long jMax = Math.max(0L, Math.min(j11, 10 - jMin));
        editorEdit.putLong("FORBIDDEN_COUNT", jMin);
        editorEdit.putLong("SUCCESSFUL_COUNT", jMax);
        editorEdit.apply();
    }

    @SuppressLint({"CommitPrefEdits"})
    public final void zze() {
        SharedPreferences sharedPreferencesZzh = zzh();
        long j10 = sharedPreferencesZzh.getLong("SUCCESSFUL_COUNT", 0L);
        long j11 = sharedPreferencesZzh.getLong("FORBIDDEN_COUNT", 0L);
        long jMin = Math.min(10L, j10 + 1);
        long jMax = Math.max(0L, Math.min(j11, 10 - jMin));
        SharedPreferences.Editor editorEdit = sharedPreferencesZzh.edit();
        editorEdit.putLong("SUCCESSFUL_COUNT", jMin);
        editorEdit.putLong("FORBIDDEN_COUNT", jMax);
        editorEdit.apply();
    }

    public final boolean zzf() {
        return Math.max(0L, zzh().getLong("FORBIDDEN_COUNT", 0L)) > 0;
    }
}
