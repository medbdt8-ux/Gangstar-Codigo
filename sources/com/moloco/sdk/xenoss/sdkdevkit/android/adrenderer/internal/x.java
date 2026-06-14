package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.ortb.model.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class x implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f52648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.ortb.model.c f52649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0 f52650c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final oc.l f52651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f52652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f52653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.moloco.sdk.internal.l0 f52654h;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1", f = "MraidAdLoad.kt", i = {0}, l = {60, 80}, m = "invokeSuspend", n = {"decDeferred"}, s = {"L$0"})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f52655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f52657c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ m.a f52659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f52660f;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.x$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$decDeferred$1", f = "MraidAdLoad.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0730a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f52662b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C3851i f52663c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ x f52664d;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.x$a$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$decDeferred$1$1", f = "MraidAdLoad.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0731a extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public Object f52665a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f52666b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C3851i f52667c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ x f52668d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0731a(C3851i c3851i, x xVar, jc.c<? super C0731a> cVar) {
                    super(2, cVar);
                    this.f52667c = c3851i;
                    this.f52668d = xVar;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(s sVar, jc.c<? super C3851i> cVar) {
                    return ((C0731a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new C0731a(this.f52667c, this.f52668d, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C3851i c3851i;
                    d dVarG;
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.f52666b;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        C3851i c3851i2 = this.f52667c;
                        String strE = null;
                        if (c3851i2 == null) {
                            return null;
                        }
                        x xVar = this.f52668d;
                        try {
                            k0 k0Var = xVar.f52650c;
                            com.moloco.sdk.internal.ortb.model.c cVar = xVar.f52649b;
                            if (cVar != null && (dVarG = cVar.g()) != null) {
                                strE = dVarG.e();
                            }
                            this.f52665a = c3851i2;
                            this.f52666b = 1;
                            Object objA = k0Var.a(c3851i2, strE, this);
                            if (objA == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c3851i = c3851i2;
                            obj = objA;
                        } catch (Exception unused) {
                            return c3851i2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3851i = (C3851i) this.f52665a;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Exception unused2) {
                            return c3851i;
                        }
                    }
                    return (C3851i) obj;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0730a(long j10, C3851i c3851i, x xVar, jc.c<? super C0730a> cVar) {
                super(2, cVar);
                this.f52662b = j10;
                this.f52663c = c3851i;
                this.f52664d = xVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super C3851i> cVar) {
                return ((C0730a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new C0730a(this.f52662b, this.f52663c, this.f52664d, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f52661a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.f52662b;
                    C0731a c0731a = new C0731a(this.f52663c, this.f52664d, null);
                    this.f52661a = 1;
                    obj = TimeoutKt.m8814withTimeoutOrNullKLykuaI(j10, c0731a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                C3851i c3851i = (C3851i) obj;
                return c3851i == null ? this.f52663c : c3851i;
            }
        }

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$mraidLoadResultDeferred$1", f = "MraidAdLoad.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52669a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f52670b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ x f52671c;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.x$a$b$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.MraidAdLoad$load$1$mraidLoadResultDeferred$1$1", f = "MraidAdLoad.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0732a extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f52672a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ x f52673b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0732a(x xVar, jc.c<? super C0732a> cVar) {
                    super(2, cVar);
                    this.f52673b = xVar;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
                    return ((C0732a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new C0732a(this.f52673b, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.f52672a;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        oc.l lVar = this.f52673b.f52651e;
                        this.f52672a = 1;
                        obj = lVar.invoke(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j10, x xVar, jc.c<? super b> cVar) {
                super(2, cVar);
                this.f52670b = j10;
                this.f52671c = xVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
                return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new b(this.f52670b, this.f52671c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f52669a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.f52670b;
                    C0732a c0732a = new C0732a(this.f52671c, null);
                    this.f52669a = 1;
                    obj = TimeoutKt.m8814withTimeoutOrNullKLykuaI(j10, c0732a, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m.a aVar, long j10, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f52659e = aVar;
            this.f52660f = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            a aVar = x.this.new a(this.f52659e, this.f52660f, cVar);
            aVar.f52657c = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0122  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 296
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.x.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public x(@NotNull s scope, @Nullable com.moloco.sdk.internal.ortb.model.c cVar, @NotNull k0 decLoader, @NotNull oc.l loadAndReadyMraid) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(decLoader, "decLoader");
        Intrinsics.checkNotNullParameter(loadAndReadyMraid, "loadAndReadyMraid");
        this.f52648a = scope;
        this.f52649b = cVar;
        this.f52650c = decLoader;
        this.f52651e = loadAndReadyMraid;
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.f52652f = mVarMutableStateFlow;
        this.f52653g = mVarMutableStateFlow;
        this.f52654h = new l0.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.f49982g);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    @NotNull
    public kotlinx.coroutines.flow.u isLoaded() {
        return this.f52653g;
    }

    @NotNull
    public final com.moloco.sdk.internal.l0 a() {
        return this.f52654h;
    }

    public final void a(@NotNull com.moloco.sdk.internal.l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "<set-?>");
        this.f52654h = l0Var;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    public void a(long j10, @Nullable m.a aVar) {
        BuildersKt__Builders_commonKt.launch$default(this.f52648a, null, null, new a(aVar, j10, null), 3, null);
    }
}
