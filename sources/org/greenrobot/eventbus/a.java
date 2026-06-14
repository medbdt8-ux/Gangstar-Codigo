package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes10.dex */
class a implements Runnable, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f81371a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventBus f81372b;

    a(EventBus eventBus) {
        this.f81372b = eventBus;
    }

    @Override // org.greenrobot.eventbus.g
    public void enqueue(j jVar, Object obj) {
        this.f81371a.a(e.a(jVar, obj));
        this.f81372b.c().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVarB = this.f81371a.b();
        if (eVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f81372b.e(eVarB);
    }
}
