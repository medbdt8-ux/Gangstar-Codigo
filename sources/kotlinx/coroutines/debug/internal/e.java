package kotlinx.coroutines.debug.internal;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f78602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.coroutines.jvm.internal.b f78603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f78604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f78605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f78606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Thread f78607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final kotlin.coroutines.jvm.internal.b f78608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f78609h;

    public e(@NotNull DebugCoroutineInfoImpl debugCoroutineInfoImpl, @NotNull CoroutineContext coroutineContext) {
        this.f78602a = coroutineContext;
        this.f78603b = debugCoroutineInfoImpl.getCreationStackBottom$kotlinx_coroutines_core();
        this.f78604c = debugCoroutineInfoImpl.f78583b;
        this.f78605d = debugCoroutineInfoImpl.getCreationStackTrace();
        this.f78606e = debugCoroutineInfoImpl.getState$kotlinx_coroutines_core();
        this.f78607f = debugCoroutineInfoImpl.lastObservedThread;
        this.f78608g = debugCoroutineInfoImpl.getLastObservedFrame$kotlinx_coroutines_core();
        this.f78609h = debugCoroutineInfoImpl.lastObservedStackTrace$kotlinx_coroutines_core();
    }

    @NotNull
    public final CoroutineContext getContext() {
        return this.f78602a;
    }

    @Nullable
    public final kotlin.coroutines.jvm.internal.b getCreationStackBottom$kotlinx_coroutines_core() {
        return this.f78603b;
    }

    @NotNull
    public final List<StackTraceElement> getCreationStackTrace() {
        return this.f78605d;
    }

    @Nullable
    public final kotlin.coroutines.jvm.internal.b getLastObservedFrame() {
        return this.f78608g;
    }

    @Nullable
    public final Thread getLastObservedThread() {
        return this.f78607f;
    }

    public final long getSequenceNumber() {
        return this.f78604c;
    }

    @NotNull
    public final String getState() {
        return this.f78606e;
    }

    @NotNull
    public final List<StackTraceElement> lastObservedStackTrace() {
        return this.f78609h;
    }
}
