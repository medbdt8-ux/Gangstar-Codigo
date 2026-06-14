package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ThreadContextElement extends CoroutineContext.Element {

    public static final class DefaultImpls {
        public static <S, R> R fold(@NotNull ThreadContextElement threadContextElement, R r10, @NotNull oc.p pVar) {
            return (R) CoroutineContext.Element.DefaultImpls.fold(threadContextElement, r10, pVar);
        }

        @Nullable
        public static <S, E extends CoroutineContext.Element> E get(@NotNull ThreadContextElement threadContextElement, @NotNull CoroutineContext.a aVar) {
            return (E) CoroutineContext.Element.DefaultImpls.get(threadContextElement, aVar);
        }

        @NotNull
        public static <S> CoroutineContext minusKey(@NotNull ThreadContextElement threadContextElement, @NotNull CoroutineContext.a aVar) {
            return CoroutineContext.Element.DefaultImpls.minusKey(threadContextElement, aVar);
        }

        @NotNull
        public static <S> CoroutineContext plus(@NotNull ThreadContextElement threadContextElement, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.plus(threadContextElement, coroutineContext);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    /* synthetic */ Object fold(Object obj, @NotNull oc.p pVar);

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    /* synthetic */ CoroutineContext.Element get(@NotNull CoroutineContext.a aVar);

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    /* synthetic */ CoroutineContext.a getKey();

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    /* synthetic */ CoroutineContext minusKey(@NotNull CoroutineContext.a aVar);

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    /* synthetic */ CoroutineContext plus(@NotNull CoroutineContext coroutineContext);

    void restoreThreadContext(@NotNull CoroutineContext coroutineContext, Object obj);

    Object updateThreadContext(@NotNull CoroutineContext coroutineContext);
}
