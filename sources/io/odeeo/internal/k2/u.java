package io.odeeo.internal.k2;

import java.io.IOException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class u {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> io.odeeo.internal.c.c<io.odeeo.internal.q2.r<T>, Exception> transformNetworkErrors(@NotNull io.odeeo.internal.c.c<io.odeeo.internal.q2.r<T>, ? extends Exception> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar instanceof io.odeeo.internal.c.b) {
            int iCode = ((io.odeeo.internal.q2.r) ((io.odeeo.internal.c.b) cVar).getValue()).code();
            return iCode != 900 ? iCode != 901 ? cVar : new io.odeeo.internal.c.a(new IOException()) : new io.odeeo.internal.c.a(new Exception());
        }
        if (cVar instanceof io.odeeo.internal.c.a) {
            return cVar;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final <T> io.odeeo.internal.c.c<T, Exception> tryResult(@NotNull oc.a func) {
        Intrinsics.checkNotNullParameter(func, "func");
        try {
            return new io.odeeo.internal.c.b(func.invoke());
        } catch (Exception e10) {
            return new io.odeeo.internal.c.a(e10);
        }
    }
}
