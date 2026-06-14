package kotlinx.coroutines;

import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f79152a;

    public y(@NotNull Future<?> future) {
        this.f79152a = future;
    }

    @Override // kotlinx.coroutines.z
    public void dispose() {
        this.f79152a.cancel(false);
    }

    @NotNull
    public String toString() {
        return "DisposableFutureHandle[" + this.f79152a + ']';
    }
}
