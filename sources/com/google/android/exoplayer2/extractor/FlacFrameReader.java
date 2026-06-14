package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class FlacFrameReader {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f21962a;
    }

    private static boolean a(q qVar, e eVar, int i10) {
        int frameBlockSizeSamplesFromKey = readFrameBlockSizeSamplesFromKey(qVar, i10);
        return frameBlockSizeSamplesFromKey != -1 && frameBlockSizeSamplesFromKey <= eVar.f22048b;
    }

    private static boolean b(q qVar, int i10) {
        return qVar.readUnsignedByte() == Util.crc8(qVar.getData(), i10, qVar.getPosition() - 1, 0);
    }

    private static boolean c(q qVar, e eVar, boolean z10, a aVar) {
        try {
            long utf8EncodedLong = qVar.readUtf8EncodedLong();
            if (!z10) {
                utf8EncodedLong *= (long) eVar.f22048b;
            }
            aVar.f21962a = utf8EncodedLong;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean checkAndReadFrameHeader(q qVar, e eVar, int i10, a aVar) {
        int position = qVar.getPosition();
        long unsignedInt = qVar.readUnsignedInt();
        long j10 = unsignedInt >>> 16;
        if (j10 != i10) {
            return false;
        }
        return f((int) ((unsignedInt >> 4) & 15), eVar) && e((int) ((unsignedInt >> 1) & 7), eVar) && !(((unsignedInt & 1) > 1L ? 1 : ((unsignedInt & 1) == 1L ? 0 : -1)) == 0) && c(qVar, eVar, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(qVar, eVar, (int) ((unsignedInt >> 12) & 15)) && d(qVar, eVar, (int) ((unsignedInt >> 8) & 15)) && b(qVar, position);
    }

    public static boolean checkFrameHeaderFromPeek(l2.g gVar, e eVar, int i10, a aVar) throws IOException {
        long peekPosition = gVar.getPeekPosition();
        byte[] bArr = new byte[2];
        gVar.peekFully(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            gVar.resetPeekPosition();
            gVar.advancePeekPosition((int) (peekPosition - gVar.getPosition()));
            return false;
        }
        q qVar = new q(16);
        System.arraycopy(bArr, 0, qVar.getData(), 0, 2);
        qVar.setLimit(ExtractorUtil.peekToLength(gVar, qVar.getData(), 2, 14));
        gVar.resetPeekPosition();
        gVar.advancePeekPosition((int) (peekPosition - gVar.getPosition()));
        return checkAndReadFrameHeader(qVar, eVar, i10, aVar);
    }

    private static boolean d(q qVar, e eVar, int i10) {
        int i11 = eVar.f22051e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == eVar.f22052f;
        }
        if (i10 == 12) {
            return qVar.readUnsignedByte() * 1000 == i11;
        }
        if (i10 > 14) {
            return false;
        }
        int unsignedShort = qVar.readUnsignedShort();
        if (i10 == 14) {
            unsignedShort *= 10;
        }
        return unsignedShort == i11;
    }

    private static boolean e(int i10, e eVar) {
        return i10 == 0 || i10 == eVar.f22055i;
    }

    private static boolean f(int i10, e eVar) {
        return i10 <= 7 ? i10 == eVar.f22053g - 1 : i10 <= 10 && eVar.f22053g == 2;
    }

    public static long getFirstSampleNumber(l2.g gVar, e eVar) throws IOException {
        gVar.resetPeekPosition();
        gVar.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        gVar.peekFully(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        gVar.advancePeekPosition(2);
        int i10 = z10 ? 7 : 6;
        q qVar = new q(i10);
        qVar.setLimit(ExtractorUtil.peekToLength(gVar, qVar.getData(), 0, i10));
        gVar.resetPeekPosition();
        a aVar = new a();
        if (c(qVar, eVar, z10, aVar)) {
            return aVar.f21962a;
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static int readFrameBlockSizeSamplesFromKey(q qVar, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return qVar.readUnsignedByte() + 1;
            case 7:
                return qVar.readUnsignedShort() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
