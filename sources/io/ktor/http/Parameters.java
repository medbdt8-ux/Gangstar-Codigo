package io.ktor.http;

import io.ktor.util.StringValues;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import na.h0;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface Parameters extends StringValues {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f69480b = a.f69481a;

    public static final class DefaultImpls {
        public static boolean contains(@NotNull Parameters parameters, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return StringValues.DefaultImpls.contains(parameters, name);
        }

        public static void forEach(@NotNull Parameters parameters, @NotNull p body) {
            Intrinsics.checkNotNullParameter(body, "body");
            StringValues.DefaultImpls.forEach(parameters, body);
        }

        @Nullable
        public static String get(@NotNull Parameters parameters, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return StringValues.DefaultImpls.get(parameters, name);
        }

        public static boolean contains(@NotNull Parameters parameters, @NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return StringValues.DefaultImpls.contains(parameters, name, value);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f69481a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Parameters f69482b = b.f69513d;

        private a() {
        }

        @NotNull
        public final Parameters build(@NotNull l builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
            builder.invoke(h0VarParametersBuilder$default);
            return h0VarParametersBuilder$default.build();
        }

        @NotNull
        public final Parameters getEmpty() {
            return f69482b;
        }
    }

    @Override // io.ktor.util.StringValues
    /* synthetic */ boolean contains(@NotNull String str);

    @Override // io.ktor.util.StringValues
    /* synthetic */ boolean contains(@NotNull String str, @NotNull String str2);

    @Override // io.ktor.util.StringValues
    @NotNull
    /* synthetic */ Set entries();

    @Override // io.ktor.util.StringValues
    /* synthetic */ void forEach(@NotNull p pVar);

    @Override // io.ktor.util.StringValues
    @Nullable
    /* synthetic */ String get(@NotNull String str);

    @Override // io.ktor.util.StringValues
    @Nullable
    /* synthetic */ List getAll(@NotNull String str);

    @Override // io.ktor.util.StringValues
    /* synthetic */ boolean getCaseInsensitiveName();

    @Override // io.ktor.util.StringValues
    /* synthetic */ boolean isEmpty();

    @Override // io.ktor.util.StringValues
    @NotNull
    /* synthetic */ Set names();
}
