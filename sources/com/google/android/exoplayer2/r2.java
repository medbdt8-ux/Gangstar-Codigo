package com.google.android.exoplayer2;

import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.MediaPeriodQueue;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes5.dex */
final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s3.b f23528a = new s3.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s3.d f23529b = new s3.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i2.a f23530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f23531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f23532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o2 f23535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o2 f23536i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private o2 f23537j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f23538k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f23539l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f23540m;

    public r2(i2.a aVar, Handler handler) {
        this.f23530c = aVar;
        this.f23531d = handler;
    }

    private boolean b(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    private boolean c(p2 p2Var, p2 p2Var2) {
        return p2Var.f23507b == p2Var2.f23507b && p2Var.f23506a.equals(p2Var2.f23506a);
    }

    private p2 d(PlaybackInfo playbackInfo) {
        return f(playbackInfo.f21255a, playbackInfo.f21256b, playbackInfo.f21257c, playbackInfo.f21272r);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.android.exoplayer2.p2 e(com.google.android.exoplayer2.s3 r20, com.google.android.exoplayer2.o2 r21, long r22) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.r2.e(com.google.android.exoplayer2.s3, com.google.android.exoplayer2.o2, long):com.google.android.exoplayer2.p2");
    }

    private p2 f(s3 s3Var, w.b bVar, long j10, long j11) {
        s3Var.getPeriodByUid(bVar.f23924a, this.f23528a);
        return bVar.isAd() ? g(s3Var, bVar.f23924a, bVar.f23925b, bVar.f23926c, j10, bVar.f23927d) : h(s3Var, bVar.f23924a, j11, j10, bVar.f23927d);
    }

    private p2 g(s3 s3Var, Object obj, int i10, int i11, long j10, long j11) {
        w.b bVar = new w.b(obj, i10, i11, j11);
        long adDurationUs = s3Var.getPeriodByUid(bVar.f23924a, this.f23528a).getAdDurationUs(bVar.f23925b, bVar.f23926c);
        long adResumePositionUs = i11 == this.f23528a.getFirstAdIndexToPlay(i10) ? this.f23528a.getAdResumePositionUs() : 0L;
        return new p2(bVar, (adDurationUs == -9223372036854775807L || adResumePositionUs < adDurationUs) ? adResumePositionUs : Math.max(0L, adDurationUs - 1), j10, -9223372036854775807L, adDurationUs, this.f23528a.isServerSideInsertedAdGroup(bVar.f23925b), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.android.exoplayer2.p2 h(com.google.android.exoplayer2.s3 r25, java.lang.Object r26, long r27, long r29, long r31) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            com.google.android.exoplayer2.s3$b r5 = r0.f23528a
            r1.getPeriodByUid(r2, r5)
            com.google.android.exoplayer2.s3$b r5 = r0.f23528a
            int r5 = r5.getAdGroupIndexAfterPositionUs(r3)
            r6 = 1
            r7 = 0
            r8 = -1
            if (r5 != r8) goto L2e
            com.google.android.exoplayer2.s3$b r9 = r0.f23528a
            int r9 = r9.getAdGroupCount()
            if (r9 <= 0) goto L4d
            com.google.android.exoplayer2.s3$b r9 = r0.f23528a
            int r10 = r9.getRemovedAdGroupCount()
            boolean r9 = r9.isServerSideInsertedAdGroup(r10)
            if (r9 == 0) goto L4d
            r9 = r6
            goto L4e
        L2e:
            com.google.android.exoplayer2.s3$b r9 = r0.f23528a
            boolean r9 = r9.isServerSideInsertedAdGroup(r5)
            if (r9 == 0) goto L4d
            com.google.android.exoplayer2.s3$b r9 = r0.f23528a
            long r9 = r9.getAdGroupTimeUs(r5)
            com.google.android.exoplayer2.s3$b r11 = r0.f23528a
            long r12 = r11.f23550e
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 != 0) goto L4d
            boolean r9 = r11.hasPlayedAdGroup(r5)
            if (r9 == 0) goto L4d
            r9 = r6
            r5 = r8
            goto L4e
        L4d:
            r9 = r7
        L4e:
            com.google.android.exoplayer2.source.w$b r11 = new com.google.android.exoplayer2.source.w$b
            r12 = r31
            r11.<init>(r2, r12, r5)
            boolean r2 = r0.j(r11)
            boolean r22 = r0.l(r1, r11)
            boolean r23 = r0.k(r1, r11, r2)
            if (r5 == r8) goto L6e
            com.google.android.exoplayer2.s3$b r1 = r0.f23528a
            boolean r1 = r1.isServerSideInsertedAdGroup(r5)
            if (r1 == 0) goto L6e
            r20 = r6
            goto L70
        L6e:
            r20 = r7
        L70:
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 == r8) goto L80
            com.google.android.exoplayer2.s3$b r1 = r0.f23528a
            long r14 = r1.getAdGroupTimeUs(r5)
        L7d:
            r16 = r14
            goto L89
        L80:
            if (r9 == 0) goto L87
            com.google.android.exoplayer2.s3$b r1 = r0.f23528a
            long r14 = r1.f23550e
            goto L7d
        L87:
            r16 = r12
        L89:
            int r1 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r1 == 0) goto L97
            r14 = -9223372036854775808
            int r1 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r1 != 0) goto L94
            goto L97
        L94:
            r18 = r16
            goto L9d
        L97:
            com.google.android.exoplayer2.s3$b r1 = r0.f23528a
            long r14 = r1.f23550e
            r18 = r14
        L9d:
            int r1 = (r18 > r12 ? 1 : (r18 == r12 ? 0 : -1))
            if (r1 == 0) goto Lb4
            int r1 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r1 < 0) goto Lb4
            if (r23 != 0) goto Lab
            if (r9 != 0) goto Laa
            goto Lab
        Laa:
            r6 = r7
        Lab:
            long r3 = (long) r6
            long r3 = r18 - r3
            r5 = 0
            long r3 = java.lang.Math.max(r5, r3)
        Lb4:
            r12 = r3
            com.google.android.exoplayer2.p2 r1 = new com.google.android.exoplayer2.p2
            r10 = r1
            r14 = r29
            r21 = r2
            r10.<init>(r11, r12, r14, r16, r18, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.r2.h(com.google.android.exoplayer2.s3, java.lang.Object, long, long, long):com.google.android.exoplayer2.p2");
    }

    private long i(s3 s3Var, Object obj, int i10) {
        s3Var.getPeriodByUid(obj, this.f23528a);
        long adGroupTimeUs = this.f23528a.getAdGroupTimeUs(i10);
        return adGroupTimeUs == Long.MIN_VALUE ? this.f23528a.f23550e : adGroupTimeUs + this.f23528a.getContentResumeOffsetUs(i10);
    }

    private boolean j(w.b bVar) {
        return !bVar.isAd() && bVar.f23928e == -1;
    }

    private boolean k(s3 s3Var, w.b bVar, boolean z10) {
        int indexOfPeriod = s3Var.getIndexOfPeriod(bVar.f23924a);
        return !s3Var.getWindow(s3Var.getPeriod(indexOfPeriod, this.f23528a).f23549c, this.f23529b).f23570j && s3Var.isLastPeriod(indexOfPeriod, this.f23528a, this.f23529b, this.f23533f, this.f23534g) && z10;
    }

    private boolean l(s3 s3Var, w.b bVar) {
        if (j(bVar)) {
            return s3Var.getWindow(s3Var.getPeriodByUid(bVar.f23924a, this.f23528a).f23549c, this.f23529b).f23577q == s3Var.getIndexOfPeriod(bVar.f23924a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(ImmutableList.a aVar, w.b bVar) {
        this.f23530c.updateMediaPeriodQueueInfo(aVar.build(), bVar);
    }

    private void n() {
        final ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (o2 next = this.f23535h; next != null; next = next.getNext()) {
            aVarBuilder.add((Object) next.f23355f.f23506a);
        }
        o2 o2Var = this.f23536i;
        final w.b bVar = o2Var == null ? null : o2Var.f23355f.f23506a;
        this.f23531d.post(new Runnable() { // from class: com.google.android.exoplayer2.q2
            @Override // java.lang.Runnable
            public final void run() {
                this.f23519a.m(aVarBuilder, bVar);
            }
        });
    }

    private static w.b o(s3 s3Var, Object obj, long j10, long j11, s3.d dVar, s3.b bVar) {
        s3Var.getPeriodByUid(obj, bVar);
        s3Var.getWindow(bVar.f23549c, dVar);
        int indexOfPeriod = s3Var.getIndexOfPeriod(obj);
        Object objCheckNotNull = obj;
        while (bVar.f23550e == 0 && bVar.getAdGroupCount() > 0 && bVar.isServerSideInsertedAdGroup(bVar.getRemovedAdGroupCount()) && bVar.getAdGroupIndexForPositionUs(0L) == -1) {
            int i10 = indexOfPeriod + 1;
            if (indexOfPeriod >= dVar.f23577q) {
                break;
            }
            s3Var.getPeriod(i10, bVar, true);
            objCheckNotNull = Assertions.checkNotNull(bVar.f23548b);
            indexOfPeriod = i10;
        }
        s3Var.getPeriodByUid(objCheckNotNull, bVar);
        int adGroupIndexForPositionUs = bVar.getAdGroupIndexForPositionUs(j10);
        return adGroupIndexForPositionUs == -1 ? new w.b(objCheckNotNull, j11, bVar.getAdGroupIndexAfterPositionUs(j10)) : new w.b(objCheckNotNull, adGroupIndexForPositionUs, bVar.getFirstAdIndexToPlay(adGroupIndexForPositionUs), j11);
    }

    private long p(s3 s3Var, Object obj) {
        int indexOfPeriod;
        int i10 = s3Var.getPeriodByUid(obj, this.f23528a).f23549c;
        Object obj2 = this.f23539l;
        if (obj2 != null && (indexOfPeriod = s3Var.getIndexOfPeriod(obj2)) != -1 && s3Var.getPeriod(indexOfPeriod, this.f23528a).f23549c == i10) {
            return this.f23540m;
        }
        for (o2 next = this.f23535h; next != null; next = next.getNext()) {
            if (next.f23351b.equals(obj)) {
                return next.f23355f.f23506a.f23927d;
            }
        }
        for (o2 next2 = this.f23535h; next2 != null; next2 = next2.getNext()) {
            int indexOfPeriod2 = s3Var.getIndexOfPeriod(next2.f23351b);
            if (indexOfPeriod2 != -1 && s3Var.getPeriod(indexOfPeriod2, this.f23528a).f23549c == i10) {
                return next2.f23355f.f23506a.f23927d;
            }
        }
        long j10 = this.f23532e;
        this.f23532e = 1 + j10;
        if (this.f23535h == null) {
            this.f23539l = obj;
            this.f23540m = j10;
        }
        return j10;
    }

    private boolean q(s3 s3Var) {
        o2 next = this.f23535h;
        if (next == null) {
            return true;
        }
        int indexOfPeriod = s3Var.getIndexOfPeriod(next.f23351b);
        while (true) {
            indexOfPeriod = s3Var.getNextPeriodIndex(indexOfPeriod, this.f23528a, this.f23529b, this.f23533f, this.f23534g);
            while (next.getNext() != null && !next.f23355f.f23512g) {
                next = next.getNext();
            }
            o2 next2 = next.getNext();
            if (indexOfPeriod == -1 || next2 == null || s3Var.getIndexOfPeriod(next2.f23351b) != indexOfPeriod) {
                break;
            }
            next = next2;
        }
        boolean zRemoveAfter = removeAfter(next);
        next.f23355f = getUpdatedMediaPeriodInfo(s3Var, next.f23355f);
        return !zRemoveAfter;
    }

    @Nullable
    public o2 advancePlayingPeriod() {
        o2 o2Var = this.f23535h;
        if (o2Var == null) {
            return null;
        }
        if (o2Var == this.f23536i) {
            this.f23536i = o2Var.getNext();
        }
        this.f23535h.release();
        int i10 = this.f23538k - 1;
        this.f23538k = i10;
        if (i10 == 0) {
            this.f23537j = null;
            o2 o2Var2 = this.f23535h;
            this.f23539l = o2Var2.f23351b;
            this.f23540m = o2Var2.f23355f.f23506a.f23927d;
        }
        this.f23535h = this.f23535h.getNext();
        n();
        return this.f23535h;
    }

    public o2 advanceReadingPeriod() {
        o2 o2Var = this.f23536i;
        Assertions.checkState((o2Var == null || o2Var.getNext() == null) ? false : true);
        this.f23536i = this.f23536i.getNext();
        n();
        return this.f23536i;
    }

    public void clear() {
        if (this.f23538k == 0) {
            return;
        }
        o2 next = (o2) Assertions.checkStateNotNull(this.f23535h);
        this.f23539l = next.f23351b;
        this.f23540m = next.f23355f.f23506a.f23927d;
        while (next != null) {
            next.release();
            next = next.getNext();
        }
        this.f23535h = null;
        this.f23537j = null;
        this.f23536i = null;
        this.f23538k = 0;
        n();
    }

    public o2 enqueueNextMediaPeriodHolder(RendererCapabilities[] rendererCapabilitiesArr, com.google.android.exoplayer2.trackselection.y yVar, f3.b bVar, u2 u2Var, p2 p2Var, com.google.android.exoplayer2.trackselection.z zVar) {
        o2 o2Var = this.f23537j;
        o2 o2Var2 = new o2(rendererCapabilitiesArr, o2Var == null ? MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : (o2Var.getRendererOffset() + this.f23537j.f23355f.f23510e) - p2Var.f23507b, yVar, bVar, u2Var, p2Var, zVar);
        o2 o2Var3 = this.f23537j;
        if (o2Var3 != null) {
            o2Var3.setNext(o2Var2);
        } else {
            this.f23535h = o2Var2;
            this.f23536i = o2Var2;
        }
        this.f23539l = null;
        this.f23537j = o2Var2;
        this.f23538k++;
        n();
        return o2Var2;
    }

    @Nullable
    public o2 getLoadingPeriod() {
        return this.f23537j;
    }

    @Nullable
    public p2 getNextMediaPeriodInfo(long j10, PlaybackInfo playbackInfo) {
        o2 o2Var = this.f23537j;
        return o2Var == null ? d(playbackInfo) : e(playbackInfo.f21255a, o2Var, j10);
    }

    @Nullable
    public o2 getPlayingPeriod() {
        return this.f23535h;
    }

    @Nullable
    public o2 getReadingPeriod() {
        return this.f23536i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.exoplayer2.p2 getUpdatedMediaPeriodInfo(com.google.android.exoplayer2.s3 r19, com.google.android.exoplayer2.p2 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.google.android.exoplayer2.source.w$b r3 = r2.f23506a
            boolean r12 = r0.j(r3)
            boolean r13 = r0.l(r1, r3)
            boolean r14 = r0.k(r1, r3, r12)
            com.google.android.exoplayer2.source.w$b r4 = r2.f23506a
            java.lang.Object r4 = r4.f23924a
            com.google.android.exoplayer2.s3$b r5 = r0.f23528a
            r1.getPeriodByUid(r4, r5)
            boolean r1 = r3.isAd()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = -1
            if (r1 != 0) goto L35
            int r1 = r3.f23928e
            if (r1 != r6) goto L2e
            goto L35
        L2e:
            com.google.android.exoplayer2.s3$b r7 = r0.f23528a
            long r7 = r7.getAdGroupTimeUs(r1)
            goto L36
        L35:
            r7 = r4
        L36:
            boolean r1 = r3.isAd()
            if (r1 == 0) goto L48
            com.google.android.exoplayer2.s3$b r1 = r0.f23528a
            int r4 = r3.f23925b
            int r5 = r3.f23926c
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
            com.google.android.exoplayer2.s3$b r1 = r0.f23528a
            long r4 = r1.getDurationUs()
            goto L46
        L5c:
            boolean r1 = r3.isAd()
            if (r1 == 0) goto L6c
            com.google.android.exoplayer2.s3$b r1 = r0.f23528a
            int r4 = r3.f23925b
            boolean r1 = r1.isServerSideInsertedAdGroup(r4)
        L6a:
            r11 = r1
            goto L7c
        L6c:
            int r1 = r3.f23928e
            if (r1 == r6) goto L7a
            com.google.android.exoplayer2.s3$b r4 = r0.f23528a
            boolean r1 = r4.isServerSideInsertedAdGroup(r1)
            if (r1 == 0) goto L7a
            r1 = 1
            goto L6a
        L7a:
            r1 = 0
            goto L6a
        L7c:
            com.google.android.exoplayer2.p2 r15 = new com.google.android.exoplayer2.p2
            long r4 = r2.f23507b
            long r1 = r2.f23508c
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.r2.getUpdatedMediaPeriodInfo(com.google.android.exoplayer2.s3, com.google.android.exoplayer2.p2):com.google.android.exoplayer2.p2");
    }

    public boolean isLoading(com.google.android.exoplayer2.source.u uVar) {
        o2 o2Var = this.f23537j;
        return o2Var != null && o2Var.f23350a == uVar;
    }

    public void reevaluateBuffer(long j10) {
        o2 o2Var = this.f23537j;
        if (o2Var != null) {
            o2Var.reevaluateBuffer(j10);
        }
    }

    public boolean removeAfter(o2 o2Var) {
        boolean z10 = false;
        Assertions.checkState(o2Var != null);
        if (o2Var.equals(this.f23537j)) {
            return false;
        }
        this.f23537j = o2Var;
        while (o2Var.getNext() != null) {
            o2Var = o2Var.getNext();
            if (o2Var == this.f23536i) {
                this.f23536i = this.f23535h;
                z10 = true;
            }
            o2Var.release();
            this.f23538k--;
        }
        this.f23537j.setNext(null);
        n();
        return z10;
    }

    public w.b resolveMediaPeriodIdForAds(s3 s3Var, Object obj, long j10) {
        return o(s3Var, obj, j10, p(s3Var, obj), this.f23529b, this.f23528a);
    }

    public w.b resolveMediaPeriodIdForAdsAfterPeriodPositionChange(s3 s3Var, Object obj, long j10) {
        long jP = p(s3Var, obj);
        s3Var.getPeriodByUid(obj, this.f23528a);
        s3Var.getWindow(this.f23528a.f23549c, this.f23529b);
        boolean z10 = false;
        for (int indexOfPeriod = s3Var.getIndexOfPeriod(obj); indexOfPeriod >= this.f23529b.f23576p; indexOfPeriod--) {
            s3Var.getPeriod(indexOfPeriod, this.f23528a, true);
            boolean z11 = this.f23528a.getAdGroupCount() > 0;
            z10 |= z11;
            s3.b bVar = this.f23528a;
            if (bVar.getAdGroupIndexForPositionUs(bVar.f23550e) != -1) {
                obj = Assertions.checkNotNull(this.f23528a.f23548b);
            }
            if (z10 && (!z11 || this.f23528a.f23550e != 0)) {
                break;
            }
        }
        return o(s3Var, obj, j10, jP, this.f23529b, this.f23528a);
    }

    public boolean shouldLoadNextMediaPeriod() {
        o2 o2Var = this.f23537j;
        return o2Var == null || (!o2Var.f23355f.f23514i && o2Var.isFullyBuffered() && this.f23537j.f23355f.f23510e != -9223372036854775807L && this.f23538k < 100);
    }

    public boolean updateQueuedPeriods(s3 s3Var, long j10, long j11) {
        p2 updatedMediaPeriodInfo;
        o2 next = this.f23535h;
        o2 o2Var = null;
        while (next != null) {
            p2 p2Var = next.f23355f;
            if (o2Var == null) {
                updatedMediaPeriodInfo = getUpdatedMediaPeriodInfo(s3Var, p2Var);
            } else {
                p2 p2VarE = e(s3Var, o2Var, j10);
                if (p2VarE == null) {
                    return !removeAfter(o2Var);
                }
                if (!c(p2Var, p2VarE)) {
                    return !removeAfter(o2Var);
                }
                updatedMediaPeriodInfo = p2VarE;
            }
            next.f23355f = updatedMediaPeriodInfo.copyWithRequestedContentPositionUs(p2Var.f23508c);
            if (!b(p2Var.f23510e, updatedMediaPeriodInfo.f23510e)) {
                next.updateClipping();
                long j12 = updatedMediaPeriodInfo.f23510e;
                return (removeAfter(next) || (next == this.f23536i && !next.f23355f.f23511f && ((j11 > Long.MIN_VALUE ? 1 : (j11 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j11 > ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : next.toRendererTime(j12)) ? 1 : (j11 == ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : next.toRendererTime(j12)) ? 0 : -1)) >= 0))) ? false : true;
            }
            o2Var = next;
            next = next.getNext();
        }
        return true;
    }

    public boolean updateRepeatMode(s3 s3Var, int i10) {
        this.f23533f = i10;
        return q(s3Var);
    }

    public boolean updateShuffleModeEnabled(s3 s3Var, boolean z10) {
        this.f23534g = z10;
        return q(s3Var);
    }
}
