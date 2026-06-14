package io.ktor.http;

import io.ktor.utils.io.JvmSerializer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UrlJvmSerializer implements JvmSerializer<Url> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UrlJvmSerializer f69497a = new UrlJvmSerializer();

    private UrlJvmSerializer() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.ktor.utils.io.JvmSerializer
    @NotNull
    public Url jvmDeserialize(@NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return URLUtilsKt.Url(j.decodeToString(value));
    }

    @Override // io.ktor.utils.io.JvmSerializer
    @NotNull
    public byte[] jvmSerialize(@NotNull Url value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return j.encodeToByteArray(value.toString());
    }
}
