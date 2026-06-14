package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class f implements jc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f78879a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CoroutineContext f78880b = EmptyCoroutineContext.f77715a;

    private f() {
    }

    @Override // jc.c
    @NotNull
    public CoroutineContext getContext() {
        return f78880b;
    }

    @Override // jc.c
    public void resumeWith(@NotNull Object obj) {
    }
}
