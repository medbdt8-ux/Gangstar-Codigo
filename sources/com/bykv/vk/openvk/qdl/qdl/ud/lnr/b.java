package com.bykv.vk.openvk.qdl.qdl.ud.lnr;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr;
import com.bykv.vk.openvk.qdl.qdl.ud.lnr.a;
import com.bytedance.sdk.component.jpc.qdl.qdl;
import com.bytedance.sdk.component.jpc.tvp;
import com.bytedance.sdk.component.utils.aaj;
import com.bytedance.sdk.component.utils.koa;
import io.bidmachine.protobuf.ErrorReason;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import k0.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b implements k0.a, a.InterfaceC0168a, a.b, a.c, a.d, a.e, a.f, a.g, koa.qdl {
    private static final SparseIntArray qdl = new SparseIntArray();
    private ArrayList<Runnable> bch;
    private boolean bqt;
    private boolean exu;
    private boolean fs;
    private volatile boolean hzv;
    private koa jtx;
    private boolean ljh;
    private SurfaceHolder mo;
    private SurfaceTexture mzz;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final boolean f11543ud = false;
    private final List<WeakReference<a.InterfaceC1062a>> lnr = new CopyOnWriteArrayList();
    private final o mml = new o();

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private int f11544wd = 0;
    private int jpc = 3;
    private boolean tvp = false;
    private volatile com.bykv.vk.openvk.qdl.qdl.ud.lnr.a to = null;
    private boolean rq = false;
    private volatile int rdp = 201;
    private long bjy = -1;
    private boolean yt = false;
    private long jl = 0;
    private long exc = Long.MIN_VALUE;
    private long aaj = 0;
    private long jyq = 0;
    private long oth = 0;
    private int uw = 0;
    private String xmv = "0";
    private lnr koa = null;
    private boolean vu = false;

    /* JADX INFO: renamed from: rc, reason: collision with root package name */
    private CountDownLatch f11542rc = new CountDownLatch(1);
    private volatile int kdv = 200;
    private AtomicBoolean ekw = new AtomicBoolean(false);
    private Surface hkc = null;
    private long fco = 0;
    private long mrf = 0;
    private boolean gy = false;
    private final Runnable ax = new f();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.to == null) {
                try {
                    b.this.to = new com.bykv.vk.openvk.qdl.qdl.ud.lnr.e();
                } catch (Throwable th) {
                    th.getMessage();
                }
                if (b.this.to == null) {
                    return;
                }
                com.bykv.vk.openvk.qdl.qdl.ud.lnr.a unused = b.this.to;
                b.this.xmv = "0";
                b.this.to.qdl((a.d) b.this);
                b.this.to.qdl((a.f) b.this);
                b.this.to.qdl((a.InterfaceC0168a) b.this);
                b.this.to.qdl((a.e) b.this);
                b.this.to.qdl((a.c) b.this);
                b.this.to.qdl((a.b) b.this);
                b.this.to.qdl((a.g) b.this);
                try {
                    b.this.to.lnr(false);
                } catch (Throwable unused2) {
                }
                b.this.rq = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.qdl.qdl.ud.lnr.b$b, reason: collision with other inner class name */
    class RunnableC0169b implements Runnable {
        RunnableC0169b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!b.this.wd() || b.this.to == null) {
                return;
            }
            try {
                b.this.to.mo();
                for (WeakReference weakReference : b.this.lnr) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((a.InterfaceC1062a) weakReference.get()).mzz(b.this);
                    }
                }
                b.this.rdp = 206;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.jtx != null) {
                b.this.jtx.sendEmptyMessage(101);
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.jtx != null) {
                b.this.jtx.sendEmptyMessage(101);
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.jtx != null) {
                b.this.jtx.sendEmptyMessage(104);
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.to == null) {
                return;
            }
            long jYt = b.this.yt();
            if (jYt > 0 && b.this.mo() && b.this.exc != Long.MIN_VALUE) {
                try {
                    if (b.this.exc == jYt) {
                        if (!b.this.yt && b.this.aaj >= 400) {
                            b.this.p(701, 800);
                            b.this.yt = true;
                        }
                        b.this.aaj += (long) b.this.kdv;
                    } else {
                        if (b.this.yt) {
                            b.this.jl += b.this.aaj;
                            b.this.p(702, 800);
                            long unused = b.this.jl;
                            int unused2 = b.this.f11544wd;
                        }
                        b.this.aaj = 0L;
                        b.this.yt = false;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (b.this.jtx() > 0) {
                if (b.this.exc != jYt) {
                    if (com.bykv.vk.openvk.qdl.qdl.qdl.lnr.mzz()) {
                        long unused3 = b.this.exc;
                    }
                    b bVar = b.this;
                    bVar.i(jYt, bVar.jtx());
                }
                b.this.exc = jYt;
            }
            if (b.this.ud()) {
                b bVar2 = b.this;
                bVar2.i(bVar2.jtx(), b.this.jtx());
            } else if (b.this.jtx != null) {
                b.this.jtx.postDelayed(this, b.this.kdv);
            }
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f11551a;

        g(long j10) {
            this.f11551a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.jtx != null) {
                b.this.jtx.obtainMessage(106, Long.valueOf(this.f11551a)).sendToTarget();
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f11553a;

        h(SurfaceTexture surfaceTexture) {
            this.f11553a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.d();
            if (b.this.jtx != null) {
                b.this.jtx.obtainMessage(111, this.f11553a).sendToTarget();
            }
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SurfaceHolder f11555a;

        i(SurfaceHolder surfaceHolder) {
            this.f11555a = surfaceHolder;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.d();
            if (b.this.jtx != null) {
                b.this.jtx.obtainMessage(110, this.f11555a).sendToTarget();
            }
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ lnr f11557a;

        j(lnr lnrVar) {
            this.f11557a = lnrVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.d();
            if (b.this.jtx != null) {
                b.this.jtx.obtainMessage(ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, this.f11557a).sendToTarget();
            }
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.jtx == null || b.this.jtx.getLooper() == null) {
                return;
            }
            try {
                qdl.qdl().qdl(b.this.jtx);
                b.this.jtx = null;
            } catch (Throwable unused) {
            }
        }
    }

    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.to.jpc();
                b.this.rdp = 207;
                b.this.hzv = false;
            } catch (Throwable unused) {
            }
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f11561a;

        m(boolean z10) {
            this.f11561a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.jpc() || b.this.to == null) {
                return;
            }
            try {
                b.this.vu = this.f11561a;
                b.this.to.mml(this.f11561a);
            } catch (Throwable unused) {
            }
        }
    }

    class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f11563a;

        n(boolean z10) {
            this.f11563a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.to != null) {
                b.this.to.qdl(this.f11563a);
            }
        }
    }

    class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f11565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11566b;

        o() {
        }

        public void qdl(boolean z10) {
            this.f11566b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.to != null) {
                try {
                    if (!this.f11566b) {
                        long j10 = b.this.to.to();
                        b.this.bjy = Math.max(this.f11565a, j10);
                    }
                    long unused = b.this.bjy;
                } catch (Throwable th) {
                    th.toString();
                }
            }
            if (b.this.jtx != null) {
                b.this.jtx.sendEmptyMessageDelayed(100, 0L);
            }
        }

        public void qdl(long j10) {
            this.f11565a = j10;
        }
    }

    public b() {
        m("SSMediaPlayerWrapper");
    }

    private void a() {
        this.jl = 0L;
        this.f11544wd = 0;
        this.aaj = 0L;
        this.yt = false;
        this.exc = Long.MIN_VALUE;
    }

    private void b() {
        koa koaVar = this.jtx;
        if (koaVar == null || koaVar.getLooper() == null) {
            return;
        }
        try {
            this.jtx.post(new k());
        } catch (Throwable unused) {
        }
    }

    private void c() {
        koa koaVar = this.jtx;
        if (koaVar != null) {
            koaVar.post(new l());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        koa koaVar = this.jtx;
        if (koaVar != null) {
            koaVar.post(new a());
        }
    }

    private void e() {
        if (this.fs) {
            return;
        }
        this.fs = true;
        Iterator it = new ArrayList(this.bch).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.bch.clear();
        this.fs = false;
    }

    private void f() {
        if (this.to == null) {
            return;
        }
        try {
            this.to.exu();
        } catch (Throwable unused) {
        }
        this.to.qdl((a.f) null);
        this.to.qdl((a.g) null);
        this.to.qdl((a.e) null);
        this.to.qdl((a.b) null);
        this.to.qdl((a.InterfaceC0168a) null);
        this.to.qdl((a.d) null);
        this.to.qdl((a.c) null);
        try {
            this.to.fs();
        } catch (Throwable unused2) {
        }
    }

    private void g(lnr lnrVar) {
        lnrVar.jtx();
        this.to.qdl(lnrVar);
        lnrVar.jtx();
    }

    private void h() {
        s(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(long j10, long j11) {
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().qdl(this, j10, j11);
            }
        }
    }

    private void j(lnr lnrVar, File file) {
        if (lnrVar.qdl()) {
            r(lnrVar, file);
        } else {
            k(file);
        }
    }

    private void k(File file) {
        file.getAbsolutePath();
        try {
            if (com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr()) {
                t(file.getAbsolutePath());
            } else {
                this.to.qdl(file.getAbsolutePath());
            }
        } catch (Throwable unused) {
        }
    }

    private void l(Runnable runnable) {
        try {
            if (this.bch == null) {
                this.bch = new ArrayList<>();
            }
            this.bch.add(runnable);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void m(String str) {
        this.uw = 0;
        this.jtx = qdl.qdl().qdl(this, tvp.THREAD_NAME_PRE.concat(String.valueOf(str)));
        this.gy = true;
        d();
    }

    private boolean n(int i10, int i11) {
        boolean z10 = i10 == -1010 || i10 == -1007 || i10 == -1004 || i10 == -110 || i10 == 100 || i10 == 200;
        if (i11 == 1 || i11 == 700 || i11 == 800) {
            return true;
        }
        return z10;
    }

    private void o() {
        ArrayList<Runnable> arrayList = this.bch;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.bch.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i10, int i11) {
        if (i10 == 701) {
            this.fco = SystemClock.elapsedRealtime();
            this.f11544wd++;
            for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().qdl(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            return;
        }
        if (i10 != 702) {
            if (this.gy && i10 == 3) {
                w();
                x();
                ud(this.vu);
                return;
            }
            return;
        }
        if (this.fco > 0) {
            this.mrf += SystemClock.elapsedRealtime() - this.fco;
            this.fco = 0L;
        }
        for (WeakReference<a.InterfaceC1062a> weakReference2 : this.lnr) {
            if (weakReference2 != null && weakReference2.get() != null) {
                weakReference2.get().qdl((k0.a) this, Integer.MAX_VALUE);
            }
        }
    }

    private void q(long j10) {
        this.mml.qdl(j10);
        if (this.bqt) {
            s(this.mml);
        } else if (u(this.koa)) {
            s(this.mml);
        } else {
            l(this.mml);
        }
    }

    private void r(lnr lnrVar, File file) {
        try {
            String strQdl = com.bykv.vk.openvk.qdl.qdl.qdl.wd.qdl.qdl(file);
            if (lnrVar.yt().equals(strQdl)) {
                k(file);
                return;
            }
            JSONObject jSONObjectLnr = lnrVar.lnr();
            boolean zUd = lnrVar.ud();
            if (jSONObjectLnr != null) {
                jSONObjectLnr.put("file_hash", lnrVar.yt());
                jSONObjectLnr.put("file_real_hash", strQdl);
                jSONObjectLnr.put("is_change_play_type", zUd ? 1 : 0);
                jSONObjectLnr.put("error_real_code", 309);
                jSONObjectLnr.put("error_real_msg", "md5_not_match");
            }
            if (zUd) {
                boolean zDelete = file.delete();
                if (jSONObjectLnr != null) {
                    jSONObjectLnr.put("delete_cache_file", zDelete ? 1 : 0);
                }
                if (zDelete) {
                    g(lnrVar);
                    return;
                }
            }
            k(file);
        } catch (Throwable unused) {
        }
    }

    private void s(Runnable runnable) {
        if (runnable == null || jpc()) {
            return;
        }
        if (this.exu) {
            l(runnable);
        } else {
            runnable.run();
        }
    }

    private void t(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.to.qdl(fileInputStream.getFD());
        fileInputStream.close();
    }

    private boolean u(lnr lnrVar) {
        return lnrVar != null && lnrVar.wd();
    }

    private void v() {
        SparseIntArray sparseIntArray = qdl;
        sparseIntArray.put(this.uw, sparseIntArray.get(this.uw) + 1);
    }

    private void w() {
        ArrayList<Runnable> arrayList = this.bch;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        e();
    }

    private void x() {
        this.tvp = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.oth;
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().qdl(this, jElapsedRealtime);
            }
        }
    }

    public int bjy() {
        return this.f11544wd;
    }

    public SurfaceTexture exc() {
        return this.mzz;
    }

    public boolean exu() {
        return this.rdp == 205;
    }

    public void fs() {
        if (jpc()) {
            return;
        }
        this.exu = true;
        o();
        koa koaVar = this.jtx;
        if (koaVar != null) {
            try {
                koaVar.removeCallbacksAndMessages(null);
                if (this.to != null) {
                    this.jtx.sendEmptyMessage(103);
                }
                b();
            } catch (Throwable unused) {
                b();
            }
        }
    }

    public SurfaceHolder jl() {
        return this.mo;
    }

    public long jtx() {
        long j10 = this.jyq;
        if (j10 != 0) {
            return j10;
        }
        if (this.rdp == 206 || this.rdp == 207) {
            try {
                this.jyq = this.to.rq();
            } catch (Throwable unused) {
            }
        }
        return this.jyq;
    }

    public long rdp() {
        if (this.yt) {
            long j10 = this.aaj;
            if (j10 > 0) {
                return this.jl + j10;
            }
        }
        return this.jl;
    }

    public long yt() {
        if (jpc()) {
            return 0L;
        }
        if (this.rdp == 206 || this.rdp == 207) {
            try {
                return this.to.to();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    @Override // k0.a
    public boolean jpc() {
        return this.exu;
    }

    @Override // k0.a
    public boolean mo() {
        koa koaVar;
        return (this.rdp == 206 || ((koaVar = this.jtx) != null && koaVar.hasMessages(100))) && !this.hzv;
    }

    @Override // k0.a
    public int mzz() {
        if (this.to == null || jpc()) {
            return 0;
        }
        return this.to.bjy();
    }

    public void rq() {
        koa koaVar;
        if (jpc() || (koaVar = this.jtx) == null) {
            return;
        }
        koaVar.removeMessages(100);
        this.hzv = true;
        if (this.gy) {
            if (!this.tvp && !u(this.koa)) {
                l(new d());
                return;
            }
            koa koaVar2 = this.jtx;
            if (koaVar2 != null) {
                koaVar2.sendEmptyMessage(101);
                return;
            }
            return;
        }
        if (!this.ljh && !u(this.koa)) {
            l(new c());
            return;
        }
        koa koaVar3 = this.jtx;
        if (koaVar3 != null) {
            koaVar3.sendEmptyMessage(101);
        }
    }

    public void to() {
        if (jpc() || this.jtx == null) {
            return;
        }
        this.ekw.set(true);
        this.jtx.post(new RunnableC0169b());
    }

    public void tvp() {
        if (jpc() || this.to == null) {
            return;
        }
        this.ekw.set(true);
        if (this.rdp != 206) {
            a();
            this.hzv = false;
            this.mml.qdl(true);
            q(0L);
            koa koaVar = this.jtx;
            if (koaVar != null) {
                koaVar.removeCallbacks(this.ax);
                this.jtx.postDelayed(this.ax, this.kdv);
            }
        }
        this.f11542rc.countDown();
    }

    @Override // k0.a
    public boolean wd() {
        koa koaVar;
        return ((this.rdp != 207 && !this.hzv) || (koaVar = this.jtx) == null || koaVar.hasMessages(100)) ? false : true;
    }

    @Override // k0.a
    public boolean lnr() {
        return exu() || mo() || wd();
    }

    @Override // k0.a
    public int mml() {
        if (this.to == null || jpc()) {
            return 0;
        }
        return this.to.rdp();
    }

    @Override // k0.a
    public boolean ud() {
        return this.rdp == 209;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a.c
    public void lnr(com.bykv.vk.openvk.qdl.qdl.ud.lnr.a aVar) {
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().qdl((k0.a) this, true);
            }
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a.b
    public boolean ud(com.bykv.vk.openvk.qdl.qdl.ud.lnr.a aVar, int i10, int i11) {
        if (this.to != aVar) {
            return false;
        }
        if (i11 == -1004) {
            com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a aVar2 = new com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a(i10, i11);
            for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().qdl(this, aVar2);
                }
            }
        }
        p(i10, i11);
        return false;
    }

    public void qdl(boolean z10) {
        if (jpc()) {
            return;
        }
        this.bqt = z10;
        if (this.to != null) {
            this.to.qdl(z10);
            return;
        }
        koa koaVar = this.jtx;
        if (koaVar != null) {
            koaVar.post(new n(z10));
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a.d
    public void ud(com.bykv.vk.openvk.qdl.qdl.ud.lnr.a aVar) {
        if (jpc()) {
            return;
        }
        this.rdp = 205;
        try {
            lnr lnrVar = this.koa;
            if (lnrVar != null) {
                float fBjy = lnrVar.bjy();
                if (fBjy > 0.0f) {
                    k0.b bVar = new k0.b();
                    bVar.qdl(fBjy);
                    this.to.qdl(bVar);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.jtx != null) {
            if (this.hzv) {
                c();
            } else {
                koa koaVar = this.jtx;
                koaVar.sendMessage(koaVar.obtainMessage(100, -1, -1));
            }
        }
        qdl.delete(this.uw);
        boolean z10 = this.gy;
        boolean z11 = this.ljh;
        if (!z10 && !z11) {
            x();
            this.ljh = true;
        }
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ud(this);
            }
        }
    }

    public void qdl(boolean z10, long j10, boolean z11) {
        if (jpc()) {
            return;
        }
        d();
        this.vu = z11;
        this.ekw.set(true);
        this.hzv = false;
        ud(z11);
        if (z10) {
            this.bjy = j10;
            h();
        } else {
            q(j10);
        }
        koa koaVar = this.jtx;
        if (koaVar != null) {
            koaVar.removeCallbacks(this.ax);
            this.jtx.postDelayed(this.ax, this.kdv);
        }
        this.f11542rc.countDown();
    }

    public void qdl(long j10) {
        if (jpc()) {
            return;
        }
        if (this.rdp == 207 || this.rdp == 206 || this.rdp == 209) {
            s(new g(j10));
        }
    }

    public void ud(boolean z10) {
        koa koaVar;
        if (jpc() || (koaVar = this.jtx) == null) {
            return;
        }
        koaVar.post(new m(z10));
    }

    @Override // k0.a
    public boolean qdl() {
        return this.tvp;
    }

    public void ud(int i10) {
        this.jpc = i10;
    }

    public void qdl(SurfaceTexture surfaceTexture) {
        if (jpc()) {
            return;
        }
        this.mzz = surfaceTexture;
        qdl(true);
        s(new h(surfaceTexture));
    }

    public void qdl(SurfaceHolder surfaceHolder) {
        if (jpc()) {
            return;
        }
        this.mo = surfaceHolder;
        qdl(true);
        s(new i(surfaceHolder));
    }

    public void qdl(lnr lnrVar) {
        if (jpc()) {
            return;
        }
        this.koa = lnrVar;
        if (lnrVar != null) {
            this.gy = this.gy && !lnrVar.wd();
        }
        s(new j(lnrVar));
    }

    @Override // com.bytedance.sdk.component.utils.koa.qdl
    public void qdl(Message message) {
        int i10 = this.rdp;
        int i11 = message.what;
        if (this.to != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.rdp == 205 || this.rdp == 207 || this.rdp == 209) {
                            this.to.mo();
                            this.oth = SystemClock.elapsedRealtime();
                            this.rdp = 206;
                            if (this.bjy > 0) {
                                this.to.qdl(this.bjy, this.jpc);
                                this.bjy = -1L;
                            }
                            if (this.koa != null) {
                                ud(this.vu);
                                return;
                            }
                            return;
                        }
                        break;
                    case 101:
                        if (this.yt) {
                            this.jl += this.aaj;
                        }
                        this.yt = false;
                        this.aaj = 0L;
                        this.exc = Long.MIN_VALUE;
                        if (this.rdp == 206 || this.rdp == 207 || this.rdp == 209) {
                            this.to.jpc();
                            this.rdp = 207;
                            this.hzv = false;
                            for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().mml(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 102:
                        this.to.exu();
                        this.rdp = 201;
                        return;
                    case 103:
                        try {
                            f();
                            break;
                        } catch (Throwable unused) {
                        }
                        for (WeakReference<a.InterfaceC1062a> weakReference2 : this.lnr) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().lnr(this);
                            }
                        }
                        this.rdp = 203;
                        return;
                    case 104:
                        if (this.rdp == 202 || this.rdp == 208) {
                            this.to.tvp();
                            return;
                        }
                        break;
                    case 105:
                        if (this.rdp == 205 || this.rdp == 206 || this.rdp == 208 || this.rdp == 207 || this.rdp == 209) {
                            this.to.wd();
                            this.rdp = 208;
                            return;
                        }
                        break;
                    case 106:
                        if (this.rdp == 206 || this.rdp == 207 || this.rdp == 209) {
                            this.to.qdl(((Long) message.obj).longValue(), this.jpc);
                            return;
                        }
                        break;
                    case ERROR_REASON_WAS_EXPIRED_VALUE:
                        a();
                        if (this.rdp == 201 || this.rdp == 203) {
                            lnr lnrVar = (lnr) message.obj;
                            if (TextUtils.isEmpty(lnrVar.mzz())) {
                                lnrVar.qdl(com.bykv.vk.openvk.qdl.qdl.qdl.lnr.ud());
                            }
                            if (lnrVar.uw()) {
                                this.to.qdl(lnrVar.jtx());
                                lnrVar.jtx();
                            } else {
                                File file = new File(lnrVar.mzz(), lnrVar.yt());
                                if (file.exists()) {
                                    j(lnrVar, file);
                                } else {
                                    g(lnrVar);
                                }
                            }
                            this.rdp = 202;
                            return;
                        }
                        break;
                    case 108:
                    case 109:
                    default:
                        return;
                    case 110:
                        this.to.qdl((SurfaceHolder) message.obj);
                        this.to.ud(true);
                        this.f11542rc.await(1L, TimeUnit.SECONDS);
                        w();
                        return;
                    case 111:
                        this.hkc = new Surface((SurfaceTexture) message.obj);
                        this.to.qdl(this.hkc);
                        this.to.ud(true);
                        this.f11542rc.await(1L, TimeUnit.SECONDS);
                        w();
                        return;
                }
                this.rdp = 200;
                if (this.rq) {
                    return;
                }
                com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a aVar = new com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a(308, i11);
                aVar.qdl(i10 + "," + i11);
                for (WeakReference<a.InterfaceC1062a> weakReference3 : this.lnr) {
                    if (weakReference3 != null && weakReference3.get() != null) {
                        weakReference3.get().qdl(this, aVar);
                    }
                }
                this.rq = true;
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a.e
    public void qdl(com.bykv.vk.openvk.qdl.qdl.ud.lnr.a aVar, int i10) {
        if (this.to != aVar) {
            return;
        }
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().ud(this, i10);
            }
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a.f
    public void qdl(com.bykv.vk.openvk.qdl.qdl.ud.lnr.a aVar) {
        this.rdp = 209;
        qdl.delete(this.uw);
        koa koaVar = this.jtx;
        if (koaVar != null) {
            koaVar.removeCallbacks(this.ax);
        }
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().qdl(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a.InterfaceC0168a
    public boolean qdl(com.bykv.vk.openvk.qdl.qdl.ud.lnr.a aVar, int i10, int i11) {
        v();
        this.rdp = 200;
        koa koaVar = this.jtx;
        if (koaVar != null) {
            koaVar.removeCallbacks(this.ax);
        }
        if (n(i10, i11)) {
            b();
        }
        if (!this.ekw.get()) {
            return true;
        }
        this.ekw.set(false);
        com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a aVar2 = new com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a(i10, i11);
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().qdl(this, aVar2);
            }
        }
        return true;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.a.g
    public void qdl(com.bykv.vk.openvk.qdl.qdl.ud.lnr.a aVar, int i10, int i11, int i12, int i13) {
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().qdl((k0.a) this, i10, i11);
            }
        }
    }

    public void qdl(a.InterfaceC1062a interfaceC1062a) {
        if (interfaceC1062a == null) {
            return;
        }
        for (WeakReference<a.InterfaceC1062a> weakReference : this.lnr) {
            if (weakReference != null && weakReference.get() == interfaceC1062a) {
                return;
            }
        }
        this.lnr.add(new WeakReference<>(interfaceC1062a));
    }

    public void qdl(int i10) {
        if (jpc()) {
            return;
        }
        this.kdv = i10;
    }

    public boolean qdl(float f10) {
        PlaybackParams playbackParamsMzz;
        if (f10 <= 0.0f) {
            return false;
        }
        try {
            if (this.to == null || !lnr()) {
                return false;
            }
            try {
                playbackParamsMzz = this.to.mzz();
            } catch (Throwable th) {
                aaj.lnr("CSJ_VIDEO_MEDIA", "getPlaybackParams error:" + th.getMessage());
                playbackParamsMzz = null;
            }
            if ((playbackParamsMzz != null ? playbackParamsMzz.getSpeed() : 0.0f) == f10) {
                return true;
            }
            k0.b bVar = new k0.b();
            bVar.qdl(f10);
            this.to.qdl(bVar);
            return true;
        } catch (Throwable th2) {
            aaj.qdl("CSJ_VIDEO_MEDIA", "setPlaySpeedRatio error: ", th2);
            return false;
        }
    }
}
