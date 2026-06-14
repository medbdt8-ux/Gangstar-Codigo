package coil.size;

import androidx.annotation.Px;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: coil.size.-Sizes, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class Sizes {
    @NotNull
    public static final Size Size(@Px int i10, @NotNull a aVar) {
        return new Size(Dimensions.Dimension(i10), aVar);
    }

    @NotNull
    public static final Size getOriginalSize() {
        return Size.f5813d;
    }

    public static /* synthetic */ void getOriginalSize$annotations() {
    }

    public static final boolean isOriginal(@NotNull Size size) {
        return Intrinsics.areEqual(size, Size.f5813d);
    }

    @NotNull
    public static final Size Size(@NotNull a aVar, @Px int i10) {
        return new Size(aVar, Dimensions.Dimension(i10));
    }

    @NotNull
    public static final Size Size(@Px int i10, @Px int i11) {
        return new Size(Dimensions.Dimension(i10), Dimensions.Dimension(i11));
    }
}
