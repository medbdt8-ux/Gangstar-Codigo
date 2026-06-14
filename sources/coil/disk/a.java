package coil.disk;

import java.io.EOFException;
import java.io.IOException;
import oc.l;
import okio.Buffer;
import okio.i;
import okio.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f5533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5534c;

    public a(@NotNull x xVar, @NotNull l lVar) {
        super(xVar);
        this.f5533b = lVar;
    }

    @Override // okio.i, okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
        } catch (IOException e10) {
            this.f5534c = true;
            this.f5533b.invoke(e10);
        }
    }

    @Override // okio.i, okio.x, java.io.Flushable
    public void flush() {
        try {
            super.flush();
        } catch (IOException e10) {
            this.f5534c = true;
            this.f5533b.invoke(e10);
        }
    }

    @Override // okio.i, okio.x
    public void write(@NotNull Buffer buffer, long j10) throws EOFException {
        if (this.f5534c) {
            buffer.skip(j10);
            return;
        }
        try {
            super.write(buffer, j10);
        } catch (IOException e10) {
            this.f5534c = true;
            this.f5533b.invoke(e10);
        }
    }
}
