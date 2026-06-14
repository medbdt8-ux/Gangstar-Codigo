package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class RealBufferedSink implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f81111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Buffer f81112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f81113c;

    public RealBufferedSink(@NotNull x sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f81111a = sink;
        this.f81112b = new Buffer();
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    @Override // okio.d
    @NotNull
    public Buffer buffer() {
        return this.f81112b;
    }

    @Override // okio.d, okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f81113c) {
            return;
        }
        try {
            if (this.f81112b.size() > 0) {
                x xVar = this.f81111a;
                Buffer buffer = this.f81112b;
                xVar.write(buffer, buffer.size());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f81111a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f81113c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.d
    @NotNull
    public d emit() throws IOException {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        long size = this.f81112b.size();
        if (size > 0) {
            this.f81111a.write(this.f81112b, size);
        }
        return this;
    }

    @Override // okio.d
    @NotNull
    public d emitCompleteSegments() throws IOException {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        long jCompleteSegmentByteCount = this.f81112b.completeSegmentByteCount();
        if (jCompleteSegmentByteCount > 0) {
            this.f81111a.write(this.f81112b, jCompleteSegmentByteCount);
        }
        return this;
    }

    @Override // okio.d, okio.x, java.io.Flushable
    public void flush() throws IOException {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        if (this.f81112b.size() > 0) {
            x xVar = this.f81111a;
            Buffer buffer = this.f81112b;
            xVar.write(buffer, buffer.size());
        }
        this.f81111a.flush();
    }

    @Override // okio.d
    @NotNull
    public Buffer getBuffer() {
        return this.f81112b;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f81113c;
    }

    @Override // okio.d
    @NotNull
    public OutputStream outputStream() {
        return new a();
    }

    @Override // okio.d, okio.x
    @NotNull
    public a0 timeout() {
        return this.f81111a.timeout();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.f81111a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f81112b.write(source);
        emitCompleteSegments();
        return iWrite;
    }

    @Override // okio.d
    public long writeAll(@NotNull z source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this.f81112b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
            emitCompleteSegments();
        }
    }

    @Override // okio.d
    @NotNull
    public d writeByte(int i10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeByte(i10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeDecimalLong(long j10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeDecimalLong(j10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeHexadecimalUnsignedLong(long j10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeHexadecimalUnsignedLong(j10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeInt(int i10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeInt(i10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeIntLe(int i10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeIntLe(i10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeLong(long j10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeLong(j10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeLongLe(long j10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeLongLe(j10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeShort(int i10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeShort(i10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeShortLe(int i10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeShortLe(i10);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeString(@NotNull String string, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeString(string, charset);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeUtf8(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeUtf8(string);
        return emitCompleteSegments();
    }

    @Override // okio.d
    @NotNull
    public d writeUtf8CodePoint(int i10) {
        if (this.f81113c) {
            throw new IllegalStateException("closed");
        }
        this.f81112b.writeUtf8CodePoint(i10);
        return emitCompleteSegments();
    }

    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            RealBufferedSink.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            RealBufferedSink realBufferedSink = RealBufferedSink.this;
            if (realBufferedSink.f81113c) {
                return;
            }
            realBufferedSink.flush();
        }

        @NotNull
        public String toString() {
            return RealBufferedSink.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            RealBufferedSink realBufferedSink = RealBufferedSink.this;
            if (realBufferedSink.f81113c) {
                throw new IOException("closed");
            }
            realBufferedSink.f81112b.writeByte((int) ((byte) i10));
            RealBufferedSink.this.emitCompleteSegments();
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] data, int i10, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            RealBufferedSink realBufferedSink = RealBufferedSink.this;
            if (!realBufferedSink.f81113c) {
                realBufferedSink.f81112b.write(data, i10, i11);
                RealBufferedSink.this.emitCompleteSegments();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.d, okio.x
    public void write(@NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f81113c) {
            this.f81112b.write(source, j10);
            emitCompleteSegments();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    @NotNull
    public d writeString(@NotNull String string, int i10, int i11, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (!this.f81113c) {
            this.f81112b.writeString(string, i10, i11, charset);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    @NotNull
    public d writeUtf8(@NotNull String string, int i10, int i11) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (!this.f81113c) {
            this.f81112b.writeUtf8(string, i10, i11);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    @NotNull
    public d write(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (!this.f81113c) {
            this.f81112b.write(byteString);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    @NotNull
    public d write(@NotNull ByteString byteString, int i10, int i11) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (!this.f81113c) {
            this.f81112b.write(byteString, i10, i11);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    @NotNull
    public d write(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f81113c) {
            this.f81112b.write(source);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    @NotNull
    public d write(@NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f81113c) {
            this.f81112b.write(source, i10, i11);
            return emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.d
    @NotNull
    public d write(@NotNull z source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        while (j10 > 0) {
            long j11 = source.read(this.f81112b, j10);
            if (j11 != -1) {
                j10 -= j11;
                emitCompleteSegments();
            } else {
                throw new EOFException();
            }
        }
        return this;
    }
}
