package io.odeeo.internal.h1;

import android.content.Context;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.predictor.Predictor;
import io.odeeo.internal.x1.n;
import io.odeeo.sdk.AdUnit;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final C0970a f72373k = new C0970a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.x1.h f72374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f72375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final s f72376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.e2.a f72377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h2.a f72378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.y1.a f72379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Context f72380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.i1.a f72381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public io.odeeo.internal.i1.b f72382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.odeeo.internal.n2.a<n> f72383j;

    /* JADX INFO: renamed from: io.odeeo.internal.h1.a$a, reason: collision with other inner class name */
    public static final class C0970a {
        public C0970a() {
        }

        public /* synthetic */ C0970a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f72384a;

        static {
            int[] iArr = new int[AdUnit.RewardType.values().length];
            iArr[AdUnit.RewardType.EndLevel.ordinal()] = 1;
            iArr[AdUnit.RewardType.InLevel.ordinal()] = 2;
            f72384a = iArr;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.config.ConfigManager", f = "ConfigManager.kt", i = {0, 0, 1, 1}, l = {60, TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER}, m = "fetchAppConfig", n = {"this", "retryManager", "this", "retryManager"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f72386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f72387c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72389e;

        public c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72387c = obj;
            this.f72389e |= Integer.MIN_VALUE;
            return a.this.fetchAppConfig(null, this);
        }
    }

    public static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: io.odeeo.internal.h1.a$d$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.config.ConfigManager$fetchAppConfig$2$1", f = "ConfigManager.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0971a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f72391a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a f72392b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0971a(a aVar, jc.c<? super C0971a> cVar) {
                super(2, cVar);
                this.f72392b = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                return new C0971a(this.f72392b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f72391a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = this.f72392b;
                    n nVar = aVar.getRetryManagerProvider().get();
                    Intrinsics.checkNotNullExpressionValue(nVar, "retryManagerProvider.get()");
                    this.f72391a = 1;
                    if (aVar.fetchAppConfig(nVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return m.f77947a;
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
                return ((C0971a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }
        }

        public d() {
            super(0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8188invoke();
            return m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8188invoke() {
            BuildersKt__Builders_commonKt.launch$default(a.this.f72376c, null, null, new C0971a(a.this, null), 3, null);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.config.ConfigManager", f = "ConfigManager.kt", i = {0, 0, 1, 1, 2, 2}, l = {Predictor.GetBidMachineWinRateRequest.BID_PRICE_FIELD_NUMBER, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 128}, m = "fetchWithDelay", n = {"this", "retryManager", "this", "retryManager", "this", "retryManager"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f72394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f72395c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72397e;

        public e(jc.c<? super e> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72395c = obj;
            this.f72397e |= Integer.MIN_VALUE;
            return a.this.a(0L, null, this);
        }
    }

    public static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: io.odeeo.internal.h1.a$f$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.config.ConfigManager$fetchWithDelay$2$1", f = "ConfigManager.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0972a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f72399a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a f72400b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0972a(a aVar, jc.c<? super C0972a> cVar) {
                super(2, cVar);
                this.f72400b = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                return new C0972a(this.f72400b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f72399a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = this.f72400b;
                    this.f72399a = 1;
                    if (a.fetchGlobalConfig$default(aVar, 0, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return m.f77947a;
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
                return ((C0972a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }
        }

        public f() {
            super(0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8189invoke();
            return m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8189invoke() {
            BuildersKt__Builders_commonKt.launch$default(a.this.f72376c, null, null, new C0972a(a.this, null), 3, null);
        }
    }

    public a(@NotNull io.odeeo.internal.x1.h networkManager, @NotNull io.odeeo.internal.j2.a personalInfo, @NotNull s configManagerScope, @NotNull io.odeeo.internal.e2.a fetchAppConfigUseCase, @NotNull io.odeeo.internal.h2.a fetchGlobalConfigUseCase, @NotNull io.odeeo.internal.y1.a availabilityCallback, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        Intrinsics.checkNotNullParameter(configManagerScope, "configManagerScope");
        Intrinsics.checkNotNullParameter(fetchAppConfigUseCase, "fetchAppConfigUseCase");
        Intrinsics.checkNotNullParameter(fetchGlobalConfigUseCase, "fetchGlobalConfigUseCase");
        Intrinsics.checkNotNullParameter(availabilityCallback, "availabilityCallback");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f72374a = networkManager;
        this.f72375b = personalInfo;
        this.f72376c = configManagerScope;
        this.f72377d = fetchAppConfigUseCase;
        this.f72378e = fetchGlobalConfigUseCase;
        this.f72379f = availabilityCallback;
        this.f72380g = context;
        this.f72381h = new io.odeeo.internal.i1.a(false, 0, false, false, false, 31, null);
        this.f72382i = new io.odeeo.internal.i1.b(0, 0, 0, 0, 0, 0, null, null, 0, 0, null, null, null, null, null, null, 0, 0, 262143, null);
    }

    public static /* synthetic */ Object fetchAppConfig$default(a aVar, n nVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n nVar2 = aVar.getRetryManagerProvider().get();
            Intrinsics.checkNotNullExpressionValue(nVar2, "fun fetchAppConfig(retry…     } while (true)\n    }");
            nVar = nVar2;
        }
        return aVar.fetchAppConfig(nVar, cVar);
    }

    public static /* synthetic */ Object fetchGlobalConfig$default(a aVar, int i10, jc.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return aVar.fetchGlobalConfig(i10, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0102 -> B:47:0x0120). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0119 -> B:45:0x011c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r12, io.odeeo.internal.x1.n r14, jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.i1.b, ? extends java.lang.Throwable>> r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.h1.a.a(long, io.odeeo.internal.x1.n, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00bc -> B:36:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00d3 -> B:34:0x00d6). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchAppConfig(@org.jetbrains.annotations.NotNull io.odeeo.internal.x1.n r13, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.i1.a, ? extends java.lang.Throwable>> r14) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.h1.a.fetchAppConfig(io.odeeo.internal.x1.n, jc.c):java.lang.Object");
    }

    @Nullable
    public final Object fetchGlobalConfig(int i10, @NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.i1.b, ? extends Throwable>> cVar) {
        return a(this, i10, null, cVar, 2, null);
    }

    @NotNull
    public final io.odeeo.internal.i1.a getAppConfig() {
        return this.f72381h;
    }

    @NotNull
    public final io.odeeo.internal.i1.b getGlobalConfig() {
        return this.f72382i;
    }

    @NotNull
    public final io.odeeo.internal.n2.a<n> getRetryManagerProvider() {
        io.odeeo.internal.n2.a<n> aVar = this.f72383j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retryManagerProvider");
        return null;
    }

    public final int getRewardLevelTimeMS(@NotNull AdUnit.RewardType rewardType) {
        Intrinsics.checkNotNullParameter(rewardType, "rewardType");
        int i10 = b.f72384a[rewardType.ordinal()];
        return i10 != 1 ? i10 != 2 ? this.f72382i.getRewardInLevelTimeMs() : this.f72382i.getRewardInLevelTimeMs() : this.f72382i.getRewardEndLevelTimeMs();
    }

    public final void setAppConfig(@NotNull io.odeeo.internal.i1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f72381h = aVar;
    }

    public final void setGlobalConfig(@NotNull io.odeeo.internal.i1.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.f72382i = bVar;
    }

    public final void setRetryManagerProvider(@NotNull io.odeeo.internal.n2.a<n> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f72383j = aVar;
    }

    public static /* synthetic */ Object a(a aVar, long j10, n nVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            n nVar2 = aVar.getRetryManagerProvider().get();
            Intrinsics.checkNotNullExpressionValue(nVar2, "fun fetchWithDelay(\n    …     } while (true)\n    }");
            nVar = nVar2;
        }
        return aVar.a(j10, nVar, cVar);
    }

    public final void a(io.odeeo.internal.i1.b bVar) {
        this.f72375b.setCountry$odeeoSdk_release(bVar.getCountry());
        this.f72382i = bVar;
    }
}
