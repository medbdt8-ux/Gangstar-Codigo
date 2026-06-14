package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class PsDurationReader {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f62488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f62489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f62490e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimestampAdjuster f62486a = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f62491f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62492g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f62493h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62487b = new io.bidmachine.media3.common.util.v();

    PsDurationReader() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(e8.f fVar) {
        this.f62487b.reset(Util.f58031f);
        this.f62488c = true;
        fVar.resetPeekPosition();
        return 0;
    }

    private int c(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    private int d(e8.f fVar, e8.n nVar) throws IOException {
        int iMin = (int) Math.min(20000L, fVar.getLength());
        long j10 = 0;
        if (fVar.getPosition() != j10) {
            nVar.f54617a = j10;
            return 1;
        }
        this.f62487b.reset(iMin);
        fVar.resetPeekPosition();
        fVar.peekFully(this.f62487b.getData(), 0, iMin);
        this.f62491f = e(this.f62487b);
        this.f62489d = true;
        return 0;
    }

    private long e(io.bidmachine.media3.common.util.v vVar) {
        int iLimit = vVar.limit();
        for (int position = vVar.getPosition(); position < iLimit - 3; position++) {
            if (c(vVar.getData(), position) == 442) {
                vVar.setPosition(position + 4);
                long scrValueFromPack = readScrValueFromPack(vVar);
                if (scrValueFromPack != -9223372036854775807L) {
                    return scrValueFromPack;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int f(e8.f fVar, e8.n nVar) throws IOException {
        long length = fVar.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (fVar.getPosition() != j10) {
            nVar.f54617a = j10;
            return 1;
        }
        this.f62487b.reset(iMin);
        fVar.resetPeekPosition();
        fVar.peekFully(this.f62487b.getData(), 0, iMin);
        this.f62492g = g(this.f62487b);
        this.f62490e = true;
        return 0;
    }

    private long g(io.bidmachine.media3.common.util.v vVar) {
        int position = vVar.getPosition();
        for (int iLimit = vVar.limit() - 4; iLimit >= position; iLimit--) {
            if (c(vVar.getData(), iLimit) == 442) {
                vVar.setPosition(iLimit + 4);
                long scrValueFromPack = readScrValueFromPack(vVar);
                if (scrValueFromPack != -9223372036854775807L) {
                    return scrValueFromPack;
                }
            }
        }
        return -9223372036854775807L;
    }

    private static long h(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public static long readScrValueFromPack(io.bidmachine.media3.common.util.v vVar) {
        int position = vVar.getPosition();
        if (vVar.bytesLeft() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        vVar.readBytes(bArr, 0, 9);
        vVar.setPosition(position);
        if (a(bArr)) {
            return h(bArr);
        }
        return -9223372036854775807L;
    }

    public long getDurationUs() {
        return this.f62493h;
    }

    public TimestampAdjuster getScrTimestampAdjuster() {
        return this.f62486a;
    }

    public boolean isDurationReadFinished() {
        return this.f62488c;
    }

    public int readDuration(e8.f fVar, e8.n nVar) throws IOException {
        if (!this.f62490e) {
            return f(fVar, nVar);
        }
        if (this.f62492g == -9223372036854775807L) {
            return b(fVar);
        }
        if (!this.f62489d) {
            return d(fVar, nVar);
        }
        long j10 = this.f62491f;
        if (j10 == -9223372036854775807L) {
            return b(fVar);
        }
        this.f62493h = this.f62486a.adjustTsTimestampGreaterThanPreviousTimestamp(this.f62492g) - this.f62486a.adjustTsTimestamp(j10);
        return b(fVar);
    }
}
