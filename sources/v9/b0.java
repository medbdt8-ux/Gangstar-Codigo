package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f82901a;

    public b0(@NotNull c0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f82901a = source;
    }

    @NotNull
    public final c0 getSource() {
        return this.f82901a;
    }
}
