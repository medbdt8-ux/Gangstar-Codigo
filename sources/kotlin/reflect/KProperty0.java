package kotlin.reflect;

import kotlin.reflect.KProperty;
import oc.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface KProperty0<V> extends KProperty<V>, a {

    public interface Getter<V> extends KProperty.Getter<V>, a {
        @Override // oc.a
        /* synthetic */ Object invoke();
    }

    V get();

    @Nullable
    Object getDelegate();

    @Override // kotlin.reflect.KProperty
    @NotNull
    Getter<V> getGetter();

    @Override // oc.a
    /* synthetic */ Object invoke();
}
