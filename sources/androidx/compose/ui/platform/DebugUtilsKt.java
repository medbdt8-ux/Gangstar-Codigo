package androidx.compose.ui.platform;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class DebugUtilsKt {
    public static final void ifDebug(@NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke();
    }
}
