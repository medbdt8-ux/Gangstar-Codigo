package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class JvmSerializable_jvmKt {
    public static /* synthetic */ void JvmSerializable$annotations() {
    }

    @NotNull
    public static final <T> Object JvmSerializerReplacement(@NotNull JvmSerializer<T> serializer, @NotNull T value) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(value, "value");
        return new DefaultJvmSerializerReplacement(serializer, value);
    }
}
