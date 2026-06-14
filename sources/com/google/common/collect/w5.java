package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
abstract class w5 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f27419a;

    w5(Iterator it) {
        this.f27419a = (Iterator) Preconditions.checkNotNull(it);
    }

    abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27419a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f27419a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f27419a.remove();
    }
}
