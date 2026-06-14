package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.tapjoy.TJAdUnitConstants;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class GlideExecutor implements ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f10700b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f10701c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f10702a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f10703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ThreadFactory f10706d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f10707e = e.f10721d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f10708f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f10709g;

        b(boolean z10) {
            this.f10703a = z10;
        }

        public GlideExecutor build() {
            if (TextUtils.isEmpty(this.f10708f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f10708f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f10704b, this.f10705c, this.f10709g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f10706d, this.f10708f, this.f10707e, this.f10703a));
            if (this.f10709g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new GlideExecutor(threadPoolExecutor);
        }

        public b setName(String str) {
            this.f10708f = str;
            return this;
        }

        public b setThreadCount(@IntRange(from = 1) int i10) {
            this.f10704b = i10;
            this.f10705c = i10;
            return this;
        }

        public b setThreadTimeoutMillis(long j10) {
            this.f10709g = j10;
            return this;
        }

        public b setUncaughtThrowableStrategy(@NonNull e eVar) {
            this.f10707e = eVar;
            return this;
        }
    }

    private static final class c implements ThreadFactory {

        class a extends Thread {
            a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new a(runnable);
        }
    }

    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f10711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f10712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f10713c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f10714d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f10715e = new AtomicInteger();

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f10716a;

            a(Runnable runnable) {
                this.f10716a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f10714d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f10716a.run();
                } catch (Throwable th) {
                    d.this.f10713c.handle(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f10711a = threadFactory;
            this.f10712b = str;
            this.f10713c = eVar;
            this.f10714d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread threadNewThread = this.f10711a.newThread(new a(runnable));
            threadNewThread.setName("glide-" + this.f10712b + "-thread-" + this.f10715e.getAndIncrement());
            return threadNewThread;
        }
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10718a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f10719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f10720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f10721d;

        class a implements e {
            a() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.e
            public void handle(Throwable th) {
            }
        }

        class b implements e {
            b() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.e
            public void handle(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        class c implements e {
            c() {
            }

            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.e
            public void handle(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f10719b = bVar;
            f10720c = new c();
            f10721d = bVar;
        }

        void handle(Throwable th);
    }

    GlideExecutor(ExecutorService executorService) {
        this.f10702a = executorService;
    }

    static int a() {
        return calculateBestThreadCount() >= 4 ? 2 : 1;
    }

    public static int calculateBestThreadCount() {
        if (f10701c == 0) {
            f10701c = Math.min(4, com.bumptech.glide.load.engine.executor.a.a());
        }
        return f10701c;
    }

    public static b newAnimationBuilder() {
        return new b(true).setThreadCount(a()).setName(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION);
    }

    public static GlideExecutor newAnimationExecutor() {
        return newAnimationBuilder().build();
    }

    public static b newDiskCacheBuilder() {
        return new b(true).setThreadCount(1).setName("disk-cache");
    }

    public static GlideExecutor newDiskCacheExecutor() {
        return newDiskCacheBuilder().build();
    }

    public static b newSourceBuilder() {
        return new b(false).setThreadCount(calculateBestThreadCount()).setName("source");
    }

    public static GlideExecutor newSourceExecutor() {
        return newSourceBuilder().build();
    }

    public static GlideExecutor newUnlimitedSourceExecutor() {
        return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f10700b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f10721d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f10702a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f10702a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f10702a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f10702a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f10702a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f10702a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f10702a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f10702a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f10702a.submit(runnable);
    }

    public String toString() {
        return this.f10702a.toString();
    }

    @Deprecated
    public static GlideExecutor newAnimationExecutor(int i10, e eVar) {
        return newAnimationBuilder().setThreadCount(i10).setUncaughtThrowableStrategy(eVar).build();
    }

    @Deprecated
    public static GlideExecutor newDiskCacheExecutor(e eVar) {
        return newDiskCacheBuilder().setUncaughtThrowableStrategy(eVar).build();
    }

    @Deprecated
    public static GlideExecutor newSourceExecutor(e eVar) {
        return newSourceBuilder().setUncaughtThrowableStrategy(eVar).build();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j10, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f10702a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j10, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f10702a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t10) {
        return this.f10702a.submit(runnable, t10);
    }

    @Deprecated
    public static GlideExecutor newDiskCacheExecutor(int i10, String str, e eVar) {
        return newDiskCacheBuilder().setThreadCount(i10).setName(str).setUncaughtThrowableStrategy(eVar).build();
    }

    @Deprecated
    public static GlideExecutor newSourceExecutor(int i10, String str, e eVar) {
        return newSourceBuilder().setThreadCount(i10).setName(str).setUncaughtThrowableStrategy(eVar).build();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f10702a.submit(callable);
    }
}
