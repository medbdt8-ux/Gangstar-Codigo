package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class m0 extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final oc.l f79007f;

    public m0(@NotNull oc.l lVar) {
        this.f79007f = lVar;
    }

    @Override // kotlinx.coroutines.o0
    public boolean getOnCancelling() {
        return false;
    }

    @Override // kotlinx.coroutines.o0
    public void invoke(@Nullable Throwable th) {
        this.f79007f.invoke(th);
    }
}
