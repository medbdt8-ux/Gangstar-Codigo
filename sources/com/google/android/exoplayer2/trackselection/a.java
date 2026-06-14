package com.google.android.exoplayer2.trackselection;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.trackselection.q;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.e4;
import com.ironsource.U2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.b f24340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f24341i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f24342j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f24343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f24344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f24345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f24346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f24347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ImmutableList f24348p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.b f24349q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f24350r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24351s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f24352t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f24353u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private y2.b f24354v;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.trackselection.a$a, reason: collision with other inner class name */
    public static final class C0315a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f24355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f24356b;

        public C0315a(long j10, long j11) {
            this.f24355a = j10;
            this.f24356b = j11;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0315a)) {
                return false;
            }
            C0315a c0315a = (C0315a) obj;
            return this.f24355a == c0315a.f24355a && this.f24356b == c0315a.f24356b;
        }

        public int hashCode() {
            return (((int) this.f24355a) * 31) + ((int) this.f24356b);
        }
    }

    public static class b implements q.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f24358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f24359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f24360d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f24361e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f24362f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f24363g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.b f24364h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        protected a a(z0 z0Var, int[] iArr, int i10, com.google.android.exoplayer2.upstream.b bVar, ImmutableList immutableList) {
            return new a(z0Var, iArr, i10, bVar, this.f24357a, this.f24358b, this.f24359c, this.f24360d, this.f24361e, this.f24362f, this.f24363g, immutableList, this.f24364h);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.trackselection.q.b
        public final q[] createTrackSelections(q.a[] aVarArr, com.google.android.exoplayer2.upstream.b bVar, w.b bVar2, s3 s3Var) {
            ImmutableList immutableListG = a.g(aVarArr);
            q[] qVarArr = new q[aVarArr.length];
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                q.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f24381b;
                    if (iArr.length != 0) {
                        qVarArr[i10] = iArr.length == 1 ? new r(aVar.f24380a, iArr[0], aVar.f24382c) : a(aVar.f24380a, iArr, aVar.f24382c, bVar, (ImmutableList) immutableListG.get(i10));
                    }
                }
            }
            return qVarArr;
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, f10, 0.75f, com.google.android.exoplayer2.util.b.f25307a);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10) {
            this(i10, i11, i12, i13, i14, f10, 0.75f, com.google.android.exoplayer2.util.b.f25307a);
        }

        public b(int i10, int i11, int i12, float f10, float f11, com.google.android.exoplayer2.util.b bVar) {
            this(i10, i11, i12, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, f10, f11, bVar);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, com.google.android.exoplayer2.util.b bVar) {
            this.f24357a = i10;
            this.f24358b = i11;
            this.f24359c = i12;
            this.f24360d = i13;
            this.f24361e = i14;
            this.f24362f = f10;
            this.f24363g = f11;
            this.f24364h = bVar;
        }
    }

    public a(z0 z0Var, int[] iArr, com.google.android.exoplayer2.upstream.b bVar) {
        this(z0Var, iArr, 0, bVar, WorkRequest.MIN_BACKOFF_MILLIS, U2.f35850h, U2.f35850h, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0.7f, 0.75f, ImmutableList.of(), com.google.android.exoplayer2.util.b.f25307a);
    }

    private static void d(List list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            ImmutableList.a aVar = (ImmutableList.a) list.get(i10);
            if (aVar != null) {
                aVar.add((Object) new C0315a(j10, jArr[i10]));
            }
        }
    }

    private int f(long j10, long j11) {
        long jH = h(j11);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f24366b; i11++) {
            if (j10 == Long.MIN_VALUE || !isBlacklisted(i11, j10)) {
                Format format = getFormat(i11);
                if (e(format, format.f21094i, jH)) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList g(q.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (q.a aVar : aVarArr) {
            if (aVar == null || aVar.f24381b.length <= 1) {
                arrayList.add(null);
            } else {
                ImmutableList.a aVarBuilder = ImmutableList.builder();
                aVarBuilder.add((Object) new C0315a(0L, 0L));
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
        if (this.f24348p.isEmpty()) {
            return jN;
        }
        int i10 = 1;
        while (i10 < this.f24348p.size() - 1 && ((C0315a) this.f24348p.get(i10)).f24355a < jN) {
            i10++;
        }
        C0315a c0315a = (C0315a) this.f24348p.get(i10 - 1);
        C0315a c0315a2 = (C0315a) this.f24348p.get(i10);
        long j11 = c0315a.f24355a;
        float f10 = (jN - j11) / (c0315a2.f24355a - j11);
        return c0315a.f24356b + ((long) (f10 * (c0315a2.f24356b - r2)));
    }

    private long i(List list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        y2.b bVar = (y2.b) Iterables.getLast(list);
        long j10 = bVar.f83296g;
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j11 = bVar.f83297h;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    private long k(y2.c[] cVarArr, List list) {
        int i10 = this.f24351s;
        if (i10 < cVarArr.length) {
            y2.c cVar = cVarArr[i10];
            throw null;
        }
        if (cVarArr.length <= 0) {
            return i(list);
        }
        y2.c cVar2 = cVarArr[0];
        throw null;
    }

    private static long[][] l(q.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            q.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f24381b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f24381b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    long j10 = aVar.f24380a.getFormat(iArr[i11]).f21094i;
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
        long bitrateEstimate = (long) (this.f24340h.getBitrateEstimate() * this.f24346n);
        long timeToFirstByteEstimateUs = this.f24340h.getTimeToFirstByteEstimateUs();
        if (timeToFirstByteEstimateUs == -9223372036854775807L || j10 == -9223372036854775807L) {
            return (long) (bitrateEstimate / this.f24350r);
        }
        float f10 = j10;
        return (long) ((bitrateEstimate * Math.max((f10 / this.f24350r) - timeToFirstByteEstimateUs, 0.0f)) / f10);
    }

    private long o(long j10, long j11) {
        if (j10 == -9223372036854775807L) {
            return this.f24341i;
        }
        if (j11 != -9223372036854775807L) {
            j10 -= j11;
        }
        return Math.min((long) (j10 * this.f24347o), this.f24341i);
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    @CallSuper
    public void disable() {
        this.f24354v = null;
    }

    protected boolean e(Format format, int i10, long j10) {
        return ((long) i10) <= j10;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    @CallSuper
    public void enable() {
        this.f24353u = -9223372036854775807L;
        this.f24354v = null;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public int evaluateQueueSize(long j10, List<? extends y2.b> list) {
        int i10;
        int i11;
        long jElapsedRealtime = this.f24349q.elapsedRealtime();
        if (!p(jElapsedRealtime, list)) {
            return list.size();
        }
        this.f24353u = jElapsedRealtime;
        this.f24354v = list.isEmpty() ? null : (y2.b) Iterables.getLast(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long playoutDurationForMediaDuration = Util.getPlayoutDurationForMediaDuration(list.get(size - 1).f83296g - j10, this.f24350r);
        long j11 = j();
        if (playoutDurationForMediaDuration < j11) {
            return size;
        }
        Format format = getFormat(f(jElapsedRealtime, i(list)));
        for (int i12 = 0; i12 < size; i12++) {
            y2.b bVar = list.get(i12);
            Format format2 = bVar.f83293d;
            if (Util.getPlayoutDurationForMediaDuration(bVar.f83296g - j10, this.f24350r) >= j11 && format2.f21094i < format.f21094i && (i10 = format2.f21104s) != -1 && i10 <= this.f24345m && (i11 = format2.f21103r) != -1 && i11 <= this.f24344l && i10 < format.f21104s) {
                return i12;
            }
        }
        return size;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public int getSelectedIndex() {
        return this.f24351s;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    @Nullable
    public Object getSelectionData() {
        return null;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public int getSelectionReason() {
        return this.f24352t;
    }

    protected long j() {
        return this.f24343k;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10) {
        super.onPlayWhenReadyChanged(z10);
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public void onPlaybackSpeed(float f10) {
        this.f24350r = f10;
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ void onRebuffer() {
        super.onRebuffer();
    }

    protected boolean p(long j10, List list) {
        long j11 = this.f24353u;
        return j11 == -9223372036854775807L || j10 - j11 >= 1000 || !(list.isEmpty() || ((y2.b) Iterables.getLast(list)).equals(this.f24354v));
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, y2.a aVar, List list) {
        return super.shouldCancelChunkLoad(j10, aVar, list);
    }

    @Override // com.google.android.exoplayer2.trackselection.c, com.google.android.exoplayer2.trackselection.q
    public void updateSelectedTrack(long j10, long j11, long j12, List<? extends y2.b> list, y2.c[] cVarArr) {
        long jElapsedRealtime = this.f24349q.elapsedRealtime();
        long jK = k(cVarArr, list);
        int i10 = this.f24352t;
        if (i10 == 0) {
            this.f24352t = 1;
            this.f24351s = f(jElapsedRealtime, jK);
            return;
        }
        int i11 = this.f24351s;
        int iIndexOf = list.isEmpty() ? -1 : indexOf(((y2.b) Iterables.getLast(list)).f83293d);
        if (iIndexOf != -1) {
            i10 = ((y2.b) Iterables.getLast(list)).f83294e;
            i11 = iIndexOf;
        }
        int iF = f(jElapsedRealtime, jK);
        if (!isBlacklisted(i11, jElapsedRealtime)) {
            Format format = getFormat(i11);
            Format format2 = getFormat(iF);
            long jO = o(j12, jK);
            int i12 = format2.f21094i;
            int i13 = format.f21094i;
            if ((i12 > i13 && j11 < jO) || (i12 < i13 && j11 >= this.f24342j)) {
                iF = i11;
            }
        }
        if (iF != i11) {
            i10 = 3;
        }
        this.f24352t = i10;
        this.f24351s = iF;
    }

    protected a(z0 z0Var, int[] iArr, int i10, com.google.android.exoplayer2.upstream.b bVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List list, com.google.android.exoplayer2.util.b bVar2) {
        com.google.android.exoplayer2.upstream.b bVar3;
        long j13;
        super(z0Var, iArr, i10);
        if (j12 < j10) {
            Log.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            bVar3 = bVar;
            j13 = j10;
        } else {
            bVar3 = bVar;
            j13 = j12;
        }
        this.f24340h = bVar3;
        this.f24341i = j10 * 1000;
        this.f24342j = j11 * 1000;
        this.f24343k = j13 * 1000;
        this.f24344l = i11;
        this.f24345m = i12;
        this.f24346n = f10;
        this.f24347o = f11;
        this.f24348p = ImmutableList.copyOf((Collection) list);
        this.f24349q = bVar2;
        this.f24350r = 1.0f;
        this.f24352t = 0;
        this.f24353u = -9223372036854775807L;
    }
}
