package androidx.datastore.core;

import jc.c;
import kotlinx.coroutines.flow.e;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface DataStore<T> {
    @NotNull
    e getData();

    @Nullable
    Object updateData(@NotNull p pVar, @NotNull c<? super T> cVar);
}
