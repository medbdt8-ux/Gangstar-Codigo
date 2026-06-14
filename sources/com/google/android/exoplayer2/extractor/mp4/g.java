package com.google.android.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements l2.f, com.google.android.exoplayer2.extractor.g {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final l2.j f22342y = new l2.j() { // from class: com.google.android.exoplayer2.extractor.mp4.f
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return g.i();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f22344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f22345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f22346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f22347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f22348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f22349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f22350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private q f22355m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22358p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22359q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private l2.h f22360r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a[] f22361s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long[][] f22362t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22363u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f22364v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22365w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MotionPhotoMetadata f22366x;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f22367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f22368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.google.android.exoplayer2.extractor.h f22369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.google.android.exoplayer2.extractor.i f22370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f22371e;

        public a(i iVar, l lVar, com.google.android.exoplayer2.extractor.h hVar) {
            this.f22367a = iVar;
            this.f22368b = lVar;
            this.f22369c = hVar;
            this.f22370d = "audio/true-hd".equals(iVar.f22385f.f21098m) ? new com.google.android.exoplayer2.extractor.i() : null;
        }
    }

    public g() {
        this(0);
    }

    private static int c(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] d(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            jArr[i10] = new long[aVarArr[i10].f22368b.f22415b];
            jArr2[i10] = aVarArr[i10].f22368b.f22419f[0];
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
            l lVar = aVarArr[i12].f22368b;
            j10 += (long) lVar.f22417d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = lVar.f22419f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    private void e() {
        this.f22351i = 0;
        this.f22354l = 0;
    }

    private static int f(l lVar, long j10) {
        int indexOfEarlierOrEqualSynchronizationSample = lVar.getIndexOfEarlierOrEqualSynchronizationSample(j10);
        return indexOfEarlierOrEqualSynchronizationSample == -1 ? lVar.getIndexOfLaterOrEqualSynchronizationSample(j10) : indexOfEarlierOrEqualSynchronizationSample;
    }

    private int g(long j10) {
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.f22361s;
            if (i12 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i12];
            int i13 = aVar.f22371e;
            l lVar = aVar.f22368b;
            if (i13 != lVar.f22415b) {
                long j14 = lVar.f22416c[i13];
                long j15 = ((long[][]) Util.castNonNull(this.f22362t))[i12][i13];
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
            i12++;
        }
        return (j11 == Long.MAX_VALUE || !z10 || j12 < j11 + 10485760) ? i11 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i h(i iVar) {
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] i() {
        return new l2.f[]{new g()};
    }

    private static long j(l lVar, long j10, long j11) {
        int iF = f(lVar, j10);
        return iF == -1 ? j11 : Math.min(lVar.f22416c[iF], j11);
    }

    private void k(l2.g gVar) throws IOException {
        this.f22346d.reset(8);
        gVar.peekFully(this.f22346d.getData(), 0, 8);
        AtomParsers.maybeSkipRemainingMetaAtomHeaderBytes(this.f22346d);
        gVar.skipFully(this.f22346d.getPosition());
        gVar.resetPeekPosition();
    }

    private void l(long j10) throws ParserException {
        while (!this.f22348f.isEmpty() && ((Atom.a) this.f22348f.peek()).f22252b == j10) {
            Atom.a aVar = (Atom.a) this.f22348f.pop();
            if (aVar.f22251a == 1836019574) {
                o(aVar);
                this.f22348f.clear();
                this.f22351i = 2;
            } else if (!this.f22348f.isEmpty()) {
                ((Atom.a) this.f22348f.peek()).add(aVar);
            }
        }
        if (this.f22351i != 2) {
            e();
        }
    }

    private void m() {
        if (this.f22365w != 2 || (this.f22343a & 2) == 0) {
            return;
        }
        this.f22360r.track(0, 4).format(new Format.b().setMetadata(this.f22366x == null ? null : new Metadata(this.f22366x)).build());
        this.f22360r.endTracks();
        this.f22360r.seekMap(new g.b(-9223372036854775807L));
    }

    private static int n(q qVar) {
        qVar.setPosition(8);
        int iC = c(qVar.readInt());
        if (iC != 0) {
            return iC;
        }
        qVar.skipBytes(4);
        while (qVar.bytesLeft() > 0) {
            int iC2 = c(qVar.readInt());
            if (iC2 != 0) {
                return iC2;
            }
        }
        return 0;
    }

    private void o(Atom.a aVar) throws ParserException {
        Metadata metadata;
        Metadata metadata2;
        List<l> list;
        int i10;
        ArrayList arrayList = new ArrayList();
        boolean z10 = this.f22365w == 1;
        l2.l lVar = new l2.l();
        Atom.b leafAtomOfType = aVar.getLeafAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_udta);
        if (leafAtomOfType != null) {
            Pair<Metadata, Metadata> udta = AtomParsers.parseUdta(leafAtomOfType);
            Metadata metadata3 = (Metadata) udta.first;
            Metadata metadata4 = (Metadata) udta.second;
            if (metadata3 != null) {
                lVar.setFromMetadata(metadata3);
            }
            metadata = metadata4;
            metadata2 = metadata3;
        } else {
            metadata = null;
            metadata2 = null;
        }
        Atom.a containerAtomOfType = aVar.getContainerAtomOfType(androidx.media3.extractor.mp4.Atom.TYPE_meta);
        Metadata mdtaFromMeta = containerAtomOfType != null ? AtomParsers.parseMdtaFromMeta(containerAtomOfType) : null;
        List<l> traks = AtomParsers.parseTraks(aVar, lVar, -9223372036854775807L, null, (this.f22343a & 1) != 0, z10, new com.google.common.base.d() { // from class: com.google.android.exoplayer2.extractor.mp4.e
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return g.h((i) obj);
            }
        });
        int size = traks.size();
        long j10 = -9223372036854775807L;
        long j11 = -9223372036854775807L;
        int i11 = 0;
        int size2 = -1;
        while (i11 < size) {
            l lVar2 = traks.get(i11);
            if (lVar2.f22415b == 0) {
                list = traks;
                i10 = size;
            } else {
                i iVar = lVar2.f22414a;
                list = traks;
                i10 = size;
                long j12 = iVar.f22384e;
                if (j12 == j10) {
                    j12 = lVar2.f22421h;
                }
                long jMax = Math.max(j11, j12);
                a aVar2 = new a(iVar, lVar2, this.f22360r.track(i11, iVar.f22381b));
                int i12 = "audio/true-hd".equals(iVar.f22385f.f21098m) ? lVar2.f22418e * 16 : lVar2.f22418e + 30;
                Format.b bVarBuildUpon = iVar.f22385f.buildUpon();
                bVarBuildUpon.setMaxInputSize(i12);
                if (iVar.f22381b == 2 && j12 > 0) {
                    int i13 = lVar2.f22415b;
                    if (i13 > 1) {
                        bVarBuildUpon.setFrameRate(i13 / (j12 / 1000000.0f));
                    }
                }
                MetadataUtil.setFormatGaplessInfo(iVar.f22381b, lVar, bVarBuildUpon);
                MetadataUtil.setFormatMetadata(iVar.f22381b, metadata2, mdtaFromMeta, bVarBuildUpon, metadata, this.f22350h.isEmpty() ? null : new Metadata((List<? extends Metadata.Entry>) this.f22350h));
                aVar2.f22369c.format(bVarBuildUpon.build());
                if (iVar.f22381b == 2 && size2 == -1) {
                    size2 = arrayList.size();
                }
                arrayList.add(aVar2);
                j11 = jMax;
            }
            i11++;
            traks = list;
            size = i10;
            j10 = -9223372036854775807L;
        }
        this.f22363u = size2;
        this.f22364v = j11;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.f22361s = aVarArr;
        this.f22362t = d(aVarArr);
        this.f22360r.endTracks();
        this.f22360r.seekMap(this);
    }

    private void p(long j10) {
        if (this.f22352j == 1836086884) {
            int i10 = this.f22354l;
            this.f22366x = new MotionPhotoMetadata(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.f22353k - ((long) i10));
        }
    }

    private boolean q(l2.g gVar) throws IOException {
        Atom.a aVar;
        if (this.f22354l == 0) {
            if (!gVar.readFully(this.f22347e.getData(), 0, 8, true)) {
                m();
                return false;
            }
            this.f22354l = 8;
            this.f22347e.setPosition(0);
            this.f22353k = this.f22347e.readUnsignedInt();
            this.f22352j = this.f22347e.readInt();
        }
        long j10 = this.f22353k;
        if (j10 == 1) {
            gVar.readFully(this.f22347e.getData(), 8, 8);
            this.f22354l += 8;
            this.f22353k = this.f22347e.readUnsignedLongToLong();
        } else if (j10 == 0) {
            long length = gVar.getLength();
            if (length == -1 && (aVar = (Atom.a) this.f22348f.peek()) != null) {
                length = aVar.f22252b;
            }
            if (length != -1) {
                this.f22353k = (length - gVar.getPosition()) + ((long) this.f22354l);
            }
        }
        if (this.f22353k < this.f22354l) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        if (u(this.f22352j)) {
            long position = gVar.getPosition();
            long j11 = this.f22353k;
            int i10 = this.f22354l;
            long j12 = (position + j11) - ((long) i10);
            if (j11 != i10 && this.f22352j == 1835365473) {
                k(gVar);
            }
            this.f22348f.push(new Atom.a(this.f22352j, j12));
            if (this.f22353k == this.f22354l) {
                l(j12);
            } else {
                e();
            }
        } else if (v(this.f22352j)) {
            Assertions.checkState(this.f22354l == 8);
            Assertions.checkState(this.f22353k <= 2147483647L);
            q qVar = new q((int) this.f22353k);
            System.arraycopy(this.f22347e.getData(), 0, qVar.getData(), 0, 8);
            this.f22355m = qVar;
            this.f22351i = 1;
        } else {
            p(gVar.getPosition() - ((long) this.f22354l));
            this.f22355m = null;
            this.f22351i = 1;
        }
        return true;
    }

    private boolean r(l2.g gVar, n nVar) throws IOException {
        boolean z10;
        long j10 = this.f22353k - ((long) this.f22354l);
        long position = gVar.getPosition() + j10;
        q qVar = this.f22355m;
        if (qVar != null) {
            gVar.readFully(qVar.getData(), this.f22354l, (int) j10);
            if (this.f22352j == 1718909296) {
                this.f22365w = n(qVar);
            } else if (!this.f22348f.isEmpty()) {
                ((Atom.a) this.f22348f.peek()).add(new Atom.b(this.f22352j, qVar));
            }
        } else {
            if (j10 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                nVar.f79715a = gVar.getPosition() + j10;
                z10 = true;
                l(position);
                return (z10 || this.f22351i == 2) ? false : true;
            }
            gVar.skipFully((int) j10);
        }
        z10 = false;
        l(position);
        if (z10) {
        }
    }

    private int s(l2.g gVar, n nVar) throws IOException {
        int i10;
        n nVar2;
        long position = gVar.getPosition();
        if (this.f22356n == -1) {
            int iG = g(position);
            this.f22356n = iG;
            if (iG == -1) {
                return -1;
            }
        }
        a aVar = this.f22361s[this.f22356n];
        com.google.android.exoplayer2.extractor.h hVar = aVar.f22369c;
        int i11 = aVar.f22371e;
        l lVar = aVar.f22368b;
        long j10 = lVar.f22416c[i11];
        int i12 = lVar.f22417d[i11];
        com.google.android.exoplayer2.extractor.i iVar = aVar.f22370d;
        long j11 = (j10 - position) + ((long) this.f22357o);
        if (j11 < 0) {
            i10 = 1;
            nVar2 = nVar;
        } else {
            if (j11 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                if (aVar.f22367a.f22386g == 1) {
                    j11 += 8;
                    i12 -= 8;
                }
                gVar.skipFully((int) j11);
                i iVar2 = aVar.f22367a;
                if (iVar2.f22389j == 0) {
                    if (MimeTypes.AUDIO_AC4.equals(iVar2.f22385f.f21098m)) {
                        if (this.f22358p == 0) {
                            Ac4Util.getAc4SampleHeader(i12, this.f22346d);
                            hVar.sampleData(this.f22346d, 7);
                            this.f22358p += 7;
                        }
                        i12 += 7;
                    } else if (iVar != null) {
                        iVar.startSample(gVar);
                    }
                    while (true) {
                        int i13 = this.f22358p;
                        if (i13 >= i12) {
                            break;
                        }
                        int iSampleData = hVar.sampleData((f3.d) gVar, i12 - i13, false);
                        this.f22357o += iSampleData;
                        this.f22358p += iSampleData;
                        this.f22359q -= iSampleData;
                    }
                } else {
                    byte[] data = this.f22345c.getData();
                    data[0] = 0;
                    data[1] = 0;
                    data[2] = 0;
                    int i14 = aVar.f22367a.f22389j;
                    int i15 = 4 - i14;
                    while (this.f22358p < i12) {
                        int i16 = this.f22359q;
                        if (i16 == 0) {
                            gVar.readFully(data, i15, i14);
                            this.f22357o += i14;
                            this.f22345c.setPosition(0);
                            int i17 = this.f22345c.readInt();
                            if (i17 < 0) {
                                throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                            }
                            this.f22359q = i17;
                            this.f22344b.setPosition(0);
                            hVar.sampleData(this.f22344b, 4);
                            this.f22358p += 4;
                            i12 += i15;
                        } else {
                            int iSampleData2 = hVar.sampleData((f3.d) gVar, i16, false);
                            this.f22357o += iSampleData2;
                            this.f22358p += iSampleData2;
                            this.f22359q -= iSampleData2;
                        }
                    }
                }
                int i18 = i12;
                l lVar2 = aVar.f22368b;
                long j12 = lVar2.f22419f[i11];
                int i19 = lVar2.f22420g[i11];
                if (iVar != null) {
                    iVar.sampleMetadata(hVar, j12, i19, i18, 0, null);
                    if (i11 + 1 == aVar.f22368b.f22415b) {
                        iVar.outputPendingSampleMetadata(hVar, null);
                    }
                } else {
                    hVar.sampleMetadata(j12, i19, i18, 0, null);
                }
                aVar.f22371e++;
                this.f22356n = -1;
                this.f22357o = 0;
                this.f22358p = 0;
                this.f22359q = 0;
                return 0;
            }
            nVar2 = nVar;
            i10 = 1;
        }
        nVar2.f79715a = j10;
        return i10;
    }

    private int t(l2.g gVar, n nVar) throws IOException {
        int i10 = this.f22349g.read(gVar, nVar, this.f22350h);
        if (i10 == 1 && nVar.f79715a == 0) {
            e();
        }
        return i10;
    }

    private static boolean u(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473;
    }

    private static boolean v(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    private void w(a aVar, long j10) {
        l lVar = aVar.f22368b;
        int indexOfEarlierOrEqualSynchronizationSample = lVar.getIndexOfEarlierOrEqualSynchronizationSample(j10);
        if (indexOfEarlierOrEqualSynchronizationSample == -1) {
            indexOfEarlierOrEqualSynchronizationSample = lVar.getIndexOfLaterOrEqualSynchronizationSample(j10);
        }
        aVar.f22371e = indexOfEarlierOrEqualSynchronizationSample;
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22364v;
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        return getSeekPoints(j10, -1);
    }

    @Override // l2.f
    public void init(l2.h hVar) {
        this.f22360r = hVar;
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return true;
    }

    @Override // l2.f
    public int read(l2.g gVar, n nVar) throws IOException {
        while (true) {
            int i10 = this.f22351i;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return s(gVar, nVar);
                    }
                    if (i10 == 3) {
                        return t(gVar, nVar);
                    }
                    throw new IllegalStateException();
                }
                if (r(gVar, nVar)) {
                    return 1;
                }
            } else if (!q(gVar)) {
                return -1;
            }
        }
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        this.f22348f.clear();
        this.f22354l = 0;
        this.f22356n = -1;
        this.f22357o = 0;
        this.f22358p = 0;
        this.f22359q = 0;
        if (j10 == 0) {
            if (this.f22351i != 3) {
                e();
                return;
            } else {
                this.f22349g.reset();
                this.f22350h.clear();
                return;
            }
        }
        for (a aVar : this.f22361s) {
            w(aVar, j11);
            com.google.android.exoplayer2.extractor.i iVar = aVar.f22370d;
            if (iVar != null) {
                iVar.reset();
            }
        }
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        return Sniffer.sniffUnfragmented(gVar, (this.f22343a & 2) != 0);
    }

    public g(int i10) {
        this.f22343a = i10;
        this.f22351i = (i10 & 4) != 0 ? 3 : 0;
        this.f22349g = new h();
        this.f22350h = new ArrayList();
        this.f22347e = new q(16);
        this.f22348f = new ArrayDeque();
        this.f22344b = new q(NalUnitUtil.f25237a);
        this.f22345c = new q(4);
        this.f22346d = new q();
        this.f22356n = -1;
        this.f22360r = l2.h.S8;
        this.f22361s = new a[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.exoplayer2.extractor.g.a getSeekPoints(long r17, int r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r19
            com.google.android.exoplayer2.extractor.mp4.g$a[] r4 = r0.f22361s
            int r5 = r4.length
            if (r5 != 0) goto L13
            com.google.android.exoplayer2.extractor.g$a r1 = new com.google.android.exoplayer2.extractor.g$a
            l2.o r2 = l2.o.f79716c
            r1.<init>(r2)
            return r1
        L13:
            r5 = -1
            if (r3 == r5) goto L18
            r6 = r3
            goto L1a
        L18:
            int r6 = r0.f22363u
        L1a:
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = -1
            if (r6 == r5) goto L58
            r4 = r4[r6]
            com.google.android.exoplayer2.extractor.mp4.l r4 = r4.f22368b
            int r6 = f(r4, r1)
            if (r6 != r5) goto L35
            com.google.android.exoplayer2.extractor.g$a r1 = new com.google.android.exoplayer2.extractor.g$a
            l2.o r2 = l2.o.f79716c
            r1.<init>(r2)
            return r1
        L35:
            long[] r11 = r4.f22419f
            r12 = r11[r6]
            long[] r11 = r4.f22416c
            r14 = r11[r6]
            int r11 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r11 >= 0) goto L5e
            int r11 = r4.f22415b
            int r11 = r11 + (-1)
            if (r6 >= r11) goto L5e
            int r1 = r4.getIndexOfLaterOrEqualSynchronizationSample(r1)
            if (r1 == r5) goto L5e
            if (r1 == r6) goto L5e
            long[] r2 = r4.f22419f
            r9 = r2[r1]
            long[] r2 = r4.f22416c
            r1 = r2[r1]
            goto L60
        L58:
            r14 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r12 = r1
        L5e:
            r1 = r9
            r9 = r7
        L60:
            if (r3 != r5) goto L80
            r3 = 0
        L63:
            com.google.android.exoplayer2.extractor.mp4.g$a[] r4 = r0.f22361s
            int r5 = r4.length
            if (r3 >= r5) goto L80
            int r5 = r0.f22363u
            if (r3 == r5) goto L7d
            r4 = r4[r3]
            com.google.android.exoplayer2.extractor.mp4.l r4 = r4.f22368b
            long r5 = j(r4, r12, r14)
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L7c
            long r1 = j(r4, r9, r1)
        L7c:
            r14 = r5
        L7d:
            int r3 = r3 + 1
            goto L63
        L80:
            l2.o r3 = new l2.o
            r3.<init>(r12, r14)
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 != 0) goto L8f
            com.google.android.exoplayer2.extractor.g$a r1 = new com.google.android.exoplayer2.extractor.g$a
            r1.<init>(r3)
            return r1
        L8f:
            l2.o r4 = new l2.o
            r4.<init>(r9, r1)
            com.google.android.exoplayer2.extractor.g$a r1 = new com.google.android.exoplayer2.extractor.g$a
            r1.<init>(r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.g.getSeekPoints(long, int):com.google.android.exoplayer2.extractor.g$a");
    }
}
