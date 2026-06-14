package com.google.android.exoplayer2.video;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DolbyVisionConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25404c;

    private DolbyVisionConfig(int i10, int i11, String str) {
        this.f25402a = i10;
        this.f25403b = i11;
        this.f25404c = str;
    }

    @Nullable
    public static DolbyVisionConfig parse(com.google.android.exoplayer2.util.q qVar) {
        String str;
        qVar.skipBytes(2);
        int unsignedByte = qVar.readUnsignedByte();
        int i10 = unsignedByte >> 1;
        int unsignedByte2 = ((qVar.readUnsignedByte() >> 3) & 31) | ((unsignedByte & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7) {
            str = "dvhe";
        } else if (i10 == 8) {
            str = "hev1";
        } else {
            if (i10 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i10);
        sb2.append(unsignedByte2 >= 10 ? "." : ".0");
        sb2.append(unsignedByte2);
        return new DolbyVisionConfig(i10, unsignedByte2, sb2.toString());
    }
}
