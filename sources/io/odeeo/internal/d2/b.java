package io.odeeo.internal.d2;

import java.lang.Throwable;
import jc.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b<V, E extends Throwable> extends a<V, E, m> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull CoroutineDispatcher dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
    }

    @Nullable
    public abstract Object a(@NotNull c<? super io.odeeo.internal.c.c<? extends V, ? extends E>> cVar);

    @Override // io.odeeo.internal.d2.a
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object execute(@NotNull m mVar, @NotNull c<? super io.odeeo.internal.c.c<? extends V, ? extends E>> cVar) {
        return a(cVar);
    }

    @Nullable
    public final Object invoke(@NotNull c<? super io.odeeo.internal.c.c<? extends V, ? extends E>> cVar) {
        return invoke(m.f77947a, cVar);
    }
}
