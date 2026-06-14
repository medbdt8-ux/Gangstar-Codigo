package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ExpectKt {
    @NotNull
    public static final <T> ThreadLocal<T> ThreadLocal() {
        return new ThreadLocal<>(new oc.a() { // from class: androidx.compose.runtime.ExpectKt.ThreadLocal.1
            @Override // oc.a
            @Nullable
            public final T invoke() {
                return null;
            }
        });
    }

    public static final int postIncrement(@NotNull AtomicInt atomicInt) {
        return atomicInt.add(1) - 1;
    }
}
