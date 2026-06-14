package io.odeeo.internal.w0;

import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public interface g3<T> extends Iterable<T> {
    Comparator<? super T> comparator();

    @Override // java.lang.Iterable
    Iterator<T> iterator();
}
