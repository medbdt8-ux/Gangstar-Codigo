package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
abstract class e extends c {

    private final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f27704a;

        a(int i10) {
            this.f27704a = new b(i10);
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k
        public HashCode hash() {
            return e.this.hashBytes(this.f27704a.d(), 0, this.f27704a.h());
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putByte(byte b10) throws IOException {
            this.f27704a.write(b10);
            return this;
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putBytes(byte[] bArr, int i10, int i11) throws IOException {
            this.f27704a.write(bArr, i10, i11);
            return this;
        }

        @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
        public k putBytes(ByteBuffer byteBuffer) {
            this.f27704a.i(byteBuffer);
            return this;
        }
    }

    private static final class b extends ByteArrayOutputStream {
        b(int i10) {
            super(i10);
        }

        byte[] d() {
            return ((ByteArrayOutputStream) this).buf;
        }

        int h() {
            return ((ByteArrayOutputStream) this).count;
        }

        void i(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            int i10 = ((ByteArrayOutputStream) this).count;
            int i11 = i10 + iRemaining;
            byte[] bArr = ((ByteArrayOutputStream) this).buf;
            if (i11 > bArr.length) {
                ((ByteArrayOutputStream) this).buf = Arrays.copyOf(bArr, i10 + iRemaining);
            }
            byteBuffer.get(((ByteArrayOutputStream) this).buf, ((ByteArrayOutputStream) this).count, iRemaining);
            ((ByteArrayOutputStream) this).count += iRemaining;
        }
    }

    e() {
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public abstract /* synthetic */ int bits();

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).putBytes(byteBuffer).hash();
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public abstract HashCode hashBytes(byte[] bArr, int i10, int i11);

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashInt(int i10) {
        return hashBytes(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i10).array());
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashLong(long j10) {
        return hashBytes(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j10).array());
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashString(CharSequence charSequence, Charset charset) {
        return hashBytes(charSequence.toString().getBytes(charset));
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public HashCode hashUnencodedChars(CharSequence charSequence) {
        int length = charSequence.length();
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length * 2).order(ByteOrder.LITTLE_ENDIAN);
        for (int i10 = 0; i10 < length; i10++) {
            byteBufferOrder.putChar(charSequence.charAt(i10));
        }
        return hashBytes(byteBufferOrder.array());
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher() {
        return newHasher(32);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher(int i10) {
        Preconditions.checkArgument(i10 >= 0);
        return new a(i10);
    }
}
