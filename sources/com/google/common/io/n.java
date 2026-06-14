package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
class n extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f27837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Reader f27838b;

    n(Iterator it) throws IOException {
        this.f27837a = it;
        d();
    }

    private void d() throws IOException {
        close();
        if (this.f27837a.hasNext()) {
            this.f27838b = ((CharSource) this.f27837a.next()).openStream();
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Reader reader = this.f27838b;
        if (reader != null) {
            try {
                reader.close();
            } finally {
                this.f27838b = null;
            }
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) throws IOException {
        Preconditions.checkNotNull(cArr);
        Reader reader = this.f27838b;
        if (reader == null) {
            return -1;
        }
        int i12 = reader.read(cArr, i10, i11);
        if (i12 != -1) {
            return i12;
        }
        d();
        return read(cArr, i10, i11);
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        Reader reader = this.f27838b;
        return reader != null && reader.ready();
    }

    @Override // java.io.Reader
    public long skip(long j10) throws IOException {
        Preconditions.checkArgument(j10 >= 0, "n is negative");
        if (j10 > 0) {
            while (true) {
                Reader reader = this.f27838b;
                if (reader == null) {
                    break;
                }
                long jSkip = reader.skip(j10);
                if (jSkip > 0) {
                    return jSkip;
                }
                d();
            }
        }
        return 0L;
    }
}
