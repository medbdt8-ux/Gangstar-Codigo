package io.ktor.utils.io.jvm.javaio;

import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class BlockingKt {
    @NotNull
    public static final InputStream toInputStream(@NotNull final ByteReadChannel byteReadChannel, @Nullable Job job) {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        return new InputStream() { // from class: io.ktor.utils.io.jvm.javaio.BlockingKt.toInputStream.1
            private final void d() throws InterruptedException {
                BuildersKt__BuildersKt.runBlocking$default(null, new BlockingKt$toInputStream$1$blockingWait$1(byteReadChannel, null), 1, null);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ByteReadChannelKt.cancel(byteReadChannel);
            }

            @Override // java.io.InputStream
            public int read() throws InterruptedException {
                if (byteReadChannel.isClosedForRead()) {
                    return -1;
                }
                if (byteReadChannel.getReadBuffer().exhausted()) {
                    d();
                }
                if (byteReadChannel.isClosedForRead()) {
                    return -1;
                }
                return byteReadChannel.getReadBuffer().readByte() & 255;
            }

            @Override // java.io.InputStream
            public int read(byte[] b10, int i10, int i11) throws InterruptedException {
                Intrinsics.checkNotNullParameter(b10, "b");
                if (byteReadChannel.isClosedForRead()) {
                    return -1;
                }
                if (byteReadChannel.getReadBuffer().exhausted()) {
                    d();
                }
                int atMostTo = byteReadChannel.getReadBuffer().readAtMostTo(b10, i10, Math.min(ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel), i11) + i10);
                return atMostTo >= 0 ? atMostTo : byteReadChannel.isClosedForRead() ? -1 : 0;
            }
        };
    }

    public static /* synthetic */ InputStream toInputStream$default(ByteReadChannel byteReadChannel, Job job, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            job = null;
        }
        return toInputStream(byteReadChannel, job);
    }

    @NotNull
    public static final OutputStream toOutputStream(@NotNull final ByteWriteChannel byteWriteChannel) {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "<this>");
        return new OutputStream() { // from class: io.ktor.utils.io.jvm.javaio.BlockingKt.toOutputStream.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws InterruptedException {
                BuildersKt__BuildersKt.runBlocking$default(null, new BlockingKt$toOutputStream$1$close$1(byteWriteChannel, null), 1, null);
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws InterruptedException {
                BuildersKt__BuildersKt.runBlocking$default(null, new BlockingKt$toOutputStream$1$flush$1(byteWriteChannel, null), 1, null);
            }

            @Override // java.io.OutputStream
            public void write(int i10) throws InterruptedException {
                BuildersKt__BuildersKt.runBlocking$default(null, new BlockingKt$toOutputStream$1$write$1(byteWriteChannel, i10, null), 1, null);
            }

            @Override // java.io.OutputStream
            public void write(byte[] b10, int i10, int i11) throws InterruptedException {
                Intrinsics.checkNotNullParameter(b10, "b");
                BuildersKt__BuildersKt.runBlocking$default(null, new BlockingKt$toOutputStream$1$write$2(byteWriteChannel, b10, i10, i11, null), 1, null);
            }
        };
    }
}
