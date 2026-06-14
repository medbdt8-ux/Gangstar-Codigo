package kotlinx.coroutines;

import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f78614a;

    public e(@NotNull Future<?> future) {
        this.f78614a = future;
    }

    @Override // kotlinx.coroutines.f
    public void invoke(@Nullable Throwable th) {
        this.f78614a.cancel(false);
    }

    @NotNull
    public String toString() {
        return "CancelFutureOnCancel[" + this.f78614a + ']';
    }
}
