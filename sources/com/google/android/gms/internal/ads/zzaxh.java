package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class zzaxh extends Exception {
    public zzaxh(zzaxi zzaxiVar) {
        Objects.requireNonNull(zzaxiVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaxh(zzaxi zzaxiVar, Throwable th) {
        super(th);
        Objects.requireNonNull(zzaxiVar);
    }
}
