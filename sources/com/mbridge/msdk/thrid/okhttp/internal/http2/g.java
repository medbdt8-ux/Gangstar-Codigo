package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okhttp.internal.http2.h;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements Closeable {
    static final /* synthetic */ boolean A = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ExecutorService f45260z = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp Http2Connection", true));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f45261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final j f45262b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f45264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f45265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f45266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ScheduledExecutorService f45268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExecutorService f45269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.http2.l f45270j;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f45279s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final m f45281u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final Socket f45282v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.http2.j f45283w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final l f45284x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final Set<Integer> f45285y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> f45263c = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f45271k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f45272l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f45273m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f45274n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f45275o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f45276p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f45277q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f45278r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    m f45280t = new m();

    class a extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.thrid.okhttp.internal.http2.b f45287c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
            super(str, objArr);
            this.f45286b = i10;
            this.f45287c = bVar;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            try {
                g.this.b(this.f45286b, this.f45287c);
            } catch (IOException unused) {
                g.this.h();
            }
        }
    }

    class b extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f45290c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i10, long j10) {
            super(str, objArr);
            this.f45289b = i10;
            this.f45290c = j10;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            try {
                g.this.f45283w.a(this.f45289b, this.f45290c);
            } catch (IOException unused) {
                g.this.h();
            }
        }
    }

    class c extends com.mbridge.msdk.thrid.okhttp.internal.b {
        c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            g.this.a(false, 2, 0);
        }
    }

    class d extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f45294c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Object[] objArr, int i10, List list) {
            super(str, objArr);
            this.f45293b = i10;
            this.f45294c = list;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            if (g.this.f45270j.a(this.f45293b, this.f45294c)) {
                try {
                    g.this.f45283w.a(this.f45293b, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
                    synchronized (g.this) {
                        g.this.f45285y.remove(Integer.valueOf(this.f45293b));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    class e extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f45297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f45298d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Object[] objArr, int i10, List list, boolean z10) {
            super(str, objArr);
            this.f45296b = i10;
            this.f45297c = list;
            this.f45298d = z10;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            boolean zA = g.this.f45270j.a(this.f45296b, this.f45297c, this.f45298d);
            if (zA) {
                try {
                    g.this.f45283w.a(this.f45296b, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zA || this.f45298d) {
                synchronized (g.this) {
                    g.this.f45285y.remove(Integer.valueOf(this.f45296b));
                }
            }
        }
    }

    class f extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.thrid.okio.c f45301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f45302d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f45303e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i10, com.mbridge.msdk.thrid.okio.c cVar, int i11, boolean z10) {
            super(str, objArr);
            this.f45300b = i10;
            this.f45301c = cVar;
            this.f45302d = i11;
            this.f45303e = z10;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            try {
                boolean zA = g.this.f45270j.a(this.f45300b, this.f45301c, this.f45302d, this.f45303e);
                if (zA) {
                    g.this.f45283w.a(this.f45300b, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
                }
                if (zA || this.f45303e) {
                    synchronized (g.this) {
                        g.this.f45285y.remove(Integer.valueOf(this.f45300b));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.thrid.okhttp.internal.http2.g$g, reason: collision with other inner class name */
    class C0561g extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.thrid.okhttp.internal.http2.b f45306c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0561g(String str, Object[] objArr, int i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
            super(str, objArr);
            this.f45305b = i10;
            this.f45306c = bVar;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            g.this.f45270j.a(this.f45305b, this.f45306c);
            synchronized (g.this) {
                g.this.f45285y.remove(Integer.valueOf(this.f45305b));
            }
        }
    }

    final class i extends com.mbridge.msdk.thrid.okhttp.internal.b {
        i() {
            super("OkHttp %s ping", g.this.f45264d);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            boolean z10;
            synchronized (g.this) {
                if (g.this.f45272l < g.this.f45271k) {
                    z10 = true;
                } else {
                    g.e(g.this);
                    z10 = false;
                }
            }
            if (z10) {
                g.this.h();
            } else {
                g.this.a(false, 1, 0);
            }
        }
    }

    public static abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f45317a = new a();

        static class a extends j {
            a() {
            }

            @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.g.j
            public void a(com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar) throws IOException {
                iVar.a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM);
            }
        }

        public void a(g gVar) {
        }

        public abstract void a(com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar) throws IOException;
    }

    final class k extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f45318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f45319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f45320d;

        k(boolean z10, int i10, int i11) {
            super("OkHttp %s ping %08x%08x", g.this.f45264d, Integer.valueOf(i10), Integer.valueOf(i11));
            this.f45318b = z10;
            this.f45319c = i10;
            this.f45320d = i11;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        public void b() {
            g.this.a(this.f45318b, this.f45319c, this.f45320d);
        }
    }

    class l extends com.mbridge.msdk.thrid.okhttp.internal.b implements h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.mbridge.msdk.thrid.okhttp.internal.http2.h f45322b;

        class a extends com.mbridge.msdk.thrid.okhttp.internal.b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.thrid.okhttp.internal.http2.i f45324b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar) {
                super(str, objArr);
                this.f45324b = iVar;
            }

            @Override // com.mbridge.msdk.thrid.okhttp.internal.b
            public void b() {
                try {
                    g.this.f45262b.a(this.f45324b);
                } catch (IOException e10) {
                    com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(4, "Http2Connection.Listener failure for " + g.this.f45264d, e10);
                    try {
                        this.f45324b.a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        class b extends com.mbridge.msdk.thrid.okhttp.internal.b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f45326b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m f45327c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str, Object[] objArr, boolean z10, m mVar) {
                super(str, objArr);
                this.f45326b = z10;
                this.f45327c = mVar;
            }

            @Override // com.mbridge.msdk.thrid.okhttp.internal.b
            public void b() {
                l.this.b(this.f45326b, this.f45327c);
            }
        }

        class c extends com.mbridge.msdk.thrid.okhttp.internal.b {
            c(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // com.mbridge.msdk.thrid.okhttp.internal.b
            public void b() {
                g gVar = g.this;
                gVar.f45262b.a(gVar);
            }
        }

        l(com.mbridge.msdk.thrid.okhttp.internal.http2.h hVar) {
            super("OkHttp %s", g.this.f45264d);
            this.f45322b = hVar;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a() {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.b
        protected void b() throws Throwable {
            Throwable th;
            com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar;
            com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar2 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.INTERNAL_ERROR;
            try {
                try {
                    this.f45322b.a(this);
                    while (this.f45322b.a(false, (h.b) this)) {
                    }
                    bVar = com.mbridge.msdk.thrid.okhttp.internal.http2.b.NO_ERROR;
                    try {
                        try {
                            g.this.a(bVar, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
                        } catch (IOException unused) {
                            com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar3 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR;
                            g.this.a(bVar3, bVar3);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            g.this.a(bVar, bVar2);
                        } catch (IOException unused2) {
                        }
                        com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f45322b);
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
                bVar = bVar2;
            } catch (Throwable th3) {
                th = th3;
                bVar = bVar2;
                g.this.a(bVar, bVar2);
                com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f45322b);
                throw th;
            }
            com.mbridge.msdk.thrid.okhttp.internal.c.a(this.f45322b);
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i10, int i11, int i12, boolean z10) {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(boolean z10, int i10, com.mbridge.msdk.thrid.okio.e eVar, int i11) throws IOException {
            if (g.this.b(i10)) {
                g.this.a(i10, eVar, i11, z10);
                return;
            }
            com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarA = g.this.a(i10);
            if (iVarA == null) {
                g.this.c(i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR);
                long j10 = i11;
                g.this.g(j10);
                eVar.skip(j10);
                return;
            }
            iVarA.a(eVar, i11);
            if (z10) {
                iVarA.i();
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(boolean z10, int i10, int i11, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list) {
            if (g.this.b(i10)) {
                g.this.b(i10, list, z10);
                return;
            }
            synchronized (g.this) {
                try {
                    com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarA = g.this.a(i10);
                    if (iVarA == null) {
                        if (g.this.f45267g) {
                            return;
                        }
                        g gVar = g.this;
                        if (i10 <= gVar.f45265e) {
                            return;
                        }
                        if (i10 % 2 == gVar.f45266f % 2) {
                            return;
                        }
                        com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar = new com.mbridge.msdk.thrid.okhttp.internal.http2.i(i10, g.this, false, z10, com.mbridge.msdk.thrid.okhttp.internal.c.b(list));
                        g gVar2 = g.this;
                        gVar2.f45265e = i10;
                        gVar2.f45263c.put(Integer.valueOf(i10), iVar);
                        g.f45260z.execute(new a("OkHttp %s stream %d", new Object[]{g.this.f45264d, Integer.valueOf(i10)}, iVar));
                        return;
                    }
                    iVarA.a(list);
                    if (z10) {
                        iVarA.i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(boolean z10, m mVar) {
            com.mbridge.msdk.thrid.okhttp.internal.http2.i[] iVarArr;
            long j10;
            synchronized (g.this.f45283w) {
                synchronized (g.this) {
                    try {
                        int iC = g.this.f45281u.c();
                        if (z10) {
                            g.this.f45281u.a();
                        }
                        g.this.f45281u.a(mVar);
                        int iC2 = g.this.f45281u.c();
                        iVarArr = null;
                        if (iC2 == -1 || iC2 == iC) {
                            j10 = 0;
                        } else {
                            j10 = iC2 - iC;
                            if (!g.this.f45263c.isEmpty()) {
                                iVarArr = (com.mbridge.msdk.thrid.okhttp.internal.http2.i[]) g.this.f45263c.values().toArray(new com.mbridge.msdk.thrid.okhttp.internal.http2.i[g.this.f45263c.size()]);
                            }
                        }
                    } finally {
                    }
                }
                try {
                    g gVar = g.this;
                    gVar.f45283w.a(gVar.f45281u);
                } catch (IOException unused) {
                    g.this.h();
                }
            }
            if (iVarArr != null) {
                for (com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar : iVarArr) {
                    synchronized (iVar) {
                        iVar.a(j10);
                    }
                }
            }
            g.f45260z.execute(new c("OkHttp %s settings", g.this.f45264d));
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
            if (g.this.b(i10)) {
                g.this.a(i10, bVar);
                return;
            }
            com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarC = g.this.c(i10);
            if (iVarC != null) {
                iVarC.d(bVar);
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(boolean z10, m mVar) {
            try {
                g.this.f45268h.execute(new b("OkHttp %s ACK Settings", new Object[]{g.this.f45264d}, z10, mVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(boolean z10, int i10, int i11) {
            if (!z10) {
                try {
                    g.this.f45268h.execute(g.this.new k(true, i10, i11));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            synchronized (g.this) {
                try {
                    if (i10 == 1) {
                        g.c(g.this);
                    } else if (i10 == 2) {
                        g.h(g.this);
                    } else if (i10 == 3) {
                        g.i(g.this);
                        g.this.notifyAll();
                    }
                } finally {
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar, com.mbridge.msdk.thrid.okio.f fVar) {
            com.mbridge.msdk.thrid.okhttp.internal.http2.i[] iVarArr;
            fVar.j();
            synchronized (g.this) {
                iVarArr = (com.mbridge.msdk.thrid.okhttp.internal.http2.i[]) g.this.f45263c.values().toArray(new com.mbridge.msdk.thrid.okhttp.internal.http2.i[g.this.f45263c.size()]);
                g.this.f45267g = true;
            }
            for (com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar : iVarArr) {
                if (iVar.c() > i10 && iVar.f()) {
                    iVar.d(com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM);
                    g.this.c(iVar.c());
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i10, long j10) {
            if (i10 == 0) {
                synchronized (g.this) {
                    g gVar = g.this;
                    gVar.f45279s += j10;
                    gVar.notifyAll();
                }
                return;
            }
            com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarA = g.this.a(i10);
            if (iVarA != null) {
                synchronized (iVarA) {
                    iVarA.a(j10);
                }
            }
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.http2.h.b
        public void a(int i10, int i11, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list) {
            g.this.a(i11, list);
        }
    }

    g(h hVar) {
        m mVar = new m();
        this.f45281u = mVar;
        this.f45285y = new LinkedHashSet();
        this.f45270j = hVar.f45313f;
        boolean z10 = hVar.f45314g;
        this.f45261a = z10;
        this.f45262b = hVar.f45312e;
        int i10 = z10 ? 1 : 2;
        this.f45266f = i10;
        if (z10) {
            this.f45266f = i10 + 2;
        }
        if (z10) {
            this.f45280t.a(7, 16777216);
        }
        String str = hVar.f45309b;
        this.f45264d = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp %s Writer", str), false));
        this.f45268h = scheduledThreadPoolExecutor;
        if (hVar.f45315h != 0) {
            i iVar = new i();
            long j10 = hVar.f45315h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, j10, j10, TimeUnit.MILLISECONDS);
        }
        this.f45269i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp %s Push Observer", str), true));
        mVar.a(7, 65535);
        mVar.a(5, 16384);
        this.f45279s = mVar.c();
        this.f45282v = hVar.f45308a;
        this.f45283w = new com.mbridge.msdk.thrid.okhttp.internal.http2.j(hVar.f45311d, z10);
        this.f45284x = new l(new com.mbridge.msdk.thrid.okhttp.internal.http2.h(hVar.f45310c, z10));
    }

    static /* synthetic */ long c(g gVar) {
        long j10 = gVar.f45272l;
        gVar.f45272l = 1 + j10;
        return j10;
    }

    static /* synthetic */ long e(g gVar) {
        long j10 = gVar.f45271k;
        gVar.f45271k = 1 + j10;
        return j10;
    }

    static /* synthetic */ long h(g gVar) {
        long j10 = gVar.f45274n;
        gVar.f45274n = 1 + j10;
        return j10;
    }

    static /* synthetic */ long i(g gVar) {
        long j10 = gVar.f45276p;
        gVar.f45276p = 1 + j10;
        return j10;
    }

    boolean b(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.NO_ERROR, com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL);
    }

    public void flush() throws IOException {
        this.f45283w.flush();
    }

    public synchronized int k() {
        return this.f45281u.b(Integer.MAX_VALUE);
    }

    void l() {
        synchronized (this) {
            try {
                long j10 = this.f45274n;
                long j11 = this.f45273m;
                if (j10 < j11) {
                    return;
                }
                this.f45273m = j11 + 1;
                this.f45277q = System.nanoTime() + 1000000000;
                try {
                    this.f45268h.execute(new c("OkHttp %s ping", this.f45264d));
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m() throws IOException {
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        try {
            com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar = com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR;
            a(bVar, bVar);
        } catch (IOException unused) {
        }
    }

    synchronized com.mbridge.msdk.thrid.okhttp.internal.http2.i c(int i10) {
        com.mbridge.msdk.thrid.okhttp.internal.http2.i iVarRemove;
        iVarRemove = this.f45263c.remove(Integer.valueOf(i10));
        notifyAll();
        return iVarRemove;
    }

    public synchronized boolean f(long j10) {
        if (this.f45267g) {
            return false;
        }
        if (this.f45274n < this.f45273m) {
            if (j10 >= this.f45277q) {
                return false;
            }
        }
        return true;
    }

    synchronized void g(long j10) {
        long j11 = this.f45278r + j10;
        this.f45278r = j11;
        if (j11 >= this.f45280t.c() / 2) {
            a(0, this.f45278r);
            this.f45278r = 0L;
        }
    }

    synchronized com.mbridge.msdk.thrid.okhttp.internal.http2.i a(int i10) {
        return this.f45263c.get(Integer.valueOf(i10));
    }

    void b(int i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) throws IOException {
        this.f45283w.a(i10, bVar);
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Socket f45308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f45309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        com.mbridge.msdk.thrid.okio.e f45310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.mbridge.msdk.thrid.okio.d f45311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        j f45312e = j.f45317a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.mbridge.msdk.thrid.okhttp.internal.http2.l f45313f = com.mbridge.msdk.thrid.okhttp.internal.http2.l.f45380a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f45314g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f45315h;

        public h(boolean z10) {
            this.f45314g = z10;
        }

        public h a(Socket socket, String str, com.mbridge.msdk.thrid.okio.e eVar, com.mbridge.msdk.thrid.okio.d dVar) {
            this.f45308a = socket;
            this.f45309b = str;
            this.f45310c = eVar;
            this.f45311d = dVar;
            return this;
        }

        public h a(j jVar) {
            this.f45312e = jVar;
            return this;
        }

        public h a(int i10) {
            this.f45315h = i10;
            return this;
        }

        public g a() {
            return new g(this);
        }
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http2.i a(List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list, boolean z10) throws IOException {
        return a(0, list, z10);
    }

    void b(int i10, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list, boolean z10) {
        try {
            a(new e("OkHttp %s Push Headers[%s]", new Object[]{this.f45264d, Integer.valueOf(i10)}, i10, list, z10));
        } catch (RejectedExecutionException unused) {
        }
    }

    void c(int i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
        try {
            this.f45268h.execute(new a("OkHttp %s stream %d", new Object[]{this.f45264d, Integer.valueOf(i10)}, i10, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    private com.mbridge.msdk.thrid.okhttp.internal.http2.i a(int i10, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list, boolean z10) throws IOException {
        int i11;
        com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar;
        boolean z11;
        boolean z12 = !z10;
        synchronized (this.f45283w) {
            try {
                synchronized (this) {
                    try {
                        if (this.f45266f > 1073741823) {
                            a(com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM);
                        }
                        if (!this.f45267g) {
                            i11 = this.f45266f;
                            this.f45266f = i11 + 2;
                            iVar = new com.mbridge.msdk.thrid.okhttp.internal.http2.i(i11, this, z12, false, null);
                            z11 = !z10 || this.f45279s == 0 || iVar.f45343b == 0;
                            if (iVar.g()) {
                                this.f45263c.put(Integer.valueOf(i11), iVar);
                            }
                        } else {
                            throw new com.mbridge.msdk.thrid.okhttp.internal.http2.a();
                        }
                    } finally {
                    }
                }
                if (i10 == 0) {
                    this.f45283w.a(z12, i11, i10, list);
                } else if (!this.f45261a) {
                    this.f45283w.a(i10, i11, list);
                } else {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z11) {
            this.f45283w.flush();
        }
        return iVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.f45283w.h());
        r6 = r2;
        r8.f45279s -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r9, boolean r10, com.mbridge.msdk.thrid.okio.c r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r12 = r8.f45283w
            r12.a(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L67
            monitor-enter(r8)
        L12:
            long r4 = r8.f45279s     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L32
            java.util.Map<java.lang.Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> r2 = r8.f45263c     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            if (r2 == 0) goto L2a
            r8.wait()     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            goto L12
        L28:
            r9 = move-exception
            goto L65
        L2a:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
            throw r9     // Catch: java.lang.Throwable -> L28 java.lang.InterruptedException -> L58
        L32:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L28
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L28
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r4 = r8.f45283w     // Catch: java.lang.Throwable -> L28
            int r4 = r4.h()     // Catch: java.lang.Throwable -> L28
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L28
            long r4 = r8.f45279s     // Catch: java.lang.Throwable -> L28
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L28
            long r4 = r4 - r6
            r8.f45279s = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            long r12 = r12 - r6
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r4 = r8.f45283w
            if (r10 == 0) goto L53
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L53
            r5 = 1
            goto L54
        L53:
            r5 = r3
        L54:
            r4.a(r5, r9, r11, r2)
            goto Ld
        L58:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L28
            r9.interrupt()     // Catch: java.lang.Throwable -> L28
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L28
            r9.<init>()     // Catch: java.lang.Throwable -> L28
            throw r9     // Catch: java.lang.Throwable -> L28
        L65:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L28
            throw r9
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.g.a(int, boolean, com.mbridge.msdk.thrid.okio.c, long):void");
    }

    void a(int i10, long j10) {
        try {
            this.f45268h.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.f45264d, Integer.valueOf(i10)}, i10, j10));
        } catch (RejectedExecutionException unused) {
        }
    }

    void a(boolean z10, int i10, int i11) {
        try {
            this.f45283w.a(z10, i10, i11);
        } catch (IOException unused) {
            h();
        }
    }

    public void a(com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) throws IOException {
        synchronized (this.f45283w) {
            synchronized (this) {
                if (this.f45267g) {
                    return;
                }
                this.f45267g = true;
                this.f45283w.a(this.f45265e, bVar, com.mbridge.msdk.thrid.okhttp.internal.c.f45065a);
            }
        }
    }

    void a(com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar2) throws IOException {
        if (!A && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        com.mbridge.msdk.thrid.okhttp.internal.http2.i[] iVarArr = null;
        try {
            a(bVar);
            e = null;
        } catch (IOException e10) {
            e = e10;
        }
        synchronized (this) {
            try {
                if (!this.f45263c.isEmpty()) {
                    iVarArr = (com.mbridge.msdk.thrid.okhttp.internal.http2.i[]) this.f45263c.values().toArray(new com.mbridge.msdk.thrid.okhttp.internal.http2.i[this.f45263c.size()]);
                    this.f45263c.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVarArr != null) {
            for (com.mbridge.msdk.thrid.okhttp.internal.http2.i iVar : iVarArr) {
                try {
                    iVar.a(bVar2);
                } catch (IOException e11) {
                    if (e != null) {
                        e = e11;
                    }
                }
            }
        }
        try {
            this.f45283w.close();
        } catch (IOException e12) {
            if (e == null) {
                e = e12;
            }
        }
        try {
            this.f45282v.close();
        } catch (IOException e13) {
            e = e13;
        }
        this.f45268h.shutdown();
        this.f45269i.shutdown();
        if (e != null) {
            throw e;
        }
    }

    void a(boolean z10) throws IOException {
        if (z10) {
            this.f45283w.d();
            this.f45283w.b(this.f45280t);
            if (this.f45280t.c() != 65535) {
                this.f45283w.a(0, r5 - 65535);
            }
        }
        new Thread(this.f45284x).start();
    }

    void a(int i10, List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> list) {
        synchronized (this) {
            try {
                if (this.f45285y.contains(Integer.valueOf(i10))) {
                    c(i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR);
                    return;
                }
                this.f45285y.add(Integer.valueOf(i10));
                try {
                    a(new d("OkHttp %s Push Request[%s]", new Object[]{this.f45264d, Integer.valueOf(i10)}, i10, list));
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(int i10, com.mbridge.msdk.thrid.okio.e eVar, int i11, boolean z10) throws IOException {
        com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
        long j10 = i11;
        eVar.e(j10);
        eVar.b(cVar, j10);
        if (cVar.size() == j10) {
            a(new f("OkHttp %s Push Data[%s]", new Object[]{this.f45264d, Integer.valueOf(i10)}, i10, cVar, i11, z10));
            return;
        }
        throw new IOException(cVar.size() + " != " + i11);
    }

    void a(int i10, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar) {
        a(new C0561g("OkHttp %s Push Reset[%s]", new Object[]{this.f45264d, Integer.valueOf(i10)}, i10, bVar));
    }

    private synchronized void a(com.mbridge.msdk.thrid.okhttp.internal.b bVar) {
        if (!this.f45267g) {
            this.f45269i.execute(bVar);
        }
    }
}
