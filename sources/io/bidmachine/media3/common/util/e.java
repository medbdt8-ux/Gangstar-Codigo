package io.bidmachine.media3.common.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f58058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f58059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f58060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f58061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f58062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f58063f;

    public interface a {
        void onStateChanged(Object obj, Object obj2);
    }

    public e(Object obj, Looper looper, Looper looper2, f fVar, a aVar) {
        this.f58058a = fVar.createHandler(looper, null);
        this.f58059b = fVar.createHandler(looper2, null);
        this.f58061d = obj;
        this.f58062e = obj;
        this.f58060c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Object obj) {
        if (this.f58063f == 0) {
            g(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Object obj) {
        int i10 = this.f58063f - 1;
        this.f58063f = i10;
        if (i10 == 0) {
            g(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(com.google.common.base.d dVar) {
        final Object objApply = dVar.apply(this.f58062e);
        this.f58062e = objApply;
        this.f58059b.post(new Runnable() { // from class: io.bidmachine.media3.common.util.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f58055a.e(objApply);
            }
        });
    }

    private void g(Object obj) {
        Object obj2 = this.f58061d;
        this.f58061d = obj;
        if (obj2.equals(obj)) {
            return;
        }
        this.f58060c.onStateChanged(obj2, obj);
    }

    public Object get() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.f58059b.getLooper()) {
            return this.f58061d;
        }
        Assertions.checkState(looperMyLooper == this.f58058a.getLooper());
        return this.f58062e;
    }

    public void runInBackground(Runnable runnable) {
        this.f58058a.post(runnable);
    }

    public void setStateInBackground(final Object obj) {
        this.f58062e = obj;
        this.f58059b.post(new Runnable() { // from class: io.bidmachine.media3.common.util.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f58053a.d(obj);
            }
        });
    }

    public void updateStateAsync(com.google.common.base.d dVar, final com.google.common.base.d dVar2) {
        Assertions.checkState(Looper.myLooper() == this.f58059b.getLooper());
        this.f58063f++;
        this.f58058a.post(new Runnable() { // from class: io.bidmachine.media3.common.util.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f58051a.f(dVar2);
            }
        });
        g(dVar.apply(this.f58061d));
    }
}
