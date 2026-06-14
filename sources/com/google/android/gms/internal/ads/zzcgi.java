package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzcgi extends zzgq {
    public zzcgi(int i10, Map map, zzgf zzgfVar, int i11) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 15);
        sb2.append("Response code: ");
        sb2.append(i10);
        super(sb2.toString(), zzgfVar, 2000, i11);
    }
}
