package com.fyber.inneractive.sdk.player.controller;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import android.view.TextureView;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q implements com.fyber.inneractive.sdk.player.mediaplayer.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16454a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f16457d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.c f16459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16460g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f16462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextureView f16463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SurfaceTexture f16464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Surface f16465l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f16466m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16468o;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.enums.b f16458e = com.fyber.inneractive.sdk.player.enums.b.Idle;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16467n = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f16455b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f16456c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.h f16461h = new com.fyber.inneractive.sdk.player.h(this);

    public q(Context context) {
        this.f16454a = context.getApplicationContext();
        this.f16462i = new Handler(context.getMainLooper());
        a(true);
    }

    public void a() {
        IAlog.a("%sdestroy started", IAlog.a(this));
        k();
        this.f16461h = null;
        com.fyber.inneractive.sdk.util.v.a(this.f16463j);
        this.f16463j = null;
        SurfaceTexture surfaceTexture = this.f16464k;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.f16464k = null;
        }
        Surface surface = this.f16465l;
        if (surface != null) {
            surface.release();
            this.f16465l = null;
        }
        this.f16462i.removeCallbacksAndMessages(null);
        this.f16455b.clear();
        this.f16459f = null;
        this.f16460g = true;
        IAlog.a("%sdestroy finished", IAlog.a(this));
    }

    public abstract void a(int i10, boolean z10);

    public abstract void a(Surface surface);

    public abstract void a(String str, int i10);

    public abstract void a(boolean z10);

    public abstract int b();

    public abstract void b(boolean z10);

    public abstract int c();

    public final void c(boolean z10) {
        com.fyber.inneractive.sdk.measurement.f fVar;
        com.fyber.inneractive.sdk.player.c cVar = this.f16459f;
        if (cVar == null || (fVar = cVar.f16368a.f18188e) == null) {
            return;
        }
        if (z10) {
            if (fVar.f16039c == null || !fVar.f16040d) {
                return;
            }
            IAlog.a("%s mute", "OMVideo");
            try {
                fVar.f16039c.volumeChange(0.0f);
                return;
            } catch (Throwable th) {
                fVar.a(th);
                return;
            }
        }
        if (fVar.f16039c == null || !fVar.f16040d) {
            return;
        }
        IAlog.a("%s unMute", "OMVideo");
        try {
            fVar.f16039c.volumeChange(1.0f);
        } catch (Throwable th2) {
            fVar.a(th2);
        }
    }

    public abstract String d();

    public abstract void d(boolean z10);

    public abstract int e();

    public abstract int f();

    public abstract boolean g();

    public boolean h() {
        return this.f16458e == com.fyber.inneractive.sdk.player.enums.b.Playing;
    }

    public abstract void i();

    public abstract void j();

    public final void k() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        com.fyber.inneractive.sdk.player.h hVar = this.f16461h;
        if (hVar == null || (scheduledThreadPoolExecutor = hVar.f18201b) == null) {
            return;
        }
        scheduledThreadPoolExecutor.shutdownNow();
        hVar.f18201b = null;
    }

    public final void a(TextureView textureView) {
        TextureView textureView2 = this.f16463j;
        if (textureView2 != textureView) {
            if (textureView2 != null) {
                textureView2.setSurfaceTextureListener(null);
            }
            this.f16463j = textureView;
            if (textureView != null) {
                i iVar = this.f16466m;
                if (iVar == null) {
                    iVar = new i(this);
                    this.f16466m = iVar;
                }
                textureView.setSurfaceTextureListener(iVar);
            }
            if (this.f16464k != null) {
                IAlog.a("%scalling setSurfaceTexture with cached texture", IAlog.a(this));
                if (this.f16463j.getSurfaceTexture() != null && this.f16463j.getSurfaceTexture().equals(this.f16464k)) {
                    IAlog.a("%scalling setSurfaceTexture with cached texture failed", IAlog.a(this));
                } else {
                    IAlog.a("%scalling setSurfaceTexture with cached texture success", IAlog.a(this));
                    this.f16463j.setSurfaceTexture(this.f16464k);
                }
            }
        }
    }

    public static void a(q qVar, SurfaceTexture surfaceTexture) {
        boolean zEquals = surfaceTexture.equals(qVar.f16464k);
        SurfaceTexture surfaceTexture2 = qVar.f16464k;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        qVar.f16464k = surfaceTexture;
        Surface surface = qVar.f16465l;
        if (surface == null || !zEquals) {
            if (surface != null) {
                surface.release();
            }
            qVar.f16465l = new Surface(qVar.f16464k);
        }
        qVar.a(qVar.f16465l);
    }

    public void a(int i10) {
        this.f16462i.post(new l(this, i10));
    }

    public final void a(com.fyber.inneractive.sdk.player.enums.b bVar) {
        if (bVar == this.f16458e) {
            return;
        }
        this.f16458e = bVar;
        if (bVar == com.fyber.inneractive.sdk.player.enums.b.Playing) {
            com.fyber.inneractive.sdk.player.h hVar = this.f16461h;
            if (hVar != null && hVar.f18201b == null) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
                hVar.f18201b = scheduledThreadPoolExecutor;
                scheduledThreadPoolExecutor.scheduleAtFixedRate(hVar.f18202c, 100, 1000, TimeUnit.MILLISECONDS);
            }
        } else if (bVar == com.fyber.inneractive.sdk.player.enums.b.Paused || bVar == com.fyber.inneractive.sdk.player.enums.b.Idle || bVar == com.fyber.inneractive.sdk.player.enums.b.Completed) {
            k();
        }
        this.f16462i.post(new m(this, bVar));
    }
}
