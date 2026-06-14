package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzgmz {
    public static zzgmv zza(zzgmv zzgmvVar) {
        return ((zzgmvVar instanceof zzgmy) || (zzgmvVar instanceof zzgmw)) ? zzgmvVar : zzgmvVar instanceof Serializable ? new zzgmw(zzgmvVar) : new zzgmy(zzgmvVar);
    }
}
