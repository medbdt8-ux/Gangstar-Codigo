package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.m;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.selects.i;
import kotlinx.coroutines.selects.j;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.z;
import oc.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class MutexImpl extends SemaphoreAndMutexImpl implements Mutex {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f79103i = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q f79104h;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements CancellableContinuation, j1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CancellableContinuationImpl f79105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f79106b;

        public a(@NotNull CancellableContinuationImpl<? super m> cancellableContinuationImpl, @Nullable Object obj) {
            this.f79105a = cancellableContinuationImpl;
            this.f79106b = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m c(MutexImpl mutexImpl, a aVar, Throwable th) {
            mutexImpl.unlock(aVar.f79106b);
            return m.f77947a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m d(MutexImpl mutexImpl, a aVar, Throwable th, m mVar, CoroutineContext coroutineContext) {
            MutexImpl.r().set(mutexImpl, aVar.f79106b);
            mutexImpl.unlock(aVar.f79106b);
            return m.f77947a;
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean cancel(@Nullable Throwable th) {
            return this.f79105a.cancel(th);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void completeResume(@NotNull Object obj) {
            this.f79105a.completeResume(obj);
        }

        @Override // kotlinx.coroutines.CancellableContinuation, jc.c
        @NotNull
        public CoroutineContext getContext() {
            return this.f79105a.getContext();
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void initCancellability() {
            this.f79105a.initCancellability();
        }

        @Override // kotlinx.coroutines.j1
        public void invokeOnCancellation(@NotNull t tVar, int i10) {
            this.f79105a.invokeOnCancellation(tVar, i10);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean isActive() {
            return this.f79105a.isActive();
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean isCancelled() {
            return this.f79105a.isCancelled();
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public boolean isCompleted() {
            return this.f79105a.isCompleted();
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void resume(@NotNull m mVar, @Nullable l lVar) {
            this.f79105a.resume(mVar, lVar);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void resumeUndispatched(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull m mVar) {
            this.f79105a.resumeUndispatched(coroutineDispatcher, mVar);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void resumeUndispatchedWithException(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull Throwable th) {
            this.f79105a.resumeUndispatchedWithException(coroutineDispatcher, th);
        }

        @Override // kotlinx.coroutines.CancellableContinuation, jc.c
        public void resumeWith(@NotNull Object obj) {
            this.f79105a.resumeWith(obj);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        @Nullable
        public Object tryResume(@NotNull m mVar, @Nullable Object obj) {
            return this.f79105a.tryResume(mVar, obj);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        @Nullable
        public Object tryResumeWithException(@NotNull Throwable th) {
            return this.f79105a.tryResumeWithException(th);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public void invokeOnCancellation(@NotNull l lVar) {
            this.f79105a.invokeOnCancellation(lVar);
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        public <R extends m> void resume(@NotNull R r10, @Nullable q qVar) {
            MutexImpl.r().set(MutexImpl.this, this.f79106b);
            CancellableContinuationImpl cancellableContinuationImpl = this.f79105a;
            final MutexImpl mutexImpl = MutexImpl.this;
            cancellableContinuationImpl.resume(r10, new l() { // from class: kotlinx.coroutines.sync.d
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return MutexImpl.a.c(mutexImpl, this, (Throwable) obj);
                }
            });
        }

        @Override // kotlinx.coroutines.CancellableContinuation
        @Nullable
        public <R extends m> Object tryResume(@NotNull R r10, @Nullable Object obj, @Nullable q qVar) {
            final MutexImpl mutexImpl = MutexImpl.this;
            Object objTryResume = this.f79105a.tryResume(r10, obj, new q() { // from class: kotlinx.coroutines.sync.c
                @Override // oc.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return MutexImpl.a.d(mutexImpl, this, (Throwable) obj2, (m) obj3, (CoroutineContext) obj4);
                }
            });
            if (objTryResume != null) {
                MutexImpl.r().set(MutexImpl.this, this.f79106b);
            }
            return objTryResume;
        }
    }

    private final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f79108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f79109b;

        public b(@NotNull j jVar, @Nullable Object obj) {
            this.f79108a = jVar;
            this.f79109b = obj;
        }

        @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.selects.i
        public void disposeOnCompletion(@NotNull z zVar) {
            this.f79108a.disposeOnCompletion(zVar);
        }

        @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.selects.i
        @NotNull
        public CoroutineContext getContext() {
            return this.f79108a.getContext();
        }

        @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.j1
        public void invokeOnCancellation(@NotNull t tVar, int i10) {
            this.f79108a.invokeOnCancellation(tVar, i10);
        }

        @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.selects.i
        public void selectInRegistrationPhase(@Nullable Object obj) {
            MutexImpl.r().set(MutexImpl.this, this.f79109b);
            this.f79108a.selectInRegistrationPhase(obj);
        }

        @Override // kotlinx.coroutines.selects.j, kotlinx.coroutines.selects.i
        public boolean trySelect(@NotNull Object obj, @Nullable Object obj2) {
            boolean zTrySelect = this.f79108a.trySelect(obj, obj2);
            MutexImpl mutexImpl = MutexImpl.this;
            if (zTrySelect) {
                MutexImpl.r().set(mutexImpl, this.f79109b);
            }
            return zTrySelect;
        }
    }

    public MutexImpl(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : MutexKt.f79113a;
        this.f79104h = new q() { // from class: kotlinx.coroutines.sync.a
            @Override // oc.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MutexImpl.x(this.f79130a, (i) obj, obj2, obj3);
            }
        };
    }

    public static /* synthetic */ void getOnLock$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater r() {
        return f79103i;
    }

    private final int s(Object obj) {
        while (isLocked()) {
            Object obj2 = f79103i.get(this);
            if (obj2 != MutexKt.f79113a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object t(MutexImpl mutexImpl, Object obj, jc.c cVar) {
        if (mutexImpl.tryLock(obj)) {
            return m.f77947a;
        }
        Object objU = mutexImpl.u(obj, cVar);
        return objU == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objU : m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object u(Object obj, jc.c cVar) {
        CancellableContinuationImpl orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        try {
            b(new a(orCreateCancellableContinuation, obj));
            Object result = orCreateCancellableContinuation.getResult();
            if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(cVar);
            }
            return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : m.f77947a;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q x(final MutexImpl mutexImpl, i iVar, final Object obj, Object obj2) {
        return new q() { // from class: kotlinx.coroutines.sync.b
            @Override // oc.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return MutexImpl.y(this.f79131a, obj, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m y(MutexImpl mutexImpl, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        mutexImpl.unlock(obj);
        return m.f77947a;
    }

    private final int z(Object obj) {
        while (!tryAcquire()) {
            if (obj == null) {
                return 1;
            }
            int iS = s(obj);
            if (iS == 1) {
                return 2;
            }
            if (iS == 2) {
                return 1;
            }
        }
        f79103i.set(this, obj);
        return 0;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    @NotNull
    public kotlinx.coroutines.selects.f getOnLock() {
        MutexImpl$onLock$1 mutexImpl$onLock$1 = MutexImpl$onLock$1.f79111e;
        Intrinsics.checkNotNull(mutexImpl$onLock$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        q qVar = (q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(mutexImpl$onLock$1, 3);
        MutexImpl$onLock$2 mutexImpl$onLock$2 = MutexImpl$onLock$2.f79112e;
        Intrinsics.checkNotNull(mutexImpl$onLock$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new kotlinx.coroutines.selects.g(this, qVar, (q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(mutexImpl$onLock$2, 3), this.f79104h);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean holdsLock(@NotNull Object obj) {
        return s(obj) == 1;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean isLocked() {
        return getAvailablePermits() == 0;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    @Nullable
    public Object lock(@Nullable Object obj, @NotNull jc.c<? super m> cVar) {
        return t(this, obj, cVar);
    }

    @NotNull
    public String toString() {
        return "Mutex@" + DebugStringsKt.getHexAddress(this) + "[isLocked=" + isLocked() + ",owner=" + f79103i.get(this) + ']';
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public boolean tryLock(@Nullable Object obj) {
        int iZ = z(obj);
        if (iZ == 0) {
            return true;
        }
        if (iZ == 1) {
            return false;
        }
        if (iZ != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public void unlock(@Nullable Object obj) {
        while (isLocked()) {
            Object obj2 = f79103i.get(this);
            if (obj2 != MutexKt.f79113a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (androidx.concurrent.futures.a.a(f79103i, this, obj2, MutexKt.f79113a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    protected Object v(Object obj, Object obj2) {
        if (!Intrinsics.areEqual(obj2, MutexKt.f79114b)) {
            return this;
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    protected void w(i iVar, Object obj) {
        if (obj != null && holdsLock(obj)) {
            iVar.selectInRegistrationPhase(MutexKt.f79114b);
        } else {
            Intrinsics.checkNotNull(iVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
            l(new b((j) iVar, obj), obj);
        }
    }
}
