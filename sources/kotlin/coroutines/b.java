package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b implements CoroutineContext.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f77716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext.a f77717b;

    public b(@NotNull CoroutineContext.a baseKey, @NotNull l safeCast) {
        Intrinsics.checkNotNullParameter(baseKey, "baseKey");
        Intrinsics.checkNotNullParameter(safeCast, "safeCast");
        this.f77716a = safeCast;
        this.f77717b = baseKey instanceof b ? ((b) baseKey).f77717b : baseKey;
    }

    public final boolean isSubKey$kotlin_stdlib(@NotNull CoroutineContext.a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return key == this || this.f77717b == key;
    }

    @Nullable
    public final Object tryCast$kotlin_stdlib(@NotNull CoroutineContext.Element element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return (CoroutineContext.Element) this.f77716a.invoke(element);
    }
}
