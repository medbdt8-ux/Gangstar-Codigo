package com.google.firebase.crashlytics.internal.metadata;

import android.support.v4.media.session.PlaybackStateCompat;
import com.ironsource.C3411b4;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
class QueueFile implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Logger f28983h = Logger.getLogger(QueueFile.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f28984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f28985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28986c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Element f28987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Element f28988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f28989g = new byte[16];

    static class Element {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final Element f28993c = new Element(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f28994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f28995b;

        Element(int i10, int i11) {
            this.f28994a = i10;
            this.f28995b = i11;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f28994a + ", length = " + this.f28995b + C3411b4.j.f36702e;
        }
    }

    private final class ElementInputStream extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f28997b;

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            QueueFile.g(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.f28997b;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            QueueFile.this.n(this.f28996a, bArr, i10, i11);
            this.f28996a = QueueFile.this.q(this.f28996a + i11);
            this.f28997b -= i11;
            return i11;
        }

        private ElementInputStream(Element element) {
            this.f28996a = QueueFile.this.q(element.f28994a + 4);
            this.f28997b = element.f28995b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f28997b == 0) {
                return -1;
            }
            QueueFile.this.f28984a.seek(this.f28996a);
            int i10 = QueueFile.this.f28984a.read();
            this.f28996a = QueueFile.this.q(this.f28996a + 1);
            this.f28997b--;
            return i10;
        }
    }

    public interface ElementReader {
        void read(InputStream inputStream, int i10) throws IOException;
    }

    public QueueFile(File file) throws IOException {
        if (!file.exists()) {
            f(file);
        }
        this.f28984a = h(file);
        k();
    }

    private void e(int i10) throws IOException {
        int i11 = i10 + 4;
        int iM = m();
        if (iM >= i11) {
            return;
        }
        int i12 = this.f28985b;
        do {
            iM += i12;
            i12 <<= 1;
        } while (iM < i11);
        p(i12);
        Element element = this.f28988f;
        int iQ = q(element.f28994a + 4 + element.f28995b);
        if (iQ < this.f28987e.f28994a) {
            FileChannel channel = this.f28984a.getChannel();
            channel.position(this.f28985b);
            long j10 = iQ - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f28988f.f28994a;
        int i14 = this.f28987e.f28994a;
        if (i13 < i14) {
            int i15 = (this.f28985b + i13) - 16;
            r(i12, this.f28986c, i14, i15);
            this.f28988f = new Element(i15, this.f28988f.f28995b);
        } else {
            r(i12, this.f28986c, i14, i13);
        }
        this.f28985b = i12;
    }

    private static void f(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileH = h(file2);
        try {
            randomAccessFileH.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
            randomAccessFileH.seek(0L);
            byte[] bArr = new byte[16];
            t(bArr, 4096, 0, 0, 0);
            randomAccessFileH.write(bArr);
            randomAccessFileH.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileH.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object g(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    private static RandomAccessFile h(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    private Element i(int i10) throws IOException {
        if (i10 == 0) {
            return Element.f28993c;
        }
        this.f28984a.seek(i10);
        return new Element(i10, this.f28984a.readInt());
    }

    private void k() throws IOException {
        this.f28984a.seek(0L);
        this.f28984a.readFully(this.f28989g);
        int iL = l(this.f28989g, 0);
        this.f28985b = iL;
        if (iL <= this.f28984a.length()) {
            this.f28986c = l(this.f28989g, 4);
            int iL2 = l(this.f28989g, 8);
            int iL3 = l(this.f28989g, 12);
            this.f28987e = i(iL2);
            this.f28988f = i(iL3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f28985b + ", Actual length: " + this.f28984a.length());
    }

    private static int l(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    private int m() {
        return this.f28985b - usedBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iQ = q(i10);
        int i13 = iQ + i12;
        int i14 = this.f28985b;
        if (i13 <= i14) {
            this.f28984a.seek(iQ);
            this.f28984a.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iQ;
        this.f28984a.seek(iQ);
        this.f28984a.readFully(bArr, i11, i15);
        this.f28984a.seek(16L);
        this.f28984a.readFully(bArr, i11 + i15, i12 - i15);
    }

    private void o(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iQ = q(i10);
        int i13 = iQ + i12;
        int i14 = this.f28985b;
        if (i13 <= i14) {
            this.f28984a.seek(iQ);
            this.f28984a.write(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iQ;
        this.f28984a.seek(iQ);
        this.f28984a.write(bArr, i11, i15);
        this.f28984a.seek(16L);
        this.f28984a.write(bArr, i11 + i15, i12 - i15);
    }

    private void p(int i10) throws IOException {
        this.f28984a.setLength(i10);
        this.f28984a.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int q(int i10) {
        int i11 = this.f28985b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    private void r(int i10, int i11, int i12, int i13) throws IOException {
        t(this.f28989g, i10, i11, i12, i13);
        this.f28984a.seek(0L);
        this.f28984a.write(this.f28989g);
    }

    private static void s(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    private static void t(byte[] bArr, int... iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            s(bArr, i10, i11);
            i10 += 4;
        }
    }

    public void add(byte[] bArr) throws IOException {
        add(bArr, 0, bArr.length);
    }

    public synchronized void clear() throws IOException {
        try {
            r(4096, 0, 0, 0);
            this.f28986c = 0;
            Element element = Element.f28993c;
            this.f28987e = element;
            this.f28988f = element;
            if (this.f28985b > 4096) {
                p(4096);
            }
            this.f28985b = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f28984a.close();
    }

    public synchronized void forEach(ElementReader elementReader) throws IOException {
        int iQ = this.f28987e.f28994a;
        for (int i10 = 0; i10 < this.f28986c; i10++) {
            Element elementI = i(iQ);
            elementReader.read(new ElementInputStream(elementI), elementI.f28995b);
            iQ = q(elementI.f28994a + 4 + elementI.f28995b);
        }
    }

    public boolean hasSpaceFor(int i10, int i11) {
        return (usedBytes() + 4) + i10 <= i11;
    }

    public synchronized boolean isEmpty() {
        return this.f28986c == 0;
    }

    public synchronized byte[] peek() throws IOException {
        if (isEmpty()) {
            return null;
        }
        Element element = this.f28987e;
        int i10 = element.f28995b;
        byte[] bArr = new byte[i10];
        n(element.f28994a + 4, bArr, 0, i10);
        return bArr;
    }

    public synchronized void remove() throws IOException {
        try {
            if (isEmpty()) {
                throw new NoSuchElementException();
            }
            if (this.f28986c == 1) {
                clear();
            } else {
                Element element = this.f28987e;
                int iQ = q(element.f28994a + 4 + element.f28995b);
                n(iQ, this.f28989g, 0, 4);
                int iL = l(this.f28989g, 0);
                r(this.f28985b, this.f28986c - 1, iQ, this.f28988f.f28994a);
                this.f28986c--;
                this.f28987e = new Element(iQ, iL);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int size() {
        return this.f28986c;
    }

    public String toString() {
        final StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        sb2.append("fileLength=");
        sb2.append(this.f28985b);
        sb2.append(", size=");
        sb2.append(this.f28986c);
        sb2.append(", first=");
        sb2.append(this.f28987e);
        sb2.append(", last=");
        sb2.append(this.f28988f);
        sb2.append(", element lengths=[");
        try {
            forEach(new ElementReader() { // from class: com.google.firebase.crashlytics.internal.metadata.QueueFile.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                boolean f28990a = true;

                @Override // com.google.firebase.crashlytics.internal.metadata.QueueFile.ElementReader
                public void read(InputStream inputStream, int i10) throws IOException {
                    if (this.f28990a) {
                        this.f28990a = false;
                    } else {
                        sb2.append(", ");
                    }
                    sb2.append(i10);
                }
            });
        } catch (IOException e10) {
            f28983h.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    public int usedBytes() {
        if (this.f28986c == 0) {
            return 16;
        }
        Element element = this.f28988f;
        int i10 = element.f28994a;
        int i11 = this.f28987e.f28994a;
        return i10 >= i11 ? (i10 - i11) + 4 + element.f28995b + 16 : (((i10 + 4) + element.f28995b) + this.f28985b) - i11;
    }

    public synchronized void add(byte[] bArr, int i10, int i11) throws IOException {
        int iQ;
        try {
            g(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            e(i11);
            boolean zIsEmpty = isEmpty();
            if (zIsEmpty) {
                iQ = 16;
            } else {
                Element element = this.f28988f;
                iQ = q(element.f28994a + 4 + element.f28995b);
            }
            Element element2 = new Element(iQ, i11);
            s(this.f28989g, 0, i11);
            o(element2.f28994a, this.f28989g, 0, 4);
            o(element2.f28994a + 4, bArr, i10, i11);
            r(this.f28985b, this.f28986c + 1, zIsEmpty ? element2.f28994a : this.f28987e.f28994a, element2.f28994a);
            this.f28988f = element2;
            this.f28986c++;
            if (zIsEmpty) {
                this.f28987e = element2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void peek(ElementReader elementReader) throws IOException {
        if (this.f28986c > 0) {
            elementReader.read(new ElementInputStream(this.f28987e), this.f28987e.f28995b);
        }
    }
}
