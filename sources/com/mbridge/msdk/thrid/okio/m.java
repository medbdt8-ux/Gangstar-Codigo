package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
final class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f45622a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f45623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f45624c;

    m(r rVar) {
        if (rVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.f45623b = rVar;
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public c a() {
        return this.f45622a;
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public t b() {
        return this.f45623b.b();
    }

    @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f45624c) {
            return;
        }
        try {
            c cVar = this.f45622a;
            long j10 = cVar.f45597b;
            if (j10 > 0) {
                this.f45623b.a(cVar, j10);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f45623b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f45624c = true;
        if (th != null) {
            u.a(th);
        }
    }

    public d d() throws IOException {
        if (this.f45624c) {
            throw new IllegalStateException("closed");
        }
        long jM = this.f45622a.m();
        if (jM > 0) {
            this.f45623b.a(this.f45622a, jM);
        }
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.d, com.mbridge.msdk.thrid.okio.r, java.io.Flushable
    public void flush() throws IOException {
        if (this.f45624c) {
            throw new IllegalStateException("closed");
        }
        c cVar = this.f45622a;
        long j10 = cVar.f45597b;
        if (j10 > 0) {
            this.f45623b.a(cVar, j10);
        }
        this.f45623b.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f45624c;
    }

    public String toString() {
        return "buffer(" + this.f45623b + ")";
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d write(byte[] bArr) throws IOException {
        if (this.f45624c) {
            throw new IllegalStateException("closed");
        }
        this.f45622a.write(bArr);
        return d();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeByte(int i10) throws IOException {
        if (this.f45624c) {
            throw new IllegalStateException("closed");
        }
        this.f45622a.writeByte(i10);
        return d();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeInt(int i10) throws IOException {
        if (this.f45624c) {
            throw new IllegalStateException("closed");
        }
        this.f45622a.writeInt(i10);
        return d();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d writeShort(int i10) throws IOException {
        if (this.f45624c) {
            throw new IllegalStateException("closed");
        }
        this.f45622a.writeShort(i10);
        return d();
    }

    @Override // com.mbridge.msdk.thrid.okio.r
    public void a(c cVar, long j10) throws IOException {
        if (this.f45624c) {
            throw new IllegalStateException("closed");
        }
        this.f45622a.a(cVar, j10);
        d();
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d write(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f45624c) {
            this.f45622a.write(bArr, i10, i11);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d a(String str) throws IOException {
        if (!this.f45624c) {
            this.f45622a.a(str);
            return d();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!this.f45624c) {
            int iWrite = this.f45622a.write(byteBuffer);
            d();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.mbridge.msdk.thrid.okio.d
    public d a(long j10) throws IOException {
        if (!this.f45624c) {
            this.f45622a.a(j10);
            return d();
        }
        throw new IllegalStateException("closed");
    }
}
