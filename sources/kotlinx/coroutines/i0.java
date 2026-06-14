package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class i0 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f78913a;

    public i0(@NotNull s0 s0Var) {
        this.f78913a = s0Var;
    }

    @Override // kotlinx.coroutines.j0
    @NotNull
    public s0 getList() {
        return this.f78913a;
    }

    @Override // kotlinx.coroutines.j0
    public boolean isActive() {
        return false;
    }

    @NotNull
    public String toString() {
        return super.toString();
    }
}
