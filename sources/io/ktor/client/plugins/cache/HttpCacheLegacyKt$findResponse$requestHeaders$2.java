package io.ktor.client.plugins.cache;

import io.ktor.http.Headers;
import java.util.List;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class HttpCacheLegacyKt$findResponse$requestHeaders$2 extends FunctionReferenceImpl implements l {
    HttpCacheLegacyKt$findResponse$requestHeaders$2(Object obj) {
        super(1, obj, Headers.class, "getAll", "getAll(Ljava/lang/String;)Ljava/util/List;", 0);
    }

    @Override // oc.l
    public final List<String> invoke(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((Headers) this.receiver).getAll(p02);
    }
}
