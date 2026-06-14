package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements CoroutineContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ CoroutineContext f78877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f78878b;

    public d(@NotNull Throwable th, @NotNull CoroutineContext coroutineContext) {
        this.f78877a = coroutineContext;
        this.f78878b = th;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r10, @NotNull p pVar) {
        return (R) this.f78877a.fold(r10, pVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.a aVar) {
        return (E) this.f78877a.get(aVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.a aVar) {
        return this.f78877a.minusKey(aVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return this.f78877a.plus(coroutineContext);
    }
}
