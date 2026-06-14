package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.Utf8Kt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DeprecationKt {
    @NotNull
    public static final String readText(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return Utf8Kt.readString(source);
    }

    public static final void release(@NotNull Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        sink.close();
    }
}
