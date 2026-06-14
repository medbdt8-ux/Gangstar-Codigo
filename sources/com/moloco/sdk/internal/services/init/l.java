package com.moloco.sdk.internal.services.init;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.publisher.MediationInfo;
import io.bidmachine.protobuf.ErrorReason;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.init.d f49408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f49409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f49410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Init.SDKInitResponse f49411d;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", i = {0, 0, 0, 0, 1}, l = {MBSupportMuteAdType.REWARD_VIDEO, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE}, m = "fetchInitResponse", n = {"this", "appKey", "mediationInfo", "metricsRecorder", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f49415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f49416e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f49418g;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49416e = obj;
            this.f49418g |= Integer.MIN_VALUE;
            return l.this.a(null, null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitServiceImpl$fetchInitResponse$3", f = "InitService.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49419a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f49421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediationInfo f49422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f49423e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, MediationInfo mediationInfo, MetricsRecorder metricsRecorder, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f49421c = str;
            this.f49422d = mediationInfo;
            this.f49423e = metricsRecorder;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return l.this.new b(this.f49421c, this.f49422d, this.f49423e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49419a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitService", "Async fetching init response", null, false, 12, null);
                l lVar = l.this;
                String str = this.f49421c;
                MediationInfo mediationInfo = this.f49422d;
                MetricsRecorder metricsRecorder = this.f49423e;
                this.f49419a = 1;
                if (lVar.a(str, mediationInfo, metricsRecorder, true, (jc.c<? super l0>) this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 4, 4, 4, 4, 4, 4}, l = {135, 144, 146, 183, 196}, m = "fetchServerInitResponse$moloco_sdk_release", n = {"this", "appKey", "mediationInfo", "metricsRecorder", "result", "asyncFetch", "attempt", "metricsRecorder", "it", "cacheKey", "$this$fetchServerInitResponse_u24lambda_u244_u24lambda_u242_u24lambda_u241", "asyncFetch", "attempt", "metricsRecorder", "it", "asyncFetch", "attempt", "result", "this", "appKey", "mediationInfo", "metricsRecorder", "result", "asyncFetch"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f49427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f49428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Object f49429f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f49430g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f49431h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f49432i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f49433j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public /* synthetic */ Object f49434k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f49436m;

        public c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49434k = obj;
            this.f49436m |= Integer.MIN_VALUE;
            return l.this.a((String) null, (MediationInfo) null, (MetricsRecorder) null, false, (jc.c<? super l0>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitServiceImpl", f = "InitService.kt", i = {0, 0}, l = {TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER}, m = "performInit", n = {"metricsRecorder", "performInitEvent"}, s = {"L$0", "L$1"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f49439c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f49441e;

        public d(jc.c<? super d> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49439c = obj;
            this.f49441e |= Integer.MIN_VALUE;
            return l.this.a(null, null, this);
        }
    }

    public l(@NotNull com.moloco.sdk.internal.services.init.d initApi, @NotNull g initCache, @NotNull s scope) {
        Intrinsics.checkNotNullParameter(initApi, "initApi");
        Intrinsics.checkNotNullParameter(initCache, "initCache");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f49408a = initApi;
        this.f49409b = initCache;
        this.f49410c = scope;
    }

    @Override // com.moloco.sdk.internal.services.init.j
    @Nullable
    public Init.SDKInitResponse a() {
        return this.f49411d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.init.j
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull com.moloco.sdk.publisher.MediationInfo r7, @org.jetbrains.annotations.NotNull jc.c<? super com.moloco.sdk.internal.l0> r8) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.l.a(java.lang.String, com.moloco.sdk.publisher.MediationInfo, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r24, com.moloco.sdk.publisher.MediationInfo r25, com.moloco.sdk.acm.recorder.MetricsRecorder r26, jc.c<? super com.moloco.sdk.internal.services.init.c> r27) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.l.a(java.lang.String, com.moloco.sdk.publisher.MediationInfo, com.moloco.sdk.acm.recorder.MetricsRecorder, jc.c):java.lang.Object");
    }

    @Override // com.moloco.sdk.internal.services.init.j
    @VisibleForTesting(otherwise = 5)
    @Nullable
    public Object a(@NotNull jc.c<? super kotlin.m> cVar) {
        this.f49411d = null;
        Object objA = this.f49409b.a(cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : kotlin.m.f77947a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0368  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0349 -> B:78:0x0350). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull com.moloco.sdk.publisher.MediationInfo r32, @org.jetbrains.annotations.NotNull com.moloco.sdk.acm.recorder.MetricsRecorder r33, boolean r34, @org.jetbrains.annotations.NotNull jc.c<? super com.moloco.sdk.internal.l0> r35) {
        /*
            Method dump skipped, instruction units count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.l.a(java.lang.String, com.moloco.sdk.publisher.MediationInfo, com.moloco.sdk.acm.recorder.MetricsRecorder, boolean, jc.c):java.lang.Object");
    }
}
