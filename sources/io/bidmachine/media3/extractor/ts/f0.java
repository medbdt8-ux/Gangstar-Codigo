package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62575a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f62578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f62579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62580f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimestampAdjuster f62576b = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62581g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f62582h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f62583i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62577c = new io.bidmachine.media3.common.util.v();

    f0(int i10) {
        this.f62575a = i10;
    }

    private int a(e8.f fVar) {
        this.f62577c.reset(Util.f58031f);
        this.f62578d = true;
        fVar.resetPeekPosition();
        return 0;
    }

    private int b(e8.f fVar, e8.n nVar, int i10) throws IOException {
        int iMin = (int) Math.min(this.f62575a, fVar.getLength());
        long j10 = 0;
        if (fVar.getPosition() != j10) {
            nVar.f54617a = j10;
            return 1;
        }
        this.f62577c.reset(iMin);
        fVar.resetPeekPosition();
        fVar.peekFully(this.f62577c.getData(), 0, iMin);
        this.f62581g = c(this.f62577c, i10);
        this.f62579e = true;
        return 0;
    }

    private long c(io.bidmachine.media3.common.util.v vVar, int i10) {
        int iLimit = vVar.limit();
        for (int position = vVar.getPosition(); position < iLimit; position++) {
            if (vVar.getData()[position] == 71) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(vVar, position, i10);
                if (pcrFromPacket != -9223372036854775807L) {
                    return pcrFromPacket;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int d(e8.f fVar, e8.n nVar, int i10) throws IOException {
        long length = fVar.getLength();
        int iMin = (int) Math.min(this.f62575a, length);
        long j10 = length - ((long) iMin);
        if (fVar.getPosition() != j10) {
            nVar.f54617a = j10;
            return 1;
        }
        this.f62577c.reset(iMin);
        fVar.resetPeekPosition();
        fVar.peekFully(this.f62577c.getData(), 0, iMin);
        this.f62582h = e(this.f62577c, i10);
        this.f62580f = true;
        return 0;
    }

    private long e(io.bidmachine.media3.common.util.v vVar, int i10) {
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        for (int i11 = iLimit - 188; i11 >= position; i11--) {
            if (TsUtil.isStartOfTsPacket(vVar.getData(), position, iLimit, i11)) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(vVar, i11, i10);
                if (pcrFromPacket != -9223372036854775807L) {
                    return pcrFromPacket;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long getDurationUs() {
        return this.f62583i;
    }

    public TimestampAdjuster getPcrTimestampAdjuster() {
        return this.f62576b;
    }

    public boolean isDurationReadFinished() {
        return this.f62578d;
    }

    public int readDuration(e8.f fVar, e8.n nVar, int i10) throws IOException {
        if (i10 <= 0) {
            return a(fVar);
        }
        if (!this.f62580f) {
            return d(fVar, nVar, i10);
        }
        if (this.f62582h == -9223372036854775807L) {
            return a(fVar);
        }
        if (!this.f62579e) {
            return b(fVar, nVar, i10);
        }
        long j10 = this.f62581g;
        if (j10 == -9223372036854775807L) {
            return a(fVar);
        }
        this.f62583i = this.f62576b.adjustTsTimestampGreaterThanPreviousTimestamp(this.f62582h) - this.f62576b.adjustTsTimestamp(j10);
        return a(fVar);
    }
}
