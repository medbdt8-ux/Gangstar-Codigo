package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22547a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22552f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimestampAdjuster f22548b = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22553g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22554h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f22555i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22549c = new com.google.android.exoplayer2.util.q();

    d0(int i10) {
        this.f22547a = i10;
    }

    private int a(l2.g gVar) {
        this.f22549c.reset(Util.f25292f);
        this.f22550d = true;
        gVar.resetPeekPosition();
        return 0;
    }

    private int b(l2.g gVar, l2.n nVar, int i10) throws IOException {
        int iMin = (int) Math.min(this.f22547a, gVar.getLength());
        long j10 = 0;
        if (gVar.getPosition() != j10) {
            nVar.f79715a = j10;
            return 1;
        }
        this.f22549c.reset(iMin);
        gVar.resetPeekPosition();
        gVar.peekFully(this.f22549c.getData(), 0, iMin);
        this.f22553g = c(this.f22549c, i10);
        this.f22551e = true;
        return 0;
    }

    private long c(com.google.android.exoplayer2.util.q qVar, int i10) {
        int iLimit = qVar.limit();
        for (int position = qVar.getPosition(); position < iLimit; position++) {
            if (qVar.getData()[position] == 71) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(qVar, position, i10);
                if (pcrFromPacket != -9223372036854775807L) {
                    return pcrFromPacket;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int d(l2.g gVar, l2.n nVar, int i10) throws IOException {
        long length = gVar.getLength();
        int iMin = (int) Math.min(this.f22547a, length);
        long j10 = length - ((long) iMin);
        if (gVar.getPosition() != j10) {
            nVar.f79715a = j10;
            return 1;
        }
        this.f22549c.reset(iMin);
        gVar.resetPeekPosition();
        gVar.peekFully(this.f22549c.getData(), 0, iMin);
        this.f22554h = e(this.f22549c, i10);
        this.f22552f = true;
        return 0;
    }

    private long e(com.google.android.exoplayer2.util.q qVar, int i10) {
        int position = qVar.getPosition();
        int iLimit = qVar.limit();
        for (int i11 = iLimit - 188; i11 >= position; i11--) {
            if (TsUtil.isStartOfTsPacket(qVar.getData(), position, iLimit, i11)) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(qVar, i11, i10);
                if (pcrFromPacket != -9223372036854775807L) {
                    return pcrFromPacket;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long getDurationUs() {
        return this.f22555i;
    }

    public TimestampAdjuster getPcrTimestampAdjuster() {
        return this.f22548b;
    }

    public boolean isDurationReadFinished() {
        return this.f22550d;
    }

    public int readDuration(l2.g gVar, l2.n nVar, int i10) throws IOException {
        if (i10 <= 0) {
            return a(gVar);
        }
        if (!this.f22552f) {
            return d(gVar, nVar, i10);
        }
        if (this.f22554h == -9223372036854775807L) {
            return a(gVar);
        }
        if (!this.f22551e) {
            return b(gVar, nVar, i10);
        }
        long j10 = this.f22553g;
        if (j10 == -9223372036854775807L) {
            return a(gVar);
        }
        long jAdjustTsTimestamp = this.f22548b.adjustTsTimestamp(this.f22554h) - this.f22548b.adjustTsTimestamp(j10);
        this.f22555i = jAdjustTsTimestamp;
        if (jAdjustTsTimestamp < 0) {
            Log.w("TsDurationReader", "Invalid duration: " + this.f22555i + ". Using TIME_UNSET instead.");
            this.f22555i = -9223372036854775807L;
        }
        return a(gVar);
    }
}
