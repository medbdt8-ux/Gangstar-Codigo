package kotlinx.coroutines.sync;

import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface e {
    @Nullable
    Object acquire(@NotNull jc.c<? super m> cVar);

    int getAvailablePermits();

    void release();

    boolean tryAcquire();
}
