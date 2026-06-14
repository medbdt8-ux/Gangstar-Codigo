package com.moloco.sdk.internal.services.bidtoken;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.BidToken;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.l0;
import io.ktor.client.HttpClient;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpClient f49081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f49082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f49083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49084e;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenApiImpl$fetchBidToken$2", f = "BidTokenApi.kt", i = {0, 0, 0, 1}, l = {80, 127}, m = "invokeSuspend", n = {"lastResult", "serverBidTokenApiTimer", "attempt", "lastResult"}, s = {"L$0", "L$3", "I$2", "L$0"})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f49088d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f49089e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f49090f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f49091g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f49092h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f49094j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MetricsRecorder metricsRecorder, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f49094j = metricsRecorder;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super l0> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return c.this.new a(this.f49094j, cVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0206  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0250  */
        /* JADX WARN: Type inference failed for: r10v1, types: [T, com.moloco.sdk.internal.l0, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v0, types: [T, com.moloco.sdk.internal.l0$a] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x01fb -> B:30:0x01fe). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 595
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.bidtoken.BidTokenApiImpl", f = "BidTokenApi.kt", i = {0}, l = {209, 210}, m = "fetchBidTokenWork", n = {"this"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49096b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49098d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49096b = obj;
            this.f49098d |= Integer.MIN_VALUE;
            return c.this.a((String) null, this);
        }
    }

    public c(@NotNull String sdkVersion, @NotNull HttpClient httpClient, @NotNull j httpRequestInfo, @NotNull g deviceRequestInfo) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(httpRequestInfo, "httpRequestInfo");
        Intrinsics.checkNotNullParameter(deviceRequestInfo, "deviceRequestInfo");
        this.f49080a = sdkVersion;
        this.f49081b = httpClient;
        this.f49082c = httpRequestInfo;
        this.f49083d = deviceRequestInfo;
        this.f49084e = "BidTokenApi";
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.h
    @Nullable
    public Object a(@NotNull MetricsRecorder metricsRecorder, @NotNull jc.c<? super l0> cVar) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new a(metricsRecorder, null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0113 A[Catch: InvalidProtocolBufferException -> 0x0030, TryCatch #5 {InvalidProtocolBufferException -> 0x0030, blocks: (B:12:0x002b, B:64:0x0113, B:65:0x013d, B:66:0x0144, B:56:0x00f3, B:60:0x0101), top: B:80:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013d A[Catch: InvalidProtocolBufferException -> 0x0030, TryCatch #5 {InvalidProtocolBufferException -> 0x0030, blocks: (B:12:0x002b, B:64:0x0113, B:65:0x013d, B:66:0x0144, B:56:0x00f3, B:60:0x0101), top: B:80:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r10, jc.c<? super com.moloco.sdk.internal.l0> r11) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.c.a(java.lang.String, jc.c):java.lang.Object");
    }

    public static final kotlin.m a(c cVar, na.x headers) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        com.moloco.sdk.internal.n.a(headers, cVar.f49080a, cVar.f49083d.j(), null, 4, null);
        return kotlin.m.f77947a;
    }

    public final byte[] a() {
        byte[] byteArray = ((BidToken.BidTokenRequestV3) BidToken.BidTokenRequestV3.newBuilder().build()).toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
