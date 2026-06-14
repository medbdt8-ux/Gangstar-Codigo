package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.util.GlideSuppliers;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final h f10453k = new GenericTransitionOptions();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.b f10454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GlideSuppliers.b f10455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0.g f10456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Glide.a f10457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f10458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f10459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f10460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f10461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f10462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RequestOptions f10463j;

    public b(@NonNull Context context, @NonNull t.b bVar, @NonNull GlideSuppliers.b bVar2, @NonNull g0.g gVar, @NonNull Glide.a aVar, @NonNull Map<Class<?>, h> map, @NonNull List<com.bumptech.glide.request.g> list, @NonNull i iVar, @NonNull c cVar, int i10) {
        super(context.getApplicationContext());
        this.f10454a = bVar;
        this.f10456c = gVar;
        this.f10457d = aVar;
        this.f10458e = list;
        this.f10459f = map;
        this.f10460g = iVar;
        this.f10461h = cVar;
        this.f10462i = i10;
        this.f10455b = GlideSuppliers.memorize(bVar2);
    }

    @NonNull
    public <X> ViewTarget<ImageView, X> buildImageViewTarget(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f10456c.buildTarget(imageView, cls);
    }

    @NonNull
    public t.b getArrayPool() {
        return this.f10454a;
    }

    public List<com.bumptech.glide.request.g> getDefaultRequestListeners() {
        return this.f10458e;
    }

    public synchronized RequestOptions getDefaultRequestOptions() {
        try {
            if (this.f10463j == null) {
                this.f10463j = (RequestOptions) this.f10457d.build().lock();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10463j;
    }

    @NonNull
    public <T> h getDefaultTransitionOptions(@NonNull Class<T> cls) {
        h hVar = (h) this.f10459f.get(cls);
        if (hVar == null) {
            for (Map.Entry entry : this.f10459f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    hVar = (h) entry.getValue();
                }
            }
        }
        return hVar == null ? f10453k : hVar;
    }

    @NonNull
    public i getEngine() {
        return this.f10460g;
    }

    public c getExperiments() {
        return this.f10461h;
    }

    public int getLogLevel() {
        return this.f10462i;
    }

    @NonNull
    public Registry getRegistry() {
        return (Registry) this.f10455b.get();
    }
}
