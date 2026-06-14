package io.bidmachine.media3.extractor;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class FlacFrameReader {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f61545a;
    }

    private static boolean a(v vVar, e eVar, int i10) {
        int frameBlockSizeSamplesFromKey = readFrameBlockSizeSamplesFromKey(vVar, i10);
        return frameBlockSizeSamplesFromKey != -1 && frameBlockSizeSamplesFromKey <= eVar.f61660b;
    }

    private static boolean b(v vVar, int i10) {
        return vVar.readUnsignedByte() == Util.crc8(vVar.getData(), i10, vVar.getPosition() - 1, 0);
    }

    private static boolean c(v vVar, e eVar, boolean z10, a aVar) {
        try {
            long utf8EncodedLong = vVar.readUtf8EncodedLong();
            if (!z10) {
                utf8EncodedLong *= (long) eVar.f61660b;
            }
            aVar.f61545a = utf8EncodedLong;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean checkAndReadFrameHeader(v vVar, e eVar, int i10, a aVar) {
        int position = vVar.getPosition();
        long unsignedInt = vVar.readUnsignedInt();
        long j10 = unsignedInt >>> 16;
        if (j10 != i10) {
            return false;
        }
        return f((int) ((unsignedInt >> 4) & 15), eVar) && e((int) ((unsignedInt >> 1) & 7), eVar) && !(((unsignedInt & 1) > 1L ? 1 : ((unsignedInt & 1) == 1L ? 0 : -1)) == 0) && c(vVar, eVar, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(vVar, eVar, (int) ((unsignedInt >> 12) & 15)) && d(vVar, eVar, (int) ((unsignedInt >> 8) & 15)) && b(vVar, position);
    }

    public static boolean checkFrameHeaderFromPeek(e8.f fVar, e eVar, int i10, a aVar) throws IOException {
        long peekPosition = fVar.getPeekPosition();
        byte[] bArr = new byte[2];
        fVar.peekFully(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            fVar.resetPeekPosition();
            fVar.advancePeekPosition((int) (peekPosition - fVar.getPosition()));
            return false;
        }
        v vVar = new v(16);
        System.arraycopy(bArr, 0, vVar.getData(), 0, 2);
        vVar.setLimit(ExtractorUtil.peekToLength(fVar, vVar.getData(), 2, 14));
        fVar.resetPeekPosition();
        fVar.advancePeekPosition((int) (peekPosition - fVar.getPosition()));
        return checkAndReadFrameHeader(vVar, eVar, i10, aVar);
    }

    private static boolean d(v vVar, e eVar, int i10) {
        int i11 = eVar.f61663e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == eVar.f61664f;
        }
        if (i10 == 12) {
            return vVar.readUnsignedByte() * 1000 == i11;
        }
        if (i10 > 14) {
            return false;
        }
        int unsignedShort = vVar.readUnsignedShort();
        if (i10 == 14) {
            unsignedShort *= 10;
        }
        return unsignedShort == i11;
    }

    private static boolean e(int i10, e eVar) {
        return i10 == 0 || i10 == eVar.f61667i;
    }

    private static boolean f(int i10, e eVar) {
        return i10 <= 7 ? i10 == eVar.f61665g - 1 : i10 <= 10 && eVar.f61665g == 2;
    }

    public static long getFirstSampleNumber(e8.f fVar, e eVar) throws IOException {
        fVar.resetPeekPosition();
        fVar.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        fVar.peekFully(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        fVar.advancePeekPosition(2);
        int i10 = z10 ? 7 : 6;
        v vVar = new v(i10);
        vVar.setLimit(ExtractorUtil.peekToLength(fVar, vVar.getData(), 0, i10));
        fVar.resetPeekPosition();
        a aVar = new a();
        if (c(vVar, eVar, z10, aVar)) {
            return aVar.f61545a;
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static int readFrameBlockSizeSamplesFromKey(v vVar, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return vVar.readUnsignedByte() + 1;
            case 7:
                return vVar.readUnsignedShort() + 1;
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
