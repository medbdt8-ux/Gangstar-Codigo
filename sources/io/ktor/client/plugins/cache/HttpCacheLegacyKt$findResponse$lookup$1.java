package io.ktor.client.plugins.cache;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class HttpCacheLegacyKt$findResponse$lookup$1 extends FunctionReferenceImpl implements l {
    HttpCacheLegacyKt$findResponse$lookup$1(Object obj) {
        super(1, obj, x.class, "get", "get(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // oc.l
    public final String invoke(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((x) this.receiver).get(p02);
    }
}
