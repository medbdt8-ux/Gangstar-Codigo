package kotlinx.coroutines.future;

import java.util.concurrent.Future;
import kotlinx.coroutines.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class a extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Future f78904f;

    public a(@NotNull Future<?> future) {
        this.f78904f = future;
    }

    @Override // kotlinx.coroutines.o0
    public boolean getOnCancelling() {
        return false;
    }

    @Override // kotlinx.coroutines.o0
    public void invoke(@Nullable Throwable th) {
        if (th == null || this.f78904f.isDone()) {
            return;
        }
        this.f78904f.cancel(false);
    }
}
