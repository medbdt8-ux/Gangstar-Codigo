package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.r;
import java.io.Closeable;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final y f44914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final w f44915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f44916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f44917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final q f44918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final r f44919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final b0 f44920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final a0 f44921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final a0 f44922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final a0 f44923j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final long f44924k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final long f44925l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile c f44926m;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        y f44927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        w f44928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f44929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f44930d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        q f44931e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        r.a f44932f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        b0 f44933g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        a0 f44934h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        a0 f44935i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        a0 f44936j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f44937k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f44938l;

        public a() {
            this.f44929c = -1;
            this.f44932f = new r.a();
        }

        public a a(y yVar) {
            this.f44927a = yVar;
            return this;
        }

        public a b(String str, String str2) {
            this.f44932f.c(str, str2);
            return this;
        }

        public a c(a0 a0Var) {
            if (a0Var != null) {
                a("networkResponse", a0Var);
            }
            this.f44934h = a0Var;
            return this;
        }

        public a d(a0 a0Var) {
            if (a0Var != null) {
                b(a0Var);
            }
            this.f44936j = a0Var;
            return this;
        }

        private void b(a0 a0Var) {
            if (a0Var.f44920g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public a a(w wVar) {
            this.f44928b = wVar;
            return this;
        }

        public a a(int i10) {
            this.f44929c = i10;
            return this;
        }

        a(a0 a0Var) {
            this.f44929c = -1;
            this.f44927a = a0Var.f44914a;
            this.f44928b = a0Var.f44915b;
            this.f44929c = a0Var.f44916c;
            this.f44930d = a0Var.f44917d;
            this.f44931e = a0Var.f44918e;
            this.f44932f = a0Var.f44919f.a();
            this.f44933g = a0Var.f44920g;
            this.f44934h = a0Var.f44921h;
            this.f44935i = a0Var.f44922i;
            this.f44936j = a0Var.f44923j;
            this.f44937k = a0Var.f44924k;
            this.f44938l = a0Var.f44925l;
        }

        public a a(String str) {
            this.f44930d = str;
            return this;
        }

        public a b(long j10) {
            this.f44937k = j10;
            return this;
        }

        public a a(q qVar) {
            this.f44931e = qVar;
            return this;
        }

        public a a(String str, String str2) {
            this.f44932f.a(str, str2);
            return this;
        }

        public a a(r rVar) {
            this.f44932f = rVar.a();
            return this;
        }

        public a a(b0 b0Var) {
            this.f44933g = b0Var;
            return this;
        }

        public a a(a0 a0Var) {
            if (a0Var != null) {
                a("cacheResponse", a0Var);
            }
            this.f44935i = a0Var;
            return this;
        }

        private void a(String str, a0 a0Var) {
            if (a0Var.f44920g == null) {
                if (a0Var.f44921h == null) {
                    if (a0Var.f44922i == null) {
                        if (a0Var.f44923j == null) {
                            return;
                        }
                        throw new IllegalArgumentException(str + ".priorResponse != null");
                    }
                    throw new IllegalArgumentException(str + ".cacheResponse != null");
                }
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            throw new IllegalArgumentException(str + ".body != null");
        }

        public a a(long j10) {
            this.f44938l = j10;
            return this;
        }

        public a0 a() {
            if (this.f44927a != null) {
                if (this.f44928b != null) {
                    if (this.f44929c >= 0) {
                        if (this.f44930d != null) {
                            return new a0(this);
                        }
                        throw new IllegalStateException("message == null");
                    }
                    throw new IllegalStateException("code < 0: " + this.f44929c);
                }
                throw new IllegalStateException("protocol == null");
            }
            throw new IllegalStateException("request == null");
        }
    }

    a0(a aVar) {
        this.f44914a = aVar.f44927a;
        this.f44915b = aVar.f44928b;
        this.f44916c = aVar.f44929c;
        this.f44917d = aVar.f44930d;
        this.f44918e = aVar.f44931e;
        this.f44919f = aVar.f44932f.a();
        this.f44920g = aVar.f44933g;
        this.f44921h = aVar.f44934h;
        this.f44922i = aVar.f44935i;
        this.f44923j = aVar.f44936j;
        this.f44924k = aVar.f44937k;
        this.f44925l = aVar.f44938l;
    }

    public String a(String str, String str2) {
        String strB = this.f44919f.b(str);
        return strB != null ? strB : str2;
    }

    public String b(String str) {
        return a(str, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b0 b0Var = this.f44920g;
        if (b0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        b0Var.close();
    }

    public b0 d() {
        return this.f44920g;
    }

    public c h() {
        c cVar = this.f44926m;
        if (cVar != null) {
            return cVar;
        }
        c cVarA = c.a(this.f44919f);
        this.f44926m = cVarA;
        return cVarA;
    }

    public int k() {
        return this.f44916c;
    }

    public q l() {
        return this.f44918e;
    }

    public r m() {
        return this.f44919f;
    }

    public boolean n() {
        int i10 = this.f44916c;
        return i10 >= 200 && i10 < 300;
    }

    public String o() {
        return this.f44917d;
    }

    public a p() {
        return new a(this);
    }

    public a0 q() {
        return this.f44923j;
    }

    public long r() {
        return this.f44925l;
    }

    public y s() {
        return this.f44914a;
    }

    public long t() {
        return this.f44924k;
    }

    public String toString() {
        return "Response{protocol=" + this.f44915b + ", code=" + this.f44916c + ", message=" + this.f44917d + ", url=" + this.f44914a.g() + '}';
    }
}
