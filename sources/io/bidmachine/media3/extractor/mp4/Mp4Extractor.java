package io.bidmachine.media3.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.mp4.Atom;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.container.Mp4Box;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.Ac4Util;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class Mp4Extractor implements e8.e, io.bidmachine.media3.extractor.h {
    public static final e8.i G = new e8.i() { // from class: io.bidmachine.media3.extractor.mp4.i
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return Mp4Extractor.m();
        }
    };
    private a[] A;
    private long[][] B;
    private int C;
    private long D;
    private int E;
    private r8.a F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SubtitleParser.a f61995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f61996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f61997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f61998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f61999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f62000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f62001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l f62002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f62003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImmutableList f62004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f62006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f62007m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f62008n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private v f62009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f62013s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f62014t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f62015u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f62016v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f62017w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f62018x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f62019y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e8.g f62020z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f62021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p f62022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.bidmachine.media3.extractor.k f62023c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.bidmachine.media3.extractor.l f62024d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f62025e;

        public a(m mVar, p pVar, io.bidmachine.media3.extractor.k kVar) {
            this.f62021a = mVar;
            this.f62022b = pVar;
            this.f62023c = kVar;
            this.f62024d = "audio/true-hd".equals(mVar.f62060g.f57309o) ? new io.bidmachine.media3.extractor.l() : null;
        }
    }

    @Deprecated
    public Mp4Extractor() {
        this(SubtitleParser.a.f62169a, 16);
    }

    private static boolean A(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    private boolean B(r rVar) {
        n7.a aVarFindMdtaMetadataEntryWithKey;
        if (rVar != null && (this.f61996b & 64) != 0 && (aVarFindMdtaMetadataEntryWithKey = MetadataUtil.findMdtaMetadataEntryWithKey(rVar, "auxiliary.tracks.offset")) != null) {
            long unsignedLongToLong = new v(aVarFindMdtaMetadataEntryWithKey.f80000b).readUnsignedLongToLong();
            if (unsignedLongToLong > 0) {
                this.f62017w = unsignedLongToLong;
                return true;
            }
        }
        return false;
    }

    private void C(a aVar, long j10) {
        p pVar = aVar.f62022b;
        int indexOfEarlierOrEqualSynchronizationSample = pVar.getIndexOfEarlierOrEqualSynchronizationSample(j10);
        if (indexOfEarlierOrEqualSynchronizationSample == -1) {
            indexOfEarlierOrEqualSynchronizationSample = pVar.getIndexOfLaterOrEqualSynchronizationSample(j10);
        }
        aVar.f62025e = indexOfEarlierOrEqualSynchronizationSample;
    }

    public static int codecsToParseWithinGopSampleDependenciesAsFlags(int i10) {
        int i11 = (i10 & 1) != 0 ? 32 : 0;
        return (i10 & 2) != 0 ? i11 | 128 : i11;
    }

    private static int d(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] e(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            jArr[i10] = new long[aVarArr[i10].f62022b.f62090b];
            jArr2[i10] = aVarArr[i10].f62022b.f62094f[0];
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
            p pVar = aVarArr[i12].f62022b;
            j10 += (long) pVar.f62092d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = pVar.f62094f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    private boolean f(Format format) {
        return Objects.equals(format.f57309o, "video/avc") ? (this.f61996b & 32) != 0 : Objects.equals(format.f57309o, "video/hevc") && (this.f61996b & 128) != 0;
    }

    private void g() {
        this.f62005k = 0;
        this.f62008n = 0;
    }

    private List h(r rVar) {
        List<Integer> auxiliaryTrackTypesFromMap = ((n7.a) Assertions.checkStateNotNull(MetadataUtil.findMdtaMetadataEntryWithKey(rVar, "auxiliary.tracks.map"))).getAuxiliaryTrackTypesFromMap();
        ArrayList arrayList = new ArrayList(auxiliaryTrackTypesFromMap.size());
        for (int i10 = 0; i10 < auxiliaryTrackTypesFromMap.size(); i10++) {
            int iIntValue = auxiliaryTrackTypesFromMap.get(i10).intValue();
            int i11 = 1;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    i11 = 3;
                    if (iIntValue != 2) {
                        i11 = iIntValue != 3 ? 0 : 4;
                    }
                } else {
                    i11 = 2;
                }
            }
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList;
    }

    private static int i(p pVar, long j10) {
        int indexOfEarlierOrEqualSynchronizationSample = pVar.getIndexOfEarlierOrEqualSynchronizationSample(j10);
        return indexOfEarlierOrEqualSynchronizationSample == -1 ? pVar.getIndexOfLaterOrEqualSynchronizationSample(j10) : indexOfEarlierOrEqualSynchronizationSample;
    }

    private int j(long j10) {
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.A;
            if (i12 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i12];
            int i13 = aVar.f62025e;
            p pVar = aVar.f62022b;
            if (i13 != pVar.f62090b) {
                long j14 = pVar.f62091c[i13];
                long j15 = ((long[][]) Util.castNonNull(this.B))[i12][i13];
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
    public static /* synthetic */ e8.e[] k(SubtitleParser.a aVar) {
        return new e8.e[]{new Mp4Extractor(aVar)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m l(m mVar) {
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] m() {
        return new e8.e[]{new Mp4Extractor(SubtitleParser.a.f62169a, 16)};
    }

    private static long n(p pVar, long j10, long j11) {
        int i10 = i(pVar, j10);
        return i10 == -1 ? j11 : Math.min(pVar.f62091c[i10], j11);
    }

    public static e8.i newFactory(final SubtitleParser.a aVar) {
        return new e8.i() { // from class: io.bidmachine.media3.extractor.mp4.j
            @Override // e8.i
            public final e8.e[] createExtractors() {
                return Mp4Extractor.k(aVar);
            }
        };
    }

    private void o(r rVar) {
        n7.a aVarFindMdtaMetadataEntryWithKey = MetadataUtil.findMdtaMetadataEntryWithKey(rVar, "auxiliary.tracks.interleaved");
        if (aVarFindMdtaMetadataEntryWithKey == null || aVarFindMdtaMetadataEntryWithKey.f80000b[0] != 0) {
            return;
        }
        this.f62019y = this.f62017w + 16;
    }

    private void p(e8.f fVar) throws IOException {
        this.f61999e.reset(8);
        fVar.peekFully(this.f61999e.getData(), 0, 8);
        BoxParser.maybeSkipRemainingMetaBoxHeaderBytes(this.f61999e);
        fVar.skipFully(this.f61999e.getPosition());
        fVar.resetPeekPosition();
    }

    private void q(long j10) throws ParserException {
        while (!this.f62001g.isEmpty() && ((Mp4Box.b) this.f62001g.peek()).f58149b == j10) {
            Mp4Box.b bVar = (Mp4Box.b) this.f62001g.pop();
            if (bVar.f58148a == 1836019574) {
                t(bVar);
                this.f62001g.clear();
                if (!this.f62016v) {
                    this.f62005k = 2;
                }
            } else if (!this.f62001g.isEmpty()) {
                ((Mp4Box.b) this.f62001g.peek()).add(bVar);
            }
        }
        if (this.f62005k != 2) {
            g();
        }
    }

    private void r() {
        if (this.E != 2 || (this.f61996b & 2) == 0) {
            return;
        }
        io.bidmachine.media3.extractor.k kVarTrack = this.f62020z.track(0, 4);
        r8.a aVar = this.F;
        kVarTrack.format(new Format.b().setMetadata(aVar == null ? null : new r(aVar)).build());
        this.f62020z.endTracks();
        this.f62020z.seekMap(new h.b(-9223372036854775807L));
    }

    private static int s(v vVar) {
        vVar.setPosition(8);
        int iD = d(vVar.readInt());
        if (iD != 0) {
            return iD;
        }
        vVar.skipBytes(4);
        while (vVar.bytesLeft() > 0) {
            int iD2 = d(vVar.readInt());
            if (iD2 != 0) {
                return iD2;
            }
        }
        return 0;
    }

    private void t(Mp4Box.b bVar) throws ParserException {
        List list;
        r rVar;
        r rVar2;
        List<p> list2;
        r rVar3;
        String str;
        int i10;
        Mp4Box.b containerBoxOfType = bVar.getContainerBoxOfType(Atom.TYPE_meta);
        List arrayList = new ArrayList();
        int i11 = 1;
        if (containerBoxOfType != null) {
            r mdtaFromMeta = BoxParser.parseMdtaFromMeta(containerBoxOfType);
            if (this.f62018x) {
                Assertions.checkStateNotNull(mdtaFromMeta);
                o(mdtaFromMeta);
                arrayList = h(mdtaFromMeta);
            } else if (B(mdtaFromMeta)) {
                this.f62016v = true;
                return;
            }
            rVar = mdtaFromMeta;
            list = arrayList;
        } else {
            list = arrayList;
            rVar = null;
        }
        ArrayList arrayList2 = new ArrayList();
        boolean z10 = this.E == 1;
        e8.k kVar = new e8.k();
        Mp4Box.c leafBoxOfType = bVar.getLeafBoxOfType(Atom.TYPE_udta);
        if (leafBoxOfType != null) {
            r udta = BoxParser.parseUdta(leafBoxOfType);
            kVar.setFromMetadata(udta);
            rVar2 = udta;
        } else {
            rVar2 = null;
        }
        r rVar4 = new r(BoxParser.parseMvhd(((Mp4Box.c) Assertions.checkNotNull(bVar.getLeafBoxOfType(Atom.TYPE_mvhd))).f58152b));
        r rVar5 = rVar2;
        List<p> traks = BoxParser.parseTraks(bVar, kVar, -9223372036854775807L, null, (this.f61996b & 1) != 0, z10, new com.google.common.base.d() { // from class: io.bidmachine.media3.extractor.mp4.h
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return Mp4Extractor.l((m) obj);
            }
        });
        if (this.f62018x) {
            Assertions.checkState(list.size() == traks.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(list.size()), Integer.valueOf(traks.size())));
        }
        String containerMimeType = MimeTypeResolver.getContainerMimeType(traks);
        int i12 = 0;
        int size = -1;
        int i13 = 0;
        long jMax = -9223372036854775807L;
        while (i12 < traks.size()) {
            p pVar = traks.get(i12);
            if (pVar.f62090b == 0) {
                list2 = traks;
                str = containerMimeType;
                i10 = i11;
                rVar3 = rVar5;
            } else {
                m mVar = pVar.f62089a;
                list2 = traks;
                int i14 = i13 + 1;
                a aVar = new a(mVar, pVar, this.f62020z.track(i13, mVar.f62055b));
                String str2 = containerMimeType;
                long j10 = mVar.f62058e;
                if (j10 == -9223372036854775807L) {
                    j10 = pVar.f62096h;
                }
                aVar.f62023c.durationUs(j10);
                rVar3 = rVar5;
                jMax = Math.max(jMax, j10);
                int i15 = "audio/true-hd".equals(mVar.f62060g.f57309o) ? pVar.f62093e * 16 : pVar.f62093e + 30;
                Format.b bVarBuildUpon = mVar.f62060g.buildUpon();
                bVarBuildUpon.setMaxInputSize(i15);
                if (mVar.f62055b == 2) {
                    int i16 = mVar.f62060g.f57300f;
                    if ((this.f61996b & 8) != 0) {
                        i16 |= size == -1 ? 1 : 2;
                    }
                    if (this.f62018x) {
                        i16 |= 32768;
                        bVarBuildUpon.setAuxiliaryTrackType(((Integer) list.get(i12)).intValue());
                    }
                    bVarBuildUpon.setRoleFlags(i16);
                }
                MetadataUtil.setFormatGaplessInfo(mVar.f62055b, kVar, bVarBuildUpon);
                MetadataUtil.setFormatMetadata(mVar.f62055b, rVar, bVarBuildUpon, mVar.f62060g.f57306l, this.f62003i.isEmpty() ? null : new r((List<? extends r.a>) this.f62003i), rVar3, rVar4);
                str = str2;
                bVarBuildUpon.setContainerMimeType(str);
                aVar.f62023c.format(bVarBuildUpon.build());
                if (mVar.f62055b == 2 && size == -1) {
                    size = arrayList2.size();
                }
                arrayList2.add(aVar);
                i13 = i14;
                i10 = 1;
            }
            i12 += i10;
            containerMimeType = str;
            rVar5 = rVar3;
            traks = list2;
            i11 = i10;
        }
        this.C = size;
        this.D = jMax;
        a[] aVarArr = (a[]) arrayList2.toArray(new a[0]);
        this.A = aVarArr;
        this.B = e(aVarArr);
        this.f62020z.endTracks();
        this.f62020z.seekMap(this);
    }

    private void u(long j10) {
        if (this.f62006l == 1836086884) {
            int i10 = this.f62008n;
            this.F = new r8.a(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.f62007m - ((long) i10));
        }
    }

    private boolean v(e8.f fVar) throws IOException {
        Mp4Box.b bVar;
        if (this.f62008n == 0) {
            if (!fVar.readFully(this.f62000f.getData(), 0, 8, true)) {
                r();
                return false;
            }
            this.f62008n = 8;
            this.f62000f.setPosition(0);
            this.f62007m = this.f62000f.readUnsignedInt();
            this.f62006l = this.f62000f.readInt();
        }
        long j10 = this.f62007m;
        if (j10 == 1) {
            fVar.readFully(this.f62000f.getData(), 8, 8);
            this.f62008n += 8;
            this.f62007m = this.f62000f.readUnsignedLongToLong();
        } else if (j10 == 0) {
            long length = fVar.getLength();
            if (length == -1 && (bVar = (Mp4Box.b) this.f62001g.peek()) != null) {
                length = bVar.f58149b;
            }
            if (length != -1) {
                this.f62007m = (length - fVar.getPosition()) + ((long) this.f62008n);
            }
        }
        if (this.f62007m < this.f62008n) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        if (z(this.f62006l)) {
            long position = fVar.getPosition();
            long j11 = this.f62007m;
            int i10 = this.f62008n;
            long j12 = (position + j11) - ((long) i10);
            if (j11 != i10 && this.f62006l == 1835365473) {
                p(fVar);
            }
            this.f62001g.push(new Mp4Box.b(this.f62006l, j12));
            if (this.f62007m == this.f62008n) {
                q(j12);
            } else {
                g();
            }
        } else if (A(this.f62006l)) {
            Assertions.checkState(this.f62008n == 8);
            Assertions.checkState(this.f62007m <= 2147483647L);
            v vVar = new v((int) this.f62007m);
            System.arraycopy(this.f62000f.getData(), 0, vVar.getData(), 0, 8);
            this.f62009o = vVar;
            this.f62005k = 1;
        } else {
            u(fVar.getPosition() - ((long) this.f62008n));
            this.f62009o = null;
            this.f62005k = 1;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean w(e8.f r10, e8.n r11) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.f62007m
            int r2 = r9.f62008n
            long r2 = (long) r2
            long r0 = r0 - r2
            long r2 = r10.getPosition()
            long r2 = r2 + r0
            io.bidmachine.media3.common.util.v r4 = r9.f62009o
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L46
            byte[] r7 = r4.getData()
            int r8 = r9.f62008n
            int r0 = (int) r0
            r10.readFully(r7, r8, r0)
            int r10 = r9.f62006l
            r0 = 1718909296(0x66747970, float:2.8862439E23)
            if (r10 != r0) goto L2b
            r9.f62015u = r5
            int r10 = s(r4)
            r9.E = r10
            goto L5e
        L2b:
            java.util.ArrayDeque r10 = r9.f62001g
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L5e
            java.util.ArrayDeque r10 = r9.f62001g
            java.lang.Object r10 = r10.peek()
            io.bidmachine.media3.container.Mp4Box$b r10 = (io.bidmachine.media3.container.Mp4Box.b) r10
            io.bidmachine.media3.container.Mp4Box$c r0 = new io.bidmachine.media3.container.Mp4Box$c
            int r1 = r9.f62006l
            r0.<init>(r1, r4)
            r10.add(r0)
            goto L5e
        L46:
            boolean r4 = r9.f62015u
            if (r4 != 0) goto L53
            int r4 = r9.f62006l
            r7 = 1835295092(0x6d646174, float:4.4175247E27)
            if (r4 != r7) goto L53
            r9.E = r5
        L53:
            r7 = 262144(0x40000, double:1.295163E-318)
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 >= 0) goto L60
            int r0 = (int) r0
            r10.skipFully(r0)
        L5e:
            r10 = r6
            goto L68
        L60:
            long r7 = r10.getPosition()
            long r7 = r7 + r0
            r11.f54617a = r7
            r10 = r5
        L68:
            r9.q(r2)
            boolean r0 = r9.f62016v
            if (r0 == 0) goto L78
            r9.f62018x = r5
            long r0 = r9.f62017w
            r11.f54617a = r0
            r9.f62016v = r6
            r10 = r5
        L78:
            if (r10 == 0) goto L80
            int r10 = r9.f62005k
            r11 = 2
            if (r10 == r11) goto L80
            goto L81
        L80:
            r5 = r6
        L81:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.mp4.Mp4Extractor.w(e8.f, e8.n):boolean");
    }

    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    private int x(e8.f fVar, e8.n nVar) throws IOException {
        int i10;
        e8.n nVar2;
        k.a aVar;
        ?? r52;
        int iNumberOfBytesInNalUnitHeader;
        long position = fVar.getPosition();
        if (this.f62010p == -1) {
            int iJ = j(position);
            this.f62010p = iJ;
            if (iJ == -1) {
                return -1;
            }
        }
        a aVar2 = this.A[this.f62010p];
        io.bidmachine.media3.extractor.k kVar = aVar2.f62023c;
        int i11 = aVar2.f62025e;
        p pVar = aVar2.f62022b;
        long j10 = pVar.f62091c[i11] + this.f62019y;
        int i12 = pVar.f62092d[i11];
        io.bidmachine.media3.extractor.l lVar = aVar2.f62024d;
        long j11 = (j10 - position) + ((long) this.f62011q);
        if (j11 < 0) {
            i10 = 1;
            nVar2 = nVar;
        } else {
            if (j11 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                if (aVar2.f62021a.f62061h == 1) {
                    j11 += 8;
                    i12 -= 8;
                }
                fVar.skipFully((int) j11);
                if (!f(aVar2.f62021a.f62060g)) {
                    this.f62014t = true;
                }
                m mVar = aVar2.f62021a;
                if (mVar.f62064k == 0) {
                    aVar = null;
                    if (MimeTypes.AUDIO_AC4.equals(mVar.f62060g.f57309o)) {
                        if (this.f62012r == 0) {
                            Ac4Util.getAc4SampleHeader(i12, this.f61999e);
                            kVar.sampleData(this.f61999e, 7);
                            this.f62012r += 7;
                        }
                        i12 += 7;
                    } else if (lVar != null) {
                        lVar.startSample(fVar);
                    }
                    while (true) {
                        int i13 = this.f62012r;
                        if (i13 >= i12) {
                            break;
                        }
                        int iSampleData = kVar.sampleData((io.bidmachine.media3.common.f) fVar, i12 - i13, false);
                        this.f62011q += iSampleData;
                        this.f62012r += iSampleData;
                        this.f62013s -= iSampleData;
                    }
                } else {
                    byte[] data = this.f61998d.getData();
                    data[0] = 0;
                    data[1] = 0;
                    data[2] = 0;
                    int i14 = 4 - aVar2.f62021a.f62064k;
                    i12 += i14;
                    while (this.f62012r < i12) {
                        int i15 = this.f62013s;
                        if (i15 == 0) {
                            m mVar2 = aVar2.f62021a;
                            int i16 = mVar2.f62064k;
                            if (this.f62014t || NalUnitUtil.numberOfBytesInNalUnitHeader(mVar2.f62060g) + i16 > aVar2.f62022b.f62092d[i11] - this.f62011q) {
                                iNumberOfBytesInNalUnitHeader = 0;
                            } else {
                                iNumberOfBytesInNalUnitHeader = NalUnitUtil.numberOfBytesInNalUnitHeader(aVar2.f62021a.f62060g);
                                i16 = aVar2.f62021a.f62064k + iNumberOfBytesInNalUnitHeader;
                            }
                            fVar.readFully(data, i14, i16);
                            this.f62011q += i16;
                            this.f61998d.setPosition(0);
                            int i17 = this.f61998d.readInt();
                            if (i17 < 0) {
                                throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                            }
                            this.f62013s = i17 - iNumberOfBytesInNalUnitHeader;
                            this.f61997c.setPosition(0);
                            kVar.sampleData(this.f61997c, 4);
                            this.f62012r += 4;
                            if (iNumberOfBytesInNalUnitHeader > 0) {
                                kVar.sampleData(this.f61998d, iNumberOfBytesInNalUnitHeader);
                                this.f62012r += iNumberOfBytesInNalUnitHeader;
                                if (NalUnitUtil.isDependedOn(data, 4, iNumberOfBytesInNalUnitHeader, aVar2.f62021a.f62060g)) {
                                    this.f62014t = true;
                                }
                            }
                        } else {
                            int iSampleData2 = kVar.sampleData((io.bidmachine.media3.common.f) fVar, i15, false);
                            this.f62011q += iSampleData2;
                            this.f62012r += iSampleData2;
                            this.f62013s -= iSampleData2;
                        }
                    }
                    aVar = null;
                }
                int i18 = i12;
                p pVar2 = aVar2.f62022b;
                long j12 = pVar2.f62094f[i11];
                int i19 = pVar2.f62095g[i11];
                if (!this.f62014t) {
                    i19 |= AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                }
                if (lVar != null) {
                    int i20 = i19;
                    k.a aVar3 = aVar;
                    boolean z10 = false;
                    lVar.sampleMetadata(kVar, j12, i20, i18, 0, null);
                    r52 = z10;
                    if (i11 + 1 == aVar2.f62022b.f62090b) {
                        lVar.outputPendingSampleMetadata(kVar, aVar3);
                        r52 = z10;
                    }
                } else {
                    r52 = 0;
                    kVar.sampleMetadata(j12, i19, i18, 0, null);
                }
                aVar2.f62025e++;
                this.f62010p = -1;
                this.f62011q = r52;
                this.f62012r = r52;
                this.f62013s = r52;
                this.f62014t = r52;
                return r52;
            }
            nVar2 = nVar;
            i10 = 1;
        }
        nVar2.f54617a = j10;
        return i10;
    }

    private int y(e8.f fVar, e8.n nVar) throws IOException {
        int i10 = this.f62002h.read(fVar, nVar, this.f62003i);
        if (i10 == 1 && nVar.f54617a == 0) {
            g();
        }
        return i10;
    }

    private static boolean z(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473 || i10 == 1635284069;
    }

    @Override // io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.D;
    }

    public long[] getSampleTimestampsUs(int i10) {
        a[] aVarArr = this.A;
        return aVarArr.length <= i10 ? new long[0] : aVarArr[i10].f62022b.f62094f;
    }

    @Override // io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        return getSeekPoints(j10, -1);
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(e8.g gVar) {
        if ((this.f61996b & 16) == 0) {
            gVar = new io.bidmachine.media3.extractor.text.c(gVar, this.f61995a);
        }
        this.f62020z = gVar;
    }

    @Override // io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return true;
    }

    @Override // e8.e
    public int read(e8.f fVar, e8.n nVar) throws IOException {
        while (true) {
            int i10 = this.f62005k;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return x(fVar, nVar);
                    }
                    if (i10 == 3) {
                        return y(fVar, nVar);
                    }
                    throw new IllegalStateException();
                }
                if (w(fVar, nVar)) {
                    return 1;
                }
            } else if (!v(fVar)) {
                return -1;
            }
        }
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f62001g.clear();
        this.f62008n = 0;
        this.f62010p = -1;
        this.f62011q = 0;
        this.f62012r = 0;
        this.f62013s = 0;
        this.f62014t = false;
        if (j10 == 0) {
            if (this.f62005k != 3) {
                g();
                return;
            } else {
                this.f62002h.reset();
                this.f62003i.clear();
                return;
            }
        }
        for (a aVar : this.A) {
            C(aVar, j11);
            io.bidmachine.media3.extractor.l lVar = aVar.f62024d;
            if (lVar != null) {
                lVar.reset();
            }
        }
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        e8.p pVarSniffUnfragmented = Sniffer.sniffUnfragmented(fVar, (this.f61996b & 2) != 0);
        this.f62004j = pVarSniffUnfragmented != null ? ImmutableList.of(pVarSniffUnfragmented) : ImmutableList.of();
        return pVarSniffUnfragmented == null;
    }

    public Mp4Extractor(SubtitleParser.a aVar) {
        this(aVar, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.bidmachine.media3.extractor.h.a getSeekPoints(long r17, int r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r19
            io.bidmachine.media3.extractor.mp4.Mp4Extractor$a[] r4 = r0.A
            int r5 = r4.length
            if (r5 != 0) goto L13
            io.bidmachine.media3.extractor.h$a r1 = new io.bidmachine.media3.extractor.h$a
            e8.o r2 = e8.o.f54618c
            r1.<init>(r2)
            return r1
        L13:
            r5 = -1
            if (r3 == r5) goto L18
            r6 = r3
            goto L1a
        L18:
            int r6 = r0.C
        L1a:
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = -1
            if (r6 == r5) goto L58
            r4 = r4[r6]
            io.bidmachine.media3.extractor.mp4.p r4 = r4.f62022b
            int r6 = i(r4, r1)
            if (r6 != r5) goto L35
            io.bidmachine.media3.extractor.h$a r1 = new io.bidmachine.media3.extractor.h$a
            e8.o r2 = e8.o.f54618c
            r1.<init>(r2)
            return r1
        L35:
            long[] r11 = r4.f62094f
            r12 = r11[r6]
            long[] r11 = r4.f62091c
            r14 = r11[r6]
            int r11 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r11 >= 0) goto L5e
            int r11 = r4.f62090b
            int r11 = r11 + (-1)
            if (r6 >= r11) goto L5e
            int r1 = r4.getIndexOfLaterOrEqualSynchronizationSample(r1)
            if (r1 == r5) goto L5e
            if (r1 == r6) goto L5e
            long[] r2 = r4.f62094f
            r9 = r2[r1]
            long[] r2 = r4.f62091c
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
            io.bidmachine.media3.extractor.mp4.Mp4Extractor$a[] r4 = r0.A
            int r5 = r4.length
            if (r3 >= r5) goto L80
            int r5 = r0.C
            if (r3 == r5) goto L7d
            r4 = r4[r3]
            io.bidmachine.media3.extractor.mp4.p r4 = r4.f62022b
            long r5 = n(r4, r12, r14)
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L7c
            long r1 = n(r4, r9, r1)
        L7c:
            r14 = r5
        L7d:
            int r3 = r3 + 1
            goto L63
        L80:
            e8.o r3 = new e8.o
            r3.<init>(r12, r14)
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 != 0) goto L8f
            io.bidmachine.media3.extractor.h$a r1 = new io.bidmachine.media3.extractor.h$a
            r1.<init>(r3)
            return r1
        L8f:
            e8.o r4 = new e8.o
            r4.<init>(r9, r1)
            io.bidmachine.media3.extractor.h$a r1 = new io.bidmachine.media3.extractor.h$a
            r1.<init>(r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.mp4.Mp4Extractor.getSeekPoints(long, int):io.bidmachine.media3.extractor.h$a");
    }

    @Override // e8.e
    public ImmutableList<e8.p> getSniffFailureDetails() {
        return this.f62004j;
    }

    @Deprecated
    public Mp4Extractor(int i10) {
        this(SubtitleParser.a.f62169a, i10);
    }

    public Mp4Extractor(SubtitleParser.a aVar, int i10) {
        this.f61995a = aVar;
        this.f61996b = i10;
        this.f62004j = ImmutableList.of();
        this.f62005k = (i10 & 4) != 0 ? 3 : 0;
        this.f62002h = new l();
        this.f62003i = new ArrayList();
        this.f62000f = new v(16);
        this.f62001g = new ArrayDeque();
        this.f61997c = new v(NalUnitUtil.f58156a);
        this.f61998d = new v(6);
        this.f61999e = new v();
        this.f62010p = -1;
        this.f62020z = e8.g.N8;
        this.A = new a[0];
    }
}
