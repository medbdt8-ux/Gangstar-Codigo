package io.ktor.utils.io;

import kotlin.m;
import kotlinx.io.Sink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ByteWriteChannel {

    public static final class DefaultImpls {
        public static /* synthetic */ void getWriteBuffer$annotations() {
        }
    }

    void cancel(@Nullable Throwable th);

    @Nullable
    Object flush(@NotNull jc.c<? super m> cVar);

    @Nullable
    Object flushAndClose(@NotNull jc.c<? super m> cVar);

    @Nullable
    Throwable getClosedCause();

    @NotNull
    Sink getWriteBuffer();

    boolean isClosedForWrite();
}
