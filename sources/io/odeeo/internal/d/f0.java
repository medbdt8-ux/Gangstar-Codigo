package io.odeeo.internal.d;

import android.os.Handler;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.f0;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.c0.u;
import io.odeeo.internal.h.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f70964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u.a f70965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g.a f70966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap<c, b> f70967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set<c> f70968h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f70970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.r0.b0 f70971k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.odeeo.internal.c0.f0 f70969i = new f0.a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IdentityHashMap<io.odeeo.internal.c0.r, c> f70962b = new IdentityHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Object, c> f70963c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f70961a = new ArrayList();

    public final class a implements io.odeeo.internal.c0.u, io.odeeo.internal.h.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f70972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u.a f70973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g.a f70974c;

        public a(c cVar) {
            this.f70973b = f0.this.f70965e;
            this.f70974c = f0.this.f70966f;
            this.f70972a = cVar;
        }

        public final boolean a(int i10, @Nullable t.a aVar) {
            t.a aVarB;
            if (aVar != null) {
                aVarB = f0.b(this.f70972a, aVar);
                if (aVarB == null) {
                    return false;
                }
            } else {
                aVarB = null;
            }
            int iB = f0.b(this.f70972a, i10);
            u.a aVar2 = this.f70973b;
            if (aVar2.f70669a != iB || !io.odeeo.internal.s0.g0.areEqual(aVar2.f70670b, aVarB)) {
                this.f70973b = f0.this.f70965e.withParameters(iB, aVarB, 0L);
            }
            g.a aVar3 = this.f70974c;
            if (aVar3.f72281a == iB && io.odeeo.internal.s0.g0.areEqual(aVar3.f72282b, aVarB)) {
                return true;
            }
            this.f70974c = f0.this.f70966f.withParameters(iB, aVarB);
            return true;
        }

        @Override // io.odeeo.internal.c0.u
        public void onDownstreamFormatChanged(int i10, @Nullable t.a aVar, io.odeeo.internal.c0.q qVar) {
            if (a(i10, aVar)) {
                this.f70973b.downstreamFormatChanged(qVar);
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmKeysLoaded(int i10, @Nullable t.a aVar) {
            if (a(i10, aVar)) {
                this.f70974c.drmKeysLoaded();
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmKeysRemoved(int i10, @Nullable t.a aVar) {
            if (a(i10, aVar)) {
                this.f70974c.drmKeysRemoved();
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmKeysRestored(int i10, @Nullable t.a aVar) {
            if (a(i10, aVar)) {
                this.f70974c.drmKeysRestored();
            }
        }

        @Override // io.odeeo.internal.h.g
        @Deprecated
        public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i10, @Nullable t.a aVar) {
            super.onDrmSessionAcquired(i10, aVar);
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmSessionManagerError(int i10, @Nullable t.a aVar, Exception exc) {
            if (a(i10, aVar)) {
                this.f70974c.drmSessionManagerError(exc);
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmSessionReleased(int i10, @Nullable t.a aVar) {
            if (a(i10, aVar)) {
                this.f70974c.drmSessionReleased();
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onLoadCanceled(int i10, @Nullable t.a aVar, io.odeeo.internal.c0.n nVar, io.odeeo.internal.c0.q qVar) {
            if (a(i10, aVar)) {
                this.f70973b.loadCanceled(nVar, qVar);
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onLoadCompleted(int i10, @Nullable t.a aVar, io.odeeo.internal.c0.n nVar, io.odeeo.internal.c0.q qVar) {
            if (a(i10, aVar)) {
                this.f70973b.loadCompleted(nVar, qVar);
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onLoadError(int i10, @Nullable t.a aVar, io.odeeo.internal.c0.n nVar, io.odeeo.internal.c0.q qVar, IOException iOException, boolean z10) {
            if (a(i10, aVar)) {
                this.f70973b.loadError(nVar, qVar, iOException, z10);
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onLoadStarted(int i10, @Nullable t.a aVar, io.odeeo.internal.c0.n nVar, io.odeeo.internal.c0.q qVar) {
            if (a(i10, aVar)) {
                this.f70973b.loadStarted(nVar, qVar);
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onUpstreamDiscarded(int i10, @Nullable t.a aVar, io.odeeo.internal.c0.q qVar) {
            if (a(i10, aVar)) {
                this.f70973b.upstreamDiscarded(qVar);
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmSessionAcquired(int i10, @Nullable t.a aVar, int i11) {
            if (a(i10, aVar)) {
                this.f70974c.drmSessionAcquired(i11);
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.c0.t f70976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t.b f70977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f70978c;

        public b(io.odeeo.internal.c0.t tVar, t.b bVar, a aVar) {
            this.f70976a = tVar;
            this.f70977b = bVar;
            this.f70978c = aVar;
        }
    }

    public static final class c implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.c0.p f70979a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f70982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f70983e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<t.a> f70981c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f70980b = new Object();

        public c(io.odeeo.internal.c0.t tVar, boolean z10) {
            this.f70979a = new io.odeeo.internal.c0.p(tVar, z10);
        }

        @Override // io.odeeo.internal.d.e0
        public y0 getTimeline() {
            return this.f70979a.getTimeline();
        }

        @Override // io.odeeo.internal.d.e0
        public Object getUid() {
            return this.f70980b;
        }

        public void reset(int i10) {
            this.f70982d = i10;
            this.f70983e = false;
            this.f70981c.clear();
        }
    }

    public interface d {
        void onPlaylistUpdateRequested();
    }

    public f0(d dVar, @Nullable io.odeeo.internal.e.a aVar, Handler handler) {
        this.f70964d = dVar;
        u.a aVar2 = new u.a();
        this.f70965e = aVar2;
        g.a aVar3 = new g.a();
        this.f70966f = aVar3;
        this.f70967g = new HashMap<>();
        this.f70968h = new HashSet();
        if (aVar != null) {
            aVar2.addEventListener(handler, aVar);
            aVar3.addEventListener(handler, aVar);
        }
    }

    public y0 addMediaSources(int i10, List<c> list, io.odeeo.internal.c0.f0 f0Var) {
        if (!list.isEmpty()) {
            this.f70969i = f0Var;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = this.f70961a.get(i11 - 1);
                    cVar.reset(cVar2.f70982d + cVar2.f70979a.getTimeline().getWindowCount());
                } else {
                    cVar.reset(0);
                }
                a(i11, cVar.f70979a.getTimeline().getWindowCount());
                this.f70961a.add(i11, cVar);
                this.f70963c.put(cVar.f70980b, cVar);
                if (this.f70970j) {
                    d(cVar);
                    if (this.f70962b.isEmpty()) {
                        this.f70968h.add(cVar);
                    } else {
                        a(cVar);
                    }
                }
            }
        }
        return createTimeline();
    }

    public final void c(c cVar) {
        if (cVar.f70983e && cVar.f70981c.isEmpty()) {
            b bVar = (b) io.odeeo.internal.s0.a.checkNotNull(this.f70967g.remove(cVar));
            bVar.f70976a.releaseSource(bVar.f70977b);
            bVar.f70976a.removeEventListener(bVar.f70978c);
            bVar.f70976a.removeDrmEventListener(bVar.f70978c);
            this.f70968h.remove(cVar);
        }
    }

    public y0 clear(@Nullable io.odeeo.internal.c0.f0 f0Var) {
        if (f0Var == null) {
            f0Var = this.f70969i.cloneAndClear();
        }
        this.f70969i = f0Var;
        b(0, getSize());
        return createTimeline();
    }

    public io.odeeo.internal.c0.r createPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
        Object objB = b(aVar.f70664a);
        t.a aVarCopyWithPeriodUid = aVar.copyWithPeriodUid(a(aVar.f70664a));
        c cVar = (c) io.odeeo.internal.s0.a.checkNotNull(this.f70963c.get(objB));
        b(cVar);
        cVar.f70981c.add(aVarCopyWithPeriodUid);
        io.odeeo.internal.c0.o oVarCreatePeriod = cVar.f70979a.createPeriod(aVarCopyWithPeriodUid, bVar, j10);
        this.f70962b.put(oVarCreatePeriod, cVar);
        a();
        return oVarCreatePeriod;
    }

    public y0 createTimeline() {
        if (this.f70961a.isEmpty()) {
            return y0.f71349a;
        }
        int windowCount = 0;
        for (int i10 = 0; i10 < this.f70961a.size(); i10++) {
            c cVar = this.f70961a.get(i10);
            cVar.f70982d = windowCount;
            windowCount += cVar.f70979a.getTimeline().getWindowCount();
        }
        return new n0(this.f70961a, this.f70969i);
    }

    public final void d(c cVar) {
        io.odeeo.internal.c0.p pVar = cVar.f70979a;
        t.b bVar = new t.b() { // from class: za.d
            @Override // io.odeeo.internal.c0.t.b
            public final void onSourceInfoRefreshed(io.odeeo.internal.c0.t tVar, io.odeeo.internal.d.y0 y0Var) {
                this.f83584a.a(tVar, y0Var);
            }
        };
        a aVar = new a(cVar);
        this.f70967g.put(cVar, new b(pVar, bVar, aVar));
        pVar.addEventListener(io.odeeo.internal.s0.g0.createHandlerForCurrentOrMainLooper(), aVar);
        pVar.addDrmEventListener(io.odeeo.internal.s0.g0.createHandlerForCurrentOrMainLooper(), aVar);
        pVar.prepareSource(bVar, this.f70971k);
    }

    public int getSize() {
        return this.f70961a.size();
    }

    public boolean isPrepared() {
        return this.f70970j;
    }

    public y0 moveMediaSource(int i10, int i11, io.odeeo.internal.c0.f0 f0Var) {
        return moveMediaSourceRange(i10, i10 + 1, i11, f0Var);
    }

    public y0 moveMediaSourceRange(int i10, int i11, int i12, io.odeeo.internal.c0.f0 f0Var) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= getSize() && i12 >= 0);
        this.f70969i = f0Var;
        if (i10 == i11 || i10 == i12) {
            return createTimeline();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int windowCount = this.f70961a.get(iMin).f70982d;
        io.odeeo.internal.s0.g0.moveItems(this.f70961a, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = this.f70961a.get(iMin);
            cVar.f70982d = windowCount;
            windowCount += cVar.f70979a.getTimeline().getWindowCount();
            iMin++;
        }
        return createTimeline();
    }

    public void prepare(@Nullable io.odeeo.internal.r0.b0 b0Var) {
        io.odeeo.internal.s0.a.checkState(!this.f70970j);
        this.f70971k = b0Var;
        for (int i10 = 0; i10 < this.f70961a.size(); i10++) {
            c cVar = this.f70961a.get(i10);
            d(cVar);
            this.f70968h.add(cVar);
        }
        this.f70970j = true;
    }

    public void release() {
        for (b bVar : this.f70967g.values()) {
            try {
                bVar.f70976a.releaseSource(bVar.f70977b);
            } catch (RuntimeException e10) {
                io.odeeo.internal.s0.p.e("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f70976a.removeEventListener(bVar.f70978c);
            bVar.f70976a.removeDrmEventListener(bVar.f70978c);
        }
        this.f70967g.clear();
        this.f70968h.clear();
        this.f70970j = false;
    }

    public void releasePeriod(io.odeeo.internal.c0.r rVar) {
        c cVar = (c) io.odeeo.internal.s0.a.checkNotNull(this.f70962b.remove(rVar));
        cVar.f70979a.releasePeriod(rVar);
        cVar.f70981c.remove(((io.odeeo.internal.c0.o) rVar).f70635a);
        if (!this.f70962b.isEmpty()) {
            a();
        }
        c(cVar);
    }

    public y0 removeMediaSourceRange(int i10, int i11, io.odeeo.internal.c0.f0 f0Var) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= getSize());
        this.f70969i = f0Var;
        b(i10, i11);
        return createTimeline();
    }

    public y0 setMediaSources(List<c> list, io.odeeo.internal.c0.f0 f0Var) {
        b(0, this.f70961a.size());
        return addMediaSources(this.f70961a.size(), list, f0Var);
    }

    public y0 setShuffleOrder(io.odeeo.internal.c0.f0 f0Var) {
        int size = getSize();
        if (f0Var.getLength() != size) {
            f0Var = f0Var.cloneAndClear().cloneAndInsert(0, size);
        }
        this.f70969i = f0Var;
        return createTimeline();
    }

    public final void b(c cVar) {
        this.f70968h.add(cVar);
        b bVar = this.f70967g.get(cVar);
        if (bVar != null) {
            bVar.f70976a.enable(bVar.f70977b);
        }
    }

    public final void a() {
        Iterator<c> it = this.f70968h.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f70981c.isEmpty()) {
                a(next);
                it.remove();
            }
        }
    }

    public final void b(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVarRemove = this.f70961a.remove(i12);
            this.f70963c.remove(cVarRemove.f70980b);
            a(i12, -cVarRemove.f70979a.getTimeline().getWindowCount());
            cVarRemove.f70983e = true;
            if (this.f70970j) {
                c(cVarRemove);
            }
        }
    }

    public final void a(c cVar) {
        b bVar = this.f70967g.get(cVar);
        if (bVar != null) {
            bVar.f70976a.disable(bVar.f70977b);
        }
    }

    @Nullable
    public static t.a b(c cVar, t.a aVar) {
        for (int i10 = 0; i10 < cVar.f70981c.size(); i10++) {
            if (cVar.f70981c.get(i10).f70667d == aVar.f70667d) {
                return aVar.copyWithPeriodUid(a(cVar, aVar.f70664a));
            }
        }
        return null;
    }

    public final void a(int i10, int i11) {
        while (i10 < this.f70961a.size()) {
            this.f70961a.get(i10).f70982d += i11;
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(io.odeeo.internal.c0.t tVar, y0 y0Var) {
        this.f70964d.onPlaylistUpdateRequested();
    }

    public static Object a(Object obj) {
        return io.odeeo.internal.d.a.getChildPeriodUidFromConcatenatedUid(obj);
    }

    public static int b(c cVar, int i10) {
        return i10 + cVar.f70982d;
    }

    public static Object a(c cVar, Object obj) {
        return io.odeeo.internal.d.a.getConcatenatedUid(cVar.f70980b, obj);
    }

    public static Object b(Object obj) {
        return io.odeeo.internal.d.a.getChildTimelineUidFromConcatenatedUid(obj);
    }
}
