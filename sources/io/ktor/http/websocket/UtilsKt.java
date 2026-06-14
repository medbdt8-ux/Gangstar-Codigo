package io.ktor.http.websocket;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import io.ktor.util.Base64Kt;
import io.ktor.util.CryptoKt;
import io.ktor.utils.io.core.StringsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UtilsKt {
    @NotNull
    public static final String websocketServerAccept(@NotNull String nonce) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        return Base64Kt.encodeBase64(CryptoKt.sha1(StringsKt.toByteArray(j.trim(nonce).toString() + WebSocketProtocol.ACCEPT_MAGIC, c.f78276g)));
    }
}
