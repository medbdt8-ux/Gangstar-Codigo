package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class l implements jc.c, kotlin.coroutines.jvm.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jc.c f78887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f78888b;

    public l(@NotNull jc.c<Object> cVar, @NotNull CoroutineContext coroutineContext) {
        this.f78887a = cVar;
        this.f78888b = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public kotlin.coroutines.jvm.internal.b getCallerFrame() {
        jc.c cVar = this.f78887a;
        if (cVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) cVar;
        }
        return null;
    }

    @Override // jc.c
    @NotNull
    public CoroutineContext getContext() {
        return this.f78888b;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // jc.c
    public void resumeWith(@NotNull Object obj) {
        this.f78887a.resumeWith(obj);
    }
}
