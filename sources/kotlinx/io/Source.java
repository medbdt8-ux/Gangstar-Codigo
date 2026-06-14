package kotlinx.io;

import org.jetbrains.annotations.NotNull;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
public interface Source extends d {
    static /* synthetic */ void getBuffer$annotations() {
    }

    static /* synthetic */ int readAtMostTo$default(Source source, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readAtMostTo");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return source.readAtMostTo(bArr, i10, i11);
    }

    @Override // yc.d, java.lang.AutoCloseable
    /* synthetic */ void close();

    boolean exhausted();

    @NotNull
    Buffer getBuffer();

    @NotNull
    Source peek();

    int readAtMostTo(@NotNull byte[] bArr, int i10, int i11);

    @Override // yc.d
    /* synthetic */ long readAtMostTo(@NotNull Buffer buffer, long j10);

    byte readByte();

    int readInt();

    long readLong();

    short readShort();

    void readTo(@NotNull yc.c cVar, long j10);

    boolean request(long j10);

    void require(long j10);

    void skip(long j10);

    long transferTo(@NotNull yc.c cVar);
}
