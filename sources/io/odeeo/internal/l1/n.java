package io.odeeo.internal.l1;

import io.odeeo.internal.l1.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface n {

    public static final class a implements n {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.odeeo.internal.l1.n
        @NotNull
        public m create() {
            return new m.a(null, 1, 0 == true ? 1 : 0);
        }

        @Override // io.odeeo.internal.l1.n
        @NotNull
        public m create(@NotNull io.odeeo.internal.q1.a initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            return new m.a(initialState);
        }
    }

    @NotNull
    m create();

    @NotNull
    m create(@NotNull io.odeeo.internal.q1.a aVar);
}
