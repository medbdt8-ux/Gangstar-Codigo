package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3746v implements Hb<C3729u, E0> {
    @Override // com.ironsource.Hb
    @NotNull
    public E0 a(@NotNull C3729u input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new E0(input.f(), input.d(), input.e(), input.b(), input.a());
    }
}
