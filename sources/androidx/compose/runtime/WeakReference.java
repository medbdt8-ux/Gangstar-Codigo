package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 2)
public final class WeakReference<T> extends java.lang.ref.WeakReference<T> {
    public static final int $stable = 0;

    public WeakReference(@NotNull T t10) {
        super(t10);
    }
}
