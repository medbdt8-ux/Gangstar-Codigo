package com.moloco.sdk.internal.services.bidtoken;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f49107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.publisher.v f49108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.l f49109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49110d;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenHandlerImpl", f = "BidTokenHandler.kt", i = {0, 0, 0, 0}, l = {60}, m = "handleBidTokenRequest", n = {"this", "metricsRecorder", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "bidTokenLoadStart"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f49114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f49115e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f49117g;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49115e = obj;
            this.f49117g |= Integer.MIN_VALUE;
            return i.this.a(null, null, null, this);
        }
    }

    public i(@NotNull p bidTokenService, @NotNull com.moloco.sdk.internal.publisher.v initializationHandler, @NotNull com.moloco.sdk.internal.services.l timeProviderService) {
        Intrinsics.checkNotNullParameter(bidTokenService, "bidTokenService");
        Intrinsics.checkNotNullParameter(initializationHandler, "initializationHandler");
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        this.f49107a = bidTokenService;
        this.f49108b = initializationHandler;
        this.f49109c = timeProviderService;
        this.f49110d = "BidTokenHandlerImpl";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // com.moloco.sdk.internal.services.bidtoken.o
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.moloco.sdk.acm.recorder.MetricsRecorder r18, @org.jetbrains.annotations.NotNull com.moloco.sdk.publisher.MediationInfo r19, @org.jetbrains.annotations.NotNull com.moloco.sdk.publisher.MolocoBidTokenListener r20, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r21) {
        /*
            Method dump skipped, instruction units count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.i.a(com.moloco.sdk.acm.recorder.MetricsRecorder, com.moloco.sdk.publisher.MediationInfo, com.moloco.sdk.publisher.MolocoBidTokenListener, jc.c):java.lang.Object");
    }
}
