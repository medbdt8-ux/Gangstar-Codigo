package io.bidmachine.util.network;

import androidx.webkit.ProxyConfig;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NetworkUtilsKt {
    public static final void disconnectSafely(@Nullable HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            httpURLConnection.disconnect();
            m mVar = m.f77947a;
        } catch (Throwable unused) {
        }
    }

    public static final boolean isHttp(@NotNull URL url) {
        Intrinsics.checkNotNullParameter(url, "<this>");
        return Intrinsics.areEqual(ProxyConfig.MATCH_HTTP, url.getProtocol()) || Intrinsics.areEqual("https", url.getProtocol());
    }

    @NotNull
    public static final byte[] readBytes(@NotNull URLConnection uRLConnection) throws IOException {
        Intrinsics.checkNotNullParameter(uRLConnection, "<this>");
        InputStream it = uRLConnection.getInputStream();
        try {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            byte[] bytes = ByteStreamsKt.readBytes(it);
            CloseableKt.closeFinally(it, null);
            return bytes;
        } finally {
        }
    }

    @Nullable
    public static final byte[] readBytesSafely(@NotNull URLConnection uRLConnection) {
        Intrinsics.checkNotNullParameter(uRLConnection, "<this>");
        try {
            return readBytes(uRLConnection);
        } catch (Throwable unused) {
            return null;
        }
    }
}
