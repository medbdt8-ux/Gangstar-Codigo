package io.bidmachine.media3.common.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f58043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f58044b;

    /* JADX INFO: renamed from: io.bidmachine.media3.common.util.a$a, reason: collision with other inner class name */
    private static final class C0831a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOutputStream f58045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f58046b = false;

        public C0831a(File file) throws FileNotFoundException {
            this.f58045a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f58046b) {
                return;
            }
            this.f58046b = true;
            flush();
            try {
                this.f58045a.getFD().sync();
            } catch (IOException e10) {
                Log.w("AtomicFile", "Failed to sync file descriptor:", e10);
            }
            this.f58045a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f58045a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f58045a.write(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f58045a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f58045a.write(bArr, i10, i11);
        }
    }

    public a(File file) {
        this.f58043a = file;
        this.f58044b = new File(file.getPath() + ".bak");
    }

    private void a() {
        if (this.f58044b.exists()) {
            this.f58043a.delete();
            this.f58044b.renameTo(this.f58043a);
        }
    }

    public void delete() {
        this.f58043a.delete();
        this.f58044b.delete();
    }

    public void endWrite(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f58044b.delete();
    }

    public boolean exists() {
        return this.f58043a.exists() || this.f58044b.exists();
    }

    public InputStream openRead() throws FileNotFoundException {
        a();
        return new FileInputStream(this.f58043a);
    }

    public OutputStream startWrite() throws IOException {
        if (this.f58043a.exists()) {
            if (this.f58044b.exists()) {
                this.f58043a.delete();
            } else if (!this.f58043a.renameTo(this.f58044b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f58043a + " to backup file " + this.f58044b);
            }
        }
        try {
            return new C0831a(this.f58043a);
        } catch (FileNotFoundException e10) {
            File parentFile = this.f58043a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f58043a, e10);
            }
            try {
                return new C0831a(this.f58043a);
            } catch (FileNotFoundException e11) {
                throw new IOException("Couldn't create " + this.f58043a, e11);
            }
        }
    }
}
