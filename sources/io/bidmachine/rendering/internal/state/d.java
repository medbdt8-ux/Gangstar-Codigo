package io.bidmachine.rendering.internal.state;

import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.internal.state.a;
import io.bidmachine.util.Tag;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;

/* JADX INFO: loaded from: classes9.dex */
public class d implements io.bidmachine.rendering.internal.state.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Tag f64370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f64371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f64372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f64373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f64374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f64375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f64376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f64377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f64378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f64379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f64380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f64381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f64382m;

    public static final class a implements a.b {
        a() {
        }

        @Override // io.bidmachine.rendering.internal.state.a.b
        public void a(io.bidmachine.rendering.internal.state.a source, a.EnumC0888a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            n.b(d.this.f64370a, "Event: " + event, new Object[0]);
        }
    }

    public d(String parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.f64370a = new Tag("DefaultAdState(" + parent + ')');
        this.f64371b = new AtomicBoolean(false);
        this.f64372c = new AtomicBoolean(false);
        this.f64373d = new AtomicBoolean(false);
        this.f64374e = new AtomicBoolean(false);
        this.f64375f = new AtomicBoolean(false);
        this.f64376g = new AtomicBoolean(false);
        this.f64377h = new AtomicBoolean(false);
        this.f64378i = new AtomicBoolean(false);
        this.f64379j = new AtomicBoolean(false);
        this.f64380k = new AtomicBoolean(false);
        this.f64381l = new AtomicBoolean(false);
        this.f64382m = new LinkedHashSet();
        a(new a());
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean b() {
        return this.f64371b.get() && !h();
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean c() {
        boolean zCompareAndSet = this.f64372c.compareAndSet(false, true);
        if (zCompareAndSet) {
            b(a.EnumC0888a.LoadingStarted);
        }
        return zCompareAndSet;
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean d() {
        return this.f64373d.get();
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean e() {
        boolean zCompareAndSet = this.f64378i.compareAndSet(false, true);
        if (zCompareAndSet) {
            b(a.EnumC0888a.Clicked);
        }
        return zCompareAndSet;
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean f() {
        boolean zCompareAndSet = this.f64377h.compareAndSet(false, true);
        if (zCompareAndSet) {
            b(a.EnumC0888a.FailedToShow);
        }
        return zCompareAndSet;
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean g() {
        return this.f64379j.get();
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean h() {
        return this.f64374e.get();
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean i() {
        boolean zCompareAndSet = this.f64376g.compareAndSet(false, true);
        if (zCompareAndSet) {
            b(a.EnumC0888a.Shown);
        }
        return zCompareAndSet;
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean j() {
        boolean zCompareAndSet = this.f64379j.compareAndSet(false, true);
        if (zCompareAndSet) {
            b(a.EnumC0888a.Finished);
        }
        return zCompareAndSet;
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean k() {
        boolean zCompareAndSet = this.f64381l.compareAndSet(false, true);
        if (zCompareAndSet) {
            b(a.EnumC0888a.Expired);
        }
        return zCompareAndSet;
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public void l() {
        this.f64373d.set(true);
        b(a.EnumC0888a.ShowInitiated);
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean m() {
        return this.f64376g.get();
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public final void a(a.b observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (h()) {
            return;
        }
        synchronized (this.f64382m) {
            this.f64382m.add(observer);
        }
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public final void b(a.b observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.f64382m) {
            this.f64382m.remove(observer);
        }
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean b(boolean z10) {
        boolean zCompareAndSet = this.f64380k.compareAndSet(!z10, z10);
        if (zCompareAndSet) {
            b(z10 ? a.EnumC0888a.Appeared : a.EnumC0888a.Disappeared);
        }
        return zCompareAndSet;
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public boolean a(boolean z10) {
        boolean z11 = false;
        this.f64372c.set(false);
        this.f64371b.set(z10);
        if (this.f64375f.compareAndSet(false, true) && !h()) {
            z11 = true;
        }
        if (z11) {
            b(z10 ? a.EnumC0888a.Loaded : a.EnumC0888a.FailedToLoad);
        }
        return z11;
    }

    private final void b(a.EnumC0888a enumC0888a) {
        synchronized (this.f64382m) {
            try {
                Iterator it = this.f64382m.iterator();
                while (it.hasNext()) {
                    ((a.b) it.next()).a(this, enumC0888a);
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.bidmachine.rendering.internal.state.a
    public void a() {
        this.f64374e.set(true);
        this.f64371b.set(false);
        this.f64372c.set(false);
        this.f64373d.set(false);
        this.f64375f.set(false);
        this.f64376g.set(false);
        this.f64377h.set(false);
        this.f64378i.set(false);
        this.f64379j.set(false);
        this.f64380k.set(false);
        this.f64381l.set(false);
        b(a.EnumC0888a.Destroyed);
        synchronized (this.f64382m) {
            this.f64382m.clear();
            m mVar = m.f77947a;
        }
    }
}
