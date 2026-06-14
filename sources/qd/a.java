package qd;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.MessageDeflaterKt;
import okio.Buffer;
import okio.ByteString;
import okio.h;
import okio.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f82008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Buffer f82009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Deflater f82010c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f82011e;

    public a(boolean z10) {
        this.f82008a = z10;
        Buffer buffer = new Buffer();
        this.f82009b = buffer;
        Deflater deflater = new Deflater(-1, true);
        this.f82010c = deflater;
        this.f82011e = new h((x) buffer, deflater);
    }

    private final boolean a(Buffer buffer, ByteString byteString) {
        return buffer.rangeEquals(buffer.size() - ((long) byteString.size()), byteString);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f82011e.close();
    }

    public final void deflate(@NotNull Buffer buffer) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (this.f82009b.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f82008a) {
            this.f82010c.reset();
        }
        this.f82011e.write(buffer, buffer.size());
        this.f82011e.flush();
        if (a(this.f82009b, MessageDeflaterKt.f80970a)) {
            long size = this.f82009b.size() - ((long) 4);
            Buffer.a andWriteUnsafe$default = Buffer.readAndWriteUnsafe$default(this.f82009b, null, 1, null);
            try {
                andWriteUnsafe$default.resizeBuffer(size);
                CloseableKt.closeFinally(andWriteUnsafe$default, null);
            } finally {
            }
        } else {
            this.f82009b.writeByte(0);
        }
        Buffer buffer2 = this.f82009b;
        buffer.write(buffer2, buffer2.size());
    }
}
