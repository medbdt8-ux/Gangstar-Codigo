package io.odeeo.internal.r;

import io.odeeo.internal.s0.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f74563e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.e0 f74559a = new io.odeeo.internal.s0.e0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f74564f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74565g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f74566h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74560b = new io.odeeo.internal.s0.x();

    public static long readScrValueFromPack(io.odeeo.internal.s0.x xVar) {
        int position = xVar.getPosition();
        if (xVar.bytesLeft() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        xVar.readBytes(bArr, 0, 9);
        xVar.setPosition(position);
        if (a(bArr)) {
            return b(bArr);
        }
        return -9223372036854775807L;
    }

    public final int a(io.odeeo.internal.i.i iVar) {
        this.f74560b.reset(g0.f74886f);
        this.f74561c = true;
        iVar.resetPeekPosition();
        return 0;
    }

    public final int b(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar) throws IOException {
        long length = iVar.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (iVar.getPosition() != j10) {
            uVar.f72565a = j10;
            return 1;
        }
        this.f74560b.reset(iMin);
        iVar.resetPeekPosition();
        iVar.peekFully(this.f74560b.getData(), 0, iMin);
        this.f74565g = b(this.f74560b);
        this.f74563e = true;
        return 0;
    }

    public long getDurationUs() {
        return this.f74566h;
    }

    public io.odeeo.internal.s0.e0 getScrTimestampAdjuster() {
        return this.f74559a;
    }

    public boolean isDurationReadFinished() {
        return this.f74561c;
    }

    public int readDuration(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar) throws IOException {
        if (!this.f74563e) {
            return b(iVar, uVar);
        }
        if (this.f74565g == -9223372036854775807L) {
            return a(iVar);
        }
        if (!this.f74562d) {
            return a(iVar, uVar);
        }
        long j10 = this.f74564f;
        if (j10 == -9223372036854775807L) {
            return a(iVar);
        }
        long jAdjustTsTimestamp = this.f74559a.adjustTsTimestamp(this.f74565g) - this.f74559a.adjustTsTimestamp(j10);
        this.f74566h = jAdjustTsTimestamp;
        if (jAdjustTsTimestamp < 0) {
            io.odeeo.internal.s0.p.w("PsDurationReader", "Invalid duration: " + this.f74566h + ". Using TIME_UNSET instead.");
            this.f74566h = -9223372036854775807L;
        }
        return a(iVar);
    }

    public final int a(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar) throws IOException {
        int iMin = (int) Math.min(20000L, iVar.getLength());
        long j10 = 0;
        if (iVar.getPosition() != j10) {
            uVar.f72565a = j10;
            return 1;
        }
        this.f74560b.reset(iMin);
        iVar.resetPeekPosition();
        iVar.peekFully(this.f74560b.getData(), 0, iMin);
        this.f74564f = a(this.f74560b);
        this.f74562d = true;
        return 0;
    }

    public final long b(io.odeeo.internal.s0.x xVar) {
        int position = xVar.getPosition();
        for (int iLimit = xVar.limit() - 4; iLimit >= position; iLimit--) {
            if (a(xVar.getData(), iLimit) == 442) {
                xVar.setPosition(iLimit + 4);
                long scrValueFromPack = readScrValueFromPack(xVar);
                if (scrValueFromPack != -9223372036854775807L) {
                    return scrValueFromPack;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final long a(io.odeeo.internal.s0.x xVar) {
        int iLimit = xVar.limit();
        for (int position = xVar.getPosition(); position < iLimit - 3; position++) {
            if (a(xVar.getData(), position) == 442) {
                xVar.setPosition(position + 4);
                long scrValueFromPack = readScrValueFromPack(xVar);
                if (scrValueFromPack != -9223372036854775807L) {
                    return scrValueFromPack;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long b(byte[] bArr) {
        long j10 = bArr[0];
        long j11 = ((j10 & 3) << 28) | (((56 & j10) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20);
        long j12 = bArr[2];
        return j11 | (((j12 & 248) >> 3) << 15) | ((j12 & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public final int a(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }
}
