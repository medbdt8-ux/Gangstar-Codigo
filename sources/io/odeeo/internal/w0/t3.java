package io.odeeo.internal.w0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public final class t3 extends p2<Object> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t3 f76130a = new t3();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f76130a;
    }

    @Override // io.odeeo.internal.w0.p2, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return obj.toString().compareTo(obj2.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}
