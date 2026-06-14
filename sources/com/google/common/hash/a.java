package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
abstract class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f27700a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    a() {
    }

    private k a(int i10) {
        try {
            e(this.f27700a.array(), 0, i10);
            return this;
        } finally {
            m.a(this.f27700a);
        }
    }

    protected abstract void b(byte b10);

    protected void c(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            e(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            m.c(byteBuffer, byteBuffer.limit());
        } else {
            for (int iRemaining = byteBuffer.remaining(); iRemaining > 0; iRemaining--) {
                b(byteBuffer.get());
            }
        }
    }

    protected void d(byte[] bArr) {
        e(bArr, 0, bArr.length);
    }

    protected abstract void e(byte[] bArr, int i10, int i11);

    @Override // com.google.common.hash.d, com.google.common.hash.k
    public abstract /* synthetic */ HashCode hash();

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public k putByte(byte b10) {
        b(b10);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public k putChar(char c10) {
        this.f27700a.putChar(c10);
        return a(2);
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public k putInt(int i10) {
        this.f27700a.putInt(i10);
        return a(4);
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public k putLong(long j10) {
        this.f27700a.putLong(j10);
        return a(8);
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public k putShort(short s10) {
        this.f27700a.putShort(s10);
        return a(2);
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public k putBytes(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        d(bArr);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public k putBytes(byte[] bArr, int i10, int i11) {
        Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
        e(bArr, i10, i11);
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public k putBytes(ByteBuffer byteBuffer) {
        c(byteBuffer);
        return this;
    }
}
