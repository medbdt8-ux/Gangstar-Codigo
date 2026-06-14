package com.android.billingclient.api;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzib;
import com.google.android.gms.internal.play_billing.zzij;
import com.google.android.gms.internal.play_billing.zzil;
import com.google.android.gms.internal.play_billing.zzjo;
import com.google.android.gms.internal.play_billing.zzjs;

/* JADX INFO: loaded from: classes3.dex */
interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6079a = 0;

    static {
        com.google.android.gms.internal.play_billing.zzbw.zzc("com.android.vending.billing.PURCHASES_UPDATED", zzil.PURCHASES_UPDATED_ACTION, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", zzil.LOCAL_PURCHASES_UPDATED_ACTION, "com.android.vending.billing.ALTERNATIVE_BILLING", zzil.ALTERNATIVE_BILLING_ACTION);
    }

    void zza(zzhx zzhxVar);

    void zzb(@Nullable zzhx zzhxVar, int i10);

    void zzc(zzhx zzhxVar, int i10, long j10);

    void zzd(zzhx zzhxVar, long j10, boolean z10);

    void zze(zzhx zzhxVar, int i10, long j10, boolean z10);

    void zzf(@Nullable zzib zzibVar);

    void zzg(@Nullable zzib zzibVar, int i10);

    void zzh(zzib zzibVar, long j10, boolean z10);

    void zzi(zzij zzijVar);

    void zzj(zzjo zzjoVar);

    void zzk(@Nullable zzjs zzjsVar);
}
