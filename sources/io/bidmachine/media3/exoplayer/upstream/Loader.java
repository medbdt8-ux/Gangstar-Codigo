package io.bidmachine.media3.exoplayer.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import c8.h;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.TraceUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.util.ReleasableExecutor;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes9.dex */
public final class Loader implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f61028d = createRetryAction(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f61029e = createRetryAction(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f61030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f61031g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReleasableExecutor f61032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f61033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f61034c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unexpected ");
            sb2.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb2.append(str);
            super(sb2.toString(), th);
        }
    }

    public interface b {
        void onLoadCanceled(e eVar, long j10, long j11, boolean z10);

        void onLoadCompleted(e eVar, long j10, long j11);

        c onLoadError(e eVar, long j10, long j11, IOException iOException, int i10);

        default void onLoadStarted(e eVar, long j10, long j11, int i10) {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f61035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61036b;

        public boolean isRetry() {
            int i10 = this.f61035a;
            return i10 == 0 || i10 == 1;
        }

        private c(int i10, long j10) {
            this.f61035a = i10;
            this.f61036b = j10;
        }
    }

    private final class d extends Handler implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f61038b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f61039c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b f61040e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IOException f61041f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f61042g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Thread f61043h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f61044i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile boolean f61045j;

        public d(Looper looper, e eVar, b bVar, int i10, long j10) {
            super(looper);
            this.f61038b = eVar;
            this.f61040e = bVar;
            this.f61037a = i10;
            this.f61039c = j10;
        }

        private void a() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((b) Assertions.checkNotNull(this.f61040e)).onLoadStarted(this.f61038b, jElapsedRealtime, jElapsedRealtime - this.f61039c, this.f61042g);
            this.f61041f = null;
            Loader.this.f61032a.execute((Runnable) Assertions.checkNotNull(Loader.this.f61033b));
        }

        private void b() {
            Loader.this.f61033b = null;
        }

        private long c() {
            return Math.min((this.f61042g - 1) * 1000, 5000);
        }

        public void cancel(boolean z10) {
            this.f61045j = z10;
            this.f61041f = null;
            if (hasMessages(1)) {
                this.f61044i = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f61044i = true;
                        this.f61038b.cancelLoad();
                        Thread thread = this.f61043h;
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
                ((b) Assertions.checkNotNull(this.f61040e)).onLoadCanceled(this.f61038b, jElapsedRealtime, jElapsedRealtime - this.f61039c, true);
                this.f61040e = null;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f61045j) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                a();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            b();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f61039c;
            b bVar = (b) Assertions.checkNotNull(this.f61040e);
            if (this.f61044i) {
                bVar.onLoadCanceled(this.f61038b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    bVar.onLoadCompleted(this.f61038b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    Log.e("LoadTask", "Unexpected exception handling load completed", e10);
                    Loader.this.f61034c = new UnexpectedLoaderException(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f61041f = iOException;
            int i12 = this.f61042g + 1;
            this.f61042g = i12;
            c cVarOnLoadError = bVar.onLoadError(this.f61038b, jElapsedRealtime, j10, iOException, i12);
            if (cVarOnLoadError.f61035a == 3) {
                Loader.this.f61034c = this.f61041f;
            } else if (cVarOnLoadError.f61035a != 2) {
                if (cVarOnLoadError.f61035a == 1) {
                    this.f61042g = 1;
                }
                start(cVarOnLoadError.f61036b != -9223372036854775807L ? cVarOnLoadError.f61036b : c());
            }
        }

        public void maybeThrowError(int i10) throws IOException {
            IOException iOException = this.f61041f;
            if (iOException != null && this.f61042g > i10) {
                throw iOException;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f61044i;
                    this.f61043h = Thread.currentThread();
                }
                if (!z10) {
                    TraceUtil.beginSection("load:" + this.f61038b.getClass().getSimpleName());
                    try {
                        this.f61038b.load();
                        TraceUtil.endSection();
                    } catch (Throwable th) {
                        TraceUtil.endSection();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f61043h = null;
                    Thread.interrupted();
                }
                if (this.f61045j) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f61045j) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Error e11) {
                if (!this.f61045j) {
                    Log.e("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(4, e11).sendToTarget();
                }
                throw e11;
            } catch (Exception e12) {
                if (this.f61045j) {
                    return;
                }
                Log.e("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(3, new UnexpectedLoaderException(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f61045j) {
                    return;
                }
                Log.e("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(3, new UnexpectedLoaderException(e13)).sendToTarget();
            }
        }

        public void start(long j10) {
            Assertions.checkState(Loader.this.f61033b == null);
            Loader.this.f61033b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(1, j10);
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
        private final f f61047a;

        public g(f fVar) {
            this.f61047a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61047a.onLoaderReleased();
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f61030f = new c(2, j10);
        f61031g = new c(3, j10);
    }

    public Loader(String str) {
        this(ReleasableExecutor.from(Util.newSingleThreadExecutor("ExoPlayer:Loader:" + str), new io.bidmachine.media3.common.util.h() { // from class: c8.g
            @Override // io.bidmachine.media3.common.util.h
            public final void accept(Object obj) {
                ((ExecutorService) obj).shutdown();
            }
        }));
    }

    public static c createRetryAction(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    public void cancelLoading() {
        ((d) Assertions.checkStateNotNull(this.f61033b)).cancel(false);
    }

    public void clearFatalError() {
        this.f61034c = null;
    }

    public boolean hasFatalError() {
        return this.f61034c != null;
    }

    public boolean isLoading() {
        return this.f61033b != null;
    }

    @Override // c8.h
    public void maybeThrowError() throws IOException {
        maybeThrowError(Integer.MIN_VALUE);
    }

    public void release() {
        release(null);
    }

    public <T extends e> long startLoading(T t10, b bVar, int i10) {
        Looper looper = (Looper) Assertions.checkStateNotNull(Looper.myLooper());
        this.f61034c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t10, bVar, i10, jElapsedRealtime).start(0L);
        return jElapsedRealtime;
    }

    @Override // c8.h
    public void maybeThrowError(int i10) throws IOException {
        IOException iOException = this.f61034c;
        if (iOException != null) {
            throw iOException;
        }
        d dVar = this.f61033b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f61037a;
            }
            dVar.maybeThrowError(i10);
        }
    }

    public void release(@Nullable f fVar) {
        d dVar = this.f61033b;
        if (dVar != null) {
            dVar.cancel(true);
        }
        if (fVar != null) {
            this.f61032a.execute(new g(fVar));
        }
        this.f61032a.release();
    }

    public Loader(ReleasableExecutor releasableExecutor) {
        this.f61032a = releasableExecutor;
    }
}
