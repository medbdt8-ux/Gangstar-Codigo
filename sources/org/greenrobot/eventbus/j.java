package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes10.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f81422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final h f81423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f81424c = true;

    j(Object obj, h hVar) {
        this.f81422a = obj;
        this.f81423b = hVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f81422a == jVar.f81422a && this.f81423b.equals(jVar.f81423b);
    }

    public int hashCode() {
        return this.f81422a.hashCode() + this.f81423b.f81409f.hashCode();
    }
}
