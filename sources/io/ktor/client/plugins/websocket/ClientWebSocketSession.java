package io.ktor.client.plugins.websocket;

import io.ktor.client.call.HttpClientCall;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketSession;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ClientWebSocketSession extends WebSocketSession {

    public static final class DefaultImpls {
        @Nullable
        public static Object send(@NotNull ClientWebSocketSession clientWebSocketSession, @NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar) {
            Object objSend = WebSocketSession.DefaultImpls.send(clientWebSocketSession, frame, cVar);
            return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
        }
    }

    @Override // io.ktor.websocket.WebSocketSession
    @Nullable
    /* synthetic */ Object flush(@NotNull jc.c cVar);

    @NotNull
    HttpClientCall getCall();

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

    @Override // io.ktor.websocket.WebSocketSession
    @Nullable
    /* synthetic */ Object send(@NotNull Frame frame, @NotNull jc.c cVar);

    @Override // io.ktor.websocket.WebSocketSession
    /* synthetic */ void setMasking(boolean z10);

    @Override // io.ktor.websocket.WebSocketSession
    /* synthetic */ void setMaxFrameSize(long j10);

    @Override // io.ktor.websocket.WebSocketSession
    /* synthetic */ void terminate();
}
