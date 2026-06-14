package com.singular.sdk.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.ironsource.C3411b4;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class QueueFile implements Closeable, Iterable<byte[]> {
    static final int INITIAL_LENGTH = 4096;
    private static final int VERSIONED_HEADER = -2147483647;
    private static final byte[] ZEROES = new byte[4096];
    private final byte[] buffer;
    boolean closed;
    int elementCount;
    final File file;
    long fileLength;
    Element first;
    int headerLength;
    private Element last;
    int modCount = 0;
    final RandomAccessFile raf;
    boolean versioned;
    private final boolean zero;

    public static final class Builder {
        final File file;
        boolean zero = true;
        boolean forceLegacy = false;

        public Builder(File file) {
            if (file == null) {
                throw new NullPointerException("file == null");
            }
            this.file = file;
        }

        public QueueFile build() throws IOException {
            return new QueueFile(this.file, QueueFile.initializeFromFile(this.file, this.forceLegacy), this.zero, this.forceLegacy);
        }

        public Builder forceLegacy(boolean z10) {
            this.forceLegacy = z10;
            return this;
        }

        public Builder zero(boolean z10) {
            this.zero = z10;
            return this;
        }
    }

    static class Element {
        static final int HEADER_LENGTH = 4;
        static final Element NULL = new Element(0, 0);
        final int length;
        final long position;

        Element(long j10, int i10) {
            this.position = j10;
            this.length = i10;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position=" + this.position + ", length=" + this.length + C3411b4.j.f36702e;
        }
    }

    private final class ElementIterator implements Iterator<byte[]> {
        int expectedModCount;
        int nextElementIndex = 0;
        private long nextElementPosition;

        ElementIterator() {
            this.nextElementPosition = QueueFile.this.first.position;
            this.expectedModCount = QueueFile.this.modCount;
        }

        private void checkForComodification() {
            if (QueueFile.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (QueueFile.this.closed) {
                throw new IllegalStateException("closed");
            }
            checkForComodification();
            return this.nextElementIndex != QueueFile.this.elementCount;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkForComodification();
            if (QueueFile.this.isEmpty()) {
                throw new NoSuchElementException();
            }
            if (this.nextElementIndex != 1) {
                throw new UnsupportedOperationException("Removal is only permitted from the head.");
            }
            try {
                QueueFile.this.remove();
                this.expectedModCount = QueueFile.this.modCount;
                this.nextElementIndex--;
            } catch (IOException e10) {
                throw new RuntimeException("todo: throw a proper error", e10);
            }
        }

        @Override // java.util.Iterator
        public byte[] next() {
            if (QueueFile.this.closed) {
                throw new IllegalStateException("closed");
            }
            checkForComodification();
            if (QueueFile.this.isEmpty()) {
                throw new NoSuchElementException();
            }
            int i10 = this.nextElementIndex;
            QueueFile queueFile = QueueFile.this;
            if (i10 >= queueFile.elementCount) {
                throw new NoSuchElementException();
            }
            try {
                Element element = queueFile.readElement(this.nextElementPosition);
                byte[] bArr = new byte[element.length];
                long jWrapPosition = QueueFile.this.wrapPosition(element.position + 4);
                this.nextElementPosition = jWrapPosition;
                QueueFile.this.ringRead(jWrapPosition, bArr, 0, element.length);
                this.nextElementPosition = QueueFile.this.wrapPosition(element.position + 4 + ((long) element.length));
                this.nextElementIndex++;
                return bArr;
            } catch (IOException e10) {
                throw new RuntimeException("todo: throw a proper error", e10);
            }
        }
    }

    QueueFile(File file, RandomAccessFile randomAccessFile, boolean z10, boolean z11) throws IOException {
        long j10;
        long j11;
        byte[] bArr = new byte[32];
        this.buffer = bArr;
        this.file = file;
        this.raf = randomAccessFile;
        this.zero = z10;
        randomAccessFile.seek(0L);
        randomAccessFile.readFully(bArr);
        boolean z12 = (z11 || (bArr[0] & 128) == 0) ? false : true;
        this.versioned = z12;
        if (z12) {
            this.headerLength = 32;
            int i10 = readInt(bArr, 0) & Integer.MAX_VALUE;
            if (i10 != 1) {
                throw new IOException("Unable to read version " + i10 + " format. Supported versions are 1 and legacy.");
            }
            this.fileLength = readLong(bArr, 4);
            this.elementCount = readInt(bArr, 12);
            j10 = readLong(bArr, 16);
            j11 = readLong(bArr, 24);
        } else {
            this.headerLength = 16;
            this.fileLength = readInt(bArr, 0);
            this.elementCount = readInt(bArr, 4);
            j10 = readInt(bArr, 8);
            j11 = readInt(bArr, 12);
        }
        if (this.fileLength > randomAccessFile.length()) {
            throw new IOException("File is truncated. Expected length: " + this.fileLength + ", Actual length: " + randomAccessFile.length());
        }
        if (this.fileLength > this.headerLength) {
            this.first = readElement(j10);
            this.last = readElement(j11);
        } else {
            throw new IOException("File is corrupt; length stored in header (" + this.fileLength + ") is invalid.");
        }
    }

    private void expandIfNecessary(long j10) throws IOException {
        long j11;
        long j12;
        long j13 = j10 + 4;
        long jRemainingBytes = remainingBytes();
        if (jRemainingBytes >= j13) {
            return;
        }
        long j14 = this.fileLength;
        while (true) {
            jRemainingBytes += j14;
            j11 = j14 << 1;
            if (jRemainingBytes >= j13) {
                break;
            } else {
                j14 = j11;
            }
        }
        setLength(j11);
        Element element = this.last;
        long jWrapPosition = wrapPosition(element.position + 4 + ((long) element.length));
        if (jWrapPosition <= this.first.position) {
            FileChannel channel = this.raf.getChannel();
            channel.position(this.fileLength);
            int i10 = this.headerLength;
            j12 = jWrapPosition - ((long) i10);
            if (channel.transferTo(i10, j12, channel) != j12) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        } else {
            j12 = 0;
        }
        long j15 = j12;
        long j16 = this.last.position;
        long j17 = this.first.position;
        if (j16 < j17) {
            long j18 = (this.fileLength + j16) - ((long) this.headerLength);
            writeHeader(j11, this.elementCount, j17, j18);
            this.last = new Element(j18, this.last.length);
        } else {
            writeHeader(j11, this.elementCount, j17, j16);
        }
        this.fileLength = j11;
        if (this.zero) {
            ringErase(this.headerLength, j15);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RandomAccessFile initializeFromFile(File file, boolean z10) throws IOException {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFileOpen = open(file2);
            try {
                randomAccessFileOpen.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
                randomAccessFileOpen.seek(0L);
                if (z10) {
                    randomAccessFileOpen.writeInt(4096);
                } else {
                    randomAccessFileOpen.writeInt(-2147483647);
                    randomAccessFileOpen.writeLong(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
                }
                randomAccessFileOpen.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFileOpen.close();
                throw th;
            }
        }
        return open(file);
    }

    private static RandomAccessFile open(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private static int readInt(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    private static long readLong(byte[] bArr, int i10) {
        return ((((long) bArr[i10]) & 255) << 56) + ((((long) bArr[i10 + 1]) & 255) << 48) + ((((long) bArr[i10 + 2]) & 255) << 40) + ((((long) bArr[i10 + 3]) & 255) << 32) + ((((long) bArr[i10 + 4]) & 255) << 24) + ((((long) bArr[i10 + 5]) & 255) << 16) + ((((long) bArr[i10 + 6]) & 255) << 8) + (((long) bArr[i10 + 7]) & 255);
    }

    private long remainingBytes() {
        return this.fileLength - usedBytes();
    }

    private void ringErase(long j10, long j11) throws IOException {
        while (j11 > 0) {
            byte[] bArr = ZEROES;
            int iMin = (int) Math.min(j11, bArr.length);
            ringWrite(j10, bArr, 0, iMin);
            long j12 = iMin;
            j11 -= j12;
            j10 += j12;
        }
    }

    private void ringWrite(long j10, byte[] bArr, int i10, int i11) throws IOException {
        long jWrapPosition = wrapPosition(j10);
        long j11 = ((long) i11) + jWrapPosition;
        long j12 = this.fileLength;
        if (j11 <= j12) {
            this.raf.seek(jWrapPosition);
            this.raf.write(bArr, i10, i11);
            return;
        }
        int i12 = (int) (j12 - jWrapPosition);
        this.raf.seek(jWrapPosition);
        this.raf.write(bArr, i10, i12);
        this.raf.seek(this.headerLength);
        this.raf.write(bArr, i10 + i12, i11 - i12);
    }

    private void setLength(long j10) throws IOException {
        this.raf.setLength(j10);
        this.raf.getChannel().force(true);
    }

    private long usedBytes() {
        if (this.elementCount == 0) {
            return this.headerLength;
        }
        Element element = this.last;
        long j10 = element.position;
        long j11 = this.first.position;
        return j10 >= j11 ? (j10 - j11) + 4 + ((long) element.length) + ((long) this.headerLength) : (((j10 + 4) + ((long) element.length)) + this.fileLength) - j11;
    }

    private void writeHeader(long j10, int i10, long j11, long j12) throws IOException {
        this.raf.seek(0L);
        if (!this.versioned) {
            writeInt(this.buffer, 0, (int) j10);
            writeInt(this.buffer, 4, i10);
            writeInt(this.buffer, 8, (int) j11);
            writeInt(this.buffer, 12, (int) j12);
            this.raf.write(this.buffer, 0, 16);
            return;
        }
        writeInt(this.buffer, 0, -2147483647);
        writeLong(this.buffer, 4, j10);
        writeInt(this.buffer, 12, i10);
        writeLong(this.buffer, 16, j11);
        writeLong(this.buffer, 24, j12);
        this.raf.write(this.buffer, 0, 32);
    }

    private static void writeInt(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    private static void writeLong(byte[] bArr, int i10, long j10) {
        bArr[i10] = (byte) (j10 >> 56);
        bArr[i10 + 1] = (byte) (j10 >> 48);
        bArr[i10 + 2] = (byte) (j10 >> 40);
        bArr[i10 + 3] = (byte) (j10 >> 32);
        bArr[i10 + 4] = (byte) (j10 >> 24);
        bArr[i10 + 5] = (byte) (j10 >> 16);
        bArr[i10 + 6] = (byte) (j10 >> 8);
        bArr[i10 + 7] = (byte) j10;
    }

    public void add(byte[] bArr) throws IOException {
        add(bArr, 0, bArr.length);
    }

    public void clear() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        writeHeader(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM, 0, 0L, 0L);
        if (this.zero) {
            this.raf.seek(this.headerLength);
            this.raf.write(ZEROES, 0, 4096 - this.headerLength);
        }
        this.elementCount = 0;
        Element element = Element.NULL;
        this.first = element;
        this.last = element;
        if (this.fileLength > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
        }
        this.fileLength = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        this.modCount++;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
        this.raf.close();
    }

    public File file() {
        return this.file;
    }

    public boolean isEmpty() {
        return this.elementCount == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<byte[]> iterator() {
        return new ElementIterator();
    }

    public byte[] peek() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (isEmpty()) {
            return null;
        }
        Element element = this.first;
        int i10 = element.length;
        if (i10 <= 32768) {
            byte[] bArr = new byte[i10];
            ringRead(4 + element.position, bArr, 0, i10);
            return bArr;
        }
        throw new IOException("QueueFile is probably corrupt, first.length is " + this.first.length);
    }

    Element readElement(long j10) throws IOException {
        if (j10 == 0) {
            return Element.NULL;
        }
        ringRead(j10, this.buffer, 0, 4);
        return new Element(j10, readInt(this.buffer, 0));
    }

    public void remove() throws IOException {
        remove(1);
    }

    void ringRead(long j10, byte[] bArr, int i10, int i11) throws IOException {
        long jWrapPosition = wrapPosition(j10);
        long j11 = ((long) i11) + jWrapPosition;
        long j12 = this.fileLength;
        if (j11 <= j12) {
            this.raf.seek(jWrapPosition);
            this.raf.readFully(bArr, i10, i11);
            return;
        }
        int i12 = (int) (j12 - jWrapPosition);
        this.raf.seek(jWrapPosition);
        this.raf.readFully(bArr, i10, i12);
        this.raf.seek(this.headerLength);
        this.raf.readFully(bArr, i10 + i12, i11 - i12);
    }

    public int size() {
        return this.elementCount;
    }

    public String toString() {
        return QueueFile.class.getSimpleName() + "[length=" + this.fileLength + ", size=" + this.elementCount + ", first=" + this.first + ", last=" + this.last + C3411b4.j.f36702e;
    }

    long wrapPosition(long j10) {
        long j11 = this.fileLength;
        return j10 < j11 ? j10 : (((long) this.headerLength) + j10) - j11;
    }

    public void add(byte[] bArr, int i10, int i11) throws IOException {
        long jWrapPosition;
        if (bArr == null) {
            throw new NullPointerException("data == null");
        }
        if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
            throw new IndexOutOfBoundsException();
        }
        if (this.closed) {
            throw new IOException("closed");
        }
        expandIfNecessary(i11);
        boolean zIsEmpty = isEmpty();
        if (zIsEmpty) {
            jWrapPosition = this.headerLength;
        } else {
            Element element = this.last;
            jWrapPosition = wrapPosition(element.position + 4 + ((long) element.length));
        }
        Element element2 = new Element(jWrapPosition, i11);
        writeInt(this.buffer, 0, i11);
        ringWrite(element2.position, this.buffer, 0, 4);
        ringWrite(element2.position + 4, bArr, i10, i11);
        writeHeader(this.fileLength, this.elementCount + 1, zIsEmpty ? element2.position : this.first.position, element2.position);
        this.last = element2;
        this.elementCount++;
        this.modCount++;
        if (zIsEmpty) {
            this.first = element2;
        }
    }

    public void remove(int i10) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException("Cannot remove negative (" + i10 + ") number of elements.");
        }
        if (i10 == 0) {
            return;
        }
        if (i10 == this.elementCount) {
            clear();
            return;
        }
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        if (i10 > this.elementCount) {
            throw new IllegalArgumentException("Cannot remove more elements (" + i10 + ") than present in queue (" + this.elementCount + ").");
        }
        Element element = this.first;
        long j10 = element.position;
        int i11 = element.length;
        long j11 = 0;
        int i12 = 0;
        long j12 = j10;
        while (i12 < i10) {
            j11 += (long) (i11 + 4);
            long jWrapPosition = wrapPosition(j12 + 4 + ((long) i11));
            ringRead(jWrapPosition, this.buffer, 0, 4);
            i11 = readInt(this.buffer, 0);
            i12++;
            j12 = jWrapPosition;
        }
        writeHeader(this.fileLength, this.elementCount - i10, j12, this.last.position);
        this.elementCount -= i10;
        this.modCount++;
        this.first = new Element(j12, i11);
        if (this.zero) {
            ringErase(j10, j11);
        }
    }
}
