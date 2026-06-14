package kotlin.coroutines.jvm.internal;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class e implements jc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Result f77730a;

    public final void await() {
        synchronized (this) {
            while (true) {
                try {
                    Result result = this.f77730a;
                    if (result == null) {
                        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                        wait();
                    } else {
                        ResultKt.throwOnFailure(result.m8239unboximpl());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // jc.c
    @NotNull
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.f77715a;
    }

    @Nullable
    /* JADX INFO: renamed from: getResult-xLWZpok, reason: not valid java name */
    public final Result<m> m8617getResultxLWZpok() {
        return this.f77730a;
    }

    @Override // jc.c
    public void resumeWith(@NotNull Object obj) {
        synchronized (this) {
            this.f77730a = Result.m8230boximpl(obj);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            m mVar = m.f77947a;
        }
    }

    public final void setResult(@Nullable Result<m> result) {
        this.f77730a = result;
    }
}
