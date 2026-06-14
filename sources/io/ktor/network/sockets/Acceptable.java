package io.ktor.network.sockets;

import io.ktor.network.sockets.ASocket;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface Acceptable extends ASocket {

    public static final class DefaultImpls {
        public static <S extends ASocket> void dispose(@NotNull Acceptable acceptable) {
            ASocket.DefaultImpls.dispose(acceptable);
        }
    }

    @Nullable
    Object accept(@NotNull jc.c<ASocket> cVar);

    @Override // io.ktor.network.sockets.ASocket, kotlinx.coroutines.z
    /* synthetic */ void dispose();

    @Override // io.ktor.network.sockets.ASocket
    @NotNull
    /* synthetic */ Job getSocketContext();
}
