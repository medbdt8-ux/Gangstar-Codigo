package com.mbridge.msdk.thrid.okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f45612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Inflater f45613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f45615d;

    k(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f45612a = eVar;
        this.f45613b = inflater;
    }

    private void h() throws IOException {
        int i10 = this.f45614c;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f45613b.getRemaining();
        this.f45614c -= remaining;
        this.f45612a.skip(remaining);
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public long b(c cVar, long j10) throws IOException {
        boolean zD;
        if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        }
        if (this.f45615d) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        do {
            zD = d();
            try {
                o oVarB = cVar.b(1);
                int iInflate = this.f45613b.inflate(oVarB.f45629a, oVarB.f45631c, (int) Math.min(j10, 8192 - oVarB.f45631c));
                if (iInflate > 0) {
                    oVarB.f45631c += iInflate;
                    long j11 = iInflate;
                    cVar.f45597b += j11;
                    return j11;
                }
                if (!this.f45613b.finished() && !this.f45613b.needsDictionary()) {
                }
                h();
                if (oVarB.f45630b != oVarB.f45631c) {
                    return -1L;
                }
                cVar.f45596a = oVarB.b();
                p.a(oVarB);
                return -1L;
            } catch (DataFormatException e10) {
                throw new IOException(e10);
            }
        } while (!zD);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f45615d) {
            return;
        }
        this.f45613b.end();
        this.f45615d = true;
        this.f45612a.close();
    }

    public final boolean d() throws IOException {
        if (!this.f45613b.needsInput()) {
            return false;
        }
        h();
        if (this.f45613b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.f45612a.f()) {
            return true;
        }
        o oVar = this.f45612a.a().f45596a;
        int i10 = oVar.f45631c;
        int i11 = oVar.f45630b;
        int i12 = i10 - i11;
        this.f45614c = i12;
        this.f45613b.setInput(oVar.f45629a, i11, i12);
        return false;
    }

    @Override // com.mbridge.msdk.thrid.okio.s
    public t b() {
        return this.f45612a.b();
    }
}
