package com.ironsource;

import com.ironsource.F9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class D9 extends C3510h1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public D9(@NotNull InterfaceC3560k1 eventBaseData) {
        Intrinsics.checkNotNullParameter(eventBaseData, "eventBaseData");
        G9 g9I = G9.i();
        Intrinsics.checkNotNullExpressionValue(g9I, "getInstance()");
        super(eventBaseData, g9I, new F9.c(), null, 8, null);
    }
}
