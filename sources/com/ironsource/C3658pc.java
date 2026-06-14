package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3658pc implements Hb<C3641oc, C3476f1> {
    @Override // com.ironsource.Hb
    @NotNull
    public C3476f1 a(@NotNull C3641oc input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new C3476f1(input.d(), input.b(), input.a());
    }
}
