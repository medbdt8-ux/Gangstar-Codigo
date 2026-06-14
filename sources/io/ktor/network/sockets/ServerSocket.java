package io.ktor.network.sockets;

import io.ktor.network.sockets.ASocket;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ServerSocket extends ASocket, a, Acceptable {

    public static final class DefaultImpls {
        public static void dispose(@NotNull ServerSocket serverSocket) {
            ASocket.DefaultImpls.dispose(serverSocket);
        }
    }

    @Override // io.ktor.network.sockets.Acceptable
    @Nullable
    /* synthetic */ Object accept(@NotNull jc.c cVar);

    @Override // io.ktor.network.sockets.ASocket, kotlinx.coroutines.z
    /* synthetic */ void dispose();

    @Override // io.ktor.network.sockets.a
    @NotNull
    /* synthetic */ l getLocalAddress();

    @Override // io.ktor.network.sockets.ASocket
    @NotNull
    /* synthetic */ Job getSocketContext();
}
