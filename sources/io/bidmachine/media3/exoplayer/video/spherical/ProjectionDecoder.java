package io.bidmachine.media3.exoplayer.video.spherical;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.exoplayer.video.spherical.Projection;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes9.dex */
final class ProjectionDecoder {
    private static int a(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    private static boolean b(v vVar) {
        vVar.skipBytes(4);
        int i10 = vVar.readInt();
        vVar.setPosition(0);
        return i10 == 1886547818;
    }

    private static Projection.a c(v vVar) {
        int i10 = vVar.readInt();
        if (i10 > 10000) {
            return null;
        }
        float[] fArr = new float[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fArr[i11] = vVar.readFloat();
        }
        int i12 = vVar.readInt();
        if (i12 > 32000) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) i10) * 2.0d) / dLog);
        u uVar = new u(vVar.getData());
        int i13 = 8;
        uVar.setPosition(vVar.getPosition() * 8);
        float[] fArr2 = new float[i12 * 5];
        int i14 = 5;
        int[] iArr = new int[5];
        int i15 = 0;
        int i16 = 0;
        while (i15 < i12) {
            int i17 = 0;
            while (i17 < i14) {
                int iA = iArr[i17] + a(uVar.readBits(iCeil));
                if (iA >= i10 || iA < 0) {
                    return null;
                }
                fArr2[i16] = fArr[iA];
                iArr[i17] = iA;
                i17++;
                i16++;
                i14 = 5;
            }
            i15++;
            i14 = 5;
        }
        uVar.setPosition((uVar.getPosition() + 7) & (-8));
        int i18 = 32;
        int bits = uVar.readBits(32);
        Projection.b[] bVarArr = new Projection.b[bits];
        int i19 = 0;
        while (i19 < bits) {
            int bits2 = uVar.readBits(i13);
            int bits3 = uVar.readBits(i13);
            int bits4 = uVar.readBits(i18);
            if (bits4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) i12) * d10) / dLog);
            float[] fArr3 = new float[bits4 * 3];
            float[] fArr4 = new float[bits4 * 2];
            int iA2 = 0;
            for (int i20 = 0; i20 < bits4; i20++) {
                iA2 += a(uVar.readBits(iCeil2));
                if (iA2 < 0 || iA2 >= i12) {
                    return null;
                }
                int i21 = i20 * 3;
                int i22 = iA2 * 5;
                fArr3[i21] = fArr2[i22];
                fArr3[i21 + 1] = fArr2[i22 + 1];
                fArr3[i21 + 2] = fArr2[i22 + 2];
                int i23 = i20 * 2;
                fArr4[i23] = fArr2[i22 + 3];
                fArr4[i23 + 1] = fArr2[i22 + 4];
            }
            bVarArr[i19] = new Projection.b(bits2, fArr3, fArr4, bits3);
            i19++;
            i18 = 32;
            d10 = 2.0d;
            i13 = 8;
        }
        return new Projection.a(bVarArr);
    }

    private static ArrayList d(v vVar) {
        if (vVar.readUnsignedByte() != 0) {
            return null;
        }
        vVar.skipBytes(7);
        int i10 = vVar.readInt();
        if (i10 == 1684433976) {
            v vVar2 = new v();
            Inflater inflater = new Inflater(true);
            try {
                if (!Util.inflate(vVar, vVar2, inflater)) {
                    return null;
                }
                inflater.end();
                vVar = vVar2;
            } finally {
                inflater.end();
            }
        } else if (i10 != 1918990112) {
            return null;
        }
        return f(vVar);
    }

    @Nullable
    public static Projection decode(byte[] bArr, int i10) {
        ArrayList arrayListE;
        v vVar = new v(bArr);
        try {
            arrayListE = b(vVar) ? e(vVar) : d(vVar);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListE = null;
        }
        if (arrayListE == null) {
            return null;
        }
        int size = arrayListE.size();
        if (size == 1) {
            return new Projection((Projection.a) arrayListE.get(0), i10);
        }
        if (size != 2) {
            return null;
        }
        return new Projection((Projection.a) arrayListE.get(0), (Projection.a) arrayListE.get(1), i10);
    }

    private static ArrayList e(v vVar) {
        int i10;
        vVar.skipBytes(8);
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        while (position < iLimit && (i10 = vVar.readInt() + position) > position && i10 <= iLimit) {
            int i11 = vVar.readInt();
            if (i11 == 2037673328 || i11 == 1836279920) {
                vVar.setLimit(i10);
                return d(vVar);
            }
            vVar.setPosition(i10);
            position = i10;
        }
        return null;
    }

    private static ArrayList f(v vVar) {
        ArrayList arrayList = new ArrayList();
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        while (position < iLimit) {
            int i10 = vVar.readInt() + position;
            if (i10 <= position || i10 > iLimit) {
                return null;
            }
            if (vVar.readInt() == 1835365224) {
                Projection.a aVarC = c(vVar);
                if (aVarC == null) {
                    return null;
                }
                arrayList.add(aVarC);
            }
            vVar.setPosition(i10);
            position = i10;
        }
        return arrayList;
    }
}
