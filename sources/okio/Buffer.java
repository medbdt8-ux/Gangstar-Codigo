package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.work.WorkRequest;
import com.applovin.shadow.okhttp3.internal.connection.RealConnection;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Buffer implements e, d, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f81060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f81061b;

    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Buffer f81062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f81063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private w f81064c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte[] f81066f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f81065e = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f81067g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f81068h = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f81062a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f81062a = null;
            setSegment$okio(null);
            this.f81065e = -1L;
            this.f81066f = null;
            this.f81067g = -1;
            this.f81068h = -1;
        }

        public final long expandBuffer(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException(("minByteCount <= 0: " + i10).toString());
            }
            if (i10 > 8192) {
                throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i10).toString());
            }
            Buffer buffer = this.f81062a;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f81063b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long size = buffer.size();
            w wVarWritableSegment$okio = buffer.writableSegment$okio(i10);
            int i11 = 8192 - wVarWritableSegment$okio.f81234c;
            wVarWritableSegment$okio.f81234c = 8192;
            long j10 = i11;
            buffer.setSize$okio(size + j10);
            setSegment$okio(wVarWritableSegment$okio);
            this.f81065e = size;
            this.f81066f = wVarWritableSegment$okio.f81232a;
            this.f81067g = 8192 - i11;
            this.f81068h = 8192;
            return j10;
        }

        @Nullable
        public final w getSegment$okio() {
            return this.f81064c;
        }

        public final int next() {
            long j10 = this.f81065e;
            Buffer buffer = this.f81062a;
            Intrinsics.checkNotNull(buffer);
            if (j10 == buffer.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j11 = this.f81065e;
            return seek(j11 == -1 ? 0L : j11 + ((long) (this.f81068h - this.f81067g)));
        }

        public final long resizeBuffer(long j10) {
            Buffer buffer = this.f81062a;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f81063b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = buffer.size();
            if (j10 <= size) {
                if (j10 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
                }
                long j11 = size - j10;
                while (true) {
                    if (j11 <= 0) {
                        break;
                    }
                    w wVar = buffer.f81060a;
                    Intrinsics.checkNotNull(wVar);
                    w wVar2 = wVar.f81238g;
                    Intrinsics.checkNotNull(wVar2);
                    int i10 = wVar2.f81234c;
                    long j12 = i10 - wVar2.f81233b;
                    if (j12 > j11) {
                        wVar2.f81234c = i10 - ((int) j11);
                        break;
                    }
                    buffer.f81060a = wVar2.pop();
                    SegmentPool.recycle(wVar2);
                    j11 -= j12;
                }
                setSegment$okio(null);
                this.f81065e = j10;
                this.f81066f = null;
                this.f81067g = -1;
                this.f81068h = -1;
            } else if (j10 > size) {
                long j13 = j10 - size;
                boolean z10 = true;
                while (j13 > 0) {
                    w wVarWritableSegment$okio = buffer.writableSegment$okio(1);
                    int iMin = (int) Math.min(j13, 8192 - wVarWritableSegment$okio.f81234c);
                    wVarWritableSegment$okio.f81234c += iMin;
                    j13 -= (long) iMin;
                    if (z10) {
                        setSegment$okio(wVarWritableSegment$okio);
                        this.f81065e = size;
                        this.f81066f = wVarWritableSegment$okio.f81232a;
                        int i11 = wVarWritableSegment$okio.f81234c;
                        this.f81067g = i11 - iMin;
                        this.f81068h = i11;
                        z10 = false;
                    }
                }
            }
            buffer.setSize$okio(j10);
            return size;
        }

        public final int seek(long j10) {
            w wVarPush;
            Buffer buffer = this.f81062a;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j10 < -1 || j10 > buffer.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + buffer.size());
            }
            if (j10 == -1 || j10 == buffer.size()) {
                setSegment$okio(null);
                this.f81065e = j10;
                this.f81066f = null;
                this.f81067g = -1;
                this.f81068h = -1;
                return -1;
            }
            long size = buffer.size();
            w segment$okio = buffer.f81060a;
            long j11 = 0;
            if (getSegment$okio() != null) {
                long j12 = this.f81065e;
                int i10 = this.f81067g;
                w segment$okio2 = getSegment$okio();
                Intrinsics.checkNotNull(segment$okio2);
                long j13 = j12 - ((long) (i10 - segment$okio2.f81233b));
                if (j13 > j10) {
                    wVarPush = segment$okio;
                    segment$okio = getSegment$okio();
                    size = j13;
                } else {
                    wVarPush = getSegment$okio();
                    j11 = j13;
                }
            } else {
                wVarPush = segment$okio;
            }
            if (size - j10 > j10 - j11) {
                while (true) {
                    Intrinsics.checkNotNull(wVarPush);
                    int i11 = wVarPush.f81234c;
                    int i12 = wVarPush.f81233b;
                    if (j10 < ((long) (i11 - i12)) + j11) {
                        break;
                    }
                    j11 += (long) (i11 - i12);
                    wVarPush = wVarPush.f81237f;
                }
            } else {
                while (size > j10) {
                    Intrinsics.checkNotNull(segment$okio);
                    segment$okio = segment$okio.f81238g;
                    Intrinsics.checkNotNull(segment$okio);
                    size -= (long) (segment$okio.f81234c - segment$okio.f81233b);
                }
                j11 = size;
                wVarPush = segment$okio;
            }
            if (this.f81063b) {
                Intrinsics.checkNotNull(wVarPush);
                if (wVarPush.f81235d) {
                    w wVarUnsharedCopy = wVarPush.unsharedCopy();
                    if (buffer.f81060a == wVarPush) {
                        buffer.f81060a = wVarUnsharedCopy;
                    }
                    wVarPush = wVarPush.push(wVarUnsharedCopy);
                    w wVar = wVarPush.f81238g;
                    Intrinsics.checkNotNull(wVar);
                    wVar.pop();
                }
            }
            setSegment$okio(wVarPush);
            this.f81065e = j10;
            Intrinsics.checkNotNull(wVarPush);
            this.f81066f = wVarPush.f81232a;
            int i13 = wVarPush.f81233b + ((int) (j10 - j11));
            this.f81067g = i13;
            int i14 = wVarPush.f81234c;
            this.f81068h = i14;
            return i14 - i13;
        }

        public final void setSegment$okio(@Nullable w wVar) {
            this.f81064c = wVar;
        }
    }

    public static final class c extends OutputStream {
        c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        @NotNull
        public String toString() {
            return Buffer.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            Buffer.this.writeByte(i10);
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] data, int i10, int i11) {
            Intrinsics.checkNotNullParameter(data, "data");
            Buffer.this.write(data, i10, i11);
        }
    }

    private final ByteString b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        w wVar = this.f81060a;
        if (wVar != null) {
            byte[] bArr = wVar.f81232a;
            int i10 = wVar.f81233b;
            messageDigest.update(bArr, i10, wVar.f81234c - i10);
            w wVar2 = wVar.f81237f;
            Intrinsics.checkNotNull(wVar2);
            while (wVar2 != wVar) {
                byte[] bArr2 = wVar2.f81232a;
                int i11 = wVar2.f81233b;
                messageDigest.update(bArr2, i11, wVar2.f81234c - i11);
                wVar2 = wVar2.f81237f;
                Intrinsics.checkNotNull(wVar2);
            }
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return new ByteString(bArrDigest);
    }

    private final ByteString c(String str, ByteString byteString) throws NoSuchAlgorithmException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.internalArray$okio(), str));
            w wVar = this.f81060a;
            if (wVar != null) {
                byte[] bArr = wVar.f81232a;
                int i10 = wVar.f81233b;
                mac.update(bArr, i10, wVar.f81234c - i10);
                w wVar2 = wVar.f81237f;
                Intrinsics.checkNotNull(wVar2);
                while (wVar2 != wVar) {
                    byte[] bArr2 = wVar2.f81232a;
                    int i11 = wVar2.f81233b;
                    mac.update(bArr2, i11, wVar2.f81234c - i11);
                    wVar2 = wVar2.f81237f;
                    Intrinsics.checkNotNull(wVar2);
                }
            }
            byte[] bArrDoFinal = mac.doFinal();
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, OutputStream outputStream, long j10, long j11, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = buffer.f81061b - j12;
        }
        return buffer.copyTo(outputStream, j12, j11);
    }

    private final void d(InputStream inputStream, long j10, boolean z10) throws IOException {
        while (true) {
            if (j10 <= 0 && !z10) {
                return;
            }
            w wVarWritableSegment$okio = writableSegment$okio(1);
            int i10 = inputStream.read(wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c, (int) Math.min(j10, 8192 - wVarWritableSegment$okio.f81234c));
            if (i10 == -1) {
                if (wVarWritableSegment$okio.f81233b == wVarWritableSegment$okio.f81234c) {
                    this.f81060a = wVarWritableSegment$okio.pop();
                    SegmentPool.recycle(wVarWritableSegment$okio);
                }
                if (!z10) {
                    throw new EOFException();
                }
                return;
            }
            wVarWritableSegment$okio.f81234c += i10;
            long j11 = i10;
            this.f81061b += j11;
            j10 -= j11;
        }
    }

    public static /* synthetic */ a readAndWriteUnsafe$default(Buffer buffer, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = SegmentedByteString.getDEFAULT__new_UnsafeCursor();
        }
        return buffer.readAndWriteUnsafe(aVar);
    }

    public static /* synthetic */ a readUnsafe$default(Buffer buffer, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = SegmentedByteString.getDEFAULT__new_UnsafeCursor();
        }
        return buffer.readUnsafe(aVar);
    }

    public static /* synthetic */ Buffer writeTo$default(Buffer buffer, OutputStream outputStream, long j10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = buffer.f81061b;
        }
        return buffer.writeTo(outputStream, j10);
    }

    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m9049deprecated_getByte(long j10) {
        return getByte(j10);
    }

    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final long m9050deprecated_size() {
        return this.f81061b;
    }

    @Override // okio.e, okio.d
    @NotNull
    public Buffer buffer() {
        return this;
    }

    public final void clear() throws EOFException {
        skip(size());
    }

    @Override // okio.e, okio.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final long completeSegmentByteCount() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        w wVar = this.f81060a;
        Intrinsics.checkNotNull(wVar);
        w wVar2 = wVar.f81238g;
        Intrinsics.checkNotNull(wVar2);
        int i10 = wVar2.f81234c;
        if (i10 < 8192 && wVar2.f81236e) {
            size -= (long) (i10 - wVar2.f81233b);
        }
        return size;
    }

    @NotNull
    public final Buffer copy() {
        Buffer buffer = new Buffer();
        if (size() != 0) {
            w wVar = this.f81060a;
            Intrinsics.checkNotNull(wVar);
            w wVarSharedCopy = wVar.sharedCopy();
            buffer.f81060a = wVarSharedCopy;
            wVarSharedCopy.f81238g = wVarSharedCopy;
            wVarSharedCopy.f81237f = wVarSharedCopy;
            for (w wVar2 = wVar.f81237f; wVar2 != wVar; wVar2 = wVar2.f81237f) {
                w wVar3 = wVarSharedCopy.f81238g;
                Intrinsics.checkNotNull(wVar3);
                Intrinsics.checkNotNull(wVar2);
                wVar3.push(wVar2.sharedCopy());
            }
            buffer.setSize$okio(size());
        }
        return buffer;
    }

    @NotNull
    public final Buffer copyTo(@NotNull OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return copyTo$default(this, out, 0L, 0L, 6, (Object) null);
    }

    @Override // okio.d
    @NotNull
    public Buffer emit() {
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer emitCompleteSegments() {
        return this;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Buffer) {
            Buffer buffer = (Buffer) obj;
            if (size() == buffer.size()) {
                if (size() == 0) {
                    return true;
                }
                w wVar = this.f81060a;
                Intrinsics.checkNotNull(wVar);
                w wVar2 = buffer.f81060a;
                Intrinsics.checkNotNull(wVar2);
                int i10 = wVar.f81233b;
                int i11 = wVar2.f81233b;
                long j10 = 0;
                while (j10 < size()) {
                    long jMin = Math.min(wVar.f81234c - i10, wVar2.f81234c - i11);
                    long j11 = 0;
                    while (j11 < jMin) {
                        int i12 = i10 + 1;
                        int i13 = i11 + 1;
                        if (wVar.f81232a[i10] == wVar2.f81232a[i11]) {
                            j11++;
                            i10 = i12;
                            i11 = i13;
                        }
                    }
                    if (i10 == wVar.f81234c) {
                        wVar = wVar.f81237f;
                        Intrinsics.checkNotNull(wVar);
                        i10 = wVar.f81233b;
                    }
                    if (i11 == wVar2.f81234c) {
                        wVar2 = wVar2.f81237f;
                        Intrinsics.checkNotNull(wVar2);
                        i11 = wVar2.f81233b;
                    }
                    j10 += jMin;
                }
                return true;
            }
        }
        return false;
    }

    @Override // okio.e
    public boolean exhausted() {
        return this.f81061b == 0;
    }

    @Override // okio.d, okio.x, java.io.Flushable
    public void flush() {
    }

    @Override // okio.e, okio.d
    @NotNull
    public Buffer getBuffer() {
        return this;
    }

    public final byte getByte(long j10) {
        SegmentedByteString.checkOffsetAndCount(size(), j10, 1L);
        w wVar = this.f81060a;
        if (wVar == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                wVar = wVar.f81238g;
                Intrinsics.checkNotNull(wVar);
                size -= (long) (wVar.f81234c - wVar.f81233b);
            }
            Intrinsics.checkNotNull(wVar);
            return wVar.f81232a[(int) ((((long) wVar.f81233b) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (wVar.f81234c - wVar.f81233b)) + j11;
            if (j12 > j10) {
                Intrinsics.checkNotNull(wVar);
                return wVar.f81232a[(int) ((((long) wVar.f81233b) + j10) - j11)];
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            j11 = j12;
        }
    }

    public int hashCode() {
        w wVar = this.f81060a;
        if (wVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = wVar.f81234c;
            for (int i12 = wVar.f81233b; i12 < i11; i12++) {
                i10 = (i10 * 31) + wVar.f81232a[i12];
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
        } while (wVar != this.f81060a);
        return i10;
    }

    @NotNull
    public final ByteString hmacSha1(@NotNull ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return c("HmacSHA1", key);
    }

    @NotNull
    public final ByteString hmacSha256(@NotNull ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return c("HmacSHA256", key);
    }

    @NotNull
    public final ByteString hmacSha512(@NotNull ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return c("HmacSHA512", key);
    }

    @Override // okio.e
    public long indexOf(byte b10) {
        return indexOf(b10, 0L, Long.MAX_VALUE);
    }

    @Override // okio.e
    public long indexOfElement(@NotNull ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return indexOfElement(targetBytes, 0L);
    }

    @Override // okio.e
    @NotNull
    public InputStream inputStream() {
        return new b();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @NotNull
    public final ByteString md5() {
        return b(SameMD5.TAG);
    }

    @Override // okio.d
    @NotNull
    public OutputStream outputStream() {
        return new c();
    }

    @Override // okio.e
    @NotNull
    public e peek() {
        return Okio.buffer(new v(this));
    }

    @Override // okio.e
    public boolean rangeEquals(long j10, @NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return rangeEquals(j10, bytes, 0, bytes.size());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        w wVar = this.f81060a;
        if (wVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), wVar.f81234c - wVar.f81233b);
        sink.put(wVar.f81232a, wVar.f81233b, iMin);
        int i10 = wVar.f81233b + iMin;
        wVar.f81233b = i10;
        this.f81061b -= (long) iMin;
        if (i10 == wVar.f81234c) {
            this.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        }
        return iMin;
    }

    @Override // okio.e
    public long readAll(@NotNull x sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    @NotNull
    public final a readAndWriteUnsafe() {
        return readAndWriteUnsafe$default(this, null, 1, null);
    }

    @Override // okio.e
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        w wVar = this.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        int i11 = wVar.f81234c;
        int i12 = i10 + 1;
        byte b10 = wVar.f81232a[i10];
        setSize$okio(size() - 1);
        if (i12 == i11) {
            this.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        } else {
            wVar.f81233b = i12;
        }
        return b10;
    }

    @Override // okio.e
    @NotNull
    public byte[] readByteArray() {
        return readByteArray(size());
    }

    @Override // okio.e
    @NotNull
    public ByteString readByteString() {
        return readByteString(size());
    }

    @Override // okio.e
    public long readDecimalLong() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j10 = 0;
        long j11 = -7;
        boolean z11 = false;
        do {
            w wVar = this.f81060a;
            Intrinsics.checkNotNull(wVar);
            byte[] bArr = wVar.f81232a;
            int i11 = wVar.f81233b;
            int i12 = wVar.f81234c;
            while (i11 < i12) {
                byte b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j10 < com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE || (j10 == com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE && i13 < j11)) {
                        Buffer bufferWriteByte = new Buffer().writeDecimalLong(j10).writeByte((int) b10);
                        if (!z10) {
                            bufferWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
                    }
                    j10 = (j10 * 10) + ((long) i13);
                } else {
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j11--;
                    z10 = true;
                }
                i11++;
                i10++;
            }
            if (i11 == i12) {
                this.f81060a = wVar.pop();
                SegmentPool.recycle(wVar);
            } else {
                wVar.f81233b = i11;
            }
            if (z11) {
                break;
            }
        } while (this.f81060a != null);
        setSize$okio(size() - ((long) i10));
        if (i10 >= (z10 ? 2 : 1)) {
            return z10 ? j10 : -j10;
        }
        if (size() == 0) {
            throw new EOFException();
        }
        throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + SegmentedByteString.toHexString(getByte(0L)));
    }

    @NotNull
    public final Buffer readFrom(@NotNull InputStream input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        d(input, Long.MAX_VALUE, true);
        return this;
    }

    @Override // okio.e
    public void readFully(@NotNull Buffer sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (size() >= j10) {
            sink.write(this, j10);
        } else {
            sink.write(this, size());
            throw new EOFException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7 A[EDGE_INSN: B:43:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // okio.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readHexadecimalUnsignedLong() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb1
            r0 = 0
            r1 = r0
            r4 = r2
        Ld:
            okio.w r6 = r14.f81060a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            byte[] r7 = r6.f81232a
            int r8 = r6.f81233b
            int r9 = r6.f81234c
        L18:
            if (r8 >= r9) goto L93
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L27
            r11 = 57
            if (r10 > r11) goto L27
            int r11 = r10 + (-48)
            goto L3c
        L27:
            r11 = 97
            if (r10 < r11) goto L32
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L32
            int r11 = r10 + (-87)
            goto L3c
        L32:
            r11 = 65
            if (r10 < r11) goto L74
            r11 = 70
            if (r10 > r11) goto L74
            int r11 = r10 + (-55)
        L3c:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4c
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L4c:
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            okio.Buffer r0 = r0.writeHexadecimalUnsignedLong(r4)
            okio.Buffer r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.readUtf8()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L74:
            if (r0 == 0) goto L78
            r1 = 1
            goto L93
        L78:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = okio.SegmentedByteString.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L93:
            if (r8 != r9) goto L9f
            okio.w r7 = r6.pop()
            r14.f81060a = r7
            okio.SegmentPool.recycle(r6)
            goto La1
        L9f:
            r6.f81233b = r8
        La1:
            if (r1 != 0) goto La7
            okio.w r6 = r14.f81060a
            if (r6 != 0) goto Ld
        La7:
            long r1 = r14.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.setSize$okio(r1)
            return r4
        Lb1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.readHexadecimalUnsignedLong():long");
    }

    @Override // okio.e
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        w wVar = this.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        int i11 = wVar.f81234c;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = wVar.f81232a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        setSize$okio(size() - 4);
        if (i14 == i11) {
            this.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        } else {
            wVar.f81233b = i14;
        }
        return i15;
    }

    @Override // okio.e
    public int readIntLe() throws EOFException {
        return SegmentedByteString.reverseBytes(readInt());
    }

    @Override // okio.e
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        w wVar = this.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        int i11 = wVar.f81234c;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = wVar.f81232a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        setSize$okio(size() - 8);
        if (i13 == i11) {
            this.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        } else {
            wVar.f81233b = i13;
        }
        return j11;
    }

    @Override // okio.e
    public long readLongLe() throws EOFException {
        return SegmentedByteString.reverseBytes(readLong());
    }

    @Override // okio.e
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        w wVar = this.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        int i11 = wVar.f81234c;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = wVar.f81232a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        setSize$okio(size() - 2);
        if (i14 == i11) {
            this.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        } else {
            wVar.f81233b = i14;
        }
        return (short) i15;
    }

    @Override // okio.e
    public short readShortLe() throws EOFException {
        return SegmentedByteString.reverseBytes(readShort());
    }

    @Override // okio.e
    @NotNull
    public String readString(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return readString(this.f81061b, charset);
    }

    @NotNull
    public final a readUnsafe() {
        return readUnsafe$default(this, null, 1, null);
    }

    @Override // okio.e
    @NotNull
    public String readUtf8() {
        return readString(this.f81061b, kotlin.text.c.f78271b);
    }

    @Override // okio.e
    public int readUtf8CodePoint() throws EOFException {
        int i10;
        int i11;
        int i12;
        if (size() == 0) {
            throw new EOFException();
        }
        byte b10 = getByte(0L);
        if ((b10 & 128) == 0) {
            i10 = b10 & 127;
            i12 = 0;
            i11 = 1;
        } else if ((b10 & 224) == 192) {
            i10 = b10 & 31;
            i11 = 2;
            i12 = 128;
        } else if ((b10 & 240) == 224) {
            i10 = b10 & 15;
            i11 = 3;
            i12 = 2048;
        } else {
            if ((b10 & 248) != 240) {
                skip(1L);
                return com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT;
            }
            i10 = b10 & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (size() < j10) {
            throw new EOFException("size < " + i11 + ": " + size() + " (to read code point prefixed 0x" + SegmentedByteString.toHexString(b10) + ')');
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte b11 = getByte(j11);
            if ((b11 & 192) != 128) {
                skip(j11);
                return com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT;
            }
            i10 = (i10 << 6) | (b11 & com.applovin.shadow.okio.Utf8.REPLACEMENT_BYTE);
        }
        skip(j10);
        return i10 > 1114111 ? com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT : ((55296 > i10 || i10 >= 57344) && i10 >= i12) ? i10 : com.applovin.shadow.okio.Utf8.REPLACEMENT_CODE_POINT;
    }

    @Override // okio.e
    @Nullable
    public String readUtf8Line() throws EOFException {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this, jIndexOf);
        }
        if (size() != 0) {
            return readUtf8(size());
        }
        return null;
    }

    @Override // okio.e
    @NotNull
    public String readUtf8LineStrict() throws EOFException {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.e
    public boolean request(long j10) {
        return this.f81061b >= j10;
    }

    @Override // okio.e
    public void require(long j10) throws EOFException {
        if (this.f81061b < j10) {
            throw new EOFException();
        }
    }

    @Override // okio.e
    public int select(@NotNull Options options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelectPrefix$default = okio.internal.Buffer.selectPrefix$default(this, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public final void setSize$okio(long j10) {
        this.f81061b = j10;
    }

    @NotNull
    public final ByteString sha1() {
        return b(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    @NotNull
    public final ByteString sha256() {
        return b("SHA-256");
    }

    @NotNull
    public final ByteString sha512() {
        return b("SHA-512");
    }

    public final long size() {
        return this.f81061b;
    }

    @Override // okio.e
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            w wVar = this.f81060a;
            if (wVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, wVar.f81234c - wVar.f81233b);
            long j11 = iMin;
            setSize$okio(size() - j11);
            j10 -= j11;
            int i10 = wVar.f81233b + iMin;
            wVar.f81233b = i10;
            if (i10 == wVar.f81234c) {
                this.f81060a = wVar.pop();
                SegmentPool.recycle(wVar);
            }
        }
    }

    @NotNull
    public final ByteString snapshot() {
        if (size() <= 2147483647L) {
            return snapshot((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // okio.e, okio.z
    @NotNull
    public a0 timeout() {
        return a0.f81145f;
    }

    @NotNull
    public String toString() {
        return snapshot().toString();
    }

    @NotNull
    public final w writableSegment$okio(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        w wVar = this.f81060a;
        if (wVar != null) {
            Intrinsics.checkNotNull(wVar);
            w wVar2 = wVar.f81238g;
            Intrinsics.checkNotNull(wVar2);
            return (wVar2.f81234c + i10 > 8192 || !wVar2.f81236e) ? wVar2.push(SegmentPool.take()) : wVar2;
        }
        w wVarTake = SegmentPool.take();
        this.f81060a = wVarTake;
        wVarTake.f81238g = wVarTake;
        wVarTake.f81237f = wVarTake;
        return wVarTake;
    }

    @Override // okio.d
    public long writeAll(@NotNull z source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
        }
    }

    @NotNull
    public final Buffer writeTo(@NotNull OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return writeTo$default(this, out, 0L, 2, null);
    }

    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(Buffer.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (Buffer.this.size() > 0) {
                return Buffer.this.readByte() & 255;
            }
            return -1;
        }

        @NotNull
        public String toString() {
            return Buffer.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] sink, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return Buffer.this.read(sink, i10, i11);
        }
    }

    @NotNull
    public Buffer clone() {
        return copy();
    }

    @NotNull
    public final Buffer copyTo(@NotNull OutputStream out, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return copyTo$default(this, out, j10, 0L, 4, (Object) null);
    }

    @Override // okio.e
    public long indexOf(byte b10, long j10) {
        return indexOf(b10, j10, Long.MAX_VALUE);
    }

    @Override // okio.e
    public long indexOfElement(@NotNull ByteString targetBytes, long j10) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        w wVar = this.f81060a;
        if (wVar == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                wVar = wVar.f81238g;
                Intrinsics.checkNotNull(wVar);
                size -= (long) (wVar.f81234c - wVar.f81233b);
            }
            if (targetBytes.size() == 2) {
                byte b10 = targetBytes.getByte(0);
                byte b11 = targetBytes.getByte(1);
                while (size < size()) {
                    byte[] bArr = wVar.f81232a;
                    i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                    int i12 = wVar.f81234c;
                    while (i10 < i12) {
                        byte b12 = bArr[i10];
                        if (b12 == b10 || b12 == b11) {
                            i11 = wVar.f81233b;
                        } else {
                            i10++;
                        }
                    }
                    size += (long) (wVar.f81234c - wVar.f81233b);
                    wVar = wVar.f81237f;
                    Intrinsics.checkNotNull(wVar);
                    j10 = size;
                }
                return -1L;
            }
            byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
            while (size < size()) {
                byte[] bArr2 = wVar.f81232a;
                i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                int i13 = wVar.f81234c;
                while (i10 < i13) {
                    byte b13 = bArr2[i10];
                    for (byte b14 : bArrInternalArray$okio) {
                        if (b13 == b14) {
                            i11 = wVar.f81233b;
                        }
                    }
                    i10++;
                }
                size += (long) (wVar.f81234c - wVar.f81233b);
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (wVar.f81234c - wVar.f81233b)) + size;
            if (j11 > j10) {
                break;
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            size = j11;
        }
        if (targetBytes.size() == 2) {
            byte b15 = targetBytes.getByte(0);
            byte b16 = targetBytes.getByte(1);
            while (size < size()) {
                byte[] bArr3 = wVar.f81232a;
                i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                int i14 = wVar.f81234c;
                while (i10 < i14) {
                    byte b17 = bArr3[i10];
                    if (b17 == b15 || b17 == b16) {
                        i11 = wVar.f81233b;
                    } else {
                        i10++;
                    }
                }
                size += (long) (wVar.f81234c - wVar.f81233b);
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                j10 = size;
            }
            return -1L;
        }
        byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
        while (size < size()) {
            byte[] bArr4 = wVar.f81232a;
            i10 = (int) ((((long) wVar.f81233b) + j10) - size);
            int i15 = wVar.f81234c;
            while (i10 < i15) {
                byte b18 = bArr4[i10];
                for (byte b19 : bArrInternalArray$okio2) {
                    if (b18 == b19) {
                        i11 = wVar.f81233b;
                    }
                }
                i10++;
            }
            size += (long) (wVar.f81234c - wVar.f81233b);
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    @Override // okio.e
    public boolean rangeEquals(long j10, @NotNull ByteString bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (j10 < 0 || i10 < 0 || i11 < 0 || size() - j10 < i11 || bytes.size() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (getByte(((long) i12) + j10) != bytes.getByte(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final a readAndWriteUnsafe(@NotNull a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return okio.internal.Buffer.commonReadAndWriteUnsafe(this, unsafeCursor);
    }

    @Override // okio.e
    @NotNull
    public byte[] readByteArray(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.e
    @NotNull
    public ByteString readByteString(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        if (j10 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new ByteString(readByteArray(j10));
        }
        ByteString byteStringSnapshot = snapshot((int) j10);
        skip(j10);
        return byteStringSnapshot;
    }

    @NotNull
    public final Buffer readFrom(@NotNull InputStream input, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        if (j10 >= 0) {
            d(input, j10, false);
            return this;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }

    @Override // okio.e
    @NotNull
    public String readString(long j10, @NotNull Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.f81061b < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        w wVar = this.f81060a;
        Intrinsics.checkNotNull(wVar);
        int i10 = wVar.f81233b;
        if (((long) i10) + j10 > wVar.f81234c) {
            return new String(readByteArray(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(wVar.f81232a, i10, i11, charset);
        int i12 = wVar.f81233b + i11;
        wVar.f81233b = i12;
        this.f81061b -= j10;
        if (i12 == wVar.f81234c) {
            this.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        }
        return str;
    }

    @NotNull
    public final a readUnsafe(@NotNull a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return okio.internal.Buffer.commonReadUnsafe(this, unsafeCursor);
    }

    @Override // okio.e
    @NotNull
    public String readUtf8(long j10) throws EOFException {
        return readString(j10, kotlin.text.c.f78271b);
    }

    @Override // okio.e
    @NotNull
    public String readUtf8LineStrict(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jIndexOf = indexOf((byte) 10, 0L, j11);
        if (jIndexOf != -1) {
            return okio.internal.Buffer.readUtf8Line(this, jIndexOf);
        }
        if (j11 < size() && getByte(j11 - 1) == 13 && getByte(j11) == 10) {
            return okio.internal.Buffer.readUtf8Line(this, j11);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j10) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // okio.d
    @NotNull
    public Buffer writeByte(int i10) {
        w wVarWritableSegment$okio = writableSegment$okio(1);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c;
        wVarWritableSegment$okio.f81234c = i11 + 1;
        bArr[i11] = (byte) i10;
        setSize$okio(size() + 1);
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer writeDecimalLong(long j10) {
        boolean z10;
        if (j10 == 0) {
            return writeByte(48);
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return writeUtf8("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 >= 100000000) {
            i10 = j10 < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? j10 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j10 < 1000000000 ? 9 : 10 : j10 < 100000000000L ? 11 : 12 : j10 < 1000000000000000L ? j10 < 10000000000000L ? 13 : j10 < 100000000000000L ? 14 : 15 : j10 < 100000000000000000L ? j10 < 10000000000000000L ? 16 : 17 : j10 < 1000000000000000000L ? 18 : 19;
        } else if (j10 >= WorkRequest.MIN_BACKOFF_MILLIS) {
            i10 = j10 < 1000000 ? j10 < 100000 ? 5 : 6 : j10 < 10000000 ? 7 : 8;
        } else if (j10 >= 100) {
            i10 = j10 < 1000 ? 3 : 4;
        } else if (j10 >= 10) {
            i10 = 2;
        }
        if (z10) {
            i10++;
        }
        w wVarWritableSegment$okio = writableSegment$okio(i10);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = okio.internal.Buffer.getHEX_DIGIT_BYTES()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        wVarWritableSegment$okio.f81234c += i10;
        setSize$okio(size() + ((long) i10));
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer writeHexadecimalUnsignedLong(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        w wVarWritableSegment$okio = writableSegment$okio(i10);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = okio.internal.Buffer.getHEX_DIGIT_BYTES()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        wVarWritableSegment$okio.f81234c += i10;
        setSize$okio(size() + ((long) i10));
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer writeInt(int i10) {
        w wVarWritableSegment$okio = writableSegment$okio(4);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        wVarWritableSegment$okio.f81234c = i11 + 4;
        setSize$okio(size() + 4);
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer writeIntLe(int i10) {
        return writeInt(SegmentedByteString.reverseBytes(i10));
    }

    @Override // okio.d
    @NotNull
    public Buffer writeLong(long j10) {
        w wVarWritableSegment$okio = writableSegment$okio(8);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i10 = wVarWritableSegment$okio.f81234c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        wVarWritableSegment$okio.f81234c = i10 + 8;
        setSize$okio(size() + 8);
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer writeLongLe(long j10) {
        return writeLong(SegmentedByteString.reverseBytes(j10));
    }

    @Override // okio.d
    @NotNull
    public Buffer writeShort(int i10) {
        w wVarWritableSegment$okio = writableSegment$okio(2);
        byte[] bArr = wVarWritableSegment$okio.f81232a;
        int i11 = wVarWritableSegment$okio.f81234c;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        wVarWritableSegment$okio.f81234c = i11 + 2;
        setSize$okio(size() + 2);
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer writeShortLe(int i10) {
        return writeShort((int) SegmentedByteString.reverseBytes((short) i10));
    }

    @NotNull
    public final Buffer writeTo(@NotNull OutputStream out, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        SegmentedByteString.checkOffsetAndCount(this.f81061b, 0L, j10);
        w wVar = this.f81060a;
        while (j10 > 0) {
            Intrinsics.checkNotNull(wVar);
            int iMin = (int) Math.min(j10, wVar.f81234c - wVar.f81233b);
            out.write(wVar.f81232a, wVar.f81233b, iMin);
            int i10 = wVar.f81233b + iMin;
            wVar.f81233b = i10;
            long j11 = iMin;
            this.f81061b -= j11;
            j10 -= j11;
            if (i10 == wVar.f81234c) {
                w wVarPop = wVar.pop();
                this.f81060a = wVarPop;
                SegmentPool.recycle(wVar);
                wVar = wVarPop;
            }
        }
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer writeUtf8CodePoint(int i10) {
        if (i10 < 128) {
            writeByte(i10);
        } else if (i10 < 2048) {
            w wVarWritableSegment$okio = writableSegment$okio(2);
            byte[] bArr = wVarWritableSegment$okio.f81232a;
            int i11 = wVarWritableSegment$okio.f81234c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            wVarWritableSegment$okio.f81234c = i11 + 2;
            setSize$okio(size() + 2);
        } else if (55296 <= i10 && i10 < 57344) {
            writeByte(63);
        } else if (i10 < 65536) {
            w wVarWritableSegment$okio2 = writableSegment$okio(3);
            byte[] bArr2 = wVarWritableSegment$okio2.f81232a;
            int i12 = wVarWritableSegment$okio2.f81234c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            wVarWritableSegment$okio2.f81234c = i12 + 3;
            setSize$okio(size() + 3);
        } else {
            if (i10 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + SegmentedByteString.toHexString(i10));
            }
            w wVarWritableSegment$okio3 = writableSegment$okio(4);
            byte[] bArr3 = wVarWritableSegment$okio3.f81232a;
            int i13 = wVarWritableSegment$okio3.f81234c;
            bArr3[i13] = (byte) ((i10 >> 18) | 240);
            bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
            bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
            bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
            wVarWritableSegment$okio3.f81234c = i13 + 4;
            setSize$okio(size() + 4);
        }
        return this;
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return buffer.copyTo(buffer2, j10, j11);
    }

    @NotNull
    public final Buffer copyTo(@NotNull OutputStream out, long j10, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        SegmentedByteString.checkOffsetAndCount(this.f81061b, j10, j11);
        if (j11 == 0) {
            return this;
        }
        w wVar = this.f81060a;
        while (true) {
            Intrinsics.checkNotNull(wVar);
            int i10 = wVar.f81234c;
            int i11 = wVar.f81233b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            wVar = wVar.f81237f;
        }
        while (j11 > 0) {
            Intrinsics.checkNotNull(wVar);
            int i12 = (int) (((long) wVar.f81233b) + j10);
            int iMin = (int) Math.min(wVar.f81234c - i12, j11);
            out.write(wVar.f81232a, i12, iMin);
            j11 -= (long) iMin;
            wVar = wVar.f81237f;
            j10 = 0;
        }
        return this;
    }

    @Override // okio.e
    public long indexOf(@NotNull ByteString bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return indexOf(bytes, 0L);
    }

    @Override // okio.d
    @NotNull
    public Buffer writeString(@NotNull String string, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return writeString(string, 0, string.length(), charset);
    }

    @Override // okio.d
    @NotNull
    public Buffer writeUtf8(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return writeUtf8(string, 0, string.length());
    }

    public static /* synthetic */ Buffer copyTo$default(Buffer buffer, Buffer buffer2, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return buffer.copyTo(buffer2, j10);
    }

    @Override // okio.e
    public long indexOf(byte b10, long j10, long j11) {
        w wVar;
        int i10;
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > size()) {
            j11 = size();
        }
        if (j10 == j11 || (wVar = this.f81060a) == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                wVar = wVar.f81238g;
                Intrinsics.checkNotNull(wVar);
                size -= (long) (wVar.f81234c - wVar.f81233b);
            }
            while (size < j11) {
                byte[] bArr = wVar.f81232a;
                int iMin = (int) Math.min(wVar.f81234c, (((long) wVar.f81233b) + j11) - size);
                i10 = (int) ((((long) wVar.f81233b) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (wVar.f81234c - wVar.f81233b);
                wVar = wVar.f81237f;
                Intrinsics.checkNotNull(wVar);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (wVar.f81234c - wVar.f81233b)) + size;
            if (j12 > j10) {
                break;
            }
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = wVar.f81232a;
            int iMin2 = (int) Math.min(wVar.f81234c, (((long) wVar.f81233b) + j11) - size);
            i10 = (int) ((((long) wVar.f81233b) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (wVar.f81234c - wVar.f81233b);
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - wVar.f81233b)) + size;
    }

    @Override // okio.e
    @Nullable
    public <T> T select(@NotNull TypedOptions<T> options) throws IOException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelect = select(options.getOptions$okio());
        if (iSelect == -1) {
            return null;
        }
        return options.get(iSelect);
    }

    @NotNull
    public final ByteString snapshot(int i10) {
        if (i10 == 0) {
            return ByteString.f81072e;
        }
        SegmentedByteString.checkOffsetAndCount(size(), 0L, i10);
        w wVar = this.f81060a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.checkNotNull(wVar);
            int i14 = wVar.f81234c;
            int i15 = wVar.f81233b;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                wVar = wVar.f81237f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        w wVar2 = this.f81060a;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.checkNotNull(wVar2);
            bArr[i16] = wVar2.f81232a;
            i11 += wVar2.f81234c - wVar2.f81233b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = wVar2.f81233b;
            wVar2.f81235d = true;
            i16++;
            wVar2 = wVar2.f81237f;
        }
        return new C4168SegmentedByteString(bArr, iArr);
    }

    @Override // okio.d
    @NotNull
    public Buffer writeUtf8(@NotNull String string, int i10, int i11) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 >= i10) {
            if (i11 > string.length()) {
                throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
            }
            while (i10 < i11) {
                char cCharAt2 = string.charAt(i10);
                if (cCharAt2 < 128) {
                    w wVarWritableSegment$okio = writableSegment$okio(1);
                    byte[] bArr = wVarWritableSegment$okio.f81232a;
                    int i12 = wVarWritableSegment$okio.f81234c - i10;
                    int iMin = Math.min(i11, 8192 - i12);
                    int i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt2;
                    while (true) {
                        i10 = i13;
                        if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                            break;
                        }
                        i13 = i10 + 1;
                        bArr[i10 + i12] = (byte) cCharAt;
                    }
                    int i14 = wVarWritableSegment$okio.f81234c;
                    int i15 = (i12 + i10) - i14;
                    wVarWritableSegment$okio.f81234c = i14 + i15;
                    setSize$okio(size() + ((long) i15));
                } else {
                    if (cCharAt2 < 2048) {
                        w wVarWritableSegment$okio2 = writableSegment$okio(2);
                        byte[] bArr2 = wVarWritableSegment$okio2.f81232a;
                        int i16 = wVarWritableSegment$okio2.f81234c;
                        bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                        bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                        wVarWritableSegment$okio2.f81234c = i16 + 2;
                        setSize$okio(size() + 2);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i17 = i10 + 1;
                        char cCharAt3 = i17 < i11 ? string.charAt(i17) : (char) 0;
                        if (cCharAt2 <= 56319 && 56320 <= cCharAt3 && cCharAt3 < 57344) {
                            int i18 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                            w wVarWritableSegment$okio3 = writableSegment$okio(4);
                            byte[] bArr3 = wVarWritableSegment$okio3.f81232a;
                            int i19 = wVarWritableSegment$okio3.f81234c;
                            bArr3[i19] = (byte) ((i18 >> 18) | 240);
                            bArr3[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                            bArr3[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                            bArr3[i19 + 3] = (byte) ((i18 & 63) | 128);
                            wVarWritableSegment$okio3.f81234c = i19 + 4;
                            setSize$okio(size() + 4);
                            i10 += 2;
                        } else {
                            writeByte(63);
                            i10 = i17;
                        }
                    } else {
                        w wVarWritableSegment$okio4 = writableSegment$okio(3);
                        byte[] bArr4 = wVarWritableSegment$okio4.f81232a;
                        int i20 = wVarWritableSegment$okio4.f81234c;
                        bArr4[i20] = (byte) ((cCharAt2 >> '\f') | 224);
                        bArr4[i20 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                        bArr4[i20 + 2] = (byte) ((cCharAt2 & '?') | 128);
                        wVarWritableSegment$okio4.f81234c = i20 + 3;
                        setSize$okio(size() + 3);
                    }
                    i10++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
    }

    @Override // okio.e
    public void readFully(@NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // okio.d
    @NotNull
    public Buffer writeString(@NotNull String string, int i10, int i11, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 >= i10) {
            if (i11 <= string.length()) {
                if (Intrinsics.areEqual(charset, kotlin.text.c.f78271b)) {
                    return writeUtf8(string, i10, i11);
                }
                String strSubstring = string.substring(i10, i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                byte[] bytes = strSubstring.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return write(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            w wVarWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i10, 8192 - wVarWritableSegment$okio.f81234c);
            source.get(wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c, iMin);
            i10 -= iMin;
            wVarWritableSegment$okio.f81234c += iMin;
        }
        this.f81061b += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.e
    public int read(@NotNull byte[] sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return read(sink, 0, sink.length);
    }

    @Override // okio.e
    public int read(@NotNull byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        SegmentedByteString.checkOffsetAndCount(sink.length, i10, i11);
        w wVar = this.f81060a;
        if (wVar == null) {
            return -1;
        }
        int iMin = Math.min(i11, wVar.f81234c - wVar.f81233b);
        byte[] bArr = wVar.f81232a;
        int i12 = wVar.f81233b;
        kotlin.collections.n.copyInto(bArr, sink, i10, i12, i12 + iMin);
        wVar.f81233b += iMin;
        setSize$okio(size() - ((long) iMin));
        if (wVar.f81233b == wVar.f81234c) {
            this.f81060a = wVar.pop();
            SegmentPool.recycle(wVar);
        }
        return iMin;
    }

    @NotNull
    public final Buffer copyTo(@NotNull Buffer out, long j10) {
        Intrinsics.checkNotNullParameter(out, "out");
        return copyTo(out, j10, this.f81061b - j10);
    }

    @Override // okio.d
    @NotNull
    public Buffer write(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    @NotNull
    public final Buffer copyTo(@NotNull Buffer out, long j10, long j11) {
        Intrinsics.checkNotNullParameter(out, "out");
        SegmentedByteString.checkOffsetAndCount(size(), j10, j11);
        if (j11 != 0) {
            out.setSize$okio(out.size() + j11);
            w wVar = this.f81060a;
            while (true) {
                Intrinsics.checkNotNull(wVar);
                int i10 = wVar.f81234c;
                int i11 = wVar.f81233b;
                if (j10 < i10 - i11) {
                    break;
                }
                j10 -= (long) (i10 - i11);
                wVar = wVar.f81237f;
            }
            while (j11 > 0) {
                Intrinsics.checkNotNull(wVar);
                w wVarSharedCopy = wVar.sharedCopy();
                int i12 = wVarSharedCopy.f81233b + ((int) j10);
                wVarSharedCopy.f81233b = i12;
                wVarSharedCopy.f81234c = Math.min(i12 + ((int) j11), wVarSharedCopy.f81234c);
                w wVar2 = out.f81060a;
                if (wVar2 == null) {
                    wVarSharedCopy.f81238g = wVarSharedCopy;
                    wVarSharedCopy.f81237f = wVarSharedCopy;
                    out.f81060a = wVarSharedCopy;
                } else {
                    Intrinsics.checkNotNull(wVar2);
                    w wVar3 = wVar2.f81238g;
                    Intrinsics.checkNotNull(wVar3);
                    wVar3.push(wVarSharedCopy);
                }
                j11 -= (long) (wVarSharedCopy.f81234c - wVarSharedCopy.f81233b);
                wVar = wVar.f81237f;
                j10 = 0;
            }
        }
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer write(@NotNull ByteString byteString, int i10, int i11) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(this, i10, i11);
        return this;
    }

    @Override // okio.d
    @NotNull
    public Buffer write(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return write(source, 0, source.length);
    }

    @Override // okio.d
    @NotNull
    public Buffer write(@NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = i11;
        SegmentedByteString.checkOffsetAndCount(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            w wVarWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i12 - i10, 8192 - wVarWritableSegment$okio.f81234c);
            int i13 = i10 + iMin;
            kotlin.collections.n.copyInto(source, wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c, i10, i13);
            wVarWritableSegment$okio.f81234c += iMin;
            i10 = i13;
        }
        setSize$okio(size() + j10);
        return this;
    }

    @Override // okio.e, okio.z
    public long read(@NotNull Buffer sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j10 > size()) {
            j10 = size();
        }
        sink.write(this, j10);
        return j10;
    }

    @Override // okio.d
    @NotNull
    public Buffer write(@NotNull z source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        while (j10 > 0) {
            long j11 = source.read(this, j10);
            if (j11 == -1) {
                throw new EOFException();
            }
            j10 -= j11;
        }
        return this;
    }

    @Override // okio.e
    public long indexOf(@NotNull ByteString bytes, long j10) throws IOException {
        int i10;
        long j11 = j10;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j11 >= 0) {
            w wVar = this.f81060a;
            if (wVar != null) {
                if (size() - j11 < j11) {
                    size = size();
                    while (size > j11) {
                        wVar = wVar.f81238g;
                        Intrinsics.checkNotNull(wVar);
                        size -= (long) (wVar.f81234c - wVar.f81233b);
                    }
                    byte[] bArrInternalArray$okio = bytes.internalArray$okio();
                    byte b10 = bArrInternalArray$okio[0];
                    int size2 = bytes.size();
                    long size3 = (size() - ((long) size2)) + 1;
                    while (size < size3) {
                        byte[] bArr = wVar.f81232a;
                        long j12 = size3;
                        int iMin = (int) Math.min(wVar.f81234c, (((long) wVar.f81233b) + size3) - size);
                        i10 = (int) ((((long) wVar.f81233b) + j11) - size);
                        while (i10 < iMin) {
                            if (bArr[i10] == b10 && okio.internal.Buffer.rangeEquals(wVar, i10 + 1, bArrInternalArray$okio, 1, size2)) {
                                return ((long) (i10 - wVar.f81233b)) + size;
                            }
                            i10++;
                        }
                        size += (long) (wVar.f81234c - wVar.f81233b);
                        wVar = wVar.f81237f;
                        Intrinsics.checkNotNull(wVar);
                        j11 = size;
                        size3 = j12;
                    }
                } else {
                    while (true) {
                        long j13 = ((long) (wVar.f81234c - wVar.f81233b)) + size;
                        if (j13 > j11) {
                            break;
                        }
                        wVar = wVar.f81237f;
                        Intrinsics.checkNotNull(wVar);
                        size = j13;
                    }
                    byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
                    byte b11 = bArrInternalArray$okio2[0];
                    int size4 = bytes.size();
                    long size5 = (size() - ((long) size4)) + 1;
                    while (size < size5) {
                        byte[] bArr2 = wVar.f81232a;
                        int iMin2 = (int) Math.min(wVar.f81234c, (((long) wVar.f81233b) + size5) - size);
                        i10 = (int) ((((long) wVar.f81233b) + j11) - size);
                        while (i10 < iMin2) {
                            if (bArr2[i10] == b11 && okio.internal.Buffer.rangeEquals(wVar, i10 + 1, bArrInternalArray$okio2, 1, size4)) {
                                return ((long) (i10 - wVar.f81233b)) + size;
                            }
                            i10++;
                        }
                        size += (long) (wVar.f81234c - wVar.f81233b);
                        wVar = wVar.f81237f;
                        Intrinsics.checkNotNull(wVar);
                        j11 = size;
                    }
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
    }

    @Override // okio.d, okio.x
    public void write(@NotNull Buffer source, long j10) {
        w wVar;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != this) {
            SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j10);
            while (j10 > 0) {
                w wVar2 = source.f81060a;
                Intrinsics.checkNotNull(wVar2);
                int i10 = wVar2.f81234c;
                Intrinsics.checkNotNull(source.f81060a);
                if (j10 < i10 - r1.f81233b) {
                    w wVar3 = this.f81060a;
                    if (wVar3 != null) {
                        Intrinsics.checkNotNull(wVar3);
                        wVar = wVar3.f81238g;
                    } else {
                        wVar = null;
                    }
                    if (wVar != null && wVar.f81236e) {
                        if ((((long) wVar.f81234c) + j10) - ((long) (wVar.f81235d ? 0 : wVar.f81233b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            w wVar4 = source.f81060a;
                            Intrinsics.checkNotNull(wVar4);
                            wVar4.writeTo(wVar, (int) j10);
                            source.setSize$okio(source.size() - j10);
                            setSize$okio(size() + j10);
                            return;
                        }
                    }
                    w wVar5 = source.f81060a;
                    Intrinsics.checkNotNull(wVar5);
                    source.f81060a = wVar5.split((int) j10);
                }
                w wVar6 = source.f81060a;
                Intrinsics.checkNotNull(wVar6);
                long j11 = wVar6.f81234c - wVar6.f81233b;
                source.f81060a = wVar6.pop();
                w wVar7 = this.f81060a;
                if (wVar7 == null) {
                    this.f81060a = wVar6;
                    wVar6.f81238g = wVar6;
                    wVar6.f81237f = wVar6;
                } else {
                    Intrinsics.checkNotNull(wVar7);
                    w wVar8 = wVar7.f81238g;
                    Intrinsics.checkNotNull(wVar8);
                    wVar8.push(wVar6).compact();
                }
                source.setSize$okio(source.size() - j11);
                setSize$okio(size() + j11);
                j10 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }
}
