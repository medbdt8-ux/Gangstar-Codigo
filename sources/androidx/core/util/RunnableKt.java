package androidx.core.util;

import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class RunnableKt {
    @NotNull
    public static final Runnable asRunnable(@NotNull jc.c<? super m> cVar) {
        return new ContinuationRunnable(cVar);
    }
}
