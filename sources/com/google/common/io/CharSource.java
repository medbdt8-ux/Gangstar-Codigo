package com.google.common.io;

import com.google.common.base.Ascii;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CharSource {

    private final class a extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Charset f27790a;

        a(Charset charset) {
            this.f27790a = (Charset) Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.ByteSource
        public CharSource asCharSource(Charset charset) {
            return charset.equals(this.f27790a) ? CharSource.this : super.asCharSource(charset);
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openStream() throws IOException {
            return new o(CharSource.this.openStream(), this.f27790a, 8192);
        }

        public String toString() {
            return CharSource.this.toString() + ".asByteSource(" + this.f27790a + ")";
        }
    }

    private static class b extends CharSource {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Splitter f27792b = Splitter.onPattern("\r\n|\n|\r");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final CharSequence f27793a;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Iterator f27794c;

            a() {
                this.f27794c = b.f27792b.split(b.this.f27793a).iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public String computeNext() {
                if (this.f27794c.hasNext()) {
                    String str = (String) this.f27794c.next();
                    if (this.f27794c.hasNext() || !str.isEmpty()) {
                        return str;
                    }
                }
                return (String) a();
            }
        }

        protected b(CharSequence charSequence) {
            this.f27793a = (CharSequence) Preconditions.checkNotNull(charSequence);
        }

        private Iterator c() {
            return new a();
        }

        @Override // com.google.common.io.CharSource
        public boolean isEmpty() {
            return this.f27793a.length() == 0;
        }

        @Override // com.google.common.io.CharSource
        public long length() {
            return this.f27793a.length();
        }

        @Override // com.google.common.io.CharSource
        public Optional<Long> lengthIfKnown() {
            return Optional.of(Long.valueOf(this.f27793a.length()));
        }

        @Override // com.google.common.io.CharSource
        public Reader openStream() {
            return new f(this.f27793a);
        }

        @Override // com.google.common.io.CharSource
        public String read() {
            return this.f27793a.toString();
        }

        @Override // com.google.common.io.CharSource
        public String readFirstLine() {
            Iterator itC = c();
            if (itC.hasNext()) {
                return (String) itC.next();
            }
            return null;
        }

        @Override // com.google.common.io.CharSource
        public ImmutableList<String> readLines() {
            return ImmutableList.copyOf(c());
        }

        public String toString() {
            return "CharSource.wrap(" + Ascii.truncate(this.f27793a, 30, "...") + ")";
        }

        @Override // com.google.common.io.CharSource
        public <T> T readLines(k kVar) throws IOException {
            Iterator itC = c();
            while (itC.hasNext() && kVar.processLine((String) itC.next())) {
            }
            return (T) kVar.getResult();
        }
    }

    private static final class c extends CharSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterable f27796a;

        c(Iterable iterable) {
            this.f27796a = (Iterable) Preconditions.checkNotNull(iterable);
        }

        @Override // com.google.common.io.CharSource
        public boolean isEmpty() throws IOException {
            Iterator it = this.f27796a.iterator();
            while (it.hasNext()) {
                if (!((CharSource) it.next()).isEmpty()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.CharSource
        public long length() throws IOException {
            Iterator it = this.f27796a.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += ((CharSource) it.next()).length();
            }
            return length;
        }

        @Override // com.google.common.io.CharSource
        public Optional<Long> lengthIfKnown() {
            Iterator it = this.f27796a.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                Optional<Long> optionalLengthIfKnown = ((CharSource) it.next()).lengthIfKnown();
                if (!optionalLengthIfKnown.isPresent()) {
                    return Optional.absent();
                }
                jLongValue += optionalLengthIfKnown.get().longValue();
            }
            return Optional.of(Long.valueOf(jLongValue));
        }

        @Override // com.google.common.io.CharSource
        public Reader openStream() throws IOException {
            return new n(this.f27796a.iterator());
        }

        public String toString() {
            return "CharSource.concat(" + this.f27796a + ")";
        }
    }

    private static final class d extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final d f27797c = new d();

        private d() {
            super("");
        }

        @Override // com.google.common.io.CharSource.b
        public String toString() {
            return "CharSource.empty()";
        }
    }

    protected CharSource() {
    }

    private long a(Reader reader) throws IOException {
        long j10 = 0;
        while (true) {
            long jSkip = reader.skip(Long.MAX_VALUE);
            if (jSkip == 0) {
                return j10;
            }
            j10 += jSkip;
        }
    }

    public static CharSource concat(Iterable<? extends CharSource> iterable) {
        return new c(iterable);
    }

    public static CharSource empty() {
        return d.f27797c;
    }

    public static CharSource wrap(CharSequence charSequence) {
        return charSequence instanceof String ? new e((String) charSequence) : new b(charSequence);
    }

    public ByteSource asByteSource(Charset charset) {
        return new a(charset);
    }

    public long copyTo(Appendable appendable) throws Throwable {
        Preconditions.checkNotNull(appendable);
        try {
            return CharStreams.copy((Reader) Closer.create().register(openStream()), appendable);
        } finally {
        }
    }

    public boolean isEmpty() throws Throwable {
        Optional<Long> optionalLengthIfKnown = lengthIfKnown();
        if (optionalLengthIfKnown.isPresent()) {
            return optionalLengthIfKnown.get().longValue() == 0;
        }
        Closer closerCreate = Closer.create();
        try {
            return ((Reader) closerCreate.register(openStream())).read() == -1;
        } catch (Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } finally {
                closerCreate.close();
            }
        }
    }

    public long length() throws Throwable {
        Optional<Long> optionalLengthIfKnown = lengthIfKnown();
        if (optionalLengthIfKnown.isPresent()) {
            return optionalLengthIfKnown.get().longValue();
        }
        try {
            return a((Reader) Closer.create().register(openStream()));
        } finally {
        }
    }

    public Optional<Long> lengthIfKnown() {
        return Optional.absent();
    }

    public BufferedReader openBufferedStream() throws IOException {
        Reader readerOpenStream = openStream();
        return readerOpenStream instanceof BufferedReader ? (BufferedReader) readerOpenStream : new BufferedReader(readerOpenStream);
    }

    public abstract Reader openStream() throws IOException;

    public String read() throws Throwable {
        try {
            return CharStreams.toString((Reader) Closer.create().register(openStream()));
        } finally {
        }
    }

    public String readFirstLine() throws Throwable {
        try {
            return ((BufferedReader) Closer.create().register(openBufferedStream())).readLine();
        } finally {
        }
    }

    public ImmutableList<String> readLines() throws Throwable {
        try {
            BufferedReader bufferedReader = (BufferedReader) Closer.create().register(openBufferedStream());
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return ImmutableList.copyOf((Collection) arrayListNewArrayList);
                }
                arrayListNewArrayList.add(line);
            }
        } finally {
        }
    }

    private static class e extends b {
        protected e(String str) {
            super(str);
        }

        @Override // com.google.common.io.CharSource
        public long copyTo(Appendable appendable) throws IOException {
            appendable.append(this.f27793a);
            return this.f27793a.length();
        }

        @Override // com.google.common.io.CharSource.b, com.google.common.io.CharSource
        public Reader openStream() {
            return new StringReader((String) this.f27793a);
        }

        @Override // com.google.common.io.CharSource
        public long copyTo(g gVar) throws Throwable {
            Preconditions.checkNotNull(gVar);
            try {
                ((Writer) Closer.create().register(gVar.openStream())).write((String) this.f27793a);
                return this.f27793a.length();
            } finally {
            }
        }
    }

    public static CharSource concat(Iterator<? extends CharSource> it) {
        return concat(ImmutableList.copyOf(it));
    }

    public static CharSource concat(CharSource... charSourceArr) {
        return concat(ImmutableList.copyOf(charSourceArr));
    }

    public long copyTo(g gVar) throws Throwable {
        Preconditions.checkNotNull(gVar);
        Closer closerCreate = Closer.create();
        try {
            return CharStreams.copy((Reader) closerCreate.register(openStream()), (Writer) closerCreate.register(gVar.openStream()));
        } finally {
        }
    }

    public <T> T readLines(k kVar) throws Throwable {
        Preconditions.checkNotNull(kVar);
        try {
            return (T) CharStreams.readLines((Reader) Closer.create().register(openStream()), kVar);
        } finally {
        }
    }
}
