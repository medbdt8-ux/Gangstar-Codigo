package io.odeeo.internal.w0;

import java.util.Queue;

/* JADX INFO: loaded from: classes10.dex */
public class a0<T> extends b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Queue<T> f75566c;

    public a0(Queue<T> queue) {
        this.f75566c = (Queue) io.odeeo.internal.v0.u.checkNotNull(queue);
    }

    @Override // io.odeeo.internal.w0.b
    public T computeNext() {
        return this.f75566c.isEmpty() ? a() : this.f75566c.remove();
    }
}
