package com.google.android.exoplayer2.extractor;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.ironsource.C3411b4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import l2.p;

/* JADX INFO: loaded from: classes5.dex */
public final class VorbisUtil {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long[] f21966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21967d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f21968e;

        public a(int i10, int i11, long[] jArr, int i12, boolean z10) {
            this.f21964a = i10;
            this.f21965b = i11;
            this.f21966c = jArr;
            this.f21967d = i12;
            this.f21968e = z10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f21970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21971c;

        public b(String str, String[] strArr, int i10) {
            this.f21969a = str;
            this.f21970b = strArr;
            this.f21971c = i10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f21972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21975d;

        public c(boolean z10, int i10, int i11, int i12) {
            this.f21972a = z10;
            this.f21973b = i10;
            this.f21974c = i11;
            this.f21975d = i12;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21978c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21979d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21980e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f21981f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f21982g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f21983h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f21984i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f21985j;

        public d(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, byte[] bArr) {
            this.f21976a = i10;
            this.f21977b = i11;
            this.f21978c = i12;
            this.f21979d = i13;
            this.f21980e = i14;
            this.f21981f = i15;
            this.f21982g = i16;
            this.f21983h = i17;
            this.f21984i = z10;
            this.f21985j = bArr;
        }
    }

    private static long a(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    private static a b(p pVar) throws ParserException {
        if (pVar.readBits(24) != 5653314) {
            throw ParserException.createForMalformedContainer("expected code book to start with [0x56, 0x43, 0x42] at " + pVar.getPosition(), null);
        }
        int bits = pVar.readBits(16);
        int bits2 = pVar.readBits(24);
        long[] jArr = new long[bits2];
        boolean bit = pVar.readBit();
        long jA = 0;
        if (bit) {
            int bits3 = pVar.readBits(5) + 1;
            int i10 = 0;
            while (i10 < bits2) {
                int bits4 = pVar.readBits(iLog(bits2 - i10));
                for (int i11 = 0; i11 < bits4 && i10 < bits2; i11++) {
                    jArr[i10] = bits3;
                    i10++;
                }
                bits3++;
            }
        } else {
            boolean bit2 = pVar.readBit();
            for (int i12 = 0; i12 < bits2; i12++) {
                if (!bit2) {
                    jArr[i12] = pVar.readBits(5) + 1;
                } else if (pVar.readBit()) {
                    jArr[i12] = pVar.readBits(5) + 1;
                } else {
                    jArr[i12] = 0;
                }
            }
        }
        int bits5 = pVar.readBits(4);
        if (bits5 > 2) {
            throw ParserException.createForMalformedContainer("lookup type greater than 2 not decodable: " + bits5, null);
        }
        if (bits5 == 1 || bits5 == 2) {
            pVar.skipBits(32);
            pVar.skipBits(32);
            int bits6 = pVar.readBits(4) + 1;
            pVar.skipBits(1);
            if (bits5 != 1) {
                jA = ((long) bits2) * ((long) bits);
            } else if (bits != 0) {
                jA = a(bits2, bits);
            }
            pVar.skipBits((int) (jA * ((long) bits6)));
        }
        return new a(bits, bits2, jArr, bits5, bit);
    }

    private static void c(p pVar) throws ParserException {
        int bits = pVar.readBits(6) + 1;
        for (int i10 = 0; i10 < bits; i10++) {
            int bits2 = pVar.readBits(16);
            if (bits2 == 0) {
                pVar.skipBits(8);
                pVar.skipBits(16);
                pVar.skipBits(16);
                pVar.skipBits(6);
                pVar.skipBits(8);
                int bits3 = pVar.readBits(4) + 1;
                for (int i11 = 0; i11 < bits3; i11++) {
                    pVar.skipBits(8);
                }
            } else {
                if (bits2 != 1) {
                    throw ParserException.createForMalformedContainer("floor type greater than 1 not decodable: " + bits2, null);
                }
                int bits4 = pVar.readBits(5);
                int[] iArr = new int[bits4];
                int i12 = -1;
                for (int i13 = 0; i13 < bits4; i13++) {
                    int bits5 = pVar.readBits(4);
                    iArr[i13] = bits5;
                    if (bits5 > i12) {
                        i12 = bits5;
                    }
                }
                int i14 = i12 + 1;
                int[] iArr2 = new int[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    iArr2[i15] = pVar.readBits(3) + 1;
                    int bits6 = pVar.readBits(2);
                    if (bits6 > 0) {
                        pVar.skipBits(8);
                    }
                    for (int i16 = 0; i16 < (1 << bits6); i16++) {
                        pVar.skipBits(8);
                    }
                }
                pVar.skipBits(2);
                int bits7 = pVar.readBits(4);
                int i17 = 0;
                int i18 = 0;
                for (int i19 = 0; i19 < bits4; i19++) {
                    i17 += iArr2[iArr[i19]];
                    while (i18 < i17) {
                        pVar.skipBits(bits7);
                        i18++;
                    }
                }
            }
        }
    }

    private static void d(int i10, p pVar) throws ParserException {
        int bits = pVar.readBits(6) + 1;
        for (int i11 = 0; i11 < bits; i11++) {
            int bits2 = pVar.readBits(16);
            if (bits2 != 0) {
                Log.e("VorbisUtil", "mapping type other than 0 not supported: " + bits2);
            } else {
                int bits3 = pVar.readBit() ? pVar.readBits(4) + 1 : 1;
                if (pVar.readBit()) {
                    int bits4 = pVar.readBits(8) + 1;
                    for (int i12 = 0; i12 < bits4; i12++) {
                        int i13 = i10 - 1;
                        pVar.skipBits(iLog(i13));
                        pVar.skipBits(iLog(i13));
                    }
                }
                if (pVar.readBits(2) != 0) {
                    throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (bits3 > 1) {
                    for (int i14 = 0; i14 < i10; i14++) {
                        pVar.skipBits(4);
                    }
                }
                for (int i15 = 0; i15 < bits3; i15++) {
                    pVar.skipBits(8);
                    pVar.skipBits(8);
                    pVar.skipBits(8);
                }
            }
        }
    }

    private static c[] e(p pVar) {
        int bits = pVar.readBits(6) + 1;
        c[] cVarArr = new c[bits];
        for (int i10 = 0; i10 < bits; i10++) {
            cVarArr[i10] = new c(pVar.readBit(), pVar.readBits(16), pVar.readBits(16), pVar.readBits(8));
        }
        return cVarArr;
    }

    private static void f(p pVar) throws ParserException {
        int bits = pVar.readBits(6) + 1;
        for (int i10 = 0; i10 < bits; i10++) {
            if (pVar.readBits(16) > 2) {
                throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
            }
            pVar.skipBits(24);
            pVar.skipBits(24);
            pVar.skipBits(24);
            int bits2 = pVar.readBits(6) + 1;
            pVar.skipBits(8);
            int[] iArr = new int[bits2];
            for (int i11 = 0; i11 < bits2; i11++) {
                iArr[i11] = ((pVar.readBit() ? pVar.readBits(5) : 0) * 8) + pVar.readBits(3);
            }
            for (int i12 = 0; i12 < bits2; i12++) {
                for (int i13 = 0; i13 < 8; i13++) {
                    if ((iArr[i12] & (1 << i13)) != 0) {
                        pVar.skipBits(8);
                    }
                }
            }
        }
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
    public static Metadata parseVorbisComments(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            String[] strArrSplitAtFirst = Util.splitAtFirst(str, C3411b4.j.f36696b);
            if (strArrSplitAtFirst.length != 2) {
                Log.w("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrSplitAtFirst[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.fromPictureBlock(new q(Base64.decode(strArrSplitAtFirst[1], 0))));
                } catch (RuntimeException e10) {
                    Log.w("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new VorbisComment(strArrSplitAtFirst[0], strArrSplitAtFirst[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static b readVorbisCommentHeader(q qVar) throws ParserException {
        return readVorbisCommentHeader(qVar, true, true);
    }

    public static d readVorbisIdentificationHeader(q qVar) throws ParserException {
        verifyVorbisHeaderCapturePattern(1, qVar, false);
        int littleEndianUnsignedIntToInt = qVar.readLittleEndianUnsignedIntToInt();
        int unsignedByte = qVar.readUnsignedByte();
        int littleEndianUnsignedIntToInt2 = qVar.readLittleEndianUnsignedIntToInt();
        int littleEndianInt = qVar.readLittleEndianInt();
        if (littleEndianInt <= 0) {
            littleEndianInt = -1;
        }
        int littleEndianInt2 = qVar.readLittleEndianInt();
        if (littleEndianInt2 <= 0) {
            littleEndianInt2 = -1;
        }
        int littleEndianInt3 = qVar.readLittleEndianInt();
        if (littleEndianInt3 <= 0) {
            littleEndianInt3 = -1;
        }
        int unsignedByte2 = qVar.readUnsignedByte();
        return new d(littleEndianUnsignedIntToInt, unsignedByte, littleEndianUnsignedIntToInt2, littleEndianInt, littleEndianInt2, littleEndianInt3, (int) Math.pow(2.0d, unsignedByte2 & 15), (int) Math.pow(2.0d, (unsignedByte2 & 240) >> 4), (qVar.readUnsignedByte() & 1) > 0, Arrays.copyOf(qVar.getData(), qVar.limit()));
    }

    public static c[] readVorbisModes(q qVar, int i10) throws ParserException {
        verifyVorbisHeaderCapturePattern(5, qVar, false);
        int unsignedByte = qVar.readUnsignedByte() + 1;
        p pVar = new p(qVar.getData());
        pVar.skipBits(qVar.getPosition() * 8);
        for (int i11 = 0; i11 < unsignedByte; i11++) {
            b(pVar);
        }
        int bits = pVar.readBits(6) + 1;
        for (int i12 = 0; i12 < bits; i12++) {
            if (pVar.readBits(16) != 0) {
                throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
            }
        }
        c(pVar);
        f(pVar);
        d(i10, pVar);
        c[] cVarArrE = e(pVar);
        if (pVar.readBit()) {
            return cVarArrE;
        }
        throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
    }

    public static boolean verifyVorbisHeaderCapturePattern(int i10, q qVar, boolean z10) throws ParserException {
        if (qVar.bytesLeft() < 7) {
            if (z10) {
                return false;
            }
            throw ParserException.createForMalformedContainer("too short header: " + qVar.bytesLeft(), null);
        }
        if (qVar.readUnsignedByte() != i10) {
            if (z10) {
                return false;
            }
            throw ParserException.createForMalformedContainer("expected header type " + Integer.toHexString(i10), null);
        }
        if (qVar.readUnsignedByte() == 118 && qVar.readUnsignedByte() == 111 && qVar.readUnsignedByte() == 114 && qVar.readUnsignedByte() == 98 && qVar.readUnsignedByte() == 105 && qVar.readUnsignedByte() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
    }

    public static b readVorbisCommentHeader(q qVar, boolean z10, boolean z11) throws ParserException {
        if (z10) {
            verifyVorbisHeaderCapturePattern(3, qVar, false);
        }
        String string = qVar.readString((int) qVar.readLittleEndianUnsignedInt());
        int length = string.length();
        long littleEndianUnsignedInt = qVar.readLittleEndianUnsignedInt();
        String[] strArr = new String[(int) littleEndianUnsignedInt];
        int length2 = length + 15;
        for (int i10 = 0; i10 < littleEndianUnsignedInt; i10++) {
            String string2 = qVar.readString((int) qVar.readLittleEndianUnsignedInt());
            strArr[i10] = string2;
            length2 = length2 + 4 + string2.length();
        }
        if (z11 && (qVar.readUnsignedByte() & 1) == 0) {
            throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new b(string, strArr, length2 + 1);
    }
}
