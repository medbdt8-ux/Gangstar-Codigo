package io.ktor.http.parsing;

import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import pa.d;
import pa.e;

/* JADX INFO: loaded from: classes10.dex */
public final class GrammarBuilderKt {
    @NotNull
    public static final d grammar(@NotNull l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        e eVar = new e();
        block.invoke(eVar);
        return eVar.build();
    }
}
