package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82908a;

    public e(@NotNull String base64) {
        Intrinsics.checkNotNullParameter(base64, "base64");
        this.f82908a = base64;
    }

    @NotNull
    public final String getBase64() {
        return this.f82908a;
    }
}
