package io.ktor.http;

import io.ktor.http.Parameters;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import na.h0;
import na.i0;
import na.j0;
import na.k0;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ParametersKt {
    @NotNull
    public static final h0 ParametersBuilder(int i10) {
        return new i0(i10);
    }

    public static /* synthetic */ h0 ParametersBuilder$default(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8;
        }
        return ParametersBuilder(i10);
    }

    @NotNull
    public static final Parameters parameters(@NotNull l builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Parameters.a aVar = Parameters.f69480b;
        h0 h0VarParametersBuilder$default = ParametersBuilder$default(0, 1, null);
        builder.invoke(h0VarParametersBuilder$default);
        return h0VarParametersBuilder$default.build();
    }

    @NotNull
    public static final Parameters parametersOf() {
        return Parameters.f69480b.getEmpty();
    }

    @NotNull
    public static final Parameters plus(@NotNull Parameters parameters, @NotNull Parameters other) {
        Intrinsics.checkNotNullParameter(parameters, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (parameters.getCaseInsensitiveName() != other.getCaseInsensitiveName()) {
            throw new IllegalArgumentException("Cannot concatenate Parameters with case-sensitive and case-insensitive names");
        }
        if (parameters.isEmpty()) {
            return other;
        }
        if (other.isEmpty()) {
            return parameters;
        }
        Parameters.a aVar = Parameters.f69480b;
        h0 h0VarParametersBuilder$default = ParametersBuilder$default(0, 1, null);
        h0VarParametersBuilder$default.appendAll(parameters);
        h0VarParametersBuilder$default.appendAll(other);
        return h0VarParametersBuilder$default.build();
    }

    @NotNull
    public static final Parameters parametersOf(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new k0(name, b0.listOf(value));
    }

    @NotNull
    public static final Parameters parametersOf(@NotNull String name, @NotNull List<String> values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        return new k0(name, values);
    }

    @NotNull
    public static final Parameters parametersOf(@NotNull Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new j0(map);
    }

    @NotNull
    public static final Parameters parametersOf(@NotNull Pair<String, ? extends List<String>>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return new j0(o0.toMap(n.asList(pairs)));
    }
}
