package com.bumptech.glide;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.cache.a;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.manager.r;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import t.j;
import u.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f10435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t.d f10436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t.b f10437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u.b f10438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GlideExecutor f10439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private GlideExecutor f10440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a.InterfaceC0156a f10441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private u.c f10442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.bumptech.glide.manager.d f10443k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r.b f10446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private GlideExecutor f10447o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f10448p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f10449q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10433a = new ArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c.a f10434b = new c.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10444l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Glide.a f10445m = new C0152a();

    /* JADX INFO: renamed from: com.bumptech.glide.a$a, reason: collision with other inner class name */
    class C0152a implements Glide.a {
        C0152a() {
        }

        @Override // com.bumptech.glide.Glide.a
        @NonNull
        public RequestOptions build() {
            return new RequestOptions();
        }
    }

    class b implements Glide.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RequestOptions f10451a;

        b(RequestOptions requestOptions) {
            this.f10451a = requestOptions;
        }

        @Override // com.bumptech.glide.Glide.a
        @NonNull
        public RequestOptions build() {
            RequestOptions requestOptions = this.f10451a;
            return requestOptions != null ? requestOptions : new RequestOptions();
        }
    }

    static final class c implements c.b {
        c() {
        }
    }

    public static final class d implements c.b {
    }

    public static final class e implements c.b {
    }

    Glide a(Context context, List list, e0.a aVar) {
        if (this.f10439g == null) {
            this.f10439g = GlideExecutor.newSourceExecutor();
        }
        if (this.f10440h == null) {
            this.f10440h = GlideExecutor.newDiskCacheExecutor();
        }
        if (this.f10447o == null) {
            this.f10447o = GlideExecutor.newAnimationExecutor();
        }
        if (this.f10442j == null) {
            this.f10442j = new c.a(context).build();
        }
        if (this.f10443k == null) {
            this.f10443k = new com.bumptech.glide.manager.f();
        }
        if (this.f10436d == null) {
            int bitmapPoolSize = this.f10442j.getBitmapPoolSize();
            if (bitmapPoolSize > 0) {
                this.f10436d = new j(bitmapPoolSize);
            } else {
                this.f10436d = new t.e();
            }
        }
        if (this.f10437e == null) {
            this.f10437e = new t.i(this.f10442j.getArrayPoolSizeInBytes());
        }
        if (this.f10438f == null) {
            this.f10438f = new u.a(this.f10442j.getMemoryCacheSize());
        }
        if (this.f10441i == null) {
            this.f10441i = new com.bumptech.glide.load.engine.cache.e(context);
        }
        if (this.f10435c == null) {
            this.f10435c = new i(this.f10438f, this.f10441i, this.f10440h, this.f10439g, GlideExecutor.newUnlimitedSourceExecutor(), this.f10447o, this.f10448p);
        }
        List list2 = this.f10449q;
        if (list2 == null) {
            this.f10449q = Collections.emptyList();
        } else {
            this.f10449q = Collections.unmodifiableList(list2);
        }
        com.bumptech.glide.c cVarC = this.f10434b.c();
        return new Glide(context, this.f10435c, this.f10438f, this.f10436d, this.f10437e, new r(this.f10446n, cVarC), this.f10443k, this.f10444l, this.f10445m, this.f10433a, this.f10449q, list, aVar, cVarC);
    }

    @NonNull
    public a addGlobalRequestListener(@NonNull com.bumptech.glide.request.g gVar) {
        if (this.f10449q == null) {
            this.f10449q = new ArrayList();
        }
        this.f10449q.add(gVar);
        return this;
    }

    void b(r.b bVar) {
        this.f10446n = bVar;
    }

    @NonNull
    public a setAnimationExecutor(@Nullable GlideExecutor glideExecutor) {
        this.f10447o = glideExecutor;
        return this;
    }

    @NonNull
    public a setArrayPool(@Nullable t.b bVar) {
        this.f10437e = bVar;
        return this;
    }

    @NonNull
    public a setBitmapPool(@Nullable t.d dVar) {
        this.f10436d = dVar;
        return this;
    }

    @NonNull
    public a setConnectivityMonitorFactory(@Nullable com.bumptech.glide.manager.d dVar) {
        this.f10443k = dVar;
        return this;
    }

    @NonNull
    public a setDefaultRequestOptions(@Nullable RequestOptions requestOptions) {
        return setDefaultRequestOptions(new b(requestOptions));
    }

    @NonNull
    public <T> a setDefaultTransitionOptions(@NonNull Class<T> cls, @Nullable h hVar) {
        this.f10433a.put(cls, hVar);
        return this;
    }

    @NonNull
    public a setDiskCache(@Nullable a.InterfaceC0156a interfaceC0156a) {
        this.f10441i = interfaceC0156a;
        return this;
    }

    @NonNull
    public a setDiskCacheExecutor(@Nullable GlideExecutor glideExecutor) {
        this.f10440h = glideExecutor;
        return this;
    }

    public a setImageDecoderEnabledForBitmaps(boolean z10) {
        this.f10434b.d(new c(), z10 && Build.VERSION.SDK_INT >= 29);
        return this;
    }

    @NonNull
    public a setIsActiveResourceRetentionAllowed(boolean z10) {
        this.f10448p = z10;
        return this;
    }

    @NonNull
    public a setLogLevel(int i10) {
        if (i10 < 2 || i10 > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f10444l = i10;
        return this;
    }

    public a setLogRequestOrigins(boolean z10) {
        this.f10434b.d(new d(), z10);
        return this;
    }

    @NonNull
    public a setMemoryCache(@Nullable u.b bVar) {
        this.f10438f = bVar;
        return this;
    }

    @NonNull
    public a setMemorySizeCalculator(@NonNull c.a aVar) {
        return setMemorySizeCalculator(aVar.build());
    }

    @Deprecated
    public a setResizeExecutor(@Nullable GlideExecutor glideExecutor) {
        return setSourceExecutor(glideExecutor);
    }

    @NonNull
    public a setSourceExecutor(@Nullable GlideExecutor glideExecutor) {
        this.f10439g = glideExecutor;
        return this;
    }

    @NonNull
    public a setDefaultRequestOptions(@NonNull Glide.a aVar) {
        this.f10445m = (Glide.a) Preconditions.checkNotNull(aVar);
        return this;
    }

    @NonNull
    public a setMemorySizeCalculator(@Nullable u.c cVar) {
        this.f10442j = cVar;
        return this;
    }
}
