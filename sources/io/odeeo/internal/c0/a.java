package io.odeeo.internal.c0;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.c0.u;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.h.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<t.b> f70421a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<t.b> f70422b = new HashSet<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u.a f70423c = new u.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g.a f70424d = new g.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Looper f70425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public y0 f70426f;

    public void a() {
    }

    @Override // io.odeeo.internal.c0.t
    public final void addDrmEventListener(Handler handler, io.odeeo.internal.h.g gVar) {
        io.odeeo.internal.s0.a.checkNotNull(handler);
        io.odeeo.internal.s0.a.checkNotNull(gVar);
        this.f70424d.addEventListener(handler, gVar);
    }

    @Override // io.odeeo.internal.c0.t
    public final void addEventListener(Handler handler, u uVar) {
        io.odeeo.internal.s0.a.checkNotNull(handler);
        io.odeeo.internal.s0.a.checkNotNull(uVar);
        this.f70423c.addEventListener(handler, uVar);
    }

    public void b() {
    }

    public final boolean c() {
        return !this.f70422b.isEmpty();
    }

    @Override // io.odeeo.internal.c0.t
    public abstract /* synthetic */ r createPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10);

    @Override // io.odeeo.internal.c0.t
    public final void disable(t.b bVar) {
        boolean zIsEmpty = this.f70422b.isEmpty();
        this.f70422b.remove(bVar);
        if (zIsEmpty || !this.f70422b.isEmpty()) {
            return;
        }
        a();
    }

    @Override // io.odeeo.internal.c0.t
    public final void enable(t.b bVar) {
        io.odeeo.internal.s0.a.checkNotNull(this.f70425e);
        boolean zIsEmpty = this.f70422b.isEmpty();
        this.f70422b.add(bVar);
        if (zIsEmpty) {
            b();
        }
    }

    @Override // io.odeeo.internal.c0.t
    @Nullable
    public /* bridge */ /* synthetic */ y0 getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.odeeo.internal.c0.t
    public abstract /* synthetic */ io.odeeo.internal.d.z getMediaItem();

    @Override // io.odeeo.internal.c0.t
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // io.odeeo.internal.c0.t
    public abstract /* synthetic */ void maybeThrowSourceInfoRefreshError() throws IOException;

    @Override // io.odeeo.internal.c0.t
    public final void prepareSource(t.b bVar, @Nullable io.odeeo.internal.r0.b0 b0Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f70425e;
        io.odeeo.internal.s0.a.checkArgument(looper == null || looper == looperMyLooper);
        y0 y0Var = this.f70426f;
        this.f70421a.add(bVar);
        if (this.f70425e == null) {
            this.f70425e = looperMyLooper;
            this.f70422b.add(bVar);
            prepareSourceInternal(b0Var);
        } else if (y0Var != null) {
            enable(bVar);
            bVar.onSourceInfoRefreshed(this, y0Var);
        }
    }

    public abstract void prepareSourceInternal(@Nullable io.odeeo.internal.r0.b0 b0Var);

    @Override // io.odeeo.internal.c0.t
    public abstract /* synthetic */ void releasePeriod(r rVar);

    @Override // io.odeeo.internal.c0.t
    public final void releaseSource(t.b bVar) {
        this.f70421a.remove(bVar);
        if (!this.f70421a.isEmpty()) {
            disable(bVar);
            return;
        }
        this.f70425e = null;
        this.f70426f = null;
        this.f70422b.clear();
        releaseSourceInternal();
    }

    public abstract void releaseSourceInternal();

    @Override // io.odeeo.internal.c0.t
    public final void removeDrmEventListener(io.odeeo.internal.h.g gVar) {
        this.f70424d.removeEventListener(gVar);
    }

    @Override // io.odeeo.internal.c0.t
    public final void removeEventListener(u uVar) {
        this.f70423c.removeEventListener(uVar);
    }

    public final void a(y0 y0Var) {
        this.f70426f = y0Var;
        Iterator<t.b> it = this.f70421a.iterator();
        while (it.hasNext()) {
            it.next().onSourceInfoRefreshed(this, y0Var);
        }
    }

    public final u.a b(@Nullable t.a aVar) {
        return this.f70423c.withParameters(0, aVar, 0L);
    }

    public final u.a a(int i10, @Nullable t.a aVar, long j10) {
        return this.f70423c.withParameters(i10, aVar, j10);
    }

    public final g.a a(@Nullable t.a aVar) {
        return this.f70424d.withParameters(0, aVar);
    }

    public final g.a a(int i10, @Nullable t.a aVar) {
        return this.f70424d.withParameters(i10, aVar);
    }
}
