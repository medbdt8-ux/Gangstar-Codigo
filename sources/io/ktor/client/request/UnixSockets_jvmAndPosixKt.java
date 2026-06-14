package io.ktor.client.request;

import kotlin.jvm.internal.Intrinsics;
import la.a0;
import la.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UnixSockets_jvmAndPosixKt {
    public static final void unixSocket(@NotNull a aVar, @NotNull String path) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        aVar.setCapability(a0.f79755a, new b0(path));
    }
}
