package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import oc.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 2)
@InternalComposeApi
public final class MovableContent<P> {
    public static final int $stable = 0;

    @NotNull
    private final q content;

    public MovableContent(@NotNull q qVar) {
        this.content = qVar;
    }

    @NotNull
    public final q getContent() {
        return this.content;
    }
}
