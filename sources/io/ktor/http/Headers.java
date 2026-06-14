package io.ktor.http;

import io.ktor.util.StringValues;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface Headers extends StringValues {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f69367a = a.f69368a;

    public static final class DefaultImpls {
        public static boolean contains(@NotNull Headers headers, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return StringValues.DefaultImpls.contains(headers, name);
        }

        public static void forEach(@NotNull Headers headers, @NotNull p body) {
            Intrinsics.checkNotNullParameter(body, "body");
            StringValues.DefaultImpls.forEach(headers, body);
        }

        @Nullable
        public static String get(@NotNull Headers headers, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return StringValues.DefaultImpls.get(headers, name);
        }

        public static boolean contains(@NotNull Headers headers, @NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return StringValues.DefaultImpls.contains(headers, name, value);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f69368a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Headers f69369b = io.ktor.http.a.f69498d;

        private a() {
        }

        @NotNull
        public final Headers build(@NotNull l builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            x xVar = new x(0, 1, null);
            builder.invoke(xVar);
            return xVar.build();
        }

        @NotNull
        public final Headers getEmpty() {
            return f69369b;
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
