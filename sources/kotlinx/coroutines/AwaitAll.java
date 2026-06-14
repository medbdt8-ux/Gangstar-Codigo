package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class AwaitAll<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f78371b = AtomicIntegerFieldUpdater.newUpdater(AwaitAll.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deferred[] f78372a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    private final class a extends o0 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f78373i = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final CancellableContinuation f78374f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public z f78375g;

        public a(@NotNull CancellableContinuation cancellableContinuation) {
            this.f78374f = cancellableContinuation;
        }

        @Nullable
        public final AwaitAll<T>.b getDisposer() {
            return (b) f78373i.get(this);
        }

        @NotNull
        public final z getHandle() {
            z zVar = this.f78375g;
            if (zVar != null) {
                return zVar;
            }
            Intrinsics.throwUninitializedPropertyAccessException("handle");
            return null;
        }

        @Override // kotlinx.coroutines.o0
        public boolean getOnCancelling() {
            return false;
        }

        @Override // kotlinx.coroutines.o0
        public void invoke(@Nullable Throwable th) {
            if (th != null) {
                Object objTryResumeWithException = this.f78374f.tryResumeWithException(th);
                if (objTryResumeWithException != null) {
                    this.f78374f.completeResume(objTryResumeWithException);
                    AwaitAll<T>.b disposer = getDisposer();
                    if (disposer != null) {
                        disposer.disposeAll();
                        return;
                    }
                    return;
                }
                return;
            }
            if (AwaitAll.a().decrementAndGet(AwaitAll.this) == 0) {
                CancellableContinuation cancellableContinuation = this.f78374f;
                Deferred[] deferredArr = AwaitAll.this.f78372a;
                ArrayList arrayList = new ArrayList(deferredArr.length);
                for (Deferred deferred : deferredArr) {
                    arrayList.add(deferred.getCompleted());
                }
                cancellableContinuation.resumeWith(Result.m8231constructorimpl(arrayList));
            }
        }

        public final void setDisposer(@Nullable AwaitAll<T>.b bVar) {
            f78373i.set(this, bVar);
        }

        public final void setHandle(@NotNull z zVar) {
            this.f78375g = zVar;
        }
    }

    private final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a[] f78377a;

        public b(@NotNull AwaitAll<T>.a[] aVarArr) {
            this.f78377a = aVarArr;
        }

        public final void disposeAll() {
            for (a aVar : this.f78377a) {
                aVar.getHandle().dispose();
            }
        }

        @Override // kotlinx.coroutines.f
        public void invoke(@Nullable Throwable th) {
            disposeAll();
        }

        @NotNull
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f78377a + ']';
        }
    }

    public AwaitAll(@NotNull Deferred[] deferredArr) {
        this.f78372a = deferredArr;
        this.notCompletedCount$volatile = deferredArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater a() {
        return f78371b;
    }

    @Nullable
    public final Object await(@NotNull jc.c<? super List<? extends T>> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        int length = this.f78372a.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            Deferred deferred = this.f78372a[i10];
            deferred.start();
            a aVar = new a(cancellableContinuationImpl);
            aVar.setHandle(JobKt__JobKt.invokeOnCompletion$default(deferred, false, aVar, 1, null));
            kotlin.m mVar = kotlin.m.f77947a;
            aVarArr[i10] = aVar;
        }
        AwaitAll<T>.b bVar = new b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            aVarArr[i11].setDisposer(bVar);
        }
        if (cancellableContinuationImpl.isCompleted()) {
            bVar.disposeAll();
        } else {
            CancellableContinuationKt.invokeOnCancellation(cancellableContinuationImpl, bVar);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result;
    }
}
