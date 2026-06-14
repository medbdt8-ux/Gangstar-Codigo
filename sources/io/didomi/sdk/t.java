package io.didomi.sdk;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class t<Param, Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f67712a;

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.core.base.BaseUseCase", f = "BaseUseCase.kt", i = {}, l = {22}, m = "invoke", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f67713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t<Param, Type> f67714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f67715c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(t<? super Param, Type> tVar, jc.c<? super a> cVar) {
            super(cVar);
            this.f67714b = tVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f67713a = obj;
            this.f67715c |= Integer.MIN_VALUE;
            return this.f67714b.b(null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.core.base.BaseUseCase$invoke$2", f = "BaseUseCase.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t<Param, Type> f67717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Param f67718c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(t<? super Param, Type> tVar, Param param, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f67717b = tVar;
            this.f67718c = param;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super e0<? extends Type>> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new b(this.f67717b, this.f67718c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f67716a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            t<Param, Type> tVar = this.f67717b;
            Param param = this.f67718c;
            this.f67716a = 1;
            Object objA = tVar.a(param, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }
    }

    public t(@NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f67712a = coroutineDispatcher;
    }

    @Nullable
    protected abstract Object a(Param param, @NotNull jc.c<? super e0<? extends Type>> cVar) throws RuntimeException;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Param r6, @org.jetbrains.annotations.NotNull jc.c<? super io.didomi.sdk.e0<? extends Type>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.didomi.sdk.t.a
            if (r0 == 0) goto L13
            r0 = r7
            io.didomi.sdk.t$a r0 = (io.didomi.sdk.t.a) r0
            int r1 = r0.f67715c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67715c = r1
            goto L18
        L13:
            io.didomi.sdk.t$a r0 = new io.didomi.sdk.t$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f67713a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f67715c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L29
            goto L47
        L29:
            r6 = move-exception
            goto L4a
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = r5.f67712a     // Catch: java.lang.Exception -> L29
            io.didomi.sdk.t$b r2 = new io.didomi.sdk.t$b     // Catch: java.lang.Exception -> L29
            r4 = 0
            r2.<init>(r5, r6, r4)     // Catch: java.lang.Exception -> L29
            r0.f67715c = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)     // Catch: java.lang.Exception -> L29
            if (r7 != r1) goto L47
            return r1
        L47:
            io.didomi.sdk.e0 r7 = (io.didomi.sdk.e0) r7     // Catch: java.lang.Exception -> L29
            return r7
        L4a:
            io.didomi.sdk.e0$a r7 = io.didomi.sdk.e0.f65594c
            io.didomi.sdk.e0 r6 = r7.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.t.b(java.lang.Object, jc.c):java.lang.Object");
    }
}
