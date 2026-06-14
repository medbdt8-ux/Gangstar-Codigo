package com.moloco.sdk.internal.services.bidtoken;

import android.util.Base64;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.BidToken;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.l f49224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f49225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.encryption.a f49226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.bidtoken.providers.l f49227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f49229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f49230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f49231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Mutex f49232j;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.ClientBidTokenServiceImpl", f = "ClientBidTokenService.kt", i = {0, 0, 0, 0, 0}, l = {191}, m = "bidToken-BWLJW6A", n = {"this", "metricsRecorder", "publicKey", "bidTokenConfig", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f49236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f49237e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f49238f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f49240h;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49238f = obj;
            this.f49240h |= Integer.MIN_VALUE;
            Object objA = r.this.a(null, null, null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    public r(@NotNull com.moloco.sdk.internal.services.l timeProviderService, @NotNull s clientBidTokenBuilder, @NotNull com.moloco.sdk.internal.services.encryption.a encryptionService, @NotNull com.moloco.sdk.internal.services.bidtoken.providers.l signalProvider) {
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        Intrinsics.checkNotNullParameter(clientBidTokenBuilder, "clientBidTokenBuilder");
        Intrinsics.checkNotNullParameter(encryptionService, "encryptionService");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.f49224b = timeProviderService;
        this.f49225c = clientBidTokenBuilder;
        this.f49226d = encryptionService;
        this.f49227e = signalProvider;
        this.f49228f = "ClientBidTokenServiceImpl";
        this.f49229g = "";
        this.f49230h = "";
        this.f49231i = e.a();
        this.f49232j = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.bidtoken.u
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.moloco.sdk.acm.recorder.MetricsRecorder r12, @org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull com.moloco.sdk.internal.services.bidtoken.f r14, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<java.lang.String>> r15) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.r.a(com.moloco.sdk.acm.recorder.MetricsRecorder, java.lang.String, com.moloco.sdk.internal.services.bidtoken.f, jc.c):java.lang.Object");
    }

    public final boolean a(f fVar) {
        f fVar2 = this.f49231i;
        this.f49231i = fVar;
        boolean zAreEqual = Intrinsics.areEqual(fVar2, fVar);
        boolean z10 = !zAreEqual;
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.f49228f, !zAreEqual ? "config updated" : "config didn't change", false, 4, null);
        return z10;
    }

    public final boolean a(String str, f fVar) {
        if (!Intrinsics.areEqual(this.f49229g, str)) {
            MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.f49228f, "rp changed, needs refresh", false, 4, null);
            return true;
        }
        if (a(fVar)) {
            MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.f49228f, "config changed, needs refresh", false, 4, null);
            return true;
        }
        if (this.f49230h.length() == 0) {
            MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.f49228f, "cached bidToken is empty, needs refresh", false, 4, null);
            return true;
        }
        if (this.f49227e.b()) {
            MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.f49228f, "signal provider updated, needs refresh", false, 4, null);
            return true;
        }
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, this.f49228f, "Bid token doesn't need refresh", false, 4, null);
        return false;
    }

    public final String a(String str, MetricsRecorder metricsRecorder) {
        Exception exc;
        String str2;
        if (str.length() == 0) {
            metricsRecorder.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47929z.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), "empty_public_key"));
            return "";
        }
        com.moloco.sdk.acm.g gVarStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47956p.c());
        try {
            long jA = this.f49224b.a();
            str2 = "rsa";
            try {
                byte[] bArrA = this.f49226d.a(str);
                String str3 = "update_signal_state";
                try {
                    this.f49227e.a();
                    str3 = "provide_signal";
                    BidToken.ClientBidTokenComponents clientBidTokenComponentsA = this.f49225c.a((com.moloco.sdk.internal.services.bidtoken.providers.k) this.f49227e.d(), this.f49231i);
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.debugBuildLog$default(molocoLogger, this.f49228f, "BidToken Component: " + clientBidTokenComponentsA, false, 4, null);
                    byte[] bArrEncode = Base64.encode(clientBidTokenComponentsA.toByteArray(), 0);
                    try {
                        com.moloco.sdk.internal.services.encryption.a aVar = this.f49226d;
                        Intrinsics.checkNotNull(bArrEncode);
                        byte[] bArrEncode2 = Base64.encode(aVar.a(bArrEncode), 0);
                        s sVar = this.f49225c;
                        Intrinsics.checkNotNull(bArrEncode2);
                        String strEncodeToString = Base64.encodeToString(sVar.a(bArrEncode2, bArrA), 0);
                        com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                        metricsRecorder.recordTimerEvent(gVarStartTimerEvent.withTag(dVar.c(), "success"));
                        metricsRecorder.recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47929z.c()).withTag(dVar.c(), "success"));
                        MolocoLogger.info$default(molocoLogger, this.f49228f, "Client bid token build time: " + (this.f49224b.a() - jA) + " ms", null, false, 12, null);
                        return "v2:" + strEncodeToString;
                    } catch (Exception e10) {
                        exc = e10;
                        str2 = "aes";
                        String simpleName = exc.getClass().getSimpleName();
                        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                        MolocoLogger.warn$default(molocoLogger2, this.f49228f, "Client bid token build failed: " + simpleName, exc, false, 8, null);
                        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47929z.c());
                        com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                        com.moloco.sdk.acm.c cVarWithTag = cVar.withTag(dVar2.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                        com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
                        com.moloco.sdk.acm.c cVarWithTag2 = cVarWithTag.withTag(dVar3.c(), simpleName);
                        if (str2.length() > 0) {
                            cVarWithTag2.withTag(com.moloco.sdk.internal.client_metrics_data.d.f47939h.c(), str2);
                        }
                        MolocoLogger.debugBuildLog$default(molocoLogger2, this.f49228f, "Recording metric failure: " + cVarWithTag2.getName() + ", tags: " + kotlin.collections.b0.joinToString$default(cVarWithTag2.getEventTags(), ",", null, null, 0, null, null, 62, null), false, 4, null);
                        metricsRecorder.recordCountEvent(cVarWithTag2);
                        metricsRecorder.recordTimerEvent(gVarStartTimerEvent.withTag(dVar2.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(dVar3.c(), simpleName));
                        return "";
                    }
                } catch (Exception e11) {
                    exc = e11;
                    str2 = str3;
                }
            } catch (Exception e12) {
                exc = e12;
            }
        } catch (Exception e13) {
            exc = e13;
            str2 = "";
        }
    }
}
