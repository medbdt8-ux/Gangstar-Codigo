package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f82981a;

    public z(@NotNull a0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f82981a = source;
    }

    @NotNull
    public final a0 getSource() {
        return this.f82981a;
    }
}
