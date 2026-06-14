package io.ktor.utils.io;

import kotlinx.io.Sink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface a extends ByteWriteChannel {
    @Override // io.ktor.utils.io.ByteWriteChannel
    /* synthetic */ void cancel(@Nullable Throwable th);

    void close();

    @Override // io.ktor.utils.io.ByteWriteChannel
    @Nullable
    /* synthetic */ Object flush(@NotNull jc.c cVar);

    @Override // io.ktor.utils.io.ByteWriteChannel
    @Nullable
    /* synthetic */ Object flushAndClose(@NotNull jc.c cVar);

    void flushWriteBuffer();

    @Override // io.ktor.utils.io.ByteWriteChannel
    @Nullable
    /* synthetic */ Throwable getClosedCause();

    @Override // io.ktor.utils.io.ByteWriteChannel
    @NotNull
    /* synthetic */ Sink getWriteBuffer();

    @Override // io.ktor.utils.io.ByteWriteChannel
    /* synthetic */ boolean isClosedForWrite();
}
