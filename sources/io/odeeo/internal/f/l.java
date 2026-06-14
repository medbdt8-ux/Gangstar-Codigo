package io.odeeo.internal.f;

import androidx.annotation.CallSuper;
import io.odeeo.internal.f.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public abstract class l implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f.a f71737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f.a f71738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f.a f71739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f.a f71740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f71741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f71742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f71743h;

    public l() {
        ByteBuffer byteBuffer = f.f71681a;
        this.f71741f = byteBuffer;
        this.f71742g = byteBuffer;
        f.a aVar = f.a.f71682e;
        this.f71739d = aVar;
        this.f71740e = aVar;
        this.f71737b = aVar;
        this.f71738c = aVar;
    }

    public final ByteBuffer a(int i10) {
        if (this.f71741f.capacity() < i10) {
            this.f71741f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f71741f.clear();
        }
        ByteBuffer byteBuffer = this.f71741f;
        this.f71742g = byteBuffer;
        return byteBuffer;
    }

    public void b() {
    }

    public void c() {
    }

    @Override // io.odeeo.internal.f.f
    public final f.a configure(f.a aVar) throws f.b {
        this.f71739d = aVar;
        this.f71740e = onConfigure(aVar);
        return isActive() ? this.f71740e : f.a.f71682e;
    }

    public void d() {
    }

    @Override // io.odeeo.internal.f.f
    public final void flush() {
        this.f71742g = f.f71681a;
        this.f71743h = false;
        this.f71737b = this.f71739d;
        this.f71738c = this.f71740e;
        b();
    }

    @Override // io.odeeo.internal.f.f
    @CallSuper
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f71742g;
        this.f71742g = f.f71681a;
        return byteBuffer;
    }

    @Override // io.odeeo.internal.f.f
    public boolean isActive() {
        return this.f71740e != f.a.f71682e;
    }

    @Override // io.odeeo.internal.f.f
    @CallSuper
    public boolean isEnded() {
        return this.f71743h && this.f71742g == f.f71681a;
    }

    public f.a onConfigure(f.a aVar) throws f.b {
        return f.a.f71682e;
    }

    @Override // io.odeeo.internal.f.f
    public final void queueEndOfStream() {
        this.f71743h = true;
        c();
    }

    @Override // io.odeeo.internal.f.f
    public abstract /* synthetic */ void queueInput(ByteBuffer byteBuffer);

    @Override // io.odeeo.internal.f.f
    public final void reset() {
        flush();
        this.f71741f = f.f71681a;
        f.a aVar = f.a.f71682e;
        this.f71739d = aVar;
        this.f71740e = aVar;
        this.f71737b = aVar;
        this.f71738c = aVar;
        d();
    }

    public final boolean a() {
        return this.f71742g.hasRemaining();
    }
}
