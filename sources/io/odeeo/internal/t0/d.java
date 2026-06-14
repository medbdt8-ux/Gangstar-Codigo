package io.odeeo.internal.t0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.s0.p;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi(17)
public final class d extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f75149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f75150e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f75152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f75153c;

    public static int a(Context context) {
        if (io.odeeo.internal.s0.m.isProtectedContentExtensionSupported(context)) {
            return io.odeeo.internal.s0.m.isSurfacelessContextExtensionSupported() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean isSecureSupported(Context context) {
        try {
            if (!f75150e) {
                f75149d = a(context);
                f75150e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75149d != 0;
    }

    public static d newInstanceV17(Context context, boolean z10) {
        io.odeeo.internal.s0.a.checkState(!z10 || isSecureSupported(context));
        return new b().init(z10 ? f75149d : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f75152b) {
            try {
                if (!this.f75153c) {
                    this.f75152b.release();
                    this.f75153c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public d(b bVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f75152b = bVar;
        this.f75151a = z10;
    }

    public static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public io.odeeo.internal.s0.j f75154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Handler f75155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Error f75156c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public RuntimeException f75157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public d f75158f;

        public b() {
            super("ExoPlayer:DummySurface");
        }

        public final void a(int i10) {
            io.odeeo.internal.s0.a.checkNotNull(this.f75154a);
            this.f75154a.init(i10);
            this.f75158f = new d(this, this.f75154a.getSurfaceTexture(), i10 != 0);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        a();
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e10) {
                    p.e("DummySurface", "Failed to initialize dummy surface", e10);
                    this.f75156c = e10;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e11) {
                    p.e("DummySurface", "Failed to initialize dummy surface", e11);
                    this.f75157e = e11;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }

        public d init(int i10) {
            boolean z10;
            start();
            this.f75155b = new Handler(getLooper(), this);
            this.f75154a = new io.odeeo.internal.s0.j(this.f75155b);
            synchronized (this) {
                z10 = false;
                this.f75155b.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f75158f == null && this.f75157e == null && this.f75156c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f75157e;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f75156c;
            if (error == null) {
                return (d) io.odeeo.internal.s0.a.checkNotNull(this.f75158f);
            }
            throw error;
        }

        public void release() {
            io.odeeo.internal.s0.a.checkNotNull(this.f75155b);
            this.f75155b.sendEmptyMessage(2);
        }

        public final void a() {
            io.odeeo.internal.s0.a.checkNotNull(this.f75154a);
            this.f75154a.release();
        }
    }
}
