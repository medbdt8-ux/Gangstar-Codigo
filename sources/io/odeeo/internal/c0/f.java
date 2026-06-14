package io.odeeo.internal.c0;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.c0.u;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.h.g;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class f<T> extends io.odeeo.internal.c0.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap<T, b<T>> f70521g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Handler f70522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.r0.b0 f70523i;

    public final class a implements u, io.odeeo.internal.h.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f70524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u.a f70525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g.a f70526c;

        public a(T t10) {
            this.f70525b = f.this.b(null);
            this.f70526c = f.this.a((t.a) null);
            this.f70524a = t10;
        }

        public final boolean a(int i10, @Nullable t.a aVar) {
            t.a aVarA;
            if (aVar != null) {
                aVarA = f.this.a(this.f70524a, aVar);
                if (aVarA == null) {
                    return false;
                }
            } else {
                aVarA = null;
            }
            int iA = f.this.a((Object) this.f70524a, i10);
            u.a aVar2 = this.f70525b;
            if (aVar2.f70669a != iA || !io.odeeo.internal.s0.g0.areEqual(aVar2.f70670b, aVarA)) {
                this.f70525b = f.this.a(iA, aVarA, 0L);
            }
            g.a aVar3 = this.f70526c;
            if (aVar3.f72281a == iA && io.odeeo.internal.s0.g0.areEqual(aVar3.f72282b, aVarA)) {
                return true;
            }
            this.f70526c = f.this.a(iA, aVarA);
            return true;
        }

        @Override // io.odeeo.internal.c0.u
        public void onDownstreamFormatChanged(int i10, @Nullable t.a aVar, q qVar) {
            if (a(i10, aVar)) {
                this.f70525b.downstreamFormatChanged(a(qVar));
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmKeysLoaded(int i10, @Nullable t.a aVar) {
            if (a(i10, aVar)) {
                this.f70526c.drmKeysLoaded();
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmKeysRemoved(int i10, @Nullable t.a aVar) {
            if (a(i10, aVar)) {
                this.f70526c.drmKeysRemoved();
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmKeysRestored(int i10, @Nullable t.a aVar) {
            if (a(i10, aVar)) {
                this.f70526c.drmKeysRestored();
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
                this.f70526c.drmSessionManagerError(exc);
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmSessionReleased(int i10, @Nullable t.a aVar) {
            if (a(i10, aVar)) {
                this.f70526c.drmSessionReleased();
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onLoadCanceled(int i10, @Nullable t.a aVar, n nVar, q qVar) {
            if (a(i10, aVar)) {
                this.f70525b.loadCanceled(nVar, a(qVar));
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onLoadCompleted(int i10, @Nullable t.a aVar, n nVar, q qVar) {
            if (a(i10, aVar)) {
                this.f70525b.loadCompleted(nVar, a(qVar));
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onLoadError(int i10, @Nullable t.a aVar, n nVar, q qVar, IOException iOException, boolean z10) {
            if (a(i10, aVar)) {
                this.f70525b.loadError(nVar, a(qVar), iOException, z10);
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onLoadStarted(int i10, @Nullable t.a aVar, n nVar, q qVar) {
            if (a(i10, aVar)) {
                this.f70525b.loadStarted(nVar, a(qVar));
            }
        }

        @Override // io.odeeo.internal.c0.u
        public void onUpstreamDiscarded(int i10, @Nullable t.a aVar, q qVar) {
            if (a(i10, aVar)) {
                this.f70525b.upstreamDiscarded(a(qVar));
            }
        }

        @Override // io.odeeo.internal.h.g
        public void onDrmSessionAcquired(int i10, @Nullable t.a aVar, int i11) {
            if (a(i10, aVar)) {
                this.f70526c.drmSessionAcquired(i11);
            }
        }

        public final q a(q qVar) {
            long jA = f.this.a(this.f70524a, qVar.f70662f);
            long jA2 = f.this.a(this.f70524a, qVar.f70663g);
            return (jA == qVar.f70662f && jA2 == qVar.f70663g) ? qVar : new q(qVar.f70657a, qVar.f70658b, qVar.f70659c, qVar.f70660d, qVar.f70661e, jA, jA2);
        }
    }

    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f70528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t.b f70529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f<T>.a f70530c;

        public b(t tVar, t.b bVar, f<T>.a aVar) {
            this.f70528a = tVar;
            this.f70529b = bVar;
            this.f70530c = aVar;
        }
    }

    public int a(T t10, int i10) {
        return i10;
    }

    @Override // io.odeeo.internal.c0.a
    @CallSuper
    public void b() {
        for (b<T> bVar : this.f70521g.values()) {
            bVar.f70528a.enable(bVar.f70529b);
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract void a(T t10, t tVar, y0 y0Var);

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    @CallSuper
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator<b<T>> it = this.f70521g.values().iterator();
        while (it.hasNext()) {
            it.next().f70528a.maybeThrowSourceInfoRefreshError();
        }
    }

    @Override // io.odeeo.internal.c0.a
    @CallSuper
    public void prepareSourceInternal(@Nullable io.odeeo.internal.r0.b0 b0Var) {
        this.f70523i = b0Var;
        this.f70522h = io.odeeo.internal.s0.g0.createHandlerForCurrentLooper();
    }

    @Override // io.odeeo.internal.c0.a
    @CallSuper
    public void releaseSourceInternal() {
        for (b<T> bVar : this.f70521g.values()) {
            bVar.f70528a.releaseSource(bVar.f70529b);
            bVar.f70528a.removeEventListener(bVar.f70530c);
            bVar.f70528a.removeDrmEventListener(bVar.f70530c);
        }
        this.f70521g.clear();
    }

    public long a(T t10, long j10) {
        return j10;
    }

    @Nullable
    public t.a a(T t10, t.a aVar) {
        return aVar;
    }

    @Override // io.odeeo.internal.c0.a
    @CallSuper
    public void a() {
        for (b<T> bVar : this.f70521g.values()) {
            bVar.f70528a.disable(bVar.f70529b);
        }
    }

    public final void a(final T t10, t tVar) {
        io.odeeo.internal.s0.a.checkArgument(!this.f70521g.containsKey(t10));
        t.b bVar = new t.b() { // from class: ya.e
            @Override // io.odeeo.internal.c0.t.b
            public final void onSourceInfoRefreshed(io.odeeo.internal.c0.t tVar2, y0 y0Var) {
                this.f83409a.a(t10, tVar2, y0Var);
            }
        };
        a aVar = new a(t10);
        this.f70521g.put(t10, new b<>(tVar, bVar, aVar));
        tVar.addEventListener((Handler) io.odeeo.internal.s0.a.checkNotNull(this.f70522h), aVar);
        tVar.addDrmEventListener((Handler) io.odeeo.internal.s0.a.checkNotNull(this.f70522h), aVar);
        tVar.prepareSource(bVar, this.f70523i);
        if (c()) {
            return;
        }
        tVar.disable(bVar);
    }

    public final void a(T t10) {
        b bVar = (b) io.odeeo.internal.s0.a.checkNotNull(this.f70521g.remove(t10));
        bVar.f70528a.releaseSource(bVar.f70529b);
        bVar.f70528a.removeEventListener(bVar.f70530c);
        bVar.f70528a.removeDrmEventListener(bVar.f70530c);
    }
}
