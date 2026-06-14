package kotlinx.io;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
public final class RealSource implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f79162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f79163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Buffer f79164c;

    public RealSource(@NotNull d source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f79162a = source;
        this.f79164c = new Buffer();
    }

    public static /* synthetic */ void getBuffer$annotations() {
    }

    @Override // kotlinx.io.Source, yc.d, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.f79163b) {
            return;
        }
        this.f79163b = true;
        this.f79162a.close();
        this.f79164c.clear();
    }

    @Override // kotlinx.io.Source
    public boolean exhausted() {
        if (this.f79163b) {
            throw new IllegalStateException("Source is closed.");
        }
        return this.f79164c.exhausted() && this.f79162a.readAtMostTo(this.f79164c, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // kotlinx.io.Source, kotlinx.io.Sink
    @NotNull
    public Buffer getBuffer() {
        return this.f79164c;
    }

    @NotNull
    public final d getSource() {
        return this.f79162a;
    }

    @Override // kotlinx.io.Source
    @NotNull
    public Source peek() {
        if (this.f79163b) {
            throw new IllegalStateException("Source is closed.");
        }
        return CoreKt.buffered(new yc.b(this));
    }

    @Override // kotlinx.io.Source
    public int readAtMostTo(@NotNull byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        _UtilKt.checkBounds(sink.length, i10, i11);
        if (this.f79164c.getSize() == 0 && this.f79162a.readAtMostTo(this.f79164c, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.f79164c.readAtMostTo(sink, i10, ((int) Math.min(i11 - i10, this.f79164c.getSize())) + i10);
    }

    @Override // kotlinx.io.Source
    public byte readByte() throws EOFException {
        require(1L);
        return this.f79164c.readByte();
    }

    @Override // kotlinx.io.Source
    public int readInt() throws EOFException {
        require(4L);
        return this.f79164c.readInt();
    }

    @Override // kotlinx.io.Source
    public long readLong() throws EOFException {
        require(8L);
        return this.f79164c.readLong();
    }

    @Override // kotlinx.io.Source
    public short readShort() throws EOFException {
        require(2L);
        return this.f79164c.readShort();
    }

    @Override // kotlinx.io.Source
    public void readTo(@NotNull yc.c sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            require(j10);
            this.f79164c.readTo(sink, j10);
        } catch (EOFException e10) {
            sink.write(this.f79164c, this.f79164c.getSize());
            throw e10;
        }
    }

    @Override // kotlinx.io.Source
    public boolean request(long j10) {
        if (this.f79163b) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j10 >= 0) {
            while (this.f79164c.getSize() < j10) {
                if (this.f79162a.readAtMostTo(this.f79164c, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException(("byteCount: " + j10).toString());
    }

    @Override // kotlinx.io.Source
    public void require(long j10) throws EOFException {
        if (request(j10)) {
            return;
        }
        throw new EOFException("Source doesn't contain required number of bytes (" + j10 + ").");
    }

    @Override // kotlinx.io.Source
    public void skip(long j10) throws EOFException {
        if (this.f79163b) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        long j11 = j10;
        while (j11 > 0) {
            if (this.f79164c.getSize() == 0 && this.f79162a.readAtMostTo(this.f79164c, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException("Source exhausted before skipping " + j10 + " bytes (only " + (j11 - j10) + " bytes were skipped).");
            }
            long jMin = Math.min(j11, this.f79164c.getSize());
            this.f79164c.skip(jMin);
            j11 -= jMin;
        }
    }

    @NotNull
    public String toString() {
        return "buffered(" + this.f79162a + ')';
    }

    @Override // kotlinx.io.Source
    public long transferTo(@NotNull yc.c sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = 0;
        while (this.f79162a.readAtMostTo(this.f79164c, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long jCompleteSegmentByteCount$kotlinx_io_core = this.f79164c.completeSegmentByteCount$kotlinx_io_core();
            if (jCompleteSegmentByteCount$kotlinx_io_core > 0) {
                j10 += jCompleteSegmentByteCount$kotlinx_io_core;
                sink.write(this.f79164c, jCompleteSegmentByteCount$kotlinx_io_core);
            }
        }
        if (this.f79164c.getSize() <= 0) {
            return j10;
        }
        long size = j10 + this.f79164c.getSize();
        Buffer buffer = this.f79164c;
        sink.write(buffer, buffer.getSize());
        return size;
    }

    @Override // kotlinx.io.Source, yc.d
    public long readAtMostTo(@NotNull Buffer sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.f79163b) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.f79164c.getSize() == 0 && this.f79162a.readAtMostTo(this.f79164c, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.f79164c.readAtMostTo(sink, Math.min(j10, this.f79164c.getSize()));
    }
}
