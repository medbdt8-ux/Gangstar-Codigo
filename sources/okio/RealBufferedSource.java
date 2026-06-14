package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RealBufferedSource implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f81115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Buffer f81116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f81117c;

    public RealBufferedSource(@NotNull z source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f81115a = source;
        this.f81116b = new Buffer();
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    @Override // okio.e, okio.d
    @NotNull
    public Buffer buffer() {
        return this.f81116b;
    }

    @Override // okio.e, okio.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f81117c) {
            return;
        }
        this.f81117c = true;
        this.f81115a.close();
        this.f81116b.clear();
    }

    @Override // okio.e
    public boolean exhausted() {
        if (this.f81117c) {
            throw new IllegalStateException("closed");
        }
        return this.f81116b.exhausted() && this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // okio.e, okio.d
    @NotNull
    public Buffer getBuffer() {
        return this.f81116b;
    }

    @Override // okio.e
    public long indexOf(byte b10) {
        return indexOf(b10, 0L, Long.MAX_VALUE);
    }

    @Override // okio.e
    public long indexOfElement(@NotNull ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return indexOfElement(targetBytes, 0L);
    }

    @Override // okio.e
    @NotNull
    public InputStream inputStream() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f81117c;
    }

    @Override // okio.e
    @NotNull
    public e peek() {
        return Okio.buffer(new v(this));
    }

    @Override // okio.e
    public boolean rangeEquals(long j10, @NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return rangeEquals(j10, bytes, 0, bytes.size());
    }

    @Override // okio.e
    public int read(@NotNull byte[] sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return read(sink, 0, sink.length);
    }

    @Override // okio.e
    public long readAll(@NotNull x sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = 0;
        while (this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long jCompleteSegmentByteCount = this.f81116b.completeSegmentByteCount();
            if (jCompleteSegmentByteCount > 0) {
                j10 += jCompleteSegmentByteCount;
                sink.write(this.f81116b, jCompleteSegmentByteCount);
            }
        }
        if (this.f81116b.size() <= 0) {
            return j10;
        }
        long size = j10 + this.f81116b.size();
        Buffer buffer = this.f81116b;
        sink.write(buffer, buffer.size());
        return size;
    }

    @Override // okio.e
    public byte readByte() throws EOFException {
        require(1L);
        return this.f81116b.readByte();
    }

    @Override // okio.e
    @NotNull
    public byte[] readByteArray() throws IOException {
        this.f81116b.writeAll(this.f81115a);
        return this.f81116b.readByteArray();
    }

    @Override // okio.e
    @NotNull
    public ByteString readByteString() throws IOException {
        this.f81116b.writeAll(this.f81115a);
        return this.f81116b.readByteString();
    }

    @Override // okio.e
    public long readDecimalLong() throws EOFException {
        byte b10;
        require(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!request(j11)) {
                break;
            }
            b10 = this.f81116b.getByte(j10);
            if ((b10 < 48 || b10 > 57) && !(j10 == 0 && b10 == 45)) {
                break;
            }
            j10 = j11;
        }
        if (j10 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected a digit or '-' but was 0x");
            String string = Integer.toString(b10, kotlin.text.b.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
            throw new NumberFormatException(sb2.toString());
        }
        return this.f81116b.readDecimalLong();
    }

    @Override // okio.e
    public void readFully(@NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            require(sink.length);
            this.f81116b.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f81116b.size() > 0) {
                Buffer buffer = this.f81116b;
                int i11 = buffer.read(sink, i10, (int) buffer.size());
                if (i11 == -1) {
                    throw new AssertionError();
                }
                i10 += i11;
            }
            throw e10;
        }
    }

    @Override // okio.e
    public long readHexadecimalUnsignedLong() throws EOFException {
        byte b10;
        require(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!request(i11)) {
                break;
            }
            b10 = this.f81116b.getByte(i10);
            if ((b10 < 48 || b10 > 57) && ((b10 < 97 || b10 > 102) && (b10 < 65 || b10 > 70))) {
                break;
            }
            i10 = i11;
        }
        if (i10 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(b10, kotlin.text.b.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
            throw new NumberFormatException(sb2.toString());
        }
        return this.f81116b.readHexadecimalUnsignedLong();
    }

    @Override // okio.e
    public int readInt() throws EOFException {
        require(4L);
        return this.f81116b.readInt();
    }

    @Override // okio.e
    public int readIntLe() throws EOFException {
        require(4L);
        return this.f81116b.readIntLe();
    }

    @Override // okio.e
    public long readLong() throws EOFException {
        require(8L);
        return this.f81116b.readLong();
    }

    @Override // okio.e
    public long readLongLe() throws EOFException {
        require(8L);
        return this.f81116b.readLongLe();
    }

    @Override // okio.e
    public short readShort() throws EOFException {
        require(2L);
        return this.f81116b.readShort();
    }

    @Override // okio.e
    public short readShortLe() throws EOFException {
        require(2L);
        return this.f81116b.readShortLe();
    }

    @Override // okio.e
    @NotNull
    public String readString(long j10, @NotNull Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        require(j10);
        return this.f81116b.readString(j10, charset);
    }

    @Override // okio.e
    @NotNull
    public String readUtf8() throws IOException {
        this.f81116b.writeAll(this.f81115a);
        return this.f81116b.readUtf8();
    }

    @Override // okio.e
    public int readUtf8CodePoint() throws EOFException {
        require(1L);
        byte b10 = this.f81116b.getByte(0L);
        if ((b10 & 224) == 192) {
            require(2L);
        } else if ((b10 & 240) == 224) {
            require(3L);
        } else if ((b10 & 248) == 240) {
            require(4L);
        }
        return this.f81116b.readUtf8CodePoint();
    }

    @Override // okio.e
    @Nullable
    public String readUtf8Line() {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this.f81116b, jIndexOf);
        }
        if (this.f81116b.size() != 0) {
            return readUtf8(this.f81116b.size());
        }
        return null;
    }

    @Override // okio.e
    @NotNull
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.e
    public boolean request(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f81117c) {
            throw new IllegalStateException("closed");
        }
        while (this.f81116b.size() < j10) {
            if (this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.e
    public void require(long j10) throws EOFException {
        if (!request(j10)) {
            throw new EOFException();
        }
    }

    @Override // okio.e
    public int select(@NotNull Options options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        if (this.f81117c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            int iSelectPrefix = okio.internal.Buffer.selectPrefix(this.f81116b, options, true);
            if (iSelectPrefix != -2) {
                if (iSelectPrefix != -1) {
                    this.f81116b.skip(options.getByteStrings$okio()[iSelectPrefix].size());
                    return iSelectPrefix;
                }
            } else if (this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // okio.e
    public void skip(long j10) throws EOFException {
        if (this.f81117c) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            if (this.f81116b.size() == 0 && this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, this.f81116b.size());
            this.f81116b.skip(jMin);
            j10 -= jMin;
        }
    }

    @Override // okio.e, okio.z
    @NotNull
    public a0 timeout() {
        return this.f81115a.timeout();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.f81115a + ')';
    }

    @Override // okio.e
    public long indexOf(byte b10, long j10) {
        return indexOf(b10, j10, Long.MAX_VALUE);
    }

    @Override // okio.e
    public long indexOfElement(@NotNull ByteString targetBytes, long j10) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        if (this.f81117c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jIndexOfElement = this.f81116b.indexOfElement(targetBytes, j10);
            if (jIndexOfElement != -1) {
                return jIndexOfElement;
            }
            long size = this.f81116b.size();
            if (this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, size);
        }
    }

    @Override // okio.e, okio.z
    public long read(@NotNull Buffer sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f81117c) {
            throw new IllegalStateException("closed");
        }
        if (this.f81116b.size() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
        }
        return this.f81116b.read(sink, Math.min(j10, this.f81116b.size()));
    }

    @Override // okio.e
    @NotNull
    public String readUtf8LineStrict(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jIndexOf = indexOf((byte) 10, 0L, j11);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this.f81116b, jIndexOf);
        }
        if (j11 < Long.MAX_VALUE && request(j11) && this.f81116b.getByte(j11 - 1) == 13 && request(1 + j11) && this.f81116b.getByte(j11) == 10) {
            return okio.internal.Buffer.readUtf8Line(this.f81116b, j11);
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = this.f81116b;
        buffer2.copyTo(buffer, 0L, Math.min(32, buffer2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f81116b.size(), j10) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // okio.e
    public long indexOf(@NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return indexOf(bytes, 0L);
    }

    @Override // okio.e
    public boolean rangeEquals(long j10, @NotNull ByteString bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (!this.f81117c) {
            if (j10 < 0 || i10 < 0 || i11 < 0 || bytes.size() - i10 < i11) {
                return false;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                long j11 = ((long) i12) + j10;
                if (!request(1 + j11) || this.f81116b.getByte(j11) != bytes.getByte(i10 + i12)) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.e
    public long indexOf(byte b10, long j10, long j11) {
        if (this.f81117c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        while (j10 < j11) {
            long jIndexOf = this.f81116b.indexOf(b10, j10, j11);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            long size = this.f81116b.size();
            if (size >= j11 || this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, size);
        }
        return -1L;
    }

    @Override // okio.e
    @NotNull
    public String readString(@NotNull Charset charset) throws IOException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.f81116b.writeAll(this.f81115a);
        return this.f81116b.readString(charset);
    }

    @Override // okio.e
    @NotNull
    public byte[] readByteArray(long j10) throws EOFException {
        require(j10);
        return this.f81116b.readByteArray(j10);
    }

    @Override // okio.e
    @NotNull
    public ByteString readByteString(long j10) throws EOFException {
        require(j10);
        return this.f81116b.readByteString(j10);
    }

    @Override // okio.e
    @NotNull
    public String readUtf8(long j10) throws EOFException {
        require(j10);
        return this.f81116b.readUtf8(j10);
    }

    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            RealBufferedSource realBufferedSource = RealBufferedSource.this;
            if (realBufferedSource.f81117c) {
                throw new IOException("closed");
            }
            return (int) Math.min(realBufferedSource.f81116b.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            RealBufferedSource.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            RealBufferedSource realBufferedSource = RealBufferedSource.this;
            if (realBufferedSource.f81117c) {
                throw new IOException("closed");
            }
            if (realBufferedSource.f81116b.size() == 0) {
                RealBufferedSource realBufferedSource2 = RealBufferedSource.this;
                if (realBufferedSource2.f81115a.read(realBufferedSource2.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
            }
            return RealBufferedSource.this.f81116b.readByte() & 255;
        }

        @NotNull
        public String toString() {
            return RealBufferedSource.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] data, int i10, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!RealBufferedSource.this.f81117c) {
                SegmentedByteString.checkOffsetAndCount(data.length, i10, i11);
                if (RealBufferedSource.this.f81116b.size() == 0) {
                    RealBufferedSource realBufferedSource = RealBufferedSource.this;
                    if (realBufferedSource.f81115a.read(realBufferedSource.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                }
                return RealBufferedSource.this.f81116b.read(data, i10, i11);
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.e
    public void readFully(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            require(j10);
            this.f81116b.readFully(sink, j10);
        } catch (EOFException e10) {
            sink.writeAll(this.f81116b);
            throw e10;
        }
    }

    @Override // okio.e
    @Nullable
    public <T> T select(@NotNull TypedOptions<T> options) throws IOException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelect = select(options.getOptions$okio());
        if (iSelect == -1) {
            return null;
        }
        return options.get(iSelect);
    }

    @Override // okio.e
    public int read(@NotNull byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = i11;
        SegmentedByteString.checkOffsetAndCount(sink.length, i10, j10);
        if (this.f81116b.size() == 0) {
            if (i11 == 0) {
                return 0;
            }
            if (this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
        }
        return this.f81116b.read(sink, i10, (int) Math.min(j10, this.f81116b.size()));
    }

    @Override // okio.e
    public long indexOf(@NotNull ByteString bytes, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.f81117c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jIndexOf = this.f81116b.indexOf(bytes, j10);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            long size = this.f81116b.size();
            if (this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, (size - ((long) bytes.size())) + 1);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.f81116b.size() == 0 && this.f81115a.read(this.f81116b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.f81116b.read(sink);
    }
}
