package io.odeeo.internal.o;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.r;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.i;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.l;
import io.odeeo.internal.i.s;
import io.odeeo.internal.i.u;
import io.odeeo.internal.o.d;
import io.odeeo.internal.o.e;
import io.odeeo.internal.s0.x;
import io.odeeo.internal.u.a;
import io.odeeo.internal.z.g;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final l f73501u = new l() { // from class: qb.a
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return d.b();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final g.a f73502v = new g.a() { // from class: qb.b
        @Override // io.odeeo.internal.z.g.a
        public final boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
            return d.a(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f73504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f73505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r.a f73506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.i.r f73507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f73508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.i.x f73509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f73510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.odeeo.internal.i.x f73511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.odeeo.internal.i.x f73512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f73513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.u.a f73514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f73515m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f73516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f73517o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f73518p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f73519q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f73520r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f73521s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f73522t;

    public d() {
        this(0);
    }

    public static /* synthetic */ boolean a(int i10, int i11, int i12, int i13, int i14) {
        return (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) || (i11 == 77 && i12 == 76 && i13 == 76 && (i14 == 84 || i10 == 2));
    }

    public static /* synthetic */ h[] b() {
        return new h[]{new d()};
    }

    public final boolean c(i iVar) throws IOException {
        e eVar = this.f73519q;
        if (eVar != null) {
            long dataEndPosition = eVar.getDataEndPosition();
            if (dataEndPosition != -1 && iVar.getPeekPosition() > dataEndPosition - 4) {
                return true;
            }
        }
        try {
            return !iVar.peekFully(this.f73505c.getData(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final int d(i iVar) throws IOException {
        if (this.f73513k == 0) {
            try {
                b(iVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f73519q == null) {
            e eVarA = a(iVar);
            this.f73519q = eVarA;
            this.f73510h.seekMap(eVarA);
            this.f73512j.format(new t.b().setSampleMimeType(this.f73506d.f71813b).setMaxInputSize(4096).setChannelCount(this.f73506d.f71816e).setSampleRate(this.f73506d.f71815d).setEncoderDelay(this.f73507e.f72558a).setEncoderPadding(this.f73507e.f72559b).setMetadata((this.f73503a & 8) != 0 ? null : this.f73514l).build());
            this.f73517o = iVar.getPosition();
        } else if (this.f73517o != 0) {
            long position = iVar.getPosition();
            long j10 = this.f73517o;
            if (position < j10) {
                iVar.skipFully((int) (j10 - position));
            }
        }
        return e(iVar);
    }

    public void disableSeeking() {
        this.f73520r = true;
    }

    public final int e(i iVar) throws IOException {
        if (this.f73518p == 0) {
            iVar.resetPeekPosition();
            if (c(iVar)) {
                return -1;
            }
            this.f73505c.setPosition(0);
            int i10 = this.f73505c.readInt();
            if (!a(i10, this.f73513k) || r.getFrameSize(i10) == -1) {
                iVar.skipFully(1);
                this.f73513k = 0;
                return 0;
            }
            this.f73506d.setForHeaderData(i10);
            if (this.f73515m == -9223372036854775807L) {
                this.f73515m = this.f73519q.getTimeUs(iVar.getPosition());
                if (this.f73504b != -9223372036854775807L) {
                    this.f73515m += this.f73504b - this.f73519q.getTimeUs(0L);
                }
            }
            r.a aVar = this.f73506d;
            this.f73518p = aVar.f71814c;
            e eVar = this.f73519q;
            if (eVar instanceof b) {
                b bVar = (b) eVar;
                bVar.maybeAddSeekPoint(a(this.f73516n + ((long) aVar.f71818g)), iVar.getPosition() + ((long) this.f73506d.f71814c));
                if (this.f73521s && bVar.isTimeUsInIndex(this.f73522t)) {
                    this.f73521s = false;
                    this.f73512j = this.f73511i;
                }
            }
        }
        int iSampleData = this.f73512j.sampleData((io.odeeo.internal.r0.g) iVar, this.f73518p, true);
        if (iSampleData == -1) {
            return -1;
        }
        int i11 = this.f73518p - iSampleData;
        this.f73518p = i11;
        if (i11 > 0) {
            return 0;
        }
        this.f73512j.sampleMetadata(a(this.f73516n), 1, this.f73506d.f71814c, 0, null);
        this.f73516n += (long) this.f73506d.f71818g;
        this.f73518p = 0;
        return 0;
    }

    @Override // io.odeeo.internal.i.h
    public void init(j jVar) {
        this.f73510h = jVar;
        io.odeeo.internal.i.x xVarTrack = jVar.track(0, 1);
        this.f73511i = xVarTrack;
        this.f73512j = xVarTrack;
        this.f73510h.endTracks();
    }

    @Override // io.odeeo.internal.i.h
    public int read(i iVar, u uVar) throws IOException {
        a();
        int iD = d(iVar);
        if (iD == -1 && (this.f73519q instanceof b)) {
            long jA = a(this.f73516n);
            if (this.f73519q.getDurationUs() != jA) {
                ((b) this.f73519q).a(jA);
                this.f73510h.seekMap(this.f73519q);
            }
        }
        return iD;
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        this.f73513k = 0;
        this.f73515m = -9223372036854775807L;
        this.f73516n = 0L;
        this.f73518p = 0;
        this.f73522t = j11;
        e eVar = this.f73519q;
        if (!(eVar instanceof b) || ((b) eVar).isTimeUsInIndex(j11)) {
            return;
        }
        this.f73521s = true;
        this.f73512j = this.f73509g;
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(i iVar) throws IOException {
        return b(iVar, true);
    }

    public d(int i10) {
        this(i10, -9223372036854775807L);
    }

    public static boolean a(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    public final boolean b(i iVar, boolean z10) throws IOException {
        int peekPosition;
        int i10;
        int frameSize;
        int i11 = z10 ? 32768 : 131072;
        iVar.resetPeekPosition();
        if (iVar.getPosition() == 0) {
            io.odeeo.internal.u.a aVarPeekId3Data = this.f73508f.peekId3Data(iVar, (this.f73503a & 8) == 0 ? null : f73502v);
            this.f73514l = aVarPeekId3Data;
            if (aVarPeekId3Data != null) {
                this.f73507e.setFromMetadata(aVarPeekId3Data);
            }
            peekPosition = (int) iVar.getPeekPosition();
            if (!z10) {
                iVar.skipFully(peekPosition);
            }
            i10 = 0;
        } else {
            peekPosition = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (!c(iVar)) {
                this.f73505c.setPosition(0);
                int i14 = this.f73505c.readInt();
                if ((i10 == 0 || a(i14, i10)) && (frameSize = r.getFrameSize(i14)) != -1) {
                    i12++;
                    if (i12 != 1) {
                        if (i12 == 4) {
                            break;
                        }
                    } else {
                        this.f73506d.setForHeaderData(i14);
                        i10 = i14;
                    }
                    iVar.advancePeekPosition(frameSize - 4);
                } else {
                    int i15 = i13 + 1;
                    if (i13 == i11) {
                        if (z10) {
                            return false;
                        }
                        throw g0.createForMalformedContainer("Searched too many bytes.", null);
                    }
                    if (z10) {
                        iVar.resetPeekPosition();
                        iVar.advancePeekPosition(peekPosition + i15);
                    } else {
                        iVar.skipFully(1);
                    }
                    i12 = 0;
                    i13 = i15;
                    i10 = 0;
                }
            } else if (i12 <= 0) {
                throw new EOFException();
            }
        }
        if (z10) {
            iVar.skipFully(peekPosition + i13);
        } else {
            iVar.resetPeekPosition();
        }
        this.f73513k = i10;
        return true;
    }

    public d(int i10, long j10) {
        this.f73503a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f73504b = j10;
        this.f73505c = new x(10);
        this.f73506d = new r.a();
        this.f73507e = new io.odeeo.internal.i.r();
        this.f73515m = -9223372036854775807L;
        this.f73508f = new s();
        io.odeeo.internal.i.g gVar = new io.odeeo.internal.i.g();
        this.f73509g = gVar;
        this.f73512j = gVar;
    }

    public final long a(long j10) {
        return this.f73515m + ((j10 * 1000000) / ((long) this.f73506d.f71815d));
    }

    public final e a(i iVar) throws IOException {
        long jA;
        long dataEndPosition;
        e eVarB = b(iVar);
        c cVarA = a(this.f73514l, iVar.getPosition());
        if (this.f73520r) {
            return new e.a();
        }
        if ((this.f73503a & 4) != 0) {
            if (cVarA != null) {
                jA = cVarA.getDurationUs();
                dataEndPosition = cVarA.getDataEndPosition();
            } else if (eVarB != null) {
                jA = eVarB.getDurationUs();
                dataEndPosition = eVarB.getDataEndPosition();
            } else {
                jA = a(this.f73514l);
                dataEndPosition = -1;
            }
            eVarB = new b(jA, iVar.getPosition(), dataEndPosition);
        } else if (cVarA != null) {
            eVarB = cVarA;
        } else if (eVarB == null) {
            eVarB = null;
        }
        if (eVarB == null || !(eVarB.isSeekable() || (this.f73503a & 1) == 0)) {
            return a(iVar, (this.f73503a & 2) != 0);
        }
        return eVarB;
    }

    public final e a(i iVar, boolean z10) throws IOException {
        iVar.peekFully(this.f73505c.getData(), 0, 4);
        this.f73505c.setPosition(0);
        this.f73506d.setForHeaderData(this.f73505c.readInt());
        return new a(iVar.getLength(), iVar.getPosition(), this.f73506d, z10);
    }

    public final void a() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f73511i);
        io.odeeo.internal.s0.g0.castNonNull(this.f73510h);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.odeeo.internal.o.e b(io.odeeo.internal.i.i r11) throws java.io.IOException {
        /*
            r10 = this;
            io.odeeo.internal.s0.x r5 = new io.odeeo.internal.s0.x
            io.odeeo.internal.f.r$a r0 = r10.f73506d
            int r0 = r0.f71814c
            r5.<init>(r0)
            byte[] r0 = r5.getData()
            io.odeeo.internal.f.r$a r1 = r10.f73506d
            int r1 = r1.f71814c
            r6 = 0
            r11.peekFully(r0, r6, r1)
            io.odeeo.internal.f.r$a r0 = r10.f73506d
            int r1 = r0.f71812a
            r2 = 1
            r1 = r1 & r2
            if (r1 == 0) goto L25
            int r0 = r0.f71816e
            if (r0 == r2) goto L29
            r0 = 36
        L23:
            r7 = r0
            goto L2f
        L25:
            int r0 = r0.f71816e
            if (r0 == r2) goto L2c
        L29:
            r0 = 21
            goto L23
        L2c:
            r0 = 13
            goto L23
        L2f:
            int r8 = a(r5, r7)
            r0 = 1483304551(0x58696e67, float:1.02664153E15)
            r9 = 1231971951(0x496e666f, float:976486.94)
            if (r8 == r0) goto L5e
            if (r8 != r9) goto L3e
            goto L5e
        L3e:
            r0 = 1447187017(0x56425249, float:5.3414667E13)
            if (r8 != r0) goto L59
            long r0 = r11.getLength()
            long r2 = r11.getPosition()
            io.odeeo.internal.f.r$a r4 = r10.f73506d
            io.odeeo.internal.o.f r0 = io.odeeo.internal.o.f.create(r0, r2, r4, r5)
            io.odeeo.internal.f.r$a r1 = r10.f73506d
            int r1 = r1.f71814c
            r11.skipFully(r1)
            goto Lae
        L59:
            r11.resetPeekPosition()
            r0 = 0
            goto Lae
        L5e:
            long r0 = r11.getLength()
            long r2 = r11.getPosition()
            io.odeeo.internal.f.r$a r4 = r10.f73506d
            io.odeeo.internal.o.g r0 = io.odeeo.internal.o.g.create(r0, r2, r4, r5)
            if (r0 == 0) goto L98
            io.odeeo.internal.i.r r1 = r10.f73507e
            boolean r1 = r1.hasGaplessInfo()
            if (r1 != 0) goto L98
            r11.resetPeekPosition()
            int r7 = r7 + 141
            r11.advancePeekPosition(r7)
            io.odeeo.internal.s0.x r1 = r10.f73505c
            byte[] r1 = r1.getData()
            r2 = 3
            r11.peekFully(r1, r6, r2)
            io.odeeo.internal.s0.x r1 = r10.f73505c
            r1.setPosition(r6)
            io.odeeo.internal.i.r r1 = r10.f73507e
            io.odeeo.internal.s0.x r2 = r10.f73505c
            int r2 = r2.readUnsignedInt24()
            r1.setFromXingHeaderValue(r2)
        L98:
            io.odeeo.internal.f.r$a r1 = r10.f73506d
            int r1 = r1.f71814c
            r11.skipFully(r1)
            if (r0 == 0) goto Lae
            boolean r1 = r0.isSeekable()
            if (r1 != 0) goto Lae
            if (r8 != r9) goto Lae
            io.odeeo.internal.o.e r11 = r10.a(r11, r6)
            return r11
        Lae:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.o.d.b(io.odeeo.internal.i.i):io.odeeo.internal.o.e");
    }

    public static int a(x xVar, int i10) {
        if (xVar.limit() >= i10 + 4) {
            xVar.setPosition(i10);
            int i11 = xVar.readInt();
            if (i11 == 1483304551 || i11 == 1231971951) {
                return i11;
            }
        }
        if (xVar.limit() < 40) {
            return 0;
        }
        xVar.setPosition(36);
        return xVar.readInt() == 1447187017 ? 1447187017 : 0;
    }

    @Nullable
    public static c a(@Nullable io.odeeo.internal.u.a aVar, long j10) {
        if (aVar == null) {
            return null;
        }
        int length = aVar.length();
        for (int i10 = 0; i10 < length; i10++) {
            a.b bVar = aVar.get(i10);
            if (bVar instanceof io.odeeo.internal.z.j) {
                return c.create(j10, (io.odeeo.internal.z.j) bVar, a(aVar));
            }
        }
        return null;
    }

    public static long a(@Nullable io.odeeo.internal.u.a aVar) {
        if (aVar == null) {
            return -9223372036854775807L;
        }
        int length = aVar.length();
        for (int i10 = 0; i10 < length; i10++) {
            a.b bVar = aVar.get(i10);
            if (bVar instanceof io.odeeo.internal.z.l) {
                io.odeeo.internal.z.l lVar = (io.odeeo.internal.z.l) bVar;
                if (lVar.f76419a.equals("TLEN")) {
                    return io.odeeo.internal.s0.g0.msToUs(Long.parseLong(lVar.f76431c));
                }
            }
        }
        return -9223372036854775807L;
    }
}
