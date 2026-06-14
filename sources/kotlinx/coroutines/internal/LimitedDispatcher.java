package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.DefaultExecutorKt;
import kotlinx.coroutines.Delay;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class LimitedDispatcher extends CoroutineDispatcher implements Delay {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78933k = AtomicIntegerFieldUpdater.newUpdater(LimitedDispatcher.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final /* synthetic */ Delay f78934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CoroutineDispatcher f78935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f78936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f78937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l f78938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f78939j;
    private volatile /* synthetic */ int runningWorkers$volatile;

    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f78940a;

        public a(@NotNull Runnable runnable) {
            this.f78940a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f78940a.run();
                } catch (Throwable th) {
                    CoroutineExceptionHandlerKt.handleCoroutineException(EmptyCoroutineContext.f77715a, th);
                }
                Runnable runnableH = LimitedDispatcher.this.h();
                if (runnableH == null) {
                    return;
                }
                try {
                    this.f78940a = runnableH;
                    i10++;
                    if (i10 >= 16 && DispatchedContinuationKt.safeIsDispatchNeeded(LimitedDispatcher.this.f78935f, LimitedDispatcher.this)) {
                        DispatchedContinuationKt.safeDispatch(LimitedDispatcher.this.f78935f, LimitedDispatcher.this, this);
                        return;
                    }
                } catch (Throwable th2) {
                    Object obj = LimitedDispatcher.this.f78939j;
                    LimitedDispatcher limitedDispatcher = LimitedDispatcher.this;
                    synchronized (obj) {
                        LimitedDispatcher.d().decrementAndGet(limitedDispatcher);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LimitedDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher, int i10, @Nullable String str) {
        Delay delay = coroutineDispatcher instanceof Delay ? (Delay) coroutineDispatcher : null;
        this.f78934e = delay == null ? DefaultExecutorKt.getDefaultDelay() : delay;
        this.f78935f = coroutineDispatcher;
        this.f78936g = i10;
        this.f78937h = str;
        this.f78938i = new l(false);
        this.f78939j = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater d() {
        return f78933k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable h() {
        while (true) {
            Runnable runnable = (Runnable) this.f78938i.removeFirstOrNull();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f78939j) {
                f78933k.decrementAndGet(this);
                if (this.f78938i.getSize() == 0) {
                    return null;
                }
                f78933k.incrementAndGet(this);
            }
        }
    }

    private final boolean k() {
        synchronized (this.f78939j) {
            if (f78933k.get(this) >= this.f78936g) {
                return false;
            }
            f78933k.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.Delay
    @Nullable
    public Object delay(long j10, @NotNull jc.c<? super kotlin.m> cVar) {
        return this.f78934e.delay(j10, cVar);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: dispatch */
    public void mo8874dispatch(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        Runnable runnableH;
        this.f78938i.addLast(runnable);
        if (f78933k.get(this) >= this.f78936g || !k() || (runnableH = h()) == null) {
            return;
        }
        try {
            DispatchedContinuationKt.safeDispatch(this.f78935f, this, new a(runnableH));
        } catch (Throwable th) {
            f78933k.decrementAndGet(this);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatchYield(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        Runnable runnableH;
        this.f78938i.addLast(runnable);
        if (f78933k.get(this) >= this.f78936g || !k() || (runnableH = h()) == null) {
            return;
        }
        try {
            this.f78935f.dispatchYield(this, new a(runnableH));
        } catch (Throwable th) {
            f78933k.decrementAndGet(this);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.Delay
    @NotNull
    public kotlinx.coroutines.z invokeOnTimeout(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return this.f78934e.invokeOnTimeout(j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i10, @Nullable String str) {
        LimitedDispatcherKt.checkParallelism(i10);
        return i10 >= this.f78936g ? LimitedDispatcherKt.namedOrThis(this, str) : super.limitedParallelism(i10, str);
    }

    @Override // kotlinx.coroutines.Delay
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo8875scheduleResumeAfterDelay(long j10, @NotNull CancellableContinuation cancellableContinuation) {
        this.f78934e.mo8875scheduleResumeAfterDelay(j10, cancellableContinuation);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String str = this.f78937h;
        if (str != null) {
            return str;
        }
        return this.f78935f + ".limitedParallelism(" + this.f78936g + ')';
    }
}
