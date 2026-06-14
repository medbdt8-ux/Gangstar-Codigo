package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface d extends x, WritableByteChannel {
    @NotNull
    Buffer buffer();

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    /* synthetic */ void close() throws IOException;

    @NotNull
    d emit() throws IOException;

    @NotNull
    d emitCompleteSegments() throws IOException;

    @Override // okio.x, java.io.Flushable
    void flush() throws IOException;

    @NotNull
    Buffer getBuffer();

    @NotNull
    OutputStream outputStream();

    @Override // okio.x
    @NotNull
    /* synthetic */ a0 timeout();

    @NotNull
    d write(@NotNull ByteString byteString) throws IOException;

    @NotNull
    d write(@NotNull ByteString byteString, int i10, int i11) throws IOException;

    @NotNull
    d write(@NotNull z zVar, long j10) throws IOException;

    @NotNull
    d write(@NotNull byte[] bArr) throws IOException;

    @NotNull
    d write(@NotNull byte[] bArr, int i10, int i11) throws IOException;

    @Override // okio.x
    /* synthetic */ void write(@NotNull Buffer buffer, long j10) throws IOException;

    long writeAll(@NotNull z zVar) throws IOException;

    @NotNull
    d writeByte(int i10) throws IOException;

    @NotNull
    d writeDecimalLong(long j10) throws IOException;

    @NotNull
    d writeHexadecimalUnsignedLong(long j10) throws IOException;

    @NotNull
    d writeInt(int i10) throws IOException;

    @NotNull
    d writeIntLe(int i10) throws IOException;

    @NotNull
    d writeLong(long j10) throws IOException;

    @NotNull
    d writeLongLe(long j10) throws IOException;

    @NotNull
    d writeShort(int i10) throws IOException;

    @NotNull
    d writeShortLe(int i10) throws IOException;

    @NotNull
    d writeString(@NotNull String str, int i10, int i11, @NotNull Charset charset) throws IOException;

    @NotNull
    d writeString(@NotNull String str, @NotNull Charset charset) throws IOException;

    @NotNull
    d writeUtf8(@NotNull String str) throws IOException;

    @NotNull
    d writeUtf8(@NotNull String str, int i10, int i11) throws IOException;

    @NotNull
    d writeUtf8CodePoint(int i10) throws IOException;
}
