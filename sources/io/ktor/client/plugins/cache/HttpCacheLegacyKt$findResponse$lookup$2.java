package io.ktor.client.plugins.cache;

import java.util.List;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class HttpCacheLegacyKt$findResponse$lookup$2 extends FunctionReferenceImpl implements l {
    HttpCacheLegacyKt$findResponse$lookup$2(Object obj) {
        super(1, obj, x.class, "getAll", "getAll(Ljava/lang/String;)Ljava/util/List;", 0);
    }

    @Override // oc.l
    public final List<String> invoke(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return ((x) this.receiver).getAll(p02);
    }
}
