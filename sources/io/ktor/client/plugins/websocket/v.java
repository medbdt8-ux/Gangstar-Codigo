package io.ktor.client.plugins.websocket;

import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.websocket.UtilsKt;
import io.ktor.util.Base64Kt;
import io.ktor.util.CryptoKt;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class v extends la.r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f69111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Headers f69112d;

    public v() {
        String str = Base64Kt.encodeBase64(CryptoKt.generateNonce(16));
        this.f69111c = str;
        x xVar = new x(0, 1, null);
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        xVar.append(httpHeaders.getUpgrade(), "websocket");
        xVar.append(httpHeaders.getConnection(), "Upgrade");
        xVar.append(httpHeaders.getSecWebSocketKey(), str);
        xVar.append(httpHeaders.getSecWebSocketVersion(), "13");
        this.f69112d = xVar.build();
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public Headers getHeaders() {
        return this.f69112d;
    }

    @NotNull
    public String toString() {
        return "WebSocketContent";
    }

    @Override // la.r
    public void verify(@NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        String str = headers.get(httpHeaders.getSecWebSocketAccept());
        if (str == null) {
            throw new IllegalStateException(("Server should specify header " + httpHeaders.getSecWebSocketAccept()).toString());
        }
        String strWebsocketServerAccept = UtilsKt.websocketServerAccept(this.f69111c);
        if (Intrinsics.areEqual(strWebsocketServerAccept, str)) {
            return;
        }
        throw new IllegalStateException(("Failed to verify server accept header. Expected: " + strWebsocketServerAccept + ", received: " + str).toString());
    }
}
