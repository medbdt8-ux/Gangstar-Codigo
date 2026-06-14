package com.google.common.io;

import com.google.common.base.Ascii;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.hash.Funnels;
import com.google.common.hash.HashCode;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ByteSource {

    class a extends CharSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Charset f27774a;

        a(Charset charset) {
            this.f27774a = (Charset) Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.CharSource
        public ByteSource asByteSource(Charset charset) {
            return charset.equals(this.f27774a) ? ByteSource.this : super.asByteSource(charset);
        }

        @Override // com.google.common.io.CharSource
        public Reader openStream() throws IOException {
            return new InputStreamReader(ByteSource.this.openStream(), this.f27774a);
        }

        @Override // com.google.common.io.CharSource
        public String read() throws IOException {
            return new String(ByteSource.this.read(), this.f27774a);
        }

        public String toString() {
            return ByteSource.this.toString() + ".asCharSource(" + this.f27774a + ")";
        }
    }

    private static class b extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte[] f27776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f27777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f27778c;

        b(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        @Override // com.google.common.io.ByteSource
        public long copyTo(OutputStream outputStream) throws IOException {
            outputStream.write(this.f27776a, this.f27777b, this.f27778c);
            return this.f27778c;
        }

        @Override // com.google.common.io.ByteSource
        public HashCode hash(com.google.common.hash.j jVar) throws IOException {
            return jVar.hashBytes(this.f27776a, this.f27777b, this.f27778c);
        }

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() {
            return this.f27778c == 0;
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openBufferedStream() {
            return openStream();
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openStream() {
            return new ByteArrayInputStream(this.f27776a, this.f27777b, this.f27778c);
        }

        @Override // com.google.common.io.ByteSource
        public byte[] read() {
            byte[] bArr = this.f27776a;
            int i10 = this.f27777b;
            return Arrays.copyOfRange(bArr, i10, this.f27778c + i10);
        }

        @Override // com.google.common.io.ByteSource
        public long size() {
            return this.f27778c;
        }

        @Override // com.google.common.io.ByteSource
        public Optional<Long> sizeIfKnown() {
            return Optional.of(Long.valueOf(this.f27778c));
        }

        @Override // com.google.common.io.ByteSource
        public ByteSource slice(long j10, long j11) {
            Preconditions.checkArgument(j10 >= 0, "offset (%s) may not be negative", j10);
            Preconditions.checkArgument(j11 >= 0, "length (%s) may not be negative", j11);
            long jMin = Math.min(j10, this.f27778c);
            return new b(this.f27776a, this.f27777b + ((int) jMin), (int) Math.min(j11, ((long) this.f27778c) - jMin));
        }

        public String toString() {
            return "ByteSource.wrap(" + Ascii.truncate(BaseEncoding.base16().encode(this.f27776a, this.f27777b, this.f27778c), 30, "...") + ")";
        }

        b(byte[] bArr, int i10, int i11) {
            this.f27776a = bArr;
            this.f27777b = i10;
            this.f27778c = i11;
        }

        @Override // com.google.common.io.ByteSource
        public <T> T read(com.google.common.io.d dVar) throws IOException {
            dVar.a(this.f27776a, this.f27777b, this.f27778c);
            return (T) dVar.getResult();
        }
    }

    private static final class c extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterable f27779a;

        c(Iterable iterable) {
            this.f27779a = (Iterable) Preconditions.checkNotNull(iterable);
        }

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() throws IOException {
            Iterator it = this.f27779a.iterator();
            while (it.hasNext()) {
                if (!((ByteSource) it.next()).isEmpty()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openStream() throws IOException {
            return new m(this.f27779a.iterator());
        }

        @Override // com.google.common.io.ByteSource
        public long size() throws IOException {
            Iterator it = this.f27779a.iterator();
            long size = 0;
            while (it.hasNext()) {
                size += ((ByteSource) it.next()).size();
                if (size < 0) {
                    return Long.MAX_VALUE;
                }
            }
            return size;
        }

        @Override // com.google.common.io.ByteSource
        public Optional<Long> sizeIfKnown() {
            Iterable iterable = this.f27779a;
            if (!(iterable instanceof Collection)) {
                return Optional.absent();
            }
            Iterator it = iterable.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                Optional<Long> optionalSizeIfKnown = ((ByteSource) it.next()).sizeIfKnown();
                if (!optionalSizeIfKnown.isPresent()) {
                    return Optional.absent();
                }
                jLongValue += optionalSizeIfKnown.get().longValue();
                if (jLongValue < 0) {
                    return Optional.of(Long.MAX_VALUE);
                }
            }
            return Optional.of(Long.valueOf(jLongValue));
        }

        public String toString() {
            return "ByteSource.concat(" + this.f27779a + ")";
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final d f27780d = new d();

        d() {
            super(new byte[0]);
        }

        @Override // com.google.common.io.ByteSource
        public CharSource asCharSource(Charset charset) {
            Preconditions.checkNotNull(charset);
            return CharSource.empty();
        }

        @Override // com.google.common.io.ByteSource.b, com.google.common.io.ByteSource
        public byte[] read() {
            return this.f27776a;
        }

        @Override // com.google.common.io.ByteSource.b
        public String toString() {
            return "ByteSource.empty()";
        }
    }

    private final class e extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f27781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f27782b;

        e(long j10, long j11) {
            Preconditions.checkArgument(j10 >= 0, "offset (%s) may not be negative", j10);
            Preconditions.checkArgument(j11 >= 0, "length (%s) may not be negative", j11);
            this.f27781a = j10;
            this.f27782b = j11;
        }

        private InputStream b(InputStream inputStream) throws Throwable {
            long j10 = this.f27781a;
            if (j10 > 0) {
                try {
                    if (ByteStreams.d(inputStream, j10) < this.f27781a) {
                        inputStream.close();
                        return new ByteArrayInputStream(new byte[0]);
                    }
                } finally {
                }
            }
            return ByteStreams.limit(inputStream, this.f27782b);
        }

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() throws IOException {
            return this.f27782b == 0 || super.isEmpty();
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openBufferedStream() throws IOException {
            return b(ByteSource.this.openBufferedStream());
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openStream() throws IOException {
            return b(ByteSource.this.openStream());
        }

        @Override // com.google.common.io.ByteSource
        public Optional<Long> sizeIfKnown() {
            Optional<Long> optionalSizeIfKnown = ByteSource.this.sizeIfKnown();
            if (!optionalSizeIfKnown.isPresent()) {
                return Optional.absent();
            }
            long jLongValue = optionalSizeIfKnown.get().longValue();
            return Optional.of(Long.valueOf(Math.min(this.f27782b, jLongValue - Math.min(this.f27781a, jLongValue))));
        }

        @Override // com.google.common.io.ByteSource
        public ByteSource slice(long j10, long j11) {
            Preconditions.checkArgument(j10 >= 0, "offset (%s) may not be negative", j10);
            Preconditions.checkArgument(j11 >= 0, "length (%s) may not be negative", j11);
            long j12 = this.f27782b - j10;
            return j12 <= 0 ? ByteSource.empty() : ByteSource.this.slice(this.f27781a + j10, Math.min(j11, j12));
        }

        public String toString() {
            return ByteSource.this.toString() + ".slice(" + this.f27781a + ", " + this.f27782b + ")";
        }
    }

    protected ByteSource() {
    }

    private long a(InputStream inputStream) throws IOException {
        long j10 = 0;
        while (true) {
            long jD = ByteStreams.d(inputStream, 2147483647L);
            if (jD <= 0) {
                return j10;
            }
            j10 += jD;
        }
    }

    public static ByteSource concat(Iterable<? extends ByteSource> iterable) {
        return new c(iterable);
    }

    public static ByteSource empty() {
        return d.f27780d;
    }

    public static ByteSource wrap(byte[] bArr) {
        return new b(bArr);
    }

    public CharSource asCharSource(Charset charset) {
        return new a(charset);
    }

    public boolean contentEquals(ByteSource byteSource) throws Throwable {
        int i10;
        Preconditions.checkNotNull(byteSource);
        byte[] bArrB = ByteStreams.b();
        byte[] bArrB2 = ByteStreams.b();
        Closer closerCreate = Closer.create();
        try {
            InputStream inputStream = (InputStream) closerCreate.register(openStream());
            InputStream inputStream2 = (InputStream) closerCreate.register(byteSource.openStream());
            do {
                i10 = ByteStreams.read(inputStream, bArrB, 0, bArrB.length);
                if (i10 == ByteStreams.read(inputStream2, bArrB2, 0, bArrB2.length) && Arrays.equals(bArrB, bArrB2)) {
                }
                return false;
            } while (i10 == bArrB.length);
            closerCreate.close();
            return true;
        } finally {
        }
    }

    public long copyTo(OutputStream outputStream) throws Throwable {
        Preconditions.checkNotNull(outputStream);
        try {
            return ByteStreams.copy((InputStream) Closer.create().register(openStream()), outputStream);
        } finally {
        }
    }

    public HashCode hash(com.google.common.hash.j jVar) throws Throwable {
        com.google.common.hash.k kVarNewHasher = jVar.newHasher();
        copyTo(Funnels.asOutputStream(kVarNewHasher));
        return kVarNewHasher.hash();
    }

    public boolean isEmpty() throws Throwable {
        Optional<Long> optionalSizeIfKnown = sizeIfKnown();
        if (optionalSizeIfKnown.isPresent()) {
            return optionalSizeIfKnown.get().longValue() == 0;
        }
        Closer closerCreate = Closer.create();
        try {
            return ((InputStream) closerCreate.register(openStream())).read() == -1;
        } catch (Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } finally {
                closerCreate.close();
            }
        }
    }

    public InputStream openBufferedStream() throws IOException {
        InputStream inputStreamOpenStream = openStream();
        return inputStreamOpenStream instanceof BufferedInputStream ? (BufferedInputStream) inputStreamOpenStream : new BufferedInputStream(inputStreamOpenStream);
    }

    public abstract InputStream openStream() throws IOException;

    public byte[] read() throws Throwable {
        Closer closerCreate = Closer.create();
        try {
            InputStream inputStream = (InputStream) closerCreate.register(openStream());
            Optional<Long> optionalSizeIfKnown = sizeIfKnown();
            return optionalSizeIfKnown.isPresent() ? ByteStreams.e(inputStream, optionalSizeIfKnown.get().longValue()) : ByteStreams.toByteArray(inputStream);
        } catch (Throwable th) {
            try {
                throw closerCreate.rethrow(th);
            } finally {
                closerCreate.close();
            }
        }
    }

    public long size() throws Throwable {
        Optional<Long> optionalSizeIfKnown = sizeIfKnown();
        if (optionalSizeIfKnown.isPresent()) {
            return optionalSizeIfKnown.get().longValue();
        }
        Closer closerCreate = Closer.create();
        try {
            return a((InputStream) closerCreate.register(openStream()));
        } catch (IOException unused) {
            closerCreate.close();
            try {
                return ByteStreams.exhaust((InputStream) Closer.create().register(openStream()));
            } finally {
            }
        } finally {
        }
    }

    public Optional<Long> sizeIfKnown() {
        return Optional.absent();
    }

    public ByteSource slice(long j10, long j11) {
        return new e(j10, j11);
    }

    public static ByteSource concat(Iterator<? extends ByteSource> it) {
        return concat(ImmutableList.copyOf(it));
    }

    public static ByteSource concat(ByteSource... byteSourceArr) {
        return concat(ImmutableList.copyOf(byteSourceArr));
    }

    public long copyTo(com.google.common.io.e eVar) throws Throwable {
        Preconditions.checkNotNull(eVar);
        Closer closerCreate = Closer.create();
        try {
            return ByteStreams.copy((InputStream) closerCreate.register(openStream()), (OutputStream) closerCreate.register(eVar.openStream()));
        } finally {
        }
    }

    public <T> T read(com.google.common.io.d dVar) throws Throwable {
        Preconditions.checkNotNull(dVar);
        try {
            return (T) ByteStreams.readBytes((InputStream) Closer.create().register(openStream()), dVar);
        } finally {
        }
    }
}
