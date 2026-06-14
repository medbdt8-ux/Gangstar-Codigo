package io.ktor.network.sockets;

import io.ktor.network.sockets.ReadWriteSocket;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ReaderJob;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface Socket extends ReadWriteSocket, a, b, kotlinx.coroutines.s {

    public static final class DefaultImpls {
        public static void dispose(@NotNull Socket socket) {
            ReadWriteSocket.DefaultImpls.dispose(socket);
        }
    }

    @Override // io.ktor.network.sockets.ReadWriteSocket, io.ktor.network.sockets.c
    @NotNull
    /* synthetic */ io.ktor.utils.io.j attachForReading(@NotNull ByteChannel byteChannel);

    @Override // io.ktor.network.sockets.ReadWriteSocket, io.ktor.network.sockets.d
    @NotNull
    /* synthetic */ ReaderJob attachForWriting(@NotNull ByteChannel byteChannel);

    @Override // io.ktor.network.sockets.ReadWriteSocket, io.ktor.network.sockets.ASocket, kotlinx.coroutines.z
    /* synthetic */ void dispose();

    @Override // kotlinx.coroutines.s
    @NotNull
    /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // io.ktor.network.sockets.a
    @NotNull
    /* synthetic */ l getLocalAddress();

    @Override // io.ktor.network.sockets.b
    @NotNull
    /* synthetic */ l getRemoteAddress();

    @Override // io.ktor.network.sockets.ReadWriteSocket, io.ktor.network.sockets.ASocket
    @NotNull
    /* synthetic */ Job getSocketContext();
}
