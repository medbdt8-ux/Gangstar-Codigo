package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okhttp.internal.http2.c;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okio.s;
import com.mbridge.msdk.thrid.okio.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ boolean f45341l = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f45342a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f45343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f45344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final g f45345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Deque<r> f45346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f45348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final a f45349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final c f45350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final c f45351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.mbridge.msdk.thrid.okhttp.internal.http2.b f45352k;

    class c extends com.mbridge.msdk.thrid.okio.a {
        c() {
        }

        @Override // com.mbridge.msdk.thrid.okio.a
        protected IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.mbridge.msdk.thrid.okio.a
        protected void j() {
            i.this.c(com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
            i.this.f45345d.l();
        }

        public void k() throws IOException {
            if (i()) {
                throw b((IOException) null);
            }
        }
    }

    i(int i10, g gVar, boolean z10, boolean z11, r rVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f45346e = arrayDeque;
        this.f45350i = new c();
        this.f45351j = new c();
        this.f45352k = null;
        if (gVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.f45344c = i10;
        this.f45345d = gVar;
        this.f45343b = gVar.f45281u.c();
        b bVar = new b(gVar.f45280t.c());
        this.f45348g = bVar;
        a aVar = new a();
        this.f45349h = aVar;
        bVar.f45363e = z11;
        aVar.f45356c = z10;
        if (rVar != null) {
            arrayDeque.add(rVar);
        }
        if (f() && rVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!f() && rVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    static /* synthetic */ c.a b(i iVar) {
        iVar.getClass();
        return null;
    }

    public int c() {
        return this.f45344c;
    }

    public com.mbridge.msdk.thrid.okio.r d() {
        synchronized (this) {
            try {
                if (!this.f45347f && !f()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f45349h;
    }

    public s e() {
        return this.f45348g;
    }

    public boolean f() {
        return this.f45345d.f45261a == ((this.f45344c & 1) == 1);
    }

    public synchronized boolean g() {
        try {
            if (this.f45352k != null) {
                return false;
            }
            b bVar = this.f45348g;
            if (bVar.f45363e || bVar.f45362d) {
                a aVar = this.f45349h;
                if (aVar.f45356c || aVar.f45355b) {
                    if (this.f45347f) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public t h() {
        return this.f45350i;
    }

    void i() {
        boolean zG;
        if (!f45341l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.f45348g.f45363e = true;
            zG = g();
            notifyAll();
        }
        if (zG) {
            return;
        }
        this.f45345d.c(this.f45344c);
    }

    public synchronized r j() throws IOException {
        this.f45350i.h();
        while (this.f45346e.isEmpty() && this.f45352k == null) {
            try {
                k();
            } catch (Throwable th) {
                this.f45350i.k();
                throw th;
            }
        }
        this.f45350i.k();
        if (this.f45346e.isEmpty()) {
            throw new n(this.f45352k);
        }
        return this.f45346e.removeFirst();
    }

    void k() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public t l() {
        return this.f45351j;
    }

    private boolean b(com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
        if (!f45341l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                if (this.f45352k != null) {
                    return false;
                }
                if (this.f45348g.f45363e && this.f45349h.f45356c) {
                    return false;
                }
                this.f45352k = bVar;
                notifyAll();
                this.f45345d.c(this.f45344c);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) throws IOException {
        if (b(bVar)) {
            this.f45345d.b(this.f45344c, bVar);
        }
    }

    public void c(com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
        if (b(bVar)) {
            this.f45345d.c(this.f45344c, bVar);
        }
    }

    final class a implements com.mbridge.msdk.thrid.okio.r {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final /* synthetic */ boolean f45353e = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.mbridge.msdk.thrid.okio.c f45354a = new com.mbridge.msdk.thrid.okio.c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f45355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f45356c;

        a() {
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j10) throws IOException {
            if (!f45353e && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            this.f45354a.a(cVar, j10);
            while (this.f45354a.size() >= 16384) {
                a(false);
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.r
        public t b() {
            return i.this.f45351j;
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!f45353e && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                try {
                    if (this.f45355b) {
                        return;
                    }
                    if (!i.this.f45349h.f45356c) {
                        if (this.f45354a.size() > 0) {
                            while (this.f45354a.size() > 0) {
                                a(true);
                            }
                        } else {
                            i iVar = i.this;
                            iVar.f45345d.a(iVar.f45344c, true, (com.mbridge.msdk.thrid.okio.c) null, 0L);
                        }
                    }
                    synchronized (i.this) {
                        this.f45355b = true;
                    }
                    i.this.f45345d.flush();
                    i.this.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.r, java.io.Flushable
        public void flush() throws IOException {
            if (!f45353e && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                i.this.b();
            }
            while (this.f45354a.size() > 0) {
                a(false);
                i.this.f45345d.flush();
            }
        }

        private void a(boolean z10) throws IOException {
            i iVar;
            long jMin;
            i iVar2;
            synchronized (i.this) {
                i.this.f45351j.h();
                while (true) {
                    try {
                        iVar = i.this;
                        if (iVar.f45343b > 0 || this.f45356c || this.f45355b || iVar.f45352k != null) {
                            break;
                        } else {
                            iVar.k();
                        }
                    } finally {
                        i.this.f45351j.k();
                    }
                }
                iVar.f45351j.k();
                i.this.b();
                jMin = Math.min(i.this.f45343b, this.f45354a.size());
                iVar2 = i.this;
                iVar2.f45343b -= jMin;
            }
            iVar2.f45351j.h();
            try {
                i iVar3 = i.this;
                iVar3.f45345d.a(iVar3.f45344c, z10 && jMin == this.f45354a.size(), this.f45354a, jMin);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list) {
        boolean zG;
        if (!f45341l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.f45347f = true;
            this.f45346e.add(com.mbridge.msdk.thrid.okhttp.internal.c.b(list));
            zG = g();
            notifyAll();
        }
        if (zG) {
            return;
        }
        this.f45345d.c(this.f45344c);
    }

    synchronized void d(com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
        if (this.f45352k == null) {
            this.f45352k = bVar;
            notifyAll();
        }
    }

    void a(com.mbridge.msdk.thrid.okio.e eVar, int i10) throws IOException {
        if (!f45341l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.f45348g.a(eVar, i10);
    }

    void b() throws IOException {
        a aVar = this.f45349h;
        if (!aVar.f45355b) {
            if (!aVar.f45356c) {
                if (this.f45352k != null) {
                    throw new n(this.f45352k);
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a() throws java.io.IOException {
        /*
            r2 = this;
            boolean r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.f45341l
            if (r0 != 0) goto L11
            boolean r0 = java.lang.Thread.holdsLock(r2)
            if (r0 != 0) goto Lb
            goto L11
        Lb:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L11:
            monitor-enter(r2)
            com.mbridge.msdk.thrid.okhttp.internal.http2.i$b r0 = r2.f45348g     // Catch: java.lang.Throwable -> L27
            boolean r1 = r0.f45363e     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L2b
            boolean r0 = r0.f45362d     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L2b
            com.mbridge.msdk.thrid.okhttp.internal.http2.i$a r0 = r2.f45349h     // Catch: java.lang.Throwable -> L27
            boolean r1 = r0.f45356c     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L29
            boolean r0 = r0.f45355b     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L2b
            goto L29
        L27:
            r0 = move-exception
            goto L43
        L29:
            r0 = 1
            goto L2c
        L2b:
            r0 = 0
        L2c:
            boolean r1 = r2.g()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L39
            com.mbridge.msdk.thrid.okhttp.internal.http2.b r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL
            r2.a(r0)
            goto L42
        L39:
            if (r1 != 0) goto L42
            com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = r2.f45345d
            int r1 = r2.f45344c
            r0.c(r1)
        L42:
            return
        L43:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.i.a():void");
    }

    private final class b implements s {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final /* synthetic */ boolean f45358g = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.mbridge.msdk.thrid.okio.c f45359a = new com.mbridge.msdk.thrid.okio.c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.mbridge.msdk.thrid.okio.c f45360b = new com.mbridge.msdk.thrid.okio.c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f45361c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f45362d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f45363e;

        b(long j10) {
            this.f45361c = j10;
        }

        private void f(long j10) {
            if (!f45358g && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            i.this.f45345d.g(j10);
        }

        void a(com.mbridge.msdk.thrid.okio.e eVar, long j10) throws IOException {
            boolean z10;
            boolean z11;
            long size;
            if (!f45358g && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            while (j10 > 0) {
                synchronized (i.this) {
                    z10 = this.f45363e;
                    z11 = this.f45360b.size() + j10 > this.f45361c;
                }
                if (z11) {
                    eVar.skip(j10);
                    i.this.c(com.mbridge.msdk.thrid.okhttp.internal.http2.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    eVar.skip(j10);
                    return;
                }
                long jB = eVar.b(this.f45359a, j10);
                if (jB == -1) {
                    throw new EOFException();
                }
                j10 -= jB;
                synchronized (i.this) {
                    try {
                        if (this.f45362d) {
                            size = this.f45359a.size();
                            this.f45359a.k();
                        } else {
                            boolean z12 = this.f45360b.size() == 0;
                            this.f45360b.a(this.f45359a);
                            if (z12) {
                                i.this.notifyAll();
                            }
                            size = 0;
                        }
                    } finally {
                    }
                }
                if (size > 0) {
                    f(size);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
        @Override // com.mbridge.msdk.thrid.okio.s
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long b(com.mbridge.msdk.thrid.okio.c r12, long r13) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.i.b.b(com.mbridge.msdk.thrid.okio.c, long):long");
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long size;
            synchronized (i.this) {
                try {
                    this.f45362d = true;
                    size = this.f45360b.size();
                    this.f45360b.k();
                    if (!i.this.f45346e.isEmpty()) {
                        i.b(i.this);
                    }
                    i.this.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (size > 0) {
                f(size);
            }
            i.this.a();
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public t b() {
            return i.this.f45350i;
        }
    }

    void a(long j10) {
        this.f45343b += j10;
        if (j10 > 0) {
            notifyAll();
        }
    }
}
