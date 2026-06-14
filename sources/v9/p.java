package v9;

import io.bidmachine.rendering.model.GradientDirection;
import io.bidmachine.rendering.model.GradientType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GradientType f82967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GradientDirection f82968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f82969c;

    public p(@NotNull GradientType type, @NotNull GradientDirection direction, @NotNull List<Integer> colors) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.f82967a = type;
        this.f82968b = direction;
        this.f82969c = colors;
    }

    @NotNull
    public final List<Integer> getColors() {
        return this.f82969c;
    }

    @NotNull
    public final GradientDirection getDirection() {
        return this.f82968b;
    }

    @NotNull
    public final GradientType getType() {
        return this.f82967a;
    }
}
