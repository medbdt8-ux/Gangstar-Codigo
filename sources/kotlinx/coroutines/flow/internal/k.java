package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k implements kotlinx.coroutines.flow.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SendChannel f78886a;

    public k(@NotNull SendChannel sendChannel) {
        this.f78886a = sendChannel;
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object emit(Object obj, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objSend = this.f78886a.send(obj, cVar);
        return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
    }
}
