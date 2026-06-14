package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class b0 extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z f78457f;

    public b0(@NotNull z zVar) {
        this.f78457f = zVar;
    }

    @Override // kotlinx.coroutines.o0
    public boolean getOnCancelling() {
        return false;
    }

    @Override // kotlinx.coroutines.o0
    public void invoke(@Nullable Throwable th) {
        this.f78457f.dispose();
    }
}
