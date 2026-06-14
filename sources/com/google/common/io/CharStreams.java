package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CharStreams {

    private static final class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f27798a = new a();

        private a() {
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(char c10) {
            return this;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return "CharStreams.nullWriter()";
        }

        @Override // java.io.Writer
        public void write(int i10) {
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) {
            return this;
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
            Preconditions.checkNotNull(cArr);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            Preconditions.checkPositionIndexes(i10, i11 + i10, cArr.length);
        }

        @Override // java.io.Writer
        public void write(String str) {
            Preconditions.checkNotNull(str);
        }

        @Override // java.io.Writer
        public void write(String str, int i10, int i11) {
            Preconditions.checkPositionIndexes(i10, i11 + i10, str.length());
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i10, int i11) {
            Preconditions.checkPositionIndexes(i10, i11, charSequence == null ? 4 : charSequence.length());
            return this;
        }
    }

    static long a(Reader reader, StringBuilder sb2) throws IOException {
        Preconditions.checkNotNull(reader);
        Preconditions.checkNotNull(sb2);
        char[] cArr = new char[2048];
        long j10 = 0;
        while (true) {
            int i10 = reader.read(cArr);
            if (i10 == -1) {
                return j10;
            }
            sb2.append(cArr, 0, i10);
            j10 += (long) i10;
        }
    }

    public static Writer asWriter(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new com.google.common.io.a(appendable);
    }

    static long b(Reader reader, Writer writer) throws IOException {
        Preconditions.checkNotNull(reader);
        Preconditions.checkNotNull(writer);
        char[] cArr = new char[2048];
        long j10 = 0;
        while (true) {
            int i10 = reader.read(cArr);
            if (i10 == -1) {
                return j10;
            }
            writer.write(cArr, 0, i10);
            j10 += (long) i10;
        }
    }

    static CharBuffer c() {
        return CharBuffer.allocate(2048);
    }

    public static long copy(Readable readable, Appendable appendable) throws IOException {
        if (readable instanceof Reader) {
            return appendable instanceof StringBuilder ? a((Reader) readable, (StringBuilder) appendable) : b((Reader) readable, asWriter(appendable));
        }
        Preconditions.checkNotNull(readable);
        Preconditions.checkNotNull(appendable);
        CharBuffer charBufferC = c();
        long jRemaining = 0;
        while (readable.read(charBufferC) != -1) {
            i.b(charBufferC);
            appendable.append(charBufferC);
            jRemaining += (long) charBufferC.remaining();
            i.a(charBufferC);
        }
        return jRemaining;
    }

    private static StringBuilder d(Readable readable) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        if (readable instanceof Reader) {
            a((Reader) readable, sb2);
        } else {
            copy(readable, sb2);
        }
        return sb2;
    }

    public static long exhaust(Readable readable) throws IOException {
        CharBuffer charBufferC = c();
        long j10 = 0;
        while (true) {
            long j11 = readable.read(charBufferC);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
            i.a(charBufferC);
        }
    }

    public static Writer nullWriter() {
        return a.f27798a;
    }

    public static List<String> readLines(Readable readable) throws IOException {
        ArrayList arrayList = new ArrayList();
        l lVar = new l(readable);
        while (true) {
            String line = lVar.readLine();
            if (line == null) {
                return arrayList;
            }
            arrayList.add(line);
        }
    }

    public static void skipFully(Reader reader, long j10) throws IOException {
        Preconditions.checkNotNull(reader);
        while (j10 > 0) {
            long jSkip = reader.skip(j10);
            if (jSkip == 0) {
                throw new EOFException();
            }
            j10 -= jSkip;
        }
    }

    public static String toString(Readable readable) throws IOException {
        return d(readable).toString();
    }

    public static <T> T readLines(Readable readable, k kVar) throws IOException {
        String line;
        Preconditions.checkNotNull(readable);
        Preconditions.checkNotNull(kVar);
        l lVar = new l(readable);
        do {
            line = lVar.readLine();
            if (line == null) {
                break;
            }
        } while (kVar.processLine(line));
        return (T) kVar.getResult();
    }
}
