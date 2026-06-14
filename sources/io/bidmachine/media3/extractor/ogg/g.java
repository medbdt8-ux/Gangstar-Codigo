package io.bidmachine.media3.extractor.ogg;

import e8.n;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f62152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e8.g f62153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f62154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f62155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f62156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62159i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f62161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f62162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f62163m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f62151a = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f62160j = new b();

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Format f62164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        f f62165b;

        b() {
        }
    }

    private static final class c implements f {
        private c() {
        }

        @Override // io.bidmachine.media3.extractor.ogg.f
        public h createSeekMap() {
            return new h.b(-9223372036854775807L);
        }

        @Override // io.bidmachine.media3.extractor.ogg.f
        public long read(e8.f fVar) {
            return -1L;
        }

        @Override // io.bidmachine.media3.extractor.ogg.f
        public void startSeek(long j10) {
        }
    }

    private void a() {
        Assertions.checkStateNotNull(this.f62152b);
        Util.castNonNull(this.f62153c);
    }

    private boolean h(e8.f fVar) {
        while (this.f62151a.populate(fVar)) {
            this.f62161k = fVar.getPosition() - this.f62156f;
            if (!i(this.f62151a.getPayload(), this.f62156f, this.f62160j)) {
                return true;
            }
            this.f62156f = fVar.getPosition();
        }
        this.f62158h = 3;
        return false;
    }

    private int j(e8.f fVar) {
        if (!h(fVar)) {
            return -1;
        }
        Format format = this.f62160j.f62164a;
        this.f62159i = format.F;
        if (!this.f62163m) {
            this.f62152b.format(format);
            this.f62163m = true;
        }
        f fVar2 = this.f62160j.f62165b;
        if (fVar2 != null) {
            this.f62154d = fVar2;
        } else if (fVar.getLength() == -1) {
            this.f62154d = new c();
        } else {
            e pageHeader = this.f62151a.getPageHeader();
            this.f62154d = new io.bidmachine.media3.extractor.ogg.a(this, this.f62156f, fVar.getLength(), pageHeader.f62147h + pageHeader.f62148i, pageHeader.f62142c, (pageHeader.f62141b & 4) != 0);
        }
        this.f62158h = 2;
        this.f62151a.trimPayload();
        return 0;
    }

    private int k(e8.f fVar, n nVar) throws IOException {
        long j10 = this.f62154d.read(fVar);
        if (j10 >= 0) {
            nVar.f54617a = j10;
            return 1;
        }
        if (j10 < -1) {
            e(-(j10 + 2));
        }
        if (!this.f62162l) {
            h hVar = (h) Assertions.checkStateNotNull(this.f62154d.createSeekMap());
            this.f62153c.seekMap(hVar);
            this.f62152b.durationUs(hVar.getDurationUs());
            this.f62162l = true;
        }
        if (this.f62161k <= 0 && !this.f62151a.populate(fVar)) {
            this.f62158h = 3;
            return -1;
        }
        this.f62161k = 0L;
        v payload = this.f62151a.getPayload();
        long jF = f(payload);
        if (jF >= 0) {
            long j11 = this.f62157g;
            if (j11 + jF >= this.f62155e) {
                long jB = b(j11);
                this.f62152b.sampleData(payload, payload.limit());
                this.f62152b.sampleMetadata(jB, 1, payload.limit(), 0, null);
                this.f62155e = -1L;
            }
        }
        this.f62157g += jF;
        return 0;
    }

    protected long b(long j10) {
        return (j10 * 1000000) / ((long) this.f62159i);
    }

    protected long c(long j10) {
        return (((long) this.f62159i) * j10) / 1000000;
    }

    void d(e8.g gVar, k kVar) {
        this.f62153c = gVar;
        this.f62152b = kVar;
        l(true);
    }

    protected void e(long j10) {
        this.f62157g = j10;
    }

    protected abstract long f(v vVar);

    final int g(e8.f fVar, n nVar) throws IOException {
        a();
        int i10 = this.f62158h;
        if (i10 == 0) {
            return j(fVar);
        }
        if (i10 == 1) {
            fVar.skipFully((int) this.f62156f);
            this.f62158h = 2;
            return 0;
        }
        if (i10 == 2) {
            Util.castNonNull(this.f62154d);
            return k(fVar, nVar);
        }
        if (i10 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean i(v vVar, long j10, b bVar);

    protected void l(boolean z10) {
        if (z10) {
            this.f62160j = new b();
            this.f62156f = 0L;
            this.f62158h = 0;
        } else {
            this.f62158h = 1;
        }
        this.f62155e = -1L;
        this.f62157g = 0L;
    }

    final void m(long j10, long j11) {
        this.f62151a.reset();
        if (j10 == 0) {
            l(!this.f62162l);
        } else if (this.f62158h != 0) {
            this.f62155e = c(j11);
            ((f) Util.castNonNull(this.f62154d)).startSeek(this.f62155e);
            this.f62158h = 2;
        }
    }
}
