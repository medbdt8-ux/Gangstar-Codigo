package io.bidmachine.media3.exoplayer.trackselection;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.work.WorkRequest;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.e4;
import com.ironsource.U2;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.trackselection.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.b f60916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f60917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f60918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f60919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f60920m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f60921n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f60922o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f60923p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ImmutableList f60924q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.f f60925r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f60926s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f60927t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f60928u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f60929v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a8.m f60930w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f60931x;

    /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.trackselection.a$a, reason: collision with other inner class name */
    public static final class C0848a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f60932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f60933b;

        public C0848a(long j10, long j11) {
            this.f60932a = j10;
            this.f60933b = j11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0848a)) {
                return false;
            }
            C0848a c0848a = (C0848a) obj;
            return this.f60932a == c0848a.f60932a && this.f60933b == c0848a.f60933b;
        }

        public int hashCode() {
            return (((int) this.f60932a) * 31) + ((int) this.f60933b);
        }
    }

    public static class b implements t.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f60935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f60936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f60937d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f60938e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f60939f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f60940g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.f f60941h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        protected a a(TrackGroup trackGroup, int[] iArr, int i10, io.bidmachine.media3.exoplayer.upstream.b bVar, ImmutableList immutableList) {
            return new a(trackGroup, iArr, i10, bVar, this.f60934a, this.f60935b, this.f60936c, this.f60937d, this.f60938e, this.f60939f, this.f60940g, immutableList, this.f60941h);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.bidmachine.media3.exoplayer.trackselection.t.b
        public final t[] createTrackSelections(t.a[] aVarArr, io.bidmachine.media3.exoplayer.upstream.b bVar, z.b bVar2, Timeline timeline) {
            ImmutableList immutableListG = a.g(aVarArr);
            t[] tVarArr = new t[aVarArr.length];
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                t.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f60965b;
                    if (iArr.length != 0) {
                        tVarArr[i10] = iArr.length == 1 ? new u(aVar.f60964a, iArr[0], aVar.f60966c) : a(aVar.f60964a, iArr, aVar.f60966c, bVar, (ImmutableList) immutableListG.get(i10));
                    }
                }
            }
            return tVarArr;
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, f10, 0.75f, io.bidmachine.media3.common.util.f.f58065a);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10) {
            this(i10, i11, i12, i13, i14, f10, 0.75f, io.bidmachine.media3.common.util.f.f58065a);
        }

        public b(int i10, int i11, int i12, float f10, float f11, io.bidmachine.media3.common.util.f fVar) {
            this(i10, i11, i12, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, f10, f11, fVar);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, io.bidmachine.media3.common.util.f fVar) {
            this.f60934a = i10;
            this.f60935b = i11;
            this.f60936c = i12;
            this.f60937d = i13;
            this.f60938e = i14;
            this.f60939f = f10;
            this.f60940g = f11;
            this.f60941h = fVar;
        }
    }

    public a(TrackGroup trackGroup, int[] iArr, io.bidmachine.media3.exoplayer.upstream.b bVar) {
        this(trackGroup, iArr, 0, bVar, WorkRequest.MIN_BACKOFF_MILLIS, U2.f35850h, U2.f35850h, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0.7f, 0.75f, ImmutableList.of(), io.bidmachine.media3.common.util.f.f58065a);
    }

    private static void d(List list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            ImmutableList.a aVar = (ImmutableList.a) list.get(i10);
            if (aVar != null) {
                aVar.add((Object) new C0848a(j10, jArr[i10]));
            }
        }
    }

    private int f(long j10, long j11) {
        long jH = h(j11);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f60943b; i11++) {
            if (j10 == Long.MIN_VALUE || !isTrackExcluded(i11, j10)) {
                Format format = getFormat(i11);
                if (e(format, format.f57304j, jH)) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList g(t.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (t.a aVar : aVarArr) {
            if (aVar == null || aVar.f60965b.length <= 1) {
                arrayList.add(null);
            } else {
                ImmutableList.a aVarBuilder = ImmutableList.builder();
                aVarBuilder.add((Object) new C0848a(0L, 0L));
                arrayList.add(aVarBuilder);
            }
        }
        long[][] jArrL = l(aVarArr);
        int[] iArr = new int[jArrL.length];
        long[] jArr = new long[jArrL.length];
        for (int i10 = 0; i10 < jArrL.length; i10++) {
            long[] jArr2 = jArrL[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        d(arrayList, jArr);
        ImmutableList immutableListM = m(jArrL);
        for (int i11 = 0; i11 < immutableListM.size(); i11++) {
            int iIntValue = ((Integer) immutableListM.get(i11)).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrL[iIntValue][i12];
            d(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        d(arrayList, jArr);
        ImmutableList.a aVarBuilder2 = ImmutableList.builder();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            ImmutableList.a aVar2 = (ImmutableList.a) arrayList.get(i14);
            aVarBuilder2.add((Object) (aVar2 == null ? ImmutableList.of() : aVar2.build()));
        }
        return aVarBuilder2.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long h(long j10) {
        long jN = n(j10);
        if (this.f60924q.isEmpty()) {
            return jN;
        }
        int i10 = 1;
        while (i10 < this.f60924q.size() - 1 && ((C0848a) this.f60924q.get(i10)).f60932a < jN) {
            i10++;
        }
        C0848a c0848a = (C0848a) this.f60924q.get(i10 - 1);
        C0848a c0848a2 = (C0848a) this.f60924q.get(i10);
        long j11 = c0848a.f60932a;
        float f10 = (jN - j11) / (c0848a2.f60932a - j11);
        return c0848a.f60933b + ((long) (f10 * (c0848a2.f60933b - r2)));
    }

    private long i(List list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        a8.m mVar = (a8.m) Iterables.getLast(list);
        long j10 = mVar.f3361g;
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j11 = mVar.f3362h;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    private long k(a8.n[] nVarArr, List list) {
        int i10 = this.f60927t;
        if (i10 < nVarArr.length && nVarArr[i10].next()) {
            a8.n nVar = nVarArr[this.f60927t];
            return nVar.getChunkEndTimeUs() - nVar.getChunkStartTimeUs();
        }
        for (a8.n nVar2 : nVarArr) {
            if (nVar2.next()) {
                return nVar2.getChunkEndTimeUs() - nVar2.getChunkStartTimeUs();
            }
        }
        return i(list);
    }

    private static long[][] l(t.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            t.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f60965b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f60965b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    long j10 = aVar.f60964a.getFormat(iArr[i11]).f57304j;
                    long[] jArr2 = jArr[i10];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr2[i11] = j10;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    private static ImmutableList m(long[][] jArr) {
        e4 e4VarBuild = MultimapBuilder.treeKeys().arrayListValues().build();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    e4VarBuild.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return ImmutableList.copyOf((Collection) e4VarBuild.values());
    }

    private long n(long j10) {
        long bitrateEstimate = this.f60916i.getBitrateEstimate();
        this.f60931x = bitrateEstimate;
        long j11 = (long) (bitrateEstimate * this.f60922o);
        long timeToFirstByteEstimateUs = this.f60916i.getTimeToFirstByteEstimateUs();
        if (timeToFirstByteEstimateUs == -9223372036854775807L || j10 == -9223372036854775807L) {
            return (long) (j11 / this.f60926s);
        }
        float f10 = j10;
        return (long) ((j11 * Math.max((f10 / this.f60926s) - timeToFirstByteEstimateUs, 0.0f)) / f10);
    }

    private long o(long j10, long j11) {
        if (j10 == -9223372036854775807L) {
            return this.f60917j;
        }
        if (j11 != -9223372036854775807L) {
            j10 -= j11;
        }
        return Math.min((long) (j10 * this.f60923p), this.f60917j);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    @CallSuper
    public void disable() {
        this.f60930w = null;
    }

    protected boolean e(Format format, int i10, long j10) {
        return ((long) i10) <= j10;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    @CallSuper
    public void enable() {
        this.f60929v = -9223372036854775807L;
        this.f60930w = null;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public int evaluateQueueSize(long j10, List<? extends a8.m> list) {
        int i10;
        int i11;
        long jElapsedRealtime = this.f60925r.elapsedRealtime();
        if (!p(jElapsedRealtime, list)) {
            return list.size();
        }
        this.f60929v = jElapsedRealtime;
        this.f60930w = list.isEmpty() ? null : (a8.m) Iterables.getLast(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long playoutDurationForMediaDuration = Util.getPlayoutDurationForMediaDuration(list.get(size - 1).f3361g - j10, this.f60926s);
        long j11 = j();
        if (playoutDurationForMediaDuration < j11) {
            return size;
        }
        Format format = getFormat(f(jElapsedRealtime, i(list)));
        for (int i12 = 0; i12 < size; i12++) {
            a8.m mVar = list.get(i12);
            Format format2 = mVar.f3358d;
            if (Util.getPlayoutDurationForMediaDuration(mVar.f3361g - j10, this.f60926s) >= j11 && format2.f57304j < format.f57304j && (i10 = format2.f57317w) != -1 && i10 <= this.f60921n && (i11 = format2.f57316v) != -1 && i11 <= this.f60920m && i10 < format.f57317w) {
                return i12;
            }
        }
        return size;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public long getLatestBitrateEstimate() {
        return this.f60931x;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public int getSelectedIndex() {
        return this.f60927t;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    @Nullable
    public Object getSelectionData() {
        return null;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public int getSelectionReason() {
        return this.f60928u;
    }

    protected long j() {
        return this.f60919l;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public void onPlaybackSpeed(float f10) {
        this.f60926s = f10;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ void onRebuffer() {
        super.onRebuffer();
    }

    protected boolean p(long j10, List list) {
        long j11 = this.f60929v;
        return j11 == -9223372036854775807L || j10 - j11 >= 1000 || !(list.isEmpty() || ((a8.m) Iterables.getLast(list)).equals(this.f60930w));
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, a8.e eVar, List list) {
        return super.shouldCancelChunkLoad(j10, eVar, list);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public void updateSelectedTrack(long j10, long j11, long j12, List<? extends a8.m> list, a8.n[] nVarArr) {
        long jElapsedRealtime = this.f60925r.elapsedRealtime();
        long jK = k(nVarArr, list);
        int i10 = this.f60928u;
        if (i10 == 0) {
            this.f60928u = 1;
            this.f60927t = f(jElapsedRealtime, jK);
            return;
        }
        int i11 = this.f60927t;
        int iIndexOf = list.isEmpty() ? -1 : indexOf(((a8.m) Iterables.getLast(list)).f3358d);
        if (iIndexOf != -1) {
            i10 = ((a8.m) Iterables.getLast(list)).f3359e;
            i11 = iIndexOf;
        }
        int iF = f(jElapsedRealtime, jK);
        if (iF != i11 && !isTrackExcluded(i11, jElapsedRealtime)) {
            Format format = getFormat(i11);
            Format format2 = getFormat(iF);
            long jO = o(j12, jK);
            int i12 = format2.f57304j;
            int i13 = format.f57304j;
            if ((i12 > i13 && j11 < jO) || (i12 < i13 && j11 >= this.f60918k)) {
                iF = i11;
            }
        }
        if (iF != i11) {
            i10 = 3;
        }
        this.f60928u = i10;
        this.f60927t = iF;
    }

    protected a(TrackGroup trackGroup, int[] iArr, int i10, io.bidmachine.media3.exoplayer.upstream.b bVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List list, io.bidmachine.media3.common.util.f fVar) {
        io.bidmachine.media3.exoplayer.upstream.b bVar2;
        long j13;
        super(trackGroup, iArr, i10);
        if (j12 < j10) {
            Log.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            bVar2 = bVar;
            j13 = j10;
        } else {
            bVar2 = bVar;
            j13 = j12;
        }
        this.f60916i = bVar2;
        this.f60917j = j10 * 1000;
        this.f60918k = j11 * 1000;
        this.f60919l = j13 * 1000;
        this.f60920m = i11;
        this.f60921n = i12;
        this.f60922o = f10;
        this.f60923p = f11;
        this.f60924q = ImmutableList.copyOf((Collection) list);
        this.f60925r = fVar;
        this.f60926s = 1.0f;
        this.f60928u = 0;
        this.f60929v = -9223372036854775807L;
        this.f60931x = -2147483647L;
    }
}
