package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.m4;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class MergingMediaSource extends f {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final MediaItem f60460w = new MediaItem.b().setMediaId("MergingMediaSource").build();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f60461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f60462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z[] f60463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f60464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Timeline[] f60465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList f60466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h f60467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map f60468r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final m4 f60469s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f60470t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long[][] f60471u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private IllegalMergeException f60472v;

    public static final class IllegalMergeException extends IOException {
        public final int reason;

        public IllegalMergeException(int i10) {
            this.reason = i10;
        }
    }

    private static final class b extends u {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f60473f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long[] f60474g;

        public b(Timeline timeline, Map<Object, Long> map) {
            super(timeline);
            int windowCount = timeline.getWindowCount();
            this.f60474g = new long[timeline.getWindowCount()];
            Timeline.Window window = new Timeline.Window();
            for (int i10 = 0; i10 < windowCount; i10++) {
                this.f60474g[i10] = timeline.getWindow(i10, window).f57677m;
            }
            int periodCount = timeline.getPeriodCount();
            this.f60473f = new long[periodCount];
            Timeline.Period period = new Timeline.Period();
            for (int i11 = 0; i11 < periodCount; i11++) {
                timeline.getPeriod(i11, period, true);
                long jLongValue = ((Long) Assertions.checkNotNull(map.get(period.f57649b))).longValue();
                long[] jArr = this.f60473f;
                jLongValue = jLongValue == Long.MIN_VALUE ? period.f57651d : jLongValue;
                jArr[i11] = jLongValue;
                long j10 = period.f57651d;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f60474g;
                    int i12 = period.f57650c;
                    jArr2[i12] = jArr2[i12] - (j10 - jLongValue);
                }
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
            super.getPeriod(i10, period, z10);
            period.f57651d = this.f60473f[i10];
            return period;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public io.bidmachine.media3.common.Timeline.Window getWindow(int r5, io.bidmachine.media3.common.Timeline.Window r6, long r7) {
            /*
                r4 = this;
                super.getWindow(r5, r6, r7)
                long[] r7 = r4.f60474g
                r0 = r7[r5]
                r6.f57677m = r0
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r5 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r5 == 0) goto L1e
                long r2 = r6.f57676l
                int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r5 != 0) goto L19
                goto L1e
            L19:
                long r7 = java.lang.Math.min(r2, r0)
                goto L20
            L1e:
                long r7 = r6.f57676l
            L20:
                r6.f57676l = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.source.MergingMediaSource.b.getWindow(int, io.bidmachine.media3.common.Timeline$Window, long):io.bidmachine.media3.common.Timeline$Window");
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z.b f60475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f60476b;

        private c(z.b bVar, y yVar) {
            this.f60475a = bVar;
            this.f60476b = yVar;
        }
    }

    public MergingMediaSource(z... zVarArr) {
        this(false, zVarArr);
    }

    private void r() {
        Timeline.Period period = new Timeline.Period();
        for (int i10 = 0; i10 < this.f60470t; i10++) {
            long j10 = -this.f60465o[0].getPeriod(i10, period).getPositionInWindowUs();
            int i11 = 1;
            while (true) {
                Timeline[] timelineArr = this.f60465o;
                if (i11 < timelineArr.length) {
                    this.f60471u[i10][i11] = j10 - (-timelineArr[i11].getPeriod(i10, period).getPositionInWindowUs());
                    i11++;
                }
            }
        }
    }

    private void u() {
        Timeline[] timelineArr;
        Timeline.Period period = new Timeline.Period();
        for (int i10 = 0; i10 < this.f60470t; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                timelineArr = this.f60465o;
                if (i11 >= timelineArr.length) {
                    break;
                }
                long durationUs = timelineArr[i11].getPeriod(i10, period).getDurationUs();
                if (durationUs != -9223372036854775807L) {
                    long j11 = durationUs + this.f60471u[i10][i11];
                    if (j10 == Long.MIN_VALUE || j11 < j10) {
                        j10 = j11;
                    }
                }
                i11++;
            }
            Object uidOfPeriod = timelineArr[0].getUidOfPeriod(i10);
            this.f60468r.put(uidOfPeriod, Long.valueOf(j10));
            Iterator<Object> it = this.f60469s.get(uidOfPeriod).iterator();
            while (it.hasNext()) {
                ((d) it.next()).updateClipping(0L, j10);
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        z[] zVarArr = this.f60463m;
        return zVarArr.length > 0 && zVarArr[0].canUpdateMediaItem(mediaItem);
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        int length = this.f60463m.length;
        y[] yVarArr = new y[length];
        int indexOfPeriod = this.f60465o[0].getIndexOfPeriod(bVar.f60800a);
        for (int i10 = 0; i10 < length; i10++) {
            z.b bVarCopyWithPeriodUid = bVar.copyWithPeriodUid(this.f60465o[i10].getUidOfPeriod(indexOfPeriod));
            yVarArr[i10] = this.f60463m[i10].createPeriod(bVarCopyWithPeriodUid, bVar2, j10 - this.f60471u[indexOfPeriod][i10]);
            ((List) this.f60464n.get(i10)).add(new c(bVarCopyWithPeriodUid, yVarArr[i10]));
        }
        k0 k0Var = new k0(this.f60467q, this.f60471u[indexOfPeriod], yVarArr);
        if (!this.f60462l) {
            return k0Var;
        }
        d dVar = new d(k0Var, false, 0L, ((Long) Assertions.checkNotNull((Long) this.f60468r.get(bVar.f60800a))).longValue());
        this.f60469s.put(bVar.f60800a, dVar);
        return dVar;
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public MediaItem getMediaItem() {
        z[] zVarArr = this.f60463m;
        return zVarArr.length > 0 ? zVarArr[0].getMediaItem() : f60460w;
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a
    protected void i(p7.i iVar) {
        super.i(iVar);
        for (int i10 = 0; i10 < this.f60463m.length; i10++) {
            q(Integer.valueOf(i10), this.f60463m[i10]);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        IllegalMergeException illegalMergeException = this.f60472v;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        if (this.f60462l) {
            d dVar = (d) yVar;
            Iterator<Map.Entry<Object, Object>> it = this.f60469s.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, Object> next = it.next();
                if (((d) next.getValue()).equals(dVar)) {
                    this.f60469s.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            yVar = dVar.f60574a;
        }
        k0 k0Var = (k0) yVar;
        for (int i10 = 0; i10 < this.f60463m.length; i10++) {
            List list = (List) this.f60464n.get(i10);
            int i11 = 0;
            while (true) {
                if (i11 >= list.size()) {
                    break;
                }
                if (((c) list.get(i11)).f60476b.equals(yVar)) {
                    list.remove(i11);
                    break;
                }
                i11++;
            }
            this.f60463m[i10].releasePeriod(k0Var.getChildPeriod(i10));
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a
    protected void releaseSourceInternal() {
        super.releaseSourceInternal();
        Arrays.fill(this.f60465o, (Object) null);
        this.f60470t = -1;
        this.f60472v = null;
        this.f60466p.clear();
        Collections.addAll(this.f60466p, this.f60463m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.media3.exoplayer.source.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public z.b l(Integer num, z.b bVar) {
        List list = (List) this.f60464n.get(num.intValue());
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((c) list.get(i10)).f60475a.equals(bVar)) {
                return ((c) ((List) this.f60464n.get(0)).get(i10)).f60475a;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.media3.exoplayer.source.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void o(Integer num, z zVar, Timeline timeline) {
        if (this.f60472v != null) {
            return;
        }
        if (this.f60470t == -1) {
            this.f60470t = timeline.getPeriodCount();
        } else if (timeline.getPeriodCount() != this.f60470t) {
            this.f60472v = new IllegalMergeException(0);
            return;
        }
        if (this.f60471u.length == 0) {
            this.f60471u = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f60470t, this.f60465o.length);
        }
        this.f60466p.remove(zVar);
        this.f60465o[num.intValue()] = timeline;
        if (this.f60466p.isEmpty()) {
            if (this.f60461k) {
                r();
            }
            Timeline bVar = this.f60465o[0];
            if (this.f60462l) {
                u();
                bVar = new b(bVar, this.f60468r);
            }
            j(bVar);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void updateMediaItem(MediaItem mediaItem) {
        this.f60463m[0].updateMediaItem(mediaItem);
    }

    public MergingMediaSource(boolean z10, z... zVarArr) {
        this(z10, false, zVarArr);
    }

    public MergingMediaSource(boolean z10, boolean z11, z... zVarArr) {
        this(z10, z11, new i(), zVarArr);
    }

    public MergingMediaSource(boolean z10, boolean z11, h hVar, z... zVarArr) {
        this.f60461k = z10;
        this.f60462l = z11;
        this.f60463m = zVarArr;
        this.f60467q = hVar;
        this.f60466p = new ArrayList(Arrays.asList(zVarArr));
        this.f60470t = -1;
        this.f60464n = new ArrayList(zVarArr.length);
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            this.f60464n.add(new ArrayList());
        }
        this.f60465o = new Timeline[zVarArr.length];
        this.f60471u = new long[0][];
        this.f60468r = new HashMap();
        this.f60469s = MultimapBuilder.hashKeys().arrayListValues().build();
    }
}
