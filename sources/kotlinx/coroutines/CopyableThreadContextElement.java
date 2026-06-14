package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ThreadContextElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface CopyableThreadContextElement extends ThreadContextElement {

    public static final class DefaultImpls {
        public static <S, R> R fold(@NotNull CopyableThreadContextElement copyableThreadContextElement, R r10, @NotNull oc.p pVar) {
            return (R) ThreadContextElement.DefaultImpls.fold(copyableThreadContextElement, r10, pVar);
        }

        @Nullable
        public static <S, E extends CoroutineContext.Element> E get(@NotNull CopyableThreadContextElement copyableThreadContextElement, @NotNull CoroutineContext.a aVar) {
            return (E) ThreadContextElement.DefaultImpls.get(copyableThreadContextElement, aVar);
        }

        @NotNull
        public static <S> CoroutineContext minusKey(@NotNull CopyableThreadContextElement copyableThreadContextElement, @NotNull CoroutineContext.a aVar) {
            return ThreadContextElement.DefaultImpls.minusKey(copyableThreadContextElement, aVar);
        }

        @NotNull
        public static <S> CoroutineContext plus(@NotNull CopyableThreadContextElement copyableThreadContextElement, @NotNull CoroutineContext coroutineContext) {
            return ThreadContextElement.DefaultImpls.plus(copyableThreadContextElement, coroutineContext);
        }
    }
}
