package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f82935a;

    public l(@NotNull j color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.f82935a = color;
    }

    @NotNull
    public final j getColor() {
        return this.f82935a;
    }
}
