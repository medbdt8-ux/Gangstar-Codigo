package io.bidmachine.media3.extractor;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.ironsource.C3411b4;
import e8.q;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.metadata.flac.PictureFrame;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class VorbisUtil {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f61576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f61577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61578c;

        public a(String str, String[] strArr, int i10) {
            this.f61576a = str;
            this.f61577b = strArr;
            this.f61578c = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f61579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61582d;

        public b(boolean z10, int i10, int i11, int i12) {
            this.f61579a = z10;
            this.f61580b = i10;
            this.f61581c = i11;
            this.f61582d = i12;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61586d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f61587e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f61588f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f61589g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f61590h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f61591i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f61592j;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, byte[] bArr) {
            this.f61583a = i10;
            this.f61584b = i11;
            this.f61585c = i12;
            this.f61586d = i13;
            this.f61587e = i14;
            this.f61588f = i15;
            this.f61589g = i16;
            this.f61590h = i17;
            this.f61591i = z10;
            this.f61592j = bArr;
        }
    }

    private static long a(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    private static void b(q qVar) throws ParserException {
        int bits = qVar.readBits(6) + 1;
        for (int i10 = 0; i10 < bits; i10++) {
            int bits2 = qVar.readBits(16);
            if (bits2 == 0) {
                qVar.skipBits(8);
                qVar.skipBits(16);
                qVar.skipBits(16);
                qVar.skipBits(6);
                qVar.skipBits(8);
                int bits3 = qVar.readBits(4) + 1;
                for (int i11 = 0; i11 < bits3; i11++) {
                    qVar.skipBits(8);
                }
            } else {
                if (bits2 != 1) {
                    throw ParserException.createForMalformedContainer("floor type greater than 1 not decodable: " + bits2, null);
                }
                int bits4 = qVar.readBits(5);
                int[] iArr = new int[bits4];
                int i12 = -1;
                for (int i13 = 0; i13 < bits4; i13++) {
                    int bits5 = qVar.readBits(4);
                    iArr[i13] = bits5;
                    if (bits5 > i12) {
                        i12 = bits5;
                    }
                }
                int i14 = i12 + 1;
                int[] iArr2 = new int[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    iArr2[i15] = qVar.readBits(3) + 1;
                    int bits6 = qVar.readBits(2);
                    if (bits6 > 0) {
                        qVar.skipBits(8);
                    }
                    for (int i16 = 0; i16 < (1 << bits6); i16++) {
                        qVar.skipBits(8);
                    }
                }
                qVar.skipBits(2);
                int bits7 = qVar.readBits(4);
                int i17 = 0;
                int i18 = 0;
                for (int i19 = 0; i19 < bits4; i19++) {
                    i17 += iArr2[iArr[i19]];
                    while (i18 < i17) {
                        qVar.skipBits(bits7);
                        i18++;
                    }
                }
            }
        }
    }

    private static void c(int i10, q qVar) throws ParserException {
        int bits = qVar.readBits(6) + 1;
        for (int i11 = 0; i11 < bits; i11++) {
            int bits2 = qVar.readBits(16);
            if (bits2 != 0) {
                Log.e("VorbisUtil", "mapping type other than 0 not supported: " + bits2);
            } else {
                int bits3 = qVar.readBit() ? qVar.readBits(4) + 1 : 1;
                if (qVar.readBit()) {
                    int bits4 = qVar.readBits(8) + 1;
                    for (int i12 = 0; i12 < bits4; i12++) {
                        int i13 = i10 - 1;
                        qVar.skipBits(iLog(i13));
                        qVar.skipBits(iLog(i13));
                    }
                }
                if (qVar.readBits(2) != 0) {
                    throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (bits3 > 1) {
                    for (int i14 = 0; i14 < i10; i14++) {
                        qVar.skipBits(4);
                    }
                }
                for (int i15 = 0; i15 < bits3; i15++) {
                    qVar.skipBits(8);
                    qVar.skipBits(8);
                    qVar.skipBits(8);
                }
            }
        }
    }

    private static b[] d(q qVar) {
        int bits = qVar.readBits(6) + 1;
        b[] bVarArr = new b[bits];
        for (int i10 = 0; i10 < bits; i10++) {
            bVarArr[i10] = new b(qVar.readBit(), qVar.readBits(16), qVar.readBits(16), qVar.readBits(8));
        }
        return bVarArr;
    }

    private static void e(q qVar) throws ParserException {
        int bits = qVar.readBits(6) + 1;
        for (int i10 = 0; i10 < bits; i10++) {
            if (qVar.readBits(16) > 2) {
                throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
            }
            qVar.skipBits(24);
            qVar.skipBits(24);
            qVar.skipBits(24);
            int bits2 = qVar.readBits(6) + 1;
            qVar.skipBits(8);
            int[] iArr = new int[bits2];
            for (int i11 = 0; i11 < bits2; i11++) {
                iArr[i11] = ((qVar.readBit() ? qVar.readBits(5) : 0) * 8) + qVar.readBits(3);
            }
            for (int i12 = 0; i12 < bits2; i12++) {
                for (int i13 = 0; i13 < 8; i13++) {
                    if ((iArr[i12] & (1 << i13)) != 0) {
                        qVar.skipBits(8);
                    }
                }
            }
        }
    }

    private static void f(q qVar) throws ParserException {
        if (qVar.readBits(24) != 5653314) {
            throw ParserException.createForMalformedContainer("expected code book to start with [0x56, 0x43, 0x42] at " + qVar.getPosition(), null);
        }
        int bits = qVar.readBits(16);
        int bits2 = qVar.readBits(24);
        int bits3 = 0;
        if (qVar.readBit()) {
            qVar.skipBits(5);
            while (bits3 < bits2) {
                bits3 += qVar.readBits(iLog(bits2 - bits3));
            }
        } else {
            boolean bit = qVar.readBit();
            while (bits3 < bits2) {
                if (!bit) {
                    qVar.skipBits(5);
                } else if (qVar.readBit()) {
                    qVar.skipBits(5);
                }
                bits3++;
            }
        }
        int bits4 = qVar.readBits(4);
        if (bits4 > 2) {
            throw ParserException.createForMalformedContainer("lookup type greater than 2 not decodable: " + bits4, null);
        }
        if (bits4 == 1 || bits4 == 2) {
            qVar.skipBits(32);
            qVar.skipBits(32);
            int bits5 = qVar.readBits(4) + 1;
            qVar.skipBits(1);
            qVar.skipBits((int) ((bits4 == 1 ? bits != 0 ? a(bits2, bits) : 0L : ((long) bits) * ((long) bits2)) * ((long) bits5)));
        }
    }

    @Nullable
    public static int[] getVorbisToAndroidChannelLayoutMapping(int i10) {
        if (i10 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i10 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i10 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i10 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i10 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int iLog(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    @Nullable
    public static r parseVorbisComments(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            String[] strArrSplitAtFirst = Util.splitAtFirst(str, C3411b4.j.f36696b);
            if (strArrSplitAtFirst.length != 2) {
                Log.w("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrSplitAtFirst[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.fromPictureBlock(new v(Base64.decode(strArrSplitAtFirst[1], 0))));
                } catch (RuntimeException e10) {
                    Log.w("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new t8.a(strArrSplitAtFirst[0], strArrSplitAtFirst[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new r(arrayList);
    }

    public static ImmutableList<byte[]> parseVorbisCsdFromEsdsInitializationData(byte[] bArr) {
        v vVar = new v(bArr);
        vVar.skipBytes(1);
        int i10 = 0;
        while (vVar.bytesLeft() > 0 && vVar.peekUnsignedByte() == 255) {
            i10 += 255;
            vVar.skipBytes(1);
        }
        int unsignedByte = i10 + vVar.readUnsignedByte();
        int i11 = 0;
        while (vVar.bytesLeft() > 0 && vVar.peekUnsignedByte() == 255) {
            i11 += 255;
            vVar.skipBytes(1);
        }
        int unsignedByte2 = i11 + vVar.readUnsignedByte();
        byte[] bArr2 = new byte[unsignedByte];
        int position = vVar.getPosition();
        System.arraycopy(bArr, position, bArr2, 0, unsignedByte);
        int i12 = position + unsignedByte + unsignedByte2;
        int length = bArr.length - i12;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i12, bArr3, 0, length);
        return ImmutableList.of(bArr2, bArr3);
    }

    public static a readVorbisCommentHeader(v vVar) throws ParserException {
        return readVorbisCommentHeader(vVar, true, true);
    }

    public static c readVorbisIdentificationHeader(v vVar) throws ParserException {
        verifyVorbisHeaderCapturePattern(1, vVar, false);
        int littleEndianUnsignedIntToInt = vVar.readLittleEndianUnsignedIntToInt();
        int unsignedByte = vVar.readUnsignedByte();
        int littleEndianUnsignedIntToInt2 = vVar.readLittleEndianUnsignedIntToInt();
        int littleEndianInt = vVar.readLittleEndianInt();
        if (littleEndianInt <= 0) {
            littleEndianInt = -1;
        }
        int littleEndianInt2 = vVar.readLittleEndianInt();
        if (littleEndianInt2 <= 0) {
            littleEndianInt2 = -1;
        }
        int littleEndianInt3 = vVar.readLittleEndianInt();
        if (littleEndianInt3 <= 0) {
            littleEndianInt3 = -1;
        }
        int unsignedByte2 = vVar.readUnsignedByte();
        return new c(littleEndianUnsignedIntToInt, unsignedByte, littleEndianUnsignedIntToInt2, littleEndianInt, littleEndianInt2, littleEndianInt3, (int) Math.pow(2.0d, unsignedByte2 & 15), (int) Math.pow(2.0d, (unsignedByte2 & 240) >> 4), (vVar.readUnsignedByte() & 1) > 0, Arrays.copyOf(vVar.getData(), vVar.limit()));
    }

    public static b[] readVorbisModes(v vVar, int i10) throws ParserException {
        verifyVorbisHeaderCapturePattern(5, vVar, false);
        int unsignedByte = vVar.readUnsignedByte() + 1;
        q qVar = new q(vVar.getData());
        qVar.skipBits(vVar.getPosition() * 8);
        for (int i11 = 0; i11 < unsignedByte; i11++) {
            f(qVar);
        }
        int bits = qVar.readBits(6) + 1;
        for (int i12 = 0; i12 < bits; i12++) {
            if (qVar.readBits(16) != 0) {
                throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
            }
        }
        b(qVar);
        e(qVar);
        c(i10, qVar);
        b[] bVarArrD = d(qVar);
        if (qVar.readBit()) {
            return bVarArrD;
        }
        throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
    }

    public static boolean verifyVorbisHeaderCapturePattern(int i10, v vVar, boolean z10) throws ParserException {
        if (vVar.bytesLeft() < 7) {
            if (z10) {
                return false;
            }
            throw ParserException.createForMalformedContainer("too short header: " + vVar.bytesLeft(), null);
        }
        if (vVar.readUnsignedByte() != i10) {
            if (z10) {
                return false;
            }
            throw ParserException.createForMalformedContainer("expected header type " + Integer.toHexString(i10), null);
        }
        if (vVar.readUnsignedByte() == 118 && vVar.readUnsignedByte() == 111 && vVar.readUnsignedByte() == 114 && vVar.readUnsignedByte() == 98 && vVar.readUnsignedByte() == 105 && vVar.readUnsignedByte() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
    }

    public static a readVorbisCommentHeader(v vVar, boolean z10, boolean z11) throws ParserException {
        if (z10) {
            verifyVorbisHeaderCapturePattern(3, vVar, false);
        }
        String string = vVar.readString((int) vVar.readLittleEndianUnsignedInt());
        int length = string.length();
        long littleEndianUnsignedInt = vVar.readLittleEndianUnsignedInt();
        String[] strArr = new String[(int) littleEndianUnsignedInt];
        int length2 = length + 15;
        for (int i10 = 0; i10 < littleEndianUnsignedInt; i10++) {
            String string2 = vVar.readString((int) vVar.readLittleEndianUnsignedInt());
            strArr[i10] = string2;
            length2 = length2 + 4 + string2.length();
        }
        if (z11 && (vVar.readUnsignedByte() & 1) == 0) {
            throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new a(string, strArr, length2 + 1);
    }
}
