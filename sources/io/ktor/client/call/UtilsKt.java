package io.ktor.client.call;

import io.ktor.http.HttpMethod;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UtilsKt {
    public static final void checkContentLength(@Nullable Long l10, long j10, @NotNull HttpMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (l10 == null || l10.longValue() < 0 || Intrinsics.areEqual(method, HttpMethod.f69424b.getHead()) || l10.longValue() == j10) {
            return;
        }
        throw new IllegalStateException(("Content-Length mismatch: expected " + l10 + " bytes, but received " + j10 + " bytes").toString());
    }
}
