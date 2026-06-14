package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class zzhxl {
    zzhxl() {
    }

    public static final List zza(Object obj, long j10) {
        zzhxa zzhxaVar = (zzhxa) zzhzj.zzn(obj, j10);
        if (zzhxaVar.zza()) {
            return zzhxaVar;
        }
        int size = zzhxaVar.size();
        zzhxa zzhxaVarZzh = zzhxaVar.zzh(size == 0 ? 10 : size + size);
        zzhzj.zzo(obj, j10, zzhxaVarZzh);
        return zzhxaVarZzh;
    }
}
