package io.ktor.util;

import io.ktor.utils.io.core.internal.ChunkBufferJvmKt;
import io.ktor.utils.io.core.internal.ChunkBufferKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.io.Buffer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BufferViewJvmKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(Ref$IntRef ref$IntRef, ReadableByteChannel readableByteChannel, ByteBuffer bb2) {
        Intrinsics.checkNotNullParameter(bb2, "bb");
        ref$IntRef.element = readableByteChannel.read(bb2);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(Ref$IntRef ref$IntRef, WritableByteChannel writableByteChannel, ByteBuffer bb2) {
        Intrinsics.checkNotNullParameter(bb2, "bb");
        ref$IntRef.element = writableByteChannel.write(bb2);
        return kotlin.m.f77947a;
    }

    public static final int read(@NotNull final ReadableByteChannel readableByteChannel, @NotNull Buffer buffer) {
        Intrinsics.checkNotNullParameter(readableByteChannel, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (ChunkBufferKt.getWriteRemaining(buffer) == 0) {
            return 0;
        }
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ChunkBufferJvmKt.writeDirect(buffer, 1, new oc.l() { // from class: io.ktor.util.c
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BufferViewJvmKt.c(ref$IntRef, readableByteChannel, (ByteBuffer) obj);
            }
        });
        return ref$IntRef.element;
    }

    public static final int write(@NotNull final WritableByteChannel writableByteChannel, @NotNull Buffer buffer) throws EOFException {
        Intrinsics.checkNotNullParameter(writableByteChannel, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ChunkBufferJvmKt.readDirect(buffer, new oc.l() { // from class: io.ktor.util.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BufferViewJvmKt.d(ref$IntRef, writableByteChannel, (ByteBuffer) obj);
            }
        });
        return ref$IntRef.element;
    }
}
