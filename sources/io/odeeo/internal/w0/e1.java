package io.odeeo.internal.w0;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class e1<K, V> extends f<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f75771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f75772b;

    public e1(K k10, V v10) {
        this.f75771a = k10;
        this.f75772b = v10;
    }

    @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
    public final K getKey() {
        return this.f75771a;
    }

    @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
    public final V getValue() {
        return this.f75772b;
    }

    @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
    public final V setValue(V v10) {
        throw new UnsupportedOperationException();
    }
}
