package com.moloco.sdk.internal.services.bidtoken;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import io.bidmachine.protobuf.predictor.Predictor;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class w implements a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f49250e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f49251f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.bidtoken.b f49252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.l f49253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f49254d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenCacheImpl", f = "ServerBidTokenCache.kt", i = {0}, l = {62}, m = "tokenStatus", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49256b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49258d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49256b = obj;
            this.f49258d |= Integer.MIN_VALUE;
            return w.this.a(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.ServerBidTokenCacheImpl", f = "ServerBidTokenCache.kt", i = {0, 0, 1, 1, 1}, l = {95, Predictor.GetBidMachineWinRateRequest.BID_PRICE_FIELD_NUMBER}, m = "updateCache", n = {"this", "bidTokenComponents", "this", "bidTokenComponents", "newToken"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f49262d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f49264f;

        public c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49262d = obj;
            this.f49264f |= Integer.MIN_VALUE;
            return w.this.a(null, this);
        }
    }

    public w(@NotNull com.moloco.sdk.internal.bidtoken.b bidTokenParser, @NotNull com.moloco.sdk.internal.services.l timeProviderService) {
        Intrinsics.checkNotNullParameter(bidTokenParser, "bidTokenParser");
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        this.f49252b = bidTokenParser;
        this.f49253c = timeProviderService;
        this.f49254d = new k("", "", e.a());
    }

    @VisibleForTesting
    public static /* synthetic */ void d() {
    }

    public final void a(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.f49254d = kVar;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.a0
    public void b() {
        this.f49254d = new k("", "", e.a());
    }

    @NotNull
    public final k c() {
        return this.f49254d;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.a0
    @NotNull
    public k a() {
        return this.f49254d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.bidtoken.a0
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull jc.c<? super com.moloco.sdk.internal.services.bidtoken.B> r13) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.w.a(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.internal.services.bidtoken.a0
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.moloco.sdk.internal.services.bidtoken.k r8, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r9) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.w.a(com.moloco.sdk.internal.services.bidtoken.k, jc.c):java.lang.Object");
    }

    public final void a(String str) {
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "][sbt] " + str, false, 4, null);
    }
}
