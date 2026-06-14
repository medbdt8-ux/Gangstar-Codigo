package kotlin.reflect;

import kotlin.reflect.KMutableProperty;
import oc.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KMutableProperty2<D, E, V> extends KProperty2<D, E, V>, KMutableProperty<V> {

    public interface Setter<D, E, V> extends KMutableProperty.Setter<V>, q {
        @Override // oc.q
        /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3);
    }

    @Override // kotlin.reflect.KMutableProperty
    @NotNull
    Setter<D, E, V> getSetter();

    @Override // kotlin.reflect.KProperty2, oc.p
    /* synthetic */ Object invoke(Object obj, Object obj2);

    void set(D d10, E e10, V v10);
}
