package pa;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81616a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull String value) {
        super(null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f81616a = value;
    }

    @NotNull
    public final String getValue() {
        return this.f81616a;
    }
}
