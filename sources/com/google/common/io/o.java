package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class o extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Reader f27839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetEncoder f27840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f27841c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharBuffer f27842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f27843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f27845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f27846i;

    /* JADX WARN: Illegal instructions before constructor call */
    o(Reader reader, Charset charset, int i10) {
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(reader, charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction), i10);
    }

    private static int a(Buffer buffer) {
        return buffer.capacity() - buffer.limit();
    }

    private int b(byte[] bArr, int i10, int i11) {
        int iMin = Math.min(i11, this.f27843f.remaining());
        this.f27843f.get(bArr, i10, iMin);
        return iMin;
    }

    private static CharBuffer c(CharBuffer charBuffer) {
        CharBuffer charBufferWrap = CharBuffer.wrap(Arrays.copyOf(charBuffer.array(), charBuffer.capacity() * 2));
        i.d(charBufferWrap, charBuffer.position());
        i.c(charBufferWrap, charBuffer.limit());
        return charBufferWrap;
    }

    private void d() throws IOException {
        if (a(this.f27842e) == 0) {
            if (this.f27842e.position() > 0) {
                i.b(this.f27842e.compact());
            } else {
                this.f27842e = c(this.f27842e);
            }
        }
        int iLimit = this.f27842e.limit();
        int i10 = this.f27839a.read(this.f27842e.array(), iLimit, a(this.f27842e));
        if (i10 == -1) {
            this.f27844g = true;
        } else {
            i.c(this.f27842e, iLimit + i10);
        }
    }

    private void e(boolean z10) {
        i.b(this.f27843f);
        if (z10 && this.f27843f.remaining() == 0) {
            this.f27843f = ByteBuffer.allocate(this.f27843f.capacity() * 2);
        } else {
            this.f27845h = true;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f27839a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f27841c) == 1) {
            return UnsignedBytes.toInt(this.f27841c[0]);
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r2 <= 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return r2;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(byte[] r8, int r9, int r10) throws java.io.IOException {
        /*
            r7 = this;
            int r0 = r9 + r10
            int r1 = r8.length
            com.google.common.base.Preconditions.checkPositionIndexes(r9, r0, r1)
            r0 = 0
            if (r10 != 0) goto La
            return r0
        La:
            boolean r1 = r7.f27844g
            r2 = r0
        Ld:
            boolean r3 = r7.f27845h
            if (r3 == 0) goto L2e
            int r3 = r9 + r2
            int r4 = r10 - r2
            int r3 = r7.b(r8, r3, r4)
            int r2 = r2 + r3
            if (r2 == r10) goto L29
            boolean r3 = r7.f27846i
            if (r3 == 0) goto L21
            goto L29
        L21:
            r7.f27845h = r0
            java.nio.ByteBuffer r3 = r7.f27843f
            com.google.common.io.i.a(r3)
            goto L2e
        L29:
            if (r2 <= 0) goto L2c
            goto L2d
        L2c:
            r2 = -1
        L2d:
            return r2
        L2e:
            boolean r3 = r7.f27846i
            if (r3 == 0) goto L35
            java.nio.charset.CoderResult r3 = java.nio.charset.CoderResult.UNDERFLOW
            goto L4c
        L35:
            if (r1 == 0) goto L40
            java.nio.charset.CharsetEncoder r3 = r7.f27840b
            java.nio.ByteBuffer r4 = r7.f27843f
            java.nio.charset.CoderResult r3 = r3.flush(r4)
            goto L4c
        L40:
            java.nio.charset.CharsetEncoder r3 = r7.f27840b
            java.nio.CharBuffer r4 = r7.f27842e
            java.nio.ByteBuffer r5 = r7.f27843f
            boolean r6 = r7.f27844g
            java.nio.charset.CoderResult r3 = r3.encode(r4, r5, r6)
        L4c:
            boolean r4 = r3.isOverflow()
            r5 = 1
            if (r4 == 0) goto L57
            r7.e(r5)
            goto Ld
        L57:
            boolean r4 = r3.isUnderflow()
            if (r4 == 0) goto L6f
            if (r1 == 0) goto L65
            r7.f27846i = r5
            r7.e(r0)
            goto Ld
        L65:
            boolean r3 = r7.f27844g
            if (r3 == 0) goto L6b
            r1 = r5
            goto L2e
        L6b:
            r7.d()
            goto L2e
        L6f:
            boolean r4 = r3.isError()
            if (r4 == 0) goto L2e
            r3.throwException()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.io.o.read(byte[], int, int):int");
    }

    o(Reader reader, CharsetEncoder charsetEncoder, int i10) {
        this.f27841c = new byte[1];
        this.f27839a = (Reader) Preconditions.checkNotNull(reader);
        this.f27840b = (CharsetEncoder) Preconditions.checkNotNull(charsetEncoder);
        Preconditions.checkArgument(i10 > 0, "bufferSize must be positive: %s", i10);
        charsetEncoder.reset();
        CharBuffer charBufferAllocate = CharBuffer.allocate(i10);
        this.f27842e = charBufferAllocate;
        i.b(charBufferAllocate);
        this.f27843f = ByteBuffer.allocate(i10);
    }
}
