package io.bidmachine.media3.exoplayer;

import android.util.Pair;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.MaskingMediaSource;
import io.bidmachine.media3.exoplayer.source.y0;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r7.b2 f59365a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f59369e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r7.a f59372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.l f59373i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f59375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p7.i f59376l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.source.y0 f59374j = new y0.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap f59367c = new IdentityHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f59368d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f59366b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f59370f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f59371g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements io.bidmachine.media3.exoplayer.source.h0, io.bidmachine.media3.exoplayer.drm.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f59377a;

        public a(c cVar) {
            this.f59377a = cVar;
        }

        private Pair m(int i10, z.b bVar) {
            z.b bVar2 = null;
            if (bVar != null) {
                z.b bVarK = f4.k(this.f59377a, bVar);
                if (bVarK == null) {
                    return null;
                }
                bVar2 = bVarK;
            }
            return Pair.create(Integer.valueOf(f4.n(this.f59377a, i10)), bVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(Pair pair, io.bidmachine.media3.exoplayer.source.x xVar) {
            f4.this.f59372h.onDownstreamFormatChanged(((Integer) pair.first).intValue(), (z.b) pair.second, xVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(Pair pair) {
            f4.this.f59372h.onDrmKeysLoaded(((Integer) pair.first).intValue(), (z.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(Pair pair) {
            f4.this.f59372h.onDrmKeysRemoved(((Integer) pair.first).intValue(), (z.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(Pair pair) {
            f4.this.f59372h.onDrmKeysRestored(((Integer) pair.first).intValue(), (z.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(Pair pair, int i10) {
            f4.this.f59372h.onDrmSessionAcquired(((Integer) pair.first).intValue(), (z.b) pair.second, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(Pair pair, Exception exc) {
            f4.this.f59372h.onDrmSessionManagerError(((Integer) pair.first).intValue(), (z.b) pair.second, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(Pair pair) {
            f4.this.f59372h.onDrmSessionReleased(((Integer) pair.first).intValue(), (z.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(Pair pair, LoadEventInfo loadEventInfo, io.bidmachine.media3.exoplayer.source.x xVar) {
            f4.this.f59372h.onLoadCanceled(((Integer) pair.first).intValue(), (z.b) pair.second, loadEventInfo, xVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(Pair pair, LoadEventInfo loadEventInfo, io.bidmachine.media3.exoplayer.source.x xVar) {
            f4.this.f59372h.onLoadCompleted(((Integer) pair.first).intValue(), (z.b) pair.second, loadEventInfo, xVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(Pair pair, LoadEventInfo loadEventInfo, io.bidmachine.media3.exoplayer.source.x xVar, IOException iOException, boolean z10) {
            f4.this.f59372h.onLoadError(((Integer) pair.first).intValue(), (z.b) pair.second, loadEventInfo, xVar, iOException, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(Pair pair, LoadEventInfo loadEventInfo, io.bidmachine.media3.exoplayer.source.x xVar, int i10) {
            f4.this.f59372h.onLoadStarted(((Integer) pair.first).intValue(), (z.b) pair.second, loadEventInfo, xVar, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(Pair pair, io.bidmachine.media3.exoplayer.source.x xVar) {
            f4.this.f59372h.onUpstreamDiscarded(((Integer) pair.first).intValue(), (z.b) Assertions.checkNotNull((z.b) pair.second), xVar);
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onDownstreamFormatChanged(int i10, @Nullable z.b bVar, final io.bidmachine.media3.exoplayer.source.x xVar) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.v3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61095a.n(pairM, xVar);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysLoaded(int i10, @Nullable z.b bVar) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.x3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61445a.o(pairM);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysRemoved(int i10, @Nullable z.b bVar) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.t3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60827a.p(pairM);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmKeysRestored(int i10, @Nullable z.b bVar) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.a4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58599a.q(pairM);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmSessionAcquired(int i10, @Nullable z.b bVar, final int i11) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.w3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61438a.r(pairM, i11);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmSessionManagerError(int i10, @Nullable z.b bVar, final Exception exc) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.y3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61453a.s(pairM, exc);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.drm.p
        public void onDrmSessionReleased(int i10, @Nullable z.b bVar) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.z3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f61459a.t(pairM);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onLoadCanceled(int i10, @Nullable z.b bVar, final LoadEventInfo loadEventInfo, final io.bidmachine.media3.exoplayer.source.x xVar) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.u3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60993a.u(pairM, loadEventInfo, xVar);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onLoadCompleted(int i10, @Nullable z.b bVar, final LoadEventInfo loadEventInfo, final io.bidmachine.media3.exoplayer.source.x xVar) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.e4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59345a.v(pairM, loadEventInfo, xVar);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onLoadError(int i10, @Nullable z.b bVar, final LoadEventInfo loadEventInfo, final io.bidmachine.media3.exoplayer.source.x xVar, final IOException iOException, final boolean z10) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.c4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58967a.w(pairM, loadEventInfo, xVar, iOException, z10);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onLoadStarted(int i10, @Nullable z.b bVar, final LoadEventInfo loadEventInfo, final io.bidmachine.media3.exoplayer.source.x xVar, final int i11) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.d4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58984a.x(pairM, loadEventInfo, xVar, i11);
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.source.h0
        public void onUpstreamDiscarded(int i10, @Nullable z.b bVar, final io.bidmachine.media3.exoplayer.source.x xVar) {
            final Pair pairM = m(i10, bVar);
            if (pairM != null) {
                f4.this.f59373i.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.b4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58956a.y(pairM, xVar);
                    }
                });
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.bidmachine.media3.exoplayer.source.z f59379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z.c f59380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f59381c;

        public b(io.bidmachine.media3.exoplayer.source.z zVar, z.c cVar, a aVar) {
            this.f59379a = zVar;
            this.f59380b = cVar;
            this.f59381c = aVar;
        }
    }

    static final class c implements r3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MaskingMediaSource f59382a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f59385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f59386e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f59384c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f59383b = new Object();

        public c(io.bidmachine.media3.exoplayer.source.z zVar, boolean z10) {
            this.f59382a = new MaskingMediaSource(zVar, z10);
        }

        @Override // io.bidmachine.media3.exoplayer.r3
        public Timeline getTimeline() {
            return this.f59382a.getTimeline();
        }

        @Override // io.bidmachine.media3.exoplayer.r3
        public Object getUid() {
            return this.f59383b;
        }

        public void reset(int i10) {
            this.f59385d = i10;
            this.f59386e = false;
            this.f59384c.clear();
        }
    }

    public interface d {
        void onPlaylistUpdateRequested();
    }

    public f4(d dVar, r7.a aVar, io.bidmachine.media3.common.util.l lVar, r7.b2 b2Var) {
        this.f59365a = b2Var;
        this.f59369e = dVar;
        this.f59372h = aVar;
        this.f59373i = lVar;
    }

    private void f(int i10, int i11) {
        while (i10 < this.f59366b.size()) {
            ((c) this.f59366b.get(i10)).f59385d += i11;
            i10++;
        }
    }

    private void g(c cVar) {
        b bVar = (b) this.f59370f.get(cVar);
        if (bVar != null) {
            bVar.f59379a.disable(bVar.f59380b);
        }
    }

    private void h() {
        Iterator it = this.f59371g.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f59384c.isEmpty()) {
                g(cVar);
                it.remove();
            }
        }
    }

    private void i(c cVar) {
        this.f59371g.add(cVar);
        b bVar = (b) this.f59370f.get(cVar);
        if (bVar != null) {
            bVar.f59379a.enable(bVar.f59380b);
        }
    }

    private static Object j(Object obj) {
        return AbstractConcatenatedTimeline.getChildPeriodUidFromConcatenatedUid(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z.b k(c cVar, z.b bVar) {
        for (int i10 = 0; i10 < cVar.f59384c.size(); i10++) {
            if (((z.b) cVar.f59384c.get(i10)).f60803d == bVar.f60803d) {
                return bVar.copyWithPeriodUid(m(cVar, bVar.f60800a));
            }
        }
        return null;
    }

    private static Object l(Object obj) {
        return AbstractConcatenatedTimeline.getChildTimelineUidFromConcatenatedUid(obj);
    }

    private static Object m(c cVar, Object obj) {
        return AbstractConcatenatedTimeline.getConcatenatedUid(cVar.f59383b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(c cVar, int i10) {
        return i10 + cVar.f59385d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(io.bidmachine.media3.exoplayer.source.z zVar, Timeline timeline) {
        this.f59369e.onPlaylistUpdateRequested();
    }

    private void p(c cVar) {
        if (cVar.f59386e && cVar.f59384c.isEmpty()) {
            b bVar = (b) Assertions.checkNotNull((b) this.f59370f.remove(cVar));
            bVar.f59379a.releaseSource(bVar.f59380b);
            bVar.f59379a.removeEventListener(bVar.f59381c);
            bVar.f59379a.removeDrmEventListener(bVar.f59381c);
            this.f59371g.remove(cVar);
        }
    }

    private void q(c cVar) {
        MaskingMediaSource maskingMediaSource = cVar.f59382a;
        z.c cVar2 = new z.c() { // from class: io.bidmachine.media3.exoplayer.s3
            @Override // io.bidmachine.media3.exoplayer.source.z.c
            public final void onSourceInfoRefreshed(io.bidmachine.media3.exoplayer.source.z zVar, Timeline timeline) {
                this.f60412a.o(zVar, timeline);
            }
        };
        a aVar = new a(cVar);
        this.f59370f.put(cVar, new b(maskingMediaSource, cVar2, aVar));
        maskingMediaSource.addEventListener(Util.createHandlerForCurrentOrMainLooper(), aVar);
        maskingMediaSource.addDrmEventListener(Util.createHandlerForCurrentOrMainLooper(), aVar);
        maskingMediaSource.prepareSource(cVar2, this.f59376l, this.f59365a);
    }

    private void r(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVar = (c) this.f59366b.remove(i12);
            this.f59368d.remove(cVar.f59383b);
            f(i12, -cVar.f59382a.getTimeline().getWindowCount());
            cVar.f59386e = true;
            if (this.f59375k) {
                p(cVar);
            }
        }
    }

    public Timeline addMediaSources(int i10, List<c> list, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        if (!list.isEmpty()) {
            this.f59374j = y0Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = (c) this.f59366b.get(i11 - 1);
                    cVar.reset(cVar2.f59385d + cVar2.f59382a.getTimeline().getWindowCount());
                } else {
                    cVar.reset(0);
                }
                f(i11, cVar.f59382a.getTimeline().getWindowCount());
                this.f59366b.add(i11, cVar);
                this.f59368d.put(cVar.f59383b, cVar);
                if (this.f59375k) {
                    q(cVar);
                    if (this.f59367c.isEmpty()) {
                        this.f59371g.add(cVar);
                    } else {
                        g(cVar);
                    }
                }
            }
        }
        return createTimeline();
    }

    public Timeline clear(@Nullable io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        if (y0Var == null) {
            y0Var = this.f59374j.cloneAndClear();
        }
        this.f59374j = y0Var;
        r(0, getSize());
        return createTimeline();
    }

    public io.bidmachine.media3.exoplayer.source.y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        Object objL = l(bVar.f60800a);
        z.b bVarCopyWithPeriodUid = bVar.copyWithPeriodUid(j(bVar.f60800a));
        c cVar = (c) Assertions.checkNotNull((c) this.f59368d.get(objL));
        i(cVar);
        cVar.f59384c.add(bVarCopyWithPeriodUid);
        io.bidmachine.media3.exoplayer.source.w wVarCreatePeriod = cVar.f59382a.createPeriod(bVarCopyWithPeriodUid, bVar2, j10);
        this.f59367c.put(wVarCreatePeriod, cVar);
        h();
        return wVarCreatePeriod;
    }

    public Timeline createTimeline() {
        if (this.f59366b.isEmpty()) {
            return Timeline.f57639a;
        }
        int windowCount = 0;
        for (int i10 = 0; i10 < this.f59366b.size(); i10++) {
            c cVar = (c) this.f59366b.get(i10);
            cVar.f59385d = windowCount;
            windowCount += cVar.f59382a.getTimeline().getWindowCount();
        }
        return new i4(this.f59366b, this.f59374j);
    }

    public io.bidmachine.media3.exoplayer.source.y0 getShuffleOrder() {
        return this.f59374j;
    }

    public int getSize() {
        return this.f59366b.size();
    }

    public boolean isPrepared() {
        return this.f59375k;
    }

    public Timeline moveMediaSource(int i10, int i11, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        return moveMediaSourceRange(i10, i10 + 1, i11, y0Var);
    }

    public Timeline moveMediaSourceRange(int i10, int i11, int i12, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        Assertions.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= getSize() && i12 >= 0);
        this.f59374j = y0Var;
        if (i10 == i11 || i10 == i12) {
            return createTimeline();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int windowCount = ((c) this.f59366b.get(iMin)).f59385d;
        Util.moveItems(this.f59366b, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = (c) this.f59366b.get(iMin);
            cVar.f59385d = windowCount;
            windowCount += cVar.f59382a.getTimeline().getWindowCount();
            iMin++;
        }
        return createTimeline();
    }

    public void prepare(@Nullable p7.i iVar) {
        Assertions.checkState(!this.f59375k);
        this.f59376l = iVar;
        for (int i10 = 0; i10 < this.f59366b.size(); i10++) {
            c cVar = (c) this.f59366b.get(i10);
            q(cVar);
            this.f59371g.add(cVar);
        }
        this.f59375k = true;
    }

    public void release() {
        for (b bVar : this.f59370f.values()) {
            try {
                bVar.f59379a.releaseSource(bVar.f59380b);
            } catch (RuntimeException e10) {
                Log.e("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f59379a.removeEventListener(bVar.f59381c);
            bVar.f59379a.removeDrmEventListener(bVar.f59381c);
        }
        this.f59370f.clear();
        this.f59371g.clear();
        this.f59375k = false;
    }

    public void releasePeriod(io.bidmachine.media3.exoplayer.source.y yVar) {
        c cVar = (c) Assertions.checkNotNull((c) this.f59367c.remove(yVar));
        cVar.f59382a.releasePeriod(yVar);
        cVar.f59384c.remove(((io.bidmachine.media3.exoplayer.source.w) yVar).f60780a);
        if (!this.f59367c.isEmpty()) {
            h();
        }
        p(cVar);
    }

    public Timeline removeMediaSourceRange(int i10, int i11, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        Assertions.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= getSize());
        this.f59374j = y0Var;
        r(i10, i11);
        return createTimeline();
    }

    public Timeline setMediaSources(List<c> list, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        r(0, this.f59366b.size());
        return addMediaSources(this.f59366b.size(), list, y0Var);
    }

    public Timeline setShuffleOrder(io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        int size = getSize();
        if (y0Var.getLength() != size) {
            y0Var = y0Var.cloneAndClear().cloneAndInsert(0, size);
        }
        this.f59374j = y0Var;
        return createTimeline();
    }

    public Timeline updateMediaSourcesWithMediaItems(int i10, int i11, List<MediaItem> list) {
        Assertions.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= getSize());
        Assertions.checkArgument(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            ((c) this.f59366b.get(i12)).f59382a.updateMediaItem(list.get(i12 - i10));
        }
        return createTimeline();
    }
}
