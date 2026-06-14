package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b {
    public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
        this();
    }

    @Nullable
    public abstract Object callRecursive(Object obj, @NotNull jc.c<Object> cVar);

    @Nullable
    public abstract <U, S> Object callRecursive(@NotNull a aVar, U u10, @NotNull jc.c<? super S> cVar);

    @NotNull
    public final Void invoke(@NotNull a aVar, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        throw new UnsupportedOperationException("Should not be called from DeepRecursiveScope");
    }

    private b() {
    }
}
