package com.moloco.sdk.internal.publisher;

import androidx.annotation.VisibleForTesting;
import androidx.compose.material.MenuKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.service_locator.a;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f48940f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48941g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final MolocoInitStatus f48942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final MolocoInitStatus f48943i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.l f48944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f48945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f48946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Init.SDKInitResponse f48947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f48948e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final MolocoInitStatus a() {
            return v.f48942h;
        }

        @NotNull
        public final MolocoInitStatus b() {
            return v.f48943i;
        }

        public a() {
        }

        @NotNull
        public final MolocoInitStatus a(@NotNull String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new MolocoInitStatus(Initialization.FAILURE, errorMessage);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {}, l = {85}, m = "awaitAdFactory", n = {}, s = {})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f48949a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48951c;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48949a = obj;
            this.f48951c |= Integer.MIN_VALUE;
            return v.this.a(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.InitializationHandler$awaitAdFactory$adFactory$1", f = "InitializationHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48953b;

        public c(jc.c<? super c> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.internal.g gVar, jc.c<? super Boolean> cVar) {
            return ((c) create(gVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            c cVar2 = new c(cVar);
            cVar2.f48953b = obj;
            return cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48952a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((com.moloco.sdk.internal.g) this.f48953b) != null);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {150, 153, 183, 184, 192}, m = "handleInitializationResult", n = {"result", "trackingApi", "metricsRecorder", "initTimerEvent", "latency", "result", "metricsRecorder", "initTimerEvent", "this", "trackingApi", "metricsRecorder", "initTimerEvent", "$this$handleInitializationResult_u24lambda_u240", "latency", "this", "metricsRecorder", "initTimerEvent", "$this$handleInitializationResult_u24lambda_u240"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f48957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f48958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f48959f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f48960g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f48962i;

        public d(jc.c<? super d> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48960g = obj;
            this.f48962i |= Integer.MIN_VALUE;
            return v.this.a((com.moloco.sdk.internal.l0) null, 0L, (com.moloco.sdk.internal.services.init.k) null, (MetricsRecorder) null, (com.moloco.sdk.acm.g) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", i = {0, 0, 0, 1}, l = {112, 116, MenuKt.InTransitionDuration}, m = MobileAdsBridgeBase.initializeMethodName, n = {"this", "metricsRecorder", "clientFailureType", "clientFailureType"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f48966d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f48968f;

        public e(jc.c<? super e> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48966d = obj;
            this.f48968f |= Integer.MIN_VALUE;
            return v.this.a(null, null, null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.InitializationHandler$startInitialization$2", f = "InitializationHandler.kt", i = {0, 0, 1}, l = {134, 138}, m = "invokeSuspend", n = {"acmInitTimer", "startTime", "result"}, s = {"L$0", "J$0", "L$0"})
    public static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f48970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f48972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ v f48973e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f48974f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MediationInfo f48975g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.services.init.k f48976h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MetricsRecorder metricsRecorder, v vVar, String str, MediationInfo mediationInfo, com.moloco.sdk.internal.services.init.k kVar, jc.c<? super f> cVar) {
            super(2, cVar);
            this.f48972d = metricsRecorder;
            this.f48973e = vVar;
            this.f48974f = str;
            this.f48975g = mediationInfo;
            this.f48976h = kVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((f) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new f(this.f48972d, this.f48973e, this.f48974f, this.f48975g, this.f48976h, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.acm.g gVar;
            long j10;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48971c;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "startInitialization switch to Dispatchers.IO", null, false, 12, null);
                com.moloco.sdk.acm.g gVarStartTimerEvent = this.f48972d.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47943b.c());
                long jA = this.f48973e.f().a();
                com.moloco.sdk.internal.services.init.j jVarB = a.f.f49601a.b();
                String str = this.f48974f;
                MediationInfo mediationInfo = this.f48975g;
                this.f48969a = gVarStartTimerEvent;
                this.f48970b = jA;
                this.f48971c = 1;
                obj = jVarB.a(str, mediationInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gVar = gVarStartTimerEvent;
                j10 = jA;
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.moloco.sdk.internal.l0 l0Var = (com.moloco.sdk.internal.l0) this.f48969a;
                    ResultKt.throwOnFailure(obj);
                    return l0Var;
                }
                j10 = this.f48970b;
                com.moloco.sdk.acm.g gVar2 = (com.moloco.sdk.acm.g) this.f48969a;
                ResultKt.throwOnFailure(obj);
                gVar = gVar2;
            }
            com.moloco.sdk.internal.l0 l0Var2 = (com.moloco.sdk.internal.l0) obj;
            long jA2 = this.f48973e.f().a() - j10;
            v vVar = this.f48973e;
            com.moloco.sdk.internal.services.init.k kVar = this.f48976h;
            MetricsRecorder metricsRecorder = this.f48972d;
            this.f48969a = l0Var2;
            this.f48971c = 2;
            return vVar.a(l0Var2, jA2, kVar, metricsRecorder, gVar, this) == coroutine_suspended ? coroutine_suspended : l0Var2;
        }
    }

    static {
        Initialization initialization = Initialization.SUCCESS;
        f48942h = new MolocoInitStatus(initialization, "Already Initialized");
        f48943i = new MolocoInitStatus(initialization, "Initialized");
    }

    public v(@NotNull com.moloco.sdk.internal.services.l timeProviderService) {
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        this.f48944a = timeProviderService;
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.f48945b = mVarMutableStateFlow;
        this.f48946c = FlowKt.asStateFlow(mVarMutableStateFlow);
        this.f48948e = StateFlowKt.MutableStateFlow(null);
    }

    public final boolean c() {
        return g();
    }

    @NotNull
    public final kotlinx.coroutines.flow.u d() {
        return this.f48946c;
    }

    @Nullable
    public final Init.SDKInitResponse e() {
        return this.f48947d;
    }

    @NotNull
    public final com.moloco.sdk.internal.services.l f() {
        return this.f48944a;
    }

    public final boolean g() {
        try {
            a.i.f49618a.c();
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public final Object b(String str, MediationInfo mediationInfo, com.moloco.sdk.internal.services.init.k kVar, MetricsRecorder metricsRecorder, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new f(metricsRecorder, this, str, mediationInfo, kVar, null), cVar);
    }

    @VisibleForTesting(otherwise = 5)
    @Nullable
    public final Object b(@NotNull jc.c<? super kotlin.m> cVar) {
        this.f48947d = null;
        this.f48948e.setValue(null);
        this.f48945b.setValue(null);
        Object objA = a.f.f49601a.b().a(cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : kotlin.m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull jc.c<? super com.moloco.sdk.internal.g> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.moloco.sdk.internal.publisher.v.b
            if (r0 == 0) goto L13
            r0 = r12
            com.moloco.sdk.internal.publisher.v$b r0 = (com.moloco.sdk.internal.publisher.v.b) r0
            int r1 = r0.f48951c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48951c = r1
            goto L18
        L13:
            com.moloco.sdk.internal.publisher.v$b r0 = new com.moloco.sdk.internal.publisher.v$b
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f48949a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f48951c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r12)
            goto L53
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L31:
            kotlin.ResultKt.throwOnFailure(r12)
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r9 = 12
            r10 = 0
            java.lang.String r5 = "InitializationHandler"
            java.lang.String r6 = "Moloco SDK awaiting init to receive AdFactory"
            r7 = 0
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r4, r5, r6, r7, r8, r9, r10)
            kotlinx.coroutines.flow.m r12 = r11.f48948e
            com.moloco.sdk.internal.publisher.v$c r2 = new com.moloco.sdk.internal.publisher.v$c
            r4 = 0
            r2.<init>(r4)
            r0.f48951c = r3
            java.lang.Object r12 = kotlinx.coroutines.flow.FlowKt.first(r12, r2, r0)
            if (r12 != r1) goto L53
            return r1
        L53:
            java.lang.String r0 = "null cannot be cast to non-null type com.moloco.sdk.internal.AdFactory"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r0)
            com.moloco.sdk.internal.g r12 = (com.moloco.sdk.internal.g) r12
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r5 = 12
            r6 = 0
            java.lang.String r1 = "InitializationHandler"
            java.lang.String r2 = "Moloco SDK init completed, AdFactory received"
            r3 = 0
            r4 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r0, r1, r2, r3, r4, r5, r6)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.v.a(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull com.moloco.sdk.publisher.MediationInfo r18, @org.jetbrains.annotations.NotNull com.moloco.sdk.internal.services.init.k r19, @org.jetbrains.annotations.NotNull com.moloco.sdk.acm.recorder.MetricsRecorder r20, @org.jetbrains.annotations.NotNull jc.c<? super com.moloco.sdk.internal.l0> r21) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.v.a(java.lang.String, com.moloco.sdk.publisher.MediationInfo, com.moloco.sdk.internal.services.init.k, com.moloco.sdk.acm.recorder.MetricsRecorder, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0254 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.moloco.sdk.internal.l0 r24, long r25, com.moloco.sdk.internal.services.init.k r27, com.moloco.sdk.acm.recorder.MetricsRecorder r28, com.moloco.sdk.acm.g r29, jc.c<? super kotlin.m> r30) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.v.a(com.moloco.sdk.internal.l0, long, com.moloco.sdk.internal.services.init.k, com.moloco.sdk.acm.recorder.MetricsRecorder, com.moloco.sdk.acm.g, jc.c):java.lang.Object");
    }
}
