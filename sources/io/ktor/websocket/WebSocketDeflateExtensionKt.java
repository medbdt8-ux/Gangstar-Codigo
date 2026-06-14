package io.ktor.websocket;

import io.ktor.websocket.Frame;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketDeflateExtensionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(Frame frame) {
        return frame.getRsv1() && ((frame instanceof Frame.f) || (frame instanceof Frame.a));
    }
}
