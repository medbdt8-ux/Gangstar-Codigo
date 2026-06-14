package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class a0 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f78453a;

    public a0(@NotNull z zVar) {
        this.f78453a = zVar;
    }

    @Override // kotlinx.coroutines.f
    public void invoke(@Nullable Throwable th) {
        this.f78453a.dispose();
    }

    @NotNull
    public String toString() {
        return "DisposeOnCancel[" + this.f78453a + ']';
    }
}
