package io.ktor.client.utils;

import io.ktor.http.Headers;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import na.x;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HeadersKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final m b(x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        return m.f77947a;
    }

    @NotNull
    public static final Headers buildHeaders(@NotNull l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        x xVar = new x(0, 1, null);
        block.invoke(xVar);
        return xVar.build();
    }

    public static /* synthetic */ Headers buildHeaders$default(l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = new l() { // from class: io.ktor.client.utils.b
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return HeadersKt.b((x) obj2);
                }
            };
        }
        return buildHeaders(lVar);
    }
}
