package io.ktor.network.sockets;

import io.ktor.network.sockets.DatagramReadChannel;
import io.ktor.network.sockets.DatagramWriteChannel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface DatagramReadWriteChannel extends DatagramReadChannel, DatagramWriteChannel {

    public static final class DefaultImpls {
        @Nullable
        public static Object receive(@NotNull DatagramReadWriteChannel datagramReadWriteChannel, @NotNull jc.c<? super h> cVar) {
            return DatagramReadChannel.DefaultImpls.receive(datagramReadWriteChannel, cVar);
        }

        @Nullable
        public static Object send(@NotNull DatagramReadWriteChannel datagramReadWriteChannel, @NotNull h hVar, @NotNull jc.c<? super kotlin.m> cVar) {
            Object objSend = DatagramWriteChannel.DefaultImpls.send(datagramReadWriteChannel, hVar, cVar);
            return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
        }
    }

    @Override // io.ktor.network.sockets.DatagramReadChannel
    @NotNull
    /* synthetic */ ReceiveChannel getIncoming();

    @NotNull
    /* synthetic */ SendChannel getOutgoing();

    @Override // io.ktor.network.sockets.DatagramReadChannel
    @Nullable
    /* synthetic */ Object receive(@NotNull jc.c cVar);

    @Nullable
    /* synthetic */ Object send(@NotNull h hVar, @NotNull jc.c cVar);
}
