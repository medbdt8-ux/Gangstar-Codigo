package io.ktor.network.sockets;

import io.ktor.network.sockets.ASocket;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ReaderJob;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface ReadWriteSocket extends ASocket, c, d {

    public static final class DefaultImpls {
        public static void dispose(@NotNull ReadWriteSocket readWriteSocket) {
            ASocket.DefaultImpls.dispose(readWriteSocket);
        }
    }

    @Override // io.ktor.network.sockets.c
    @NotNull
    /* synthetic */ io.ktor.utils.io.j attachForReading(@NotNull ByteChannel byteChannel);

    @Override // io.ktor.network.sockets.d
    @NotNull
    /* synthetic */ ReaderJob attachForWriting(@NotNull ByteChannel byteChannel);

    @Override // io.ktor.network.sockets.ASocket, kotlinx.coroutines.z
    /* synthetic */ void dispose();

    @Override // io.ktor.network.sockets.ASocket
    @NotNull
    /* synthetic */ Job getSocketContext();
}
