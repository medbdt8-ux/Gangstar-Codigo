package androidx.compose.runtime;

import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Stable
public interface MutableState<T> extends State<T> {
    T component1();

    @NotNull
    l component2();

    @Override // androidx.compose.runtime.State
    T getValue();

    void setValue(T t10);
}
