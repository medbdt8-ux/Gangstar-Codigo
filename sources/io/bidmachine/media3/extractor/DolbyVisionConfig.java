package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
public final class DolbyVisionConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61529c;

    private DolbyVisionConfig(int i10, int i11, String str) {
        this.f61527a = i10;
        this.f61528b = i11;
        this.f61529c = str;
    }

    @Nullable
    public static DolbyVisionConfig parse(v vVar) {
        String str;
        vVar.skipBytes(2);
        int unsignedByte = vVar.readUnsignedByte();
        int i10 = unsignedByte >> 1;
        int unsignedByte2 = ((vVar.readUnsignedByte() >> 3) & 31) | ((unsignedByte & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 8) {
            str = "dvhe";
        } else if (i10 == 9) {
            str = "dvav";
        } else {
            if (i10 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(i10 < 10 ? ".0" : ".");
        sb2.append(i10);
        sb2.append(unsignedByte2 < 10 ? ".0" : ".");
        sb2.append(unsignedByte2);
        return new DolbyVisionConfig(i10, unsignedByte2, sb2.toString());
    }
}
