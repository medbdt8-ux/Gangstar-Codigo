package l9;

import android.net.Uri;
import android.view.View;
import androidx.annotation.CallSuper;
import io.bidmachine.rendering.internal.t;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.utils.UiUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f79745g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Uri f79748j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f79750l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f79746h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f79747i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f79749k = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1078a f79740a = new C1078a(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f79741b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f79742c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f79743e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicLong f79744f = new AtomicLong(-1);

    /* JADX INFO: renamed from: l9.a$a, reason: collision with other inner class name */
    private class C1078a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f79751a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f79752b = new AtomicInteger(0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f79753c;

        public C1078a(int i10) {
            this.f79753c = i10;
        }

        private void a() {
            if (a.this.p() == null) {
                return;
            }
            long jG = a.this.g();
            if (jG <= 0) {
                return;
            }
            float fLongValue = (r0.longValue() * 100.0f) / jG;
            int i10 = this.f79752b.get();
            if (fLongValue > (i10 * 25.0f) - 1.0f) {
                if (i10 == 0) {
                    a.this.r();
                } else if (i10 == 1) {
                    a.this.o();
                } else if (i10 == 2) {
                    a.this.q();
                } else if (i10 == 3) {
                    a.this.s();
                } else if (i10 == 4) {
                    a.this.m();
                }
                this.f79752b.incrementAndGet();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            this.f79752b.set(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            g();
            this.f79751a.set(true);
            UiUtils.onUiThread(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            this.f79751a.set(false);
            UiUtils.cancelOnUiThread(this);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public void onRun() {
            if (this.f79751a.get()) {
                if (a.this.D()) {
                    a();
                }
                a aVar = a.this;
                aVar.J(aVar.p());
                UiUtils.onUiThread(this, this.f79753c);
            }
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    private void B(boolean z10, Long l10) {
        if (l10 != null) {
            try {
                this.f79750l = l10.longValue();
            } catch (Exception e10) {
                z(e10);
                return;
            }
        }
        if (z10) {
            if (l10 != null) {
                c(l10.longValue());
            }
            b();
        } else {
            f();
            Uri uri = this.f79748j;
            if (uri != null) {
                N(uri);
            }
            c();
        }
    }

    private c Z() {
        return this.f79745g;
    }

    private void u() {
        try {
            this.f79749k = e0();
        } catch (Exception unused) {
        }
    }

    private void y(Long l10) {
        this.f79742c.set(true);
        B(E(), l10);
    }

    protected void A(boolean z10) {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.a(this, z10);
    }

    protected abstract long C();

    public boolean D() {
        try {
            return g0();
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean E() {
        try {
            return h0();
        } catch (Exception unused) {
            return false;
        }
    }

    protected void F(float f10) {
        R(f10);
        Q(f10);
    }

    protected void G(long j10) {
        w(j10);
    }

    protected abstract void H(Uri uri);

    protected void I(Error error) {
        if (this.f79743e.get()) {
            return;
        }
        c cVarZ = Z();
        if (cVarZ != null) {
            cVarZ.a(this, error);
        }
        m();
    }

    protected void J(Long l10) {
        c cVarZ;
        if (l10 == null || this.f79744f.getAndSet(l10.longValue()) == l10.longValue() || this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.a((b) this, l10.longValue());
    }

    protected void K(Throwable th) {
        I(Error.create(th));
    }

    protected abstract long L();

    protected void M(float f10) {
        v(f10);
    }

    protected void N(Uri uri) {
        H(uri);
    }

    protected void O(Error error) {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.b(this, error);
    }

    protected void P(Throwable th) {
        O(Error.create(th));
    }

    protected void Q(float f10) {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.a(this, f10);
    }

    protected void R(float f10) {
        if (f10 == 0.0f && !this.f79746h) {
            this.f79746h = true;
            A(true);
        } else if (this.f79746h) {
            this.f79746h = false;
            A(false);
        }
    }

    protected abstract boolean S();

    protected abstract boolean T();

    protected abstract void U();

    protected abstract void V();

    protected abstract void W();

    protected abstract void X();

    protected void Y() {
        this.f79740a.g();
    }

    @Override // l9.b
    public void a(c cVar) {
        this.f79745g = cVar;
    }

    protected void a0() {
        h();
        Y();
    }

    protected void b() {
        V();
    }

    protected void b0() {
        j();
        t();
    }

    protected void c() {
        W();
    }

    protected void c0() {
        u();
        if (this.f79742c.compareAndSet(true, false)) {
            B(true, Long.valueOf(this.f79750l));
        }
        l();
    }

    protected abstract float d();

    protected long d0() {
        return C();
    }

    public void e(float f10) {
        try {
            M(f10);
        } catch (Exception unused) {
        }
    }

    protected long e0() {
        return L();
    }

    protected void f() {
        X();
    }

    protected float f0() {
        return d();
    }

    @Override // l9.b
    public long g() {
        return this.f79749k;
    }

    protected boolean g0() {
        return S();
    }

    @Override // l9.b
    public float getVolume() {
        try {
            return f0();
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    protected void h() {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.c(this);
    }

    protected boolean h0() {
        return T();
    }

    protected void i() {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.d(this);
    }

    protected void i0() {
        U();
    }

    protected void j() {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.b(this);
    }

    @Override // l9.b, io.bidmachine.rendering.internal.a0
    public void k() {
        try {
            this.f79743e.set(false);
            this.f79740a.c();
            y(0L);
        } catch (Exception e10) {
            K(e10);
        }
    }

    protected void l() {
        c cVarZ;
        if (this.f79741b.compareAndSet(false, true) && (cVarZ = Z()) != null) {
            cVarZ.f(this);
        }
    }

    protected void m() {
        c cVarZ;
        if (this.f79743e.compareAndSet(false, true) && (cVarZ = Z()) != null) {
            cVarZ.i(this);
        }
    }

    @Override // l9.b
    public abstract /* synthetic */ View n();

    protected void o() {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.a(this);
    }

    public Long p() {
        try {
            return Long.valueOf(d0());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // l9.b
    public void pause() {
        try {
            this.f79742c.set(false);
            i0();
            this.f79750l = d0();
        } catch (Exception unused) {
        }
    }

    @Override // l9.b
    public void play() {
        try {
            this.f79747i = true;
            y(this.f79743e.get() ? Long.valueOf(g()) : null);
        } catch (Exception e10) {
            K(e10);
        }
    }

    @Override // l9.b
    public void prepare() {
        try {
            c();
        } catch (Exception e10) {
            P(e10);
        }
    }

    protected void q() {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.h(this);
    }

    protected void r() {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.g(this);
    }

    protected void s() {
        c cVarZ;
        if (this.f79743e.get() || (cVarZ = Z()) == null) {
            return;
        }
        cVarZ.e(this);
    }

    protected void t() {
        if (this.f79743e.get()) {
            return;
        }
        this.f79740a.e();
    }

    protected abstract void v(float f10);

    protected abstract void w(long j10);

    protected void x(Error error) {
        if (this.f79747i) {
            I(error);
        } else {
            O(error);
        }
    }

    protected void z(Throwable th) {
        x(Error.create(th));
    }

    @Override // l9.b
    public void a(Uri uri) {
        try {
            N(uri);
            this.f79748j = uri;
        } catch (Exception unused) {
        }
    }

    @Override // l9.b, io.bidmachine.rendering.internal.v
    public void b(Integer num) {
        e(0.0f);
    }

    public void c(long j10) {
        try {
            G(j10);
        } catch (Exception unused) {
        }
    }

    @Override // l9.b, io.bidmachine.rendering.internal.d0
    public void e() {
        if (!this.f79747i || this.f79743e.get()) {
            return;
        }
        pause();
        c(g());
        i();
    }

    @Override // l9.b, io.bidmachine.rendering.internal.v
    public void a(Integer num) {
        e(1.0f);
    }

    @Override // l9.b
    public void a() {
        this.f79745g = null;
        Y();
    }
}
