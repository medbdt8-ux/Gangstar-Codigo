package io.odeeo.internal.q;

import io.odeeo.internal.d.t;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.x;
import io.odeeo.internal.s0.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f73999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f74000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f74001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f74002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f74003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f74005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74006i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f74008k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f74009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f74010m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f73998a = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f74007j = new b();

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public t f74011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f f74012b;
    }

    public static final class c implements f {
        public c() {
        }

        @Override // io.odeeo.internal.q.f
        public v createSeekMap() {
            return new v.b(-9223372036854775807L);
        }

        @Override // io.odeeo.internal.q.f
        public long read(io.odeeo.internal.i.i iVar) {
            return -1L;
        }

        @Override // io.odeeo.internal.q.f
        public void startSeek(long j10) {
        }
    }

    public abstract long a(io.odeeo.internal.s0.x xVar);

    public void a(j jVar, x xVar) {
        this.f74000c = jVar;
        this.f73999b = xVar;
        a(true);
    }

    public abstract boolean a(io.odeeo.internal.s0.x xVar, long j10, b bVar) throws IOException;

    public final int b(io.odeeo.internal.i.i iVar) throws IOException {
        if (!a(iVar)) {
            return -1;
        }
        t tVar = this.f74007j.f74011a;
        this.f74006i = tVar.f71262z;
        if (!this.f74010m) {
            this.f73999b.format(tVar);
            this.f74010m = true;
        }
        f fVar = this.f74007j.f74012b;
        if (fVar != null) {
            this.f74001d = fVar;
        } else if (iVar.getLength() == -1) {
            this.f74001d = new c();
        } else {
            e pageHeader = this.f73998a.getPageHeader();
            this.f74001d = new io.odeeo.internal.q.a(this, this.f74003f, iVar.getLength(), pageHeader.f73992h + pageHeader.f73993i, pageHeader.f73987c, (pageHeader.f73986b & 4) != 0);
        }
        this.f74005h = 2;
        this.f73998a.trimPayload();
        return 0;
    }

    public void c(long j10) {
        this.f74004g = j10;
    }

    public void a(boolean z10) {
        if (z10) {
            this.f74007j = new b();
            this.f74003f = 0L;
            this.f74005h = 0;
        } else {
            this.f74005h = 1;
        }
        this.f74002e = -1L;
        this.f74004g = 0L;
    }

    public final void a(long j10, long j11) {
        this.f73998a.reset();
        if (j10 == 0) {
            a(!this.f74009l);
        } else if (this.f74005h != 0) {
            this.f74002e = b(j11);
            ((f) g0.castNonNull(this.f74001d)).startSeek(this.f74002e);
            this.f74005h = 2;
        }
    }

    public final int a(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        a();
        int i10 = this.f74005h;
        if (i10 == 0) {
            return b(iVar);
        }
        if (i10 == 1) {
            iVar.skipFully((int) this.f74003f);
            this.f74005h = 2;
            return 0;
        }
        if (i10 == 2) {
            g0.castNonNull(this.f74001d);
            return b(iVar, uVar);
        }
        if (i10 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    public final int b(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        long j10 = this.f74001d.read(iVar);
        if (j10 >= 0) {
            uVar.f72565a = j10;
            return 1;
        }
        if (j10 < -1) {
            c(-(j10 + 2));
        }
        if (!this.f74009l) {
            this.f74000c.seekMap((v) io.odeeo.internal.s0.a.checkStateNotNull(this.f74001d.createSeekMap()));
            this.f74009l = true;
        }
        if (this.f74008k <= 0 && !this.f73998a.populate(iVar)) {
            this.f74005h = 3;
            return -1;
        }
        this.f74008k = 0L;
        io.odeeo.internal.s0.x payload = this.f73998a.getPayload();
        long jA = a(payload);
        if (jA >= 0) {
            long j11 = this.f74004g;
            if (j11 + jA >= this.f74002e) {
                long jA2 = a(j11);
                this.f73999b.sampleData(payload, payload.limit());
                this.f73999b.sampleMetadata(jA2, 1, payload.limit(), 0, null);
                this.f74002e = -1L;
            }
        }
        this.f74004g += jA;
        return 0;
    }

    public final void a() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f73999b);
        g0.castNonNull(this.f74000c);
    }

    public final boolean a(io.odeeo.internal.i.i iVar) throws IOException {
        while (this.f73998a.populate(iVar)) {
            this.f74008k = iVar.getPosition() - this.f74003f;
            if (!a(this.f73998a.getPayload(), this.f74003f, this.f74007j)) {
                return true;
            }
            this.f74003f = iVar.getPosition();
        }
        this.f74005h = 3;
        return false;
    }

    public long a(long j10) {
        return (j10 * 1000000) / ((long) this.f74006i);
    }

    public long b(long j10) {
        return (((long) this.f74006i) * j10) / 1000000;
    }
}
