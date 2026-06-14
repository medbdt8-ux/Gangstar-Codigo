package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import io.odeeo.internal.h1.g;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class FreezableUtils {
    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull ArrayList<E> arrayList) {
        g gVar = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            gVar.add(arrayList.get(i10).freeze());
        }
        return gVar;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(@NonNull Iterable<E> iterable) {
        g gVar = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            gVar.add(it.next().freeze());
        }
        return gVar;
    }

    @NonNull
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(@NonNull E[] eArr) {
        g gVar = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e10 : eArr) {
            gVar.add(e10.freeze());
        }
        return gVar;
    }
}
