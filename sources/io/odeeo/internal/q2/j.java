package io.odeeo.internal.q2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f74075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<?> f74076b;

    public j(Method method, List<?> list) {
        this.f74075a = method;
        this.f74076b = Collections.unmodifiableList(list);
    }

    public static j of(Method method, List<?> list) {
        w.a(method, "method == null");
        w.a(list, "arguments == null");
        return new j(method, new ArrayList(list));
    }

    public List<?> arguments() {
        return this.f74076b;
    }

    public Method method() {
        return this.f74075a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f74075a.getDeclaringClass().getName(), this.f74075a.getName(), this.f74076b);
    }
}
