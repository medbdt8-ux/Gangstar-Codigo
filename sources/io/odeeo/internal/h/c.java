package io.odeeo.internal.h;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.h.b;
import io.odeeo.internal.h.e;
import io.odeeo.internal.h.f;
import io.odeeo.internal.h.g;
import io.odeeo.internal.h.h;
import io.odeeo.internal.h.m;
import io.odeeo.internal.r0.v;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.w0.e3;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.q1;
import io.odeeo.internal.w0.q3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi(18)
public class c implements io.odeeo.internal.h.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UUID f72225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m.g f72226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f72227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<String, String> f72228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f72229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f72230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f72231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f72232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f72233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f72234l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f72235m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<io.odeeo.internal.h.b> f72236n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Set<f> f72237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Set<io.odeeo.internal.h.b> f72238p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f72239q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public m f72240r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.h.b f72241s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.h.b f72242t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Looper f72243u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Handler f72244v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f72245w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public byte[] f72246x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public volatile d f72247y;

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f72251d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f72253f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<String, String> f72248a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public UUID f72249b = io.odeeo.internal.d.h.f70989d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m.g f72250c = o.f72302d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public v f72254g = new io.odeeo.internal.r0.r();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f72252e = new int[0];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f72255h = 300000;

        public c build(r rVar) {
            return new c(this.f72249b, this.f72250c, rVar, this.f72248a, this.f72251d, this.f72252e, this.f72253f, this.f72254g, this.f72255h);
        }

        public b setKeyRequestParameters(@Nullable Map<String, String> map) {
            this.f72248a.clear();
            if (map != null) {
                this.f72248a.putAll(map);
            }
            return this;
        }

        public b setLoadErrorHandlingPolicy(v vVar) {
            this.f72254g = (v) io.odeeo.internal.s0.a.checkNotNull(vVar);
            return this;
        }

        public b setMultiSession(boolean z10) {
            this.f72251d = z10;
            return this;
        }

        public b setPlayClearSamplesWithoutKeys(boolean z10) {
            this.f72253f = z10;
            return this;
        }

        public b setSessionKeepaliveMs(long j10) {
            io.odeeo.internal.s0.a.checkArgument(j10 > 0 || j10 == -9223372036854775807L);
            this.f72255h = j10;
            return this;
        }

        public b setUseDrmSessionsForClearContent(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                io.odeeo.internal.s0.a.checkArgument(z10);
            }
            this.f72252e = (int[]) iArr.clone();
            return this;
        }

        public b setUuidAndExoMediaDrmProvider(UUID uuid, m.g gVar) {
            this.f72249b = (UUID) io.odeeo.internal.s0.a.checkNotNull(uuid);
            this.f72250c = (m.g) io.odeeo.internal.s0.a.checkNotNull(gVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.h.c$c, reason: collision with other inner class name */
    public class C0967c implements m.d {
        public C0967c() {
        }

        @Override // io.odeeo.internal.h.m.d
        public void onEvent(m mVar, @Nullable byte[] bArr, int i10, int i11, @Nullable byte[] bArr2) {
            ((d) io.odeeo.internal.s0.a.checkNotNull(c.this.f72247y)).obtainMessage(i10, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (io.odeeo.internal.h.b bVar : c.this.f72236n) {
                if (bVar.hasSessionId(bArr)) {
                    bVar.onMediaDrmEvent(message.what);
                    return;
                }
            }
        }
    }

    public static final class e extends Exception {
        public e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    public class f implements h.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final g.a f72258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.h.f f72259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f72260d;

        public f(g.a aVar) {
            this.f72258b = aVar;
        }

        public void acquire(final io.odeeo.internal.d.t tVar) {
            ((Handler) io.odeeo.internal.s0.a.checkNotNull(c.this.f72244v)).post(new Runnable() { // from class: gb.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54953a.a(tVar);
                }
            });
        }

        @Override // io.odeeo.internal.h.h.b
        public void release() {
            g0.postOrRun((Handler) io.odeeo.internal.s0.a.checkNotNull(c.this.f72244v), new Runnable() { // from class: gb.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54952a.b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(io.odeeo.internal.d.t tVar) {
            if (c.this.f72239q == 0 || this.f72260d) {
                return;
            }
            c cVar = c.this;
            this.f72259c = cVar.a((Looper) io.odeeo.internal.s0.a.checkNotNull(cVar.f72243u), this.f72258b, tVar, false);
            c.this.f72237o.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (this.f72260d) {
                return;
            }
            io.odeeo.internal.h.f fVar = this.f72259c;
            if (fVar != null) {
                fVar.release(this.f72258b);
            }
            c.this.f72237o.remove(this);
            this.f72260d = true;
        }
    }

    public class g implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<io.odeeo.internal.h.b> f72262a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.h.b f72263b;

        public g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.odeeo.internal.h.b.a
        public void onProvisionCompleted() {
            this.f72263b = null;
            h1 h1VarCopyOf = h1.copyOf((Collection) this.f72262a);
            this.f72262a.clear();
            q3 it = h1VarCopyOf.iterator();
            while (it.hasNext()) {
                ((io.odeeo.internal.h.b) it.next()).onProvisionCompleted();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.odeeo.internal.h.b.a
        public void onProvisionError(Exception exc, boolean z10) {
            this.f72263b = null;
            h1 h1VarCopyOf = h1.copyOf((Collection) this.f72262a);
            this.f72262a.clear();
            q3 it = h1VarCopyOf.iterator();
            while (it.hasNext()) {
                ((io.odeeo.internal.h.b) it.next()).onProvisionError(exc, z10);
            }
        }

        public void onSessionFullyReleased(io.odeeo.internal.h.b bVar) {
            this.f72262a.remove(bVar);
            if (this.f72263b == bVar) {
                this.f72263b = null;
                if (this.f72262a.isEmpty()) {
                    return;
                }
                io.odeeo.internal.h.b next = this.f72262a.iterator().next();
                this.f72263b = next;
                next.provision();
            }
        }

        @Override // io.odeeo.internal.h.b.a
        public void provisionRequired(io.odeeo.internal.h.b bVar) {
            this.f72262a.add(bVar);
            if (this.f72263b != null) {
                return;
            }
            this.f72263b = bVar;
            bVar.provision();
        }
    }

    public class h implements b.InterfaceC0966b {
        public h() {
        }

        @Override // io.odeeo.internal.h.b.InterfaceC0966b
        public void onReferenceCountDecremented(final io.odeeo.internal.h.b bVar, int i10) {
            if (i10 == 1 && c.this.f72239q > 0 && c.this.f72235m != -9223372036854775807L) {
                c.this.f72238p.add(bVar);
                ((Handler) io.odeeo.internal.s0.a.checkNotNull(c.this.f72244v)).postAtTime(new Runnable() { // from class: gb.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.release(null);
                    }
                }, bVar, SystemClock.uptimeMillis() + c.this.f72235m);
            } else if (i10 == 0) {
                c.this.f72236n.remove(bVar);
                if (c.this.f72241s == bVar) {
                    c.this.f72241s = null;
                }
                if (c.this.f72242t == bVar) {
                    c.this.f72242t = null;
                }
                c.this.f72232j.onSessionFullyReleased(bVar);
                if (c.this.f72235m != -9223372036854775807L) {
                    ((Handler) io.odeeo.internal.s0.a.checkNotNull(c.this.f72244v)).removeCallbacksAndMessages(bVar);
                    c.this.f72238p.remove(bVar);
                }
            }
            c.this.a();
        }

        @Override // io.odeeo.internal.h.b.InterfaceC0966b
        public void onReferenceCountIncremented(io.odeeo.internal.h.b bVar, int i10) {
            if (c.this.f72235m != -9223372036854775807L) {
                c.this.f72238p.remove(bVar);
                ((Handler) io.odeeo.internal.s0.a.checkNotNull(c.this.f72244v)).removeCallbacksAndMessages(bVar);
            }
        }
    }

    @Override // io.odeeo.internal.h.h
    @Nullable
    public io.odeeo.internal.h.f acquireSession(Looper looper, @Nullable g.a aVar, io.odeeo.internal.d.t tVar) {
        io.odeeo.internal.s0.a.checkState(this.f72239q > 0);
        a(looper);
        return a(looper, aVar, tVar, true);
    }

    @Override // io.odeeo.internal.h.h
    public int getCryptoType(io.odeeo.internal.d.t tVar) {
        int cryptoType = ((m) io.odeeo.internal.s0.a.checkNotNull(this.f72240r)).getCryptoType();
        io.odeeo.internal.h.e eVar = tVar.f71251o;
        if (eVar != null) {
            if (a(eVar)) {
                return cryptoType;
            }
            return 1;
        }
        if (g0.linearSearch(this.f72230h, io.odeeo.internal.s0.t.getTrackType(tVar.f71248l)) != -1) {
            return cryptoType;
        }
        return 0;
    }

    @Override // io.odeeo.internal.h.h
    public h.b preacquireSession(Looper looper, @Nullable g.a aVar, io.odeeo.internal.d.t tVar) {
        io.odeeo.internal.s0.a.checkState(this.f72239q > 0);
        a(looper);
        f fVar = new f(aVar);
        fVar.acquire(tVar);
        return fVar;
    }

    @Override // io.odeeo.internal.h.h
    public final void prepare() {
        int i10 = this.f72239q;
        this.f72239q = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f72240r == null) {
            m mVarAcquireExoMediaDrm = this.f72226d.acquireExoMediaDrm(this.f72225c);
            this.f72240r = mVarAcquireExoMediaDrm;
            mVarAcquireExoMediaDrm.setOnEventListener(new C0967c());
        } else if (this.f72235m != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f72236n.size(); i11++) {
                this.f72236n.get(i11).acquire(null);
            }
        }
    }

    @Override // io.odeeo.internal.h.h
    public final void release() {
        int i10 = this.f72239q - 1;
        this.f72239q = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f72235m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f72236n);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((io.odeeo.internal.h.b) arrayList.get(i11)).release(null);
            }
        }
        c();
        a();
    }

    public void setMode(int i10, @Nullable byte[] bArr) {
        io.odeeo.internal.s0.a.checkState(this.f72236n.isEmpty());
        if (i10 == 1 || i10 == 3) {
            io.odeeo.internal.s0.a.checkNotNull(bArr);
        }
        this.f72245w = i10;
        this.f72246x = bArr;
    }

    @Deprecated
    public c(UUID uuid, m mVar, r rVar, @Nullable HashMap<String, String> map) {
        this(uuid, mVar, rVar, map == null ? new HashMap<>() : map, false, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        q3 it = q1.copyOf((Collection) this.f72237o).iterator();
        while (it.hasNext()) {
            ((f) it.next()).release();
        }
    }

    public final void b(Looper looper) {
        if (this.f72247y == null) {
            this.f72247y = new d(looper);
        }
    }

    @Deprecated
    public c(UUID uuid, m mVar, r rVar, @Nullable HashMap<String, String> map, boolean z10) {
        this(uuid, mVar, rVar, map == null ? new HashMap<>() : map, z10, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Nullable
    public final io.odeeo.internal.h.f a(Looper looper, @Nullable g.a aVar, io.odeeo.internal.d.t tVar, boolean z10) {
        List<e.b> listA;
        b(looper);
        io.odeeo.internal.h.e eVar = tVar.f71251o;
        if (eVar == null) {
            return a(io.odeeo.internal.s0.t.getTrackType(tVar.f71248l), z10);
        }
        io.odeeo.internal.h.b bVarA = null;
        Object[] objArr = 0;
        if (this.f72246x == null) {
            listA = a((io.odeeo.internal.h.e) io.odeeo.internal.s0.a.checkNotNull(eVar), this.f72225c, false);
            if (listA.isEmpty()) {
                e eVar2 = new e(this.f72225c);
                io.odeeo.internal.s0.p.e("DefaultDrmSessionMgr", "DRM error", eVar2);
                if (aVar != null) {
                    aVar.drmSessionManagerError(eVar2);
                }
                return new l(new f.a(eVar2, 6003));
            }
        } else {
            listA = null;
        }
        if (!this.f72229g) {
            bVarA = this.f72242t;
        } else {
            Iterator<io.odeeo.internal.h.b> it = this.f72236n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                io.odeeo.internal.h.b next = it.next();
                if (g0.areEqual(next.f72194a, listA)) {
                    bVarA = next;
                    break;
                }
            }
        }
        if (bVarA == null) {
            bVarA = a(listA, false, aVar, z10);
            if (!this.f72229g) {
                this.f72242t = bVarA;
            }
            this.f72236n.add(bVarA);
        } else {
            bVarA.acquire(aVar);
        }
        return bVarA;
    }

    public final void b() {
        q3 it = q1.copyOf((Collection) this.f72238p).iterator();
        while (it.hasNext()) {
            ((io.odeeo.internal.h.f) it.next()).release(null);
        }
    }

    @Deprecated
    public c(UUID uuid, m mVar, r rVar, @Nullable HashMap<String, String> map, boolean z10, int i10) {
        this(uuid, new m.a(mVar), rVar, map == null ? new HashMap<>() : map, z10, new int[0], false, new io.odeeo.internal.r0.r(i10), 300000L);
    }

    public c(UUID uuid, m.g gVar, r rVar, HashMap<String, String> map, boolean z10, int[] iArr, boolean z11, v vVar, long j10) {
        io.odeeo.internal.s0.a.checkNotNull(uuid);
        io.odeeo.internal.s0.a.checkArgument(!io.odeeo.internal.d.h.f70987b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f72225c = uuid;
        this.f72226d = gVar;
        this.f72227e = rVar;
        this.f72228f = map;
        this.f72229g = z10;
        this.f72230h = iArr;
        this.f72231i = z11;
        this.f72233k = vVar;
        this.f72232j = new g();
        this.f72234l = new h();
        this.f72245w = 0;
        this.f72236n = new ArrayList();
        this.f72237o = e3.newIdentityHashSet();
        this.f72238p = e3.newIdentityHashSet();
        this.f72235m = j10;
    }

    @Nullable
    public final io.odeeo.internal.h.f a(int i10, boolean z10) {
        m mVar = (m) io.odeeo.internal.s0.a.checkNotNull(this.f72240r);
        if ((mVar.getCryptoType() == 2 && n.f72298d) || g0.linearSearch(this.f72230h, i10) == -1 || mVar.getCryptoType() == 1) {
            return null;
        }
        io.odeeo.internal.h.b bVar = this.f72241s;
        if (bVar == null) {
            io.odeeo.internal.h.b bVarA = a((List<e.b>) h1.of(), true, (g.a) null, z10);
            this.f72236n.add(bVarA);
            this.f72241s = bVarA;
        } else {
            bVar.acquire(null);
        }
        return this.f72241s;
    }

    public final boolean a(io.odeeo.internal.h.e eVar) {
        if (this.f72246x != null) {
            return true;
        }
        if (a(eVar, this.f72225c, true).isEmpty()) {
            if (eVar.f72274d != 1 || !eVar.get(0).matches(io.odeeo.internal.d.h.f70987b)) {
                return false;
            }
            io.odeeo.internal.s0.p.w("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f72225c);
        }
        String str = eVar.f72273c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? g0.f74881a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    public final synchronized void a(Looper looper) {
        try {
            Looper looper2 = this.f72243u;
            if (looper2 == null) {
                this.f72243u = looper;
                this.f72244v = new Handler(looper);
            } else {
                io.odeeo.internal.s0.a.checkState(looper2 == looper);
                io.odeeo.internal.s0.a.checkNotNull(this.f72244v);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final io.odeeo.internal.h.b a(@Nullable List<e.b> list, boolean z10, @Nullable g.a aVar, boolean z11) {
        io.odeeo.internal.h.b bVarA = a(list, z10, aVar);
        if (a(bVarA) && !this.f72238p.isEmpty()) {
            b();
            a(bVarA, aVar);
            bVarA = a(list, z10, aVar);
        }
        if (!a(bVarA) || !z11 || this.f72237o.isEmpty()) {
            return bVarA;
        }
        c();
        if (!this.f72238p.isEmpty()) {
            b();
        }
        a(bVarA, aVar);
        return a(list, z10, aVar);
    }

    public static boolean a(io.odeeo.internal.h.f fVar) {
        return fVar.getState() == 1 && (g0.f74881a < 19 || (((f.a) io.odeeo.internal.s0.a.checkNotNull(fVar.getError())).getCause() instanceof ResourceBusyException));
    }

    public final void a(io.odeeo.internal.h.f fVar, @Nullable g.a aVar) {
        fVar.release(aVar);
        if (this.f72235m != -9223372036854775807L) {
            fVar.release(null);
        }
    }

    public final io.odeeo.internal.h.b a(@Nullable List<e.b> list, boolean z10, @Nullable g.a aVar) {
        io.odeeo.internal.s0.a.checkNotNull(this.f72240r);
        io.odeeo.internal.h.b bVar = new io.odeeo.internal.h.b(this.f72225c, this.f72240r, this.f72232j, this.f72234l, list, this.f72245w, this.f72231i | z10, z10, this.f72246x, this.f72228f, this.f72227e, (Looper) io.odeeo.internal.s0.a.checkNotNull(this.f72243u), this.f72233k);
        bVar.acquire(aVar);
        if (this.f72235m != -9223372036854775807L) {
            bVar.acquire(null);
        }
        return bVar;
    }

    public final void a() {
        if (this.f72240r != null && this.f72239q == 0 && this.f72236n.isEmpty() && this.f72237o.isEmpty()) {
            ((m) io.odeeo.internal.s0.a.checkNotNull(this.f72240r)).release();
            this.f72240r = null;
        }
    }

    public static List<e.b> a(io.odeeo.internal.h.e eVar, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(eVar.f72274d);
        for (int i10 = 0; i10 < eVar.f72274d; i10++) {
            e.b bVar = eVar.get(i10);
            if ((bVar.matches(uuid) || (io.odeeo.internal.d.h.f70988c.equals(uuid) && bVar.matches(io.odeeo.internal.d.h.f70987b))) && (bVar.f72279e != null || z10)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }
}
