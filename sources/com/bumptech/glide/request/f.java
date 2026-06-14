package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.util.Util;
import com.ironsource.C3411b4;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class f implements d, g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a f11194l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11197c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f11198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f11199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f11200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GlideException f11204k;

    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }
    }

    public f(int i10, int i11) {
        this(i10, i11, true, f11194l);
    }

    private synchronized Object a(Long l10) {
        try {
            if (this.f11197c && !isDone()) {
                Util.assertBackgroundThread();
            }
            if (this.f11201h) {
                throw new CancellationException();
            }
            if (this.f11203j) {
                throw new ExecutionException(this.f11204k);
            }
            if (this.f11202i) {
                return this.f11199f;
            }
            if (l10 == null) {
                this.f11198e.b(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f11198e.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f11203j) {
                throw new ExecutionException(this.f11204k);
            }
            if (this.f11201h) {
                throw new CancellationException();
            }
            if (!this.f11202i) {
                throw new TimeoutException();
            }
            return this.f11199f;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f11201h = true;
                this.f11198e.a(this);
                e eVar = null;
                if (z10) {
                    e eVar2 = this.f11200g;
                    this.f11200g = null;
                    eVar = eVar2;
                }
                if (eVar != null) {
                    eVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        try {
            return a(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.bumptech.glide.request.d, g0.i
    @Nullable
    public synchronized e getRequest() {
        return this.f11200g;
    }

    @Override // com.bumptech.glide.request.d, g0.i
    public void getSize(@NonNull g0.h hVar) {
        hVar.onSizeReady(this.f11195a, this.f11196b);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f11201h;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f11201h     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.f11202i     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.f11203j     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Le
            goto L12
        Le:
            r0 = 0
            goto L13
        L10:
            r0 = move-exception
            goto L15
        L12:
            r0 = 1
        L13:
            monitor-exit(r1)
            return r0
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.f.isDone():boolean");
    }

    @Override // com.bumptech.glide.request.d, g0.i, com.bumptech.glide.manager.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.d, g0.i
    public void onLoadCleared(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.d, g0.i
    public synchronized void onLoadFailed(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.d, g0.i
    public void onLoadStarted(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.d, g0.i
    public synchronized void onResourceReady(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.c cVar) {
    }

    @Override // com.bumptech.glide.request.d, g0.i, com.bumptech.glide.manager.m
    public void onStart() {
    }

    @Override // com.bumptech.glide.request.d, g0.i, com.bumptech.glide.manager.m
    public void onStop() {
    }

    @Override // com.bumptech.glide.request.d, g0.i
    public synchronized void setRequest(@Nullable e eVar) {
        this.f11200g = eVar;
    }

    public String toString() {
        e eVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                eVar = null;
                if (this.f11201h) {
                    str = "CANCELLED";
                } else if (this.f11203j) {
                    str = "FAILURE";
                } else if (this.f11202i) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    eVar = this.f11200g;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eVar == null) {
            return str2 + str + C3411b4.j.f36702e;
        }
        return str2 + str + ", request=[" + eVar + "]]";
    }

    f(int i10, int i11, boolean z10, a aVar) {
        this.f11195a = i10;
        this.f11196b = i11;
        this.f11197c = z10;
        this.f11198e = aVar;
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean onLoadFailed(@Nullable GlideException glideException, Object obj, g0.i iVar, boolean z10) {
        this.f11203j = true;
        this.f11204k = glideException;
        this.f11198e.a(this);
        return false;
    }

    @Override // com.bumptech.glide.request.g
    public synchronized boolean onResourceReady(Object obj, Object obj2, g0.i iVar, DataSource dataSource, boolean z10) {
        this.f11202i = true;
        this.f11199f = obj;
        this.f11198e.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return a(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // com.bumptech.glide.request.d, g0.i
    public void removeCallback(@NonNull g0.h hVar) {
    }
}
