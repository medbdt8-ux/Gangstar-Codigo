package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.m4;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class MergingMediaSource extends e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final MediaItem f23615v = new MediaItem.c().setMediaId("MergingMediaSource").build();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f23616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f23617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final w[] f23618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s3[] f23619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayList f23620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final g f23621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f23622q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m4 f23623r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f23624s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long[][] f23625t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private IllegalMergeException f23626u;

    public static final class IllegalMergeException extends IOException {
        public final int reason;

        public IllegalMergeException(int i10) {
            this.reason = i10;
        }
    }

    private static final class a extends q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long[] f23627e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long[] f23628f;

        public a(s3 s3Var, Map<Object, Long> map) {
            super(s3Var);
            int windowCount = s3Var.getWindowCount();
            this.f23628f = new long[s3Var.getWindowCount()];
            s3.d dVar = new s3.d();
            for (int i10 = 0; i10 < windowCount; i10++) {
                this.f23628f[i10] = s3Var.getWindow(i10, dVar).f23575o;
            }
            int periodCount = s3Var.getPeriodCount();
            this.f23627e = new long[periodCount];
            s3.b bVar = new s3.b();
            for (int i11 = 0; i11 < periodCount; i11++) {
                s3Var.getPeriod(i11, bVar, true);
                long jLongValue = ((Long) Assertions.checkNotNull(map.get(bVar.f23548b))).longValue();
                long[] jArr = this.f23627e;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f23550e : jLongValue;
                jArr[i11] = jLongValue;
                long j10 = bVar.f23550e;
                if (j10 != -9223372036854775807L) {
                    long[] jArr2 = this.f23628f;
                    int i12 = bVar.f23549c;
                    jArr2[i12] = jArr2[i12] - (j10 - jLongValue);
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public s3.b getPeriod(int i10, s3.b bVar, boolean z10) {
            super.getPeriod(i10, bVar, z10);
            bVar.f23550e = this.f23627e[i10];
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.google.android.exoplayer2.s3.d getWindow(int r5, com.google.android.exoplayer2.s3.d r6, long r7) {
            /*
                r4 = this;
                super.getWindow(r5, r6, r7)
                long[] r7 = r4.f23628f
                r0 = r7[r5]
                r6.f23575o = r0
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r5 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r5 == 0) goto L1e
                long r2 = r6.f23574n
                int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r5 != 0) goto L19
                goto L1e
            L19:
                long r7 = java.lang.Math.min(r2, r0)
                goto L20
            L1e:
                long r7 = r6.f23574n
            L20:
                r6.f23574n = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.MergingMediaSource.a.getWindow(int, com.google.android.exoplayer2.s3$d, long):com.google.android.exoplayer2.s3$d");
        }
    }

    public MergingMediaSource(w... wVarArr) {
        this(false, wVarArr);
    }

    private void r() {
        s3.b bVar = new s3.b();
        for (int i10 = 0; i10 < this.f23624s; i10++) {
            long j10 = -this.f23619n[0].getPeriod(i10, bVar).getPositionInWindowUs();
            int i11 = 1;
            while (true) {
                s3[] s3VarArr = this.f23619n;
                if (i11 < s3VarArr.length) {
                    this.f23625t[i10][i11] = j10 - (-s3VarArr[i11].getPeriod(i10, bVar).getPositionInWindowUs());
                    i11++;
                }
            }
        }
    }

    private void u() {
        s3[] s3VarArr;
        s3.b bVar = new s3.b();
        for (int i10 = 0; i10 < this.f23624s; i10++) {
            int i11 = 0;
            long j10 = Long.MIN_VALUE;
            while (true) {
                s3VarArr = this.f23619n;
                if (i11 >= s3VarArr.length) {
                    break;
                }
                long durationUs = s3VarArr[i11].getPeriod(i10, bVar).getDurationUs();
                if (durationUs != -9223372036854775807L) {
                    long j11 = durationUs + this.f23625t[i10][i11];
                    if (j10 == Long.MIN_VALUE || j11 < j10) {
                        j10 = j11;
                    }
                }
                i11++;
            }
            Object uidOfPeriod = s3VarArr[0].getUidOfPeriod(i10);
            this.f23622q.put(uidOfPeriod, Long.valueOf(j10));
            Iterator<Object> it = this.f23623r.get(uidOfPeriod).iterator();
            while (it.hasNext()) {
                ((c) it.next()).updateClipping(0L, j10);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public u createPeriod(w.b bVar, f3.b bVar2, long j10) {
        int length = this.f23618m.length;
        u[] uVarArr = new u[length];
        int indexOfPeriod = this.f23619n[0].getIndexOfPeriod(bVar.f23924a);
        for (int i10 = 0; i10 < length; i10++) {
            uVarArr[i10] = this.f23618m[i10].createPeriod(bVar.copyWithPeriodUid(this.f23619n[i10].getUidOfPeriod(indexOfPeriod)), bVar2, j10 - this.f23625t[indexOfPeriod][i10]);
        }
        f0 f0Var = new f0(this.f23621p, this.f23625t[indexOfPeriod], uVarArr);
        if (!this.f23617l) {
            return f0Var;
        }
        c cVar = new c(f0Var, true, 0L, ((Long) Assertions.checkNotNull((Long) this.f23622q.get(bVar.f23924a))).longValue());
        this.f23623r.put(bVar.f23924a, cVar);
        return cVar;
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    @Nullable
    public /* bridge */ /* synthetic */ s3 getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public MediaItem getMediaItem() {
        w[] wVarArr = this.f23618m;
        return wVarArr.length > 0 ? wVarArr[0].getMediaItem() : f23615v;
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a
    protected void i(f3.r rVar) {
        super.i(rVar);
        for (int i10 = 0; i10 < this.f23618m.length; i10++) {
            q(Integer.valueOf(i10), this.f23618m[i10]);
        }
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        IllegalMergeException illegalMergeException = this.f23626u;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void releasePeriod(u uVar) {
        if (this.f23617l) {
            c cVar = (c) uVar;
            Iterator<Map.Entry<Object, Object>> it = this.f23623r.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, Object> next = it.next();
                if (((c) next.getValue()).equals(cVar)) {
                    this.f23623r.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            uVar = cVar.f23701a;
        }
        f0 f0Var = (f0) uVar;
        int i10 = 0;
        while (true) {
            w[] wVarArr = this.f23618m;
            if (i10 >= wVarArr.length) {
                return;
            }
            wVarArr[i10].releasePeriod(f0Var.getChildPeriod(i10));
            i10++;
        }
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a
    protected void releaseSourceInternal() {
        super.releaseSourceInternal();
        Arrays.fill(this.f23619n, (Object) null);
        this.f23624s = -1;
        this.f23626u = null;
        this.f23620o.clear();
        Collections.addAll(this.f23620o, this.f23618m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.e
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public w.b l(Integer num, w.b bVar) {
        if (num.intValue() == 0) {
            return bVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.e
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void o(Integer num, w wVar, s3 s3Var) {
        if (this.f23626u != null) {
            return;
        }
        if (this.f23624s == -1) {
            this.f23624s = s3Var.getPeriodCount();
        } else if (s3Var.getPeriodCount() != this.f23624s) {
            this.f23626u = new IllegalMergeException(0);
            return;
        }
        if (this.f23625t.length == 0) {
            this.f23625t = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f23624s, this.f23619n.length);
        }
        this.f23620o.remove(wVar);
        this.f23619n[num.intValue()] = s3Var;
        if (this.f23620o.isEmpty()) {
            if (this.f23616k) {
                r();
            }
            s3 aVar = this.f23619n[0];
            if (this.f23617l) {
                u();
                aVar = new a(aVar, this.f23622q);
            }
            j(aVar);
        }
    }

    public MergingMediaSource(boolean z10, w... wVarArr) {
        this(z10, false, wVarArr);
    }

    public MergingMediaSource(boolean z10, boolean z11, w... wVarArr) {
        this(z10, z11, new h(), wVarArr);
    }

    public MergingMediaSource(boolean z10, boolean z11, g gVar, w... wVarArr) {
        this.f23616k = z10;
        this.f23617l = z11;
        this.f23618m = wVarArr;
        this.f23621p = gVar;
        this.f23620o = new ArrayList(Arrays.asList(wVarArr));
        this.f23624s = -1;
        this.f23619n = new s3[wVarArr.length];
        this.f23625t = new long[0][];
        this.f23622q = new HashMap();
        this.f23623r = MultimapBuilder.hashKeys().arrayListValues().build();
    }
}
