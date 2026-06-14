package io.bidmachine.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.GlUtil;
import io.bidmachine.media3.common.util.Log;

/* JADX INFO: loaded from: classes9.dex */
public final class PlaceholderSurface extends Surface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f61147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f61148f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f61150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f61151c;

    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private io.bidmachine.media3.common.util.j f61152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f61153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Error f61154c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private RuntimeException f61155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PlaceholderSurface f61156f;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void a(int i10) throws GlUtil.GlException {
            Assertions.checkNotNull(this.f61152a);
            this.f61152a.init(i10);
            this.f61156f = new PlaceholderSurface(this, this.f61152a.getSurfaceTexture(), i10 != 0);
        }

        private void b() {
            Assertions.checkNotNull(this.f61152a);
            this.f61152a.release();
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
                        b();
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
                } catch (GlUtil.GlException e10) {
                    Log.e("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f61155e = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    Log.e("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f61154c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    Log.e("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f61155e = e12;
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

        public PlaceholderSurface init(int i10) {
            boolean z10;
            start();
            this.f61153b = new Handler(getLooper(), this);
            this.f61152a = new io.bidmachine.media3.common.util.j(this.f61153b);
            synchronized (this) {
                z10 = false;
                this.f61153b.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f61156f == null && this.f61155e == null && this.f61154c == null) {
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
            RuntimeException runtimeException = this.f61155e;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f61154c;
            if (error == null) {
                return (PlaceholderSurface) Assertions.checkNotNull(this.f61156f);
            }
            throw error;
        }

        public void release() {
            Assertions.checkNotNull(this.f61153b);
            this.f61153b.sendEmptyMessage(2);
        }
    }

    private static int c(Context context) {
        if (GlUtil.isProtectedContentExtensionSupported(context)) {
            return GlUtil.isSurfacelessContextExtensionSupported() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean isSecureSupported(Context context) {
        try {
            if (!f61148f) {
                f61147e = c(context);
                f61148f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f61147e != 0;
    }

    public static PlaceholderSurface newInstance(Context context, boolean z10) {
        Assertions.checkState(!z10 || isSecureSupported(context));
        return new b().init(z10 ? f61147e : 0);
    }

    @Deprecated
    public static PlaceholderSurface newInstanceV17(Context context, boolean z10) {
        return newInstance(context, z10);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f61150b) {
            try {
                if (!this.f61151c) {
                    this.f61150b.release();
                    this.f61151c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private PlaceholderSurface(b bVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f61150b = bVar;
        this.f61149a = z10;
    }
}
