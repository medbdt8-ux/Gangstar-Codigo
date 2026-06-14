package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.intrinsics.CancellableKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class q0 extends z0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final jc.c f79013e;

    public q0(@NotNull CoroutineContext coroutineContext, @NotNull oc.p pVar) {
        super(coroutineContext, false);
        this.f79013e = kotlin.coroutines.intrinsics.a.createCoroutineUnintercepted(pVar, this, this);
    }

    @Override // kotlinx.coroutines.JobSupport
    protected void E() throws Throwable {
        CancellableKt.startCoroutineCancellable((jc.c<? super kotlin.m>) this.f79013e, this);
    }
}
