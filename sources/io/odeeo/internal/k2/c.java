package io.odeeo.internal.k2;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.util.CoroutineExtensionsKt$launch$1", f = "CoroutineExtensions.kt", i = {}, l = {13}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ oc.p f72866c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(oc.p pVar, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f72866c = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            a aVar = new a(this.f72866c, cVar);
            aVar.f72865b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f72864a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) this.f72865b;
                oc.p pVar = this.f72866c;
                this.f72864a = 1;
                if (pVar.invoke(sVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.util.CoroutineExtensionsKt", f = "CoroutineExtensions.kt", i = {0, 0, 0}, l = {22}, m = "withLockSafe", n = {"$this$withLockSafe", "owner", "action"}, s = {"L$0", "L$1", "L$2"})
    public static final class b<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f72868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f72869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f72870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72871e;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72870d = obj;
            this.f72871e |= Integer.MIN_VALUE;
            return c.withLockSafe(null, null, null, this);
        }
    }

    @NotNull
    public static final Job launch(@NotNull oc.p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new a(block, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object withLockSafe(@org.jetbrains.annotations.NotNull kotlinx.coroutines.sync.Mutex r4, @org.jetbrains.annotations.Nullable java.lang.Object r5, @org.jetbrains.annotations.NotNull oc.a r6, @org.jetbrains.annotations.NotNull jc.c<? super T> r7) {
        /*
            boolean r0 = r7 instanceof io.odeeo.internal.k2.c.b
            if (r0 == 0) goto L13
            r0 = r7
            io.odeeo.internal.k2.c$b r0 = (io.odeeo.internal.k2.c.b) r0
            int r1 = r0.f72871e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f72871e = r1
            goto L18
        L13:
            io.odeeo.internal.k2.c$b r0 = new io.odeeo.internal.k2.c$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f72870d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f72871e
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.f72869c
            r6 = r4
            oc.a r6 = (oc.a) r6
            java.lang.Object r5 = r0.f72868b
            java.lang.Object r4 = r0.f72867a
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f72867a = r4
            r0.f72868b = r5
            r0.f72869c = r6
            r0.f72871e = r3
            java.lang.Object r7 = r4.lock(r5, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            java.lang.Object r6 = r6.invoke()     // Catch: java.lang.Throwable -> L6e
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            kotlin.Result$a r7 = kotlin.Result.f77513a     // Catch: java.lang.Throwable -> L60
            r4.unlock(r5)     // Catch: java.lang.Throwable -> L60
            kotlin.m r4 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L60
            kotlin.Result.m8231constructorimpl(r4)     // Catch: java.lang.Throwable -> L60
            goto L6a
        L60:
            r4 = move-exception
            kotlin.Result$a r5 = kotlin.Result.f77513a
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m8231constructorimpl(r4)
        L6a:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return r6
        L6e:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            kotlin.Result$a r7 = kotlin.Result.f77513a     // Catch: java.lang.Throwable -> L7d
            r4.unlock(r5)     // Catch: java.lang.Throwable -> L7d
            kotlin.m r4 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L7d
            kotlin.Result.m8231constructorimpl(r4)     // Catch: java.lang.Throwable -> L7d
            goto L87
        L7d:
            r4 = move-exception
            kotlin.Result$a r5 = kotlin.Result.f77513a
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m8231constructorimpl(r4)
        L87:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.k2.c.withLockSafe(kotlinx.coroutines.sync.Mutex, java.lang.Object, oc.a, jc.c):java.lang.Object");
    }

    public static /* synthetic */ Object withLockSafe$default(Mutex mutex, Object obj, oc.a aVar, jc.c cVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        InlineMarker.mark(0);
        mutex.lock(obj, cVar);
        InlineMarker.mark(1);
        try {
            return aVar.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            try {
                Result.a aVar2 = Result.f77513a;
                mutex.unlock(obj);
                Result.m8231constructorimpl(kotlin.m.f77947a);
            } catch (Throwable th) {
                Result.a aVar3 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            InlineMarker.finallyEnd(1);
        }
    }
}
