package io.odeeo.internal.q2;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k {

    public static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.q2.b f74077a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(io.odeeo.internal.q2.b bVar) {
            super(1);
            this.f74077a = bVar;
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return kotlin.m.f77947a;
        }

        public final void invoke(@Nullable Throwable th) {
            this.f74077a.cancel();
        }
    }

    public static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.q2.b f74078a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(io.odeeo.internal.q2.b bVar) {
            super(1);
            this.f74078a = bVar;
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return kotlin.m.f77947a;
        }

        public final void invoke(@Nullable Throwable th) {
            this.f74078a.cancel();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class c<T> implements io.odeeo.internal.q2.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CancellableContinuation f74079a;

        public c(CancellableContinuation cancellableContinuation) {
            this.f74079a = cancellableContinuation;
        }

        @Override // io.odeeo.internal.q2.d
        public void onFailure(@NotNull io.odeeo.internal.q2.b<T> call, @NotNull Throwable t10) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t10, "t");
            CancellableContinuation cancellableContinuation = this.f74079a;
            Result.a aVar = Result.f77513a;
            cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(t10)));
        }

        @Override // io.odeeo.internal.q2.d
        public void onResponse(@NotNull io.odeeo.internal.q2.b<T> call, @NotNull r<T> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (!response.isSuccessful()) {
                CancellableContinuation cancellableContinuation = this.f74079a;
                io.odeeo.internal.q2.h hVar = new io.odeeo.internal.q2.h(response);
                Result.a aVar = Result.f77513a;
                cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(hVar)));
                return;
            }
            T tBody = response.body();
            if (tBody != null) {
                this.f74079a.resumeWith(Result.m8231constructorimpl(tBody));
                return;
            }
            Object objTag = call.request().tag(j.class);
            if (objTag == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(objTag, "call.request().tag(Invocation::class.java)!!");
            Method method = ((j) objTag).method();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Response from ");
            Intrinsics.checkExpressionValueIsNotNull(method, "method");
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
            sb2.append(declaringClass.getName());
            sb2.append('.');
            sb2.append(method.getName());
            sb2.append(" was null but response body type was declared as non-null");
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb2.toString());
            CancellableContinuation cancellableContinuation2 = this.f74079a;
            Result.a aVar2 = Result.f77513a;
            cancellableContinuation2.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(kotlinNullPointerException)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class d<T> implements io.odeeo.internal.q2.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CancellableContinuation f74080a;

        public d(CancellableContinuation cancellableContinuation) {
            this.f74080a = cancellableContinuation;
        }

        @Override // io.odeeo.internal.q2.d
        public void onFailure(@NotNull io.odeeo.internal.q2.b<T> call, @NotNull Throwable t10) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t10, "t");
            CancellableContinuation cancellableContinuation = this.f74080a;
            Result.a aVar = Result.f77513a;
            cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(t10)));
        }

        @Override // io.odeeo.internal.q2.d
        public void onResponse(@NotNull io.odeeo.internal.q2.b<T> call, @NotNull r<T> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.isSuccessful()) {
                this.f74080a.resumeWith(Result.m8231constructorimpl(response.body()));
                return;
            }
            CancellableContinuation cancellableContinuation = this.f74080a;
            io.odeeo.internal.q2.h hVar = new io.odeeo.internal.q2.h(response);
            Result.a aVar = Result.f77513a;
            cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(hVar)));
        }
    }

    public static final class e extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.q2.b f74081a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(io.odeeo.internal.q2.b bVar) {
            super(1);
            this.f74081a = bVar;
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return kotlin.m.f77947a;
        }

        public final void invoke(@Nullable Throwable th) {
            this.f74081a.cancel();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class f<T> implements io.odeeo.internal.q2.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CancellableContinuation f74082a;

        public f(CancellableContinuation cancellableContinuation) {
            this.f74082a = cancellableContinuation;
        }

        @Override // io.odeeo.internal.q2.d
        public void onFailure(@NotNull io.odeeo.internal.q2.b<T> call, @NotNull Throwable t10) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t10, "t");
            CancellableContinuation cancellableContinuation = this.f74082a;
            Result.a aVar = Result.f77513a;
            cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(t10)));
        }

        @Override // io.odeeo.internal.q2.d
        public void onResponse(@NotNull io.odeeo.internal.q2.b<T> call, @NotNull r<T> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            this.f74082a.resumeWith(Result.m8231constructorimpl(response));
        }
    }

    public static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ jc.c f74083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Exception f74084b;

        public g(jc.c cVar, Exception exc) {
            this.f74083a = cVar;
            this.f74084b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            jc.c cVarIntercepted = kotlin.coroutines.intrinsics.a.intercepted(this.f74083a);
            Exception exc = this.f74084b;
            Result.a aVar = Result.f77513a;
            cVarIntercepted.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(exc)));
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "retrofit2/KotlinExtensions", f = "KotlinExtensions.kt", i = {0}, l = {112, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, m = "suspendAndThrow", n = {"$receiver"}, s = {"L$0"})
    public static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f74085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f74087c;

        public h(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f74085a = obj;
            this.f74086b |= Integer.MIN_VALUE;
            return k.suspendAndThrow(null, this);
        }
    }

    @Nullable
    public static final <T> Object await(@NotNull io.odeeo.internal.q2.b<T> bVar, @NotNull jc.c<? super T> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.invokeOnCancellation(new a(bVar));
        bVar.enqueue(new c(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result;
    }

    @Nullable
    public static final <T> Object awaitNullable(@NotNull io.odeeo.internal.q2.b<T> bVar, @NotNull jc.c<? super T> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.invokeOnCancellation(new b(bVar));
        bVar.enqueue(new d(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result;
    }

    @Nullable
    public static final <T> Object awaitResponse(@NotNull io.odeeo.internal.q2.b<T> bVar, @NotNull jc.c<? super r<T>> cVar) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.invokeOnCancellation(new e(bVar));
        bVar.enqueue(new f(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object suspendAndThrow(@org.jetbrains.annotations.NotNull java.lang.Exception r4, @org.jetbrains.annotations.NotNull jc.c<?> r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof io.odeeo.internal.q2.k.h
            if (r0 == 0) goto L13
            r0 = r5
            io.odeeo.internal.q2.k$h r0 = (io.odeeo.internal.q2.k.h) r0
            int r1 = r0.f74086b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f74086b = r1
            goto L18
        L13:
            io.odeeo.internal.q2.k$h r0 = new io.odeeo.internal.q2.k$h
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f74085a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f74086b
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f74087c
            java.lang.Exception r4 = (java.lang.Exception) r4
            boolean r4 = r5 instanceof kotlin.Result.Failure
            if (r4 != 0) goto L2e
            goto L63
        L2e:
            kotlin.Result$Failure r5 = (kotlin.Result.Failure) r5
            java.lang.Throwable r4 = r5.exception
            throw r4
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            boolean r2 = r5 instanceof kotlin.Result.Failure
            if (r2 != 0) goto L66
            r0.f74087c = r4
            r0.f74086b = r3
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getDefault()
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            io.odeeo.internal.q2.k$g r3 = new io.odeeo.internal.q2.k$g
            r3.<init>(r0, r4)
            r5.mo8874dispatch(r2, r3)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            java.lang.Object r5 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L60
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L60:
            if (r4 != r1) goto L63
            return r1
        L63:
            kotlin.m r4 = kotlin.m.f77947a
            return r4
        L66:
            kotlin.Result$Failure r5 = (kotlin.Result.Failure) r5
            java.lang.Throwable r4 = r5.exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.q2.k.suspendAndThrow(java.lang.Exception, jc.c):java.lang.Object");
    }
}
