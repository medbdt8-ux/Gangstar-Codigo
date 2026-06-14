package okio;

import java.io.IOException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f81155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Cipher f81156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81157c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Buffer f81158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f81159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f81160g;

    public g(@NotNull e source, @NotNull Cipher cipher) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.f81155a = source;
        this.f81156b = cipher;
        int blockSize = cipher.getBlockSize();
        this.f81157c = blockSize;
        this.f81158e = new Buffer();
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    private final void d() throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int outputSize = this.f81156b.getOutputSize(0);
        if (outputSize == 0) {
            return;
        }
        w wVarWritableSegment$okio = this.f81158e.writableSegment$okio(outputSize);
        int iDoFinal = this.f81156b.doFinal(wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81233b);
        wVarWritableSegment$okio.f81234c += iDoFinal;
        Buffer buffer = this.f81158e;
        buffer.setSize$okio(buffer.size() + ((long) iDoFinal));
        if (wVarWritableSegment$okio.f81233b == wVarWritableSegment$okio.f81234c) {
            this.f81158e.f81060a = wVarWritableSegment$okio.pop();
            SegmentPool.recycle(wVarWritableSegment$okio);
        }
    }

    private final void h() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        while (this.f81158e.size() == 0 && !this.f81159f) {
            if (this.f81155a.exhausted()) {
                this.f81159f = true;
                d();
                return;
            }
            k();
        }
    }

    private final void k() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        w wVar = this.f81155a.getBuffer().f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81234c - wVar.f81233b;
        int outputSize = this.f81156b.getOutputSize(i10);
        while (outputSize > 8192) {
            int i11 = this.f81157c;
            if (i10 <= i11) {
                this.f81159f = true;
                Buffer buffer = this.f81158e;
                byte[] bArrDoFinal = this.f81156b.doFinal(this.f81155a.readByteArray());
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                buffer.write(bArrDoFinal);
                return;
            }
            i10 -= i11;
            outputSize = this.f81156b.getOutputSize(i10);
        }
        w wVarWritableSegment$okio = this.f81158e.writableSegment$okio(outputSize);
        int iUpdate = this.f81156b.update(wVar.f81232a, wVar.f81233b, i10, wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81233b);
        this.f81155a.skip(i10);
        wVarWritableSegment$okio.f81234c += iUpdate;
        Buffer buffer2 = this.f81158e;
        buffer2.setSize$okio(buffer2.size() + ((long) iUpdate));
        if (wVarWritableSegment$okio.f81233b == wVarWritableSegment$okio.f81234c) {
            this.f81158e.f81060a = wVarWritableSegment$okio.pop();
            SegmentPool.recycle(wVarWritableSegment$okio);
        }
    }

    @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f81160g = true;
        this.f81155a.close();
    }

    @NotNull
    public final Cipher getCipher() {
        return this.f81156b;
    }

    @Override // okio.z
    public long read(@NotNull Buffer sink, long j10) throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f81160g) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        h();
        return this.f81158e.read(sink, j10);
    }

    @Override // okio.z
    @NotNull
    public a0 timeout() {
        return this.f81155a.timeout();
    }
}
