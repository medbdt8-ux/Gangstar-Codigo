package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class AsyncTimeout extends a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Companion f81047j = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ReentrantLock f81048k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Condition f81049l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f81050m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f81051n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static AsyncTimeout f81052o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f81053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AsyncTimeout f81054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f81055i;

    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(AsyncTimeout asyncTimeout, long j10, boolean z10) {
            if (AsyncTimeout.f81052o == null) {
                AsyncTimeout.f81052o = new AsyncTimeout();
                new a().start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                asyncTimeout.f81055i = Math.min(j10, asyncTimeout.deadlineNanoTime() - jNanoTime) + jNanoTime;
            } else if (j10 != 0) {
                asyncTimeout.f81055i = j10 + jNanoTime;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                asyncTimeout.f81055i = asyncTimeout.deadlineNanoTime();
            }
            long jB = asyncTimeout.b(jNanoTime);
            AsyncTimeout asyncTimeout2 = AsyncTimeout.f81052o;
            Intrinsics.checkNotNull(asyncTimeout2);
            while (asyncTimeout2.f81054h != null) {
                AsyncTimeout asyncTimeout3 = asyncTimeout2.f81054h;
                Intrinsics.checkNotNull(asyncTimeout3);
                if (jB < asyncTimeout3.b(jNanoTime)) {
                    break;
                }
                asyncTimeout2 = asyncTimeout2.f81054h;
                Intrinsics.checkNotNull(asyncTimeout2);
            }
            asyncTimeout.f81054h = asyncTimeout2.f81054h;
            asyncTimeout2.f81054h = asyncTimeout;
            if (asyncTimeout2 == AsyncTimeout.f81052o) {
                getCondition().signal();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(AsyncTimeout asyncTimeout) {
            for (AsyncTimeout asyncTimeout2 = AsyncTimeout.f81052o; asyncTimeout2 != null; asyncTimeout2 = asyncTimeout2.f81054h) {
                if (asyncTimeout2.f81054h == asyncTimeout) {
                    asyncTimeout2.f81054h = asyncTimeout.f81054h;
                    asyncTimeout.f81054h = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue");
        }

        @Nullable
        public final AsyncTimeout awaitTimeout() throws InterruptedException {
            AsyncTimeout asyncTimeout = AsyncTimeout.f81052o;
            Intrinsics.checkNotNull(asyncTimeout);
            AsyncTimeout asyncTimeout2 = asyncTimeout.f81054h;
            if (asyncTimeout2 == null) {
                long jNanoTime = System.nanoTime();
                getCondition().await(AsyncTimeout.f81050m, TimeUnit.MILLISECONDS);
                AsyncTimeout asyncTimeout3 = AsyncTimeout.f81052o;
                Intrinsics.checkNotNull(asyncTimeout3);
                if (asyncTimeout3.f81054h != null || System.nanoTime() - jNanoTime < AsyncTimeout.f81051n) {
                    return null;
                }
                return AsyncTimeout.f81052o;
            }
            long jB = asyncTimeout2.b(System.nanoTime());
            if (jB > 0) {
                getCondition().await(jB, TimeUnit.NANOSECONDS);
                return null;
            }
            AsyncTimeout asyncTimeout4 = AsyncTimeout.f81052o;
            Intrinsics.checkNotNull(asyncTimeout4);
            asyncTimeout4.f81054h = asyncTimeout2.f81054h;
            asyncTimeout2.f81054h = null;
            asyncTimeout2.f81053g = 2;
            return asyncTimeout2;
        }

        @NotNull
        public final Condition getCondition() {
            return AsyncTimeout.f81049l;
        }

        @NotNull
        public final ReentrantLock getLock() {
            return AsyncTimeout.f81048k;
        }

        private Companion() {
        }
    }

    private static final class a extends Thread {
        public a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock lock;
            AsyncTimeout asyncTimeoutAwaitTimeout;
            while (true) {
                try {
                    lock = AsyncTimeout.f81047j.getLock();
                    lock.lock();
                    try {
                        asyncTimeoutAwaitTimeout = AsyncTimeout.f81047j.awaitTimeout();
                    } finally {
                        lock.unlock();
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
                if (asyncTimeoutAwaitTimeout == AsyncTimeout.f81052o) {
                    Companion unused2 = AsyncTimeout.f81047j;
                    AsyncTimeout.f81052o = null;
                    return;
                } else {
                    kotlin.m mVar = kotlin.m.f77947a;
                    lock.unlock();
                    if (asyncTimeoutAwaitTimeout != null) {
                        asyncTimeoutAwaitTimeout.c();
                    }
                }
            }
        }
    }

    public static final class b implements x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f81057b;

        b(x xVar) {
            this.f81057b = xVar;
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            AsyncTimeout asyncTimeout = AsyncTimeout.this;
            x xVar = this.f81057b;
            asyncTimeout.enter();
            try {
                xVar.close();
                kotlin.m mVar = kotlin.m.f77947a;
                if (asyncTimeout.exit()) {
                    throw asyncTimeout.access$newTimeoutException(null);
                }
            } catch (IOException e10) {
                if (!asyncTimeout.exit()) {
                    throw e10;
                }
                throw asyncTimeout.access$newTimeoutException(e10);
            } finally {
                asyncTimeout.exit();
            }
        }

        @Override // okio.x, java.io.Flushable
        public void flush() throws IOException {
            AsyncTimeout asyncTimeout = AsyncTimeout.this;
            x xVar = this.f81057b;
            asyncTimeout.enter();
            try {
                xVar.flush();
                kotlin.m mVar = kotlin.m.f77947a;
                if (asyncTimeout.exit()) {
                    throw asyncTimeout.access$newTimeoutException(null);
                }
            } catch (IOException e10) {
                if (!asyncTimeout.exit()) {
                    throw e10;
                }
                throw asyncTimeout.access$newTimeoutException(e10);
            } finally {
                asyncTimeout.exit();
            }
        }

        @NotNull
        public String toString() {
            return "AsyncTimeout.sink(" + this.f81057b + ')';
        }

        @Override // okio.x
        public void write(@NotNull Buffer source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                w wVar = source.f81060a;
                Intrinsics.checkNotNull(wVar);
                while (true) {
                    if (j11 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        break;
                    }
                    j11 += (long) (wVar.f81234c - wVar.f81233b);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        wVar = wVar.f81237f;
                        Intrinsics.checkNotNull(wVar);
                    }
                }
                AsyncTimeout asyncTimeout = AsyncTimeout.this;
                x xVar = this.f81057b;
                asyncTimeout.enter();
                try {
                    xVar.write(source, j11);
                    kotlin.m mVar = kotlin.m.f77947a;
                    if (asyncTimeout.exit()) {
                        throw asyncTimeout.access$newTimeoutException(null);
                    }
                    j10 -= j11;
                } catch (IOException e10) {
                    if (!asyncTimeout.exit()) {
                        throw e10;
                    }
                    throw asyncTimeout.access$newTimeoutException(e10);
                } finally {
                    asyncTimeout.exit();
                }
            }
        }

        @Override // okio.x
        @NotNull
        public AsyncTimeout timeout() {
            return AsyncTimeout.this;
        }
    }

    public static final class c implements z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z f81059b;

        c(z zVar) {
            this.f81059b = zVar;
        }

        @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            AsyncTimeout asyncTimeout = AsyncTimeout.this;
            z zVar = this.f81059b;
            asyncTimeout.enter();
            try {
                zVar.close();
                kotlin.m mVar = kotlin.m.f77947a;
                if (asyncTimeout.exit()) {
                    throw asyncTimeout.access$newTimeoutException(null);
                }
            } catch (IOException e10) {
                if (!asyncTimeout.exit()) {
                    throw e10;
                }
                throw asyncTimeout.access$newTimeoutException(e10);
            } finally {
                asyncTimeout.exit();
            }
        }

        @Override // okio.z
        public long read(@NotNull Buffer sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            AsyncTimeout asyncTimeout = AsyncTimeout.this;
            z zVar = this.f81059b;
            asyncTimeout.enter();
            try {
                long j11 = zVar.read(sink, j10);
                if (asyncTimeout.exit()) {
                    throw asyncTimeout.access$newTimeoutException(null);
                }
                return j11;
            } catch (IOException e10) {
                if (asyncTimeout.exit()) {
                    throw asyncTimeout.access$newTimeoutException(e10);
                }
                throw e10;
            } finally {
                asyncTimeout.exit();
            }
        }

        @NotNull
        public String toString() {
            return "AsyncTimeout.source(" + this.f81059b + ')';
        }

        @Override // okio.z
        @NotNull
        public AsyncTimeout timeout() {
            return AsyncTimeout.this;
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f81048k = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        f81049l = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f81050m = millis;
        f81051n = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long b(long j10) {
        return this.f81055i - j10;
    }

    protected IOException a(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @NotNull
    public final IOException access$newTimeoutException(@Nullable IOException iOException) {
        return a(iOException);
    }

    protected void c() {
    }

    @Override // okio.a0
    public void cancel() {
        super.cancel();
        ReentrantLock reentrantLock = f81048k;
        reentrantLock.lock();
        try {
            if (this.f81053g == 1) {
                f81047j.b(this);
                this.f81053g = 3;
            }
            kotlin.m mVar = kotlin.m.f77947a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void enter() {
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            ReentrantLock reentrantLock = f81048k;
            reentrantLock.lock();
            try {
                if (this.f81053g != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f81053g = 1;
                f81047j.a(this, jTimeoutNanos, zHasDeadline);
                kotlin.m mVar = kotlin.m.f77947a;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final boolean exit() {
        ReentrantLock reentrantLock = f81048k;
        reentrantLock.lock();
        try {
            int i10 = this.f81053g;
            this.f81053g = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            f81047j.b(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public final x sink(@NotNull x sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new b(sink);
    }

    @NotNull
    public final z source(@NotNull z source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new c(source);
    }

    public final <T> T withTimeout(@NotNull oc.a block) throws IOException {
        Intrinsics.checkNotNullParameter(block, "block");
        enter();
        try {
            try {
                T t10 = (T) block.invoke();
                InlineMarker.finallyStart(1);
                if (exit()) {
                    throw access$newTimeoutException(null);
                }
                InlineMarker.finallyEnd(1);
                return t10;
            } catch (IOException e10) {
                if (exit()) {
                    throw access$newTimeoutException(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            exit();
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }
}
