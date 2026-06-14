package kotlinx.coroutines.selects;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface j extends i, j1 {
    @Override // kotlinx.coroutines.selects.i
    /* synthetic */ void disposeOnCompletion(@NotNull z zVar);

    @Override // kotlinx.coroutines.selects.i
    @NotNull
    /* synthetic */ CoroutineContext getContext();

    /* synthetic */ void invokeOnCancellation(@NotNull t tVar, int i10);

    @Override // kotlinx.coroutines.selects.i
    /* synthetic */ void selectInRegistrationPhase(@Nullable Object obj);

    @Override // kotlinx.coroutines.selects.i
    /* synthetic */ boolean trySelect(@NotNull Object obj, @Nullable Object obj2);
}
