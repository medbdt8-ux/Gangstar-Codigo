package io.ktor.utils.io.core;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BytePacketBuilderKt {
    @NotNull
    public static final Sink BytePacketBuilder() {
        return new Buffer();
    }

    public static /* synthetic */ void BytePacketBuilder$annotations() {
    }

    public static final void append(@NotNull Sink sink, @NotNull CharSequence value, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        StringsKt.writeText$default(sink, value, i10, i11, (Charset) null, 8, (Object) null);
    }

    public static /* synthetic */ void append$default(Sink sink, CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = charSequence.length();
        }
        append(sink, charSequence, i10, i11);
    }

    @NotNull
    public static final Source build(@NotNull Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        return sink.getBuffer();
    }

    public static final int getSize(@NotNull Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        return (int) sink.getBuffer().getSize();
    }

    public static /* synthetic */ void getSize$annotations(Sink sink) {
    }

    public static final void writeFully(@NotNull Sink sink, @NotNull byte[] buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        sink.write(buffer, i10, i11 + i10);
    }

    public static /* synthetic */ void writeFully$default(Sink sink, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length - i10;
        }
        writeFully(sink, bArr, i10, i11);
    }

    public static final void writePacket(@NotNull Sink sink, @NotNull Source packet) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(packet, "packet");
        sink.transferFrom(packet);
    }
}
