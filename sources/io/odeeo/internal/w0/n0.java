package io.odeeo.internal.w0;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public interface n0<K, V> extends l0<K, V>, d3<K, V> {
    @Override // io.odeeo.internal.w0.l0, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    /* synthetic */ Map asMap();

    @Override // io.odeeo.internal.w0.l0, io.odeeo.internal.w0.e2
    /* synthetic */ Set entries();

    @Override // io.odeeo.internal.w0.l0
    /* synthetic */ io.odeeo.internal.v0.v entryPredicate();

    @Override // io.odeeo.internal.w0.l0, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    /* synthetic */ Set get(Object obj);

    @Override // io.odeeo.internal.w0.l0, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    /* synthetic */ Set removeAll(Object obj);

    @Override // io.odeeo.internal.w0.l0, io.odeeo.internal.w0.e2, io.odeeo.internal.w0.y1
    /* synthetic */ Set replaceValues(Object obj, Iterable iterable);

    @Override // io.odeeo.internal.w0.l0
    d3<K, V> unfiltered();

    @Override // io.odeeo.internal.w0.l0
    /* synthetic */ e2 unfiltered();
}
