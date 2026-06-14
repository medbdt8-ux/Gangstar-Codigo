package kotlinx.io;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
public final class RealSink implements Sink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yc.c f79159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f79160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Buffer f79161c;

    public RealSink(@NotNull yc.c sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f79159a = sink;
        this.f79161c = new Buffer();
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    @Override // kotlinx.io.Sink, yc.c, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f79160b) {
            return;
        }
        try {
            if (this.f79161c.getSize() > 0) {
                yc.c cVar = this.f79159a;
                Buffer buffer = this.f79161c;
                cVar.write(buffer, buffer.getSize());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f79159a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f79160b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // kotlinx.io.Sink
    public void emit() {
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        long size = this.f79161c.getSize();
        if (size > 0) {
            this.f79159a.write(this.f79161c, size);
        }
    }

    @Override // kotlinx.io.Sink, yc.c, java.io.Flushable
    public void flush() {
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        if (this.f79161c.getSize() > 0) {
            yc.c cVar = this.f79159a;
            Buffer buffer = this.f79161c;
            cVar.write(buffer, buffer.getSize());
        }
        this.f79159a.flush();
    }

    @Override // kotlinx.io.Sink
    @NotNull
    public Buffer getBuffer() {
        return this.f79161c;
    }

    @NotNull
    public final yc.c getSink() {
        return this.f79159a;
    }

    @Override // kotlinx.io.Sink
    public void hintEmit() {
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        long jCompleteSegmentByteCount$kotlinx_io_core = this.f79161c.completeSegmentByteCount$kotlinx_io_core();
        if (jCompleteSegmentByteCount$kotlinx_io_core > 0) {
            this.f79159a.write(this.f79161c, jCompleteSegmentByteCount$kotlinx_io_core);
        }
    }

    @NotNull
    public String toString() {
        return "buffered(" + this.f79159a + ')';
    }

    @Override // kotlinx.io.Sink
    public long transferFrom(@NotNull d source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        long j10 = 0;
        while (true) {
            long atMostTo = source.readAtMostTo(this.f79161c, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (atMostTo == -1) {
                return j10;
            }
            j10 += atMostTo;
            hintEmit();
        }
    }

    @Override // kotlinx.io.Sink, yc.c
    public void write(@NotNull Buffer source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        if (j10 >= 0) {
            this.f79161c.write(source, j10);
            hintEmit();
        } else {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
    }

    @Override // kotlinx.io.Sink
    public void writeByte(byte b10) {
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        this.f79161c.writeByte(b10);
        hintEmit();
    }

    @Override // kotlinx.io.Sink
    public void writeInt(int i10) {
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        this.f79161c.writeInt(i10);
        hintEmit();
    }

    @Override // kotlinx.io.Sink
    public void writeLong(long j10) {
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        this.f79161c.writeLong(j10);
        hintEmit();
    }

    @Override // kotlinx.io.Sink
    public void writeShort(short s10) {
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        this.f79161c.writeShort(s10);
        hintEmit();
    }

    @Override // kotlinx.io.Sink
    public void write(@NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f79160b) {
            _UtilKt.checkBounds(source.length, i10, i11);
            this.f79161c.write(source, i10, i11);
            hintEmit();
            return;
        }
        throw new IllegalStateException("Sink is closed.");
    }

    @Override // kotlinx.io.Sink
    public void write(@NotNull d source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f79160b) {
            throw new IllegalStateException("Sink is closed.");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        long j11 = j10;
        while (j11 > 0) {
            long atMostTo = source.readAtMostTo(this.f79161c, j11);
            if (atMostTo != -1) {
                j11 -= atMostTo;
                hintEmit();
            } else {
                throw new EOFException("Source exhausted before reading " + j10 + " bytes from it (number of bytes read: " + (j10 - j11) + ").");
            }
        }
    }
}
