package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.c0;
import com.mbridge.msdk.thrid.okhttp.i;
import com.mbridge.msdk.thrid.okhttp.internal.connection.f;
import com.mbridge.msdk.thrid.okhttp.internal.http2.n;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.v;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ boolean f45132o = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.mbridge.msdk.thrid.okhttp.a f45133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.a f45134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c0 f45135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f45136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.mbridge.msdk.thrid.okhttp.d f45137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f45138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f45139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f45140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f45141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f45142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f45143k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f45144l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f45145m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.mbridge.msdk.thrid.okhttp.internal.http.c f45146n;

    public static final class a extends WeakReference<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f45147a;

        a(g gVar, Object obj) {
            super(gVar);
            this.f45147a = obj;
        }
    }

    public g(i iVar, com.mbridge.msdk.thrid.okhttp.a aVar, com.mbridge.msdk.thrid.okhttp.d dVar, o oVar, Object obj) {
        this.f45136d = iVar;
        this.f45133a = aVar;
        this.f45137e = dVar;
        this.f45138f = oVar;
        this.f45140h = new f(aVar, i(), dVar, oVar);
        this.f45139g = obj;
    }

    private Socket g() {
        if (!f45132o && !Thread.holdsLock(this.f45136d)) {
            throw new AssertionError();
        }
        c cVar = this.f45142j;
        if (cVar == null || !cVar.f45114k) {
            return null;
        }
        return a(false, false, true);
    }

    private d i() {
        return com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(this.f45136d);
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c a(v vVar, t.a aVar, boolean z10) {
        try {
            com.mbridge.msdk.thrid.okhttp.internal.http.c cVarA = a(aVar.a(), aVar.b(), aVar.c(), vVar.t(), vVar.z(), z10).a(vVar, aVar, this);
            synchronized (this.f45136d) {
                this.f45146n = cVarA;
            }
            return cVarA;
        } catch (IOException e10) {
            throw new e(e10);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c b() {
        com.mbridge.msdk.thrid.okhttp.internal.http.c cVar;
        synchronized (this.f45136d) {
            cVar = this.f45146n;
        }
        return cVar;
    }

    public synchronized c c() {
        return this.f45142j;
    }

    public boolean d() {
        f.a aVar;
        return this.f45135c != null || ((aVar = this.f45134b) != null && aVar.b()) || this.f45140h.a();
    }

    public void e() {
        c cVar;
        Socket socketA;
        synchronized (this.f45136d) {
            cVar = this.f45142j;
            socketA = a(true, false, false);
            if (this.f45142j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            this.f45138f.connectionReleased(this.f45137e, cVar);
        }
    }

    public void f() {
        c cVar;
        Socket socketA;
        synchronized (this.f45136d) {
            cVar = this.f45142j;
            socketA = a(false, true, false);
            if (this.f45142j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(this.f45137e, (IOException) null);
            this.f45138f.connectionReleased(this.f45137e, cVar);
            this.f45138f.callEnd(this.f45137e);
        }
    }

    public c0 h() {
        return this.f45135c;
    }

    public String toString() {
        c cVarC = c();
        return cVarC != null ? cVarC.toString() : this.f45133a.toString();
    }

    public Socket b(c cVar) {
        if (!f45132o && !Thread.holdsLock(this.f45136d)) {
            throw new AssertionError();
        }
        if (this.f45146n == null && this.f45142j.f45117n.size() == 1) {
            Reference<g> reference = this.f45142j.f45117n.get(0);
            Socket socketA = a(true, false, false);
            this.f45142j = cVar;
            cVar.f45117n.add(reference);
            return socketA;
        }
        throw new IllegalStateException();
    }

    private c a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) throws Throwable {
        while (true) {
            c cVarA = a(i10, i11, i12, i13, z10);
            synchronized (this.f45136d) {
                try {
                    if (cVarA.f45115l == 0 && !cVarA.f()) {
                        return cVarA;
                    }
                    if (cVarA.a(z11)) {
                        return cVarA;
                    }
                    e();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private c a(int i10, int i11, int i12, int i13, boolean z10) throws Throwable {
        c cVar;
        Socket socketG;
        c cVar2;
        Socket socketA;
        c0 c0VarC;
        boolean z11;
        boolean z12;
        f.a aVar;
        synchronized (this.f45136d) {
            try {
                if (!this.f45144l) {
                    if (this.f45146n == null) {
                        if (!this.f45145m) {
                            cVar = this.f45142j;
                            socketG = g();
                            cVar2 = this.f45142j;
                            socketA = null;
                            if (cVar2 != null) {
                                cVar = null;
                            } else {
                                cVar2 = null;
                            }
                            if (!this.f45143k) {
                                cVar = null;
                            }
                            if (cVar2 == null) {
                                com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(this.f45136d, this.f45133a, this, null);
                                c cVar3 = this.f45142j;
                                if (cVar3 != null) {
                                    z11 = true;
                                    cVar2 = cVar3;
                                    c0VarC = null;
                                } else {
                                    c0VarC = this.f45135c;
                                }
                            } else {
                                c0VarC = null;
                            }
                            z11 = false;
                        } else {
                            throw new IOException("Canceled");
                        }
                    } else {
                        throw new IllegalStateException("codec != null");
                    }
                } else {
                    throw new IllegalStateException("released");
                }
            } finally {
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketG);
        if (cVar != null) {
            this.f45138f.connectionReleased(this.f45137e, cVar);
        }
        if (z11) {
            this.f45138f.connectionAcquired(this.f45137e, cVar2);
        }
        if (cVar2 != null) {
            this.f45135c = this.f45142j.c();
            return cVar2;
        }
        if (c0VarC != null || ((aVar = this.f45134b) != null && aVar.b())) {
            z12 = false;
        } else {
            this.f45134b = this.f45140h.c();
            z12 = true;
        }
        synchronized (this.f45136d) {
            try {
                if (this.f45145m) {
                    throw new IOException("Canceled");
                }
                if (z12) {
                    List<c0> listA = this.f45134b.a();
                    int size = listA.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            break;
                        }
                        c0 c0Var = listA.get(i14);
                        com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(this.f45136d, this.f45133a, this, c0Var);
                        c cVar4 = this.f45142j;
                        if (cVar4 != null) {
                            this.f45135c = c0Var;
                            z11 = true;
                            cVar2 = cVar4;
                            break;
                        }
                        i14++;
                    }
                }
                if (!z11) {
                    if (c0VarC == null) {
                        c0VarC = this.f45134b.c();
                    }
                    this.f45135c = c0VarC;
                    this.f45141i = 0;
                    cVar2 = new c(this.f45136d, c0VarC);
                    a(cVar2, false);
                }
            } finally {
            }
        }
        if (z11) {
            this.f45138f.connectionAcquired(this.f45137e, cVar2);
            return cVar2;
        }
        cVar2.a(i10, i11, i12, i13, z10, this.f45137e, this.f45138f);
        i().a(cVar2.c());
        synchronized (this.f45136d) {
            try {
                this.f45143k = true;
                com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.b(this.f45136d, cVar2);
                if (cVar2.f()) {
                    socketA = com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(this.f45136d, this.f45133a, this);
                    cVar2 = this.f45142j;
                }
            } finally {
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        this.f45138f.connectionAcquired(this.f45137e, cVar2);
        return cVar2;
    }

    public void a(boolean z10, com.mbridge.msdk.thrid.okhttp.internal.http.c cVar, long j10, IOException iOException) {
        c cVar2;
        Socket socketA;
        boolean z11;
        this.f45138f.responseBodyEnd(this.f45137e, j10);
        synchronized (this.f45136d) {
            if (cVar != null) {
                try {
                    if (cVar == this.f45146n) {
                        if (!z10) {
                            this.f45142j.f45115l++;
                        }
                        cVar2 = this.f45142j;
                        socketA = a(z10, false, true);
                        if (this.f45142j != null) {
                            cVar2 = null;
                        }
                        z11 = this.f45144l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IllegalStateException("expected " + this.f45146n + " but was " + cVar);
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar2 != null) {
            this.f45138f.connectionReleased(this.f45137e, cVar2);
        }
        if (iOException != null) {
            this.f45138f.callFailed(this.f45137e, com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(this.f45137e, iOException));
        } else if (z11) {
            com.mbridge.msdk.thrid.okhttp.internal.a.f45063a.a(this.f45137e, (IOException) null);
            this.f45138f.callEnd(this.f45137e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.net.Socket a(boolean r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            boolean r0 = com.mbridge.msdk.thrid.okhttp.internal.connection.g.f45132o
            if (r0 != 0) goto L13
            com.mbridge.msdk.thrid.okhttp.i r0 = r1.f45136d
            boolean r0 = java.lang.Thread.holdsLock(r0)
            if (r0 == 0) goto Ld
            goto L13
        Ld:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L13:
            r0 = 0
            if (r4 == 0) goto L18
            r1.f45146n = r0
        L18:
            r4 = 1
            if (r3 == 0) goto L1d
            r1.f45144l = r4
        L1d:
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r3 = r1.f45142j
            if (r3 == 0) goto L5d
            if (r2 == 0) goto L25
            r3.f45114k = r4
        L25:
            com.mbridge.msdk.thrid.okhttp.internal.http.c r2 = r1.f45146n
            if (r2 != 0) goto L5d
            boolean r2 = r1.f45144l
            if (r2 != 0) goto L31
            boolean r2 = r3.f45114k
            if (r2 == 0) goto L5d
        L31:
            r1.a(r3)
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.f45142j
            java.util.List<java.lang.ref.Reference<com.mbridge.msdk.thrid.okhttp.internal.connection.g>> r2 = r2.f45117n
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L59
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.f45142j
            long r3 = java.lang.System.nanoTime()
            r2.f45118o = r3
            com.mbridge.msdk.thrid.okhttp.internal.a r2 = com.mbridge.msdk.thrid.okhttp.internal.a.f45063a
            com.mbridge.msdk.thrid.okhttp.i r3 = r1.f45136d
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r4 = r1.f45142j
            boolean r2 = r2.a(r3, r4)
            if (r2 == 0) goto L59
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r2 = r1.f45142j
            java.net.Socket r2 = r2.g()
            goto L5a
        L59:
            r2 = r0
        L5a:
            r1.f45142j = r0
            r0 = r2
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.g.a(boolean, boolean, boolean):java.net.Socket");
    }

    public void a() {
        com.mbridge.msdk.thrid.okhttp.internal.http.c cVar;
        c cVar2;
        synchronized (this.f45136d) {
            this.f45145m = true;
            cVar = this.f45146n;
            cVar2 = this.f45142j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.d();
        }
    }

    public void a(IOException iOException) {
        c cVar;
        boolean z10;
        Socket socketA;
        synchronized (this.f45136d) {
            try {
                cVar = null;
                if (iOException instanceof n) {
                    com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar = ((n) iOException).f45383a;
                    if (bVar == com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM) {
                        int i10 = this.f45141i + 1;
                        this.f45141i = i10;
                        if (i10 > 1) {
                            this.f45135c = null;
                            z10 = true;
                        }
                        z10 = false;
                    } else {
                        if (bVar != com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL) {
                            this.f45135c = null;
                            z10 = true;
                        }
                        z10 = false;
                    }
                } else {
                    c cVar2 = this.f45142j;
                    if (cVar2 != null && (!cVar2.f() || (iOException instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.a))) {
                        if (this.f45142j.f45115l == 0) {
                            c0 c0Var = this.f45135c;
                            if (c0Var != null && iOException != null) {
                                this.f45140h.a(c0Var, iOException);
                            }
                            this.f45135c = null;
                        }
                        z10 = true;
                    }
                    z10 = false;
                }
                c cVar3 = this.f45142j;
                socketA = a(z10, false, true);
                if (this.f45142j == null && this.f45143k) {
                    cVar = cVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socketA);
        if (cVar != null) {
            this.f45138f.connectionReleased(this.f45137e, cVar);
        }
    }

    public void a(c cVar, boolean z10) {
        if (!f45132o && !Thread.holdsLock(this.f45136d)) {
            throw new AssertionError();
        }
        if (this.f45142j == null) {
            this.f45142j = cVar;
            this.f45143k = z10;
            cVar.f45117n.add(new a(this, this.f45139g));
            return;
        }
        throw new IllegalStateException();
    }

    private void a(c cVar) {
        int size = cVar.f45117n.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (cVar.f45117n.get(i10).get() == this) {
                cVar.f45117n.remove(i10);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
