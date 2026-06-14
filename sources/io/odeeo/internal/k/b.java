package io.odeeo.internal.k;

import androidx.annotation.Nullable;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.i;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.l;
import io.odeeo.internal.i.m;
import io.odeeo.internal.i.n;
import io.odeeo.internal.i.o;
import io.odeeo.internal.i.p;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.v;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final l f72731o = new l() { // from class: jb.b
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return io.odeeo.internal.k.b.a();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f72732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f72733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m.a f72735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f72736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.odeeo.internal.i.x f72737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.u.a f72739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f72740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f72741j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f72742k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f72743l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f72744m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f72745n;

    public b() {
        this(0);
    }

    public static /* synthetic */ h[] a() {
        return new h[]{new b()};
    }

    public final void b(i iVar) throws IOException {
        byte[] bArr = this.f72732a;
        iVar.peekFully(bArr, 0, bArr.length);
        iVar.resetPeekPosition();
        this.f72738g = 2;
    }

    public final void c(i iVar) throws IOException {
        this.f72739h = n.readId3Metadata(iVar, !this.f72734c);
        this.f72738g = 1;
    }

    public final void d(i iVar) throws IOException {
        n.a aVar = new n.a(this.f72740i);
        boolean metadataBlock = false;
        while (!metadataBlock) {
            metadataBlock = n.readMetadataBlock(iVar, aVar);
            this.f72740i = (p) g0.castNonNull(aVar.f72539a);
        }
        io.odeeo.internal.s0.a.checkNotNull(this.f72740i);
        this.f72741j = Math.max(this.f72740i.f72544c, 6);
        ((io.odeeo.internal.i.x) g0.castNonNull(this.f72737f)).format(this.f72740i.getFormat(this.f72732a, this.f72739h));
        this.f72738g = 4;
    }

    public final void e(i iVar) throws IOException {
        n.readStreamMarker(iVar);
        this.f72738g = 3;
    }

    @Override // io.odeeo.internal.i.h
    public void init(j jVar) {
        this.f72736e = jVar;
        this.f72737f = jVar.track(0, 1);
        jVar.endTracks();
    }

    @Override // io.odeeo.internal.i.h
    public int read(i iVar, u uVar) throws IOException {
        int i10 = this.f72738g;
        if (i10 == 0) {
            c(iVar);
            return 0;
        }
        if (i10 == 1) {
            b(iVar);
            return 0;
        }
        if (i10 == 2) {
            e(iVar);
            return 0;
        }
        if (i10 == 3) {
            d(iVar);
            return 0;
        }
        if (i10 == 4) {
            a(iVar);
            return 0;
        }
        if (i10 == 5) {
            return a(iVar, uVar);
        }
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f72738g = 0;
        } else {
            a aVar = this.f72743l;
            if (aVar != null) {
                aVar.setSeekTargetUs(j11);
            }
        }
        this.f72745n = j11 != 0 ? -1L : 0L;
        this.f72744m = 0;
        this.f72733b.reset(0);
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(i iVar) throws IOException {
        n.peekId3Metadata(iVar, false);
        return n.checkAndPeekStreamMarker(iVar);
    }

    public b(int i10) {
        this.f72732a = new byte[42];
        this.f72733b = new x(new byte[32768], 0);
        this.f72734c = (i10 & 1) != 0;
        this.f72735d = new m.a();
        this.f72738g = 0;
    }

    public final void a(i iVar) throws IOException {
        this.f72742k = n.getFrameStartMarker(iVar);
        ((j) g0.castNonNull(this.f72736e)).seekMap(a(iVar.getPosition(), iVar.getLength()));
        this.f72738g = 5;
    }

    public final void b() {
        ((io.odeeo.internal.i.x) g0.castNonNull(this.f72737f)).sampleMetadata((this.f72745n * 1000000) / ((long) ((p) g0.castNonNull(this.f72740i)).f72546e), 1, this.f72744m, 0, null);
    }

    public final int a(i iVar, u uVar) throws IOException {
        boolean z10;
        io.odeeo.internal.s0.a.checkNotNull(this.f72737f);
        io.odeeo.internal.s0.a.checkNotNull(this.f72740i);
        a aVar = this.f72743l;
        if (aVar != null && aVar.isSeeking()) {
            return this.f72743l.handlePendingSeek(iVar, uVar);
        }
        if (this.f72745n == -1) {
            this.f72745n = m.getFirstSampleNumber(iVar, this.f72740i);
            return 0;
        }
        int iLimit = this.f72733b.limit();
        if (iLimit < 32768) {
            int i10 = iVar.read(this.f72733b.getData(), iLimit, 32768 - iLimit);
            z10 = i10 == -1;
            if (!z10) {
                this.f72733b.setLimit(iLimit + i10);
            } else if (this.f72733b.bytesLeft() == 0) {
                b();
                return -1;
            }
        } else {
            z10 = false;
        }
        int position = this.f72733b.getPosition();
        int i11 = this.f72744m;
        int i12 = this.f72741j;
        if (i11 < i12) {
            x xVar = this.f72733b;
            xVar.skipBytes(Math.min(i12 - i11, xVar.bytesLeft()));
        }
        long jA = a(this.f72733b, z10);
        int position2 = this.f72733b.getPosition() - position;
        this.f72733b.setPosition(position);
        this.f72737f.sampleData(this.f72733b, position2);
        this.f72744m += position2;
        if (jA != -1) {
            b();
            this.f72744m = 0;
            this.f72745n = jA;
        }
        if (this.f72733b.bytesLeft() < 16) {
            int iBytesLeft = this.f72733b.bytesLeft();
            System.arraycopy(this.f72733b.getData(), this.f72733b.getPosition(), this.f72733b.getData(), 0, iBytesLeft);
            this.f72733b.setPosition(0);
            this.f72733b.setLimit(iBytesLeft);
        }
        return 0;
    }

    public final v a(long j10, long j11) {
        io.odeeo.internal.s0.a.checkNotNull(this.f72740i);
        p pVar = this.f72740i;
        if (pVar.f72552k != null) {
            return new o(pVar, j10);
        }
        if (j11 != -1 && pVar.f72551j > 0) {
            a aVar = new a(pVar, this.f72742k, j10, j11);
            this.f72743l = aVar;
            return aVar.getSeekMap();
        }
        return new v.b(pVar.getDurationUs());
    }

    public final long a(x xVar, boolean z10) {
        boolean zCheckAndReadFrameHeader;
        io.odeeo.internal.s0.a.checkNotNull(this.f72740i);
        int position = xVar.getPosition();
        while (position <= xVar.limit() - 16) {
            xVar.setPosition(position);
            if (m.checkAndReadFrameHeader(xVar, this.f72740i, this.f72742k, this.f72735d)) {
                xVar.setPosition(position);
                return this.f72735d.f72538a;
            }
            position++;
        }
        if (z10) {
            while (position <= xVar.limit() - this.f72741j) {
                xVar.setPosition(position);
                try {
                    zCheckAndReadFrameHeader = m.checkAndReadFrameHeader(xVar, this.f72740i, this.f72742k, this.f72735d);
                } catch (IndexOutOfBoundsException unused) {
                    zCheckAndReadFrameHeader = false;
                }
                if (xVar.getPosition() <= xVar.limit() ? zCheckAndReadFrameHeader : false) {
                    xVar.setPosition(position);
                    return this.f72735d.f72538a;
                }
                position++;
            }
            xVar.setPosition(xVar.limit());
            return -1L;
        }
        xVar.setPosition(position);
        return -1L;
    }
}
