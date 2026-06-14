package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class p extends AbstractFlow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.p f78893a;

    public p(@NotNull oc.p pVar) {
        this.f78893a = pVar;
    }

    @Override // kotlinx.coroutines.flow.AbstractFlow
    @Nullable
    public Object collectSafely(@NotNull f fVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objInvoke = this.f78893a.invoke(fVar, cVar);
        return objInvoke == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInvoke : kotlin.m.f77947a;
    }
}
