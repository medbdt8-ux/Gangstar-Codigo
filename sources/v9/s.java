package v9;

import io.bidmachine.rendering.model.ScaleType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScaleType f82972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f82973b;

    public s(@NotNull ScaleType scaleType, @NotNull b0 resource) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.f82972a = scaleType;
        this.f82973b = resource;
    }

    @NotNull
    public final b0 getResource() {
        return this.f82973b;
    }

    @NotNull
    public final ScaleType getScaleType() {
        return this.f82972a;
    }
}
