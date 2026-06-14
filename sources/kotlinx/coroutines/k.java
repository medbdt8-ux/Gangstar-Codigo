package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class k extends o0 implements ChildHandle {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ChildJob f78999f;

    public k(@NotNull ChildJob childJob) {
        this.f78999f = childJob;
    }

    @Override // kotlinx.coroutines.ChildHandle
    public boolean childCancelled(@NotNull Throwable th) {
        return getJob().childCancelled(th);
    }

    @Override // kotlinx.coroutines.o0
    public boolean getOnCancelling() {
        return true;
    }

    @Override // kotlinx.coroutines.ChildHandle
    @NotNull
    public Job getParent() {
        return getJob();
    }

    @Override // kotlinx.coroutines.o0
    public void invoke(@Nullable Throwable th) {
        this.f78999f.parentCancelled(getJob());
    }
}
