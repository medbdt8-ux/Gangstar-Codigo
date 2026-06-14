package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f25302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f25303b;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.util.a$a, reason: collision with other inner class name */
    private static final class C0320a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOutputStream f25304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f25305b = false;

        public C0320a(File file) throws FileNotFoundException {
            this.f25304a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f25305b) {
                return;
            }
            this.f25305b = true;
            flush();
            try {
                this.f25304a.getFD().sync();
            } catch (IOException e10) {
                Log.w("AtomicFile", "Failed to sync file descriptor:", e10);
            }
            this.f25304a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f25304a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f25304a.write(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f25304a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f25304a.write(bArr, i10, i11);
        }
    }

    public a(File file) {
        this.f25302a = file;
        this.f25303b = new File(file.getPath() + ".bak");
    }

    private void a() {
        if (this.f25303b.exists()) {
            this.f25302a.delete();
            this.f25303b.renameTo(this.f25302a);
        }
    }

    public void delete() {
        this.f25302a.delete();
        this.f25303b.delete();
    }

    public void endWrite(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f25303b.delete();
    }

    public boolean exists() {
        return this.f25302a.exists() || this.f25303b.exists();
    }

    public InputStream openRead() throws FileNotFoundException {
        a();
        return new FileInputStream(this.f25302a);
    }

    public OutputStream startWrite() throws IOException {
        if (this.f25302a.exists()) {
            if (this.f25303b.exists()) {
                this.f25302a.delete();
            } else if (!this.f25302a.renameTo(this.f25303b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f25302a + " to backup file " + this.f25303b);
            }
        }
        try {
            return new C0320a(this.f25302a);
        } catch (FileNotFoundException e10) {
            File parentFile = this.f25302a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f25302a, e10);
            }
            try {
                return new C0320a(this.f25302a);
            } catch (FileNotFoundException e11) {
                throw new IOException("Couldn't create " + this.f25302a, e11);
            }
        }
    }
}
