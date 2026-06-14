package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface SerializerCache<T> {

    public static final class DefaultImpls {
        @Deprecated
        public static <T> boolean isStored(@NotNull SerializerCache<T> serializerCache, @NotNull KClass<?> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return SerializerCache.super.isStored(key);
        }
    }

    @Nullable
    KSerializer get(@NotNull KClass<Object> kClass);

    default boolean isStored(@NotNull KClass<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return false;
    }
}
