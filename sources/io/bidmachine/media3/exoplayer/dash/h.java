package io.bidmachine.media3.exoplayer.dash;

import a8.d;
import a8.f;
import a8.l;
import a8.m;
import a8.o;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import c8.d;
import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.UriUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.DataSpec;
import io.bidmachine.media3.datasource.HttpDataSource;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.exoplayer.dash.b;
import io.bidmachine.media3.exoplayer.dash.j;
import io.bidmachine.media3.exoplayer.dash.manifest.Representation;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import io.bidmachine.media3.exoplayer.trackselection.t;
import io.bidmachine.media3.exoplayer.upstream.d;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public class h implements io.bidmachine.media3.exoplayer.dash.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c8.h f59082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BaseUrlExclusionList f59083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f59084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f59085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f59086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f59087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f59088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j.c f59089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c8.c f59090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final b[] f59091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private t f59092k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private s7.c f59093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f59094m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IOException f59095n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f59096o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f59097p = -9223372036854775807L;

    public static final class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0832a f59098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f59099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f.a f59100c;

        public a(a.InterfaceC0832a interfaceC0832a) {
            this(interfaceC0832a, 1);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.b.a
        public io.bidmachine.media3.exoplayer.dash.b createDashChunkSource(c8.h hVar, s7.c cVar, BaseUrlExclusionList baseUrlExclusionList, int i10, int[] iArr, t tVar, int i11, long j10, boolean z10, List<Format> list, @Nullable j.c cVar2, @Nullable p7.i iVar, b2 b2Var, @Nullable c8.c cVar3) {
            io.bidmachine.media3.datasource.a aVarCreateDataSource = this.f59098a.createDataSource();
            if (iVar != null) {
                aVarCreateDataSource.addTransferListener(iVar);
            }
            return new h(this.f59100c, hVar, cVar, baseUrlExclusionList, i10, iArr, tVar, i11, aVarCreateDataSource, j10, this.f59099b, z10, list, cVar2, b2Var, cVar3);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.b.a
        public Format getOutputTextFormat(Format format) {
            return this.f59100c.getOutputTextFormat(format);
        }

        public a(a.InterfaceC0832a interfaceC0832a, int i10) {
            this(new d.b(), interfaceC0832a, i10);
        }

        @Override // io.bidmachine.media3.exoplayer.dash.b.a
        public a experimentalParseSubtitlesDuringExtraction(boolean z10) {
            this.f59100c.experimentalParseSubtitlesDuringExtraction(z10);
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.b.a
        public a experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            this.f59100c.experimentalSetCodecsToParseWithinGopSampleDependencies(i10);
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.dash.b.a
        public a setSubtitleParserFactory(SubtitleParser.a aVar) {
            this.f59100c.setSubtitleParserFactory(aVar);
            return this;
        }

        public a(f.a aVar, a.InterfaceC0832a interfaceC0832a, int i10) {
            this.f59100c = aVar;
            this.f59098a = interfaceC0832a;
            this.f59099b = i10;
        }
    }

    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a8.f f59101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Representation f59102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s7.b f59103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f f59104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f59105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f59106f;

        b(long j10, Representation representation, s7.b bVar, a8.f fVar, long j11, f fVar2) {
            this.f59105e = j10;
            this.f59102b = representation;
            this.f59103c = bVar;
            this.f59106f = j11;
            this.f59101a = fVar;
            this.f59104d = fVar2;
        }

        b b(long j10, Representation representation) throws BehindLiveWindowException {
            long segmentNum;
            f index = this.f59102b.getIndex();
            f index2 = representation.getIndex();
            if (index == null) {
                return new b(j10, representation, this.f59103c, this.f59101a, this.f59106f, index);
            }
            if (!index.isExplicit()) {
                return new b(j10, representation, this.f59103c, this.f59101a, this.f59106f, index2);
            }
            long segmentCount = index.getSegmentCount(j10);
            if (segmentCount == 0) {
                return new b(j10, representation, this.f59103c, this.f59101a, this.f59106f, index2);
            }
            Assertions.checkStateNotNull(index2);
            long firstSegmentNum = index.getFirstSegmentNum();
            long timeUs = index.getTimeUs(firstSegmentNum);
            long segmentNum2 = segmentCount + firstSegmentNum;
            long j11 = segmentNum2 - 1;
            long timeUs2 = index.getTimeUs(j11) + index.getDurationUs(j11, j10);
            long firstSegmentNum2 = index2.getFirstSegmentNum();
            long timeUs3 = index2.getTimeUs(firstSegmentNum2);
            long j12 = this.f59106f;
            if (timeUs2 == timeUs3) {
                segmentNum = j12 + (segmentNum2 - firstSegmentNum2);
            } else {
                if (timeUs2 < timeUs3) {
                    throw new BehindLiveWindowException();
                }
                if (timeUs3 < timeUs) {
                    segmentNum = j12 - (index2.getSegmentNum(timeUs, j10) - firstSegmentNum);
                } else {
                    segmentNum2 = index.getSegmentNum(timeUs3, j10);
                    segmentNum = j12 + (segmentNum2 - firstSegmentNum2);
                }
            }
            return new b(j10, representation, this.f59103c, this.f59101a, segmentNum, index2);
        }

        b c(f fVar) {
            return new b(this.f59105e, this.f59102b, this.f59103c, this.f59101a, this.f59106f, fVar);
        }

        b d(s7.b bVar) {
            return new b(this.f59105e, this.f59102b, bVar, this.f59101a, this.f59106f, this.f59104d);
        }

        public long getFirstAvailableSegmentNum(long j10) {
            return ((f) Assertions.checkStateNotNull(this.f59104d)).getFirstAvailableSegmentNum(this.f59105e, j10) + this.f59106f;
        }

        public long getFirstSegmentNum() {
            return ((f) Assertions.checkStateNotNull(this.f59104d)).getFirstSegmentNum() + this.f59106f;
        }

        public long getLastAvailableSegmentNum(long j10) {
            return (getFirstAvailableSegmentNum(j10) + ((f) Assertions.checkStateNotNull(this.f59104d)).getAvailableSegmentCount(this.f59105e, j10)) - 1;
        }

        public long getSegmentCount() {
            return ((f) Assertions.checkStateNotNull(this.f59104d)).getSegmentCount(this.f59105e);
        }

        public long getSegmentEndTimeUs(long j10) {
            return getSegmentStartTimeUs(j10) + ((f) Assertions.checkStateNotNull(this.f59104d)).getDurationUs(j10 - this.f59106f, this.f59105e);
        }

        public long getSegmentNum(long j10) {
            return ((f) Assertions.checkStateNotNull(this.f59104d)).getSegmentNum(j10, this.f59105e) + this.f59106f;
        }

        public long getSegmentStartTimeUs(long j10) {
            return ((f) Assertions.checkStateNotNull(this.f59104d)).getTimeUs(j10 - this.f59106f);
        }

        public s7.h getSegmentUrl(long j10) {
            return ((f) Assertions.checkStateNotNull(this.f59104d)).getSegmentUrl(j10 - this.f59106f);
        }

        public boolean isSegmentAvailableAtFullNetworkSpeed(long j10, long j11) {
            return ((f) Assertions.checkStateNotNull(this.f59104d)).isExplicit() || j11 == -9223372036854775807L || getSegmentEndTimeUs(j10) <= j11;
        }
    }

    protected static final class c extends a8.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f59107e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f59108f;

        public c(b bVar, long j10, long j11, long j12) {
            super(j10, j11);
            this.f59107e = bVar;
            this.f59108f = j12;
        }

        @Override // a8.b, a8.n
        public long getChunkEndTimeUs() {
            a();
            return this.f59107e.getSegmentEndTimeUs(b());
        }

        @Override // a8.b, a8.n
        public long getChunkStartTimeUs() {
            a();
            return this.f59107e.getSegmentStartTimeUs(b());
        }

        @Override // a8.b, a8.n
        public DataSpec getDataSpec() {
            a();
            long jB = b();
            s7.h segmentUrl = this.f59107e.getSegmentUrl(jB);
            int i10 = this.f59107e.isSegmentAvailableAtFullNetworkSpeed(jB, this.f59108f) ? 0 : 8;
            b bVar = this.f59107e;
            return DashUtil.buildDataSpec(bVar.f59102b, bVar.f59103c.f82449a, segmentUrl, i10, ImmutableMap.of());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(f.a aVar, c8.h hVar, s7.c cVar, BaseUrlExclusionList baseUrlExclusionList, int i10, int[] iArr, t tVar, int i11, io.bidmachine.media3.datasource.a aVar2, long j10, int i12, boolean z10, List<Format> list, @Nullable j.c cVar2, b2 b2Var, @Nullable c8.c cVar3) {
        this.f59082a = hVar;
        this.f59093l = cVar;
        this.f59083b = baseUrlExclusionList;
        this.f59084c = iArr;
        this.f59092k = tVar;
        this.f59085d = i11;
        this.f59086e = aVar2;
        this.f59094m = i10;
        this.f59087f = j10;
        this.f59088g = i12;
        this.f59089h = cVar2;
        this.f59090i = cVar3;
        long periodDurationUs = cVar.getPeriodDurationUs(i10);
        ArrayList arrayListE = e();
        this.f59091j = new b[tVar.length()];
        int i13 = 0;
        while (i13 < this.f59091j.length) {
            Representation representation = (Representation) arrayListE.get(tVar.getIndexInTrackGroup(i13));
            s7.b bVarSelectBaseUrl = baseUrlExclusionList.selectBaseUrl(representation.f59151c);
            int i14 = i13;
            this.f59091j[i14] = new b(periodDurationUs, representation, bVarSelectBaseUrl == null ? (s7.b) representation.f59151c.get(0) : bVarSelectBaseUrl, aVar.createProgressiveMediaExtractor(i11, representation.f59150b, z10, list, cVar2, b2Var), 0L, representation.getIndex());
            i13 = i14 + 1;
        }
    }

    private d.a a(t tVar, List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = tVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (tVar.isTrackExcluded(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        int priorityCount = BaseUrlExclusionList.getPriorityCount(list);
        return new d.a(priorityCount, priorityCount - this.f59083b.getPriorityCountAfterExclusion(list), length, i10);
    }

    private long b(long j10, long j11) {
        if (!this.f59093l.f82456d || this.f59091j[0].getSegmentCount() == 0) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(d(j10), this.f59091j[0].getSegmentEndTimeUs(this.f59091j[0].getLastAvailableSegmentNum(j10))) - j11);
    }

    private Pair c(long j10, s7.h hVar, b bVar) {
        long j11 = j10 + 1;
        if (j11 >= bVar.getSegmentCount()) {
            return null;
        }
        s7.h segmentUrl = bVar.getSegmentUrl(j11);
        String relativePath = UriUtil.getRelativePath(hVar.resolveUri(bVar.f59103c.f82449a), segmentUrl.resolveUri(bVar.f59103c.f82449a));
        String str = segmentUrl.f82484a + "-";
        if (segmentUrl.f82485b != -1) {
            str = str + (segmentUrl.f82484a + segmentUrl.f82485b);
        }
        return new Pair(relativePath, str);
    }

    private long d(long j10) {
        s7.c cVar = this.f59093l;
        long j11 = cVar.f82453a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j10 - Util.msToUs(j11 + cVar.getPeriod(this.f59094m).f82475b);
    }

    private ArrayList e() {
        List list = this.f59093l.getPeriod(this.f59094m).f82476c;
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f59084c) {
            arrayList.addAll(((s7.a) list.get(i10)).f82445c);
        }
        return arrayList;
    }

    private long f(b bVar, m mVar, long j10, long j11, long j12) {
        return mVar != null ? mVar.getNextChunkIndex() : Util.constrainValue(bVar.getSegmentNum(j10), j11, j12);
    }

    private b i(int i10) {
        b bVar = this.f59091j[i10];
        s7.b bVarSelectBaseUrl = this.f59083b.selectBaseUrl(bVar.f59102b.f59151c);
        if (bVarSelectBaseUrl == null || bVarSelectBaseUrl.equals(bVar.f59103c)) {
            return bVar;
        }
        b bVarD = bVar.d(bVarSelectBaseUrl);
        this.f59091j[i10] = bVarD;
        return bVarD;
    }

    protected a8.e g(b bVar, io.bidmachine.media3.datasource.a aVar, Format format, int i10, Object obj, s7.h hVar, s7.h hVar2, d.a aVar2) {
        Representation representation = bVar.f59102b;
        if (hVar != null) {
            s7.h hVarAttemptMerge = hVar.attemptMerge(hVar2, bVar.f59103c.f82449a);
            if (hVarAttemptMerge != null) {
                hVar = hVarAttemptMerge;
            }
        } else {
            hVar = (s7.h) Assertions.checkNotNull(hVar2);
        }
        DataSpec dataSpecBuildDataSpec = DashUtil.buildDataSpec(representation, bVar.f59103c.f82449a, hVar, 0, ImmutableMap.of());
        if (aVar2 != null) {
            dataSpecBuildDataSpec = aVar2.setObjectType("i").createCmcdData().a(dataSpecBuildDataSpec);
        }
        return new l(aVar, dataSpecBuildDataSpec, format, i10, obj, bVar.f59101a);
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b, a8.i
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        for (b bVar : this.f59091j) {
            if (bVar.f59104d != null) {
                long segmentCount = bVar.getSegmentCount();
                if (segmentCount != 0) {
                    long segmentNum = bVar.getSegmentNum(j10);
                    long segmentStartTimeUs = bVar.getSegmentStartTimeUs(segmentNum);
                    return o4Var.resolveSeekPositionUs(j10, segmentStartTimeUs, (segmentStartTimeUs >= j10 || (segmentCount != -1 && segmentNum >= (bVar.getFirstSegmentNum() + segmentCount) - 1)) ? segmentStartTimeUs : bVar.getSegmentStartTimeUs(segmentNum + 1));
                }
            }
        }
        return j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ae  */
    @Override // io.bidmachine.media3.exoplayer.dash.b, a8.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getNextChunk(io.bidmachine.media3.exoplayer.l3 r34, long r35, java.util.List<? extends a8.m> r37, a8.g r38) {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.dash.h.getNextChunk(io.bidmachine.media3.exoplayer.l3, long, java.util.List, a8.g):void");
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b, a8.i
    public int getPreferredQueueSize(long j10, List<? extends m> list) {
        return (this.f59095n != null || this.f59092k.length() < 2) ? list.size() : this.f59092k.evaluateQueueSize(j10, list);
    }

    protected a8.e h(b bVar, io.bidmachine.media3.datasource.a aVar, int i10, Format format, int i11, Object obj, long j10, int i12, long j11, long j12, d.a aVar2) {
        DataSpec dataSpecA;
        Representation representation = bVar.f59102b;
        long segmentStartTimeUs = bVar.getSegmentStartTimeUs(j10);
        s7.h segmentUrl = bVar.getSegmentUrl(j10);
        if (bVar.f59101a == null) {
            long segmentEndTimeUs = bVar.getSegmentEndTimeUs(j10);
            DataSpec dataSpecBuildDataSpec = DashUtil.buildDataSpec(representation, bVar.f59103c.f82449a, segmentUrl, bVar.isSegmentAvailableAtFullNetworkSpeed(j10, j12) ? 0 : 8, ImmutableMap.of());
            if (aVar2 != null) {
                aVar2.setChunkDurationUs(segmentEndTimeUs - segmentStartTimeUs);
                Pair pairC = c(j10, segmentUrl, bVar);
                if (pairC != null) {
                    aVar2.setNextObjectRequest((String) pairC.first).setNextRangeRequest((String) pairC.second);
                }
                dataSpecA = aVar2.createCmcdData().a(dataSpecBuildDataSpec);
            } else {
                dataSpecA = dataSpecBuildDataSpec;
            }
            return new o(aVar, dataSpecA, format, i11, obj, segmentStartTimeUs, segmentEndTimeUs, j10, i10, format);
        }
        int i13 = 1;
        int i14 = 1;
        while (i13 < i12) {
            s7.h hVarAttemptMerge = segmentUrl.attemptMerge(bVar.getSegmentUrl(((long) i13) + j10), bVar.f59103c.f82449a);
            if (hVarAttemptMerge == null) {
                break;
            }
            i14++;
            i13++;
            segmentUrl = hVarAttemptMerge;
        }
        long j13 = (((long) i14) + j10) - 1;
        long segmentEndTimeUs2 = bVar.getSegmentEndTimeUs(j13);
        long j14 = bVar.f59105e;
        long j15 = -9223372036854775807L;
        if (j14 != -9223372036854775807L && j14 <= segmentEndTimeUs2) {
            j15 = j14;
        }
        DataSpec dataSpecBuildDataSpec2 = DashUtil.buildDataSpec(representation, bVar.f59103c.f82449a, segmentUrl, bVar.isSegmentAvailableAtFullNetworkSpeed(j13, j12) ? 0 : 8, ImmutableMap.of());
        if (aVar2 != null) {
            aVar2.setChunkDurationUs(segmentEndTimeUs2 - segmentStartTimeUs);
            Pair pairC2 = c(j10, segmentUrl, bVar);
            if (pairC2 != null) {
                aVar2.setNextObjectRequest((String) pairC2.first).setNextRangeRequest((String) pairC2.second);
            }
            dataSpecBuildDataSpec2 = aVar2.createCmcdData().a(dataSpecBuildDataSpec2);
        }
        DataSpec dataSpec = dataSpecBuildDataSpec2;
        long j16 = -representation.f59152d;
        if (MimeTypes.isImage(format.f57309o)) {
            j16 += segmentStartTimeUs;
        }
        return new a8.j(aVar, dataSpec, format, i11, obj, segmentStartTimeUs, segmentEndTimeUs2, j11, j15, j10, i14, j16, bVar.f59101a);
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b, a8.i
    public void maybeThrowError() throws IOException {
        IOException iOException = this.f59095n;
        if (iOException != null) {
            throw iOException;
        }
        this.f59082a.maybeThrowError();
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b, a8.i
    public void onChunkLoadCompleted(a8.e eVar) {
        io.bidmachine.media3.extractor.a chunkIndex;
        if (eVar instanceof l) {
            int iIndexOf = this.f59092k.indexOf(((l) eVar).f3358d);
            b bVar = this.f59091j[iIndexOf];
            if (bVar.f59104d == null && (chunkIndex = ((a8.f) Assertions.checkStateNotNull(bVar.f59101a)).getChunkIndex()) != null) {
                this.f59091j[iIndexOf] = bVar.c(new g(chunkIndex, bVar.f59102b.f59152d));
            }
        }
        j.c cVar = this.f59089h;
        if (cVar != null) {
            cVar.onChunkLoadCompleted(eVar);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b, a8.i
    public boolean onChunkLoadError(a8.e eVar, boolean z10, d.c cVar, io.bidmachine.media3.exoplayer.upstream.d dVar) {
        d.b fallbackSelectionFor;
        if (!z10) {
            return false;
        }
        j.c cVar2 = this.f59089h;
        if (cVar2 != null && cVar2.onChunkLoadError(eVar)) {
            return true;
        }
        if (!this.f59093l.f82456d && (eVar instanceof m)) {
            IOException iOException = cVar.f61071c;
            if ((iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode == 404) {
                b bVar = this.f59091j[this.f59092k.indexOf(eVar.f3358d)];
                long segmentCount = bVar.getSegmentCount();
                if (segmentCount != -1 && segmentCount != 0) {
                    if (((m) eVar).getNextChunkIndex() > (bVar.getFirstSegmentNum() + segmentCount) - 1) {
                        this.f59096o = true;
                        return true;
                    }
                }
            }
        }
        b bVar2 = this.f59091j[this.f59092k.indexOf(eVar.f3358d)];
        s7.b bVarSelectBaseUrl = this.f59083b.selectBaseUrl(bVar2.f59102b.f59151c);
        if (bVarSelectBaseUrl != null && !bVar2.f59103c.equals(bVarSelectBaseUrl)) {
            return true;
        }
        d.a aVarA = a(this.f59092k, bVar2.f59102b.f59151c);
        if ((!aVarA.isFallbackAvailable(2) && !aVarA.isFallbackAvailable(1)) || (fallbackSelectionFor = dVar.getFallbackSelectionFor(aVarA, cVar)) == null || !aVarA.isFallbackAvailable(fallbackSelectionFor.f61067a)) {
            return false;
        }
        int i10 = fallbackSelectionFor.f61067a;
        if (i10 == 2) {
            t tVar = this.f59092k;
            return tVar.excludeTrack(tVar.indexOf(eVar.f3358d), fallbackSelectionFor.f61068b);
        }
        if (i10 != 1) {
            return false;
        }
        this.f59083b.exclude(bVar2.f59103c, fallbackSelectionFor.f61068b);
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b, a8.i
    public void release() {
        for (b bVar : this.f59091j) {
            a8.f fVar = bVar.f59101a;
            if (fVar != null) {
                fVar.release();
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b, a8.i
    public boolean shouldCancelLoad(long j10, a8.e eVar, List<? extends m> list) {
        if (this.f59095n != null) {
            return false;
        }
        return this.f59092k.shouldCancelChunkLoad(j10, eVar, list);
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b
    public void updateManifest(s7.c cVar, int i10) {
        try {
            this.f59093l = cVar;
            this.f59094m = i10;
            long periodDurationUs = cVar.getPeriodDurationUs(i10);
            ArrayList arrayListE = e();
            for (int i11 = 0; i11 < this.f59091j.length; i11++) {
                Representation representation = (Representation) arrayListE.get(this.f59092k.getIndexInTrackGroup(i11));
                b[] bVarArr = this.f59091j;
                bVarArr[i11] = bVarArr[i11].b(periodDurationUs, representation);
            }
        } catch (BehindLiveWindowException e10) {
            this.f59095n = e10;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.dash.b
    public void updateTrackSelection(t tVar) {
        this.f59092k = tVar;
    }
}
