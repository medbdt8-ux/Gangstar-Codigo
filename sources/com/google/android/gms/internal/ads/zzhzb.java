package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhzb extends RuntimeException {
    public zzhzb(zzhxz zzhxzVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzhxd zza() {
        return new zzhxd(getMessage());
    }
}
