package kotlinx.coroutines.flow.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b {
    public abstract boolean allocateLocked(Object obj);

    @NotNull
    public abstract jc.c<kotlin.m>[] freeLocked(Object obj);
}
