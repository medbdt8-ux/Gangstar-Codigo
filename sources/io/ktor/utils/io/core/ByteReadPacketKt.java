package io.ktor.utils.io.core;

import io.ktor.utils.io.pool.ObjectPool;
import java.io.EOFException;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteReadPacketKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Source f70066a = new Buffer();

    @NotNull
    public static final Source ByteReadPacket(@NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        Buffer buffer = new Buffer();
        buffer.write(array, i10, i11 + i10);
        return buffer;
    }

    public static /* synthetic */ void ByteReadPacket$annotations() {
    }

    public static /* synthetic */ Source ByteReadPacket$default(byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return ByteReadPacket(bArr, i10, i11);
    }

    @NotNull
    public static final Buffer Sink(@NotNull ObjectPool pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        return new Buffer();
    }

    @NotNull
    public static final Source copy(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return source.peek();
    }

    public static final long discard(@NotNull Source source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "<this>");
        source.request(j10);
        long jMin = Math.min(j10, getRemaining(source));
        source.getBuffer().skip(jMin);
        return jMin;
    }

    public static /* synthetic */ long discard$default(Source source, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = Long.MAX_VALUE;
        }
        return discard(source, j10);
    }

    @NotNull
    public static final Source getByteReadPacketEmpty() {
        return f70066a;
    }

    public static final long getRemaining(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return source.getBuffer().getSize();
    }

    public static /* synthetic */ void getRemaining$annotations(Source source) {
    }

    public static final <T> T preview(@NotNull Source source, @NotNull l function) throws Exception {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        Source sourcePeek = source.getBuffer().peek();
        try {
            T t10 = (T) function.invoke(sourcePeek);
            AutoCloseableKt.closeFinally(sourcePeek, null);
            return t10;
        } finally {
        }
    }

    public static final int readAvailable(@NotNull Source source, @NotNull Buffer out) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        long size = source.getBuffer().getSize();
        out.transferFrom(source);
        return (int) size;
    }

    public static final void readFully(@NotNull Source source, @NotNull byte[] out, int i10, int i11) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        SourcesKt.readTo(source, out, i10, i11 + i10);
    }

    public static /* synthetic */ void readFully$default(Source source, byte[] bArr, int i10, int i11, int i12, Object obj) throws EOFException {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length - i10;
        }
        readFully(source, bArr, i10, i11);
    }

    public static final short readShortLittleEndian(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return SourcesKt.readShortLe(source.getBuffer());
    }

    public static final void release(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        source.close();
    }

    public static final void takeWhile(@NotNull Source source, @NotNull l block) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        while (!source.exhausted() && ((Boolean) block.invoke(source.getBuffer())).booleanValue()) {
        }
    }

    @NotNull
    public static final Buffer Sink() {
        return new Buffer();
    }

    public static final <T> T preview(@NotNull Sink sink, @NotNull l function) throws Exception {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        Source sourcePeek = sink.getBuffer().peek();
        try {
            T t10 = (T) function.invoke(sourcePeek);
            AutoCloseableKt.closeFinally(sourcePeek, null);
            return t10;
        } finally {
        }
    }
}
