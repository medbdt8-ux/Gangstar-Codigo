package kotlinx.coroutines.intrinsics;

import jc.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.m;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.internal.DispatchedContinuationKt;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CancellableKt {
    private static final void a(c cVar, Throwable th) throws Throwable {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).getCause();
        }
        Result.a aVar = Result.f77513a;
        cVar.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(th)));
        throw th;
    }

    public static final <T> void startCoroutineCancellable(@NotNull l lVar, @NotNull c<? super T> cVar) {
        try {
            c cVarIntercepted = a.intercepted(a.createCoroutineUnintercepted(lVar, cVar));
            Result.a aVar = Result.f77513a;
            DispatchedContinuationKt.resumeCancellableWith(cVarIntercepted, Result.m8231constructorimpl(m.f77947a));
        } catch (Throwable th) {
            a(cVar, th);
        }
    }

    public static final <R, T> void startCoroutineCancellable(@NotNull p pVar, R r10, @NotNull c<? super T> cVar) {
        try {
            c cVarIntercepted = a.intercepted(a.createCoroutineUnintercepted(pVar, r10, cVar));
            Result.a aVar = Result.f77513a;
            DispatchedContinuationKt.resumeCancellableWith(cVarIntercepted, Result.m8231constructorimpl(m.f77947a));
        } catch (Throwable th) {
            a(cVar, th);
        }
    }

    public static final void startCoroutineCancellable(@NotNull c<? super m> cVar, @NotNull c<?> cVar2) throws Throwable {
        try {
            c cVarIntercepted = a.intercepted(cVar);
            Result.a aVar = Result.f77513a;
            DispatchedContinuationKt.resumeCancellableWith(cVarIntercepted, Result.m8231constructorimpl(m.f77947a));
        } catch (Throwable th) {
            a(cVar2, th);
        }
    }
}
