package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.manager.c;
import com.bumptech.glide.manager.l;
import com.bumptech.glide.manager.m;
import com.bumptech.glide.manager.s;
import com.bumptech.glide.manager.t;
import com.bumptech.glide.manager.w;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.util.Util;
import g0.i;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g implements ComponentCallbacks2, m, d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final RequestOptions f10512m = (RequestOptions) RequestOptions.decodeTypeOf(Bitmap.class).lock();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final RequestOptions f10513n = (RequestOptions) RequestOptions.decodeTypeOf(c0.c.class).lock();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final RequestOptions f10514o = (RequestOptions) ((RequestOptions) RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.h.f10747c).priority(Priority.LOW)).skipMemoryCache(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Glide f10515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f10516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final l f10517c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f10518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f10519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f10520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f10521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.bumptech.glide.manager.c f10522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CopyOnWriteArrayList f10523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RequestOptions f10524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10525l;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.f10517c.addListener(gVar);
        }
    }

    private static class b extends g0.d {
        b(View view) {
            super(view);
        }

        @Override // g0.d
        protected void d(Drawable drawable) {
        }

        @Override // g0.d, g0.i
        public void onLoadFailed(@Nullable Drawable drawable) {
        }

        @Override // g0.d, g0.i
        public void onResourceReady(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.c cVar) {
        }
    }

    private class c implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f10527a;

        c(t tVar) {
            this.f10527a = tVar;
        }

        @Override // com.bumptech.glide.manager.c.a
        public void onConnectivityChanged(boolean z10) {
            if (z10) {
                synchronized (g.this) {
                    this.f10527a.restartRequests();
                }
            }
        }
    }

    public g(@NonNull Glide glide, @NonNull l lVar, @NonNull s sVar, @NonNull Context context) {
        this(glide, lVar, sVar, new t(), glide.c(), context);
    }

    private void g(i iVar) {
        boolean zF = f(iVar);
        com.bumptech.glide.request.e request = iVar.getRequest();
        if (zF || this.f10515a.i(iVar) || request == null) {
            return;
        }
        iVar.setRequest(null);
        request.clear();
    }

    private synchronized void h(RequestOptions requestOptions) {
        this.f10524k = (RequestOptions) this.f10524k.apply(requestOptions);
    }

    List a() {
        return this.f10523j;
    }

    public g addDefaultRequestListener(com.bumptech.glide.request.g gVar) {
        this.f10523j.add(gVar);
        return this;
    }

    @NonNull
    public synchronized g applyDefaultRequestOptions(@NonNull RequestOptions requestOptions) {
        h(requestOptions);
        return this;
    }

    @NonNull
    @CheckResult
    public <ResourceType> f as(@NonNull Class<ResourceType> cls) {
        return new f(this.f10515a, this, cls, this.f10516b);
    }

    @NonNull
    @CheckResult
    public f asBitmap() {
        return as(Bitmap.class).apply((com.bumptech.glide.request.a) f10512m);
    }

    @NonNull
    @CheckResult
    public f asDrawable() {
        return as(Drawable.class);
    }

    @NonNull
    @CheckResult
    public f asFile() {
        return as(File.class).apply((com.bumptech.glide.request.a) RequestOptions.skipMemoryCacheOf(true));
    }

    @NonNull
    @CheckResult
    public f asGif() {
        return as(c0.c.class).apply((com.bumptech.glide.request.a) f10513n);
    }

    synchronized RequestOptions b() {
        return this.f10524k;
    }

    h c(Class cls) {
        return this.f10515a.d().getDefaultTransitionOptions(cls);
    }

    public void clear(@NonNull View view) {
        clear(new b(view));
    }

    protected synchronized void d(RequestOptions requestOptions) {
        this.f10524k = (RequestOptions) ((RequestOptions) requestOptions.mo4612clone()).autoClone();
    }

    @NonNull
    @CheckResult
    public f download(@Nullable Object obj) {
        return downloadOnly().load(obj);
    }

    @NonNull
    @CheckResult
    public f downloadOnly() {
        return as(File.class).apply((com.bumptech.glide.request.a) f10514o);
    }

    synchronized void e(i iVar, com.bumptech.glide.request.e eVar) {
        this.f10520g.track(iVar);
        this.f10518e.runRequest(eVar);
    }

    synchronized boolean f(i iVar) {
        com.bumptech.glide.request.e request = iVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f10518e.clearAndRemove(request)) {
            return false;
        }
        this.f10520g.untrack(iVar);
        iVar.setRequest(null);
        return true;
    }

    public synchronized boolean isPaused() {
        return this.f10518e.isPaused();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.m
    public synchronized void onDestroy() {
        try {
            this.f10520g.onDestroy();
            Iterator<i> it = this.f10520g.getAll().iterator();
            while (it.hasNext()) {
                clear(it.next());
            }
            this.f10520g.clear();
            this.f10518e.clearRequests();
            this.f10517c.removeListener(this);
            this.f10517c.removeListener(this.f10522i);
            Util.removeCallbacksOnUiThread(this.f10521h);
            this.f10515a.k(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.m
    public synchronized void onStart() {
        resumeRequests();
        this.f10520g.onStart();
    }

    @Override // com.bumptech.glide.manager.m
    public synchronized void onStop() {
        pauseRequests();
        this.f10520g.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f10525l) {
            pauseAllRequestsRecursive();
        }
    }

    public synchronized void pauseAllRequests() {
        this.f10518e.pauseAllRequests();
    }

    public synchronized void pauseAllRequestsRecursive() {
        pauseAllRequests();
        Iterator<g> it = this.f10519f.getDescendants().iterator();
        while (it.hasNext()) {
            it.next().pauseAllRequests();
        }
    }

    public synchronized void pauseRequests() {
        this.f10518e.pauseRequests();
    }

    public synchronized void pauseRequestsRecursive() {
        pauseRequests();
        Iterator<g> it = this.f10519f.getDescendants().iterator();
        while (it.hasNext()) {
            it.next().pauseRequests();
        }
    }

    public synchronized void resumeRequests() {
        this.f10518e.resumeRequests();
    }

    public synchronized void resumeRequestsRecursive() {
        Util.assertMainThread();
        resumeRequests();
        Iterator<g> it = this.f10519f.getDescendants().iterator();
        while (it.hasNext()) {
            it.next().resumeRequests();
        }
    }

    @NonNull
    public synchronized g setDefaultRequestOptions(@NonNull RequestOptions requestOptions) {
        d(requestOptions);
        return this;
    }

    public void setPauseAllRequestsOnTrimMemoryModerate(boolean z10) {
        this.f10525l = z10;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f10518e + ", treeNode=" + this.f10519f + "}";
    }

    public void clear(@Nullable i iVar) {
        if (iVar == null) {
            return;
        }
        g(iVar);
    }

    g(Glide glide, l lVar, s sVar, t tVar, com.bumptech.glide.manager.d dVar, Context context) {
        this.f10520g = new w();
        a aVar = new a();
        this.f10521h = aVar;
        this.f10515a = glide;
        this.f10517c = lVar;
        this.f10519f = sVar;
        this.f10518e = tVar;
        this.f10516b = context;
        com.bumptech.glide.manager.c cVarBuild = dVar.build(context.getApplicationContext(), new c(tVar));
        this.f10522i = cVarBuild;
        glide.h(this);
        if (Util.isOnBackgroundThread()) {
            Util.postOnUiThread(aVar);
        } else {
            lVar.addListener(this);
        }
        lVar.addListener(cVarBuild);
        this.f10523j = new CopyOnWriteArrayList(glide.d().getDefaultRequestListeners());
        d(glide.d().getDefaultRequestOptions());
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable Bitmap bitmap) {
        return asDrawable().load(bitmap);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable Drawable drawable) {
        return asDrawable().load(drawable);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable String str) {
        return asDrawable().load(str);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable Uri uri) {
        return asDrawable().load(uri);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable File file) {
        return asDrawable().load(file);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable @DrawableRes @RawRes Integer num) {
        return asDrawable().load(num);
    }

    @Override // com.bumptech.glide.d
    @CheckResult
    @Deprecated
    public f load(@Nullable URL url) {
        return asDrawable().load(url);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable byte[] bArr) {
        return asDrawable().load(bArr);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable Object obj) {
        return asDrawable().load(obj);
    }
}
