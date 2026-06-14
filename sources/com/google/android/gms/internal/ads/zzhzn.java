package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
final class zzhzn extends IllegalArgumentException {
    zzhzn(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 32 + String.valueOf(i11).length());
        sb2.append("Unpaired surrogate at index ");
        sb2.append(i10);
        sb2.append(" of ");
        sb2.append(i11);
        super(sb2.toString());
    }
}
