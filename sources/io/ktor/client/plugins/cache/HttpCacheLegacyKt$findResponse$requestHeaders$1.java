package io.ktor.client.plugins.cache;

import io.ktor.http.Headers;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class HttpCacheLegacyKt$findResponse$requestHeaders$1 extends FunctionReferenceImpl implements l {
    HttpCacheLegacyKt$findResponse$requestHeaders$1(Object obj) {
        super(1, obj, Headers.class, "get", "get(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // oc.l
    public final String invoke(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((Headers) this.receiver).get(p02);
    }
}
