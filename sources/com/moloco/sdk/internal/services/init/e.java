package com.moloco.sdk.internal.services.init;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.services.a0;
import com.moloco.sdk.internal.services.b0;
import com.moloco.sdk.internal.services.init.i;
import com.moloco.sdk.internal.services.j0;
import com.moloco.sdk.internal.services.x;
import com.moloco.sdk.publisher.MediationInfo;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.statement.HttpResponse;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f49362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f49363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.usertracker.e f49364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f49366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HttpClient f49367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f49368g;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitApiImpl", f = "InitApi.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {67, 153, 95}, m = "invoke", n = {"this", "appKey", "mediationInfo", "metricsRecorder", "httpRequestTimerEvent", "deviceInfo", "appInfo", "this", "metricsRecorder", "httpRequestTimerEvent", "this", "metricsRecorder", "httpRequestTimerEvent"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f49372d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f49373e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Object f49374f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Object f49375g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public /* synthetic */ Object f49376h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f49378j;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49376h = obj;
            this.f49378j |= Integer.MIN_VALUE;
            return e.this.a(null, null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.init.InitApiImpl$invoke$2", f = "InitApi.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ HttpResponse f49380b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HttpResponse httpResponse, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f49380b = httpResponse;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super Init.SDKInitResponse> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new b(this.f49380b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KType kTypeTypeOf;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49379a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitApi", "Successful Init", null, false, 12, null);
                HttpClientCall call = this.f49380b.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(byte[].class);
                try {
                    kTypeTypeOf = Reflection.typeOf(byte[].class);
                } catch (Throwable unused) {
                    kTypeTypeOf = null;
                }
                ua.a aVar = new ua.a(orCreateKotlinClass, kTypeTypeOf);
                this.f49379a = 1;
                obj = call.bodyNullable(aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj != null) {
                return Init.SDKInitResponse.parseFrom((byte[]) obj);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
        }
    }

    public e(@NotNull j0 deviceInfoService, @NotNull b0 appInfoService, @NotNull com.moloco.sdk.internal.services.usertracker.e userTrackerService, @NotNull String sdkVersion, @NotNull String endpoint, long j10, @NotNull HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(deviceInfoService, "deviceInfoService");
        Intrinsics.checkNotNullParameter(appInfoService, "appInfoService");
        Intrinsics.checkNotNullParameter(userTrackerService, "userTrackerService");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.f49362a = deviceInfoService;
        this.f49363b = appInfoService;
        this.f49364c = userTrackerService;
        this.f49365d = sdkVersion;
        this.f49366e = j10;
        this.f49367f = httpClient;
        this.f49368g = Uri.parse(endpoint);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0159 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016e A[Catch: Exception -> 0x01a9, TRY_LEAVE, TryCatch #2 {Exception -> 0x01a9, blocks: (B:39:0x015c, B:41:0x016e, B:51:0x01ad, B:54:0x01b9, B:56:0x020d), top: B:70:0x015c }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ad A[Catch: Exception -> 0x01a9, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01a9, blocks: (B:39:0x015c, B:41:0x016e, B:51:0x01ad, B:54:0x01b9, B:56:0x020d), top: B:70:0x015c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.moloco.sdk.internal.services.init.d
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r23, @org.jetbrains.annotations.Nullable com.moloco.sdk.publisher.MediationInfo r24, @org.jetbrains.annotations.NotNull com.moloco.sdk.acm.recorder.MetricsRecorder r25, @org.jetbrains.annotations.NotNull jc.c<? super com.moloco.sdk.internal.l0> r26) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.e.a(java.lang.String, com.moloco.sdk.publisher.MediationInfo, com.moloco.sdk.acm.recorder.MetricsRecorder, jc.c):java.lang.Object");
    }

    public static final kotlin.m a(e eVar, x xVar, MediationInfo mediationInfo, a0 a0Var, na.x headers) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        com.moloco.sdk.internal.n.a(headers, eVar.f49365d, xVar.x(), mediationInfo);
        headers.append("X-Moloco-App-Bundle", a0Var.b());
        return kotlin.m.f77947a;
    }

    public final l0 a(Exception exc, com.moloco.sdk.acm.g gVar, MetricsRecorder metricsRecorder) {
        com.moloco.sdk.internal.services.init.b bVar;
        if (exc instanceof HttpRequestTimeoutException) {
            bVar = com.moloco.sdk.internal.services.init.b.f49352a;
        } else if (exc instanceof SSLHandshakeException) {
            bVar = com.moloco.sdk.internal.services.init.b.f49355e;
        } else if (exc instanceof SocketException) {
            bVar = com.moloco.sdk.internal.services.init.b.f49354c;
        } else {
            bVar = exc instanceof UnknownHostException ? com.moloco.sdk.internal.services.init.b.f49353b : com.moloco.sdk.internal.services.init.b.f49357g;
        }
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitApi", "SDK Init failed with client exception", exc, false, 8, null);
        metricsRecorder.recordTimerEvent(gVar.withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), bVar.name()));
        return new l0.a(new i.a(bVar));
    }
}
