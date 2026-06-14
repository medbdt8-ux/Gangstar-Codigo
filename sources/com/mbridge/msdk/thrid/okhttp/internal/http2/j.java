package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okhttp.internal.http2.d;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes8.dex */
final class j implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f45366g = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okio.d f45367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okio.c f45369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f45371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final d.b f45372f;

    j(com.mbridge.msdk.thrid.okio.d dVar, boolean z10) {
        this.f45367a = dVar;
        this.f45368b = z10;
        com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
        this.f45369c = cVar;
        this.f45372f = new d.b(cVar);
        this.f45370d = 16384;
    }

    public synchronized void a(m mVar) throws IOException {
        try {
            if (this.f45371e) {
                throw new IOException("closed");
            }
            this.f45370d = mVar.c(this.f45370d);
            if (mVar.b() != -1) {
                this.f45372f.b(mVar.b());
            }
            a(0, 0, (byte) 4, (byte) 1);
            this.f45367a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b(m mVar) throws IOException {
        try {
            if (this.f45371e) {
                throw new IOException("closed");
            }
            int i10 = 0;
            a(0, mVar.d() * 6, (byte) 4, (byte) 0);
            while (i10 < 10) {
                if (mVar.d(i10)) {
                    this.f45367a.writeShort(i10 == 4 ? 3 : i10 == 7 ? 4 : i10);
                    this.f45367a.writeInt(mVar.a(i10));
                }
                i10++;
            }
            this.f45367a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f45371e = true;
        this.f45367a.close();
    }

    public synchronized void d() throws IOException {
        try {
            if (this.f45371e) {
                throw new IOException("closed");
            }
            if (this.f45368b) {
                Logger logger = f45366g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(com.mbridge.msdk.thrid.okhttp.internal.c.a(">> CONNECTION %s", e.f45246a.g()));
                }
                this.f45367a.write(e.f45246a.l());
                this.f45367a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        if (this.f45371e) {
            throw new IOException("closed");
        }
        this.f45367a.flush();
    }

    public int h() {
        return this.f45370d;
    }

    public synchronized void a(int i10, int i11, List<c> list) throws IOException {
        if (!this.f45371e) {
            this.f45372f.a(list);
            long size = this.f45369c.size();
            int iMin = (int) Math.min(this.f45370d - 4, size);
            long j10 = iMin;
            a(i10, iMin + 4, (byte) 5, size == j10 ? (byte) 4 : (byte) 0);
            this.f45367a.writeInt(i11 & Integer.MAX_VALUE);
            this.f45367a.a(this.f45369c, j10);
            if (size > j10) {
                b(i10, size - j10);
            }
        } else {
            throw new IOException("closed");
        }
    }

    private void b(int i10, long j10) throws IOException {
        while (j10 > 0) {
            int iMin = (int) Math.min(this.f45370d, j10);
            long j11 = iMin;
            j10 -= j11;
            a(i10, iMin, (byte) 9, j10 == 0 ? (byte) 4 : (byte) 0);
            this.f45367a.a(this.f45369c, j11);
        }
    }

    public synchronized void a(boolean z10, int i10, int i11, List<c> list) throws IOException {
        if (!this.f45371e) {
            a(z10, i10, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i10, b bVar) throws IOException {
        if (!this.f45371e) {
            if (bVar.f45216a != -1) {
                a(i10, 4, (byte) 3, (byte) 0);
                this.f45367a.writeInt(bVar.f45216a);
                this.f45367a.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(boolean z10, int i10, com.mbridge.msdk.thrid.okio.c cVar, int i11) throws IOException {
        if (!this.f45371e) {
            a(i10, z10 ? (byte) 1 : (byte) 0, cVar, i11);
        } else {
            throw new IOException("closed");
        }
    }

    void a(int i10, byte b10, com.mbridge.msdk.thrid.okio.c cVar, int i11) throws IOException {
        a(i10, i11, (byte) 0, b10);
        if (i11 > 0) {
            this.f45367a.a(cVar, i11);
        }
    }

    public synchronized void a(boolean z10, int i10, int i11) throws IOException {
        if (!this.f45371e) {
            a(0, 8, (byte) 6, z10 ? (byte) 1 : (byte) 0);
            this.f45367a.writeInt(i10);
            this.f45367a.writeInt(i11);
            this.f45367a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i10, b bVar, byte[] bArr) throws IOException {
        try {
            if (!this.f45371e) {
                if (bVar.f45216a != -1) {
                    a(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.f45367a.writeInt(i10);
                    this.f45367a.writeInt(bVar.f45216a);
                    if (bArr.length > 0) {
                        this.f45367a.write(bArr);
                    }
                    this.f45367a.flush();
                } else {
                    throw e.a("errorCode.httpCode == -1", new Object[0]);
                }
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(int i10, long j10) throws IOException {
        if (this.f45371e) {
            throw new IOException("closed");
        }
        if (j10 != 0 && j10 <= 2147483647L) {
            a(i10, 4, (byte) 8, (byte) 0);
            this.f45367a.writeInt((int) j10);
            this.f45367a.flush();
        } else {
            throw e.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j10));
        }
    }

    public void a(int i10, int i11, byte b10, byte b11) throws IOException {
        Logger logger = f45366g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.a(false, i10, i11, b10, b11));
        }
        int i12 = this.f45370d;
        if (i11 > i12) {
            throw e.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i12), Integer.valueOf(i11));
        }
        if ((Integer.MIN_VALUE & i10) == 0) {
            a(this.f45367a, i11);
            this.f45367a.writeByte(b10 & 255);
            this.f45367a.writeByte(b11 & 255);
            this.f45367a.writeInt(i10 & Integer.MAX_VALUE);
            return;
        }
        throw e.a("reserved bit set: %s", Integer.valueOf(i10));
    }

    private static void a(com.mbridge.msdk.thrid.okio.d dVar, int i10) throws IOException {
        dVar.writeByte((i10 >>> 16) & 255);
        dVar.writeByte((i10 >>> 8) & 255);
        dVar.writeByte(i10 & 255);
    }

    void a(boolean z10, int i10, List<c> list) throws IOException {
        if (!this.f45371e) {
            this.f45372f.a(list);
            long size = this.f45369c.size();
            int iMin = (int) Math.min(this.f45370d, size);
            long j10 = iMin;
            byte b10 = size == j10 ? (byte) 4 : (byte) 0;
            if (z10) {
                b10 = (byte) (b10 | 1);
            }
            a(i10, iMin, (byte) 1, b10);
            this.f45367a.a(this.f45369c, j10);
            if (size > j10) {
                b(i10, size - j10);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
