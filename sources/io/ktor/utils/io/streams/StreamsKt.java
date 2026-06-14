package io.ktor.utils.io.streams;

import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.SinkByteWriteChannelKt;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.CoreKt;
import kotlinx.io.JvmCoreKt;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import kotlinx.io.Source;
import kotlinx.io.SourcesJvmKt;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class StreamsKt {
    @NotNull
    public static final ByteWriteChannel asByteWriteChannel(@NotNull OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        return SinkByteWriteChannelKt.asByteWriteChannel(JvmCoreKt.asSink(outputStream));
    }

    @NotNull
    public static final Source asInput(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return CoreKt.buffered(JvmCoreKt.asSource(inputStream));
    }

    @NotNull
    public static final InputStream inputStream(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return SourcesJvmKt.asInputStream(source);
    }

    @NotNull
    public static final Source readPacketAtLeast(@NotNull InputStream inputStream, int i10) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Buffer buffer = new Buffer();
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        Segment segmentWritableSegment = buffer.writableSegment(i10);
        byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
        int limit = segmentWritableSegment.getLimit();
        int i11 = inputStream.read(bArrDataAsByteArray, limit, bArrDataAsByteArray.length - limit);
        int i12 = i11 >= 0 ? i11 : 0;
        if (i12 == i10) {
            segmentWritableSegment.writeBackData(bArrDataAsByteArray, i12);
            segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i12);
            buffer.setSizeMut(buffer.getSizeMut() + ((long) i12));
        } else {
            if (i12 < 0 || i12 > segmentWritableSegment.getRemainingCapacity()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + i12 + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
            }
            if (i12 != 0) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, i12);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + i12);
                buffer.setSizeMut(buffer.getSizeMut() + ((long) i12));
            } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                buffer.recycleTail();
            }
        }
        return buffer;
    }

    public static /* synthetic */ Source readPacketAtLeast$default(InputStream inputStream, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        return readPacketAtLeast(inputStream, i10);
    }

    public static final void writePacket(@NotNull OutputStream outputStream, @NotNull Source packet) {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        Intrinsics.checkNotNullParameter(packet, "packet");
        packet.transferTo(JvmCoreKt.asSink(outputStream));
    }

    public static final void writePacket(@NotNull OutputStream outputStream, @NotNull l block) {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Buffer buffer = new Buffer();
        block.invoke(buffer);
        writePacket(outputStream, buffer);
    }
}
