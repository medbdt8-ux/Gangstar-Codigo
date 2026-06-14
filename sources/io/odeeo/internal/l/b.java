package io.odeeo.internal.l;

import androidx.recyclerview.widget.ItemTouchHelper;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.i;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.l;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.v;
import io.odeeo.internal.l.b;
import io.odeeo.internal.s0.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final l f72938q = new l() { // from class: mb.a
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return b.c();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f72944f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f72946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f72947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f72948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f72949k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f72950l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f72951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f72952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f72953o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e f72954p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f72939a = new x(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f72940b = new x(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f72941c = new x(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f72942d = new x();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f72943e = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72945g = 1;

    public static /* synthetic */ h[] c() {
        return new h[]{new b()};
    }

    public final x a(i iVar) throws IOException {
        if (this.f72950l > this.f72942d.capacity()) {
            x xVar = this.f72942d;
            xVar.reset(new byte[Math.max(xVar.capacity() * 2, this.f72950l)], 0);
        } else {
            this.f72942d.setPosition(0);
        }
        this.f72942d.setLimit(this.f72950l);
        iVar.readFully(this.f72942d.getData(), 0, this.f72950l);
        return this.f72942d;
    }

    public final boolean b(i iVar) throws IOException {
        if (!iVar.readFully(this.f72940b.getData(), 0, 9, true)) {
            return false;
        }
        this.f72940b.setPosition(0);
        this.f72940b.skipBytes(4);
        int unsignedByte = this.f72940b.readUnsignedByte();
        boolean z10 = (unsignedByte & 4) != 0;
        boolean z11 = (unsignedByte & 1) != 0;
        if (z10 && this.f72953o == null) {
            this.f72953o = new a(this.f72944f.track(8, 1));
        }
        if (z11 && this.f72954p == null) {
            this.f72954p = new e(this.f72944f.track(9, 2));
        }
        this.f72944f.endTracks();
        this.f72948j = this.f72940b.readInt() - 5;
        this.f72945g = 2;
        return true;
    }

    public final boolean d(i iVar) throws IOException {
        if (!iVar.readFully(this.f72941c.getData(), 0, 11, true)) {
            return false;
        }
        this.f72941c.setPosition(0);
        this.f72949k = this.f72941c.readUnsignedByte();
        this.f72950l = this.f72941c.readUnsignedInt24();
        this.f72951m = this.f72941c.readUnsignedInt24();
        this.f72951m = (((long) (this.f72941c.readUnsignedByte() << 24)) | this.f72951m) * 1000;
        this.f72941c.skipBytes(3);
        this.f72945g = 4;
        return true;
    }

    public final void e(i iVar) throws IOException {
        iVar.skipFully(this.f72948j);
        this.f72948j = 0;
        this.f72945g = 3;
    }

    @Override // io.odeeo.internal.i.h
    public void init(j jVar) {
        this.f72944f = jVar;
    }

    @Override // io.odeeo.internal.i.h
    public int read(i iVar, u uVar) throws IOException {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f72944f);
        while (true) {
            int i10 = this.f72945g;
            if (i10 != 1) {
                if (i10 == 2) {
                    e(iVar);
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    if (c(iVar)) {
                        return 0;
                    }
                } else if (!d(iVar)) {
                    return -1;
                }
            } else if (!b(iVar)) {
                return -1;
            }
        }
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f72945g = 1;
            this.f72946h = false;
        } else {
            this.f72945g = 3;
        }
        this.f72948j = 0;
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(i iVar) throws IOException {
        iVar.peekFully(this.f72939a.getData(), 0, 3);
        this.f72939a.setPosition(0);
        if (this.f72939a.readUnsignedInt24() != 4607062) {
            return false;
        }
        iVar.peekFully(this.f72939a.getData(), 0, 2);
        this.f72939a.setPosition(0);
        if ((this.f72939a.readUnsignedShort() & ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        iVar.peekFully(this.f72939a.getData(), 0, 4);
        this.f72939a.setPosition(0);
        int i10 = this.f72939a.readInt();
        iVar.resetPeekPosition();
        iVar.advancePeekPosition(i10);
        iVar.peekFully(this.f72939a.getData(), 0, 4);
        this.f72939a.setPosition(0);
        return this.f72939a.readInt() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(io.odeeo.internal.i.i r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.b()
            int r2 = r9.f72949k
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            io.odeeo.internal.l.a r3 = r9.f72953o
            if (r3 == 0) goto L23
            r9.a()
            io.odeeo.internal.l.a r2 = r9.f72953o
            io.odeeo.internal.s0.x r10 = r9.a(r10)
            boolean r10 = r2.consume(r10, r0)
        L21:
            r0 = r6
            goto L75
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            io.odeeo.internal.l.e r3 = r9.f72954p
            if (r3 == 0) goto L39
            r9.a()
            io.odeeo.internal.l.e r2 = r9.f72954p
            io.odeeo.internal.s0.x r10 = r9.a(r10)
            boolean r10 = r2.consume(r10, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L6e
            boolean r2 = r9.f72952n
            if (r2 != 0) goto L6e
            io.odeeo.internal.l.c r2 = r9.f72943e
            io.odeeo.internal.s0.x r10 = r9.a(r10)
            boolean r10 = r2.consume(r10, r0)
            io.odeeo.internal.l.c r0 = r9.f72943e
            long r0 = r0.getDurationUs()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            io.odeeo.internal.i.j r2 = r9.f72944f
            io.odeeo.internal.i.t r3 = new io.odeeo.internal.i.t
            io.odeeo.internal.l.c r7 = r9.f72943e
            long[] r7 = r7.getKeyFrameTagPositions()
            io.odeeo.internal.l.c r8 = r9.f72943e
            long[] r8 = r8.getKeyFrameTimesUs()
            r3.<init>(r7, r8, r0)
            r2.seekMap(r3)
            r9.f72952n = r6
            goto L21
        L6e:
            int r0 = r9.f72950l
            r10.skipFully(r0)
            r10 = 0
            r0 = r10
        L75:
            boolean r1 = r9.f72946h
            if (r1 != 0) goto L8f
            if (r10 == 0) goto L8f
            r9.f72946h = r6
            io.odeeo.internal.l.c r10 = r9.f72943e
            long r1 = r10.getDurationUs()
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 != 0) goto L8b
            long r1 = r9.f72951m
            long r1 = -r1
            goto L8d
        L8b:
            r1 = 0
        L8d:
            r9.f72947i = r1
        L8f:
            r10 = 4
            r9.f72948j = r10
            r10 = 2
            r9.f72945g = r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l.b.c(io.odeeo.internal.i.i):boolean");
    }

    public final void a() {
        if (this.f72952n) {
            return;
        }
        this.f72944f.seekMap(new v.b(-9223372036854775807L));
        this.f72952n = true;
    }

    public final long b() {
        if (this.f72946h) {
            return this.f72947i + this.f72951m;
        }
        if (this.f72943e.getDurationUs() == -9223372036854775807L) {
            return 0L;
        }
        return this.f72951m;
    }
}
