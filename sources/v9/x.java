package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class x implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82979a;

    public x(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f82979a = name;
    }

    @NotNull
    public final String getName() {
        return this.f82979a;
    }
}
