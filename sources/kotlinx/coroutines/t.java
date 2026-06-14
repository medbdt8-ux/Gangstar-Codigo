package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.EventLoopImplBase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class t extends EventLoopImplBase implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t f79139k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f79140l;

    static {
        Long l10;
        t tVar = new t();
        f79139k = tVar;
        EventLoop.incrementUseCount$default(tVar, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f79140l = timeUnit.toNanos(l10.longValue());
    }

    private t() {
    }

    private final synchronized Thread A() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f79139k.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean B() {
        return debugStatus == 4;
    }

    private final boolean C() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean D() {
        if (C()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void E() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    private final synchronized void z() {
        if (C()) {
            debugStatus = 3;
            u();
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    @Override // kotlinx.coroutines.EventLoopImplBase
    public void enqueue(@NotNull Runnable runnable) {
        if (B()) {
            E();
        }
        super.enqueue(runnable);
    }

    public final synchronized void ensureStarted$kotlinx_coroutines_core() {
        debugStatus = 0;
        A();
        while (debugStatus == 0) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        }
    }

    @Override // kotlinx.coroutines.d0
    protected Thread h() {
        Thread thread = _thread;
        return thread == null ? A() : thread;
    }

    @Override // kotlinx.coroutines.d0
    protected void i(long j10, EventLoopImplBase.c cVar) {
        E();
    }

    @Override // kotlinx.coroutines.EventLoopImplBase, kotlinx.coroutines.Delay
    @NotNull
    public z invokeOnTimeout(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return w(j10, runnable);
    }

    public final boolean isThreadPresent$kotlinx_coroutines_core() {
        return _thread != null;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1.f78461a.setEventLoop$kotlinx_coroutines_core(this);
        a aVar = AbstractTimeSourceKt.f78370a;
        if (aVar != null) {
            aVar.registerTimeLoopThread();
        }
        try {
            if (!D()) {
                _thread = null;
                z();
                a aVar2 = AbstractTimeSourceKt.f78370a;
                if (aVar2 != null) {
                    aVar2.unregisterTimeLoopThread();
                }
                if (s()) {
                    return;
                }
                h();
                return;
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jProcessNextEvent = processNextEvent();
                if (jProcessNextEvent == Long.MAX_VALUE) {
                    a aVar3 = AbstractTimeSourceKt.f78370a;
                    long jNanoTime = aVar3 != null ? aVar3.nanoTime() : System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f79140l + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        _thread = null;
                        z();
                        a aVar4 = AbstractTimeSourceKt.f78370a;
                        if (aVar4 != null) {
                            aVar4.unregisterTimeLoopThread();
                        }
                        if (s()) {
                            return;
                        }
                        h();
                        return;
                    }
                    jProcessNextEvent = kotlin.ranges.m.coerceAtMost(jProcessNextEvent, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jProcessNextEvent > 0) {
                    if (C()) {
                        _thread = null;
                        z();
                        a aVar5 = AbstractTimeSourceKt.f78370a;
                        if (aVar5 != null) {
                            aVar5.unregisterTimeLoopThread();
                        }
                        if (s()) {
                            return;
                        }
                        h();
                        return;
                    }
                    a aVar6 = AbstractTimeSourceKt.f78370a;
                    if (aVar6 != null) {
                        aVar6.parkNanos(this, jProcessNextEvent);
                    } else {
                        LockSupport.parkNanos(this, jProcessNextEvent);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            z();
            a aVar7 = AbstractTimeSourceKt.f78370a;
            if (aVar7 != null) {
                aVar7.unregisterTimeLoopThread();
            }
            if (!s()) {
                h();
            }
            throw th;
        }
    }

    @Override // kotlinx.coroutines.EventLoopImplBase, kotlinx.coroutines.EventLoop
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public final synchronized void shutdownForTests(long j10) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j10;
            if (!C()) {
                debugStatus = 2;
            }
            while (debugStatus != 3 && _thread != null) {
                Thread thread = _thread;
                if (thread != null) {
                    a aVar = AbstractTimeSourceKt.f78370a;
                    if (aVar != null) {
                        aVar.unpark(thread);
                    } else {
                        LockSupport.unpark(thread);
                    }
                }
                if (jCurrentTimeMillis - System.currentTimeMillis() <= 0) {
                    break;
                }
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                wait(j10);
            }
            debugStatus = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return "DefaultExecutor";
    }
}
