package kotlin.reflect;

import kotlin.reflect.KMutableProperty;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KMutableProperty0<V> extends KProperty0<V>, KMutableProperty<V> {

    public interface Setter<V> extends KMutableProperty.Setter<V>, l {
        @Override // oc.l
        /* synthetic */ Object invoke(Object obj);
    }

    @Override // kotlin.reflect.KMutableProperty
    @NotNull
    Setter<V> getSetter();

    @Override // kotlin.reflect.KProperty0, oc.a
    /* synthetic */ Object invoke();

    void set(V v10);
}
