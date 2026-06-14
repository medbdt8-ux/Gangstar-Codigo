package com.google.android.exoplayer2;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.p;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MaskingMediaSource;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.s0;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i2.u1 f24408a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f24412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d0.a f24413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p.a f24414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f24415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f24416i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private f3.r f24419l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.exoplayer2.source.s0 f24417j = new s0.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap f24410c = new IdentityHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f24411d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f24409b = new ArrayList();

    private final class a implements com.google.android.exoplayer2.source.d0, com.google.android.exoplayer2.drm.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f24420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d0.a f24421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p.a f24422c;

        public a(c cVar) {
            this.f24421b = u2.this.f24413f;
            this.f24422c = u2.this.f24414g;
            this.f24420a = cVar;
        }

        private boolean a(int i10, w.b bVar) {
            w.b bVarK;
            if (bVar != null) {
                bVarK = u2.k(this.f24420a, bVar);
                if (bVarK == null) {
                    return false;
                }
            } else {
                bVarK = null;
            }
            int iN = u2.n(this.f24420a, i10);
            d0.a aVar = this.f24421b;
            if (aVar.f23718a != iN || !Util.areEqual(aVar.f23719b, bVarK)) {
                this.f24421b = u2.this.f24413f.withParameters(iN, bVarK, 0L);
            }
            p.a aVar2 = this.f24422c;
            if (aVar2.f21904a == iN && Util.areEqual(aVar2.f21905b, bVarK)) {
                return true;
            }
            this.f24422c = u2.this.f24414g.withParameters(iN, bVarK);
            return true;
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onDownstreamFormatChanged(int i10, @Nullable w.b bVar, com.google.android.exoplayer2.source.t tVar) {
            if (a(i10, bVar)) {
                this.f24421b.downstreamFormatChanged(tVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysLoaded(int i10, @Nullable w.b bVar) {
            if (a(i10, bVar)) {
                this.f24422c.drmKeysLoaded();
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysRemoved(int i10, @Nullable w.b bVar) {
            if (a(i10, bVar)) {
                this.f24422c.drmKeysRemoved();
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmKeysRestored(int i10, @Nullable w.b bVar) {
            if (a(i10, bVar)) {
                this.f24422c.drmKeysRestored();
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        @Deprecated
        public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i10, @Nullable w.b bVar) {
            super.onDrmSessionAcquired(i10, bVar);
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmSessionManagerError(int i10, @Nullable w.b bVar, Exception exc) {
            if (a(i10, bVar)) {
                this.f24422c.drmSessionManagerError(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmSessionReleased(int i10, @Nullable w.b bVar) {
            if (a(i10, bVar)) {
                this.f24422c.drmSessionReleased();
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onLoadCanceled(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, com.google.android.exoplayer2.source.t tVar) {
            if (a(i10, bVar)) {
                this.f24421b.loadCanceled(loadEventInfo, tVar);
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onLoadCompleted(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, com.google.android.exoplayer2.source.t tVar) {
            if (a(i10, bVar)) {
                this.f24421b.loadCompleted(loadEventInfo, tVar);
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onLoadError(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, com.google.android.exoplayer2.source.t tVar, IOException iOException, boolean z10) {
            if (a(i10, bVar)) {
                this.f24421b.loadError(loadEventInfo, tVar, iOException, z10);
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onLoadStarted(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, com.google.android.exoplayer2.source.t tVar) {
            if (a(i10, bVar)) {
                this.f24421b.loadStarted(loadEventInfo, tVar);
            }
        }

        @Override // com.google.android.exoplayer2.source.d0
        public void onUpstreamDiscarded(int i10, @Nullable w.b bVar, com.google.android.exoplayer2.source.t tVar) {
            if (a(i10, bVar)) {
                this.f24421b.upstreamDiscarded(tVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.p
        public void onDrmSessionAcquired(int i10, @Nullable w.b bVar, int i11) {
            if (a(i10, bVar)) {
                this.f24422c.drmSessionAcquired(i11);
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.w f24424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w.c f24425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f24426c;

        public b(com.google.android.exoplayer2.source.w wVar, w.c cVar, a aVar) {
            this.f24424a = wVar;
            this.f24425b = cVar;
            this.f24426c = aVar;
        }
    }

    static final class c implements s2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MaskingMediaSource f24427a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f24430d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f24431e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f24429c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f24428b = new Object();

        public c(com.google.android.exoplayer2.source.w wVar, boolean z10) {
            this.f24427a = new MaskingMediaSource(wVar, z10);
        }

        @Override // com.google.android.exoplayer2.s2
        public s3 getTimeline() {
            return this.f24427a.getTimeline();
        }

        @Override // com.google.android.exoplayer2.s2
        public Object getUid() {
            return this.f24428b;
        }

        public void reset(int i10) {
            this.f24430d = i10;
            this.f24431e = false;
            this.f24429c.clear();
        }
    }

    public interface d {
        void onPlaylistUpdateRequested();
    }

    public u2(d dVar, i2.a aVar, Handler handler, i2.u1 u1Var) {
        this.f24408a = u1Var;
        this.f24412e = dVar;
        d0.a aVar2 = new d0.a();
        this.f24413f = aVar2;
        p.a aVar3 = new p.a();
        this.f24414g = aVar3;
        this.f24415h = new HashMap();
        this.f24416i = new HashSet();
        aVar2.addEventListener(handler, aVar);
        aVar3.addEventListener(handler, aVar);
    }

    private void f(int i10, int i11) {
        while (i10 < this.f24409b.size()) {
            ((c) this.f24409b.get(i10)).f24430d += i11;
            i10++;
        }
    }

    private void g(c cVar) {
        b bVar = (b) this.f24415h.get(cVar);
        if (bVar != null) {
            bVar.f24424a.disable(bVar.f24425b);
        }
    }

    private void h() {
        Iterator it = this.f24416i.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f24429c.isEmpty()) {
                g(cVar);
                it.remove();
            }
        }
    }

    private void i(c cVar) {
        this.f24416i.add(cVar);
        b bVar = (b) this.f24415h.get(cVar);
        if (bVar != null) {
            bVar.f24424a.enable(bVar.f24425b);
        }
    }

    private static Object j(Object obj) {
        return AbstractConcatenatedTimeline.getChildPeriodUidFromConcatenatedUid(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w.b k(c cVar, w.b bVar) {
        for (int i10 = 0; i10 < cVar.f24429c.size(); i10++) {
            if (((w.b) cVar.f24429c.get(i10)).f23927d == bVar.f23927d) {
                return bVar.copyWithPeriodUid(m(cVar, bVar.f23924a));
            }
        }
        return null;
    }

    private static Object l(Object obj) {
        return AbstractConcatenatedTimeline.getChildTimelineUidFromConcatenatedUid(obj);
    }

    private static Object m(c cVar, Object obj) {
        return AbstractConcatenatedTimeline.getConcatenatedUid(cVar.f24428b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(c cVar, int i10) {
        return i10 + cVar.f24430d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(com.google.android.exoplayer2.source.w wVar, s3 s3Var) {
        this.f24412e.onPlaylistUpdateRequested();
    }

    private void p(c cVar) {
        if (cVar.f24431e && cVar.f24429c.isEmpty()) {
            b bVar = (b) Assertions.checkNotNull((b) this.f24415h.remove(cVar));
            bVar.f24424a.releaseSource(bVar.f24425b);
            bVar.f24424a.removeEventListener(bVar.f24426c);
            bVar.f24424a.removeDrmEventListener(bVar.f24426c);
            this.f24416i.remove(cVar);
        }
    }

    private void q(c cVar) {
        MaskingMediaSource maskingMediaSource = cVar.f24427a;
        w.c cVar2 = new w.c() { // from class: com.google.android.exoplayer2.t2
            @Override // com.google.android.exoplayer2.source.w.c
            public final void onSourceInfoRefreshed(com.google.android.exoplayer2.source.w wVar, s3 s3Var) {
                this.f23969a.o(wVar, s3Var);
            }
        };
        a aVar = new a(cVar);
        this.f24415h.put(cVar, new b(maskingMediaSource, cVar2, aVar));
        maskingMediaSource.addEventListener(Util.createHandlerForCurrentOrMainLooper(), aVar);
        maskingMediaSource.addDrmEventListener(Util.createHandlerForCurrentOrMainLooper(), aVar);
        maskingMediaSource.prepareSource(cVar2, this.f24419l, this.f24408a);
    }

    private void r(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVar = (c) this.f24409b.remove(i12);
            this.f24411d.remove(cVar.f24428b);
            f(i12, -cVar.f24427a.getTimeline().getWindowCount());
            cVar.f24431e = true;
            if (this.f24418k) {
                p(cVar);
            }
        }
    }

    public s3 addMediaSources(int i10, List<c> list, com.google.android.exoplayer2.source.s0 s0Var) {
        if (!list.isEmpty()) {
            this.f24417j = s0Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = (c) this.f24409b.get(i11 - 1);
                    cVar.reset(cVar2.f24430d + cVar2.f24427a.getTimeline().getWindowCount());
                } else {
                    cVar.reset(0);
                }
                f(i11, cVar.f24427a.getTimeline().getWindowCount());
                this.f24409b.add(i11, cVar);
                this.f24411d.put(cVar.f24428b, cVar);
                if (this.f24418k) {
                    q(cVar);
                    if (this.f24410c.isEmpty()) {
                        this.f24416i.add(cVar);
                    } else {
                        g(cVar);
                    }
                }
            }
        }
        return createTimeline();
    }

    public s3 clear(@Nullable com.google.android.exoplayer2.source.s0 s0Var) {
        if (s0Var == null) {
            s0Var = this.f24417j.cloneAndClear();
        }
        this.f24417j = s0Var;
        r(0, getSize());
        return createTimeline();
    }

    public com.google.android.exoplayer2.source.u createPeriod(w.b bVar, f3.b bVar2, long j10) {
        Object objL = l(bVar.f23924a);
        w.b bVarCopyWithPeriodUid = bVar.copyWithPeriodUid(j(bVar.f23924a));
        c cVar = (c) Assertions.checkNotNull((c) this.f24411d.get(objL));
        i(cVar);
        cVar.f24429c.add(bVarCopyWithPeriodUid);
        com.google.android.exoplayer2.source.s sVarCreatePeriod = cVar.f24427a.createPeriod(bVarCopyWithPeriodUid, bVar2, j10);
        this.f24410c.put(sVarCreatePeriod, cVar);
        h();
        return sVarCreatePeriod;
    }

    public s3 createTimeline() {
        if (this.f24409b.isEmpty()) {
            return s3.f23544a;
        }
        int windowCount = 0;
        for (int i10 = 0; i10 < this.f24409b.size(); i10++) {
            c cVar = (c) this.f24409b.get(i10);
            cVar.f24430d = windowCount;
            windowCount += cVar.f24427a.getTimeline().getWindowCount();
        }
        return new e3(this.f24409b, this.f24417j);
    }

    public int getSize() {
        return this.f24409b.size();
    }

    public boolean isPrepared() {
        return this.f24418k;
    }

    public s3 moveMediaSource(int i10, int i11, com.google.android.exoplayer2.source.s0 s0Var) {
        return moveMediaSourceRange(i10, i10 + 1, i11, s0Var);
    }

    public s3 moveMediaSourceRange(int i10, int i11, int i12, com.google.android.exoplayer2.source.s0 s0Var) {
        Assertions.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= getSize() && i12 >= 0);
        this.f24417j = s0Var;
        if (i10 == i11 || i10 == i12) {
            return createTimeline();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int windowCount = ((c) this.f24409b.get(iMin)).f24430d;
        Util.moveItems(this.f24409b, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = (c) this.f24409b.get(iMin);
            cVar.f24430d = windowCount;
            windowCount += cVar.f24427a.getTimeline().getWindowCount();
            iMin++;
        }
        return createTimeline();
    }

    public void prepare(@Nullable f3.r rVar) {
        Assertions.checkState(!this.f24418k);
        this.f24419l = rVar;
        for (int i10 = 0; i10 < this.f24409b.size(); i10++) {
            c cVar = (c) this.f24409b.get(i10);
            q(cVar);
            this.f24416i.add(cVar);
        }
        this.f24418k = true;
    }

    public void release() {
        for (b bVar : this.f24415h.values()) {
            try {
                bVar.f24424a.releaseSource(bVar.f24425b);
            } catch (RuntimeException e10) {
                Log.e("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f24424a.removeEventListener(bVar.f24426c);
            bVar.f24424a.removeDrmEventListener(bVar.f24426c);
        }
        this.f24415h.clear();
        this.f24416i.clear();
        this.f24418k = false;
    }

    public void releasePeriod(com.google.android.exoplayer2.source.u uVar) {
        c cVar = (c) Assertions.checkNotNull((c) this.f24410c.remove(uVar));
        cVar.f24427a.releasePeriod(uVar);
        cVar.f24429c.remove(((com.google.android.exoplayer2.source.s) uVar).f23869a);
        if (!this.f24410c.isEmpty()) {
            h();
        }
        p(cVar);
    }

    public s3 removeMediaSourceRange(int i10, int i11, com.google.android.exoplayer2.source.s0 s0Var) {
        Assertions.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= getSize());
        this.f24417j = s0Var;
        r(i10, i11);
        return createTimeline();
    }

    public s3 setMediaSources(List<c> list, com.google.android.exoplayer2.source.s0 s0Var) {
        r(0, this.f24409b.size());
        return addMediaSources(this.f24409b.size(), list, s0Var);
    }

    public s3 setShuffleOrder(com.google.android.exoplayer2.source.s0 s0Var) {
        int size = getSize();
        if (s0Var.getLength() != size) {
            s0Var = s0Var.cloneAndClear().cloneAndInsert(0, size);
        }
        this.f24417j = s0Var;
        return createTimeline();
    }
}
