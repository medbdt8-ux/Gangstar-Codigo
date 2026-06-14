package io.odeeo.internal.w0;

import io.odeeo.internal.w0.w2;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class u2<K, V> extends c1<K, V> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final u2<Object, Object> f76143k = new u2<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int[] f76144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Object[] f76145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f76146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f76147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient u2<V, K> f76148j;

    /* JADX WARN: Multi-variable type inference failed */
    public u2() {
        this.f76144f = null;
        this.f76145g = new Object[0];
        this.f76146h = 0;
        this.f76147i = 0;
        this.f76148j = this;
    }

    @Override // io.odeeo.internal.w0.j1
    public q1<Map.Entry<K, V>> a() {
        return new w2.a(this, this.f76145g, this.f76146h, this.f76147i);
    }

    @Override // io.odeeo.internal.w0.j1
    public q1<K> b() {
        return new w2.b(this, new w2.c(this.f76145g, this.f76146h, this.f76147i));
    }

    @Override // io.odeeo.internal.w0.j1
    public boolean e() {
        return false;
    }

    @Override // io.odeeo.internal.w0.j1, java.util.Map
    public V get(Object obj) {
        return (V) w2.a(this.f76144f, this.f76145g, this.f76147i, this.f76146h, obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f76147i;
    }

    @Override // io.odeeo.internal.w0.c1, io.odeeo.internal.w0.n
    public c1<V, K> inverse() {
        return this.f76148j;
    }

    public u2(Object[] objArr, int i10) {
        this.f76145g = objArr;
        this.f76147i = i10;
        this.f76146h = 0;
        int iA = i10 >= 2 ? q1.a(i10) : 0;
        this.f76144f = w2.a(objArr, i10, iA, 0);
        this.f76148j = new u2<>(w2.a(objArr, i10, iA, 1), objArr, i10, this);
    }

    public u2(int[] iArr, Object[] objArr, int i10, u2<V, K> u2Var) {
        this.f76144f = iArr;
        this.f76145g = objArr;
        this.f76146h = 1;
        this.f76147i = i10;
        this.f76148j = u2Var;
    }
}
