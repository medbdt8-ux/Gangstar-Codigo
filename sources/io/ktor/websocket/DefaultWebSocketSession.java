package io.ktor.websocket;

import io.ktor.websocket.WebSocketSession;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface DefaultWebSocketSession extends WebSocketSession {

    public static final class DefaultImpls {
        @Nullable
        public static Object send(@NotNull DefaultWebSocketSession defaultWebSocketSession, @NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar) {
            Object objSend = WebSocketSession.DefaultImpls.send(defaultWebSocketSession, frame, cVar);
            return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void start$default(DefaultWebSocketSession defaultWebSocketSession, List list, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i10 & 1) != 0) {
                list = b0.emptyList();
            }
            defaultWebSocketSession.start(list);
        }
    }

    @Override // io.ktor.websocket.WebSocketSession
    @Nullable
    /* synthetic */ Object flush(@NotNull jc.c cVar);

    @NotNull
    Deferred getCloseReason();

    @Override // io.ktor.websocket.WebSocketSession, kotlinx.coroutines.s
    @NotNull
    /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    /* synthetic */ List getExtensions();

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    /* synthetic */ ReceiveChannel getIncoming();

    @Override // io.ktor.websocket.WebSocketSession
    /* synthetic */ boolean getMasking();

    @Override // io.ktor.websocket.WebSocketSession
    /* synthetic */ long getMaxFrameSize();

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    /* synthetic */ SendChannel getOutgoing();

    long getPingIntervalMillis();

    long getTimeoutMillis();

    @Override // io.ktor.websocket.WebSocketSession
    @Nullable
    /* synthetic */ Object send(@NotNull Frame frame, @NotNull jc.c cVar);

    @Override // io.ktor.websocket.WebSocketSession
    /* synthetic */ void setMasking(boolean z10);

    @Override // io.ktor.websocket.WebSocketSession
    /* synthetic */ void setMaxFrameSize(long j10);

    void setPingIntervalMillis(long j10);

    void setTimeoutMillis(long j10);

    void start(@NotNull List<? extends k> list);

    @Override // io.ktor.websocket.WebSocketSession
    /* synthetic */ void terminate();
}
