package okio.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.a0;
import okio.d;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: okio.internal.-RealBufferedSink, reason: invalid class name */
/* JADX INFO: loaded from: classes10.dex */
public final class RealBufferedSink {
    public static final void commonClose(@NotNull okio.RealBufferedSink realBufferedSink) throws Throwable {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            return;
        }
        try {
            if (realBufferedSink.f81112b.size() > 0) {
                x xVar = realBufferedSink.f81111a;
                Buffer buffer = realBufferedSink.f81112b;
                xVar.write(buffer, buffer.size());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            realBufferedSink.f81111a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        realBufferedSink.f81113c = true;
        if (th != null) {
            throw th;
        }
    }

    @NotNull
    public static final d commonEmit(@NotNull okio.RealBufferedSink realBufferedSink) throws IOException {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        long size = realBufferedSink.f81112b.size();
        if (size > 0) {
            realBufferedSink.f81111a.write(realBufferedSink.f81112b, size);
        }
        return realBufferedSink;
    }

    @NotNull
    public static final d commonEmitCompleteSegments(@NotNull okio.RealBufferedSink realBufferedSink) throws IOException {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        long jCompleteSegmentByteCount = realBufferedSink.f81112b.completeSegmentByteCount();
        if (jCompleteSegmentByteCount > 0) {
            realBufferedSink.f81111a.write(realBufferedSink.f81112b, jCompleteSegmentByteCount);
        }
        return realBufferedSink;
    }

    public static final void commonFlush(@NotNull okio.RealBufferedSink realBufferedSink) throws IOException {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        if (realBufferedSink.f81112b.size() > 0) {
            x xVar = realBufferedSink.f81111a;
            Buffer buffer = realBufferedSink.f81112b;
            xVar.write(buffer, buffer.size());
        }
        realBufferedSink.f81111a.flush();
    }

    @NotNull
    public static final a0 commonTimeout(@NotNull okio.RealBufferedSink realBufferedSink) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        return realBufferedSink.f81111a.timeout();
    }

    @NotNull
    public static final String commonToString(@NotNull okio.RealBufferedSink realBufferedSink) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        return "buffer(" + realBufferedSink.f81111a + ')';
    }

    public static final void commonWrite(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.write(source, j10);
        realBufferedSink.emitCompleteSegments();
    }

    public static final long commonWriteAll(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull z source) throws IOException {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(realBufferedSink.f81112b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
            realBufferedSink.emitCompleteSegments();
        }
    }

    @NotNull
    public static final d commonWriteByte(@NotNull okio.RealBufferedSink realBufferedSink, int i10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeByte(i10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteDecimalLong(@NotNull okio.RealBufferedSink realBufferedSink, long j10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeDecimalLong(j10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteHexadecimalUnsignedLong(@NotNull okio.RealBufferedSink realBufferedSink, long j10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeHexadecimalUnsignedLong(j10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteInt(@NotNull okio.RealBufferedSink realBufferedSink, int i10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeInt(i10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteIntLe(@NotNull okio.RealBufferedSink realBufferedSink, int i10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeIntLe(i10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteLong(@NotNull okio.RealBufferedSink realBufferedSink, long j10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeLong(j10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteLongLe(@NotNull okio.RealBufferedSink realBufferedSink, long j10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeLongLe(j10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteShort(@NotNull okio.RealBufferedSink realBufferedSink, int i10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeShort(i10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteShortLe(@NotNull okio.RealBufferedSink realBufferedSink, int i10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeShortLe(i10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteUtf8(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull String string) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeUtf8(string);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWriteUtf8CodePoint(@NotNull okio.RealBufferedSink realBufferedSink, int i10) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        if (realBufferedSink.f81113c) {
            throw new IllegalStateException("closed");
        }
        realBufferedSink.f81112b.writeUtf8CodePoint(i10);
        return realBufferedSink.emitCompleteSegments();
    }

    @NotNull
    public static final d commonWrite(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (!realBufferedSink.f81113c) {
            realBufferedSink.f81112b.write(byteString);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @NotNull
    public static final d commonWriteUtf8(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull String string, int i10, int i11) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        if (!realBufferedSink.f81113c) {
            realBufferedSink.f81112b.writeUtf8(string, i10, i11);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @NotNull
    public static final d commonWrite(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull ByteString byteString, int i10, int i11) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (!realBufferedSink.f81113c) {
            realBufferedSink.f81112b.write(byteString, i10, i11);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @NotNull
    public static final d commonWrite(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!realBufferedSink.f81113c) {
            realBufferedSink.f81112b.write(source);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @NotNull
    public static final d commonWrite(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!realBufferedSink.f81113c) {
            realBufferedSink.f81112b.write(source, i10, i11);
            return realBufferedSink.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @NotNull
    public static final d commonWrite(@NotNull okio.RealBufferedSink realBufferedSink, @NotNull z source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(realBufferedSink, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        while (j10 > 0) {
            long j11 = source.read(realBufferedSink.f81112b, j10);
            if (j11 != -1) {
                j10 -= j11;
                realBufferedSink.emitCompleteSegments();
            } else {
                throw new EOFException();
            }
        }
        return realBufferedSink;
    }
}
