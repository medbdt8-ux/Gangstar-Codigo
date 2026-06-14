package okio;

import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f81151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Cipher f81152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81153c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81154e;

    public f(@NotNull d sink, @NotNull Cipher cipher) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.f81151a = sink;
        this.f81152b = cipher;
        int blockSize = cipher.getBlockSize();
        this.f81153c = blockSize;
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    private final Throwable d() {
        int outputSize = this.f81152b.getOutputSize(0);
        Throwable th = null;
        if (outputSize == 0) {
            return null;
        }
        if (outputSize > 8192) {
            try {
                d dVar = this.f81151a;
                byte[] bArrDoFinal = this.f81152b.doFinal();
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                dVar.write(bArrDoFinal);
                return null;
            } catch (Throwable th2) {
                return th2;
            }
        }
        Buffer buffer = this.f81151a.getBuffer();
        w wVarWritableSegment$okio = buffer.writableSegment$okio(outputSize);
        try {
            int iDoFinal = this.f81152b.doFinal(wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c);
            wVarWritableSegment$okio.f81234c += iDoFinal;
            buffer.setSize$okio(buffer.size() + ((long) iDoFinal));
        } catch (Throwable th3) {
            th = th3;
        }
        if (wVarWritableSegment$okio.f81233b == wVarWritableSegment$okio.f81234c) {
            buffer.f81060a = wVarWritableSegment$okio.pop();
            SegmentPool.recycle(wVarWritableSegment$okio);
        }
        return th;
    }

    private final int e(Buffer buffer, long j10) throws IOException, ShortBufferException {
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        int iMin = (int) Math.min(j10, wVar.f81234c - wVar.f81233b);
        Buffer buffer2 = this.f81151a.getBuffer();
        int outputSize = this.f81152b.getOutputSize(iMin);
        while (outputSize > 8192) {
            int i10 = this.f81153c;
            if (iMin <= i10) {
                d dVar = this.f81151a;
                byte[] bArrUpdate = this.f81152b.update(buffer.readByteArray(j10));
                Intrinsics.checkNotNullExpressionValue(bArrUpdate, "update(...)");
                dVar.write(bArrUpdate);
                return (int) j10;
            }
            iMin -= i10;
            outputSize = this.f81152b.getOutputSize(iMin);
        }
        w wVarWritableSegment$okio = buffer2.writableSegment$okio(outputSize);
        int iUpdate = this.f81152b.update(wVar.f81232a, wVar.f81233b, iMin, wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c);
        wVarWritableSegment$okio.f81234c += iUpdate;
        buffer2.setSize$okio(buffer2.size() + ((long) iUpdate));
        if (wVarWritableSegment$okio.f81233b == wVarWritableSegment$okio.f81234c) {
            buffer2.f81060a = wVarWritableSegment$okio.pop();
            SegmentPool.recycle(wVarWritableSegment$okio);
        }
        this.f81151a.emitCompleteSegments();
        buffer.setSize$okio(buffer.size() - ((long) iMin));
        int i11 = wVar.f81233b + iMin;
        wVar.f81233b = i11;
        if (i11 == wVar.f81234c) {
            buffer.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        }
        return iMin;
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f81154e) {
            return;
        }
        this.f81154e = true;
        Throwable thD = d();
        try {
            this.f81151a.close();
        } catch (Throwable th) {
            if (thD == null) {
                thD = th;
            }
        }
        if (thD != null) {
            throw thD;
        }
    }

    @Override // okio.x, java.io.Flushable
    public void flush() throws IOException {
        this.f81151a.flush();
    }

    @NotNull
    public final Cipher getCipher() {
        return this.f81152b;
    }

    @Override // okio.x
    @NotNull
    public a0 timeout() {
        return this.f81151a.timeout();
    }

    @Override // okio.x
    public void write(@NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j10);
        if (this.f81154e) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            j10 -= (long) e(source, j10);
        }
    }
}
