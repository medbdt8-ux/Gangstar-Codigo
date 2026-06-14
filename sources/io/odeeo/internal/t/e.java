package io.odeeo.internal.t;

import io.odeeo.internal.d.t;
import io.odeeo.internal.f.r;
import io.odeeo.internal.s0.p;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f75045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f75046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f75047c;

    public final long a(long j10) {
        return this.f75045a + Math.max(0L, ((this.f75046b - 529) * 1000000) / j10);
    }

    public long getLastOutputBufferPresentationTimeUs(t tVar) {
        return a(tVar.f71262z);
    }

    public void reset() {
        this.f75045a = 0L;
        this.f75046b = 0L;
        this.f75047c = false;
    }

    public long updateAndGetPresentationTimeUs(t tVar, io.odeeo.internal.g.g gVar) {
        if (this.f75046b == 0) {
            this.f75045a = gVar.f72048e;
        }
        if (this.f75047c) {
            return gVar.f72048e;
        }
        ByteBuffer byteBuffer = (ByteBuffer) io.odeeo.internal.s0.a.checkNotNull(gVar.f72046c);
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 = (i10 << 8) | (byteBuffer.get(i11) & 255);
        }
        int mpegAudioFrameSampleCount = r.parseMpegAudioFrameSampleCount(i10);
        if (mpegAudioFrameSampleCount != -1) {
            long jA = a(tVar.f71262z);
            this.f75046b += (long) mpegAudioFrameSampleCount;
            return jA;
        }
        this.f75047c = true;
        this.f75046b = 0L;
        this.f75045a = gVar.f72048e;
        p.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return gVar.f72048e;
    }
}
