package i7;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e7.e;
import e7.f;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: loaded from: classes9.dex */
public class a extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f55305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f55306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f55307c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f55308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC0782a f55309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IabElementStyle f55310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IabElementStyle f55311h;

    /* JADX INFO: renamed from: i7.a$a, reason: collision with other inner class name */
    public interface InterfaceC0782a {
        void onCloseClick();

        void onCountDownFinish();
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.f55309f != null) {
                a.this.f55309f.onCloseClick();
            }
        }
    }

    private class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f55307c == null) {
                return;
            }
            long j10 = a.this.f55305a.f55317d;
            if (a.this.isShown()) {
                j10 += 50;
                a.this.f55305a.a(j10);
                a.this.f55307c.changePercentage((int) ((100 * j10) / a.this.f55305a.f55316c), (int) Math.ceil((a.this.f55305a.f55316c - j10) / 1000.0d));
            }
            if (j10 < a.this.f55305a.f55316c) {
                a.this.postDelayed(this, 50L);
                return;
            }
            a.this.f();
            if (a.this.f55305a.f55315b <= 0.0f || a.this.f55309f == null) {
                return;
            }
            a.this.f55309f.onCountDownFinish();
        }

        /* synthetic */ c(a aVar, b bVar) {
            this();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f55314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f55315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f55316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f55317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f55318e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f55319f;

        private d() {
            this.f55314a = false;
            this.f55315b = 0.0f;
            this.f55316c = 0L;
            this.f55317d = 0L;
            this.f55318e = 0L;
            this.f55319f = 0L;
        }

        public void a(boolean z10, float f10) {
            this.f55314a = z10;
            this.f55315b = f10;
            this.f55316c = (long) (f10 * 1000.0f);
            this.f55317d = 0L;
        }

        public boolean c() {
            long j10 = this.f55316c;
            return j10 != 0 && this.f55317d < j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(boolean z10) {
            if (this.f55318e > 0) {
                this.f55319f += System.currentTimeMillis() - this.f55318e;
            }
            if (z10) {
                this.f55318e = System.currentTimeMillis();
            } else {
                this.f55318e = 0L;
            }
        }

        public long b() {
            return this.f55318e > 0 ? System.currentTimeMillis() - this.f55318e : this.f55319f;
        }

        public boolean d() {
            return this.f55314a;
        }

        public void a(long j10) {
            this.f55317d = j10;
        }

        public boolean a() {
            long j10 = this.f55316c;
            return j10 == 0 || this.f55317d >= j10;
        }

        /* synthetic */ d(b bVar) {
            this();
        }
    }

    public a(@NonNull Context context) {
        super(context);
        this.f55305a = new d(null);
    }

    private void a() {
        if (isShown()) {
            d();
            c cVar = new c(this, null);
            this.f55308e = cVar;
            postDelayed(cVar, 50L);
        }
    }

    private void d() {
        c cVar = this.f55308e;
        if (cVar != null) {
            removeCallbacks(cVar);
            this.f55308e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.f55305a.c()) {
            e eVar = this.f55306b;
            if (eVar != null) {
                eVar.detach();
            }
            if (this.f55307c == null) {
                this.f55307c = new f(null);
            }
            this.f55307c.attach(getContext(), this, this.f55311h);
            a();
            return;
        }
        d();
        if (this.f55306b == null) {
            this.f55306b = new e(new b());
        }
        this.f55306b.attach(getContext(), this, this.f55310g);
        f fVar = this.f55307c;
        if (fVar != null) {
            fVar.detach();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        e eVar = this.f55306b;
        if (eVar != null) {
            eVar.bringToFront();
        }
        f fVar = this.f55307c;
        if (fVar != null) {
            fVar.bringToFront();
        }
    }

    public boolean canBeClosed() {
        return this.f55305a.a();
    }

    public long getOnScreenTimeMs() {
        return this.f55305a.b();
    }

    public boolean isVisible() {
        return this.f55305a.d();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 != 0) {
            d();
        } else if (this.f55305a.c() && this.f55305a.d()) {
            a();
        }
        this.f55305a.c(i10 == 0);
    }

    public void setCloseClickListener(@Nullable InterfaceC0782a interfaceC0782a) {
        this.f55309f = interfaceC0782a;
    }

    public void setCloseStyle(@Nullable IabElementStyle iabElementStyle) {
        this.f55310g = iabElementStyle;
        e eVar = this.f55306b;
        if (eVar == null || !eVar.isAttached()) {
            return;
        }
        this.f55306b.attach(getContext(), this, iabElementStyle);
    }

    public void setCloseVisibility(boolean z10, float f10) {
        if (this.f55305a.f55314a == z10 && this.f55305a.f55315b == f10) {
            return;
        }
        this.f55305a.a(z10, f10);
        if (z10) {
            f();
            return;
        }
        e eVar = this.f55306b;
        if (eVar != null) {
            eVar.detach();
        }
        f fVar = this.f55307c;
        if (fVar != null) {
            fVar.detach();
        }
        d();
    }

    public void setCountDownStyle(@Nullable IabElementStyle iabElementStyle) {
        this.f55311h = iabElementStyle;
        f fVar = this.f55307c;
        if (fVar == null || !fVar.isAttached()) {
            return;
        }
        this.f55307c.attach(getContext(), this, iabElementStyle);
    }
}
