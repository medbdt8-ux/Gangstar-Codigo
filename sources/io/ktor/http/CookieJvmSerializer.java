package io.ktor.http;

import io.ktor.utils.io.JvmSerializer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CookieJvmSerializer implements JvmSerializer<Cookie> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CookieJvmSerializer f69335a = new CookieJvmSerializer();

    private CookieJvmSerializer() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.ktor.utils.io.JvmSerializer
    @NotNull
    public Cookie jvmDeserialize(@NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return CookieKt.parseServerSetCookieHeader(j.decodeToString(value));
    }

    @Override // io.ktor.utils.io.JvmSerializer
    @NotNull
    public byte[] jvmSerialize(@NotNull Cookie value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return j.encodeToByteArray(CookieKt.renderSetCookieHeader(value));
    }
}
