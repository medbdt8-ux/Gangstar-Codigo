package kotlinx.io;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlinx.io.SinksJvmKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SinksJvmKt {

    public static final class a implements WritableByteChannel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Sink f79183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ oc.a f79184b;

        a(Sink sink, oc.a aVar) {
            this.f79183a = sink;
            this.f79184b = aVar;
        }

        @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f79183a.close();
        }

        @Override // java.nio.channels.Channel
        public boolean isOpen() {
            return !((Boolean) this.f79184b.invoke()).booleanValue();
        }

        @Override // java.nio.channels.WritableByteChannel
        public int write(ByteBuffer source) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (((Boolean) this.f79184b.invoke()).booleanValue()) {
                throw new IllegalStateException("Underlying sink is closed.");
            }
            return SinksJvmKt.write(this.f79183a, source);
        }
    }

    @NotNull
    public static final WritableByteChannel asByteChannel(@NotNull final Sink sink) {
        oc.a aVar;
        Intrinsics.checkNotNullParameter(sink, "<this>");
        if (sink instanceof RealSink) {
            aVar = new MutablePropertyReference0Impl(sink) { // from class: kotlinx.io.SinksJvmKt$asByteChannel$isClosed$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Boolean.valueOf(((RealSink) this.receiver).f79160b);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((RealSink) this.receiver).f79160b = ((Boolean) obj).booleanValue();
                }
            };
        } else {
            if (!(sink instanceof Buffer)) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = new oc.a() { // from class: yc.g
                @Override // oc.a
                public final Object invoke() {
                    return Boolean.valueOf(SinksJvmKt.c());
                }
            };
        }
        return new a(sink, aVar);
    }

    @NotNull
    public static final OutputStream asOutputStream(@NotNull final Sink sink) {
        oc.a aVar;
        Intrinsics.checkNotNullParameter(sink, "<this>");
        if (sink instanceof RealSink) {
            aVar = new MutablePropertyReference0Impl(sink) { // from class: kotlinx.io.SinksJvmKt$asOutputStream$isClosed$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return Boolean.valueOf(((RealSink) this.receiver).f79160b);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((RealSink) this.receiver).f79160b = ((Boolean) obj).booleanValue();
                }
            };
        } else {
            if (!(sink instanceof Buffer)) {
                throw new NoWhenBranchMatchedException();
            }
            aVar = new oc.a() { // from class: yc.h
                @Override // oc.a
                public final Object invoke() {
                    return Boolean.valueOf(SinksJvmKt.d());
                }
            };
        }
        return new b(aVar, sink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d() {
        return false;
    }

    public static final int write(@NotNull Sink sink, @NotNull ByteBuffer source) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long size = sink.getBuffer().getSize();
        BuffersJvmKt.transferFrom(sink.getBuffer(), source);
        long size2 = sink.getBuffer().getSize() - size;
        sink.hintEmit();
        return (int) size2;
    }

    public static final void writeString(@NotNull Sink sink, @NotNull String string, @NotNull Charset charset, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        _UtilKt.checkBounds(string.length(), i10, i11);
        if (Intrinsics.areEqual(charset, kotlin.text.c.f78271b)) {
            Utf8Kt.writeString(sink, string, i10, i11);
            return;
        }
        String strSubstring = string.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sink.write(bytes, 0, bytes.length);
    }

    public static /* synthetic */ void writeString$default(Sink sink, String str, Charset charset, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = str.length();
        }
        writeString(sink, str, charset, i10, i11);
    }

    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.a f79185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Sink f79186b;

        b(oc.a aVar, Sink sink) {
            this.f79185a = aVar;
            this.f79186b = sink;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f79186b.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            if (((Boolean) this.f79185a.invoke()).booleanValue()) {
                return;
            }
            this.f79186b.flush();
        }

        public String toString() {
            return this.f79186b + ".asOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            if (((Boolean) this.f79185a.invoke()).booleanValue()) {
                throw new IOException("Underlying sink is closed.");
            }
            Sink sink = this.f79186b;
            sink.getBuffer().writeByte((byte) i10);
            sink.hintEmit();
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!((Boolean) this.f79185a.invoke()).booleanValue()) {
                Sink sink = this.f79186b;
                sink.getBuffer().write(data, i10, i11 + i10);
                sink.hintEmit();
                return;
            }
            throw new IOException("Underlying sink is closed.");
        }
    }
}
