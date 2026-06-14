package com.google.android.exoplayer2.util;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class CodecSpecificDataUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f25199a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f25200b = {"", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C"};

    private static int a(byte[] bArr, int i10) {
        int length = bArr.length - f25199a.length;
        while (i10 <= length) {
            if (b(bArr, i10)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private static boolean b(byte[] bArr, int i10) {
        if (bArr.length - i10 <= f25199a.length) {
            return false;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f25199a;
            if (i11 >= bArr2.length) {
                return true;
            }
            if (bArr[i10 + i11] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
    }

    public static String buildAvcCodecString(int i10, int i11, int i12) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public static List<byte[]> buildCea708InitializationData(boolean z10) {
        return Collections.singletonList(z10 ? new byte[]{1} : new byte[]{0});
    }

    public static String buildHevcCodecString(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
        StringBuilder sb2 = new StringBuilder(Util.formatInvariant("hvc1.%s%d.%X.%c%d", f25200b[i10], Integer.valueOf(i11), Integer.valueOf(i12), Character.valueOf(z10 ? 'H' : 'L'), Integer.valueOf(i13)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i14 = 0; i14 < length; i14++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i14])));
        }
        return sb2.toString();
    }

    public static byte[] buildNalUnit(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = f25199a;
        byte[] bArr3 = new byte[bArr2.length + i11];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i10, bArr3, bArr2.length, i11);
        return bArr3;
    }

    public static Pair<Integer, Integer> getVideoResolutionFromMpeg4VideoConfig(byte[] bArr) {
        boolean z10;
        q qVar = new q(bArr);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 3;
            if (i12 >= bArr.length) {
                z10 = false;
                break;
            }
            if (qVar.readUnsignedInt24() == 1 && (bArr[i12] & 240) == 32) {
                z10 = true;
                break;
            }
            qVar.setPosition(qVar.getPosition() - 2);
            i11++;
        }
        Assertions.checkArgument(z10, "Invalid input: VOL not found.");
        p pVar = new p(bArr);
        pVar.skipBits((i11 + 4) * 8);
        pVar.skipBits(1);
        pVar.skipBits(8);
        if (pVar.readBit()) {
            pVar.skipBits(4);
            pVar.skipBits(3);
        }
        if (pVar.readBits(4) == 15) {
            pVar.skipBits(8);
            pVar.skipBits(8);
        }
        if (pVar.readBit()) {
            pVar.skipBits(2);
            pVar.skipBits(1);
            if (pVar.readBit()) {
                pVar.skipBits(79);
            }
        }
        Assertions.checkArgument(pVar.readBits(2) == 0, "Only supports rectangular video object layer shape.");
        Assertions.checkArgument(pVar.readBit());
        int bits = pVar.readBits(16);
        Assertions.checkArgument(pVar.readBit());
        if (pVar.readBit()) {
            Assertions.checkArgument(bits > 0);
            for (int i13 = bits - 1; i13 > 0; i13 >>= 1) {
                i10++;
            }
            pVar.skipBits(i10);
        }
        Assertions.checkArgument(pVar.readBit());
        int bits2 = pVar.readBits(13);
        Assertions.checkArgument(pVar.readBit());
        int bits3 = pVar.readBits(13);
        Assertions.checkArgument(pVar.readBit());
        pVar.skipBits(1);
        return Pair.create(Integer.valueOf(bits2), Integer.valueOf(bits3));
    }

    public static Pair<Integer, Integer> parseAlacAudioSpecificConfig(byte[] bArr) {
        q qVar = new q(bArr);
        qVar.setPosition(9);
        int unsignedByte = qVar.readUnsignedByte();
        qVar.setPosition(20);
        return Pair.create(Integer.valueOf(qVar.readUnsignedIntToInt()), Integer.valueOf(unsignedByte));
    }

    public static boolean parseCea708InitializationData(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    @Nullable
    public static byte[][] splitNalUnits(byte[] bArr) {
        if (!b(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iA = 0;
        do {
            arrayList.add(Integer.valueOf(iA));
            iA = a(bArr, iA + f25199a.length);
        } while (iA != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i10 = 0;
        while (i10 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i10)).intValue();
            int iIntValue2 = (i10 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i10 + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i10] = bArr3;
            i10++;
        }
        return bArr2;
    }
}
