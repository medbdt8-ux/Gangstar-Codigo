package kotlin.reflect;

import kotlin.reflect.KProperty;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface KProperty1<T, V> extends KProperty<V>, l {

    public interface Getter<T, V> extends KProperty.Getter<V>, l {
        @Override // oc.l
        /* synthetic */ Object invoke(Object obj);
    }

    V get(T t10);

    @Nullable
    Object getDelegate(T t10);

    @Override // kotlin.reflect.KProperty
    @NotNull
    Getter<T, V> getGetter();

    @Override // oc.l
    /* synthetic */ Object invoke(Object obj);
}
