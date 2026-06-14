package com.mbridge.msdk.thrid.okhttp;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
final class x implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f45557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.http.j f45558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okio.a f45559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f45560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final y f45561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f45562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45563g;

    class a extends com.mbridge.msdk.thrid.okio.a {
        a() {
        }

        @Override // com.mbridge.msdk.thrid.okio.a
        protected void j() {
            x.this.cancel();
        }
    }

    final class b extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ boolean f45565d = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f45566b;

        b(e eVar) {
            super("OkHttp %s", x.this.e());
            this.f45566b = eVar;
        }

        void a(ExecutorService executorService) {
            if (!f45565d && Thread.holdsLock(x.this.f45557a.j())) {
                throw new AssertionError();
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    x.this.f45560d.callFailed(x.this, interruptedIOException);
                    this.f45566b.a(x.this, interruptedIOException);
                    x.this.f45557a.j().b(this);
                }
            } catch (Throwable th) {
                x.this.f45557a.j().b(this);
                throw th;
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        protected void b() {
            x.this.f45559c.h();
            boolean z10 = false;
            try {
                try {
                    try {
                        this.f45566b.a(x.this, x.this.c());
                        x.this.f45557a.j().b(this);
                    } catch (IOException e10) {
                        e = e10;
                        z10 = true;
                        IOException iOExceptionA = x.this.a(e);
                        if (z10) {
                            com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(4, "Callback failure for " + x.this.f(), iOExceptionA);
                        } else {
                            x.this.f45560d.callFailed(x.this, iOExceptionA);
                            this.f45566b.a(x.this, iOExceptionA);
                        }
                        x.this.f45557a.j().b(this);
                    } catch (Throwable th) {
                        th = th;
                        z10 = true;
                        x.this.cancel();
                        if (!z10) {
                            this.f45566b.a(x.this, new IOException("canceled due to " + th));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    x.this.f45557a.j().b(this);
                    throw th2;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        x c() {
            return x.this;
        }

        String d() {
            return x.this.f45561e.g().g();
        }
    }

    private x(v vVar, y yVar, boolean z10) {
        this.f45557a = vVar;
        this.f45561e = yVar;
        this.f45562f = z10;
        this.f45558b = new com.mbridge.msdk.thrid.okhttp.internal.http.j(vVar, z10);
        a aVar = new a();
        this.f45559c = aVar;
        aVar.a(vVar.b(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x clone() {
        return a(this.f45557a, this.f45561e, this.f45562f);
    }

    a0 c() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f45557a.p());
        arrayList.add(this.f45558b);
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.http.a(this.f45557a.i()));
        this.f45557a.q();
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.cache.a(null));
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.connection.a(this.f45557a));
        if (!this.f45562f) {
            arrayList.addAll(this.f45557a.r());
        }
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.http.b(this.f45562f));
        a0 a0VarA = new com.mbridge.msdk.thrid.okhttp.internal.http.g(arrayList, null, null, null, 0, this.f45561e, this, this.f45560d, this.f45557a.e(), this.f45557a.y(), this.f45557a.C()).a(this.f45561e);
        if (!this.f45558b.b()) {
            return a0VarA;
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(a0VarA);
        throw new IOException("Canceled");
    }

    @Override // com.mbridge.msdk.thrid.okhttp.d
    public void cancel() {
        this.f45558b.a();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.d
    public a0 d() throws IOException {
        synchronized (this) {
            if (this.f45563g) {
                throw new IllegalStateException("Already Executed");
            }
            this.f45563g = true;
        }
        a();
        this.f45559c.h();
        this.f45560d.callStart(this);
        try {
            try {
                this.f45557a.j().a(this);
                a0 a0VarC = c();
                if (a0VarC != null) {
                    return a0VarC;
                }
                throw new IOException("Canceled");
            } catch (IOException e10) {
                IOException iOExceptionA = a(e10);
                this.f45560d.callFailed(this, iOExceptionA);
                throw iOExceptionA;
            }
        } finally {
            this.f45557a.j().b(this);
        }
        this.f45557a.j().b(this);
    }

    String e() {
        return this.f45561e.g().l();
    }

    String f() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(h() ? "canceled " : "");
        sb2.append(this.f45562f ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb2.append(" to ");
        sb2.append(e());
        return sb2.toString();
    }

    @Override // com.mbridge.msdk.thrid.okhttp.d
    public boolean h() {
        return this.f45558b.b();
    }

    static x a(v vVar, y yVar, boolean z10) {
        x xVar = new x(vVar, yVar, z10);
        xVar.f45560d = vVar.l().a(xVar);
        return xVar;
    }

    IOException a(IOException iOException) {
        if (!this.f45559c.i()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private void a() {
        this.f45558b.a(com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a("response.body().close()"));
    }

    @Override // com.mbridge.msdk.thrid.okhttp.d
    public void a(e eVar) {
        synchronized (this) {
            if (!this.f45563g) {
                this.f45563g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        a();
        this.f45560d.callStart(this);
        this.f45557a.j().a(new b(eVar));
    }
}
