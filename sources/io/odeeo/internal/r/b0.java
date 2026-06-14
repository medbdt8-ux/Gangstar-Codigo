package io.odeeo.internal.r;

import io.odeeo.internal.s0.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74253a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f74257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74258f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.e0 f74254b = new io.odeeo.internal.s0.e0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74259g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f74260h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f74261i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74255c = new io.odeeo.internal.s0.x();

    public b0(int i10) {
        this.f74253a = i10;
    }

    public final int a(io.odeeo.internal.i.i iVar) {
        this.f74255c.reset(g0.f74886f);
        this.f74256d = true;
        iVar.resetPeekPosition();
        return 0;
    }

    public final int b(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar, int i10) throws IOException {
        long length = iVar.getLength();
        int iMin = (int) Math.min(this.f74253a, length);
        long j10 = length - ((long) iMin);
        if (iVar.getPosition() != j10) {
            uVar.f72565a = j10;
            return 1;
        }
        this.f74255c.reset(iMin);
        iVar.resetPeekPosition();
        iVar.peekFully(this.f74255c.getData(), 0, iMin);
        this.f74260h = b(this.f74255c, i10);
        this.f74258f = true;
        return 0;
    }

    public long getDurationUs() {
        return this.f74261i;
    }

    public io.odeeo.internal.s0.e0 getPcrTimestampAdjuster() {
        return this.f74254b;
    }

    public boolean isDurationReadFinished() {
        return this.f74256d;
    }

    public int readDuration(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar, int i10) throws IOException {
        if (i10 <= 0) {
            return a(iVar);
        }
        if (!this.f74258f) {
            return b(iVar, uVar, i10);
        }
        if (this.f74260h == -9223372036854775807L) {
            return a(iVar);
        }
        if (!this.f74257e) {
            return a(iVar, uVar, i10);
        }
        long j10 = this.f74259g;
        if (j10 == -9223372036854775807L) {
            return a(iVar);
        }
        long jAdjustTsTimestamp = this.f74254b.adjustTsTimestamp(this.f74260h) - this.f74254b.adjustTsTimestamp(j10);
        this.f74261i = jAdjustTsTimestamp;
        if (jAdjustTsTimestamp < 0) {
            io.odeeo.internal.s0.p.w("TsDurationReader", "Invalid duration: " + this.f74261i + ". Using TIME_UNSET instead.");
            this.f74261i = -9223372036854775807L;
        }
        return a(iVar);
    }

    public final int a(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar, int i10) throws IOException {
        int iMin = (int) Math.min(this.f74253a, iVar.getLength());
        long j10 = 0;
        if (iVar.getPosition() != j10) {
            uVar.f72565a = j10;
            return 1;
        }
        this.f74255c.reset(iMin);
        iVar.resetPeekPosition();
        iVar.peekFully(this.f74255c.getData(), 0, iMin);
        this.f74259g = a(this.f74255c, i10);
        this.f74257e = true;
        return 0;
    }

    public final long b(io.odeeo.internal.s0.x xVar, int i10) {
        int position = xVar.getPosition();
        int iLimit = xVar.limit();
        for (int i11 = iLimit - 188; i11 >= position; i11--) {
            if (e0.isStartOfTsPacket(xVar.getData(), position, iLimit, i11)) {
                long pcrFromPacket = e0.readPcrFromPacket(xVar, i11, i10);
                if (pcrFromPacket != -9223372036854775807L) {
                    return pcrFromPacket;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final long a(io.odeeo.internal.s0.x xVar, int i10) {
        int iLimit = xVar.limit();
        for (int position = xVar.getPosition(); position < iLimit; position++) {
            if (xVar.getData()[position] == 71) {
                long pcrFromPacket = e0.readPcrFromPacket(xVar, position, i10);
                if (pcrFromPacket != -9223372036854775807L) {
                    return pcrFromPacket;
                }
            }
        }
        return -9223372036854775807L;
    }
}
