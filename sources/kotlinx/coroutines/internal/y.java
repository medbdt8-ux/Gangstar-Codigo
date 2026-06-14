package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ThreadContextElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class y implements ThreadContextElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f78993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadLocal f78994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext.a f78995c;

    public y(Object obj, @NotNull ThreadLocal<Object> threadLocal) {
        this.f78993a = obj;
        this.f78994b = threadLocal;
        this.f78995c = new ThreadLocalKey(threadLocal);
    }

    @Override // kotlinx.coroutines.ThreadContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r10, @NotNull oc.p pVar) {
        return (R) ThreadContextElement.DefaultImpls.fold(this, r10, pVar);
    }

    @Override // kotlinx.coroutines.ThreadContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.a aVar) {
        if (!Intrinsics.areEqual(getKey(), aVar)) {
            return null;
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // kotlinx.coroutines.ThreadContextElement, kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public CoroutineContext.a getKey() {
        return this.f78995c;
    }

    @Override // kotlinx.coroutines.ThreadContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.a aVar) {
        return Intrinsics.areEqual(getKey(), aVar) ? EmptyCoroutineContext.f77715a : this;
    }

    @Override // kotlinx.coroutines.ThreadContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return ThreadContextElement.DefaultImpls.plus(this, coroutineContext);
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public void restoreThreadContext(@NotNull CoroutineContext coroutineContext, Object obj) {
        this.f78994b.set(obj);
    }

    @NotNull
    public String toString() {
        return "ThreadLocal(value=" + this.f78993a + ", threadLocal = " + this.f78994b + ')';
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public Object updateThreadContext(@NotNull CoroutineContext coroutineContext) {
        Object obj = this.f78994b.get();
        this.f78994b.set(this.f78993a);
        return obj;
    }
}
