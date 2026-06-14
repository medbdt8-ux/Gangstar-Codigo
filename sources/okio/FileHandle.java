package okio;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class FileHandle implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f81075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f81076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f81077c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReentrantLock f81078e = _JvmPlatformKt.newLock();

    private static final class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileHandle f81079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f81080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f81081c;

        public a(@NotNull FileHandle fileHandle, long j10) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.f81079a = fileHandle;
            this.f81080b = j10;
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f81081c) {
                return;
            }
            this.f81081c = true;
            ReentrantLock lock = this.f81079a.getLock();
            lock.lock();
            try {
                FileHandle fileHandle = this.f81079a;
                fileHandle.f81077c--;
                if (this.f81079a.f81077c == 0 && this.f81079a.f81076b) {
                    kotlin.m mVar = kotlin.m.f77947a;
                    lock.unlock();
                    this.f81079a.d();
                }
            } finally {
                lock.unlock();
            }
        }

        @Override // okio.x, java.io.Flushable
        public void flush() {
            if (this.f81081c) {
                throw new IllegalStateException("closed");
            }
            this.f81079a.h();
        }

        public final boolean getClosed() {
            return this.f81081c;
        }

        @NotNull
        public final FileHandle getFileHandle() {
            return this.f81079a;
        }

        public final long getPosition() {
            return this.f81080b;
        }

        public final void setClosed(boolean z10) {
            this.f81081c = z10;
        }

        public final void setPosition(long j10) {
            this.f81080b = j10;
        }

        @Override // okio.x
        @NotNull
        public a0 timeout() {
            return a0.f81145f;
        }

        @Override // okio.x
        public void write(@NotNull Buffer source, long j10) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f81081c) {
                throw new IllegalStateException("closed");
            }
            this.f81079a.n(this.f81080b, source, j10);
            this.f81080b += j10;
        }
    }

    private static final class b implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileHandle f81082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f81083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f81084c;

        public b(@NotNull FileHandle fileHandle, long j10) {
            Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
            this.f81082a = fileHandle;
            this.f81083b = j10;
        }

        @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f81084c) {
                return;
            }
            this.f81084c = true;
            ReentrantLock lock = this.f81082a.getLock();
            lock.lock();
            try {
                FileHandle fileHandle = this.f81082a;
                fileHandle.f81077c--;
                if (this.f81082a.f81077c == 0 && this.f81082a.f81076b) {
                    kotlin.m mVar = kotlin.m.f77947a;
                    lock.unlock();
                    this.f81082a.d();
                }
            } finally {
                lock.unlock();
            }
        }

        public final boolean getClosed() {
            return this.f81084c;
        }

        @NotNull
        public final FileHandle getFileHandle() {
            return this.f81082a;
        }

        public final long getPosition() {
            return this.f81083b;
        }

        @Override // okio.z
        public long read(@NotNull Buffer sink, long j10) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.f81084c) {
                throw new IllegalStateException("closed");
            }
            long jM = this.f81082a.m(this.f81083b, sink, j10);
            if (jM != -1) {
                this.f81083b += jM;
            }
            return jM;
        }

        public final void setClosed(boolean z10) {
            this.f81084c = z10;
        }

        public final void setPosition(long j10) {
            this.f81083b = j10;
        }

        @Override // okio.z
        @NotNull
        public a0 timeout() {
            return a0.f81145f;
        }
    }

    public FileHandle(boolean z10) {
        this.f81075a = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long m(long j10, Buffer buffer, long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        long j12 = j11 + j10;
        long j13 = j10;
        while (true) {
            if (j13 >= j12) {
                break;
            }
            w wVarWritableSegment$okio = buffer.writableSegment$okio(1);
            int i10 = i(j13, wVarWritableSegment$okio.f81232a, wVarWritableSegment$okio.f81234c, (int) Math.min(j12 - j13, 8192 - r7));
            if (i10 == -1) {
                if (wVarWritableSegment$okio.f81233b == wVarWritableSegment$okio.f81234c) {
                    buffer.f81060a = wVarWritableSegment$okio.pop();
                    SegmentPool.recycle(wVarWritableSegment$okio);
                }
                if (j10 == j13) {
                    return -1L;
                }
            } else {
                wVarWritableSegment$okio.f81234c += i10;
                long j14 = i10;
                j13 += j14;
                buffer.setSize$okio(buffer.size() + j14);
            }
        }
        return j13 - j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(long j10, Buffer buffer, long j11) {
        SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, j11);
        long j12 = j11 + j10;
        while (j10 < j12) {
            w wVar = buffer.f81060a;
            Intrinsics.checkNotNull(wVar);
            int iMin = (int) Math.min(j12 - j10, wVar.f81234c - wVar.f81233b);
            l(j10, wVar.f81232a, wVar.f81233b, iMin);
            wVar.f81233b += iMin;
            long j13 = iMin;
            j10 += j13;
            buffer.setSize$okio(buffer.size() - j13);
            if (wVar.f81233b == wVar.f81234c) {
                buffer.f81060a = wVar.pop();
                SegmentPool.recycle(wVar);
            }
        }
    }

    public static /* synthetic */ x sink$default(FileHandle fileHandle, long j10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return fileHandle.sink(j10);
    }

    public static /* synthetic */ z source$default(FileHandle fileHandle, long j10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: source");
        }
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return fileHandle.source(j10);
    }

    @NotNull
    public final x appendingSink() throws IOException {
        return sink(size());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (this.f81076b) {
                return;
            }
            this.f81076b = true;
            if (this.f81077c != 0) {
                return;
            }
            kotlin.m mVar = kotlin.m.f77947a;
            reentrantLock.unlock();
            d();
        } finally {
            reentrantLock.unlock();
        }
    }

    protected abstract void d();

    public final void flush() throws IOException {
        if (!this.f81075a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (this.f81076b) {
                throw new IllegalStateException("closed");
            }
            kotlin.m mVar = kotlin.m.f77947a;
            reentrantLock.unlock();
            h();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public final ReentrantLock getLock() {
        return this.f81078e;
    }

    public final boolean getReadWrite() {
        return this.f81075a;
    }

    protected abstract void h();

    protected abstract int i(long j10, byte[] bArr, int i10, int i11);

    protected abstract void j(long j10);

    protected abstract long k();

    protected abstract void l(long j10, byte[] bArr, int i10, int i11);

    public final long position(@NotNull z source) throws IOException {
        long size;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof RealBufferedSource) {
            RealBufferedSource realBufferedSource = (RealBufferedSource) source;
            size = realBufferedSource.f81116b.size();
            source = realBufferedSource.f81115a;
        } else {
            size = 0;
        }
        if (!(source instanceof b) || ((b) source).getFileHandle() != this) {
            throw new IllegalArgumentException("source was not created by this FileHandle");
        }
        b bVar = (b) source;
        if (bVar.getClosed()) {
            throw new IllegalStateException("closed");
        }
        return bVar.getPosition() - size;
    }

    public final int read(long j10, @NotNull byte[] array, int i10, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(array, "array");
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (this.f81076b) {
                throw new IllegalStateException("closed");
            }
            kotlin.m mVar = kotlin.m.f77947a;
            reentrantLock.unlock();
            return i(j10, array, i10, i11);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void reposition(@NotNull z source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!(source instanceof RealBufferedSource)) {
            if (!(source instanceof b) || ((b) source).getFileHandle() != this) {
                throw new IllegalArgumentException("source was not created by this FileHandle");
            }
            b bVar = (b) source;
            if (bVar.getClosed()) {
                throw new IllegalStateException("closed");
            }
            bVar.setPosition(j10);
            return;
        }
        RealBufferedSource realBufferedSource = (RealBufferedSource) source;
        z zVar = realBufferedSource.f81115a;
        if (!(zVar instanceof b) || ((b) zVar).getFileHandle() != this) {
            throw new IllegalArgumentException("source was not created by this FileHandle");
        }
        b bVar2 = (b) zVar;
        if (bVar2.getClosed()) {
            throw new IllegalStateException("closed");
        }
        long size = realBufferedSource.f81116b.size();
        long position = j10 - (bVar2.getPosition() - size);
        if (0 <= position && position < size) {
            realBufferedSource.skip(position);
        } else {
            realBufferedSource.f81116b.clear();
            bVar2.setPosition(j10);
        }
    }

    public final void resize(long j10) throws IOException {
        if (!this.f81075a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (this.f81076b) {
                throw new IllegalStateException("closed");
            }
            kotlin.m mVar = kotlin.m.f77947a;
            reentrantLock.unlock();
            j(j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public final x sink(long j10) throws IOException {
        if (!this.f81075a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (this.f81076b) {
                throw new IllegalStateException("closed");
            }
            this.f81077c++;
            reentrantLock.unlock();
            return new a(this, j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() throws IOException {
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (this.f81076b) {
                throw new IllegalStateException("closed");
            }
            kotlin.m mVar = kotlin.m.f77947a;
            reentrantLock.unlock();
            return k();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @NotNull
    public final z source(long j10) throws IOException {
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (this.f81076b) {
                throw new IllegalStateException("closed");
            }
            this.f81077c++;
            reentrantLock.unlock();
            return new b(this, j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void write(long j10, @NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (!this.f81075a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (this.f81076b) {
                throw new IllegalStateException("closed");
            }
            kotlin.m mVar = kotlin.m.f77947a;
            reentrantLock.unlock();
            l(j10, array, i10, i11);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long read(long j10, @NotNull Buffer sink, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        ReentrantLock reentrantLock = this.f81078e;
        reentrantLock.lock();
        try {
            if (!this.f81076b) {
                kotlin.m mVar = kotlin.m.f77947a;
                reentrantLock.unlock();
                return m(j10, sink, j11);
            }
            throw new IllegalStateException("closed");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long position(@NotNull x sink) throws IOException {
        long size;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (sink instanceof RealBufferedSink) {
            RealBufferedSink realBufferedSink = (RealBufferedSink) sink;
            size = realBufferedSink.f81112b.size();
            sink = realBufferedSink.f81111a;
        } else {
            size = 0;
        }
        if ((sink instanceof a) && ((a) sink).getFileHandle() == this) {
            a aVar = (a) sink;
            if (!aVar.getClosed()) {
                return aVar.getPosition() + size;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException("sink was not created by this FileHandle");
    }

    public final void write(long j10, @NotNull Buffer source, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f81075a) {
            ReentrantLock reentrantLock = this.f81078e;
            reentrantLock.lock();
            try {
                if (!this.f81076b) {
                    kotlin.m mVar = kotlin.m.f77947a;
                    reentrantLock.unlock();
                    n(j10, source, j11);
                    return;
                }
                throw new IllegalStateException("closed");
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        throw new IllegalStateException("file handle is read-only");
    }

    public final void reposition(@NotNull x sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (sink instanceof RealBufferedSink) {
            RealBufferedSink realBufferedSink = (RealBufferedSink) sink;
            x xVar = realBufferedSink.f81111a;
            if ((xVar instanceof a) && ((a) xVar).getFileHandle() == this) {
                a aVar = (a) xVar;
                if (!aVar.getClosed()) {
                    realBufferedSink.emit();
                    aVar.setPosition(j10);
                    return;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException("sink was not created by this FileHandle");
        }
        if ((sink instanceof a) && ((a) sink).getFileHandle() == this) {
            a aVar2 = (a) sink;
            if (!aVar2.getClosed()) {
                aVar2.setPosition(j10);
                return;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException("sink was not created by this FileHandle");
    }
}
