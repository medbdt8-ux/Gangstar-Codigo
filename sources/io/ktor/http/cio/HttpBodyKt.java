package io.ktor.http.cio;

import io.ktor.http.HttpMethod;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpBodyKt {
    private static final boolean a(CharSequence charSequence) {
        if (CharsKt.equalsLowerCase$default(charSequence, 0, 0, "chunked", 3, null)) {
            return true;
        }
        boolean z10 = false;
        if (CharsKt.equalsLowerCase$default(charSequence, 0, 0, "identity", 3, null)) {
            return false;
        }
        Iterator it = kotlin.text.j.split$default(charSequence, new String[]{","}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            String lowerCase = kotlin.text.j.trim((String) it.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "chunked")) {
                if (z10) {
                    throw new IllegalArgumentException("Double-chunked TE is not supported: " + ((Object) charSequence));
                }
                z10 = true;
            } else if (!Intrinsics.areEqual(lowerCase, "identity")) {
                throw new IllegalArgumentException("Unsupported transfer encoding " + lowerCase);
            }
        }
        return z10;
    }

    public static final boolean expectHttpBody(@NotNull HttpMethod method, long j10, @Nullable CharSequence charSequence, @Nullable ConnectionOptions connectionOptions, @Nullable CharSequence charSequence2) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (charSequence != null) {
            a(charSequence);
            return true;
        }
        if (j10 != -1) {
            return j10 > 0;
        }
        HttpMethod.a aVar = HttpMethod.f69424b;
        return (Intrinsics.areEqual(method, aVar.getGet()) || Intrinsics.areEqual(method, aVar.getHead()) || Intrinsics.areEqual(method, aVar.getOptions()) || connectionOptions == null || !connectionOptions.getClose()) ? false : true;
    }

    public static final boolean expectHttpUpgrade(@NotNull HttpMethod method, @Nullable CharSequence charSequence, @Nullable ConnectionOptions connectionOptions) {
        Intrinsics.checkNotNullParameter(method, "method");
        return Intrinsics.areEqual(method, HttpMethod.f69424b.getGet()) && charSequence != null && connectionOptions != null && connectionOptions.getUpgrade();
    }

    @Nullable
    public static final Object parseHttpBody(@Nullable HttpProtocolVersion httpProtocolVersion, long j10, @Nullable CharSequence charSequence, @Nullable ConnectionOptions connectionOptions, @NotNull ByteReadChannel byteReadChannel, @NotNull ByteWriteChannel byteWriteChannel, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        if (charSequence != null && a(charSequence)) {
            Object objDecodeChunked = ChunkedTransferEncodingKt.decodeChunked(byteReadChannel, byteWriteChannel, cVar);
            return objDecodeChunked == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objDecodeChunked : kotlin.m.f77947a;
        }
        if (j10 != -1) {
            Object objCopyTo = ByteReadChannelOperationsKt.copyTo(byteReadChannel, byteWriteChannel, j10, cVar);
            return objCopyTo == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCopyTo : kotlin.m.f77947a;
        }
        if ((connectionOptions == null || !connectionOptions.getClose()) && !(connectionOptions == null && Intrinsics.areEqual(httpProtocolVersion, HttpProtocolVersion.f69435d.getHTTP_1_0()))) {
            ByteWriteChannelOperationsKt.close(byteWriteChannel, new IllegalStateException("Failed to parse request body: request body length should be specified,\nchunked transfer encoding should be used or\nkeep-alive should be disabled (connection: close)"));
            return kotlin.m.f77947a;
        }
        Object objCopyTo2 = ByteReadChannelOperationsKt.copyTo(byteReadChannel, byteWriteChannel, Long.MAX_VALUE, cVar);
        return objCopyTo2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCopyTo2 : kotlin.m.f77947a;
    }

    public static final boolean expectHttpUpgrade(@NotNull p request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return expectHttpUpgrade(request.getMethod(), request.getHeaders().get("Upgrade"), ConnectionOptions.f69527e.parse(request.getHeaders().get("Connection")));
    }

    public static final boolean expectHttpBody(@NotNull p request) {
        Intrinsics.checkNotNullParameter(request, "request");
        HttpMethod method = request.getMethod();
        CharSequence charSequence = request.getHeaders().get("Content-Length");
        return expectHttpBody(method, charSequence != null ? CharsKt.parseDecLong(charSequence) : -1L, request.getHeaders().get("Transfer-Encoding"), ConnectionOptions.f69527e.parse(request.getHeaders().get("Connection")), request.getHeaders().get("Content-Type"));
    }

    @Nullable
    public static final Object parseHttpBody(long j10, @Nullable CharSequence charSequence, @Nullable ConnectionOptions connectionOptions, @NotNull ByteReadChannel byteReadChannel, @NotNull ByteWriteChannel byteWriteChannel, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        Object httpBody = parseHttpBody(null, j10, charSequence, connectionOptions, byteReadChannel, byteWriteChannel, cVar);
        return httpBody == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? httpBody : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object parseHttpBody(@NotNull HttpHeadersMap httpHeadersMap, @NotNull ByteReadChannel byteReadChannel, @NotNull ByteWriteChannel byteWriteChannel, @NotNull jc.c<? super kotlin.m> cVar) throws Throwable {
        CharSequence charSequence = httpHeadersMap.get("Content-Length");
        Object httpBody = parseHttpBody(null, charSequence != null ? CharsKt.parseDecLong(charSequence) : -1L, httpHeadersMap.get("Transfer-Encoding"), ConnectionOptions.f69527e.parse(httpHeadersMap.get("Connection")), byteReadChannel, byteWriteChannel, cVar);
        return httpBody == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? httpBody : kotlin.m.f77947a;
    }
}
