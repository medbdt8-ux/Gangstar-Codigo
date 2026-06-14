package kotlin.reflect;

import kotlin.reflect.KProperty;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface KProperty2<D, E, V> extends KProperty<V>, p {

    public interface Getter<D, E, V> extends KProperty.Getter<V>, p {
        @Override // oc.p
        /* synthetic */ Object invoke(Object obj, Object obj2);
    }

    V get(D d10, E e10);

    @Nullable
    Object getDelegate(D d10, E e10);

    @Override // kotlin.reflect.KProperty
    @NotNull
    Getter<D, E, V> getGetter();

    @Override // oc.p
    /* synthetic */ Object invoke(Object obj, Object obj2);
}
