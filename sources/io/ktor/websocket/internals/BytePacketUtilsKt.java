package io.ktor.websocket.internals;

import io.ktor.utils.io.core.ByteReadPacketKt;
import java.io.EOFException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BytePacketUtilsKt {
    public static final boolean endsWith(@NotNull Source source, @NotNull byte[] data) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Buffer bufferCopy = source.getBuffer().copy();
        ByteReadPacketKt.discard(bufferCopy, ByteReadPacketKt.getRemaining(bufferCopy) - ((long) data.length));
        return Arrays.equals(SourcesKt.readByteArray(bufferCopy), data);
    }
}
