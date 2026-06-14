package qd;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.n;
import okio.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f82012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Buffer f82013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f82014c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f82015e;

    public b(boolean z10) {
        this.f82012a = z10;
        Buffer buffer = new Buffer();
        this.f82013b = buffer;
        Inflater inflater = new Inflater(true);
        this.f82014c = inflater;
        this.f82015e = new n((z) buffer, inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f82015e.close();
    }

    public final void inflate(@NotNull Buffer buffer) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (this.f82013b.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f82012a) {
            this.f82014c.reset();
        }
        this.f82013b.writeAll(buffer);
        this.f82013b.writeInt(65535);
        long bytesRead = this.f82014c.getBytesRead() + this.f82013b.size();
        do {
            this.f82015e.readOrInflate(buffer, Long.MAX_VALUE);
        } while (this.f82014c.getBytesRead() < bytesRead);
    }
}
