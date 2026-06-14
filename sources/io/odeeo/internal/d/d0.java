package io.odeeo.internal.d;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.MediaPeriodQueue;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.w0.h1;

/* JADX INFO: loaded from: classes10.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0.b f70934a = new y0.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0.d f70935b = new y0.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.e.a f70936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f70937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f70938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f70939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f70940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public b0 f70941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public b0 f70942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public b0 f70943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f70944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public Object f70945l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f70946m;

    public d0(@Nullable io.odeeo.internal.e.a aVar, Handler handler) {
        this.f70936c = aVar;
        this.f70937d = handler;
    }

    @Nullable
    public b0 advancePlayingPeriod() {
        b0 b0Var = this.f70941h;
        if (b0Var == null) {
            return null;
        }
        if (b0Var == this.f70942i) {
            this.f70942i = b0Var.getNext();
        }
        this.f70941h.release();
        int i10 = this.f70944k - 1;
        this.f70944k = i10;
        if (i10 == 0) {
            this.f70943j = null;
            b0 b0Var2 = this.f70941h;
            this.f70945l = b0Var2.f70895b;
            this.f70946m = b0Var2.f70899f.f70924a.f70667d;
        }
        this.f70941h = this.f70941h.getNext();
        a();
        return this.f70941h;
    }

    public b0 advanceReadingPeriod() {
        b0 b0Var = this.f70942i;
        io.odeeo.internal.s0.a.checkState((b0Var == null || b0Var.getNext() == null) ? false : true);
        this.f70942i = this.f70942i.getNext();
        a();
        return this.f70942i;
    }

    public void clear() {
        if (this.f70944k == 0) {
            return;
        }
        b0 next = (b0) io.odeeo.internal.s0.a.checkStateNotNull(this.f70941h);
        this.f70945l = next.f70895b;
        this.f70946m = next.f70899f.f70924a.f70667d;
        while (next != null) {
            next.release();
            next = next.getNext();
        }
        this.f70941h = null;
        this.f70943j = null;
        this.f70942i = null;
        this.f70944k = 0;
        a();
    }

    public b0 enqueueNextMediaPeriodHolder(q0[] q0VarArr, io.odeeo.internal.p0.k kVar, io.odeeo.internal.r0.b bVar, f0 f0Var, c0 c0Var, io.odeeo.internal.p0.l lVar) {
        b0 b0Var = this.f70943j;
        b0 b0Var2 = new b0(q0VarArr, b0Var == null ? MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : (b0Var.getRendererOffset() + this.f70943j.f70899f.f70928e) - c0Var.f70925b, kVar, bVar, f0Var, c0Var, lVar);
        b0 b0Var3 = this.f70943j;
        if (b0Var3 != null) {
            b0Var3.setNext(b0Var2);
        } else {
            this.f70941h = b0Var2;
            this.f70942i = b0Var2;
        }
        this.f70945l = null;
        this.f70943j = b0Var2;
        this.f70944k++;
        a();
        return b0Var2;
    }

    @Nullable
    public b0 getLoadingPeriod() {
        return this.f70943j;
    }

    @Nullable
    public c0 getNextMediaPeriodInfo(long j10, j0 j0Var) {
        b0 b0Var = this.f70943j;
        return b0Var == null ? a(j0Var) : a(j0Var.f71034a, b0Var, j10);
    }

    @Nullable
    public b0 getPlayingPeriod() {
        return this.f70941h;
    }

    @Nullable
    public b0 getReadingPeriod() {
        return this.f70942i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.odeeo.internal.d.c0 getUpdatedMediaPeriodInfo(io.odeeo.internal.d.y0 r19, io.odeeo.internal.d.c0 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            io.odeeo.internal.c0.t$a r3 = r2.f70924a
            boolean r12 = r0.a(r3)
            boolean r13 = r0.a(r1, r3)
            boolean r14 = r0.a(r1, r3, r12)
            io.odeeo.internal.c0.t$a r4 = r2.f70924a
            java.lang.Object r4 = r4.f70664a
            io.odeeo.internal.d.y0$b r5 = r0.f70934a
            r1.getPeriodByUid(r4, r5)
            boolean r1 = r3.isAd()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = -1
            if (r1 != 0) goto L35
            int r1 = r3.f70668e
            if (r1 != r6) goto L2e
            goto L35
        L2e:
            io.odeeo.internal.d.y0$b r7 = r0.f70934a
            long r7 = r7.getAdGroupTimeUs(r1)
            goto L36
        L35:
            r7 = r4
        L36:
            boolean r1 = r3.isAd()
            if (r1 == 0) goto L48
            io.odeeo.internal.d.y0$b r1 = r0.f70934a
            int r4 = r3.f70665b
            int r5 = r3.f70666c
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
            io.odeeo.internal.d.y0$b r1 = r0.f70934a
            long r4 = r1.getDurationUs()
            goto L46
        L5c:
            boolean r1 = r3.isAd()
            if (r1 == 0) goto L6c
            io.odeeo.internal.d.y0$b r1 = r0.f70934a
            int r4 = r3.f70665b
            boolean r1 = r1.isServerSideInsertedAdGroup(r4)
        L6a:
            r11 = r1
            goto L7c
        L6c:
            int r1 = r3.f70668e
            if (r1 == r6) goto L7a
            io.odeeo.internal.d.y0$b r4 = r0.f70934a
            boolean r1 = r4.isServerSideInsertedAdGroup(r1)
            if (r1 == 0) goto L7a
            r1 = 1
            goto L6a
        L7a:
            r1 = 0
            goto L6a
        L7c:
            io.odeeo.internal.d.c0 r15 = new io.odeeo.internal.d.c0
            long r4 = r2.f70925b
            long r1 = r2.f70926c
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.d.d0.getUpdatedMediaPeriodInfo(io.odeeo.internal.d.y0, io.odeeo.internal.d.c0):io.odeeo.internal.d.c0");
    }

    public boolean isLoading(io.odeeo.internal.c0.r rVar) {
        b0 b0Var = this.f70943j;
        return b0Var != null && b0Var.f70894a == rVar;
    }

    public void reevaluateBuffer(long j10) {
        b0 b0Var = this.f70943j;
        if (b0Var != null) {
            b0Var.reevaluateBuffer(j10);
        }
    }

    public boolean removeAfter(b0 b0Var) {
        boolean z10 = false;
        io.odeeo.internal.s0.a.checkState(b0Var != null);
        if (b0Var.equals(this.f70943j)) {
            return false;
        }
        this.f70943j = b0Var;
        while (b0Var.getNext() != null) {
            b0Var = b0Var.getNext();
            if (b0Var == this.f70942i) {
                this.f70942i = this.f70941h;
                z10 = true;
            }
            b0Var.release();
            this.f70944k--;
        }
        this.f70943j.setNext(null);
        a();
        return z10;
    }

    public t.a resolveMediaPeriodIdForAds(y0 y0Var, Object obj, long j10) {
        return a(y0Var, obj, j10, a(y0Var, obj), this.f70934a);
    }

    public boolean shouldLoadNextMediaPeriod() {
        b0 b0Var = this.f70943j;
        return b0Var == null || (!b0Var.f70899f.f70932i && b0Var.isFullyBuffered() && this.f70943j.f70899f.f70928e != -9223372036854775807L && this.f70944k < 100);
    }

    public boolean updateQueuedPeriods(y0 y0Var, long j10, long j11) {
        boolean zRemoveAfter;
        c0 updatedMediaPeriodInfo;
        b0 next = this.f70941h;
        b0 b0Var = null;
        while (next != null) {
            c0 c0Var = next.f70899f;
            if (b0Var != null) {
                c0 c0VarA = a(y0Var, b0Var, j10);
                if (c0VarA == null) {
                    zRemoveAfter = removeAfter(b0Var);
                } else if (a(c0Var, c0VarA)) {
                    updatedMediaPeriodInfo = c0VarA;
                } else {
                    zRemoveAfter = removeAfter(b0Var);
                }
                return !zRemoveAfter;
            }
            updatedMediaPeriodInfo = getUpdatedMediaPeriodInfo(y0Var, c0Var);
            next.f70899f = updatedMediaPeriodInfo.copyWithRequestedContentPositionUs(c0Var.f70926c);
            if (!a(c0Var.f70928e, updatedMediaPeriodInfo.f70928e)) {
                next.updateClipping();
                long j12 = updatedMediaPeriodInfo.f70928e;
                return (removeAfter(next) || (next == this.f70942i && !next.f70899f.f70929f && ((j11 > Long.MIN_VALUE ? 1 : (j11 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j11 > ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : next.toRendererTime(j12)) ? 1 : (j11 == ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : next.toRendererTime(j12)) ? 0 : -1)) >= 0))) ? false : true;
            }
            b0Var = next;
            next = next.getNext();
        }
        return true;
    }

    public boolean updateRepeatMode(y0 y0Var, int i10) {
        this.f70939f = i10;
        return a(y0Var);
    }

    public boolean updateShuffleModeEnabled(y0 y0Var, boolean z10) {
        this.f70940g = z10;
        return a(y0Var);
    }

    public final boolean a(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    public final void a() {
        if (this.f70936c != null) {
            final h1.a aVarBuilder = h1.builder();
            for (b0 next = this.f70941h; next != null; next = next.getNext()) {
                aVarBuilder.add(next.f70899f.f70924a);
            }
            b0 b0Var = this.f70942i;
            final t.a aVar = b0Var == null ? null : b0Var.f70899f.f70924a;
            this.f70937d.post(new Runnable() { // from class: za.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83579a.a(aVarBuilder, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h1.a aVar, t.a aVar2) {
        this.f70936c.updateMediaPeriodQueueInfo(aVar.build(), aVar2);
    }

    public static t.a a(y0 y0Var, Object obj, long j10, long j11, y0.b bVar) {
        y0Var.getPeriodByUid(obj, bVar);
        int adGroupIndexForPositionUs = bVar.getAdGroupIndexForPositionUs(j10);
        if (adGroupIndexForPositionUs == -1) {
            return new t.a(obj, j11, bVar.getAdGroupIndexAfterPositionUs(j10));
        }
        return new t.a(obj, adGroupIndexForPositionUs, bVar.getFirstAdIndexToPlay(adGroupIndexForPositionUs), j11);
    }

    public final long a(y0 y0Var, Object obj) {
        int indexOfPeriod;
        int i10 = y0Var.getPeriodByUid(obj, this.f70934a).f71354c;
        Object obj2 = this.f70945l;
        if (obj2 != null && (indexOfPeriod = y0Var.getIndexOfPeriod(obj2)) != -1 && y0Var.getPeriod(indexOfPeriod, this.f70934a).f71354c == i10) {
            return this.f70946m;
        }
        for (b0 next = this.f70941h; next != null; next = next.getNext()) {
            if (next.f70895b.equals(obj)) {
                return next.f70899f.f70924a.f70667d;
            }
        }
        for (b0 next2 = this.f70941h; next2 != null; next2 = next2.getNext()) {
            int indexOfPeriod2 = y0Var.getIndexOfPeriod(next2.f70895b);
            if (indexOfPeriod2 != -1 && y0Var.getPeriod(indexOfPeriod2, this.f70934a).f71354c == i10) {
                return next2.f70899f.f70924a.f70667d;
            }
        }
        long j10 = this.f70938e;
        this.f70938e = 1 + j10;
        if (this.f70941h == null) {
            this.f70945l = obj;
            this.f70946m = j10;
        }
        return j10;
    }

    public final boolean a(c0 c0Var, c0 c0Var2) {
        return c0Var.f70925b == c0Var2.f70925b && c0Var.f70924a.equals(c0Var2.f70924a);
    }

    public final boolean a(y0 y0Var) {
        b0 next = this.f70941h;
        if (next == null) {
            return true;
        }
        int indexOfPeriod = y0Var.getIndexOfPeriod(next.f70895b);
        while (true) {
            indexOfPeriod = y0Var.getNextPeriodIndex(indexOfPeriod, this.f70934a, this.f70935b, this.f70939f, this.f70940g);
            while (next.getNext() != null && !next.f70899f.f70930g) {
                next = next.getNext();
            }
            b0 next2 = next.getNext();
            if (indexOfPeriod == -1 || next2 == null || y0Var.getIndexOfPeriod(next2.f70895b) != indexOfPeriod) {
                break;
            }
            next = next2;
        }
        boolean zRemoveAfter = removeAfter(next);
        next.f70899f = getUpdatedMediaPeriodInfo(y0Var, next.f70899f);
        return !zRemoveAfter;
    }

    @Nullable
    public final c0 a(j0 j0Var) {
        return a(j0Var.f71034a, j0Var.f71035b, j0Var.f71036c, j0Var.f71052s);
    }

    @Nullable
    public final c0 a(y0 y0Var, b0 b0Var, long j10) {
        long j11;
        c0 c0Var = b0Var.f70899f;
        long rendererOffset = (b0Var.getRendererOffset() + c0Var.f70928e) - j10;
        if (c0Var.f70930g) {
            long j12 = 0;
            int nextPeriodIndex = y0Var.getNextPeriodIndex(y0Var.getIndexOfPeriod(c0Var.f70924a.f70664a), this.f70934a, this.f70935b, this.f70939f, this.f70940g);
            if (nextPeriodIndex == -1) {
                return null;
            }
            int i10 = y0Var.getPeriod(nextPeriodIndex, this.f70934a, true).f71354c;
            Object obj = this.f70934a.f71353b;
            long j13 = c0Var.f70924a.f70667d;
            if (y0Var.getWindow(i10, this.f70935b).f71381o == nextPeriodIndex) {
                Pair<Object, Long> periodPosition = y0Var.getPeriodPosition(this.f70935b, this.f70934a, i10, -9223372036854775807L, Math.max(0L, rendererOffset));
                if (periodPosition == null) {
                    return null;
                }
                obj = periodPosition.first;
                long jLongValue = ((Long) periodPosition.second).longValue();
                b0 next = b0Var.getNext();
                if (next != null && next.f70895b.equals(obj)) {
                    j13 = next.f70899f.f70924a.f70667d;
                } else {
                    j13 = this.f70938e;
                    this.f70938e = 1 + j13;
                }
                j11 = jLongValue;
                j12 = -9223372036854775807L;
            } else {
                j11 = 0;
            }
            return a(y0Var, a(y0Var, obj, j11, j13, this.f70934a), j12, j11);
        }
        t.a aVar = c0Var.f70924a;
        y0Var.getPeriodByUid(aVar.f70664a, this.f70934a);
        if (aVar.isAd()) {
            int i11 = aVar.f70665b;
            int adCountInAdGroup = this.f70934a.getAdCountInAdGroup(i11);
            if (adCountInAdGroup == -1) {
                return null;
            }
            int nextAdIndexToPlay = this.f70934a.getNextAdIndexToPlay(i11, aVar.f70666c);
            if (nextAdIndexToPlay < adCountInAdGroup) {
                return a(y0Var, aVar.f70664a, i11, nextAdIndexToPlay, c0Var.f70926c, aVar.f70667d);
            }
            long jLongValue2 = c0Var.f70926c;
            if (jLongValue2 == -9223372036854775807L) {
                y0.d dVar = this.f70935b;
                y0.b bVar = this.f70934a;
                Pair<Object, Long> periodPosition2 = y0Var.getPeriodPosition(dVar, bVar, bVar.f71354c, -9223372036854775807L, Math.max(0L, rendererOffset));
                if (periodPosition2 == null) {
                    return null;
                }
                jLongValue2 = ((Long) periodPosition2.second).longValue();
            }
            return a(y0Var, aVar.f70664a, Math.max(a(y0Var, aVar.f70664a, aVar.f70665b), jLongValue2), c0Var.f70926c, aVar.f70667d);
        }
        int firstAdIndexToPlay = this.f70934a.getFirstAdIndexToPlay(aVar.f70668e);
        if (firstAdIndexToPlay == this.f70934a.getAdCountInAdGroup(aVar.f70668e)) {
            return a(y0Var, aVar.f70664a, a(y0Var, aVar.f70664a, aVar.f70668e), c0Var.f70928e, aVar.f70667d);
        }
        return a(y0Var, aVar.f70664a, aVar.f70668e, firstAdIndexToPlay, c0Var.f70928e, aVar.f70667d);
    }

    @Nullable
    public final c0 a(y0 y0Var, t.a aVar, long j10, long j11) {
        y0Var.getPeriodByUid(aVar.f70664a, this.f70934a);
        if (aVar.isAd()) {
            return a(y0Var, aVar.f70664a, aVar.f70665b, aVar.f70666c, j10, aVar.f70667d);
        }
        return a(y0Var, aVar.f70664a, j11, j10, aVar.f70667d);
    }

    public final c0 a(y0 y0Var, Object obj, int i10, int i11, long j10, long j11) {
        t.a aVar = new t.a(obj, i10, i11, j11);
        long adDurationUs = y0Var.getPeriodByUid(aVar.f70664a, this.f70934a).getAdDurationUs(aVar.f70665b, aVar.f70666c);
        long adResumePositionUs = i11 == this.f70934a.getFirstAdIndexToPlay(i10) ? this.f70934a.getAdResumePositionUs() : 0L;
        return new c0(aVar, (adDurationUs == -9223372036854775807L || adResumePositionUs < adDurationUs) ? adResumePositionUs : Math.max(0L, adDurationUs - 1), j10, -9223372036854775807L, adDurationUs, this.f70934a.isServerSideInsertedAdGroup(aVar.f70665b), false, false, false);
    }

    public final c0 a(y0 y0Var, Object obj, long j10, long j11, long j12) {
        long jMax = j10;
        y0Var.getPeriodByUid(obj, this.f70934a);
        int adGroupIndexAfterPositionUs = this.f70934a.getAdGroupIndexAfterPositionUs(jMax);
        t.a aVar = new t.a(obj, j12, adGroupIndexAfterPositionUs);
        boolean zA = a(aVar);
        boolean zA2 = a(y0Var, aVar);
        boolean zA3 = a(y0Var, aVar, zA);
        boolean z10 = adGroupIndexAfterPositionUs != -1 && this.f70934a.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs);
        long adGroupTimeUs = adGroupIndexAfterPositionUs != -1 ? this.f70934a.getAdGroupTimeUs(adGroupIndexAfterPositionUs) : -9223372036854775807L;
        long j13 = (adGroupTimeUs == -9223372036854775807L || adGroupTimeUs == Long.MIN_VALUE) ? this.f70934a.f71355d : adGroupTimeUs;
        if (j13 != -9223372036854775807L && jMax >= j13) {
            jMax = Math.max(0L, j13 - 1);
        }
        return new c0(aVar, jMax, j11, adGroupTimeUs, j13, z10, zA, zA2, zA3);
    }

    public final boolean a(t.a aVar) {
        return !aVar.isAd() && aVar.f70668e == -1;
    }

    public final boolean a(y0 y0Var, t.a aVar) {
        if (a(aVar)) {
            return y0Var.getWindow(y0Var.getPeriodByUid(aVar.f70664a, this.f70934a).f71354c, this.f70935b).f71382p == y0Var.getIndexOfPeriod(aVar.f70664a);
        }
        return false;
    }

    public final boolean a(y0 y0Var, t.a aVar, boolean z10) {
        int indexOfPeriod = y0Var.getIndexOfPeriod(aVar.f70664a);
        return !y0Var.getWindow(y0Var.getPeriod(indexOfPeriod, this.f70934a).f71354c, this.f70935b).f71375i && y0Var.isLastPeriod(indexOfPeriod, this.f70934a, this.f70935b, this.f70939f, this.f70940g) && z10;
    }

    public final long a(y0 y0Var, Object obj, int i10) {
        y0Var.getPeriodByUid(obj, this.f70934a);
        long adGroupTimeUs = this.f70934a.getAdGroupTimeUs(i10);
        if (adGroupTimeUs == Long.MIN_VALUE) {
            return this.f70934a.f71355d;
        }
        return adGroupTimeUs + this.f70934a.getContentResumeOffsetUs(i10);
    }
}
