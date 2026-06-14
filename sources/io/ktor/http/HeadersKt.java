package io.ktor.http;

import io.ktor.http.Headers;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import na.y;
import na.z;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HeadersKt {
    @NotNull
    public static final Headers headers(@NotNull l builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Headers.a aVar = Headers.f69367a;
        x xVar = new x(0, 1, null);
        builder.invoke(xVar);
        return xVar.build();
    }

    @NotNull
    public static final Headers headersOf() {
        return Headers.f69367a.getEmpty();
    }

    @NotNull
    public static final Headers headersOf(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new z(name, b0.listOf(value));
    }

    @NotNull
    public static final Headers headersOf(@NotNull String name, @NotNull List<String> values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        return new z(name, values);
    }

    @NotNull
    public static final Headers headersOf(@NotNull Pair<String, ? extends List<String>>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return new y(o0.toMap(n.asList(pairs)));
    }
}
