package io.ktor.util.pipeline;

import io.ktor.util.StackFramesJvmKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements kotlin.coroutines.jvm.internal.b, jc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f69990a = new f();

    private f() {
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @Nullable
    public kotlin.coroutines.jvm.internal.b getCallerFrame() {
        return null;
    }

    @Override // jc.c
    @NotNull
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.f77715a;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    @NotNull
    public StackTraceElement getStackTraceElement() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(e.class);
        e eVar = e.f69989a;
        return StackFramesJvmKt.createStackTraceElement(orCreateKotlinClass, "failedToCaptureStackFrame", "StackWalkingFailed.kt", 8);
    }

    @Override // jc.c
    public void resumeWith(@NotNull Object obj) {
        e.f69989a.failedToCaptureStackFrame();
    }
}
