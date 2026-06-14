package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class o implements u, a, FusibleFlow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ u f78891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Job f78892b;

    public o(@NotNull u uVar, @Nullable Job job) {
        this.f78891a = uVar;
        this.f78892b = job;
    }

    @Override // kotlinx.coroutines.flow.u, kotlinx.coroutines.flow.q, kotlinx.coroutines.flow.e
    @Nullable
    public Object collect(@NotNull f fVar, @NotNull jc.c<?> cVar) {
        return this.f78891a.collect(fVar, cVar);
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    @NotNull
    public e fuse(@NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        return StateFlowKt.fuseStateFlow(this, coroutineContext, i10, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.u, kotlinx.coroutines.flow.q
    @NotNull
    public List<Object> getReplayCache() {
        return this.f78891a.getReplayCache();
    }

    @Override // kotlinx.coroutines.flow.u
    public Object getValue() {
        return this.f78891a.getValue();
    }
}
