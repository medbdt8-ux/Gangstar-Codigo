package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class ComposeVersion {
    public static final int $stable = 0;

    @NotNull
    public static final ComposeVersion INSTANCE = new ComposeVersion();
    public static final int version = 12900;

    private ComposeVersion() {
    }
}
