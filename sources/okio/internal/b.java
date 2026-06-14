package okio.internal;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.j;
import okio.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f81183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f81184c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f81185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull z delegate, long j10, boolean z10) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f81183b = j10;
        this.f81184c = z10;
    }

    private final void a(Buffer buffer, long j10) throws IOException {
        Buffer buffer2 = new Buffer();
        buffer2.writeAll(buffer);
        buffer.write(buffer2, j10);
        buffer2.clear();
    }

    @Override // okio.j, okio.z
    public long read(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j11 = this.f81185e;
        long j12 = this.f81183b;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f81184c) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long j14 = super.read(sink, j10);
        if (j14 != -1) {
            this.f81185e += j14;
        }
        long j15 = this.f81185e;
        long j16 = this.f81183b;
        if ((j15 >= j16 || j14 != -1) && j15 <= j16) {
            return j14;
        }
        if (j14 > 0 && j15 > j16) {
            a(sink, sink.size() - (this.f81185e - this.f81183b));
        }
        throw new IOException("expected " + this.f81183b + " bytes but got " + this.f81185e);
    }
}
