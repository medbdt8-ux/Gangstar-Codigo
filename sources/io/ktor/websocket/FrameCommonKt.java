package io.ktor.websocket;

import io.ktor.utils.io.charsets.EncodingKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.StringsKt;
import io.ktor.websocket.Frame;
import java.nio.charset.CharsetDecoder;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FrameCommonKt {
    @NotNull
    public static final byte[] readBytes(@NotNull Frame frame) {
        Intrinsics.checkNotNullParameter(frame, "<this>");
        byte[] data = frame.getData();
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @Nullable
    public static final CloseReason readReason(@NotNull Frame.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        if (bVar.getData().length < 2) {
            return null;
        }
        Buffer buffer = new Buffer();
        BytePacketBuilderKt.writeFully$default(buffer, bVar.getData(), 0, 0, 6, null);
        return new CloseReason(buffer.readShort(), StringsKt.readText$default(buffer, null, 0, 3, null));
    }

    @NotNull
    public static final String readText(@NotNull Frame.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (!fVar.getFin()) {
            throw new IllegalArgumentException("Text could be only extracted from non-fragmented frame");
        }
        CharsetDecoder charsetDecoderNewDecoder = kotlin.text.c.f78271b.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "newDecoder(...)");
        Buffer buffer = new Buffer();
        BytePacketBuilderKt.writeFully$default(buffer, fVar.getData(), 0, 0, 6, null);
        return EncodingKt.decode$default(charsetDecoderNewDecoder, buffer, 0, 2, null);
    }
}
