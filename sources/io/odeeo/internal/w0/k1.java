package io.odeeo.internal.w0;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class k1<K, V> extends q1<Map.Entry<K, V>> {

    public static class a<K, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j1<K, V> f75967a;

        public a(j1<K, V> j1Var) {
            this.f75967a = j1Var;
        }

        public Object readResolve() {
            return this.f75967a.entrySet();
        }
    }

    @Override // io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        V v10 = f().get(entry.getKey());
        return v10 != null && v10.equals(entry.getValue());
    }

    @Override // io.odeeo.internal.w0.q1
    public boolean e() {
        return f().d();
    }

    public abstract j1<K, V> f();

    @Override // io.odeeo.internal.w0.q1, java.util.Collection, java.util.Set
    public int hashCode() {
        return f().hashCode();
    }

    @Override // io.odeeo.internal.w0.d1
    public boolean isPartialView() {
        return f().e();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return f().size();
    }

    @Override // io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1
    public Object writeReplace() {
        return new a(f());
    }
}
