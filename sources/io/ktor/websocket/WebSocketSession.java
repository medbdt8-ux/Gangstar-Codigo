package io.ktor.websocket;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface WebSocketSession extends s {

    public static final class DefaultImpls {
        @Nullable
        public static Object send(@NotNull WebSocketSession webSocketSession, @NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar) {
            Object objSend = webSocketSession.getOutgoing().send(frame, cVar);
            return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
        }
    }

    @Nullable
    Object flush(@NotNull jc.c<? super kotlin.m> cVar);

    @Override // kotlinx.coroutines.s
    @NotNull
    /* synthetic */ CoroutineContext getCoroutineContext();

    @NotNull
    List<k> getExtensions();

    @NotNull
    ReceiveChannel getIncoming();

    boolean getMasking();

    long getMaxFrameSize();

    @NotNull
    SendChannel getOutgoing();

    @Nullable
    Object send(@NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar);

    void setMasking(boolean z10);

    void setMaxFrameSize(long j10);

    void terminate();
}
