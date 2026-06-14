package io.odeeo.internal.p;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.mp4.Atom;
import io.odeeo.internal.d.t;
import io.odeeo.internal.h.e;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.r;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.x;
import io.odeeo.internal.p.a;
import io.odeeo.internal.p.e;
import io.odeeo.internal.p.k;
import io.odeeo.internal.s0.e0;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public class e implements io.odeeo.internal.i.h {
    public static final io.odeeo.internal.i.l I = new io.odeeo.internal.i.l() { // from class: sb.b
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return e.c();
        }
    };
    public static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final t K = new t.b().setSampleMimeType("application/x-emsg").build();
    public int A;
    public int B;
    public int C;
    public boolean D;
    public io.odeeo.internal.i.j E;
    public x[] F;
    public x[] G;
    public boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final k f73670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<t> f73671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray<b> f73672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f73673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f73674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f73675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f73676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f73677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final e0 f73678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.odeeo.internal.w.c f73679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f73680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayDeque<a.C0995a> f73681m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayDeque<a> f73682n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final x f73683o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f73684p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f73685q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f73686r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f73687s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.s0.x f73688t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f73689u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f73690v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f73691w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f73692x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f73693y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public b f73694z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f73695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f73696b;

        public a(long j10, int i10) {
            this.f73695a = j10;
            this.f73696b = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f73697a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n f73700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f73701e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73702f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f73703g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f73704h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f73705i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f73708l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f73698b = new m();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.s0.x f73699c = new io.odeeo.internal.s0.x();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final io.odeeo.internal.s0.x f73706j = new io.odeeo.internal.s0.x(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final io.odeeo.internal.s0.x f73707k = new io.odeeo.internal.s0.x();

        public b(x xVar, n nVar, c cVar) {
            this.f73697a = xVar;
            this.f73700d = nVar;
            this.f73701e = cVar;
            reset(nVar, cVar);
        }

        public int getCurrentSampleFlags() {
            int i10 = !this.f73708l ? this.f73700d.f73792g[this.f73702f] : this.f73698b.f73778k[this.f73702f] ? 1 : 0;
            return getEncryptionBoxIfEncrypted() != null ? i10 | 1073741824 : i10;
        }

        public long getCurrentSampleOffset() {
            return !this.f73708l ? this.f73700d.f73788c[this.f73702f] : this.f73698b.f73774g[this.f73704h];
        }

        public long getCurrentSamplePresentationTimeUs() {
            return !this.f73708l ? this.f73700d.f73791f[this.f73702f] : this.f73698b.getSamplePresentationTimeUs(this.f73702f);
        }

        public int getCurrentSampleSize() {
            return !this.f73708l ? this.f73700d.f73789d[this.f73702f] : this.f73698b.f73776i[this.f73702f];
        }

        @Nullable
        public l getEncryptionBoxIfEncrypted() {
            if (!this.f73708l) {
                return null;
            }
            int i10 = ((c) g0.castNonNull(this.f73698b.f73768a)).f73659a;
            l sampleDescriptionEncryptionBox = this.f73698b.f73781n;
            if (sampleDescriptionEncryptionBox == null) {
                sampleDescriptionEncryptionBox = this.f73700d.f73786a.getSampleDescriptionEncryptionBox(i10);
            }
            if (sampleDescriptionEncryptionBox == null || !sampleDescriptionEncryptionBox.f73763a) {
                return null;
            }
            return sampleDescriptionEncryptionBox;
        }

        public boolean next() {
            this.f73702f++;
            if (!this.f73708l) {
                return false;
            }
            int i10 = this.f73703g + 1;
            this.f73703g = i10;
            int[] iArr = this.f73698b.f73775h;
            int i11 = this.f73704h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f73704h = i11 + 1;
            this.f73703g = 0;
            return false;
        }

        public int outputSampleEncryptionData(int i10, int i11) {
            io.odeeo.internal.s0.x xVar;
            l encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return 0;
            }
            int length = encryptionBoxIfEncrypted.f73766d;
            if (length != 0) {
                xVar = this.f73698b.f73782o;
            } else {
                byte[] bArr = (byte[]) g0.castNonNull(encryptionBoxIfEncrypted.f73767e);
                this.f73707k.reset(bArr, bArr.length);
                io.odeeo.internal.s0.x xVar2 = this.f73707k;
                length = bArr.length;
                xVar = xVar2;
            }
            boolean zSampleHasSubsampleEncryptionTable = this.f73698b.sampleHasSubsampleEncryptionTable(this.f73702f);
            boolean z10 = zSampleHasSubsampleEncryptionTable || i11 != 0;
            this.f73706j.getData()[0] = (byte) ((z10 ? 128 : 0) | length);
            this.f73706j.setPosition(0);
            this.f73697a.sampleData(this.f73706j, 1, 1);
            this.f73697a.sampleData(xVar, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zSampleHasSubsampleEncryptionTable) {
                this.f73699c.reset(8);
                byte[] data = this.f73699c.getData();
                data[0] = 0;
                data[1] = 1;
                data[2] = (byte) ((i11 >> 8) & 255);
                data[3] = (byte) (i11 & 255);
                data[4] = (byte) ((i10 >> 24) & 255);
                data[5] = (byte) ((i10 >> 16) & 255);
                data[6] = (byte) ((i10 >> 8) & 255);
                data[7] = (byte) (i10 & 255);
                this.f73697a.sampleData(this.f73699c, 8, 1);
                return length + 9;
            }
            io.odeeo.internal.s0.x xVar3 = this.f73698b.f73782o;
            int unsignedShort = xVar3.readUnsignedShort();
            xVar3.skipBytes(-2);
            int i12 = (unsignedShort * 6) + 2;
            if (i11 != 0) {
                this.f73699c.reset(i12);
                byte[] data2 = this.f73699c.getData();
                xVar3.readBytes(data2, 0, i12);
                int i13 = (((data2[2] & 255) << 8) | (data2[3] & 255)) + i11;
                data2[2] = (byte) ((i13 >> 8) & 255);
                data2[3] = (byte) (i13 & 255);
                xVar3 = this.f73699c;
            }
            this.f73697a.sampleData(xVar3, i12, 1);
            return length + 1 + i12;
        }

        public void reset(n nVar, c cVar) {
            this.f73700d = nVar;
            this.f73701e = cVar;
            this.f73697a.format(nVar.f73786a.f73757f);
            resetFragmentInfo();
        }

        public void resetFragmentInfo() {
            this.f73698b.reset();
            this.f73702f = 0;
            this.f73704h = 0;
            this.f73703g = 0;
            this.f73705i = 0;
            this.f73708l = false;
        }

        public void seek(long j10) {
            int i10 = this.f73702f;
            while (true) {
                m mVar = this.f73698b;
                if (i10 >= mVar.f73773f || mVar.getSamplePresentationTimeUs(i10) >= j10) {
                    return;
                }
                if (this.f73698b.f73778k[i10]) {
                    this.f73705i = i10;
                }
                i10++;
            }
        }

        public void skipSampleEncryptionData() {
            l encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return;
            }
            io.odeeo.internal.s0.x xVar = this.f73698b.f73782o;
            int i10 = encryptionBoxIfEncrypted.f73766d;
            if (i10 != 0) {
                xVar.skipBytes(i10);
            }
            if (this.f73698b.sampleHasSubsampleEncryptionTable(this.f73702f)) {
                xVar.skipBytes(xVar.readUnsignedShort() * 6);
            }
        }

        public void updateDrmInitData(io.odeeo.internal.h.e eVar) {
            l sampleDescriptionEncryptionBox = this.f73700d.f73786a.getSampleDescriptionEncryptionBox(((c) g0.castNonNull(this.f73698b.f73768a)).f73659a);
            this.f73697a.format(this.f73700d.f73786a.f73757f.buildUpon().setDrmInitData(eVar.copyWithSchemeType(sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.f73764b : null)).build());
        }
    }

    public e() {
        this(0);
    }

    public static boolean b(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227;
    }

    public static boolean c(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783;
    }

    public static Pair<Integer, c> d(io.odeeo.internal.s0.x xVar) {
        xVar.setPosition(12);
        return Pair.create(Integer.valueOf(xVar.readInt()), new c(xVar.readInt() - 1, xVar.readInt(), xVar.readInt(), xVar.readInt()));
    }

    @Nullable
    public k a(@Nullable k kVar) {
        return kVar;
    }

    @Override // io.odeeo.internal.i.h
    public void init(io.odeeo.internal.i.j jVar) {
        this.E = jVar;
        a();
        b();
        k kVar = this.f73670b;
        if (kVar != null) {
            this.f73672d.put(0, new b(jVar.track(0, kVar.f73753b), new n(this.f73670b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new c(0, 0, 0, 0)));
            this.E.endTracks();
        }
    }

    @Override // io.odeeo.internal.i.h
    public int read(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        while (true) {
            int i10 = this.f73684p;
            if (i10 != 0) {
                if (i10 == 1) {
                    b(iVar);
                } else if (i10 == 2) {
                    c(iVar);
                } else if (d(iVar)) {
                    return 0;
                }
            } else if (!a(iVar)) {
                return -1;
            }
        }
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        int size = this.f73672d.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f73672d.valueAt(i10).resetFragmentInfo();
        }
        this.f73682n.clear();
        this.f73690v = 0;
        this.f73691w = j11;
        this.f73681m.clear();
        a();
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(io.odeeo.internal.i.i iVar) throws IOException {
        return j.sniffFragmented(iVar);
    }

    public e(int i10) {
        this(i10, null);
    }

    public static /* synthetic */ io.odeeo.internal.i.h[] c() {
        return new io.odeeo.internal.i.h[]{new e()};
    }

    public final void a() {
        this.f73684p = 0;
        this.f73687s = 0;
    }

    public final void b(io.odeeo.internal.i.i iVar) throws IOException {
        int i10 = ((int) this.f73686r) - this.f73687s;
        io.odeeo.internal.s0.x xVar = this.f73688t;
        if (xVar != null) {
            iVar.readFully(xVar.getData(), 8, i10);
            a(new a.b(this.f73685q, xVar), iVar.getPosition());
        } else {
            iVar.skipFully(i10);
        }
        b(iVar.getPosition());
    }

    public e(int i10, @Nullable e0 e0Var) {
        this(i10, e0Var, null, Collections.emptyList());
    }

    public final void c(a.C0995a c0995a) throws io.odeeo.internal.d.g0 {
        int i10 = 0;
        io.odeeo.internal.s0.a.checkState(this.f73670b == null, "Unexpected moov box.");
        io.odeeo.internal.h.e eVarA = a(c0995a.f73631c);
        a.C0995a c0995a2 = (a.C0995a) io.odeeo.internal.s0.a.checkNotNull(c0995a.getContainerAtomOfType(Atom.TYPE_mvex));
        SparseArray<c> sparseArray = new SparseArray<>();
        int size = c0995a2.f73631c.size();
        long jB = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            a.b bVar = c0995a2.f73631c.get(i11);
            int i12 = bVar.f73629a;
            if (i12 == 1953654136) {
                Pair<Integer, c> pairD = d(bVar.f73633b);
                sparseArray.put(((Integer) pairD.first).intValue(), (c) pairD.second);
            } else if (i12 == 1835362404) {
                jB = b(bVar.f73633b);
            }
        }
        List<n> traks = io.odeeo.internal.p.b.parseTraks(c0995a, new r(), jB, eVarA, (this.f73669a & 16) != 0, false, new io.odeeo.internal.v0.k() { // from class: sb.a
            @Override // io.odeeo.internal.v0.k
            public final Object apply(Object obj) {
                return this.f82543a.a((k) obj);
            }
        });
        int size2 = traks.size();
        if (this.f73672d.size() == 0) {
            while (i10 < size2) {
                n nVar = traks.get(i10);
                k kVar = nVar.f73786a;
                this.f73672d.put(kVar.f73752a, new b(this.E.track(i10, kVar.f73753b), nVar, a(sparseArray, kVar.f73752a)));
                this.f73692x = Math.max(this.f73692x, kVar.f73756e);
                i10++;
            }
            this.E.endTracks();
            return;
        }
        io.odeeo.internal.s0.a.checkState(this.f73672d.size() == size2);
        while (i10 < size2) {
            n nVar2 = traks.get(i10);
            k kVar2 = nVar2.f73786a;
            this.f73672d.get(kVar2.f73752a).reset(nVar2, a(sparseArray, kVar2.f73752a));
            i10++;
        }
    }

    public e(int i10, @Nullable e0 e0Var, @Nullable k kVar) {
        this(i10, e0Var, kVar, Collections.emptyList());
    }

    public final boolean a(io.odeeo.internal.i.i iVar) throws IOException {
        if (this.f73687s == 0) {
            if (!iVar.readFully(this.f73680l.getData(), 0, 8, true)) {
                return false;
            }
            this.f73687s = 8;
            this.f73680l.setPosition(0);
            this.f73686r = this.f73680l.readUnsignedInt();
            this.f73685q = this.f73680l.readInt();
        }
        long j10 = this.f73686r;
        if (j10 == 1) {
            iVar.readFully(this.f73680l.getData(), 8, 8);
            this.f73687s += 8;
            this.f73686r = this.f73680l.readUnsignedLongToLong();
        } else if (j10 == 0) {
            long length = iVar.getLength();
            if (length == -1 && !this.f73681m.isEmpty()) {
                length = this.f73681m.peek().f73630b;
            }
            if (length != -1) {
                this.f73686r = (length - iVar.getPosition()) + ((long) this.f73687s);
            }
        }
        if (this.f73686r >= this.f73687s) {
            long position = iVar.getPosition() - ((long) this.f73687s);
            int i10 = this.f73685q;
            if ((i10 == 1836019558 || i10 == 1835295092) && !this.H) {
                this.E.seekMap(new v.b(this.f73692x, position));
                this.H = true;
            }
            if (this.f73685q == 1836019558) {
                int size = this.f73672d.size();
                for (int i11 = 0; i11 < size; i11++) {
                    m mVar = this.f73672d.valueAt(i11).f73698b;
                    mVar.f73769b = position;
                    mVar.f73771d = position;
                    mVar.f73770c = position;
                }
            }
            int i12 = this.f73685q;
            if (i12 == 1835295092) {
                this.f73694z = null;
                this.f73689u = position + this.f73686r;
                this.f73684p = 2;
                return true;
            }
            if (b(i12)) {
                long position2 = (iVar.getPosition() + this.f73686r) - 8;
                this.f73681m.push(new a.C0995a(this.f73685q, position2));
                if (this.f73686r == this.f73687s) {
                    b(position2);
                } else {
                    a();
                }
            } else if (c(this.f73685q)) {
                if (this.f73687s == 8) {
                    long j11 = this.f73686r;
                    if (j11 <= 2147483647L) {
                        io.odeeo.internal.s0.x xVar = new io.odeeo.internal.s0.x((int) j11);
                        System.arraycopy(this.f73680l.getData(), 0, xVar.getData(), 0, 8);
                        this.f73688t = xVar;
                        this.f73684p = 1;
                    } else {
                        throw io.odeeo.internal.d.g0.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw io.odeeo.internal.d.g0.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.f73686r <= 2147483647L) {
                this.f73688t = null;
                this.f73684p = 1;
            } else {
                throw io.odeeo.internal.d.g0.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw io.odeeo.internal.d.g0.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
    }

    public e(int i10, @Nullable e0 e0Var, @Nullable k kVar, List<t> list) {
        this(i10, e0Var, kVar, list, null);
    }

    public e(int i10, @Nullable e0 e0Var, @Nullable k kVar, List<t> list, @Nullable x xVar) {
        this.f73669a = i10;
        this.f73678j = e0Var;
        this.f73670b = kVar;
        this.f73671c = Collections.unmodifiableList(list);
        this.f73683o = xVar;
        this.f73679k = new io.odeeo.internal.w.c();
        this.f73680l = new io.odeeo.internal.s0.x(16);
        this.f73673e = new io.odeeo.internal.s0.x(io.odeeo.internal.s0.u.f74946a);
        this.f73674f = new io.odeeo.internal.s0.x(5);
        this.f73675g = new io.odeeo.internal.s0.x();
        byte[] bArr = new byte[16];
        this.f73676h = bArr;
        this.f73677i = new io.odeeo.internal.s0.x(bArr);
        this.f73681m = new ArrayDeque<>();
        this.f73682n = new ArrayDeque<>();
        this.f73672d = new SparseArray<>();
        this.f73692x = -9223372036854775807L;
        this.f73691w = -9223372036854775807L;
        this.f73693y = -9223372036854775807L;
        this.E = io.odeeo.internal.i.j.f72536d;
        this.F = new x[0];
        this.G = new x[0];
    }

    public final void b(long j10) throws io.odeeo.internal.d.g0 {
        while (!this.f73681m.isEmpty() && this.f73681m.peek().f73630b == j10) {
            a(this.f73681m.pop());
        }
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean d(io.odeeo.internal.i.i iVar) throws IOException {
        int iSampleData;
        b bVarA = this.f73694z;
        Throwable th = null;
        if (bVarA == null) {
            bVarA = a(this.f73672d);
            if (bVarA == null) {
                int position = (int) (this.f73689u - iVar.getPosition());
                if (position >= 0) {
                    iVar.skipFully(position);
                    a();
                    return false;
                }
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Offset to end of mdat was negative.", null);
            }
            int currentSampleOffset = (int) (bVarA.getCurrentSampleOffset() - iVar.getPosition());
            if (currentSampleOffset < 0) {
                p.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                currentSampleOffset = 0;
            }
            iVar.skipFully(currentSampleOffset);
            this.f73694z = bVarA;
        }
        int i10 = 4;
        int i11 = 1;
        if (this.f73684p == 3) {
            int currentSampleSize = bVarA.getCurrentSampleSize();
            this.A = currentSampleSize;
            if (bVarA.f73702f < bVarA.f73705i) {
                iVar.skipFully(currentSampleSize);
                bVarA.skipSampleEncryptionData();
                if (!bVarA.next()) {
                    this.f73694z = null;
                }
                this.f73684p = 3;
                return true;
            }
            if (bVarA.f73700d.f73786a.f73758g == 1) {
                this.A = currentSampleSize - 8;
                iVar.skipFully(8);
            }
            if (MimeTypes.AUDIO_AC4.equals(bVarA.f73700d.f73786a.f73757f.f71248l)) {
                this.B = bVarA.outputSampleEncryptionData(this.A, 7);
                io.odeeo.internal.f.c.getAc4SampleHeader(this.A, this.f73677i);
                bVarA.f73697a.sampleData(this.f73677i, 7);
                this.B += 7;
            } else {
                this.B = bVarA.outputSampleEncryptionData(this.A, 0);
            }
            this.A += this.B;
            this.f73684p = 4;
            this.C = 0;
        }
        k kVar = bVarA.f73700d.f73786a;
        x xVar = bVarA.f73697a;
        long currentSamplePresentationTimeUs = bVarA.getCurrentSamplePresentationTimeUs();
        e0 e0Var = this.f73678j;
        if (e0Var != null) {
            currentSamplePresentationTimeUs = e0Var.adjustSampleTimestamp(currentSamplePresentationTimeUs);
        }
        long j10 = currentSamplePresentationTimeUs;
        if (kVar.f73761j == 0) {
            while (true) {
                int i12 = this.B;
                int i13 = this.A;
                if (i12 >= i13) {
                    break;
                }
                this.B += xVar.sampleData((io.odeeo.internal.r0.g) iVar, i13 - i12, false);
            }
        } else {
            byte[] data = this.f73674f.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i14 = kVar.f73761j;
            int i15 = i14 + 1;
            int i16 = 4 - i14;
            while (this.B < this.A) {
                int i17 = this.C;
                if (i17 == 0) {
                    iVar.readFully(data, i16, i15);
                    this.f73674f.setPosition(0);
                    int i18 = this.f73674f.readInt();
                    if (i18 >= i11) {
                        this.C = i18 - 1;
                        this.f73673e.setPosition(0);
                        xVar.sampleData(this.f73673e, i10);
                        xVar.sampleData(this.f73674f, i11);
                        this.D = (this.G.length <= 0 || !io.odeeo.internal.s0.u.isNalUnitSei(kVar.f73757f.f71248l, data[i10])) ? 0 : i11;
                        this.B += 5;
                        this.A += i16;
                    } else {
                        throw io.odeeo.internal.d.g0.createForMalformedContainer("Invalid NAL length", th);
                    }
                } else {
                    if (this.D) {
                        this.f73675g.reset(i17);
                        iVar.readFully(this.f73675g.getData(), 0, this.C);
                        xVar.sampleData(this.f73675g, this.C);
                        iSampleData = this.C;
                        int iUnescapeStream = io.odeeo.internal.s0.u.unescapeStream(this.f73675g.getData(), this.f73675g.limit());
                        this.f73675g.setPosition("video/hevc".equals(kVar.f73757f.f71248l) ? 1 : 0);
                        this.f73675g.setLimit(iUnescapeStream);
                        io.odeeo.internal.i.b.consume(j10, this.f73675g, this.G);
                    } else {
                        iSampleData = xVar.sampleData((io.odeeo.internal.r0.g) iVar, i17, false);
                    }
                    this.B += iSampleData;
                    this.C -= iSampleData;
                    th = null;
                    i10 = 4;
                    i11 = 1;
                }
            }
        }
        int currentSampleFlags = bVarA.getCurrentSampleFlags();
        l encryptionBoxIfEncrypted = bVarA.getEncryptionBoxIfEncrypted();
        xVar.sampleMetadata(j10, currentSampleFlags, this.A, 0, encryptionBoxIfEncrypted != null ? encryptionBoxIfEncrypted.f73765c : null);
        a(j10);
        if (!bVarA.next()) {
            this.f73694z = null;
        }
        this.f73684p = 3;
        return true;
    }

    public final void b(a.C0995a c0995a) throws io.odeeo.internal.d.g0 {
        a(c0995a, this.f73672d, this.f73670b != null, this.f73669a, this.f73676h);
        io.odeeo.internal.h.e eVarA = a(c0995a.f73631c);
        if (eVarA != null) {
            int size = this.f73672d.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f73672d.valueAt(i10).updateDrmInitData(eVarA);
            }
        }
        if (this.f73691w != -9223372036854775807L) {
            int size2 = this.f73672d.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f73672d.valueAt(i11).seek(this.f73691w);
            }
            this.f73691w = -9223372036854775807L;
        }
    }

    public final void b() {
        int i10;
        x[] xVarArr = new x[2];
        this.F = xVarArr;
        x xVar = this.f73683o;
        int i11 = 0;
        if (xVar != null) {
            xVarArr[0] = xVar;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f73669a & 4) != 0) {
            xVarArr[i10] = this.E.track(100, 5);
            i12 = 101;
            i10++;
        }
        x[] xVarArr2 = (x[]) g0.nullSafeArrayCopy(this.F, i10);
        this.F = xVarArr2;
        for (x xVar2 : xVarArr2) {
            xVar2.format(K);
        }
        this.G = new x[this.f73671c.size()];
        while (i11 < this.G.length) {
            x xVarTrack = this.E.track(i12, 3);
            xVarTrack.format(this.f73671c.get(i11));
            this.G[i11] = xVarTrack;
            i11++;
            i12++;
        }
    }

    public static long c(io.odeeo.internal.s0.x xVar) {
        xVar.setPosition(8);
        return io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt()) == 1 ? xVar.readUnsignedLongToLong() : xVar.readUnsignedInt();
    }

    public static long b(io.odeeo.internal.s0.x xVar) {
        xVar.setPosition(8);
        return io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt()) == 0 ? xVar.readUnsignedInt() : xVar.readUnsignedLongToLong();
    }

    public final void c(io.odeeo.internal.i.i iVar) throws IOException {
        int size = this.f73672d.size();
        long j10 = Long.MAX_VALUE;
        b bVarValueAt = null;
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = this.f73672d.valueAt(i10).f73698b;
            if (mVar.f73783p) {
                long j11 = mVar.f73771d;
                if (j11 < j10) {
                    bVarValueAt = this.f73672d.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f73684p = 3;
            return;
        }
        int position = (int) (j10 - iVar.getPosition());
        if (position >= 0) {
            iVar.skipFully(position);
            bVarValueAt.f73698b.fillEncryptionData(iVar);
            return;
        }
        throw io.odeeo.internal.d.g0.createForMalformedContainer("Offset to encryption data was negative.", null);
    }

    public static void b(a.C0995a c0995a, SparseArray<b> sparseArray, boolean z10, int i10, byte[] bArr) throws io.odeeo.internal.d.g0 {
        b bVarA = a(((a.b) io.odeeo.internal.s0.a.checkNotNull(c0995a.getLeafAtomOfType(Atom.TYPE_tfhd))).f73633b, sparseArray, z10);
        if (bVarA == null) {
            return;
        }
        m mVar = bVarA.f73698b;
        long j10 = mVar.f73784q;
        boolean z11 = mVar.f73785r;
        bVarA.resetFragmentInfo();
        bVarA.f73708l = true;
        a.b leafAtomOfType = c0995a.getLeafAtomOfType(Atom.TYPE_tfdt);
        if (leafAtomOfType != null && (i10 & 2) == 0) {
            mVar.f73784q = c(leafAtomOfType.f73633b);
            mVar.f73785r = true;
        } else {
            mVar.f73784q = j10;
            mVar.f73785r = z11;
        }
        a(c0995a, bVarA, i10);
        l sampleDescriptionEncryptionBox = bVarA.f73700d.f73786a.getSampleDescriptionEncryptionBox(((c) io.odeeo.internal.s0.a.checkNotNull(mVar.f73768a)).f73659a);
        a.b leafAtomOfType2 = c0995a.getLeafAtomOfType(Atom.TYPE_saiz);
        if (leafAtomOfType2 != null) {
            a((l) io.odeeo.internal.s0.a.checkNotNull(sampleDescriptionEncryptionBox), leafAtomOfType2.f73633b, mVar);
        }
        a.b leafAtomOfType3 = c0995a.getLeafAtomOfType(Atom.TYPE_saio);
        if (leafAtomOfType3 != null) {
            a(leafAtomOfType3.f73633b, mVar);
        }
        a.b leafAtomOfType4 = c0995a.getLeafAtomOfType(Atom.TYPE_senc);
        if (leafAtomOfType4 != null) {
            b(leafAtomOfType4.f73633b, mVar);
        }
        a(c0995a, sampleDescriptionEncryptionBox != null ? sampleDescriptionEncryptionBox.f73764b : null, mVar);
        int size = c0995a.f73631c.size();
        for (int i11 = 0; i11 < size; i11++) {
            a.b bVar = c0995a.f73631c.get(i11);
            if (bVar.f73629a == 1970628964) {
                a(bVar.f73633b, mVar, bArr);
            }
        }
    }

    public final void a(a.b bVar, long j10) throws io.odeeo.internal.d.g0 {
        if (!this.f73681m.isEmpty()) {
            this.f73681m.peek().add(bVar);
            return;
        }
        int i10 = bVar.f73629a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                a(bVar.f73633b);
            }
        } else {
            Pair<Long, io.odeeo.internal.i.c> pairA = a(bVar.f73633b, j10);
            this.f73693y = ((Long) pairA.first).longValue();
            this.E.seekMap((v) pairA.second);
            this.H = true;
        }
    }

    public final void a(a.C0995a c0995a) throws io.odeeo.internal.d.g0 {
        int i10 = c0995a.f73629a;
        if (i10 == 1836019574) {
            c(c0995a);
        } else if (i10 == 1836019558) {
            b(c0995a);
        } else {
            if (this.f73681m.isEmpty()) {
                return;
            }
            this.f73681m.peek().add(c0995a);
        }
    }

    public static void b(io.odeeo.internal.s0.x xVar, m mVar) throws io.odeeo.internal.d.g0 {
        a(xVar, 0, mVar);
    }

    public final c a(SparseArray<c> sparseArray, int i10) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (c) io.odeeo.internal.s0.a.checkNotNull(sparseArray.get(i10));
    }

    public final void a(io.odeeo.internal.s0.x xVar) {
        long jScaleLargeTimestamp;
        String str;
        long jScaleLargeTimestamp2;
        String str2;
        long unsignedInt;
        long jAdjustSampleTimestamp;
        if (this.F.length == 0) {
            return;
        }
        xVar.setPosition(8);
        int fullAtomVersion = io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt());
        if (fullAtomVersion != 0) {
            if (fullAtomVersion != 1) {
                p.w("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + fullAtomVersion);
                return;
            }
            long unsignedInt2 = xVar.readUnsignedInt();
            jAdjustSampleTimestamp = g0.scaleLargeTimestamp(xVar.readUnsignedLongToLong(), 1000000L, unsignedInt2);
            long jScaleLargeTimestamp3 = g0.scaleLargeTimestamp(xVar.readUnsignedInt(), 1000L, unsignedInt2);
            long unsignedInt3 = xVar.readUnsignedInt();
            str = (String) io.odeeo.internal.s0.a.checkNotNull(xVar.readNullTerminatedString());
            jScaleLargeTimestamp2 = jScaleLargeTimestamp3;
            unsignedInt = unsignedInt3;
            str2 = (String) io.odeeo.internal.s0.a.checkNotNull(xVar.readNullTerminatedString());
            jScaleLargeTimestamp = -9223372036854775807L;
        } else {
            String str3 = (String) io.odeeo.internal.s0.a.checkNotNull(xVar.readNullTerminatedString());
            String str4 = (String) io.odeeo.internal.s0.a.checkNotNull(xVar.readNullTerminatedString());
            long unsignedInt4 = xVar.readUnsignedInt();
            jScaleLargeTimestamp = g0.scaleLargeTimestamp(xVar.readUnsignedInt(), 1000000L, unsignedInt4);
            long j10 = this.f73693y;
            long j11 = j10 != -9223372036854775807L ? j10 + jScaleLargeTimestamp : -9223372036854775807L;
            str = str3;
            jScaleLargeTimestamp2 = g0.scaleLargeTimestamp(xVar.readUnsignedInt(), 1000L, unsignedInt4);
            str2 = str4;
            unsignedInt = xVar.readUnsignedInt();
            jAdjustSampleTimestamp = j11;
        }
        byte[] bArr = new byte[xVar.bytesLeft()];
        xVar.readBytes(bArr, 0, xVar.bytesLeft());
        io.odeeo.internal.s0.x xVar2 = new io.odeeo.internal.s0.x(this.f73679k.encode(new io.odeeo.internal.w.a(str, str2, jScaleLargeTimestamp2, unsignedInt, bArr)));
        int iBytesLeft = xVar2.bytesLeft();
        for (x xVar3 : this.F) {
            xVar2.setPosition(0);
            xVar3.sampleData(xVar2, iBytesLeft);
        }
        if (jAdjustSampleTimestamp == -9223372036854775807L) {
            this.f73682n.addLast(new a(jScaleLargeTimestamp, iBytesLeft));
            this.f73690v += iBytesLeft;
            return;
        }
        e0 e0Var = this.f73678j;
        if (e0Var != null) {
            jAdjustSampleTimestamp = e0Var.adjustSampleTimestamp(jAdjustSampleTimestamp);
        }
        for (x xVar4 : this.F) {
            xVar4.sampleMetadata(jAdjustSampleTimestamp, 1, iBytesLeft, 0, null);
        }
    }

    public static void a(a.C0995a c0995a, SparseArray<b> sparseArray, boolean z10, int i10, byte[] bArr) throws io.odeeo.internal.d.g0 {
        int size = c0995a.f73632d.size();
        for (int i11 = 0; i11 < size; i11++) {
            a.C0995a c0995a2 = c0995a.f73632d.get(i11);
            if (c0995a2.f73629a == 1953653094) {
                b(c0995a2, sparseArray, z10, i10, bArr);
            }
        }
    }

    public static void a(a.C0995a c0995a, b bVar, int i10) throws io.odeeo.internal.d.g0 {
        List<a.b> list = c0995a.f73631c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            a.b bVar2 = list.get(i13);
            if (bVar2.f73629a == 1953658222) {
                io.odeeo.internal.s0.x xVar = bVar2.f73633b;
                xVar.setPosition(12);
                int unsignedIntToInt = xVar.readUnsignedIntToInt();
                if (unsignedIntToInt > 0) {
                    i12 += unsignedIntToInt;
                    i11++;
                }
            }
        }
        bVar.f73704h = 0;
        bVar.f73703g = 0;
        bVar.f73702f = 0;
        bVar.f73698b.initTables(i11, i12);
        int i14 = 0;
        int iA = 0;
        for (int i15 = 0; i15 < size; i15++) {
            a.b bVar3 = list.get(i15);
            if (bVar3.f73629a == 1953658222) {
                iA = a(bVar, i14, i10, bVar3.f73633b, iA);
                i14++;
            }
        }
    }

    public static void a(l lVar, io.odeeo.internal.s0.x xVar, m mVar) throws io.odeeo.internal.d.g0 {
        int i10;
        int i11 = lVar.f73766d;
        xVar.setPosition(8);
        if ((io.odeeo.internal.p.a.parseFullAtomFlags(xVar.readInt()) & 1) == 1) {
            xVar.skipBytes(8);
        }
        int unsignedByte = xVar.readUnsignedByte();
        int unsignedIntToInt = xVar.readUnsignedIntToInt();
        if (unsignedIntToInt <= mVar.f73773f) {
            if (unsignedByte == 0) {
                boolean[] zArr = mVar.f73780m;
                i10 = 0;
                for (int i12 = 0; i12 < unsignedIntToInt; i12++) {
                    int unsignedByte2 = xVar.readUnsignedByte();
                    i10 += unsignedByte2;
                    zArr[i12] = unsignedByte2 > i11;
                }
            } else {
                i10 = unsignedByte * unsignedIntToInt;
                Arrays.fill(mVar.f73780m, 0, unsignedIntToInt, unsignedByte > i11);
            }
            Arrays.fill(mVar.f73780m, unsignedIntToInt, mVar.f73773f, false);
            if (i10 > 0) {
                mVar.initEncryptionData(i10);
                return;
            }
            return;
        }
        throw io.odeeo.internal.d.g0.createForMalformedContainer("Saiz sample count " + unsignedIntToInt + " is greater than fragment sample count" + mVar.f73773f, null);
    }

    public static void a(io.odeeo.internal.s0.x xVar, m mVar) throws io.odeeo.internal.d.g0 {
        xVar.setPosition(8);
        int i10 = xVar.readInt();
        if ((io.odeeo.internal.p.a.parseFullAtomFlags(i10) & 1) == 1) {
            xVar.skipBytes(8);
        }
        int unsignedIntToInt = xVar.readUnsignedIntToInt();
        if (unsignedIntToInt == 1) {
            mVar.f73771d += io.odeeo.internal.p.a.parseFullAtomVersion(i10) == 0 ? xVar.readUnsignedInt() : xVar.readUnsignedLongToLong();
        } else {
            throw io.odeeo.internal.d.g0.createForMalformedContainer("Unexpected saio entry count: " + unsignedIntToInt, null);
        }
    }

    @Nullable
    public static b a(io.odeeo.internal.s0.x xVar, SparseArray<b> sparseArray, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        xVar.setPosition(8);
        int fullAtomFlags = io.odeeo.internal.p.a.parseFullAtomFlags(xVar.readInt());
        b bVarValueAt = z10 ? sparseArray.valueAt(0) : sparseArray.get(xVar.readInt());
        if (bVarValueAt == null) {
            return null;
        }
        if ((fullAtomFlags & 1) != 0) {
            long unsignedLongToLong = xVar.readUnsignedLongToLong();
            m mVar = bVarValueAt.f73698b;
            mVar.f73770c = unsignedLongToLong;
            mVar.f73771d = unsignedLongToLong;
        }
        c cVar = bVarValueAt.f73701e;
        if ((fullAtomFlags & 2) != 0) {
            i10 = xVar.readInt() - 1;
        } else {
            i10 = cVar.f73659a;
        }
        if ((fullAtomFlags & 8) != 0) {
            i11 = xVar.readInt();
        } else {
            i11 = cVar.f73660b;
        }
        if ((fullAtomFlags & 16) != 0) {
            i12 = xVar.readInt();
        } else {
            i12 = cVar.f73661c;
        }
        if ((fullAtomFlags & 32) != 0) {
            i13 = xVar.readInt();
        } else {
            i13 = cVar.f73662d;
        }
        bVarValueAt.f73698b.f73768a = new c(i10, i11, i12, i13);
        return bVarValueAt;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(io.odeeo.internal.p.e.b r34, int r35, int r36, io.odeeo.internal.s0.x r37, int r38) throws io.odeeo.internal.d.g0 {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.p.e.a(io.odeeo.internal.p.e$b, int, int, io.odeeo.internal.s0.x, int):int");
    }

    public static int a(int i10) throws io.odeeo.internal.d.g0 {
        if (i10 >= 0) {
            return i10;
        }
        throw io.odeeo.internal.d.g0.createForMalformedContainer("Unexpected negative value: " + i10, null);
    }

    public static void a(io.odeeo.internal.s0.x xVar, m mVar, byte[] bArr) throws io.odeeo.internal.d.g0 {
        xVar.setPosition(8);
        xVar.readBytes(bArr, 0, 16);
        if (Arrays.equals(bArr, J)) {
            a(xVar, 16, mVar);
        }
    }

    public static void a(io.odeeo.internal.s0.x xVar, int i10, m mVar) throws io.odeeo.internal.d.g0 {
        xVar.setPosition(i10 + 8);
        int fullAtomFlags = io.odeeo.internal.p.a.parseFullAtomFlags(xVar.readInt());
        if ((fullAtomFlags & 1) == 0) {
            boolean z10 = (fullAtomFlags & 2) != 0;
            int unsignedIntToInt = xVar.readUnsignedIntToInt();
            if (unsignedIntToInt == 0) {
                Arrays.fill(mVar.f73780m, 0, mVar.f73773f, false);
                return;
            }
            if (unsignedIntToInt == mVar.f73773f) {
                Arrays.fill(mVar.f73780m, 0, unsignedIntToInt, z10);
                mVar.initEncryptionData(xVar.bytesLeft());
                mVar.fillEncryptionData(xVar);
                return;
            } else {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Senc sample count " + unsignedIntToInt + " is different from fragment sample count" + mVar.f73773f, null);
            }
        }
        throw io.odeeo.internal.d.g0.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static void a(a.C0995a c0995a, @Nullable String str, m mVar) throws io.odeeo.internal.d.g0 {
        byte[] bArr = null;
        io.odeeo.internal.s0.x xVar = null;
        io.odeeo.internal.s0.x xVar2 = null;
        for (int i10 = 0; i10 < c0995a.f73631c.size(); i10++) {
            a.b bVar = c0995a.f73631c.get(i10);
            io.odeeo.internal.s0.x xVar3 = bVar.f73633b;
            int i11 = bVar.f73629a;
            if (i11 == 1935828848) {
                xVar3.setPosition(12);
                if (xVar3.readInt() == 1936025959) {
                    xVar = xVar3;
                }
            } else if (i11 == 1936158820) {
                xVar3.setPosition(12);
                if (xVar3.readInt() == 1936025959) {
                    xVar2 = xVar3;
                }
            }
        }
        if (xVar == null || xVar2 == null) {
            return;
        }
        xVar.setPosition(8);
        int fullAtomVersion = io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt());
        xVar.skipBytes(4);
        if (fullAtomVersion == 1) {
            xVar.skipBytes(4);
        }
        if (xVar.readInt() == 1) {
            xVar2.setPosition(8);
            int fullAtomVersion2 = io.odeeo.internal.p.a.parseFullAtomVersion(xVar2.readInt());
            xVar2.skipBytes(4);
            if (fullAtomVersion2 == 1) {
                if (xVar2.readUnsignedInt() == 0) {
                    throw io.odeeo.internal.d.g0.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
                }
            } else if (fullAtomVersion2 >= 2) {
                xVar2.skipBytes(4);
            }
            if (xVar2.readUnsignedInt() == 1) {
                xVar2.skipBytes(1);
                int unsignedByte = xVar2.readUnsignedByte();
                int i12 = (unsignedByte & 240) >> 4;
                int i13 = unsignedByte & 15;
                boolean z10 = xVar2.readUnsignedByte() == 1;
                if (z10) {
                    int unsignedByte2 = xVar2.readUnsignedByte();
                    byte[] bArr2 = new byte[16];
                    xVar2.readBytes(bArr2, 0, 16);
                    if (unsignedByte2 == 0) {
                        int unsignedByte3 = xVar2.readUnsignedByte();
                        bArr = new byte[unsignedByte3];
                        xVar2.readBytes(bArr, 0, unsignedByte3);
                    }
                    mVar.f73779l = true;
                    mVar.f73781n = new l(z10, str, unsignedByte2, bArr2, i12, i13, bArr);
                    return;
                }
                return;
            }
            throw io.odeeo.internal.d.g0.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        throw io.odeeo.internal.d.g0.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
    }

    public static Pair<Long, io.odeeo.internal.i.c> a(io.odeeo.internal.s0.x xVar, long j10) throws io.odeeo.internal.d.g0 {
        long unsignedLongToLong;
        long unsignedLongToLong2;
        xVar.setPosition(8);
        int fullAtomVersion = io.odeeo.internal.p.a.parseFullAtomVersion(xVar.readInt());
        xVar.skipBytes(4);
        long unsignedInt = xVar.readUnsignedInt();
        if (fullAtomVersion == 0) {
            unsignedLongToLong = xVar.readUnsignedInt();
            unsignedLongToLong2 = xVar.readUnsignedInt();
        } else {
            unsignedLongToLong = xVar.readUnsignedLongToLong();
            unsignedLongToLong2 = xVar.readUnsignedLongToLong();
        }
        long j11 = unsignedLongToLong;
        long j12 = j10 + unsignedLongToLong2;
        long jScaleLargeTimestamp = g0.scaleLargeTimestamp(j11, 1000000L, unsignedInt);
        xVar.skipBytes(2);
        int unsignedShort = xVar.readUnsignedShort();
        int[] iArr = new int[unsignedShort];
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        long[] jArr3 = new long[unsignedShort];
        long j13 = jScaleLargeTimestamp;
        int i10 = 0;
        long j14 = j11;
        while (i10 < unsignedShort) {
            int i11 = xVar.readInt();
            if ((i11 & Integer.MIN_VALUE) == 0) {
                long unsignedInt2 = xVar.readUnsignedInt();
                iArr[i10] = i11 & Integer.MAX_VALUE;
                jArr[i10] = j12;
                jArr3[i10] = j13;
                long j15 = j14 + unsignedInt2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                int i12 = unsignedShort;
                int[] iArr2 = iArr;
                long jScaleLargeTimestamp2 = g0.scaleLargeTimestamp(j15, 1000000L, unsignedInt);
                jArr4[i10] = jScaleLargeTimestamp2 - jArr5[i10];
                xVar.skipBytes(4);
                j12 += (long) iArr2[i10];
                i10++;
                iArr = iArr2;
                jArr3 = jArr5;
                jArr2 = jArr4;
                jArr = jArr;
                unsignedShort = i12;
                j14 = j15;
                j13 = jScaleLargeTimestamp2;
            } else {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(jScaleLargeTimestamp), new io.odeeo.internal.i.c(iArr, jArr, jArr2, jArr3));
    }

    public final void a(long j10) {
        while (!this.f73682n.isEmpty()) {
            a aVarRemoveFirst = this.f73682n.removeFirst();
            this.f73690v -= aVarRemoveFirst.f73696b;
            long jAdjustSampleTimestamp = aVarRemoveFirst.f73695a + j10;
            e0 e0Var = this.f73678j;
            if (e0Var != null) {
                jAdjustSampleTimestamp = e0Var.adjustSampleTimestamp(jAdjustSampleTimestamp);
            }
            for (x xVar : this.F) {
                xVar.sampleMetadata(jAdjustSampleTimestamp, 1, aVarRemoveFirst.f73696b, this.f73690v, null);
            }
        }
    }

    @Nullable
    public static b a(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            b bVarValueAt = sparseArray.valueAt(i10);
            if ((bVarValueAt.f73708l || bVarValueAt.f73702f != bVarValueAt.f73700d.f73787b) && (!bVarValueAt.f73708l || bVarValueAt.f73704h != bVarValueAt.f73698b.f73772e)) {
                long currentSampleOffset = bVarValueAt.getCurrentSampleOffset();
                if (currentSampleOffset < j10) {
                    bVar = bVarValueAt;
                    j10 = currentSampleOffset;
                }
            }
        }
        return bVar;
    }

    @Nullable
    public static io.odeeo.internal.h.e a(List<a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            a.b bVar = list.get(i10);
            if (bVar.f73629a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] data = bVar.f73633b.getData();
                UUID uuid = h.parseUuid(data);
                if (uuid == null) {
                    p.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new e.b(uuid, "video/mp4", data));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new io.odeeo.internal.h.e(arrayList);
    }
}
