package app.cash.zipline;

import app.cash.zipline.internal.bridge.r;
import g.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ZiplineScopedKt {
    @NotNull
    public static final <T extends ZiplineService> T withScope(@NotNull T t10, @NotNull i scope) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (t10 instanceof r) {
            return (T) ((r) t10).getCallHandler().withScope(scope).outboundService();
        }
        throw new IllegalArgumentException(("cannot scope " + t10 + "; it isn't an outbound service").toString());
    }
}
