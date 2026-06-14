package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(17)
public final class PlaceholderSurface extends Surface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f25435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f25436f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f25438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25439c;

    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.exoplayer2.util.f f25440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f25441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Error f25442c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private RuntimeException f25443e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PlaceholderSurface f25444f;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void a(int i10) throws GlUtil.GlException {
            Assertions.checkNotNull(this.f25440a);
            this.f25440a.init(i10);
            this.f25444f = new PlaceholderSurface(this, this.f25440a.getSurfaceTexture(), i10 != 0);
        }

        private void b() {
            Assertions.checkNotNull(this.f25440a);
            this.f25440a.release();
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
                    this.f25443e = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    Log.e("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f25442c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    Log.e("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f25443e = e12;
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
            this.f25441b = new Handler(getLooper(), this);
            this.f25440a = new com.google.android.exoplayer2.util.f(this.f25441b);
            synchronized (this) {
                z10 = false;
                this.f25441b.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f25444f == null && this.f25443e == null && this.f25442c == null) {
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
            RuntimeException runtimeException = this.f25443e;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f25442c;
            if (error == null) {
                return (PlaceholderSurface) Assertions.checkNotNull(this.f25444f);
            }
            throw error;
        }

        public void release() {
            Assertions.checkNotNull(this.f25441b);
            this.f25441b.sendEmptyMessage(2);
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
            if (!f25436f) {
                f25435e = c(context);
                f25436f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f25435e != 0;
    }

    public static PlaceholderSurface newInstanceV17(Context context, boolean z10) {
        Assertions.checkState(!z10 || isSecureSupported(context));
        return new b().init(z10 ? f25435e : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f25438b) {
            try {
                if (!this.f25439c) {
                    this.f25438b.release();
                    this.f25439c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private PlaceholderSurface(b bVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f25438b = bVar;
        this.f25437a = z10;
    }
}
