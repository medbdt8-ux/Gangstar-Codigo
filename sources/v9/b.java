package v9;

import io.bidmachine.rendering.model.AnimationDirectionType;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.AnimationFunctionType;
import io.bidmachine.rendering.model.AnimationStyleType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AnimationEventType f82896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AnimationStyleType f82897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AnimationFunctionType f82898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f82899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AnimationDirectionType f82900e;

    public b(@NotNull AnimationEventType event, @NotNull AnimationStyleType style, @Nullable AnimationFunctionType animationFunctionType, long j10, @Nullable AnimationDirectionType animationDirectionType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(style, "style");
        this.f82896a = event;
        this.f82897b = style;
        this.f82898c = animationFunctionType;
        this.f82899d = j10;
        this.f82900e = animationDirectionType;
    }

    @Nullable
    public final AnimationDirectionType getDirection() {
        return this.f82900e;
    }

    @NotNull
    public final AnimationDirectionType getDirectionOrDefault() {
        AnimationDirectionType animationDirectionType = this.f82900e;
        return animationDirectionType == null ? AnimationDirectionType.Left : animationDirectionType;
    }

    public final long getDuration() {
        return this.f82899d;
    }

    @NotNull
    public final AnimationEventType getEvent() {
        return this.f82896a;
    }

    @Nullable
    public final AnimationFunctionType getFunction() {
        return this.f82898c;
    }

    @NotNull
    public final AnimationStyleType getStyle() {
        return this.f82897b;
    }
}
