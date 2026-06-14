package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements kotlinx.coroutines.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f78961a;

    public c(@NotNull CoroutineContext coroutineContext) {
        this.f78961a = coroutineContext;
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f78961a;
    }

    @NotNull
    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
