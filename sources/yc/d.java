package yc;

import kotlinx.io.Buffer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface d extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    long readAtMostTo(@NotNull Buffer buffer, long j10);
}
