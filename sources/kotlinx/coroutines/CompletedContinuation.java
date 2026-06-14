package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class CompletedContinuation<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f78384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f78385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oc.q f78386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f78387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f78388e;

    public CompletedContinuation(R r10, @Nullable f fVar, @Nullable oc.q qVar, @Nullable Object obj, @Nullable Throwable th) {
        this.f78384a = r10;
        this.f78385b = fVar;
        this.f78386c = qVar;
        this.f78387d = obj;
        this.f78388e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompletedContinuation copy$default(CompletedContinuation completedContinuation, Object obj, f fVar, oc.q qVar, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = completedContinuation.f78384a;
        }
        if ((i10 & 2) != 0) {
            fVar = completedContinuation.f78385b;
        }
        f fVar2 = fVar;
        if ((i10 & 4) != 0) {
            qVar = completedContinuation.f78386c;
        }
        oc.q qVar2 = qVar;
        if ((i10 & 8) != 0) {
            obj2 = completedContinuation.f78387d;
        }
        Object obj4 = obj2;
        if ((i10 & 16) != 0) {
            th = completedContinuation.f78388e;
        }
        return completedContinuation.copy(obj, fVar2, qVar2, obj4, th);
    }

    public final R component1() {
        return (R) this.f78384a;
    }

    @Nullable
    public final f component2() {
        return this.f78385b;
    }

    @Nullable
    public final oc.q component3() {
        return this.f78386c;
    }

    @Nullable
    public final Object component4() {
        return this.f78387d;
    }

    @Nullable
    public final Throwable component5() {
        return this.f78388e;
    }

    @NotNull
    public final CompletedContinuation<R> copy(R r10, @Nullable f fVar, @Nullable oc.q qVar, @Nullable Object obj, @Nullable Throwable th) {
        return new CompletedContinuation<>(r10, fVar, qVar, obj, th);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompletedContinuation)) {
            return false;
        }
        CompletedContinuation completedContinuation = (CompletedContinuation) obj;
        return Intrinsics.areEqual(this.f78384a, completedContinuation.f78384a) && Intrinsics.areEqual(this.f78385b, completedContinuation.f78385b) && Intrinsics.areEqual(this.f78386c, completedContinuation.f78386c) && Intrinsics.areEqual(this.f78387d, completedContinuation.f78387d) && Intrinsics.areEqual(this.f78388e, completedContinuation.f78388e);
    }

    public final boolean getCancelled() {
        return this.f78388e != null;
    }

    public int hashCode() {
        Object obj = this.f78384a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        f fVar = this.f78385b;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        oc.q qVar = this.f78386c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj2 = this.f78387d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f78388e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final void invokeHandlers(@NotNull CancellableContinuationImpl<?> cancellableContinuationImpl, @NotNull Throwable th) {
        f fVar = this.f78385b;
        if (fVar != null) {
            cancellableContinuationImpl.callCancelHandler(fVar, th);
        }
        oc.q qVar = this.f78386c;
        if (qVar != null) {
            cancellableContinuationImpl.callOnCancellation(qVar, th, this.f78384a);
        }
    }

    @NotNull
    public String toString() {
        return "CompletedContinuation(result=" + this.f78384a + ", cancelHandler=" + this.f78385b + ", onCancellation=" + this.f78386c + ", idempotentResume=" + this.f78387d + ", cancelCause=" + this.f78388e + ')';
    }

    public /* synthetic */ CompletedContinuation(Object obj, f fVar, oc.q qVar, Object obj2, Throwable th, int i10, kotlin.jvm.internal.l lVar) {
        this(obj, (i10 & 2) != 0 ? null : fVar, (i10 & 4) != 0 ? null : qVar, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
