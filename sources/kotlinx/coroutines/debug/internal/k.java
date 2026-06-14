package kotlinx.coroutines.debug.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k implements kotlin.coroutines.jvm.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.jvm.internal.b f78612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StackTraceElement f78613b;

    public k(@Nullable kotlin.coroutines.jvm.internal.b bVar, @NotNull StackTraceElement stackTraceElement) {
        this.f78612a = bVar;
        this.f78613b = stackTraceElement;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public kotlin.coroutines.jvm.internal.b getCallerFrame() {
        return this.f78612a;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @NotNull
    public StackTraceElement getStackTraceElement() {
        return this.f78613b;
    }
}
