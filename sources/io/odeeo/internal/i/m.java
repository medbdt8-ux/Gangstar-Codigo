package io.odeeo.internal.i;

import io.odeeo.internal.d.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f72538a;
    }

    public static boolean a(int i10, p pVar) {
        return i10 == 0 || i10 == pVar.f72550i;
    }

    public static boolean b(int i10, p pVar) {
        return i10 <= 7 ? i10 == pVar.f72548g - 1 : i10 <= 10 && pVar.f72548g == 2;
    }

    public static boolean checkAndReadFrameHeader(io.odeeo.internal.s0.x xVar, p pVar, int i10, a aVar) {
        int position = xVar.getPosition();
        long unsignedInt = xVar.readUnsignedInt();
        long j10 = unsignedInt >>> 16;
        if (j10 != i10) {
            return false;
        }
        return b((int) ((unsignedInt >> 4) & 15), pVar) && a((int) ((unsignedInt >> 1) & 7), pVar) && !(((unsignedInt & 1) > 1L ? 1 : ((unsignedInt & 1) == 1L ? 0 : -1)) == 0) && a(xVar, pVar, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(xVar, pVar, (int) ((unsignedInt >> 12) & 15)) && b(xVar, pVar, (int) ((unsignedInt >> 8) & 15)) && a(xVar, position);
    }

    public static boolean checkFrameHeaderFromPeek(i iVar, p pVar, int i10, a aVar) throws IOException {
        long peekPosition = iVar.getPeekPosition();
        byte[] bArr = new byte[2];
        iVar.peekFully(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            iVar.resetPeekPosition();
            iVar.advancePeekPosition((int) (peekPosition - iVar.getPosition()));
            return false;
        }
        io.odeeo.internal.s0.x xVar = new io.odeeo.internal.s0.x(16);
        System.arraycopy(bArr, 0, xVar.getData(), 0, 2);
        xVar.setLimit(k.peekToLength(iVar, xVar.getData(), 2, 14));
        iVar.resetPeekPosition();
        iVar.advancePeekPosition((int) (peekPosition - iVar.getPosition()));
        return checkAndReadFrameHeader(xVar, pVar, i10, aVar);
    }

    public static long getFirstSampleNumber(i iVar, p pVar) throws IOException {
        iVar.resetPeekPosition();
        iVar.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        iVar.peekFully(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        iVar.advancePeekPosition(2);
        int i10 = z10 ? 7 : 6;
        io.odeeo.internal.s0.x xVar = new io.odeeo.internal.s0.x(i10);
        xVar.setLimit(k.peekToLength(iVar, xVar.getData(), 0, i10));
        iVar.resetPeekPosition();
        a aVar = new a();
        if (a(xVar, pVar, z10, aVar)) {
            return aVar.f72538a;
        }
        throw g0.createForMalformedContainer(null, null);
    }

    public static int readFrameBlockSizeSamplesFromKey(io.odeeo.internal.s0.x xVar, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return xVar.readUnsignedByte() + 1;
            case 7:
                return xVar.readUnsignedShort() + 1;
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

    public static boolean a(io.odeeo.internal.s0.x xVar, p pVar, boolean z10, a aVar) {
        try {
            long utf8EncodedLong = xVar.readUtf8EncodedLong();
            if (!z10) {
                utf8EncodedLong *= (long) pVar.f72543b;
            }
            aVar.f72538a = utf8EncodedLong;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean b(io.odeeo.internal.s0.x xVar, p pVar, int i10) {
        int i11 = pVar.f72546e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == pVar.f72547f;
        }
        if (i10 == 12) {
            return xVar.readUnsignedByte() * 1000 == i11;
        }
        if (i10 > 14) {
            return false;
        }
        int unsignedShort = xVar.readUnsignedShort();
        if (i10 == 14) {
            unsignedShort *= 10;
        }
        return unsignedShort == i11;
    }

    public static boolean a(io.odeeo.internal.s0.x xVar, p pVar, int i10) {
        int frameBlockSizeSamplesFromKey = readFrameBlockSizeSamplesFromKey(xVar, i10);
        return frameBlockSizeSamplesFromKey != -1 && frameBlockSizeSamplesFromKey <= pVar.f72543b;
    }

    public static boolean a(io.odeeo.internal.s0.x xVar, int i10) {
        return xVar.readUnsignedByte() == io.odeeo.internal.s0.g0.crc8(xVar.getData(), i10, xVar.getPosition() - 1, 0);
    }
}
