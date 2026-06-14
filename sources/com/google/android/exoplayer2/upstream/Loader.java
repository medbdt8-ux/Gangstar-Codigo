package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public final class Loader implements f3.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f24988d = createRetryAction(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f24989e = createRetryAction(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f24990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f24991g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f24992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f24993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f24994c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public interface b {
        void onLoadCanceled(e eVar, long j10, long j11, boolean z10);

        void onLoadCompleted(e eVar, long j10, long j11);

        c onLoadError(e eVar, long j10, long j11, IOException iOException, int i10);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f24996b;

        public boolean isRetry() {
            int i10 = this.f24995a;
            return i10 == 0 || i10 == 1;
        }

        private c(int i10, long j10) {
            this.f24995a = i10;
            this.f24996b = j10;
        }
    }

    private final class d extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f24998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f24999c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b f25000e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IOException f25001f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f25002g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Thread f25003h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f25004i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile boolean f25005j;

        public d(Looper looper, e eVar, b bVar, int i10, long j10) {
            super(looper);
            this.f24998b = eVar;
            this.f25000e = bVar;
            this.f24997a = i10;
            this.f24999c = j10;
        }

        private void a() {
            this.f25001f = null;
            Loader.this.f24992a.execute((Runnable) Assertions.checkNotNull(Loader.this.f24993b));
        }

        private void b() {
            Loader.this.f24993b = null;
        }

        private long c() {
            return Math.min((this.f25002g - 1) * 1000, 5000);
        }

        public void cancel(boolean z10) {
            this.f25005j = z10;
            this.f25001f = null;
            if (hasMessages(0)) {
                this.f25004i = true;
                removeMessages(0);
                if (!z10) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f25004i = true;
                        this.f24998b.cancelLoad();
                        Thread thread = this.f25003h;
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
                ((b) Assertions.checkNotNull(this.f25000e)).onLoadCanceled(this.f24998b, jElapsedRealtime, jElapsedRealtime - this.f24999c, true);
                this.f25000e = null;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f25005j) {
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
            long j10 = jElapsedRealtime - this.f24999c;
            b bVar = (b) Assertions.checkNotNull(this.f25000e);
            if (this.f25004i) {
                bVar.onLoadCanceled(this.f24998b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 1) {
                try {
                    bVar.onLoadCompleted(this.f24998b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    Log.e("LoadTask", "Unexpected exception handling load completed", e10);
                    Loader.this.f24994c = new UnexpectedLoaderException(e10);
                    return;
                }
            }
            if (i11 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f25001f = iOException;
            int i12 = this.f25002g + 1;
            this.f25002g = i12;
            c cVarOnLoadError = bVar.onLoadError(this.f24998b, jElapsedRealtime, j10, iOException, i12);
            if (cVarOnLoadError.f24995a == 3) {
                Loader.this.f24994c = this.f25001f;
            } else if (cVarOnLoadError.f24995a != 2) {
                if (cVarOnLoadError.f24995a == 1) {
                    this.f25002g = 1;
                }
                start(cVarOnLoadError.f24996b != -9223372036854775807L ? cVarOnLoadError.f24996b : c());
            }
        }

        public void maybeThrowError(int i10) throws IOException {
            IOException iOException = this.f25001f;
            if (iOException != null && this.f25002g > i10) {
                throw iOException;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f25004i;
                    this.f25003h = Thread.currentThread();
                }
                if (!z10) {
                    TraceUtil.beginSection("load:" + this.f24998b.getClass().getSimpleName());
                    try {
                        this.f24998b.load();
                        TraceUtil.endSection();
                    } catch (Throwable th) {
                        TraceUtil.endSection();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f25003h = null;
                    Thread.interrupted();
                }
                if (this.f25005j) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e10) {
                if (this.f25005j) {
                    return;
                }
                obtainMessage(2, e10).sendToTarget();
            } catch (Error e11) {
                if (!this.f25005j) {
                    Log.e("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(3, e11).sendToTarget();
                }
                throw e11;
            } catch (Exception e12) {
                if (this.f25005j) {
                    return;
                }
                Log.e("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(2, new UnexpectedLoaderException(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f25005j) {
                    return;
                }
                Log.e("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(2, new UnexpectedLoaderException(e13)).sendToTarget();
            }
        }

        public void start(long j10) {
            Assertions.checkState(Loader.this.f24993b == null);
            Loader.this.f24993b = this;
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

    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f25007a;

        public g(f fVar) {
            this.f25007a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25007a.onLoaderReleased();
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f24990f = new c(2, j10);
        f24991g = new c(3, j10);
    }

    public Loader(String str) {
        this.f24992a = Util.newSingleThreadExecutor("ExoPlayer:Loader:" + str);
    }

    public static c createRetryAction(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    public void cancelLoading() {
        ((d) Assertions.checkStateNotNull(this.f24993b)).cancel(false);
    }

    public void clearFatalError() {
        this.f24994c = null;
    }

    public boolean hasFatalError() {
        return this.f24994c != null;
    }

    public boolean isLoading() {
        return this.f24993b != null;
    }

    @Override // f3.j
    public void maybeThrowError() throws IOException {
        maybeThrowError(Integer.MIN_VALUE);
    }

    public void release() {
        release(null);
    }

    public <T extends e> long startLoading(T t10, b bVar, int i10) {
        Looper looper = (Looper) Assertions.checkStateNotNull(Looper.myLooper());
        this.f24994c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t10, bVar, i10, jElapsedRealtime).start(0L);
        return jElapsedRealtime;
    }

    @Override // f3.j
    public void maybeThrowError(int i10) throws IOException {
        IOException iOException = this.f24994c;
        if (iOException != null) {
            throw iOException;
        }
        d dVar = this.f24993b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f24997a;
            }
            dVar.maybeThrowError(i10);
        }
    }

    public void release(@Nullable f fVar) {
        d dVar = this.f24993b;
        if (dVar != null) {
            dVar.cancel(true);
        }
        if (fVar != null) {
            this.f24992a.execute(new g(fVar));
        }
        this.f24992a.shutdown();
    }
}
