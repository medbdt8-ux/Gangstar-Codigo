package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class r extends kotlinx.coroutines.flow.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f78894a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public jc.c f78895b;

    @Override // kotlinx.coroutines.flow.internal.b
    public boolean allocateLocked(@NotNull SharedFlowImpl<?> sharedFlowImpl) {
        if (this.f78894a >= 0) {
            return false;
        }
        this.f78894a = sharedFlowImpl.updateNewCollectorIndexLocked$kotlinx_coroutines_core();
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.b
    @NotNull
    public jc.c<kotlin.m>[] freeLocked(@NotNull SharedFlowImpl<?> sharedFlowImpl) {
        long j10 = this.f78894a;
        this.f78894a = -1L;
        this.f78895b = null;
        return sharedFlowImpl.updateCollectorIndexLocked$kotlinx_coroutines_core(j10);
    }
}
