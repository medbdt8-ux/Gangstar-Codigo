package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f78900a;

    public v(@NotNull Throwable th) {
        this.f78900a = th;
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object emit(@Nullable Object obj, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        throw this.f78900a;
    }
}
