package io.ktor.network.sockets;

import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface DatagramReadChannel {

    public static final class DefaultImpls {
        @Nullable
        public static Object receive(@NotNull DatagramReadChannel datagramReadChannel, @NotNull jc.c<? super h> cVar) {
            return datagramReadChannel.getIncoming().receive(cVar);
        }
    }

    @NotNull
    ReceiveChannel getIncoming();

    @Nullable
    Object receive(@NotNull jc.c<? super h> cVar);
}
