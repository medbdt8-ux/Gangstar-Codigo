package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.GlideTrace;
import com.bumptech.glide.util.pool.StateVerifier;
import com.ironsource.C3411b4;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class SingleRequest<R> implements e, g0.h, h {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StateVerifier f11132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f11133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f11134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RequestCoordinator f11135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f11136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.b f11137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f11138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f11139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a f11140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f11141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f11142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Priority f11143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final g0.i f11144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f11145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h0.c f11146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f11147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private s f11148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private i.d f11149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f11150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile com.bumptech.glide.load.engine.i f11151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Status f11152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f11153x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f11154y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f11155z;

    private enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, com.bumptech.glide.b bVar, Object obj, Object obj2, Class cls, a aVar, int i10, int i11, Priority priority, g0.i iVar, g gVar, List list, RequestCoordinator requestCoordinator, com.bumptech.glide.load.engine.i iVar2, h0.c cVar, Executor executor) {
        this.f11131b = E ? String.valueOf(super.hashCode()) : null;
        this.f11132c = StateVerifier.newInstance();
        this.f11133d = obj;
        this.f11136g = context;
        this.f11137h = bVar;
        this.f11138i = obj2;
        this.f11139j = cls;
        this.f11140k = aVar;
        this.f11141l = i10;
        this.f11142m = i11;
        this.f11143n = priority;
        this.f11144o = iVar;
        this.f11134e = gVar;
        this.f11145p = list;
        this.f11135f = requestCoordinator;
        this.f11151v = iVar2;
        this.f11146q = cVar;
        this.f11147r = executor;
        this.f11152w = Status.PENDING;
        if (this.D == null && bVar.getExperiments().isEnabled(a.d.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void a() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean b() {
        RequestCoordinator requestCoordinator = this.f11135f;
        return requestCoordinator == null || requestCoordinator.canNotifyCleared(this);
    }

    private boolean c() {
        RequestCoordinator requestCoordinator = this.f11135f;
        return requestCoordinator == null || requestCoordinator.canNotifyStatusChanged(this);
    }

    private boolean d() {
        RequestCoordinator requestCoordinator = this.f11135f;
        return requestCoordinator == null || requestCoordinator.canSetImage(this);
    }

    private void e() {
        a();
        this.f11132c.throwIfRecycled();
        this.f11144o.removeCallback(this);
        i.d dVar = this.f11149t;
        if (dVar != null) {
            dVar.cancel();
            this.f11149t = null;
        }
    }

    private void f(Object obj) {
        List<g> list = this.f11145p;
        if (list == null) {
            return;
        }
        for (g gVar : list) {
            if (gVar instanceof c) {
                ((c) gVar).onRequestStarted(obj);
            }
        }
    }

    private Drawable g() {
        if (this.f11153x == null) {
            Drawable errorPlaceholder = this.f11140k.getErrorPlaceholder();
            this.f11153x = errorPlaceholder;
            if (errorPlaceholder == null && this.f11140k.getErrorId() > 0) {
                this.f11153x = k(this.f11140k.getErrorId());
            }
        }
        return this.f11153x;
    }

    private Drawable h() {
        if (this.f11155z == null) {
            Drawable fallbackDrawable = this.f11140k.getFallbackDrawable();
            this.f11155z = fallbackDrawable;
            if (fallbackDrawable == null && this.f11140k.getFallbackId() > 0) {
                this.f11155z = k(this.f11140k.getFallbackId());
            }
        }
        return this.f11155z;
    }

    private Drawable i() {
        if (this.f11154y == null) {
            Drawable placeholderDrawable = this.f11140k.getPlaceholderDrawable();
            this.f11154y = placeholderDrawable;
            if (placeholderDrawable == null && this.f11140k.getPlaceholderId() > 0) {
                this.f11154y = k(this.f11140k.getPlaceholderId());
            }
        }
        return this.f11154y;
    }

    private boolean j() {
        RequestCoordinator requestCoordinator = this.f11135f;
        return requestCoordinator == null || !requestCoordinator.getRoot().isAnyResourceSet();
    }

    private Drawable k(int i10) {
        return DrawableDecoderCompat.getDrawable(this.f11136g, i10, this.f11140k.getTheme() != null ? this.f11140k.getTheme() : this.f11136g.getTheme());
    }

    private void l(String str) {
        Log.v("GlideRequest", str + " this: " + this.f11131b);
    }

    private static int m(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    private void n() {
        RequestCoordinator requestCoordinator = this.f11135f;
        if (requestCoordinator != null) {
            requestCoordinator.onRequestFailed(this);
        }
    }

    private void o() {
        RequestCoordinator requestCoordinator = this.f11135f;
        if (requestCoordinator != null) {
            requestCoordinator.onRequestSuccess(this);
        }
    }

    public static <R> SingleRequest<R> obtain(Context context, com.bumptech.glide.b bVar, Object obj, Object obj2, Class<R> cls, a aVar, int i10, int i11, Priority priority, g0.i iVar, g gVar, @Nullable List<g> list, RequestCoordinator requestCoordinator, com.bumptech.glide.load.engine.i iVar2, h0.c cVar, Executor executor) {
        return new SingleRequest<>(context, bVar, obj, obj2, cls, aVar, i10, i11, priority, iVar, gVar, list, requestCoordinator, iVar2, cVar, executor);
    }

    private void p(GlideException glideException, int i10) {
        boolean zOnLoadFailed;
        this.f11132c.throwIfRecycled();
        synchronized (this.f11133d) {
            try {
                glideException.setOrigin(this.D);
                int logLevel = this.f11137h.getLogLevel();
                if (logLevel <= i10) {
                    Log.w("Glide", "Load failed for [" + this.f11138i + "] with dimensions [" + this.A + "x" + this.B + C3411b4.j.f36702e, glideException);
                    if (logLevel <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.f11149t = null;
                this.f11152w = Status.FAILED;
                n();
                boolean z10 = true;
                this.C = true;
                try {
                    List list = this.f11145p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zOnLoadFailed = false;
                        while (it.hasNext()) {
                            zOnLoadFailed |= ((g) it.next()).onLoadFailed(glideException, this.f11138i, this.f11144o, j());
                        }
                    } else {
                        zOnLoadFailed = false;
                    }
                    g gVar = this.f11134e;
                    if (gVar == null || !gVar.onLoadFailed(glideException, this.f11138i, this.f11144o, j())) {
                        z10 = false;
                    }
                    if (!(zOnLoadFailed | z10)) {
                        r();
                    }
                    this.C = false;
                    GlideTrace.endSectionAsync("GlideRequest", this.f11130a);
                } catch (Throwable th) {
                    this.C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void q(s sVar, Object obj, DataSource dataSource, boolean z10) {
        boolean zOnResourceReady;
        boolean zJ = j();
        this.f11152w = Status.COMPLETE;
        this.f11148s = sVar;
        if (this.f11137h.getLogLevel() <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + dataSource + " for " + this.f11138i + " with size [" + this.A + "x" + this.B + "] in " + LogTime.getElapsedMillis(this.f11150u) + " ms");
        }
        o();
        boolean z11 = true;
        this.C = true;
        try {
            List list = this.f11145p;
            if (list != null) {
                Iterator it = list.iterator();
                zOnResourceReady = false;
                while (it.hasNext()) {
                    zOnResourceReady |= ((g) it.next()).onResourceReady(obj, this.f11138i, this.f11144o, dataSource, zJ);
                }
            } else {
                zOnResourceReady = false;
            }
            g gVar = this.f11134e;
            if (gVar == null || !gVar.onResourceReady(obj, this.f11138i, this.f11144o, dataSource, zJ)) {
                z11 = false;
            }
            if (!(z11 | zOnResourceReady)) {
                this.f11144o.onResourceReady(obj, this.f11146q.build(dataSource, zJ));
            }
            this.C = false;
            GlideTrace.endSectionAsync("GlideRequest", this.f11130a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    private void r() {
        if (c()) {
            Drawable drawableH = this.f11138i == null ? h() : null;
            if (drawableH == null) {
                drawableH = g();
            }
            if (drawableH == null) {
                drawableH = i();
            }
            this.f11144o.onLoadFailed(drawableH);
        }
    }

    @Override // com.bumptech.glide.request.e
    public void begin() {
        synchronized (this.f11133d) {
            try {
                a();
                this.f11132c.throwIfRecycled();
                this.f11150u = LogTime.getLogTime();
                Object obj = this.f11138i;
                if (obj == null) {
                    if (Util.isValidDimensions(this.f11141l, this.f11142m)) {
                        this.A = this.f11141l;
                        this.B = this.f11142m;
                    }
                    p(new GlideException("Received null model"), h() == null ? 5 : 3);
                    return;
                }
                Status status = this.f11152w;
                Status status2 = Status.RUNNING;
                if (status == status2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    onResourceReady(this.f11148s, DataSource.MEMORY_CACHE, false);
                    return;
                }
                f(obj);
                this.f11130a = GlideTrace.beginSectionAsync("GlideRequest");
                Status status3 = Status.WAITING_FOR_SIZE;
                this.f11152w = status3;
                if (Util.isValidDimensions(this.f11141l, this.f11142m)) {
                    onSizeReady(this.f11141l, this.f11142m);
                } else {
                    this.f11144o.getSize(this);
                }
                Status status4 = this.f11152w;
                if ((status4 == status2 || status4 == status3) && c()) {
                    this.f11144o.onLoadStarted(i());
                }
                if (E) {
                    l("finished run method in " + LogTime.getElapsedMillis(this.f11150u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        synchronized (this.f11133d) {
            try {
                a();
                this.f11132c.throwIfRecycled();
                Status status = this.f11152w;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                e();
                s sVar = this.f11148s;
                if (sVar != null) {
                    this.f11148s = null;
                } else {
                    sVar = null;
                }
                if (b()) {
                    this.f11144o.onLoadCleared(i());
                }
                GlideTrace.endSectionAsync("GlideRequest", this.f11130a);
                this.f11152w = status2;
                if (sVar != null) {
                    this.f11151v.release(sVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.h
    public Object getLock() {
        this.f11132c.throwIfRecycled();
        return this.f11133d;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isAnyResourceSet() {
        boolean z10;
        synchronized (this.f11133d) {
            z10 = this.f11152w == Status.COMPLETE;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isCleared() {
        boolean z10;
        synchronized (this.f11133d) {
            z10 = this.f11152w == Status.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isComplete() {
        boolean z10;
        synchronized (this.f11133d) {
            z10 = this.f11152w == Status.COMPLETE;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isEquivalentTo(e eVar) {
        int i10;
        int i11;
        Object obj;
        Class cls;
        a aVar;
        Priority priority;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class cls2;
        a aVar2;
        Priority priority2;
        int size2;
        if (!(eVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f11133d) {
            try {
                i10 = this.f11141l;
                i11 = this.f11142m;
                obj = this.f11138i;
                cls = this.f11139j;
                aVar = this.f11140k;
                priority = this.f11143n;
                List list = this.f11145p;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        SingleRequest singleRequest = (SingleRequest) eVar;
        synchronized (singleRequest.f11133d) {
            try {
                i12 = singleRequest.f11141l;
                i13 = singleRequest.f11142m;
                obj2 = singleRequest.f11138i;
                cls2 = singleRequest.f11139j;
                aVar2 = singleRequest.f11140k;
                priority2 = singleRequest.f11143n;
                List list2 = singleRequest.f11145p;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i10 == i12 && i11 == i13 && Util.bothModelsNullEquivalentOrEquals(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f11133d) {
            try {
                Status status = this.f11152w;
                z10 = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.h
    public void onLoadFailed(GlideException glideException) {
        p(glideException, 5);
    }

    @Override // com.bumptech.glide.request.h
    public void onResourceReady(s sVar, DataSource dataSource, boolean z10) {
        this.f11132c.throwIfRecycled();
        s sVar2 = null;
        try {
            synchronized (this.f11133d) {
                try {
                    this.f11149t = null;
                    if (sVar == null) {
                        onLoadFailed(new GlideException("Expected to receive a Resource<R> with an object of " + this.f11139j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = sVar.get();
                    try {
                        if (obj != null && this.f11139j.isAssignableFrom(obj.getClass())) {
                            if (d()) {
                                q(sVar, obj, dataSource, z10);
                                return;
                            }
                            this.f11148s = null;
                            this.f11152w = Status.COMPLETE;
                            GlideTrace.endSectionAsync("GlideRequest", this.f11130a);
                            this.f11151v.release(sVar);
                            return;
                        }
                        this.f11148s = null;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected to receive an object of ");
                        sb2.append(this.f11139j);
                        sb2.append(" but instead got ");
                        sb2.append(obj != null ? obj.getClass() : "");
                        sb2.append("{");
                        sb2.append(obj);
                        sb2.append("} inside Resource{");
                        sb2.append(sVar);
                        sb2.append("}.");
                        sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        onLoadFailed(new GlideException(sb2.toString()));
                        this.f11151v.release(sVar);
                    } catch (Throwable th) {
                        sVar2 = sVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (sVar2 != null) {
                this.f11151v.release(sVar2);
            }
            throw th3;
        }
    }

    @Override // g0.h
    public void onSizeReady(int i10, int i11) throws Throwable {
        Object obj;
        this.f11132c.throwIfRecycled();
        Object obj2 = this.f11133d;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = E;
                    if (z10) {
                        l("Got onSizeReady in " + LogTime.getElapsedMillis(this.f11150u));
                    }
                    if (this.f11152w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        this.f11152w = status;
                        float sizeMultiplier = this.f11140k.getSizeMultiplier();
                        this.A = m(i10, sizeMultiplier);
                        this.B = m(i11, sizeMultiplier);
                        if (z10) {
                            l("finished setup for calling load in " + LogTime.getElapsedMillis(this.f11150u));
                        }
                        obj = obj2;
                        try {
                            this.f11149t = this.f11151v.load(this.f11137h, this.f11138i, this.f11140k.getSignature(), this.A, this.B, this.f11140k.getResourceClass(), this.f11139j, this.f11143n, this.f11140k.getDiskCacheStrategy(), this.f11140k.getTransformations(), this.f11140k.isTransformationRequired(), this.f11140k.b(), this.f11140k.getOptions(), this.f11140k.isMemoryCacheable(), this.f11140k.getUseUnlimitedSourceGeneratorsPool(), this.f11140k.getUseAnimationPool(), this.f11140k.getOnlyRetrieveFromCache(), this, this.f11147r);
                            if (this.f11152w != status) {
                                this.f11149t = null;
                            }
                            if (z10) {
                                l("finished onSizeReady in " + LogTime.getElapsedMillis(this.f11150u));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        synchronized (this.f11133d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.f11133d) {
            obj = this.f11138i;
            cls = this.f11139j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + C3411b4.j.f36702e;
    }
}
