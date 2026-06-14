package io.ktor.network.sockets;

import io.ktor.network.sockets.ASocket;
import io.ktor.network.sockets.DatagramReadWriteChannel;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface BoundDatagramSocket extends ASocket, a, DatagramReadWriteChannel {

    public static final class DefaultImpls {
        public static void dispose(@NotNull BoundDatagramSocket boundDatagramSocket) {
            ASocket.DefaultImpls.dispose(boundDatagramSocket);
        }

        @Nullable
        public static Object receive(@NotNull BoundDatagramSocket boundDatagramSocket, @NotNull jc.c<? super h> cVar) {
            return DatagramReadWriteChannel.DefaultImpls.receive(boundDatagramSocket, cVar);
        }

        @Nullable
        public static Object send(@NotNull BoundDatagramSocket boundDatagramSocket, @NotNull h hVar, @NotNull jc.c<? super kotlin.m> cVar) {
            Object objSend = DatagramReadWriteChannel.DefaultImpls.send(boundDatagramSocket, hVar, cVar);
            return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
        }
    }

    @Override // io.ktor.network.sockets.ASocket, kotlinx.coroutines.z
    /* synthetic */ void dispose();

    @Override // io.ktor.network.sockets.DatagramReadWriteChannel, io.ktor.network.sockets.DatagramReadChannel
    @NotNull
    /* synthetic */ ReceiveChannel getIncoming();

    @Override // io.ktor.network.sockets.a
    @NotNull
    /* synthetic */ l getLocalAddress();

    @Override // io.ktor.network.sockets.DatagramReadWriteChannel, io.ktor.network.sockets.DatagramWriteChannel
    @NotNull
    /* synthetic */ SendChannel getOutgoing();

    @Override // io.ktor.network.sockets.ASocket
    @NotNull
    /* synthetic */ Job getSocketContext();

    @Override // io.ktor.network.sockets.DatagramReadWriteChannel, io.ktor.network.sockets.DatagramReadChannel
    @Nullable
    /* synthetic */ Object receive(@NotNull jc.c cVar);

    @Override // io.ktor.network.sockets.DatagramReadWriteChannel, io.ktor.network.sockets.DatagramWriteChannel
    @Nullable
    /* synthetic */ Object send(@NotNull h hVar, @NotNull jc.c cVar);
}
