package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {

    private final class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Charset f27819a;

        @Override // com.google.common.io.g
        public Writer openStream() throws IOException {
            return new OutputStreamWriter(e.this.openStream(), this.f27819a);
        }

        public String toString() {
            return e.this.toString() + ".asCharSink(" + this.f27819a + ")";
        }

        private b(Charset charset) {
            this.f27819a = (Charset) Preconditions.checkNotNull(charset);
        }
    }

    protected e() {
    }

    public g asCharSink(Charset charset) {
        return new b(charset);
    }

    public OutputStream openBufferedStream() throws IOException {
        OutputStream outputStreamOpenStream = openStream();
        return outputStreamOpenStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStreamOpenStream : new BufferedOutputStream(outputStreamOpenStream);
    }

    public abstract OutputStream openStream() throws IOException;

    public void write(byte[] bArr) throws Throwable {
        Preconditions.checkNotNull(bArr);
        try {
            OutputStream outputStream = (OutputStream) Closer.create().register(openStream());
            outputStream.write(bArr);
            outputStream.flush();
        } finally {
        }
    }

    public long writeFrom(InputStream inputStream) throws Throwable {
        Preconditions.checkNotNull(inputStream);
        try {
            OutputStream outputStream = (OutputStream) Closer.create().register(openStream());
            long jCopy = ByteStreams.copy(inputStream, outputStream);
            outputStream.flush();
            return jCopy;
        } finally {
        }
    }
}
