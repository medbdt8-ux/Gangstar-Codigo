package v9;

import io.bidmachine.rendering.model.BrokenCreativeAlgorithmType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BrokenCreativeAlgorithmType f82918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f82919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f82920c;

    public g(@NotNull BrokenCreativeAlgorithmType type, float f10, float f11) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f82918a = type;
        this.f82919b = f10;
        this.f82920c = f11;
    }

    public final float getThreshold() {
        return this.f82919b;
    }

    @NotNull
    public final BrokenCreativeAlgorithmType getType() {
        return this.f82918a;
    }

    public final float getWeight() {
        return this.f82920c;
    }
}
