package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
abstract class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f27706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27708c;

    protected f(int i10) {
        this(i10, i10);
    }

    private void b() {
        m.b(this.f27706a);
        while (this.f27706a.remaining() >= this.f27708c) {
            d(this.f27706a);
        }
        this.f27706a.compact();
    }

    private void c() {
        if (this.f27706a.remaining() < 8) {
            b();
        }
    }

    private k f(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.f27706a.remaining()) {
            this.f27706a.put(byteBuffer);
            c();
            return this;
        }
        int iPosition = this.f27707b - this.f27706a.position();
        for (int i10 = 0; i10 < iPosition; i10++) {
            this.f27706a.put(byteBuffer.get());
        }
        b();
        while (byteBuffer.remaining() >= this.f27708c) {
            d(byteBuffer);
        }
        this.f27706a.put(byteBuffer);
        return this;
    }

    protected abstract HashCode a();

    protected abstract void d(ByteBuffer byteBuffer);

    protected abstract void e(ByteBuffer byteBuffer);

    @Override // com.google.common.hash.d, com.google.common.hash.k
    public final HashCode hash() {
        b();
        m.b(this.f27706a);
        if (this.f27706a.remaining() > 0) {
            e(this.f27706a);
            ByteBuffer byteBuffer = this.f27706a;
            m.c(byteBuffer, byteBuffer.limit());
        }
        return a();
    }

    protected f(int i10, int i11) {
        Preconditions.checkArgument(i11 % i10 == 0);
        this.f27706a = ByteBuffer.allocate(i11 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f27707b = i11;
        this.f27708c = i10;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public final k putByte(byte b10) {
        this.f27706a.put(b10);
        c();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public final k putChar(char c10) {
        this.f27706a.putChar(c10);
        c();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public final k putInt(int i10) {
        this.f27706a.putInt(i10);
        c();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public final k putLong(long j10) {
        this.f27706a.putLong(j10);
        c();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public final k putShort(short s10) {
        this.f27706a.putShort(s10);
        c();
        return this;
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public final k putBytes(byte[] bArr, int i10, int i11) {
        return f(ByteBuffer.wrap(bArr, i10, i11).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // com.google.common.hash.d, com.google.common.hash.k, com.google.common.hash.q
    public final k putBytes(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        try {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            return f(byteBuffer);
        } finally {
            byteBuffer.order(byteOrderOrder);
        }
    }
}
