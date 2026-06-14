package com.mbridge.msdk.dycreator.bus;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
final class SubscriberMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f41935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f41936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f41937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f41938d;

    SubscriberMethod(Method method, ThreadMode threadMode, Class<?> cls) {
        this.f41935a = method;
        this.f41936b = threadMode;
        this.f41937c = cls;
    }

    private synchronized void a() {
        if (this.f41938d == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f41935a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f41935a.getName());
            sb2.append('(');
            sb2.append(this.f41937c.getName());
            this.f41938d = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SubscriberMethod)) {
            return false;
        }
        a();
        return this.f41938d.equals(((SubscriberMethod) obj).f41938d);
    }

    public int hashCode() {
        return this.f41935a.hashCode();
    }
}
