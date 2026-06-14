package io.bidmachine.media3.exoplayer;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.MediaPeriodQueue;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.n3;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class q3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r7.a f60374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.l f60375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n3.a f60376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f60377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f60378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f60379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ExoPlayer.c f60380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private n3 f60381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n3 f60382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private n3 f60383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private n3 f60384m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n3 f60385n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f60386o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object f60387p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f60388q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Timeline.Period f60372a = new Timeline.Period();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Timeline.Window f60373b = new Timeline.Window();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f60389r = new ArrayList();

    public q3(r7.a aVar, io.bidmachine.media3.common.util.l lVar, n3.a aVar2, ExoPlayer.c cVar) {
        this.f60374c = aVar;
        this.f60375d = lVar;
        this.f60376e = aVar2;
        this.f60380i = cVar;
    }

    static boolean b(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    private boolean c(o3 o3Var, o3 o3Var2) {
        return o3Var.f60150b == o3Var2.f60150b && o3Var.f60149a.equals(o3Var2.f60149a);
    }

    private Pair d(Timeline timeline, Object obj, long j10) {
        int nextWindowIndex = timeline.getNextWindowIndex(timeline.getPeriodByUid(obj, this.f60372a).f57650c, this.f60378g, this.f60379h);
        if (nextWindowIndex != -1) {
            return timeline.getPeriodPositionUs(this.f60373b, this.f60372a, nextWindowIndex, -9223372036854775807L, j10);
        }
        return null;
    }

    private o3 e(PlaybackInfo playbackInfo) {
        return i(playbackInfo.f58569a, playbackInfo.f58570b, playbackInfo.f58571c, playbackInfo.f58587s);
    }

    private o3 f(Timeline timeline, n3 n3Var, long j10) {
        o3 o3Var;
        long j11;
        long j12;
        Object obj;
        long j13;
        long j14;
        long jY;
        o3 o3Var2 = n3Var.f60136h;
        int nextPeriodIndex = timeline.getNextPeriodIndex(timeline.getIndexOfPeriod(o3Var2.f60149a.f60800a), this.f60372a, this.f60373b, this.f60378g, this.f60379h);
        if (nextPeriodIndex == -1) {
            return null;
        }
        int i10 = timeline.getPeriod(nextPeriodIndex, this.f60372a, true).f57650c;
        Object objCheckNotNull = Assertions.checkNotNull(this.f60372a.f57649b);
        long j15 = o3Var2.f60149a.f60803d;
        if (timeline.getWindow(i10, this.f60373b).f57678n == nextPeriodIndex) {
            o3Var = o3Var2;
            Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(this.f60373b, this.f60372a, i10, -9223372036854775807L, Math.max(0L, j10));
            if (periodPositionUs == null) {
                return null;
            }
            Object obj2 = periodPositionUs.first;
            long jLongValue = ((Long) periodPositionUs.second).longValue();
            n3 next = n3Var.getNext();
            if (next == null || !next.f60130b.equals(obj2)) {
                jY = y(obj2);
                if (jY == -1) {
                    jY = this.f60377f;
                    this.f60377f = 1 + jY;
                }
            } else {
                jY = next.f60136h.f60149a.f60803d;
            }
            j11 = jY;
            j12 = -9223372036854775807L;
            obj = obj2;
            j13 = jLongValue;
        } else {
            o3Var = o3Var2;
            j11 = j15;
            j12 = 0;
            obj = objCheckNotNull;
            j13 = 0;
        }
        z.b bVarW = w(timeline, obj, j13, j11, this.f60373b, this.f60372a);
        if (j12 == -9223372036854775807L || o3Var.f60151c == -9223372036854775807L) {
            j14 = j13;
        } else {
            boolean zN = n(o3Var.f60149a.f60800a, timeline);
            if (bVarW.isAd() && zN) {
                j12 = o3Var.f60151c;
            } else if (zN) {
                j14 = o3Var.f60151c;
            }
            j14 = j13;
        }
        return i(timeline, bVarW, j12, j14);
    }

    private o3 g(Timeline timeline, n3 n3Var, long j10) {
        o3 o3Var = n3Var.f60136h;
        long rendererOffset = (n3Var.getRendererOffset() + o3Var.f60153e) - j10;
        return o3Var.f60156h ? f(timeline, n3Var, rendererOffset) : h(timeline, n3Var, rendererOffset);
    }

    private o3 h(Timeline timeline, n3 n3Var, long j10) {
        o3 o3Var = n3Var.f60136h;
        z.b bVar = o3Var.f60149a;
        timeline.getPeriodByUid(bVar.f60800a, this.f60372a);
        boolean z10 = o3Var.f60155g;
        if (!bVar.isAd()) {
            int i10 = bVar.f60804e;
            if (i10 != -1 && this.f60372a.isLivePostrollPlaceholder(i10)) {
                return f(timeline, n3Var, j10);
            }
            int firstAdIndexToPlay = this.f60372a.getFirstAdIndexToPlay(bVar.f60804e);
            boolean z11 = this.f60372a.isServerSideInsertedAdGroup(bVar.f60804e) && this.f60372a.getAdState(bVar.f60804e, firstAdIndexToPlay) == 3;
            if (firstAdIndexToPlay == this.f60372a.getAdCountInAdGroup(bVar.f60804e) || z11) {
                return k(timeline, bVar.f60800a, m(timeline, bVar.f60800a, bVar.f60804e), o3Var.f60153e, bVar.f60803d, false);
            }
            return j(timeline, bVar.f60800a, bVar.f60804e, firstAdIndexToPlay, o3Var.f60153e, bVar.f60803d, z10);
        }
        int i11 = bVar.f60801b;
        int adCountInAdGroup = this.f60372a.getAdCountInAdGroup(i11);
        if (adCountInAdGroup == -1) {
            return null;
        }
        int nextAdIndexToPlay = this.f60372a.getNextAdIndexToPlay(i11, bVar.f60802c);
        if (nextAdIndexToPlay < adCountInAdGroup) {
            return j(timeline, bVar.f60800a, i11, nextAdIndexToPlay, o3Var.f60151c, bVar.f60803d, z10);
        }
        long jLongValue = o3Var.f60151c;
        if (jLongValue == -9223372036854775807L) {
            Timeline.Window window = this.f60373b;
            Timeline.Period period = this.f60372a;
            Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(window, period, period.f57650c, -9223372036854775807L, Math.max(0L, j10));
            if (periodPositionUs == null) {
                return null;
            }
            jLongValue = ((Long) periodPositionUs.second).longValue();
        }
        return k(timeline, bVar.f60800a, Math.max(m(timeline, bVar.f60800a, bVar.f60801b), jLongValue), o3Var.f60151c, bVar.f60803d, z10);
    }

    private o3 i(Timeline timeline, z.b bVar, long j10, long j11) {
        timeline.getPeriodByUid(bVar.f60800a, this.f60372a);
        return bVar.isAd() ? j(timeline, bVar.f60800a, bVar.f60801b, bVar.f60802c, j10, bVar.f60803d, false) : k(timeline, bVar.f60800a, j11, j10, bVar.f60803d, false);
    }

    private o3 j(Timeline timeline, Object obj, int i10, int i11, long j10, long j11, boolean z10) {
        z.b bVar = new z.b(obj, i10, i11, j11);
        long adDurationUs = timeline.getPeriodByUid(bVar.f60800a, this.f60372a).getAdDurationUs(bVar.f60801b, bVar.f60802c);
        long adResumePositionUs = i11 == this.f60372a.getFirstAdIndexToPlay(i10) ? this.f60372a.getAdResumePositionUs() : 0L;
        return new o3(bVar, (adDurationUs == -9223372036854775807L || adResumePositionUs < adDurationUs) ? adResumePositionUs : Math.max(0L, adDurationUs - 1), j10, -9223372036854775807L, adDurationUs, z10, this.f60372a.isServerSideInsertedAdGroup(bVar.f60801b), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private io.bidmachine.media3.exoplayer.o3 k(io.bidmachine.media3.common.Timeline r27, java.lang.Object r28, long r29, long r31, long r33, boolean r35) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.q3.k(io.bidmachine.media3.common.Timeline, java.lang.Object, long, long, long, boolean):io.bidmachine.media3.exoplayer.o3");
    }

    private o3 l(Timeline timeline, Object obj, long j10, long j11) {
        z.b bVarW = w(timeline, obj, j10, j11, this.f60373b, this.f60372a);
        return bVarW.isAd() ? j(timeline, bVarW.f60800a, bVarW.f60801b, bVarW.f60802c, j10, bVarW.f60803d, false) : k(timeline, bVarW.f60800a, j10, -9223372036854775807L, bVarW.f60803d, false);
    }

    private long m(Timeline timeline, Object obj, int i10) {
        timeline.getPeriodByUid(obj, this.f60372a);
        long adGroupTimeUs = this.f60372a.getAdGroupTimeUs(i10);
        return adGroupTimeUs == Long.MIN_VALUE ? this.f60372a.f57651d : adGroupTimeUs + this.f60372a.getContentResumeOffsetUs(i10);
    }

    private boolean n(Object obj, Timeline timeline) {
        int adGroupCount = timeline.getPeriodByUid(obj, this.f60372a).getAdGroupCount();
        int removedAdGroupCount = this.f60372a.getRemovedAdGroupCount();
        return adGroupCount > 0 && this.f60372a.isServerSideInsertedAdGroup(removedAdGroupCount) && (adGroupCount > 1 || this.f60372a.getAdGroupTimeUs(removedAdGroupCount) != Long.MIN_VALUE);
    }

    private boolean o(z.b bVar) {
        return !bVar.isAd() && bVar.f60804e == -1;
    }

    private boolean p(Timeline timeline, z.b bVar, boolean z10) {
        int indexOfPeriod = timeline.getIndexOfPeriod(bVar.f60800a);
        return !timeline.getWindow(timeline.getPeriod(indexOfPeriod, this.f60372a).f57650c, this.f60373b).f57673i && timeline.isLastPeriod(indexOfPeriod, this.f60372a, this.f60373b, this.f60378g, this.f60379h) && z10;
    }

    private boolean q(Timeline timeline, z.b bVar) {
        if (o(bVar)) {
            return timeline.getWindow(timeline.getPeriodByUid(bVar.f60800a, this.f60372a).f57650c, this.f60373b).f57679o == timeline.getIndexOfPeriod(bVar.f60800a);
        }
        return false;
    }

    private static boolean r(Timeline.Period period) {
        int adGroupCount = period.getAdGroupCount();
        if (adGroupCount == 0) {
            return false;
        }
        if ((adGroupCount == 1 && period.isLivePostrollPlaceholder(0)) || !period.isServerSideInsertedAdGroup(period.getRemovedAdGroupCount())) {
            return false;
        }
        long contentResumeOffsetUs = 0;
        if (period.getAdGroupIndexForPositionUs(0L) != -1) {
            return false;
        }
        if (period.f57651d == 0) {
            return true;
        }
        int i10 = adGroupCount - (period.isLivePostrollPlaceholder(adGroupCount + (-1)) ? 2 : 1);
        for (int i11 = 0; i11 <= i10; i11++) {
            contentResumeOffsetUs += period.getContentResumeOffsetUs(i11);
        }
        return period.f57651d <= contentResumeOffsetUs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(ImmutableList.a aVar, z.b bVar) {
        this.f60374c.updateMediaPeriodQueueInfo(aVar.build(), bVar);
    }

    private void t() {
        final ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (n3 next = this.f60381j; next != null; next = next.getNext()) {
            aVarBuilder.add((Object) next.f60136h.f60149a);
        }
        n3 n3Var = this.f60382k;
        final z.b bVar = n3Var == null ? null : n3Var.f60136h.f60149a;
        this.f60375d.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.p3
            @Override // java.lang.Runnable
            public final void run() {
                this.f60348a.s(aVarBuilder, bVar);
            }
        });
    }

    private void u(List list) {
        for (int i10 = 0; i10 < this.f60389r.size(); i10++) {
            ((n3) this.f60389r.get(i10)).release();
        }
        this.f60389r = list;
        this.f60385n = null;
        maybeUpdatePreloadMediaPeriodHolder();
    }

    private n3 v(o3 o3Var) {
        for (int i10 = 0; i10 < this.f60389r.size(); i10++) {
            if (((n3) this.f60389r.get(i10)).canBeUsedForMediaPeriodInfo(o3Var)) {
                return (n3) this.f60389r.remove(i10);
            }
        }
        return null;
    }

    private static z.b w(Timeline timeline, Object obj, long j10, long j11, Timeline.Window window, Timeline.Period period) {
        timeline.getPeriodByUid(obj, period);
        timeline.getWindow(period.f57650c, window);
        Object objCheckNotNull = obj;
        for (int indexOfPeriod = timeline.getIndexOfPeriod(obj); r(period) && indexOfPeriod <= window.f57679o; indexOfPeriod++) {
            timeline.getPeriod(indexOfPeriod, period, true);
            objCheckNotNull = Assertions.checkNotNull(period.f57649b);
        }
        timeline.getPeriodByUid(objCheckNotNull, period);
        int adGroupIndexForPositionUs = period.getAdGroupIndexForPositionUs(j10);
        return adGroupIndexForPositionUs == -1 ? new z.b(objCheckNotNull, j11, period.getAdGroupIndexAfterPositionUs(j10)) : new z.b(objCheckNotNull, adGroupIndexForPositionUs, period.getFirstAdIndexToPlay(adGroupIndexForPositionUs), j11);
    }

    private long x(Timeline timeline, Object obj) {
        int indexOfPeriod;
        int i10 = timeline.getPeriodByUid(obj, this.f60372a).f57650c;
        Object obj2 = this.f60387p;
        if (obj2 != null && (indexOfPeriod = timeline.getIndexOfPeriod(obj2)) != -1 && timeline.getPeriod(indexOfPeriod, this.f60372a).f57650c == i10) {
            return this.f60388q;
        }
        for (n3 next = this.f60381j; next != null; next = next.getNext()) {
            if (next.f60130b.equals(obj)) {
                return next.f60136h.f60149a.f60803d;
            }
        }
        for (n3 next2 = this.f60381j; next2 != null; next2 = next2.getNext()) {
            int indexOfPeriod2 = timeline.getIndexOfPeriod(next2.f60130b);
            if (indexOfPeriod2 != -1 && timeline.getPeriod(indexOfPeriod2, this.f60372a).f57650c == i10) {
                return next2.f60136h.f60149a.f60803d;
            }
        }
        long jY = y(obj);
        if (jY != -1) {
            return jY;
        }
        long j10 = this.f60377f;
        this.f60377f = 1 + j10;
        if (this.f60381j == null) {
            this.f60387p = obj;
            this.f60388q = j10;
        }
        return j10;
    }

    private long y(Object obj) {
        for (int i10 = 0; i10 < this.f60389r.size(); i10++) {
            n3 n3Var = (n3) this.f60389r.get(i10);
            if (n3Var.f60130b.equals(obj)) {
                return n3Var.f60136h.f60149a.f60803d;
            }
        }
        return -1L;
    }

    private int z(Timeline timeline) {
        n3 next = this.f60381j;
        if (next == null) {
            return 0;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(next.f60130b);
        while (true) {
            indexOfPeriod = timeline.getNextPeriodIndex(indexOfPeriod, this.f60372a, this.f60373b, this.f60378g, this.f60379h);
            while (((n3) Assertions.checkNotNull(next)).getNext() != null && !next.f60136h.f60156h) {
                next = next.getNext();
            }
            n3 next2 = next.getNext();
            if (indexOfPeriod == -1 || next2 == null || timeline.getIndexOfPeriod(next2.f60130b) != indexOfPeriod) {
                break;
            }
            next = next2;
        }
        int iRemoveAfter = removeAfter(next);
        next.f60136h = getUpdatedMediaPeriodInfo(timeline, next.f60136h);
        return iRemoveAfter;
    }

    @Nullable
    public n3 advancePlayingPeriod() {
        n3 n3Var = this.f60381j;
        if (n3Var == null) {
            return null;
        }
        if (n3Var == this.f60382k) {
            this.f60382k = n3Var.getNext();
        }
        n3 n3Var2 = this.f60381j;
        if (n3Var2 == this.f60383l) {
            this.f60383l = n3Var2.getNext();
        }
        this.f60381j.release();
        int i10 = this.f60386o - 1;
        this.f60386o = i10;
        if (i10 == 0) {
            this.f60384m = null;
            n3 n3Var3 = this.f60381j;
            this.f60387p = n3Var3.f60130b;
            this.f60388q = n3Var3.f60136h.f60149a.f60803d;
        }
        this.f60381j = this.f60381j.getNext();
        t();
        return this.f60381j;
    }

    public n3 advancePrewarmingPeriod() {
        this.f60383l = ((n3) Assertions.checkStateNotNull(this.f60383l)).getNext();
        t();
        return (n3) Assertions.checkStateNotNull(this.f60383l);
    }

    public n3 advanceReadingPeriod() {
        n3 n3Var = this.f60383l;
        n3 n3Var2 = this.f60382k;
        if (n3Var == n3Var2) {
            this.f60383l = ((n3) Assertions.checkStateNotNull(n3Var2)).getNext();
        }
        this.f60382k = ((n3) Assertions.checkStateNotNull(this.f60382k)).getNext();
        t();
        return (n3) Assertions.checkStateNotNull(this.f60382k);
    }

    public void clear() {
        if (this.f60386o == 0) {
            return;
        }
        n3 next = (n3) Assertions.checkStateNotNull(this.f60381j);
        this.f60387p = next.f60130b;
        this.f60388q = next.f60136h.f60149a.f60803d;
        while (next != null) {
            next.release();
            next = next.getNext();
        }
        this.f60381j = null;
        this.f60384m = null;
        this.f60382k = null;
        this.f60383l = null;
        this.f60386o = 0;
        t();
    }

    public n3 enqueueNextMediaPeriodHolder(o3 o3Var) {
        n3 n3Var = this.f60384m;
        long rendererOffset = n3Var == null ? MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : (n3Var.getRendererOffset() + this.f60384m.f60136h.f60153e) - o3Var.f60150b;
        n3 n3VarV = v(o3Var);
        if (n3VarV == null) {
            n3VarV = this.f60376e.create(o3Var, rendererOffset);
        } else {
            n3VarV.f60136h = o3Var;
            n3VarV.setRendererOffset(rendererOffset);
        }
        n3 n3Var2 = this.f60384m;
        if (n3Var2 != null) {
            n3Var2.setNext(n3VarV);
        } else {
            this.f60381j = n3VarV;
            this.f60382k = n3VarV;
            this.f60383l = n3VarV;
        }
        this.f60387p = null;
        this.f60384m = n3VarV;
        this.f60386o++;
        t();
        return n3VarV;
    }

    @Nullable
    public n3 getLoadingPeriod() {
        return this.f60384m;
    }

    @Nullable
    public o3 getNextMediaPeriodInfo(long j10, PlaybackInfo playbackInfo) {
        n3 n3Var = this.f60384m;
        return n3Var == null ? e(playbackInfo) : g(playbackInfo.f58569a, n3Var, j10);
    }

    @Nullable
    public n3 getPlayingPeriod() {
        return this.f60381j;
    }

    @Nullable
    public n3 getPreloadHolderByMediaPeriod(io.bidmachine.media3.exoplayer.source.y yVar) {
        for (int i10 = 0; i10 < this.f60389r.size(); i10++) {
            n3 n3Var = (n3) this.f60389r.get(i10);
            if (n3Var.f60129a == yVar) {
                return n3Var;
            }
        }
        return null;
    }

    @Nullable
    public n3 getPreloadingPeriod() {
        return this.f60385n;
    }

    @Nullable
    public n3 getPrewarmingPeriod() {
        return this.f60383l;
    }

    @Nullable
    public n3 getReadingPeriod() {
        return this.f60382k;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.bidmachine.media3.exoplayer.o3 getUpdatedMediaPeriodInfo(io.bidmachine.media3.common.Timeline r20, io.bidmachine.media3.exoplayer.o3 r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            io.bidmachine.media3.exoplayer.source.z$b r3 = r2.f60149a
            boolean r13 = r0.o(r3)
            boolean r14 = r0.q(r1, r3)
            boolean r15 = r0.p(r1, r3, r13)
            io.bidmachine.media3.exoplayer.source.z$b r4 = r2.f60149a
            java.lang.Object r4 = r4.f60800a
            io.bidmachine.media3.common.Timeline$Period r5 = r0.f60372a
            r1.getPeriodByUid(r4, r5)
            boolean r1 = r3.isAd()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = -1
            if (r1 != 0) goto L35
            int r1 = r3.f60804e
            if (r1 != r6) goto L2e
            goto L35
        L2e:
            io.bidmachine.media3.common.Timeline$Period r7 = r0.f60372a
            long r7 = r7.getAdGroupTimeUs(r1)
            goto L36
        L35:
            r7 = r4
        L36:
            boolean r1 = r3.isAd()
            if (r1 == 0) goto L48
            io.bidmachine.media3.common.Timeline$Period r1 = r0.f60372a
            int r4 = r3.f60801b
            int r5 = r3.f60802c
            long r4 = r1.getAdDurationUs(r4, r5)
        L46:
            r9 = r4
            goto L5c
        L48:
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 == 0) goto L55
            r4 = -9223372036854775808
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 != 0) goto L53
            goto L55
        L53:
            r9 = r7
            goto L5c
        L55:
            io.bidmachine.media3.common.Timeline$Period r1 = r0.f60372a
            long r4 = r1.getDurationUs()
            goto L46
        L5c:
            boolean r1 = r3.isAd()
            if (r1 == 0) goto L6c
            io.bidmachine.media3.common.Timeline$Period r1 = r0.f60372a
            int r4 = r3.f60801b
            boolean r1 = r1.isServerSideInsertedAdGroup(r4)
        L6a:
            r12 = r1
            goto L7c
        L6c:
            int r1 = r3.f60804e
            if (r1 == r6) goto L7a
            io.bidmachine.media3.common.Timeline$Period r4 = r0.f60372a
            boolean r1 = r4.isServerSideInsertedAdGroup(r1)
            if (r1 == 0) goto L7a
            r1 = 1
            goto L6a
        L7a:
            r1 = 0
            goto L6a
        L7c:
            io.bidmachine.media3.exoplayer.o3 r16 = new io.bidmachine.media3.exoplayer.o3
            long r4 = r2.f60150b
            r17 = r14
            r18 = r15
            long r14 = r2.f60151c
            boolean r11 = r2.f60154f
            r1 = r16
            r2 = r3
            r3 = r4
            r5 = r14
            r14 = r17
            r15 = r18
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14, r15)
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.q3.getUpdatedMediaPeriodInfo(io.bidmachine.media3.common.Timeline, io.bidmachine.media3.exoplayer.o3):io.bidmachine.media3.exoplayer.o3");
    }

    public void invalidatePreloadPool(Timeline timeline) {
        n3 n3Var;
        if (this.f60380i.f58490a == -9223372036854775807L || (n3Var = this.f60384m) == null) {
            releasePreloadPool();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair pairD = d(timeline, n3Var.f60136h.f60149a.f60800a, 0L);
        if (pairD != null && !timeline.getWindow(timeline.getPeriodByUid(pairD.first, this.f60372a).f57650c, this.f60373b).isLive()) {
            long jY = y(pairD.first);
            if (jY == -1) {
                jY = this.f60377f;
                this.f60377f = 1 + jY;
            }
            o3 o3VarL = l(timeline, pairD.first, ((Long) pairD.second).longValue(), jY);
            n3 n3VarV = v(o3VarL);
            if (n3VarV == null) {
                n3VarV = this.f60376e.create(o3VarL, (n3Var.getRendererOffset() + n3Var.f60136h.f60153e) - o3VarL.f60150b);
            }
            arrayList.add(n3VarV);
        }
        u(arrayList);
    }

    public boolean isLoading(io.bidmachine.media3.exoplayer.source.y yVar) {
        n3 n3Var = this.f60384m;
        return n3Var != null && n3Var.f60129a == yVar;
    }

    public boolean isPreloading(io.bidmachine.media3.exoplayer.source.y yVar) {
        n3 n3Var = this.f60385n;
        return n3Var != null && n3Var.f60129a == yVar;
    }

    public void maybeUpdatePreloadMediaPeriodHolder() {
        n3 n3Var = this.f60385n;
        if (n3Var == null || n3Var.isFullyPreloaded()) {
            this.f60385n = null;
            for (int i10 = 0; i10 < this.f60389r.size(); i10++) {
                n3 n3Var2 = (n3) this.f60389r.get(i10);
                if (!n3Var2.isFullyPreloaded()) {
                    this.f60385n = n3Var2;
                    return;
                }
            }
        }
    }

    public void reevaluateBuffer(long j10) {
        n3 n3Var = this.f60384m;
        if (n3Var != null) {
            n3Var.reevaluateBuffer(j10);
        }
    }

    public void releasePreloadPool() {
        if (this.f60389r.isEmpty()) {
            return;
        }
        u(new ArrayList());
    }

    public int removeAfter(n3 n3Var) {
        Assertions.checkStateNotNull(n3Var);
        int i10 = 0;
        if (n3Var.equals(this.f60384m)) {
            return 0;
        }
        this.f60384m = n3Var;
        while (n3Var.getNext() != null) {
            n3Var = (n3) Assertions.checkNotNull(n3Var.getNext());
            if (n3Var == this.f60382k) {
                n3 n3Var2 = this.f60381j;
                this.f60382k = n3Var2;
                this.f60383l = n3Var2;
                i10 = 3;
            }
            if (n3Var == this.f60383l) {
                this.f60383l = this.f60382k;
                i10 |= 2;
            }
            n3Var.release();
            this.f60386o--;
        }
        ((n3) Assertions.checkNotNull(this.f60384m)).setNext(null);
        t();
        return i10;
    }

    public z.b resolveMediaPeriodIdForAds(Timeline timeline, Object obj, long j10) {
        return w(timeline, obj, j10, x(timeline, obj), this.f60373b, this.f60372a);
    }

    public z.b resolveMediaPeriodIdForAdsAfterPeriodPositionChange(Timeline timeline, Object obj, long j10) {
        long jX = x(timeline, obj);
        timeline.getPeriodByUid(obj, this.f60372a);
        timeline.getWindow(this.f60372a.f57650c, this.f60373b);
        boolean z10 = false;
        for (int indexOfPeriod = timeline.getIndexOfPeriod(obj); indexOfPeriod >= this.f60373b.f57678n; indexOfPeriod--) {
            timeline.getPeriod(indexOfPeriod, this.f60372a, true);
            boolean z11 = this.f60372a.getAdGroupCount() > 0;
            z10 |= z11;
            Timeline.Period period = this.f60372a;
            if (period.getAdGroupIndexForPositionUs(period.f57651d) != -1) {
                obj = Assertions.checkNotNull(this.f60372a.f57649b);
            }
            if (z10 && (!z11 || this.f60372a.f57651d != 0)) {
                break;
            }
        }
        return w(timeline, obj, j10, jX, this.f60373b, this.f60372a);
    }

    public boolean shouldLoadNextMediaPeriod() {
        n3 n3Var = this.f60384m;
        return n3Var == null || (!n3Var.f60136h.f60158j && n3Var.isFullyBuffered() && this.f60384m.f60136h.f60153e != -9223372036854775807L && this.f60386o < 100);
    }

    public void updatePreloadConfiguration(Timeline timeline, ExoPlayer.c cVar) {
        this.f60380i = cVar;
        invalidatePreloadPool(timeline);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
    
        return removeAfter(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int updateQueuedPeriods(io.bidmachine.media3.common.Timeline r9, long r10, long r12, long r14) {
        /*
            r8 = this;
            io.bidmachine.media3.exoplayer.n3 r0 = r8.f60381j
            r1 = 0
        L3:
            r2 = 0
            if (r0 == 0) goto L86
            io.bidmachine.media3.exoplayer.o3 r3 = r0.f60136h
            if (r1 != 0) goto Lf
            io.bidmachine.media3.exoplayer.o3 r1 = r8.getUpdatedMediaPeriodInfo(r9, r3)
            goto L1e
        Lf:
            io.bidmachine.media3.exoplayer.o3 r4 = r8.g(r9, r1, r10)
            if (r4 == 0) goto L81
            boolean r5 = r8.c(r3, r4)
            if (r5 != 0) goto L1d
            goto L81
        L1d:
            r1 = r4
        L1e:
            long r4 = r3.f60151c
            io.bidmachine.media3.exoplayer.o3 r4 = r1.copyWithRequestedContentPositionUs(r4)
            r0.f60136h = r4
            long r3 = r3.f60153e
            long r5 = r1.f60153e
            boolean r3 = b(r3, r5)
            if (r3 != 0) goto L79
            r0.updateClipping()
            long r9 = r1.f60153e
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r11 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r11 != 0) goto L44
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L48
        L44:
            long r9 = r0.toRendererTime(r9)
        L48:
            io.bidmachine.media3.exoplayer.n3 r11 = r8.f60382k
            r1 = 1
            r3 = -9223372036854775808
            if (r0 != r11) goto L5f
            io.bidmachine.media3.exoplayer.o3 r11 = r0.f60136h
            boolean r11 = r11.f60155g
            if (r11 != 0) goto L5f
            int r11 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r11 == 0) goto L5d
            int r11 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r11 < 0) goto L5f
        L5d:
            r11 = r1
            goto L60
        L5f:
            r11 = r2
        L60:
            io.bidmachine.media3.exoplayer.n3 r12 = r8.f60383l
            if (r0 != r12) goto L6d
            int r12 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r12 == 0) goto L6c
            int r9 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r9 < 0) goto L6d
        L6c:
            r2 = r1
        L6d:
            int r9 = r8.removeAfter(r0)
            if (r9 == 0) goto L74
            return r9
        L74:
            if (r2 == 0) goto L78
            r11 = r11 | 2
        L78:
            return r11
        L79:
            io.bidmachine.media3.exoplayer.n3 r1 = r0.getNext()
            r7 = r1
            r1 = r0
            r0 = r7
            goto L3
        L81:
            int r9 = r8.removeAfter(r1)
            return r9
        L86:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.q3.updateQueuedPeriods(io.bidmachine.media3.common.Timeline, long, long, long):int");
    }

    public int updateRepeatMode(Timeline timeline, int i10) {
        this.f60378g = i10;
        return z(timeline);
    }

    public int updateShuffleModeEnabled(Timeline timeline, boolean z10) {
        this.f60379h = z10;
        return z(timeline);
    }
}
