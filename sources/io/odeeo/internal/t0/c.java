package io.odeeo.internal.t0;

import androidx.annotation.Nullable;
import io.odeeo.internal.s0.x;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75148c;

    public c(int i10, int i11, String str) {
        this.f75146a = i10;
        this.f75147b = i11;
        this.f75148c = str;
    }

    @Nullable
    public static c parse(x xVar) {
        String str;
        xVar.skipBytes(2);
        int unsignedByte = xVar.readUnsignedByte();
        int i10 = unsignedByte >> 1;
        int unsignedByte2 = ((xVar.readUnsignedByte() >> 3) & 31) | ((unsignedByte & 1) << 5);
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
        return new c(i10, unsignedByte2, sb2.toString());
    }
}
