package kotlin.properties;

import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface e extends d {
    @Override // kotlin.properties.d
    Object getValue(Object obj, @NotNull KProperty<?> kProperty);

    void setValue(Object obj, @NotNull KProperty<?> kProperty, Object obj2);
}
