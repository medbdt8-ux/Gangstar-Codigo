package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SinkByteWriteChannelKt {
    @NotNull
    public static final ByteWriteChannel asByteWriteChannel(@NotNull yc.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return new SinkByteWriteChannel(cVar);
    }
}
