package io.ktor.util;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface Attributes {

    public static final class DefaultImpls {
        @NotNull
        public static <T> T get(@NotNull Attributes attributes, @NotNull AttributeKey<T> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            T t10 = (T) attributes.getOrNull(key);
            if (t10 != null) {
                return t10;
            }
            throw new IllegalStateException("No instance for key " + key);
        }

        public static <T> void set(@NotNull Attributes attributes, @NotNull AttributeKey<T> key, @NotNull T value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            attributes.put(key, value);
        }

        @NotNull
        public static <T> T take(@NotNull Attributes attributes, @NotNull AttributeKey<T> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            T t10 = (T) attributes.get(key);
            attributes.remove(key);
            return t10;
        }

        @Nullable
        public static <T> T takeOrNull(@NotNull Attributes attributes, @NotNull AttributeKey<T> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            T t10 = (T) attributes.getOrNull(key);
            attributes.remove(key);
            return t10;
        }
    }

    @NotNull
    <T> T computeIfAbsent(@NotNull AttributeKey<T> attributeKey, @NotNull oc.a aVar);

    boolean contains(@NotNull AttributeKey<?> attributeKey);

    @NotNull
    <T> T get(@NotNull AttributeKey<T> attributeKey);

    @NotNull
    List<AttributeKey<?>> getAllKeys();

    @Nullable
    <T> T getOrNull(@NotNull AttributeKey<T> attributeKey);

    <T> void put(@NotNull AttributeKey<T> attributeKey, @NotNull T t10);

    <T> void remove(@NotNull AttributeKey<T> attributeKey);

    <T> void set(@NotNull AttributeKey<T> attributeKey, @NotNull T t10);

    @NotNull
    <T> T take(@NotNull AttributeKey<T> attributeKey);

    @Nullable
    <T> T takeOrNull(@NotNull AttributeKey<T> attributeKey);
}
