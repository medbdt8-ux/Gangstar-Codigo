package app.cash.zipline;

import app.cash.zipline.internal.bridge.r;
import g.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ZiplineServiceTypeKt {
    @Nullable
    public static final <T extends ZiplineService> k getSourceType(@NotNull T t10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        if (t10 instanceof r) {
            return ((r) t10).getCallHandler().getSourceType();
        }
        return null;
    }

    @Nullable
    public static final <T extends ZiplineService> k getTargetType(@NotNull T t10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        if (t10 instanceof r) {
            return ((r) t10).getCallHandler().getTargetType();
        }
        return null;
    }
}
