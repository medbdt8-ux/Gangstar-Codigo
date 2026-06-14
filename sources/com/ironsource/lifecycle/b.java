package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ironsource.EnumC3569ka;
import com.ironsource.InterfaceC3552ja;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.lifecycle.a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final b f37619m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static AtomicBoolean f37620n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final long f37621o = 700;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37622a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37623b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37624c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37625d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EnumC3569ka f37626e = EnumC3569ka.NONE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<InterfaceC3552ja> f37627f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f37628g = new Runnable() { // from class: com.ironsource.lifecycle.c
        @Override // java.lang.Runnable
        public final void run() {
            this.f37635a.f();
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f37629h = new Runnable() { // from class: com.ironsource.lifecycle.d
        @Override // java.lang.Runnable
        public final void run() {
            this.f37636a.g();
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f37630i = new Runnable() { // from class: com.ironsource.lifecycle.e
        @Override // java.lang.Runnable
        public final void run() {
            this.f37637a.h();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f37631j = new Runnable() { // from class: com.ironsource.lifecycle.f
        @Override // java.lang.Runnable
        public final void run() {
            this.f37638a.i();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f37632k = new Runnable() { // from class: com.ironsource.lifecycle.g
        @Override // java.lang.Runnable
        public final void run() {
            this.f37639a.j();
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a.InterfaceC0450a f37633l = new a();

    class a implements a.InterfaceC0450a {
        a() {
        }

        @Override // com.ironsource.lifecycle.a.InterfaceC0450a
        public void a(Activity activity) {
            b.this.c(activity);
        }

        @Override // com.ironsource.lifecycle.a.InterfaceC0450a
        public void b(Activity activity) {
        }

        @Override // com.ironsource.lifecycle.a.InterfaceC0450a
        public void onResume(Activity activity) {
            b.this.b(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        a();
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        Iterator<InterfaceC3552ja> it = this.f37627f.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        Iterator<InterfaceC3552ja> it = this.f37627f.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        Iterator<InterfaceC3552ja> it = this.f37627f.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        Iterator<InterfaceC3552ja> it = this.f37627f.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        com.ironsource.lifecycle.a.b(activity);
        com.ironsource.lifecycle.a aVarA = com.ironsource.lifecycle.a.a(activity);
        if (aVarA != null) {
            aVarA.d(this.f37633l);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        d(activity);
    }

    public static b d() {
        return f37619m;
    }

    public void a(InterfaceC3552ja interfaceC3552ja) {
        if (!IronsourceLifecycleProvider.a() || interfaceC3552ja == null || this.f37627f.contains(interfaceC3552ja)) {
            return;
        }
        this.f37627f.add(interfaceC3552ja);
    }

    public void b(InterfaceC3552ja interfaceC3552ja) {
        if (this.f37627f.contains(interfaceC3552ja)) {
            this.f37627f.remove(interfaceC3552ja);
        }
    }

    public EnumC3569ka c() {
        return this.f37626e;
    }

    public boolean e() {
        return this.f37626e == EnumC3569ka.STOPPED;
    }

    void c(Activity activity) {
        int i10 = this.f37622a + 1;
        this.f37622a = i10;
        if (i10 == 1 && this.f37625d) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f37632k);
            this.f37625d = false;
            this.f37626e = EnumC3569ka.STARTED;
        }
    }

    void d(Activity activity) {
        this.f37622a--;
        b();
    }

    void b(Activity activity) {
        int i10 = this.f37623b + 1;
        this.f37623b = i10;
        if (i10 == 1) {
            if (this.f37624c) {
                IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f37631j);
                this.f37624c = false;
                this.f37626e = EnumC3569ka.RESUMED;
                return;
            }
            IronSourceThreadManager.INSTANCE.removeUiThreadTask(this.f37628g);
        }
    }

    void a(Context context) {
        Application application;
        if (!f37620n.compareAndSet(false, true) || (application = (Application) context.getApplicationContext()) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    void a(Activity activity) {
        int i10 = this.f37623b - 1;
        this.f37623b = i10;
        if (i10 == 0) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(this.f37628g, 700L);
        }
    }

    private void a() {
        if (this.f37623b == 0) {
            this.f37624c = true;
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f37629h);
            this.f37626e = EnumC3569ka.PAUSED;
        }
    }

    private void b() {
        if (this.f37622a == 0 && this.f37624c) {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f37630i);
            this.f37625d = true;
            this.f37626e = EnumC3569ka.STOPPED;
        }
    }
}
