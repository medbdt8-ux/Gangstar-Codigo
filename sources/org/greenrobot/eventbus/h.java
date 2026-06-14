package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f81404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f81405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class f81406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f81407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f81408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f81409f;

    public h(Method method, Class<?> cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f81404a = method;
        this.f81405b = threadMode;
        this.f81406c = cls;
        this.f81407d = i10;
        this.f81408e = z10;
    }

    private synchronized void a() {
        if (this.f81409f == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f81404a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f81404a.getName());
            sb2.append('(');
            sb2.append(this.f81406c.getName());
            this.f81409f = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        a();
        h hVar = (h) obj;
        hVar.a();
        return this.f81409f.equals(hVar.f81409f);
    }

    public int hashCode() {
        return this.f81404a.hashCode();
    }
}
