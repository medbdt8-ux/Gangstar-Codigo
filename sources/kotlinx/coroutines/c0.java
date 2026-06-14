package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class c0 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f78460a;

    public c0(boolean z10) {
        this.f78460a = z10;
    }

    @Override // kotlinx.coroutines.j0
    @Nullable
    public s0 getList() {
        return null;
    }

    @Override // kotlinx.coroutines.j0
    public boolean isActive() {
        return this.f78460a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(isActive() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
