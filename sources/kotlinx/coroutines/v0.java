package kotlinx.coroutines;

import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class v0 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f79147a;

    public v0(@NotNull Future<?> future) {
        this.f79147a = future;
    }

    @Override // kotlinx.coroutines.f
    public void invoke(@Nullable Throwable th) {
        if (th != null) {
            this.f79147a.cancel(false);
        }
    }

    @NotNull
    public String toString() {
        return "CancelFutureOnCancel[" + this.f79147a + ']';
    }
}
