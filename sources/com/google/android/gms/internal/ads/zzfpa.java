package com.google.android.gms.internal.ads;

import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: classes6.dex */
public enum zzfpa {
    CTV("ctv"),
    MOBILE(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE),
    OTHER("other");

    private final String zzd;

    zzfpa(String str) {
        this.zzd = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzd;
    }
}
