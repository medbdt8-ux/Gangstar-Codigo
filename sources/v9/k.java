package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f82934a;

    public k(@NotNull j color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.f82934a = color;
    }

    @NotNull
    public final j getColor() {
        return this.f82934a;
    }
}
