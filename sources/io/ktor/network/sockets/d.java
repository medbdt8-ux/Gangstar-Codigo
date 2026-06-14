package io.ktor.network.sockets;

import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ReaderJob;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface d {
    @NotNull
    ReaderJob attachForWriting(@NotNull ByteChannel byteChannel);
}
