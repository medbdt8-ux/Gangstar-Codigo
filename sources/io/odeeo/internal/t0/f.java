package io.odeeo.internal.t0;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.s0.u;
import io.odeeo.internal.s0.x;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f75173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f75177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f75178f;

    public f(List<byte[]> list, int i10, int i11, int i12, float f10, @Nullable String str) {
        this.f75173a = list;
        this.f75174b = i10;
        this.f75175c = i11;
        this.f75176d = i12;
        this.f75177e = f10;
        this.f75178f = str;
    }

    public static f parse(x xVar) throws g0 {
        int i10;
        int i11;
        try {
            xVar.skipBytes(21);
            int unsignedByte = xVar.readUnsignedByte() & 3;
            int unsignedByte2 = xVar.readUnsignedByte();
            int position = xVar.getPosition();
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < unsignedByte2; i14++) {
                xVar.skipBytes(1);
                int unsignedShort = xVar.readUnsignedShort();
                for (int i15 = 0; i15 < unsignedShort; i15++) {
                    int unsignedShort2 = xVar.readUnsignedShort();
                    i13 += unsignedShort2 + 4;
                    xVar.skipBytes(unsignedShort2);
                }
            }
            xVar.setPosition(position);
            byte[] bArr = new byte[i13];
            int i16 = -1;
            int i17 = -1;
            float f10 = 1.0f;
            String strBuildHevcCodecString = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < unsignedByte2) {
                int unsignedByte3 = xVar.readUnsignedByte() & 127;
                int unsignedShort3 = xVar.readUnsignedShort();
                int i20 = i12;
                while (i20 < unsignedShort3) {
                    int unsignedShort4 = xVar.readUnsignedShort();
                    byte[] bArr2 = u.f74946a;
                    int i21 = unsignedByte2;
                    System.arraycopy(bArr2, i12, bArr, i19, bArr2.length);
                    int length = i19 + bArr2.length;
                    System.arraycopy(xVar.getData(), xVar.getPosition(), bArr, length, unsignedShort4);
                    if (unsignedByte3 == 33 && i20 == 0) {
                        u.a h265SpsNalUnit = u.parseH265SpsNalUnit(bArr, length, length + unsignedShort4);
                        int i22 = h265SpsNalUnit.f74957h;
                        i17 = h265SpsNalUnit.f74958i;
                        f10 = h265SpsNalUnit.f74959j;
                        i10 = unsignedByte3;
                        i11 = unsignedShort3;
                        i16 = i22;
                        strBuildHevcCodecString = io.odeeo.internal.s0.e.buildHevcCodecString(h265SpsNalUnit.f74950a, h265SpsNalUnit.f74951b, h265SpsNalUnit.f74952c, h265SpsNalUnit.f74953d, h265SpsNalUnit.f74954e, h265SpsNalUnit.f74955f);
                    } else {
                        i10 = unsignedByte3;
                        i11 = unsignedShort3;
                    }
                    i19 = length + unsignedShort4;
                    xVar.skipBytes(unsignedShort4);
                    i20++;
                    unsignedByte2 = i21;
                    unsignedByte3 = i10;
                    unsignedShort3 = i11;
                    i12 = 0;
                }
                i18++;
                i12 = 0;
            }
            return new f(i13 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), unsignedByte + 1, i16, i17, f10, strBuildHevcCodecString);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw g0.createForMalformedContainer("Error parsing HEVC config", e10);
        }
    }
}
