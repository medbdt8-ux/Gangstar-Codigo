package kotlin.reflect;

import kotlin.reflect.KMutableProperty;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KMutableProperty1<T, V> extends KProperty1<T, V>, KMutableProperty<V> {

    public interface Setter<T, V> extends KMutableProperty.Setter<V>, p {
        @Override // oc.p
        /* synthetic */ Object invoke(Object obj, Object obj2);
    }

    @Override // kotlin.reflect.KMutableProperty
    @NotNull
    Setter<T, V> getSetter();

    @Override // kotlin.reflect.KProperty1, oc.l
    /* synthetic */ Object invoke(Object obj);

    void set(T t10, V v10);
}
