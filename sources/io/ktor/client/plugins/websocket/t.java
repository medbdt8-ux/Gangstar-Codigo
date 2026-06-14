package io.ktor.client.plugins.websocket;

import io.ktor.client.call.HttpClientCall;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketSession;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class t implements ClientWebSocketSession, WebSocketSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ WebSocketSession f69108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpClientCall f69109b;

    public t(@NotNull HttpClientCall call, @NotNull WebSocketSession session) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(session, "session");
        this.f69108a = session;
        this.f69109b = call;
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    @Nullable
    public Object flush(@NotNull jc.c<? super kotlin.m> cVar) {
        return this.f69108a.flush(cVar);
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession
    @NotNull
    public HttpClientCall getCall() {
        return this.f69109b;
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69108a.getCoroutineContext();
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    @NotNull
    public List<io.ktor.websocket.k> getExtensions() {
        return this.f69108a.getExtensions();
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    @NotNull
    public ReceiveChannel getIncoming() {
        return this.f69108a.getIncoming();
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return this.f69108a.getMasking();
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return this.f69108a.getMaxFrameSize();
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    @NotNull
    public SendChannel getOutgoing() {
        return this.f69108a.getOutgoing();
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    @Nullable
    public Object send(@NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar) {
        return this.f69108a.send(frame, cVar);
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z10) {
        this.f69108a.setMasking(z10);
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j10) {
        this.f69108a.setMaxFrameSize(j10);
    }

    @Override // io.ktor.client.plugins.websocket.ClientWebSocketSession, io.ktor.websocket.WebSocketSession
    public void terminate() {
        this.f69108a.terminate();
    }
}
