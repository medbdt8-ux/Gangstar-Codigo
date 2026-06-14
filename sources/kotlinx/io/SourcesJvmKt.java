package kotlinx.io;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlinx.io.SourcesJvmKt;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SourcesJvmKt {

    public static final class a implements ReadableByteChannel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Source f79188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ oc.a f79189b;

        a(Source source, oc.a aVar) {
            this.f79188a = source;
            this.f79189b = aVar;
        }

        @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f79188a.close();
        }

        @Override // java.nio.channels.Channel
        public boolean isOpen() {
            return !((Boolean) this.f79189b.invoke()).booleanValue();
        }

        @Override // java.nio.channels.ReadableByteChannel
        public int read(ByteBuffer sink) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return SourcesJvmKt.readAtMostTo(this.f79188a, sink);
        }
    }

    @NotNull
    public static final ReadableByteChannel asByteChannel(@NotNull final Source source) {
        oc.a aVar;
        Intrinsics.checkNotNullParameter(source, "<this>");
        if (source instanceof RealSource) {
            aVar = new MutablePropertyReference0Impl(source) { // from class: kotlinx.io.SourcesJvmKt$asByteChannel$isClosed$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Boolean.valueOf(((RealSource) this.receiver).f79163b);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((RealSource) this.receiver).f79163b = ((Boolean) obj).booleanValue();
                }
            };
        } else {
            if (!(source instanceof Buffer)) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = new oc.a() { // from class: yc.j
                @Override // oc.a
                public final Object invoke() {
                    return Boolean.valueOf(SourcesJvmKt.c());
                }
            };
        }
        return new a(source, aVar);
    }

    @NotNull
    public static final InputStream asInputStream(@NotNull final Source source) {
        oc.a aVar;
        Intrinsics.checkNotNullParameter(source, "<this>");
        if (source instanceof RealSource) {
            aVar = new MutablePropertyReference0Impl(source) { // from class: kotlinx.io.SourcesJvmKt$asInputStream$isClosed$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Boolean.valueOf(((RealSource) this.receiver).f79163b);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((RealSource) this.receiver).f79163b = ((Boolean) obj).booleanValue();
                }
            };
        } else {
            if (!(source instanceof Buffer)) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = new oc.a() { // from class: yc.i
                @Override // oc.a
                public final Object invoke() {
                    return Boolean.valueOf(SourcesJvmKt.d());
                }
            };
        }
        return new b(aVar, source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d() {
        return false;
    }

    private static final String e(Buffer buffer, long j10, Charset charset) throws EOFException {
        String str;
        int i10;
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") is not within the range [0..2147483647)").toString());
        }
        if (buffer.getSize() < j10) {
            throw new EOFException("Buffer contains less bytes then required (byteCount: " + j10 + ", size: " + buffer.getSize() + ')');
        }
        if (j10 == 0) {
            return "";
        }
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.f79207a;
        if (buffer.exhausted()) {
            throw new IllegalArgumentException("Buffer is empty");
        }
        Segment head = buffer.getHead();
        Intrinsics.checkNotNull(head);
        byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
        int pos = head.getPos();
        if (head.getLimit() - pos >= j10) {
            i10 = (int) j10;
            str = new String(bArrDataAsByteArray, pos, i10, charset);
        } else {
            str = null;
            i10 = 0;
        }
        if (i10 != 0) {
            if (i10 < 0) {
                throw new IllegalStateException("Returned negative read bytes count");
            }
            if (i10 > head.getSize()) {
                throw new IllegalStateException("Returned too many bytes");
            }
            buffer.skip(i10);
        }
        return str == null ? new String(SourcesKt.readByteArray(buffer, (int) j10), charset) : str;
    }

    public static final int readAtMostTo(@NotNull Source source, @NotNull ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (source.getBuffer().getSize() == 0) {
            source.request(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (source.getBuffer().getSize() == 0) {
                return -1;
            }
        }
        return BuffersJvmKt.readAtMostTo(source.getBuffer(), sink);
    }

    @NotNull
    public static final String readString(@NotNull Source source, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        for (long j10 = 1; source.request(j10); j10 *= (long) 2) {
        }
        return e(source.getBuffer(), source.getBuffer().getSize(), charset);
    }

    @NotNull
    public static final String readString(@NotNull Source source, long j10, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(charset, "charset");
        source.require(j10);
        return e(source.getBuffer(), j10, charset);
    }

    public static final class b extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.a f79190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Source f79191b;

        b(oc.a aVar, Source source) {
            this.f79190a = aVar;
            this.f79191b = source;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            if (((Boolean) this.f79190a.invoke()).booleanValue()) {
                throw new IOException("Underlying source is closed.");
            }
            return (int) Math.min(this.f79191b.getBuffer().getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f79191b.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (((Boolean) this.f79190a.invoke()).booleanValue()) {
                throw new IOException("Underlying source is closed.");
            }
            if (this.f79191b.exhausted()) {
                return -1;
            }
            return this.f79191b.readByte() & 255;
        }

        public String toString() {
            return this.f79191b + ".asInputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i10, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!((Boolean) this.f79190a.invoke()).booleanValue()) {
                _UtilKt.checkOffsetAndCount(data.length, i10, i11);
                return this.f79191b.readAtMostTo(data, i10, i11 + i10);
            }
            throw new IOException("Underlying source is closed.");
        }
    }
}
