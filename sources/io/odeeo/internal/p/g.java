package io.odeeo.internal.p;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.mp4.Atom;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.r;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.w;
import io.odeeo.internal.i.y;
import io.odeeo.internal.p.a;
import io.odeeo.internal.p.g;
import io.odeeo.internal.p.k;
import io.odeeo.internal.s0.x;
import io.odeeo.internal.u.a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements io.odeeo.internal.i.h, v {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final io.odeeo.internal.i.l f73710y = new io.odeeo.internal.i.l() { // from class: sb.c
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return g.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f73712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f73713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f73714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f73715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque<a.C0995a> f73716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f73717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<a.b> f73718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f73719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f73720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f73721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f73722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public x f73723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f73724n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f73725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f73726p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f73727q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public io.odeeo.internal.i.j f73728r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a[] f73729s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long[][] f73730t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f73731u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f73732v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f73733w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.a0.b f73734x;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f73735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n f73736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.i.x f73737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final y f73738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f73739e;

        public a(k kVar, n nVar, io.odeeo.internal.i.x xVar) {
            this.f73735a = kVar;
            this.f73736b = nVar;
            this.f73737c = xVar;
            this.f73738d = "audio/true-hd".equals(kVar.f73757f.f71248l) ? new y() : null;
        }
    }

    public g() {
        this(0);
    }

    public static int a(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    public static boolean b(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473;
    }

    public static boolean c(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    @Override // io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f73732v;
    }

    @Override // io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        long j11;
        long jA;
        long j12;
        long j13;
        int indexOfLaterOrEqualSynchronizationSample;
        if (((a[]) io.odeeo.internal.s0.a.checkNotNull(this.f73729s)).length == 0) {
            return new v.a(w.f72570c);
        }
        int i10 = this.f73731u;
        if (i10 != -1) {
            n nVar = this.f73729s[i10].f73736b;
            int iA = a(nVar, j10);
            if (iA == -1) {
                return new v.a(w.f72570c);
            }
            long j14 = nVar.f73791f[iA];
            j11 = nVar.f73788c[iA];
            if (j14 >= j10 || iA >= nVar.f73787b - 1 || (indexOfLaterOrEqualSynchronizationSample = nVar.getIndexOfLaterOrEqualSynchronizationSample(j10)) == -1 || indexOfLaterOrEqualSynchronizationSample == iA) {
                j13 = -1;
                j12 = -9223372036854775807L;
            } else {
                j12 = nVar.f73791f[indexOfLaterOrEqualSynchronizationSample];
                j13 = nVar.f73788c[indexOfLaterOrEqualSynchronizationSample];
            }
            jA = j13;
            j10 = j14;
        } else {
            j11 = Long.MAX_VALUE;
            jA = -1;
            j12 = -9223372036854775807L;
        }
        int i11 = 0;
        while (true) {
            a[] aVarArr = this.f73729s;
            if (i11 >= aVarArr.length) {
                break;
            }
            if (i11 != this.f73731u) {
                n nVar2 = aVarArr[i11].f73736b;
                long jA2 = a(nVar2, j10, j11);
                if (j12 != -9223372036854775807L) {
                    jA = a(nVar2, j12, jA);
                }
                j11 = jA2;
            }
            i11++;
        }
        w wVar = new w(j10, j11);
        return j12 == -9223372036854775807L ? new v.a(wVar) : new v.a(wVar, new w(j12, jA));
    }

    @Override // io.odeeo.internal.i.h
    public void init(io.odeeo.internal.i.j jVar) {
        this.f73728r = jVar;
    }

    @Override // io.odeeo.internal.i.v
    public boolean isSeekable() {
        return true;
    }

    @Override // io.odeeo.internal.i.h
    public int read(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        while (true) {
            int i10 = this.f73719i;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return b(iVar, uVar);
                    }
                    if (i10 == 3) {
                        return c(iVar, uVar);
                    }
                    throw new IllegalStateException();
                }
                if (a(iVar, uVar)) {
                    return 1;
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
        this.f73716f.clear();
        this.f73722l = 0;
        this.f73724n = -1;
        this.f73725o = 0;
        this.f73726p = 0;
        this.f73727q = 0;
        if (j10 == 0) {
            if (this.f73719i != 3) {
                a();
                return;
            } else {
                this.f73717g.reset();
                this.f73718h.clear();
                return;
            }
        }
        a[] aVarArr = this.f73729s;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                a(aVar, j11);
                y yVar = aVar.f73738d;
                if (yVar != null) {
                    yVar.reset();
                }
            }
        }
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(io.odeeo.internal.i.i iVar) throws IOException {
        return j.sniffUnfragmented(iVar, (this.f73711a & 2) != 0);
    }

    public g(int i10) {
        this.f73711a = i10;
        this.f73719i = (i10 & 4) != 0 ? 3 : 0;
        this.f73717g = new i();
        this.f73718h = new ArrayList();
        this.f73715e = new x(16);
        this.f73716f = new ArrayDeque<>();
        this.f73712b = new x(io.odeeo.internal.s0.u.f74946a);
        this.f73713c = new x(4);
        this.f73714d = new x();
        this.f73724n = -1;
    }

    public static /* synthetic */ k a(k kVar) {
        return kVar;
    }

    public static /* synthetic */ io.odeeo.internal.i.h[] b() {
        return new io.odeeo.internal.i.h[]{new g()};
    }

    public final int c(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        int i10 = this.f73717g.read(iVar, uVar, this.f73718h);
        if (i10 == 1 && uVar.f72565a == 0) {
            a();
        }
        return i10;
    }

    public final void a() {
        this.f73719i = 0;
        this.f73722l = 0;
    }

    public final boolean b(io.odeeo.internal.i.i iVar) throws IOException {
        a.C0995a c0995aPeek;
        if (this.f73722l == 0) {
            if (!iVar.readFully(this.f73715e.getData(), 0, 8, true)) {
                c();
                return false;
            }
            this.f73722l = 8;
            this.f73715e.setPosition(0);
            this.f73721k = this.f73715e.readUnsignedInt();
            this.f73720j = this.f73715e.readInt();
        }
        long j10 = this.f73721k;
        if (j10 == 1) {
            iVar.readFully(this.f73715e.getData(), 8, 8);
            this.f73722l += 8;
            this.f73721k = this.f73715e.readUnsignedLongToLong();
        } else if (j10 == 0) {
            long length = iVar.getLength();
            if (length == -1 && (c0995aPeek = this.f73716f.peek()) != null) {
                length = c0995aPeek.f73630b;
            }
            if (length != -1) {
                this.f73721k = (length - iVar.getPosition()) + ((long) this.f73722l);
            }
        }
        if (this.f73721k >= this.f73722l) {
            if (b(this.f73720j)) {
                long position = iVar.getPosition();
                long j11 = this.f73721k;
                long j12 = this.f73722l;
                long j13 = (position + j11) - j12;
                if (j11 != j12 && this.f73720j == 1835365473) {
                    a(iVar);
                }
                this.f73716f.push(new a.C0995a(this.f73720j, j13));
                if (this.f73721k == this.f73722l) {
                    b(j13);
                } else {
                    a();
                }
            } else if (c(this.f73720j)) {
                io.odeeo.internal.s0.a.checkState(this.f73722l == 8);
                io.odeeo.internal.s0.a.checkState(this.f73721k <= 2147483647L);
                x xVar = new x((int) this.f73721k);
                System.arraycopy(this.f73715e.getData(), 0, xVar.getData(), 0, 8);
                this.f73723m = xVar;
                this.f73719i = 1;
            } else {
                c(iVar.getPosition() - ((long) this.f73722l));
                this.f73723m = null;
                this.f73719i = 1;
            }
            return true;
        }
        throw g0.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
    }

    public final boolean a(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        boolean z10;
        long j10 = this.f73721k - ((long) this.f73722l);
        long position = iVar.getPosition() + j10;
        x xVar = this.f73723m;
        if (xVar != null) {
            iVar.readFully(xVar.getData(), this.f73722l, (int) j10);
            if (this.f73720j == 1718909296) {
                this.f73733w = a(xVar);
            } else if (!this.f73716f.isEmpty()) {
                this.f73716f.peek().add(new a.b(this.f73720j, xVar));
            }
        } else if (j10 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            iVar.skipFully((int) j10);
        } else {
            uVar.f72565a = iVar.getPosition() + j10;
            z10 = true;
            b(position);
            return (z10 || this.f73719i == 2) ? false : true;
        }
        z10 = false;
        b(position);
        if (z10) {
        }
    }

    public final void c() {
        if (this.f73733w != 2 || (this.f73711a & 2) == 0) {
            return;
        }
        io.odeeo.internal.i.j jVar = (io.odeeo.internal.i.j) io.odeeo.internal.s0.a.checkNotNull(this.f73728r);
        jVar.track(0, 4).format(new t.b().setMetadata(this.f73734x == null ? null : new io.odeeo.internal.u.a(this.f73734x)).build());
        jVar.endTracks();
        jVar.seekMap(new v.b(-9223372036854775807L));
    }

    public final void c(long j10) {
        if (this.f73720j == 1836086884) {
            long j11 = this.f73722l;
            this.f73734x = new io.odeeo.internal.a0.b(0L, j10, -9223372036854775807L, j10 + j11, this.f73721k - j11);
        }
    }

    public final void a(a.C0995a c0995a) throws g0 {
        io.odeeo.internal.u.a aVar;
        io.odeeo.internal.u.a aVar2;
        ArrayList arrayList;
        List<n> list;
        int i10;
        int i11;
        ArrayList arrayList2 = new ArrayList();
        boolean z10 = this.f73733w == 1;
        r rVar = new r();
        a.b leafAtomOfType = c0995a.getLeafAtomOfType(Atom.TYPE_udta);
        if (leafAtomOfType != null) {
            Pair<io.odeeo.internal.u.a, io.odeeo.internal.u.a> udta = b.parseUdta(leafAtomOfType);
            io.odeeo.internal.u.a aVar3 = (io.odeeo.internal.u.a) udta.first;
            io.odeeo.internal.u.a aVar4 = (io.odeeo.internal.u.a) udta.second;
            if (aVar3 != null) {
                rVar.setFromMetadata(aVar3);
            }
            aVar = aVar4;
            aVar2 = aVar3;
        } else {
            aVar = null;
            aVar2 = null;
        }
        a.C0995a containerAtomOfType = c0995a.getContainerAtomOfType(Atom.TYPE_meta);
        io.odeeo.internal.u.a mdtaFromMeta = containerAtomOfType != null ? b.parseMdtaFromMeta(containerAtomOfType) : null;
        List<n> traks = b.parseTraks(c0995a, rVar, -9223372036854775807L, null, (this.f73711a & 1) != 0, z10, new io.odeeo.internal.v0.k() { // from class: sb.d
            @Override // io.odeeo.internal.v0.k
            public final Object apply(Object obj) {
                return g.a((k) obj);
            }
        });
        io.odeeo.internal.i.j jVar = (io.odeeo.internal.i.j) io.odeeo.internal.s0.a.checkNotNull(this.f73728r);
        int size = traks.size();
        int i12 = 0;
        int size2 = -1;
        long j10 = -9223372036854775807L;
        while (i12 < size) {
            n nVar = traks.get(i12);
            if (nVar.f73787b == 0) {
                list = traks;
                i10 = size;
                arrayList = arrayList2;
            } else {
                k kVar = nVar.f73786a;
                int i13 = size2;
                arrayList = arrayList2;
                long j11 = kVar.f73756e;
                if (j11 == -9223372036854775807L) {
                    j11 = nVar.f73793h;
                }
                long jMax = Math.max(j10, j11);
                list = traks;
                i10 = size;
                a aVar5 = new a(kVar, nVar, jVar.track(i12, kVar.f73753b));
                if ("audio/true-hd".equals(kVar.f73757f.f71248l)) {
                    i11 = nVar.f73790e * 16;
                } else {
                    i11 = nVar.f73790e + 30;
                }
                t.b bVarBuildUpon = kVar.f73757f.buildUpon();
                bVarBuildUpon.setMaxInputSize(i11);
                if (kVar.f73753b == 2 && j11 > 0) {
                    int i14 = nVar.f73787b;
                    if (i14 > 1) {
                        bVarBuildUpon.setFrameRate(i14 / (j11 / 1000000.0f));
                    }
                }
                f.setFormatGaplessInfo(kVar.f73753b, rVar, bVarBuildUpon);
                f.setFormatMetadata(kVar.f73753b, aVar2, mdtaFromMeta, bVarBuildUpon, aVar, this.f73718h.isEmpty() ? null : new io.odeeo.internal.u.a(this.f73718h));
                aVar5.f73737c.format(bVarBuildUpon.build());
                size2 = (kVar.f73753b == 2 && i13 == -1) ? arrayList.size() : i13;
                arrayList.add(aVar5);
                j10 = jMax;
            }
            i12++;
            arrayList2 = arrayList;
            traks = list;
            size = i10;
        }
        this.f73731u = size2;
        this.f73732v = j10;
        a[] aVarArr = (a[]) arrayList2.toArray(new a[0]);
        this.f73729s = aVarArr;
        this.f73730t = a(aVarArr);
        jVar.endTracks();
        jVar.seekMap(this);
    }

    public final void b(long j10) throws g0 {
        while (!this.f73716f.isEmpty() && this.f73716f.peek().f73630b == j10) {
            a.C0995a c0995aPop = this.f73716f.pop();
            if (c0995aPop.f73629a == 1836019574) {
                a(c0995aPop);
                this.f73716f.clear();
                this.f73719i = 2;
            } else if (!this.f73716f.isEmpty()) {
                this.f73716f.peek().add(c0995aPop);
            }
        }
        if (this.f73719i != 2) {
            a();
        }
    }

    public final int b(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        int i10;
        u uVar2;
        long position = iVar.getPosition();
        if (this.f73724n == -1) {
            int iA = a(position);
            this.f73724n = iA;
            if (iA == -1) {
                return -1;
            }
        }
        a aVar = ((a[]) io.odeeo.internal.s0.g0.castNonNull(this.f73729s))[this.f73724n];
        io.odeeo.internal.i.x xVar = aVar.f73737c;
        int i11 = aVar.f73739e;
        n nVar = aVar.f73736b;
        long j10 = nVar.f73788c[i11];
        int i12 = nVar.f73789d[i11];
        y yVar = aVar.f73738d;
        long j11 = (j10 - position) + ((long) this.f73725o);
        if (j11 < 0) {
            i10 = 1;
            uVar2 = uVar;
        } else {
            if (j11 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                if (aVar.f73735a.f73758g == 1) {
                    j11 += 8;
                    i12 -= 8;
                }
                iVar.skipFully((int) j11);
                k kVar = aVar.f73735a;
                if (kVar.f73761j != 0) {
                    byte[] data = this.f73713c.getData();
                    data[0] = 0;
                    data[1] = 0;
                    data[2] = 0;
                    int i13 = aVar.f73735a.f73761j;
                    int i14 = 4 - i13;
                    while (this.f73726p < i12) {
                        int i15 = this.f73727q;
                        if (i15 == 0) {
                            iVar.readFully(data, i14, i13);
                            this.f73725o += i13;
                            this.f73713c.setPosition(0);
                            int i16 = this.f73713c.readInt();
                            if (i16 >= 0) {
                                this.f73727q = i16;
                                this.f73712b.setPosition(0);
                                xVar.sampleData(this.f73712b, 4);
                                this.f73726p += 4;
                                i12 += i14;
                            } else {
                                throw g0.createForMalformedContainer("Invalid NAL length", null);
                            }
                        } else {
                            int iSampleData = xVar.sampleData((io.odeeo.internal.r0.g) iVar, i15, false);
                            this.f73725o += iSampleData;
                            this.f73726p += iSampleData;
                            this.f73727q -= iSampleData;
                        }
                    }
                } else {
                    if (MimeTypes.AUDIO_AC4.equals(kVar.f73757f.f71248l)) {
                        if (this.f73726p == 0) {
                            io.odeeo.internal.f.c.getAc4SampleHeader(i12, this.f73714d);
                            xVar.sampleData(this.f73714d, 7);
                            this.f73726p += 7;
                        }
                        i12 += 7;
                    } else if (yVar != null) {
                        yVar.startSample(iVar);
                    }
                    while (true) {
                        int i17 = this.f73726p;
                        if (i17 >= i12) {
                            break;
                        }
                        int iSampleData2 = xVar.sampleData((io.odeeo.internal.r0.g) iVar, i12 - i17, false);
                        this.f73725o += iSampleData2;
                        this.f73726p += iSampleData2;
                        this.f73727q -= iSampleData2;
                    }
                }
                int i18 = i12;
                n nVar2 = aVar.f73736b;
                long j12 = nVar2.f73791f[i11];
                int i19 = nVar2.f73792g[i11];
                if (yVar != null) {
                    yVar.sampleMetadata(xVar, j12, i19, i18, 0, null);
                    if (i11 + 1 == aVar.f73736b.f73787b) {
                        yVar.outputPendingSampleMetadata(xVar, null);
                    }
                } else {
                    xVar.sampleMetadata(j12, i19, i18, 0, null);
                }
                aVar.f73739e++;
                this.f73724n = -1;
                this.f73725o = 0;
                this.f73726p = 0;
                this.f73727q = 0;
                return 0;
            }
            uVar2 = uVar;
            i10 = 1;
        }
        uVar2.f72565a = j10;
        return i10;
    }

    public final int a(long j10) {
        int i10 = -1;
        int i11 = -1;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        for (int i12 = 0; i12 < ((a[]) io.odeeo.internal.s0.g0.castNonNull(this.f73729s)).length; i12++) {
            a aVar = this.f73729s[i12];
            int i13 = aVar.f73739e;
            n nVar = aVar.f73736b;
            if (i13 != nVar.f73787b) {
                long j14 = nVar.f73788c[i13];
                long j15 = ((long[][]) io.odeeo.internal.s0.g0.castNonNull(this.f73730t))[i12][i13];
                long j16 = j14 - j10;
                boolean z12 = j16 < 0 || j16 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z12 && z11) || (z12 == z11 && j16 < j13)) {
                    z11 = z12;
                    j13 = j16;
                    i11 = i12;
                    j12 = j15;
                }
                if (j15 < j11) {
                    z10 = z12;
                    i10 = i12;
                    j11 = j15;
                }
            }
        }
        return (j11 == Long.MAX_VALUE || !z10 || j12 < j11 + 10485760) ? i11 : i10;
    }

    public final void a(a aVar, long j10) {
        n nVar = aVar.f73736b;
        int indexOfEarlierOrEqualSynchronizationSample = nVar.getIndexOfEarlierOrEqualSynchronizationSample(j10);
        if (indexOfEarlierOrEqualSynchronizationSample == -1) {
            indexOfEarlierOrEqualSynchronizationSample = nVar.getIndexOfLaterOrEqualSynchronizationSample(j10);
        }
        aVar.f73739e = indexOfEarlierOrEqualSynchronizationSample;
    }

    public final void a(io.odeeo.internal.i.i iVar) throws IOException {
        this.f73714d.reset(8);
        iVar.peekFully(this.f73714d.getData(), 0, 8);
        b.maybeSkipRemainingMetaAtomHeaderBytes(this.f73714d);
        iVar.skipFully(this.f73714d.getPosition());
        iVar.resetPeekPosition();
    }

    public static long[][] a(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            jArr[i10] = new long[aVarArr[i10].f73736b.f73787b];
            jArr2[i10] = aVarArr[i10].f73736b.f73791f[0];
        }
        long j10 = 0;
        int i11 = 0;
        while (i11 < aVarArr.length) {
            long j11 = Long.MAX_VALUE;
            int i12 = -1;
            for (int i13 = 0; i13 < aVarArr.length; i13++) {
                if (!zArr[i13]) {
                    long j12 = jArr2[i13];
                    if (j12 <= j11) {
                        i12 = i13;
                        j11 = j12;
                    }
                }
            }
            int i14 = iArr[i12];
            long[] jArr3 = jArr[i12];
            jArr3[i14] = j10;
            n nVar = aVarArr[i12].f73736b;
            j10 += (long) nVar.f73789d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = nVar.f73791f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    public static long a(n nVar, long j10, long j11) {
        int iA = a(nVar, j10);
        return iA == -1 ? j11 : Math.min(nVar.f73788c[iA], j11);
    }

    public static int a(n nVar, long j10) {
        int indexOfEarlierOrEqualSynchronizationSample = nVar.getIndexOfEarlierOrEqualSynchronizationSample(j10);
        return indexOfEarlierOrEqualSynchronizationSample == -1 ? nVar.getIndexOfLaterOrEqualSynchronizationSample(j10) : indexOfEarlierOrEqualSynchronizationSample;
    }

    public static int a(x xVar) {
        xVar.setPosition(8);
        int iA = a(xVar.readInt());
        if (iA != 0) {
            return iA;
        }
        xVar.skipBytes(4);
        while (xVar.bytesLeft() > 0) {
            int iA2 = a(xVar.readInt());
            if (iA2 != 0) {
                return iA2;
            }
        }
        return 0;
    }
}
