package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;

/* JADX INFO: loaded from: classes6.dex */
public final class zzps implements Result {
    private final Status zza;
    private final int zzb;
    private final zzpr zzc;
    private final zzqp zzd;

    public zzps(Status status, int i10, zzpr zzprVar, zzqp zzqpVar) {
        this.zza = status;
        this.zzb = i10;
        this.zzc = zzprVar;
        this.zzd = zzqpVar;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }

    public final int zza() {
        return this.zzb;
    }

    public final zzpr zzb() {
        return this.zzc;
    }

    public final zzqp zzc() {
        return this.zzd;
    }

    public final String zzd() {
        int i10 = this.zzb;
        if (i10 == 0) {
            return AndroidInitializeBoldSDK.MSG_NETWORK;
        }
        if (i10 == 1) {
            return "Saved file on disk";
        }
        if (i10 == 2) {
            return "Default resource";
        }
        throw new IllegalStateException("Resource source is unknown.");
    }
}
