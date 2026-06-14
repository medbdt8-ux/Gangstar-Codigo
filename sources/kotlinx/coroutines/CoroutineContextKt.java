package kotlinx.coroutines;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CoroutineContextKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final CoroutineContext d(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z10) {
        boolean zG = g(coroutineContext);
        boolean zG2 = g(coroutineContext2);
        if (!zG && !zG2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f77715a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new oc.p() { // from class: kotlinx.coroutines.p
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return CoroutineContextKt.e(ref$ObjectRef, z10, (CoroutineContext) obj, (CoroutineContext.Element) obj2);
            }
        });
        if (zG2) {
            ref$ObjectRef.element = ((CoroutineContext) ref$ObjectRef.element).fold(emptyCoroutineContext, new oc.p() { // from class: kotlinx.coroutines.q
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return CoroutineContextKt.f((CoroutineContext) obj, (CoroutineContext.Element) obj2);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) ref$ObjectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext e(Ref$ObjectRef ref$ObjectRef, boolean z10, CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return coroutineContext.plus(element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext f(CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return coroutineContext.plus(element);
    }

    private static final boolean g(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new oc.p() { // from class: kotlinx.coroutines.o
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(CoroutineContextKt.h(((Boolean) obj).booleanValue(), (CoroutineContext.Element) obj2));
            }
        })).booleanValue();
    }

    @Nullable
    public static final String getCoroutineName(@NotNull CoroutineContext coroutineContext) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(boolean z10, CoroutineContext.Element element) {
        return z10;
    }

    @NotNull
    public static final CoroutineContext newCoroutineContext(@NotNull s sVar, @NotNull CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextD = d(sVar.getCoroutineContext(), coroutineContext, true);
        return (coroutineContextD == Dispatchers.getDefault() || coroutineContextD.get(ContinuationInterceptor.O8) != null) ? coroutineContextD : coroutineContextD.plus(Dispatchers.getDefault());
    }

    @Nullable
    public static final h1 undispatchedCompletion(@NotNull kotlin.coroutines.jvm.internal.b bVar) {
        while (!(bVar instanceof v) && (bVar = bVar.getCallerFrame()) != null) {
            if (bVar instanceof h1) {
                return (h1) bVar;
            }
        }
        return null;
    }

    @Nullable
    public static final h1 updateUndispatchedCompletion(@NotNull jc.c<?> cVar, @NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        if (!(cVar instanceof kotlin.coroutines.jvm.internal.b) || coroutineContext.get(i1.f78914a) == null) {
            return null;
        }
        h1 h1VarUndispatchedCompletion = undispatchedCompletion((kotlin.coroutines.jvm.internal.b) cVar);
        if (h1VarUndispatchedCompletion != null) {
            h1VarUndispatchedCompletion.saveThreadContext(coroutineContext, obj);
        }
        return h1VarUndispatchedCompletion;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> T withContinuationContext(@org.jetbrains.annotations.NotNull jc.c<?> r2, @org.jetbrains.annotations.Nullable java.lang.Object r3, @org.jetbrains.annotations.NotNull oc.a r4) {
        /*
            kotlin.coroutines.CoroutineContext r0 = r2.getContext()
            java.lang.Object r3 = kotlinx.coroutines.internal.ThreadContextKt.updateThreadContext(r0, r3)
            kotlinx.coroutines.internal.u r1 = kotlinx.coroutines.internal.ThreadContextKt.f78950a
            if (r3 == r1) goto L11
            kotlinx.coroutines.h1 r2 = updateUndispatchedCompletion(r2, r0, r3)
            goto L12
        L11:
            r2 = 0
        L12:
            r1 = 1
            java.lang.Object r4 = r4.invoke()     // Catch: java.lang.Throwable -> L29
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            if (r2 == 0) goto L22
            boolean r2 = r2.clearThreadContext()
            if (r2 == 0) goto L25
        L22:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r0, r3)
        L25:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return r4
        L29:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            if (r2 == 0) goto L35
            boolean r2 = r2.clearThreadContext()
            if (r2 == 0) goto L38
        L35:
            kotlinx.coroutines.internal.ThreadContextKt.restoreThreadContext(r0, r3)
        L38:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CoroutineContextKt.withContinuationContext(jc.c, java.lang.Object, oc.a):java.lang.Object");
    }

    public static final <T> T withCoroutineContext(@NotNull CoroutineContext coroutineContext, @Nullable Object obj, @NotNull oc.a aVar) {
        Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(coroutineContext, obj);
        try {
            return (T) aVar.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            ThreadContextKt.restoreThreadContext(coroutineContext, objUpdateThreadContext);
            InlineMarker.finallyEnd(1);
        }
    }

    @NotNull
    public static final CoroutineContext newCoroutineContext(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2) {
        return !g(coroutineContext2) ? coroutineContext.plus(coroutineContext2) : d(coroutineContext, coroutineContext2, false);
    }
}
