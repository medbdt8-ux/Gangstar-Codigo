package io.ktor.utils.io;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface JvmSerializer<T> extends Serializable {
    T jvmDeserialize(@NotNull byte[] bArr);

    @NotNull
    byte[] jvmSerialize(T t10);
}
