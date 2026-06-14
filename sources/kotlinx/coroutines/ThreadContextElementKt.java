package kotlinx.coroutines;

import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.internal.ThreadLocalKey;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ThreadContextElementKt {
    @NotNull
    public static final <T> ThreadContextElement asContextElement(@NotNull ThreadLocal<T> threadLocal, T t10) {
        return new kotlinx.coroutines.internal.y(t10, threadLocal);
    }

    public static /* synthetic */ ThreadContextElement asContextElement$default(ThreadLocal threadLocal, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = threadLocal.get();
        }
        return asContextElement(threadLocal, obj);
    }

    @Nullable
    public static final Object ensurePresent(@NotNull ThreadLocal<?> threadLocal, @NotNull jc.c<? super kotlin.m> cVar) {
        if (cVar.getContext().get(new ThreadLocalKey(threadLocal)) != null) {
            return kotlin.m.f77947a;
        }
        throw new IllegalStateException(("ThreadLocal " + threadLocal + " is missing from context " + cVar.getContext()).toString());
    }

    @Nullable
    public static final Object isPresent(@NotNull ThreadLocal<?> threadLocal, @NotNull jc.c<? super Boolean> cVar) {
        return Boxing.boxBoolean(cVar.getContext().get(new ThreadLocalKey(threadLocal)) != null);
    }
}
