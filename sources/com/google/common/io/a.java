package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
class a extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Appendable f27817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27818b;

    a(Appendable appendable) {
        this.f27817a = (Appendable) Preconditions.checkNotNull(appendable);
    }

    private void d() throws IOException {
        if (this.f27818b) {
            throw new IOException("Cannot write to a closed writer.");
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f27818b = true;
        Appendable appendable = this.f27817a;
        if (appendable instanceof Closeable) {
            ((Closeable) appendable).close();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        d();
        Appendable appendable = this.f27817a;
        if (appendable instanceof Flushable) {
            ((Flushable) appendable).flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) throws IOException {
        d();
        this.f27817a.append(new String(cArr, i10, i11));
    }

    @Override // java.io.Writer
    public void write(int i10) throws IOException {
        d();
        this.f27817a.append((char) i10);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) throws IOException {
        d();
        this.f27817a.append(c10);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        Preconditions.checkNotNull(str);
        d();
        this.f27817a.append(str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        d();
        this.f27817a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i10, int i11) throws IOException {
        d();
        this.f27817a.append(charSequence, i10, i11);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i10, int i11) throws IOException {
        Preconditions.checkNotNull(str);
        d();
        this.f27817a.append(str, i10, i11 + i10);
    }
}
