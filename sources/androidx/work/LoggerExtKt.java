package androidx.work;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class LoggerExtKt {
    public static final void logd(@NotNull String tag, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        Logger.get().debug(tag, (String) block.invoke());
    }

    public static final void loge(@NotNull String tag, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        Logger.get().error(tag, (String) block.invoke());
    }

    public static final void logi(@NotNull String tag, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        Logger.get().info(tag, (String) block.invoke());
    }

    public static final void logd(@NotNull String tag, @NotNull Throwable t10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(t10, "t");
        Intrinsics.checkNotNullParameter(block, "block");
        Logger.get().debug(tag, (String) block.invoke(), t10);
    }

    public static final void loge(@NotNull String tag, @NotNull Throwable t10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(t10, "t");
        Intrinsics.checkNotNullParameter(block, "block");
        Logger.get().error(tag, (String) block.invoke(), t10);
    }

    public static final void logi(@NotNull String tag, @NotNull Throwable t10, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(t10, "t");
        Intrinsics.checkNotNullParameter(block, "block");
        Logger.get().info(tag, (String) block.invoke(), t10);
    }
}
