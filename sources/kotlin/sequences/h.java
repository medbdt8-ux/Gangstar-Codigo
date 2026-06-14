package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class h {
    @Nullable
    public abstract Object yield(Object obj, @NotNull jc.c<? super kotlin.m> cVar);

    @Nullable
    public final Object yieldAll(@NotNull Iterable<Object> iterable, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objYieldAll;
        return (!((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) && (objYieldAll = yieldAll(iterable.iterator(), cVar)) == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) ? objYieldAll : kotlin.m.f77947a;
    }

    @Nullable
    public abstract Object yieldAll(@NotNull Iterator<Object> it, @NotNull jc.c<? super kotlin.m> cVar);

    @Nullable
    public final Object yieldAll(@NotNull f fVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objYieldAll = yieldAll(fVar.iterator(), cVar);
        return objYieldAll == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objYieldAll : kotlin.m.f77947a;
    }
}
