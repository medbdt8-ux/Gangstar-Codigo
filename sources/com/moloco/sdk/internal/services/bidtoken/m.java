package com.moloco.sdk.internal.services.bidtoken;

import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f49125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f49126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Mutex f49128d;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenServiceImpl", f = "BidTokenService.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 53, 60}, m = "bidToken", n = {"this", "metricsRecorder", "$this$withLock_u24default$iv", "this", "metricsRecorder", "$this$withLock_u24default$iv", "bidTokenTimer", "this", "metricsRecorder", "$this$withLock_u24default$iv", "bidTokenTimer", "serverBidToken"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f49132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f49133e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f49134f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f49136h;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49134f = obj;
            this.f49136h |= Integer.MIN_VALUE;
            return m.this.a(null, this);
        }
    }

    public m(@NotNull b0 serverBidTokenService, @NotNull u clientBidTokenService) {
        Intrinsics.checkNotNullParameter(serverBidTokenService, "serverBidTokenService");
        Intrinsics.checkNotNullParameter(clientBidTokenService, "clientBidTokenService");
        this.f49125a = serverBidTokenService;
        this.f49126b = clientBidTokenService;
        this.f49127c = "BidTokenServiceImpl";
        this.f49128d = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:21:0x006c, B:34:0x00c4, B:36:0x00d0), top: B:59:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100 A[Catch: all -> 0x0051, TryCatch #1 {all -> 0x0051, blocks: (B:14:0x0046, B:40:0x00f1, B:43:0x00f8, B:45:0x0100, B:51:0x012d, B:46:0x0112), top: B:61:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0112 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:14:0x0046, B:40:0x00f1, B:43:0x00f8, B:45:0x0100, B:51:0x012d, B:46:0x0112), top: B:61:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.moloco.sdk.internal.services.bidtoken.p
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.moloco.sdk.acm.recorder.MetricsRecorder r19, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.String> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.m.a(com.moloco.sdk.acm.recorder.MetricsRecorder, jc.c):java.lang.Object");
    }

    public final void a(com.moloco.sdk.acm.g gVar, MetricsRecorder metricsRecorder, String str) {
        if (str != null) {
            com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47922s.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
            com.moloco.sdk.acm.c cVarWithTag = cVar.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
            metricsRecorder.recordCountEvent(cVarWithTag.withTag(dVar2.c(), str));
            metricsRecorder.recordTimerEvent(gVar.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar2.c(), str));
            return;
        }
        com.moloco.sdk.acm.c cVar2 = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47922s.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
        metricsRecorder.recordCountEvent(cVar2.withTag(dVar3.c(), "success"));
        metricsRecorder.recordTimerEvent(gVar.withTag(dVar3.c(), "success"));
    }
}
