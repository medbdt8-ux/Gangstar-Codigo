package io.ktor.util.collections;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sa.f;

/* JADX INFO: loaded from: classes10.dex */
public interface StringMapDelegate extends f {

    public static final class DefaultImpls {
        @Nullable
        public static String get(@NotNull StringMapDelegate stringMapDelegate, @NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (String) stringMapDelegate.getMap().get(key);
        }

        @Nullable
        public static String remove(@NotNull StringMapDelegate stringMapDelegate, @NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (String) stringMapDelegate.getMap().remove(key);
        }

        public static void set(@NotNull StringMapDelegate stringMapDelegate, @NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            stringMapDelegate.getMap().put(key, value);
        }
    }

    Map getMap();
}
