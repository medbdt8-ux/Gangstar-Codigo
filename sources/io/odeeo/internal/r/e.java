package io.odeeo.internal.r;

import io.odeeo.internal.d.g0;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.v;
import io.odeeo.internal.r.d0;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements io.odeeo.internal.i.h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final io.odeeo.internal.i.l f74318m = new io.odeeo.internal.i.l() { // from class: wb.d
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return io.odeeo.internal.r.e.a();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f74320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.s0.w f74323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.odeeo.internal.i.j f74324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f74326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f74328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f74329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f74330l;

    public e() {
        this(0);
    }

    public static /* synthetic */ io.odeeo.internal.i.h[] a() {
        return new io.odeeo.internal.i.h[]{new e()};
    }

    public final int b(io.odeeo.internal.i.i iVar) throws IOException {
        int i10 = 0;
        while (true) {
            iVar.peekFully(this.f74322d.getData(), 0, 10);
            this.f74322d.setPosition(0);
            if (this.f74322d.readUnsignedInt24() != 4801587) {
                break;
            }
            this.f74322d.skipBytes(3);
            int synchSafeInt = this.f74322d.readSynchSafeInt();
            i10 += synchSafeInt + 10;
            iVar.advancePeekPosition(synchSafeInt);
        }
        iVar.resetPeekPosition();
        iVar.advancePeekPosition(i10);
        if (this.f74326h == -1) {
            this.f74326h = i10;
        }
        return i10;
    }

    @Override // io.odeeo.internal.i.h
    public void init(io.odeeo.internal.i.j jVar) {
        this.f74324f = jVar;
        this.f74320b.createTracks(jVar, new d0.d(0, 1));
        jVar.endTracks();
    }

    @Override // io.odeeo.internal.i.h
    public int read(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar) throws IOException {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74324f);
        long length = iVar.getLength();
        int i10 = this.f74319a;
        if ((i10 & 2) != 0 || ((i10 & 1) != 0 && length != -1)) {
            a(iVar);
        }
        int i11 = iVar.read(this.f74321c.getData(), 0, 2048);
        boolean z10 = i11 == -1;
        b(length, z10);
        if (z10) {
            return -1;
        }
        this.f74321c.setPosition(0);
        this.f74321c.setLimit(i11);
        if (!this.f74329k) {
            this.f74320b.packetStarted(this.f74325g, 4);
            this.f74329k = true;
        }
        this.f74320b.consume(this.f74321c);
        return 0;
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        this.f74329k = false;
        this.f74320b.seek();
        this.f74325g = j11;
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(io.odeeo.internal.i.i iVar) throws IOException {
        int iB = b(iVar);
        int i10 = iB;
        int i11 = 0;
        int i12 = 0;
        do {
            iVar.peekFully(this.f74322d.getData(), 0, 2);
            this.f74322d.setPosition(0);
            if (f.isAdtsSyncWord(this.f74322d.readUnsignedShort())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                iVar.peekFully(this.f74322d.getData(), 0, 4);
                this.f74323e.setPosition(14);
                int bits = this.f74323e.readBits(13);
                if (bits <= 6) {
                    i10++;
                    iVar.resetPeekPosition();
                    iVar.advancePeekPosition(i10);
                } else {
                    iVar.advancePeekPosition(bits - 6);
                    i12 += bits;
                }
            } else {
                i10++;
                iVar.resetPeekPosition();
                iVar.advancePeekPosition(i10);
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - iB < 8192);
        return false;
    }

    public e(int i10) {
        this.f74319a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f74320b = new f(true);
        this.f74321c = new io.odeeo.internal.s0.x(2048);
        this.f74327i = -1;
        this.f74326h = -1L;
        io.odeeo.internal.s0.x xVar = new io.odeeo.internal.s0.x(10);
        this.f74322d = xVar;
        this.f74323e = new io.odeeo.internal.s0.w(xVar.getData());
    }

    public final void a(io.odeeo.internal.i.i iVar) throws IOException {
        int bits;
        if (this.f74328j) {
            return;
        }
        this.f74327i = -1;
        iVar.resetPeekPosition();
        long j10 = 0;
        if (iVar.getPosition() == 0) {
            b(iVar);
        }
        int i10 = 0;
        int i11 = 0;
        do {
            try {
                if (!iVar.peekFully(this.f74322d.getData(), 0, 2, true)) {
                    break;
                }
                this.f74322d.setPosition(0);
                if (!f.isAdtsSyncWord(this.f74322d.readUnsignedShort())) {
                    break;
                }
                if (!iVar.peekFully(this.f74322d.getData(), 0, 4, true)) {
                    break;
                }
                this.f74323e.setPosition(14);
                bits = this.f74323e.readBits(13);
                if (bits <= 6) {
                    this.f74328j = true;
                    throw g0.createForMalformedContainer("Malformed ADTS stream", null);
                }
                j10 += (long) bits;
                i11++;
                if (i11 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (iVar.advancePeekPosition(bits - 6, true));
        i10 = i11;
        iVar.resetPeekPosition();
        if (i10 > 0) {
            this.f74327i = (int) (j10 / ((long) i10));
        } else {
            this.f74327i = -1;
        }
        this.f74328j = true;
    }

    public final void b(long j10, boolean z10) {
        if (this.f74330l) {
            return;
        }
        boolean z11 = (this.f74319a & 1) != 0 && this.f74327i > 0;
        if (z11 && this.f74320b.getSampleDurationUs() == -9223372036854775807L && !z10) {
            return;
        }
        if (z11 && this.f74320b.getSampleDurationUs() != -9223372036854775807L) {
            this.f74324f.seekMap(a(j10, (this.f74319a & 2) != 0));
        } else {
            this.f74324f.seekMap(new v.b(-9223372036854775807L));
        }
        this.f74330l = true;
    }

    public final io.odeeo.internal.i.v a(long j10, boolean z10) {
        return new io.odeeo.internal.i.d(j10, this.f74326h, a(this.f74327i, this.f74320b.getSampleDurationUs()), this.f74327i, z10);
    }

    public static int a(int i10, long j10) {
        return (int) ((((long) (i10 * 8)) * 1000000) / j10);
    }
}
