package io.odeeo.internal.u0;

import androidx.annotation.Nullable;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.w;
import io.odeeo.internal.s0.x;
import io.odeeo.internal.u0.e;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes10.dex */
public final class f {
    public static int a(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    @Nullable
    public static e.a b(x xVar) {
        int i10 = xVar.readInt();
        if (i10 > 10000) {
            return null;
        }
        float[] fArr = new float[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fArr[i11] = xVar.readFloat();
        }
        int i12 = xVar.readInt();
        if (i12 > 32000) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) i10) * 2.0d) / dLog);
        w wVar = new w(xVar.getData());
        int i13 = 8;
        wVar.setPosition(xVar.getPosition() * 8);
        float[] fArr2 = new float[i12 * 5];
        int i14 = 5;
        int[] iArr = new int[5];
        int i15 = 0;
        int i16 = 0;
        while (i15 < i12) {
            int i17 = 0;
            while (i17 < i14) {
                int iA = iArr[i17] + a(wVar.readBits(iCeil));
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
        wVar.setPosition((wVar.getPosition() + 7) & (-8));
        int i18 = 32;
        int bits = wVar.readBits(32);
        e.b[] bVarArr = new e.b[bits];
        int i19 = 0;
        while (i19 < bits) {
            int bits2 = wVar.readBits(i13);
            int bits3 = wVar.readBits(i13);
            int bits4 = wVar.readBits(i18);
            if (bits4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) i12) * d10) / dLog);
            float[] fArr3 = new float[bits4 * 3];
            float[] fArr4 = new float[bits4 * 2];
            int iA2 = 0;
            for (int i20 = 0; i20 < bits4; i20++) {
                iA2 += a(wVar.readBits(iCeil2));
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
            bVarArr[i19] = new e.b(bits2, fArr3, fArr4, bits3);
            i19++;
            i18 = 32;
            d10 = 2.0d;
            i13 = 8;
        }
        return new e.a(bVarArr);
    }

    @Nullable
    public static ArrayList<e.a> c(x xVar) {
        if (xVar.readUnsignedByte() != 0) {
            return null;
        }
        xVar.skipBytes(7);
        int i10 = xVar.readInt();
        if (i10 == 1684433976) {
            x xVar2 = new x();
            Inflater inflater = new Inflater(true);
            try {
                if (!g0.inflate(xVar, xVar2, inflater)) {
                    return null;
                }
                inflater.end();
                xVar = xVar2;
            } finally {
                inflater.end();
            }
        } else if (i10 != 1918990112) {
            return null;
        }
        return e(xVar);
    }

    @Nullable
    public static ArrayList<e.a> d(x xVar) {
        int i10;
        xVar.skipBytes(8);
        int position = xVar.getPosition();
        int iLimit = xVar.limit();
        while (position < iLimit && (i10 = xVar.readInt() + position) > position && i10 <= iLimit) {
            int i11 = xVar.readInt();
            if (i11 == 2037673328 || i11 == 1836279920) {
                xVar.setLimit(i10);
                return c(xVar);
            }
            xVar.setPosition(i10);
            position = i10;
        }
        return null;
    }

    @Nullable
    public static e decode(byte[] bArr, int i10) {
        ArrayList<e.a> arrayListD;
        x xVar = new x(bArr);
        try {
            arrayListD = a(xVar) ? d(xVar) : c(xVar);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListD = null;
        }
        if (arrayListD == null) {
            return null;
        }
        int size = arrayListD.size();
        if (size == 1) {
            return new e(arrayListD.get(0), i10);
        }
        if (size != 2) {
            return null;
        }
        return new e(arrayListD.get(0), arrayListD.get(1), i10);
    }

    @Nullable
    public static ArrayList<e.a> e(x xVar) {
        ArrayList<e.a> arrayList = new ArrayList<>();
        int position = xVar.getPosition();
        int iLimit = xVar.limit();
        while (position < iLimit) {
            int i10 = xVar.readInt() + position;
            if (i10 <= position || i10 > iLimit) {
                return null;
            }
            if (xVar.readInt() == 1835365224) {
                e.a aVarB = b(xVar);
                if (aVarB == null) {
                    return null;
                }
                arrayList.add(aVarB);
            }
            xVar.setPosition(i10);
            position = i10;
        }
        return arrayList;
    }

    public static boolean a(x xVar) {
        xVar.skipBytes(4);
        int i10 = xVar.readInt();
        xVar.setPosition(0);
        return i10 == 1886547818;
    }
}
