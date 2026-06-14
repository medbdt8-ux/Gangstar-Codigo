package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Ve implements Hb<Pe, C3729u> {
    @Override // com.ironsource.Hb
    @NotNull
    public C3729u a(@NotNull Pe input) {
        T7 t7E;
        String strC;
        String strG;
        String strI;
        String strH;
        Intrinsics.checkNotNullParameter(input, "input");
        We weB = input.b();
        N nA = input.a();
        String str = (nA == null || (strH = nA.h()) == null) ? "0" : strH;
        N nA2 = input.a();
        String str2 = (nA2 == null || (strI = nA2.i()) == null) ? "0" : strI;
        N nA3 = input.a();
        String str3 = (nA3 == null || (strG = nA3.g()) == null) ? "0" : strG;
        N nA4 = input.a();
        if (nA4 == null || (t7E = nA4.e()) == null) {
            t7E = T7.UnknownProvider;
        }
        T7 t72 = t7E;
        N nA5 = input.a();
        if (nA5 == null || (strC = nA5.c()) == null) {
            strC = "0";
        }
        return new C3729u(weB, str, str2, str3, t72, strC);
    }
}
