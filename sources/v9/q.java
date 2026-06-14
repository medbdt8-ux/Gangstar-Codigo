package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class q implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f82970a;

    public q(@NotNull p gradient) {
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        this.f82970a = gradient;
    }

    @NotNull
    public final p getGradient() {
        return this.f82970a;
    }
}
