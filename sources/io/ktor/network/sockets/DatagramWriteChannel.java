package io.ktor.network.sockets;

import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface DatagramWriteChannel {

    public static final class DefaultImpls {
        @Nullable
        public static Object send(@NotNull DatagramWriteChannel datagramWriteChannel, @NotNull h hVar, @NotNull jc.c<? super kotlin.m> cVar) {
            Object objSend = datagramWriteChannel.getOutgoing().send(hVar, cVar);
            return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
        }
    }

    @NotNull
    SendChannel getOutgoing();

    @Nullable
    Object send(@NotNull h hVar, @NotNull jc.c<? super kotlin.m> cVar);
}
