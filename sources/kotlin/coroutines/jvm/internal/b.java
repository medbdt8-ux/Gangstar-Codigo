package kotlin.coroutines.jvm.internal;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface b {
    @Nullable
    b getCallerFrame();

    @Nullable
    StackTraceElement getStackTraceElement();
}
