package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes10.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f81402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f81403b;

    f() {
    }

    synchronized void a(e eVar) {
        try {
            if (eVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            e eVar2 = this.f81403b;
            if (eVar2 != null) {
                eVar2.f81401c = eVar;
                this.f81403b = eVar;
            } else {
                if (this.f81402a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f81403b = eVar;
                this.f81402a = eVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized e b() {
        e eVar;
        eVar = this.f81402a;
        if (eVar != null) {
            e eVar2 = eVar.f81401c;
            this.f81402a = eVar2;
            if (eVar2 == null) {
                this.f81403b = null;
            }
        }
        return eVar;
    }

    synchronized e c(int i10) {
        try {
            if (this.f81402a == null) {
                wait(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}
