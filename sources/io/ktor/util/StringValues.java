package io.ktor.util;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface StringValues {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f69841c = Companion.f69842a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f69842a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final StringValues f69843b = new h0(false, null, 3, 0 == true ? 1 : 0);

        private Companion() {
        }

        public static /* synthetic */ StringValues build$default(Companion companion, boolean z10, oc.l builder, int i10, Object obj) {
            int i11 = i10 & 1;
            int i12 = 0;
            if (i11 != 0) {
                z10 = false;
            }
            Intrinsics.checkNotNullParameter(builder, "builder");
            g0 g0Var = new g0(z10, i12, 2, null);
            builder.invoke(g0Var);
            return g0Var.build();
        }

        @NotNull
        public final StringValues build(boolean z10, @NotNull oc.l builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            g0 g0Var = new g0(z10, 0, 2, null);
            builder.invoke(g0Var);
            return g0Var.build();
        }

        @NotNull
        public final StringValues getEmpty() {
            return f69843b;
        }
    }

    public static final class DefaultImpls {
        public static boolean contains(@NotNull StringValues stringValues, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return stringValues.getAll(name) != null;
        }

        public static void forEach(@NotNull StringValues stringValues, @NotNull oc.p body) {
            Intrinsics.checkNotNullParameter(body, "body");
            Iterator<T> it = stringValues.entries().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                body.invoke((String) entry.getKey(), (List) entry.getValue());
            }
        }

        @Nullable
        public static String get(@NotNull StringValues stringValues, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            List<String> all = stringValues.getAll(name);
            if (all != null) {
                return (String) kotlin.collections.b0.firstOrNull((List) all);
            }
            return null;
        }

        public static boolean contains(@NotNull StringValues stringValues, @NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            List<String> all = stringValues.getAll(name);
            if (all != null) {
                return all.contains(value);
            }
            return false;
        }
    }

    boolean contains(@NotNull String str);

    boolean contains(@NotNull String str, @NotNull String str2);

    @NotNull
    Set<Map.Entry<String, List<String>>> entries();

    void forEach(@NotNull oc.p pVar);

    @Nullable
    String get(@NotNull String str);

    @Nullable
    List<String> getAll(@NotNull String str);

    boolean getCaseInsensitiveName();

    boolean isEmpty();

    @NotNull
    Set<String> names();
}
