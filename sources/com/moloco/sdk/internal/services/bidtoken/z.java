package com.moloco.sdk.internal.services.bidtoken;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.tapjoy.TJAdUnitConstants;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@VisibleForTesting(otherwise = 2)
public final class z implements b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f49265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.s f49266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f49267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f49269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Mutex f49270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Job f49271h;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$bidToken$2", f = "ServerBidTokenService.kt", i = {}, l = {FacebookRequestErrorClassification.EC_INVALID_TOKEN, 215}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49272a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f49274c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MetricsRecorder metricsRecorder, jc.c<? super a> cVar) {
            super(1, cVar);
            this.f49274c = metricsRecorder;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c<? super k> cVar) {
            return ((a) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(jc.c<?> cVar) {
            return z.this.new a(this.f49274c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49272a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                z.this.b("[Thread: " + Thread.currentThread().getName() + "] Acquired lock, fetching status of current token");
                a0 a0Var = z.this.f49267d;
                this.f49272a = 1;
                obj = a0Var.a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            B b10 = (B) obj;
            z.this.a("[Thread: " + Thread.currentThread().getName() + "] bidToken status: " + b10);
            if (!b10.b()) {
                z.this.b("[Thread: " + Thread.currentThread().getName() + "] bidToken needs refresh, fetching new token");
                z zVar = z.this;
                MetricsRecorder metricsRecorder = this.f49274c;
                k kVarB = e.b();
                this.f49272a = 2;
                obj = zVar.a(metricsRecorder, kVarB, false, false, this);
                return obj == coroutine_suspended ? coroutine_suspended : obj;
            }
            MetricsRecorder metricsRecorder2 = this.f49274c;
            com.moloco.sdk.acm.c cVarWithTag = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47926w.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), "true").withTag("initial_fetch", TJAdUnitConstants.String.FALSE);
            B b11 = B.f49066b;
            metricsRecorder2.recordCountEvent(cVarWithTag.withTag("expiring", b10 != b11 ? TJAdUnitConstants.String.FALSE : "true"));
            k kVarA = z.this.f49267d.a();
            if (b10 == b11) {
                z.this.a("[Thread: " + Thread.currentThread().getName() + "] bidToken is expiring, returning cached, and refreshing async");
                z.this.a(this.f49274c);
            } else {
                z.this.a("[Thread: " + Thread.currentThread().getName() + "] bidToken doesn't need refresh, returning cached");
            }
            return kVarA;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl", f = "ServerBidTokenService.kt", i = {0, 0, 0, 0, 0, 0, 1, 1}, l = {129, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, m = "fetchServerBidToken$moloco_sdk_release", n = {"this", "metricsRecorder", "defaultTokenOnError", "bidTokenTimer", "asyncFetch", "wasExpiring", "this", "bidTokenFetchResult"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f49278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f49279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f49280f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f49281g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f49283i;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49281g = obj;
            this.f49283i |= Integer.MIN_VALUE;
            return z.this.a(null, null, false, false, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$fetchServerBidToken$bidTokenComponents$1", f = "ServerBidTokenService.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49284a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l0 f49286c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(l0 l0Var, jc.c<? super c> cVar) {
            super(1, cVar);
            this.f49286c = l0Var;
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(jc.c<? super kotlin.m> cVar) {
            return ((c) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(jc.c<?> cVar) {
            return z.this.new c(this.f49286c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49284a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a0 a0Var = z.this.f49267d;
                k kVar = (k) ((l0.b) this.f49286c).a();
                this.f49284a = 1;
                if (a0Var.a(kVar, this) == coroutine_suspended) {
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
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenServiceImpl$refreshTokenAsyncOnExpiry$1", f = "ServerBidTokenService.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49287a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f49289c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MetricsRecorder metricsRecorder, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f49289c = metricsRecorder;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return z.this.new d(this.f49289c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49287a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                z.this.b("[Thread: " + Thread.currentThread().getName() + "] Fetching token from server");
                z zVar = z.this;
                MetricsRecorder metricsRecorder = this.f49289c;
                k kVarB = e.b();
                this.f49287a = 1;
                if (zVar.a(metricsRecorder, kVarB, true, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            z.this.b("[Thread: " + Thread.currentThread().getName() + "] Finished fetching token from server");
            return kotlin.m.f77947a;
        }
    }

    public z(@NotNull h bidTokenApi, @NotNull kotlinx.coroutines.s scope, @NotNull a0 tokenCache) {
        Intrinsics.checkNotNullParameter(bidTokenApi, "bidTokenApi");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(tokenCache, "tokenCache");
        this.f49265b = bidTokenApi;
        this.f49266c = scope;
        this.f49267d = tokenCache;
        this.f49268e = "ServerBidTokenServiceImpl";
        this.f49269f = true;
        this.f49270g = MutexKt.Mutex$default(false, 1, null);
    }

    public final void b(String str) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f49268e, "[Thread: " + Thread.currentThread().getName() + "][sbt] " + str, null, false, 12, null);
    }

    @VisibleForTesting(otherwise = 2)
    public final void a(@NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        b("[Thread: " + Thread.currentThread().getName() + "] Refreshing token async");
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47928y.c());
        Job job = this.f49271h;
        metricsRecorder.recordCountEvent(cVar.withTag("async", String.valueOf(job != null ? job.isActive() : false)));
        Job job2 = this.f49271h;
        if (job2 != null && job2.isActive()) {
            b("[Thread: " + Thread.currentThread().getName() + "] Async refresh already in progress. Returning");
            return;
        }
        b("[Thread: " + Thread.currentThread().getName() + "] Scheduling to fetch token from server");
        this.f49271h = BuildersKt__Builders_commonKt.launch$default(this.f49266c, null, null, new d(metricsRecorder, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull com.moloco.sdk.acm.recorder.MetricsRecorder r20, @org.jetbrains.annotations.NotNull com.moloco.sdk.internal.services.bidtoken.k r21, boolean r22, boolean r23, @org.jetbrains.annotations.NotNull jc.c<? super com.moloco.sdk.internal.services.bidtoken.k> r24) {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.z.a(com.moloco.sdk.acm.recorder.MetricsRecorder, com.moloco.sdk.internal.services.bidtoken.k, boolean, boolean, jc.c):java.lang.Object");
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.b0
    @Nullable
    public Object a(@NotNull MetricsRecorder metricsRecorder, @NotNull jc.c<? super k> cVar) {
        b("[Thread: " + Thread.currentThread().getName() + "] Fetching bidToken(), acquiring lock");
        return com.moloco.sdk.internal.utils.a.a(this.f49270g, new a(metricsRecorder, null), cVar);
    }

    public final void a(String str) {
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.f49268e, "[Thread: " + Thread.currentThread().getName() + "] " + str, false, 4, null);
    }
}
