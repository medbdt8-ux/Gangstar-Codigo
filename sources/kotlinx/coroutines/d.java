package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends EventLoopImplBase {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Thread f78553k;

    public d(@NotNull Thread thread) {
        this.f78553k = thread;
    }

    @Override // kotlinx.coroutines.d0
    protected Thread h() {
        return this.f78553k;
    }
}
