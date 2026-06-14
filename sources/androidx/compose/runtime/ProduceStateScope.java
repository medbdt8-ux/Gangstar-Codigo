package androidx.compose.runtime;

import jc.c;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface ProduceStateScope<T> extends MutableState<T>, s {
    @Nullable
    Object awaitDispose(@NotNull oc.a aVar, @NotNull c<?> cVar);

    @Override // kotlinx.coroutines.s
    @NotNull
    /* synthetic */ CoroutineContext getCoroutineContext();
}
