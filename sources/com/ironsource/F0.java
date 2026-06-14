package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class F0 implements Hb<E0, C3641oc> {
    @Override // com.ironsource.Hb
    @NotNull
    public C3641oc a(@NotNull E0 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new C3641oc(input.e(), input.c(), input.b(), input.a());
    }
}
