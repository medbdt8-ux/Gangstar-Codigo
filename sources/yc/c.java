package yc;

import java.io.Flushable;
import kotlinx.io.Buffer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface c extends AutoCloseable, Flushable {
    @Override // java.lang.AutoCloseable
    void close();

    void flush();

    void write(@NotNull Buffer buffer, long j10);
}
