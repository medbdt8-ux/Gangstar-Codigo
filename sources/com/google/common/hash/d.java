package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
abstract class d implements k {
    d() {
    }

    @Override // com.google.common.hash.k
    public abstract /* synthetic */ HashCode hash();

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public abstract /* synthetic */ k putByte(byte b10);

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public /* bridge */ /* synthetic */ q putByte(byte b10) {
        return super.putByte(b10);
    }

    @Override // com.google.common.hash.k
    public <T> k putObject(T t10, Funnel<? super T> funnel) {
        funnel.funnel(t10, this);
        return this;
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public final k putBoolean(boolean z10) {
        return putByte(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putChar(char c10) {
        putByte((byte) c10);
        putByte((byte) (c10 >>> '\b'));
        return this;
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public final k putDouble(double d10) {
        return putLong(Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public final k putFloat(float f10) {
        return putInt(Float.floatToRawIntBits(f10));
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putInt(int i10) {
        putByte((byte) i10);
        putByte((byte) (i10 >>> 8));
        putByte((byte) (i10 >>> 16));
        putByte((byte) (i10 >>> 24));
        return this;
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putLong(long j10) {
        for (int i10 = 0; i10 < 64; i10 += 8) {
            putByte((byte) (j10 >>> i10));
        }
        return this;
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putShort(short s10) {
        putByte((byte) s10);
        putByte((byte) (s10 >>> 8));
        return this;
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putString(CharSequence charSequence, Charset charset) {
        return putBytes(charSequence.toString().getBytes(charset));
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putUnencodedChars(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            putChar(charSequence.charAt(i10));
        }
        return this;
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putBytes(byte[] bArr) {
        return putBytes(bArr, 0, bArr.length);
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putBytes(byte[] bArr, int i10, int i11) {
        Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            putByte(bArr[i10 + i12]);
        }
        return this;
    }

    @Override // com.google.common.hash.k, com.google.common.hash.q
    public k putBytes(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            putBytes(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            m.c(byteBuffer, byteBuffer.limit());
        } else {
            for (int iRemaining = byteBuffer.remaining(); iRemaining > 0; iRemaining--) {
                putByte(byteBuffer.get());
            }
        }
        return this;
    }
}
