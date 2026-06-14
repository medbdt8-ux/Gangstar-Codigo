package com.mbridge.msdk.thrid.okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f45608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f45609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f45610d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f45607a = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CRC32 f45611e = new CRC32();

    public j(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.f45609c = inflater;
        e eVarA = l.a(sVar);
        this.f45608b = eVarA;
        this.f45610d = new k(eVarA, inflater);
    }

    private void a(c cVar, long j10, long j11) {
        o oVar = cVar.f45596a;
        while (true) {
            long j12 = oVar.f45631c - oVar.f45630b;
            if (j10 < j12) {
                break;
            }
            j10 -= j12;
            oVar = oVar.f45634f;
        }
        while (j11 > 0) {
            int i10 = (int) (((long) oVar.f45630b) + j10);
            int iMin = (int) Math.min(oVar.f45631c - i10, j11);
            this.f45611e.update(oVar.f45629a, i10, iMin);
            j11 -= (long) iMin;
            oVar = oVar.f45634f;
            j10 = 0;
        }
    }

    private void d() throws IOException {
        this.f45608b.e(10L);
        byte bF = this.f45608b.a().f(3L);
        boolean z10 = ((bF >> 1) & 1) == 1;
        if (z10) {
            a(this.f45608b.a(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.f45608b.readShort());
        this.f45608b.skip(8L);
        if (((bF >> 2) & 1) == 1) {
            this.f45608b.e(2L);
            if (z10) {
                a(this.f45608b.a(), 0L, 2L);
            }
            long jG = this.f45608b.a().g();
            this.f45608b.e(jG);
            if (z10) {
                a(this.f45608b.a(), 0L, jG);
            }
            this.f45608b.skip(jG);
        }
        if (((bF >> 3) & 1) == 1) {
            long jA = this.f45608b.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z10) {
                a(this.f45608b.a(), 0L, jA + 1);
            }
            this.f45608b.skip(jA + 1);
        }
        if (((bF >> 4) & 1) == 1) {
            long jA2 = this.f45608b.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                a(this.f45608b.a(), 0L, jA2 + 1);
            }
            this.f45608b.skip(jA2 + 1);
        }
        if (z10) {
            a("FHCRC", this.f45608b.g(), (short) this.f45611e.getValue());
            this.f45611e.reset();
        }
    }

    private void h() throws IOException {
        a("CRC", this.f45608b.e(), (int) this.f45611e.getValue());
        a("ISIZE", this.f45608b.e(), (int) this.f45609c.getBytesWritten());
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c cVar, long j10) throws IOException {
        if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f45607a == 0) {
            d();
            this.f45607a = 1;
        }
        if (this.f45607a == 1) {
            long j11 = cVar.f45597b;
            long jB = this.f45610d.b(cVar, j10);
            if (jB != -1) {
                a(cVar, j11, jB);
                return jB;
            }
            this.f45607a = 2;
        }
        if (this.f45607a == 2) {
            h();
            this.f45607a = 3;
            if (!this.f45608b.f()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f45610d.close();
    }

    private void a(String str, int i10, int i11) throws IOException {
        if (i11 != i10) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return this.f45608b.b();
    }
}
