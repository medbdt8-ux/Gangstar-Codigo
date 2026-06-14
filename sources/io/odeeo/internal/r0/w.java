package io.odeeo.internal.r0;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.f0;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes10.dex */
public final class w implements x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f74760d = createRetryAction(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f74761e = createRetryAction(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f74762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f74763g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f74764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public d<? extends e> f74765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public IOException f74766c;

    public interface b<T extends e> {
        void onLoadCanceled(T t10, long j10, long j11, boolean z10);

        void onLoadCompleted(T t10, long j10, long j11);

        c onLoadError(T t10, long j10, long j11, IOException iOException, int i10);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f74768b;

        public boolean isRetry() {
            int i10 = this.f74767a;
            return i10 == 0 || i10 == 1;
        }

        public c(int i10, long j10) {
            this.f74767a = i10;
            this.f74768b = j10;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f74770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f74771c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public b<T> f74772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public IOException f74773f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f74774g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public Thread f74775h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f74776i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f74777j;

        public d(Looper looper, T t10, b<T> bVar, int i10, long j10) {
            super(looper);
            this.f74770b = t10;
            this.f74772e = bVar;
            this.f74769a = i10;
            this.f74771c = j10;
        }

        public final void a() {
            this.f74773f = null;
            w.this.f74764a.execute((Runnable) io.odeeo.internal.s0.a.checkNotNull(w.this.f74765b));
        }

        public final void b() {
            w.this.f74765b = null;
        }

        public final long c() {
            return Math.min((this.f74774g - 1) * 1000, 5000);
        }

        public void cancel(boolean z10) {
            this.f74777j = z10;
            this.f74773f = null;
            if (hasMessages(0)) {
                this.f74776i = true;
                removeMessages(0);
                if (!z10) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f74776i = true;
                        this.f74770b.cancelLoad();
                        Thread thread = this.f74775h;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z10) {
                b();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) io.odeeo.internal.s0.a.checkNotNull(this.f74772e)).onLoadCanceled(this.f74770b, jElapsedRealtime, jElapsedRealtime - this.f74771c, true);
                this.f74772e = null;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f74777j) {
                return;
            }
            int i10 = message.what;
            if (i10 == 0) {
                a();
                return;
            }
            if (i10 == 3) {
                throw ((Error) message.obj);
            }
            b();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f74771c;
            b bVar = (b) io.odeeo.internal.s0.a.checkNotNull(this.f74772e);
            if (this.f74776i) {
                bVar.onLoadCanceled(this.f74770b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 1) {
                try {
                    bVar.onLoadCompleted(this.f74770b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    io.odeeo.internal.s0.p.e("LoadTask", "Unexpected exception handling load completed", e10);
                    w.this.f74766c = new h(e10);
                    return;
                }
            }
            if (i11 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f74773f = iOException;
            int i12 = this.f74774g + 1;
            this.f74774g = i12;
            c cVarOnLoadError = bVar.onLoadError(this.f74770b, jElapsedRealtime, j10, iOException, i12);
            if (cVarOnLoadError.f74767a == 3) {
                w.this.f74766c = this.f74773f;
            } else if (cVarOnLoadError.f74767a != 2) {
                if (cVarOnLoadError.f74767a == 1) {
                    this.f74774g = 1;
                }
                start(cVarOnLoadError.f74768b != -9223372036854775807L ? cVarOnLoadError.f74768b : c());
            }
        }

        public void maybeThrowError(int i10) throws IOException {
            IOException iOException = this.f74773f;
            if (iOException != null && this.f74774g > i10) {
                throw iOException;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f74776i;
                    this.f74775h = Thread.currentThread();
                }
                if (!z10) {
                    f0.beginSection("load:" + this.f74770b.getClass().getSimpleName());
                    try {
                        this.f74770b.load();
                        f0.endSection();
                    } catch (Throwable th) {
                        f0.endSection();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f74775h = null;
                    Thread.interrupted();
                }
                if (this.f74777j) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e10) {
                if (this.f74777j) {
                    return;
                }
                obtainMessage(2, e10).sendToTarget();
            } catch (Error e11) {
                if (!this.f74777j) {
                    io.odeeo.internal.s0.p.e("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(3, e11).sendToTarget();
                }
                throw e11;
            } catch (Exception e12) {
                if (this.f74777j) {
                    return;
                }
                io.odeeo.internal.s0.p.e("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(2, new h(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f74777j) {
                    return;
                }
                io.odeeo.internal.s0.p.e("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(2, new h(e13)).sendToTarget();
            }
        }

        public void start(long j10) {
            io.odeeo.internal.s0.a.checkState(w.this.f74765b == null);
            w.this.f74765b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(0, j10);
            } else {
                a();
            }
        }
    }

    public interface e {
        void cancelLoad();

        void load() throws IOException;
    }

    public interface f {
        void onLoaderReleased();
    }

    public static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f74779a;

        public g(f fVar) {
            this.f74779a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f74779a.onLoaderReleased();
        }
    }

    public static final class h extends IOException {
        public h(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f74762f = new c(2, j10);
        f74763g = new c(3, j10);
    }

    public w(String str) {
        this.f74764a = g0.newSingleThreadExecutor("ExoPlayer:Loader:" + str);
    }

    public static c createRetryAction(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    public void cancelLoading() {
        ((d) io.odeeo.internal.s0.a.checkStateNotNull(this.f74765b)).cancel(false);
    }

    public void clearFatalError() {
        this.f74766c = null;
    }

    public boolean hasFatalError() {
        return this.f74766c != null;
    }

    public boolean isLoading() {
        return this.f74765b != null;
    }

    @Override // io.odeeo.internal.r0.x
    public void maybeThrowError() throws IOException {
        maybeThrowError(Integer.MIN_VALUE);
    }

    public void release() {
        release(null);
    }

    public <T extends e> long startLoading(T t10, b<T> bVar, int i10) {
        Looper looper = (Looper) io.odeeo.internal.s0.a.checkStateNotNull(Looper.myLooper());
        this.f74766c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t10, bVar, i10, jElapsedRealtime).start(0L);
        return jElapsedRealtime;
    }

    @Override // io.odeeo.internal.r0.x
    public void maybeThrowError(int i10) throws IOException {
        IOException iOException = this.f74766c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f74765b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f74769a;
            }
            dVar.maybeThrowError(i10);
        }
    }

    public void release(@Nullable f fVar) {
        d<? extends e> dVar = this.f74765b;
        if (dVar != null) {
            dVar.cancel(true);
        }
        if (fVar != null) {
            this.f74764a.execute(new g(fVar));
        }
        this.f74764a.shutdown();
    }
}
