package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f22475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l2.h f22476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f22477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f22478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f22479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22482i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f22486m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f22474a = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f22483j = new b();

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Format f22487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        f f22488b;

        b() {
        }
    }

    private static final class c implements f {
        private c() {
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.f
        public com.google.android.exoplayer2.extractor.g createSeekMap() {
            return new g.b(-9223372036854775807L);
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.f
        public long read(l2.g gVar) {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.f
        public void startSeek(long j10) {
        }
    }

    private void a() {
        Assertions.checkStateNotNull(this.f22475b);
        Util.castNonNull(this.f22476c);
    }

    private boolean i(l2.g gVar) {
        while (this.f22474a.populate(gVar)) {
            this.f22484k = gVar.getPosition() - this.f22479f;
            if (!h(this.f22474a.getPayload(), this.f22479f, this.f22483j)) {
                return true;
            }
            this.f22479f = gVar.getPosition();
        }
        this.f22481h = 3;
        return false;
    }

    private int j(l2.g gVar) {
        if (!i(gVar)) {
            return -1;
        }
        Format format = this.f22483j.f22487a;
        this.f22482i = format.A;
        if (!this.f22486m) {
            this.f22475b.format(format);
            this.f22486m = true;
        }
        f fVar = this.f22483j.f22488b;
        if (fVar != null) {
            this.f22477d = fVar;
        } else if (gVar.getLength() == -1) {
            this.f22477d = new c();
        } else {
            e pageHeader = this.f22474a.getPageHeader();
            this.f22477d = new com.google.android.exoplayer2.extractor.ogg.a(this, this.f22479f, gVar.getLength(), pageHeader.f22470h + pageHeader.f22471i, pageHeader.f22465c, (pageHeader.f22464b & 4) != 0);
        }
        this.f22481h = 2;
        this.f22474a.trimPayload();
        return 0;
    }

    private int k(l2.g gVar, n nVar) throws IOException {
        long j10 = this.f22477d.read(gVar);
        if (j10 >= 0) {
            nVar.f79715a = j10;
            return 1;
        }
        if (j10 < -1) {
            e(-(j10 + 2));
        }
        if (!this.f22485l) {
            this.f22476c.seekMap((com.google.android.exoplayer2.extractor.g) Assertions.checkStateNotNull(this.f22477d.createSeekMap()));
            this.f22485l = true;
        }
        if (this.f22484k <= 0 && !this.f22474a.populate(gVar)) {
            this.f22481h = 3;
            return -1;
        }
        this.f22484k = 0L;
        q payload = this.f22474a.getPayload();
        long jF = f(payload);
        if (jF >= 0) {
            long j11 = this.f22480g;
            if (j11 + jF >= this.f22478e) {
                long jB = b(j11);
                this.f22475b.sampleData(payload, payload.limit());
                this.f22475b.sampleMetadata(jB, 1, payload.limit(), 0, null);
                this.f22478e = -1L;
            }
        }
        this.f22480g += jF;
        return 0;
    }

    protected long b(long j10) {
        return (j10 * 1000000) / ((long) this.f22482i);
    }

    protected long c(long j10) {
        return (((long) this.f22482i) * j10) / 1000000;
    }

    void d(l2.h hVar, h hVar2) {
        this.f22476c = hVar;
        this.f22475b = hVar2;
        l(true);
    }

    protected void e(long j10) {
        this.f22480g = j10;
    }

    protected abstract long f(q qVar);

    final int g(l2.g gVar, n nVar) throws IOException {
        a();
        int i10 = this.f22481h;
        if (i10 == 0) {
            return j(gVar);
        }
        if (i10 == 1) {
            gVar.skipFully((int) this.f22479f);
            this.f22481h = 2;
            return 0;
        }
        if (i10 == 2) {
            Util.castNonNull(this.f22477d);
            return k(gVar, nVar);
        }
        if (i10 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean h(q qVar, long j10, b bVar);

    protected void l(boolean z10) {
        if (z10) {
            this.f22483j = new b();
            this.f22479f = 0L;
            this.f22481h = 0;
        } else {
            this.f22481h = 1;
        }
        this.f22478e = -1L;
        this.f22480g = 0L;
    }

    final void m(long j10, long j11) {
        this.f22474a.reset();
        if (j10 == 0) {
            l(!this.f22485l);
        } else if (this.f22481h != 0) {
            this.f22478e = c(j11);
            ((f) Util.castNonNull(this.f22477d)).startSeek(this.f22478e);
            this.f22481h = 2;
        }
    }
}
