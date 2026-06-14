package kotlinx.io;

import org.jetbrains.annotations.NotNull;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
public interface Sink extends yc.c {
    static /* synthetic */ void getBuffer$annotations() {
    }

    static /* synthetic */ void write$default(Sink sink, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        sink.write(bArr, i10, i11);
    }

    @Override // yc.c, java.lang.AutoCloseable
    /* synthetic */ void close();

    void emit();

    @Override // yc.c, java.io.Flushable
    void flush();

    @NotNull
    Buffer getBuffer();

    void hintEmit();

    long transferFrom(@NotNull d dVar);

    @Override // yc.c
    /* synthetic */ void write(@NotNull Buffer buffer, long j10);

    void write(@NotNull d dVar, long j10);

    void write(@NotNull byte[] bArr, int i10, int i11);

    void writeByte(byte b10);

    void writeInt(int i10);

    void writeLong(long j10);

    void writeShort(short s10);
}
