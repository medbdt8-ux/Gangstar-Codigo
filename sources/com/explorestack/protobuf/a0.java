package com.explorestack.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class a0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f14578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f14579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14580c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f14584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f14586j;

    a0(Iterable iterable) {
        this.f14578a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f14580c++;
        }
        this.f14581e = -1;
        if (d()) {
            return;
        }
        this.f14579b = Internal.f14303d;
        this.f14581e = 0;
        this.f14582f = 0;
        this.f14586j = 0L;
    }

    private boolean d() {
        this.f14581e++;
        if (!this.f14578a.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.f14578a.next();
        this.f14579b = byteBuffer;
        this.f14582f = byteBuffer.position();
        if (this.f14579b.hasArray()) {
            this.f14583g = true;
            this.f14584h = this.f14579b.array();
            this.f14585i = this.f14579b.arrayOffset();
        } else {
            this.f14583g = false;
            this.f14586j = y1.k(this.f14579b);
            this.f14584h = null;
        }
        return true;
    }

    private void e(int i10) {
        int i11 = this.f14582f + i10;
        this.f14582f = i11;
        if (i11 == this.f14579b.limit()) {
            d();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f14581e == this.f14580c) {
            return -1;
        }
        if (this.f14583g) {
            int i10 = this.f14584h[this.f14582f + this.f14585i] & 255;
            e(1);
            return i10;
        }
        int iX = y1.x(((long) this.f14582f) + this.f14586j) & 255;
        e(1);
        return iX;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f14581e == this.f14580c) {
            return -1;
        }
        int iLimit = this.f14579b.limit();
        int i12 = this.f14582f;
        int i13 = iLimit - i12;
        if (i11 > i13) {
            i11 = i13;
        }
        if (this.f14583g) {
            System.arraycopy(this.f14584h, i12 + this.f14585i, bArr, i10, i11);
            e(i11);
        } else {
            int iPosition = this.f14579b.position();
            this.f14579b.position(this.f14582f);
            this.f14579b.get(bArr, i10, i11);
            this.f14579b.position(iPosition);
            e(i11);
        }
        return i11;
    }
}
