package kotlinx.io;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class a implements yc.c {
    @Override // yc.c, java.lang.AutoCloseable
    public void close() {
    }

    @Override // yc.c, java.io.Flushable
    public void flush() {
    }

    @Override // yc.c
    public void write(@NotNull Buffer source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j10);
    }
}
