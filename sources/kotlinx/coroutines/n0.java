package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class n0 extends JobSupport implements CompletableJob {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f79008c;

    public n0(@Nullable Job job) {
        super(true);
        s(job);
        this.f79008c = Q();
    }

    private final boolean Q() {
        JobSupport job;
        ChildHandle parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        k kVar = parentHandle$kotlinx_coroutines_core instanceof k ? (k) parentHandle$kotlinx_coroutines_core : null;
        if (kVar != null && (job = kVar.getJob()) != null) {
            while (!job.getHandlesException$kotlinx_coroutines_core()) {
                ChildHandle parentHandle$kotlinx_coroutines_core2 = job.getParentHandle$kotlinx_coroutines_core();
                k kVar2 = parentHandle$kotlinx_coroutines_core2 instanceof k ? (k) parentHandle$kotlinx_coroutines_core2 : null;
                if (kVar2 == null || (job = kVar2.getJob()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.CompletableJob
    public boolean complete() {
        return makeCompleting$kotlinx_coroutines_core(kotlin.m.f77947a);
    }

    @Override // kotlinx.coroutines.CompletableJob
    public boolean completeExceptionally(@NotNull Throwable th) {
        return makeCompleting$kotlinx_coroutines_core(new m(th, false, 2, null));
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getHandlesException$kotlinx_coroutines_core() {
        return this.f79008c;
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }
}
