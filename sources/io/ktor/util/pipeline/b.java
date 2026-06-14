package io.ktor.util.pipeline;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f69984a;

    public b(@NotNull Object context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f69984a = context;
    }

    @Nullable
    public abstract Object execute$ktor_utils(@NotNull Object obj, @NotNull jc.c<Object> cVar);

    public abstract void finish();

    @NotNull
    public final Object getContext() {
        return this.f69984a;
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public abstract /* synthetic */ CoroutineContext getCoroutineContext();

    @NotNull
    public abstract Object getSubject();

    @Nullable
    public abstract Object proceed(@NotNull jc.c<Object> cVar);

    @Nullable
    public abstract Object proceedWith(@NotNull Object obj, @NotNull jc.c<Object> cVar);

    public abstract void setSubject(@NotNull Object obj);
}
