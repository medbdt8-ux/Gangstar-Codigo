package com.mbridge.msdk.thrid.okhttp.internal.http1;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.b0;
import com.mbridge.msdk.thrid.okhttp.internal.http.h;
import com.mbridge.msdk.thrid.okhttp.internal.http.k;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.v;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okio.i;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.r;
import com.mbridge.msdk.thrid.okio.s;
import com.mbridge.msdk.thrid.okio.t;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.mbridge.msdk.thrid.okhttp.internal.http.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f45179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.connection.g f45180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okio.e f45181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okio.d f45182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f45183e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f45184f = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    private abstract class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final i f45185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f45186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected long f45187c;

        private b() {
            this.f45185a = new i(a.this.f45181c.b());
            this.f45187c = 0L;
        }

        protected final void a(boolean z10, IOException iOException) throws IOException {
            a aVar = a.this;
            int i10 = aVar.f45183e;
            if (i10 == 6) {
                return;
            }
            if (i10 != 5) {
                throw new IllegalStateException("state: " + a.this.f45183e);
            }
            aVar.a(this.f45185a);
            a aVar2 = a.this;
            aVar2.f45183e = 6;
            com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = aVar2.f45180b;
            if (gVar != null) {
                gVar.a(!z10, aVar2, this.f45187c, iOException);
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public t b() {
            return this.f45185a;
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j10) throws IOException {
            try {
                long jB = a.this.f45181c.b(cVar, j10);
                if (jB > 0) {
                    this.f45187c += jB;
                }
                return jB;
            } catch (IOException e10) {
                a(false, e10);
                throw e10;
            }
        }
    }

    private final class c implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f45189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f45190b;

        c() {
            this.f45189a = new i(a.this.f45182d.b());
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j10) throws IOException {
            if (this.f45190b) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            a.this.f45182d.a(j10);
            a.this.f45182d.a("\r\n");
            a.this.f45182d.a(cVar, j10);
            a.this.f45182d.a("\r\n");
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public t b() {
            return this.f45189a;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.f45190b) {
                return;
            }
            this.f45190b = true;
            a.this.f45182d.a("0\r\n\r\n");
            a.this.a(this.f45189a);
            a.this.f45183e = 3;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.f45190b) {
                return;
            }
            a.this.f45182d.flush();
        }
    }

    private class d extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.mbridge.msdk.thrid.okhttp.s f45192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f45193f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f45194g;

        d(com.mbridge.msdk.thrid.okhttp.s sVar) {
            super();
            this.f45193f = -1L;
            this.f45194g = true;
            this.f45192e = sVar;
        }

        private void d() throws IOException {
            if (this.f45193f != -1) {
                a.this.f45181c.c();
            }
            try {
                this.f45193f = a.this.f45181c.i();
                String strTrim = a.this.f45181c.c().trim();
                if (this.f45193f < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f45193f + strTrim + "\"");
                }
                if (this.f45193f == 0) {
                    this.f45194g = false;
                    com.mbridge.msdk.thrid.okhttp.internal.http.e.a(a.this.f45179a.i(), this.f45192e, a.this.f());
                    a(true, null);
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b, com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j10);
            }
            if (this.f45186b) {
                throw new IllegalStateException("closed");
            }
            if (!this.f45194g) {
                return -1L;
            }
            long j11 = this.f45193f;
            if (j11 == 0 || j11 == -1) {
                d();
                if (!this.f45194g) {
                    return -1L;
                }
            }
            long jB = super.b(cVar, Math.min(j10, this.f45193f));
            if (jB != -1) {
                this.f45193f -= jB;
                return jB;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f45186b) {
                return;
            }
            if (this.f45194g && !com.mbridge.msdk.thrid.okhttp.internal.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.f45186b = true;
        }
    }

    private final class e implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f45196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f45197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f45198c;

        e(long j10) {
            this.f45196a = new i(a.this.f45182d.b());
            this.f45198c = j10;
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j10) throws IOException {
            if (this.f45197b) {
                throw new IllegalStateException("closed");
            }
            com.mbridge.msdk.thrid.okhttp.internal.c.a(cVar.size(), 0L, j10);
            if (j10 <= this.f45198c) {
                a.this.f45182d.a(cVar, j10);
                this.f45198c -= j10;
                return;
            }
            throw new ProtocolException("expected " + this.f45198c + " bytes but received " + j10);
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public t b() {
            return this.f45196a;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f45197b) {
                return;
            }
            this.f45197b = true;
            if (this.f45198c > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            a.this.a(this.f45196a);
            a.this.f45183e = 3;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
        public void flush() throws IOException {
            if (this.f45197b) {
                return;
            }
            a.this.f45182d.flush();
        }
    }

    private class f extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f45200e;

        f(long j10) throws IOException {
            super();
            this.f45200e = j10;
            if (j10 == 0) {
                a(true, null);
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b, com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j10);
            }
            if (this.f45186b) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f45200e;
            if (j11 == 0) {
                return -1L;
            }
            long jB = super.b(cVar, Math.min(j11, j10));
            if (jB == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            long j12 = this.f45200e - jB;
            this.f45200e = j12;
            if (j12 == 0) {
                a(true, null);
            }
            return jB;
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f45186b) {
                return;
            }
            if (this.f45200e != 0 && !com.mbridge.msdk.thrid.okhttp.internal.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, null);
            }
            this.f45186b = true;
        }
    }

    private class g extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f45202e;

        g() {
            super();
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http1.a.b, com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j10) throws IOException {
            if (j10 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j10);
            }
            if (this.f45186b) {
                throw new IllegalStateException("closed");
            }
            if (this.f45202e) {
                return -1L;
            }
            long jB = super.b(cVar, j10);
            if (jB != -1) {
                return jB;
            }
            this.f45202e = true;
            a(true, null);
            return -1L;
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f45186b) {
                return;
            }
            if (!this.f45202e) {
                a(false, null);
            }
            this.f45186b = true;
        }
    }

    public a(v vVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, com.mbridge.msdk.thrid.okio.e eVar, com.mbridge.msdk.thrid.okio.d dVar) {
        this.f45179a = vVar;
        this.f45180b = gVar;
        this.f45181c = eVar;
        this.f45182d = dVar;
    }

    private String e() throws IOException {
        String strD = this.f45181c.d(this.f45184f);
        this.f45184f -= (long) strD.length();
        return strD;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public r a(y yVar, long j10) {
        if ("chunked".equalsIgnoreCase(yVar.a("Transfer-Encoding"))) {
            return c();
        }
        if (j10 != -1) {
            return a(j10);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void b() throws IOException {
        this.f45182d.flush();
    }

    public r c() {
        if (this.f45183e == 1) {
            this.f45183e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.f45183e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void cancel() {
        com.mbridge.msdk.thrid.okhttp.internal.connection.c cVarC = this.f45180b.c();
        if (cVarC != null) {
            cVarC.d();
        }
    }

    public s d() throws IOException {
        if (this.f45183e != 4) {
            throw new IllegalStateException("state: " + this.f45183e);
        }
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.f45180b;
        if (gVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f45183e = 5;
        gVar.e();
        return new g();
    }

    public com.mbridge.msdk.thrid.okhttp.r f() throws IOException {
        r.a aVar = new r.a();
        while (true) {
            String strE = e();
            if (strE.length() == 0) {
                return aVar.a();
            }
            com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(aVar, strE);
        }
    }

    public s b(long j10) throws IOException {
        if (this.f45183e == 4) {
            this.f45183e = 5;
            return new f(j10);
        }
        throw new IllegalStateException("state: " + this.f45183e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void a(y yVar) throws IOException {
        a(yVar.c(), com.mbridge.msdk.thrid.okhttp.internal.http.i.a(yVar, this.f45180b.c().c().b().type()));
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public b0 a(a0 a0Var) throws IOException {
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.f45180b;
        gVar.f45138f.responseBodyStart(gVar.f45137e);
        String strB = a0Var.b("Content-Type");
        if (!com.mbridge.msdk.thrid.okhttp.internal.http.e.b(a0Var)) {
            return new h(strB, 0L, l.a(b(0L)));
        }
        if ("chunked".equalsIgnoreCase(a0Var.b("Transfer-Encoding"))) {
            return new h(strB, -1L, l.a(a(a0Var.s().g())));
        }
        long jA = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(a0Var);
        if (jA != -1) {
            return new h(strB, jA, l.a(b(jA)));
        }
        return new h(strB, -1L, l.a(d()));
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public void a() throws IOException {
        this.f45182d.flush();
    }

    public void a(com.mbridge.msdk.thrid.okhttp.r rVar, String str) throws IOException {
        if (this.f45183e == 0) {
            this.f45182d.a(str).a("\r\n");
            int iB = rVar.b();
            for (int i10 = 0; i10 < iB; i10++) {
                this.f45182d.a(rVar.a(i10)).a(": ").a(rVar.b(i10)).a("\r\n");
            }
            this.f45182d.a("\r\n");
            this.f45183e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.f45183e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.http.c
    public a0.a a(boolean z10) throws IOException {
        int i10 = this.f45183e;
        if (i10 != 1 && i10 != 3) {
            throw new IllegalStateException("state: " + this.f45183e);
        }
        try {
            k kVarA = k.a(e());
            a0.a aVarA = new a0.a().a(kVarA.f45176a).a(kVarA.f45177b).a(kVarA.f45178c).a(f());
            if (z10 && kVarA.f45177b == 100) {
                return null;
            }
            if (kVarA.f45177b == 100) {
                this.f45183e = 3;
                return aVarA;
            }
            this.f45183e = 4;
            return aVarA;
        } catch (EOFException e10) {
            IOException iOException = new IOException("unexpected end of stream on " + this.f45180b);
            iOException.initCause(e10);
            throw iOException;
        }
    }

    public com.mbridge.msdk.thrid.okio.r a(long j10) {
        if (this.f45183e == 1) {
            this.f45183e = 2;
            return new e(j10);
        }
        throw new IllegalStateException("state: " + this.f45183e);
    }

    public s a(com.mbridge.msdk.thrid.okhttp.s sVar) throws IOException {
        if (this.f45183e == 4) {
            this.f45183e = 5;
            return new d(sVar);
        }
        throw new IllegalStateException("state: " + this.f45183e);
    }

    void a(i iVar) {
        t tVarG = iVar.g();
        iVar.a(t.f45640d);
        tVarG.a();
        tVarG.b();
    }
}
