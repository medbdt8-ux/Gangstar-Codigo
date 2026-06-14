package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class u implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f82975a;

    public u(@NotNull s image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.f82975a = image;
    }

    @NotNull
    public final s getImage() {
        return this.f82975a;
    }
}
