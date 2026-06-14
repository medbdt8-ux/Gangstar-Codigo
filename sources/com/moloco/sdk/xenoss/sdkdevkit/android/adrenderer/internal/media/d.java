package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import androidx.compose.runtime.internal.StabilityInferred;
import com.ironsource.Ee;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.g0;
import io.ktor.client.plugins.i0;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import java.io.File;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class d implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f50117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.error.b f50118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HttpClient f50119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50120d;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.LegacyMediaDownloader$downloadMedia$2", f = "LegacyMediaDownloader.kt", i = {0, 1, 2, 2, 3, 3}, l = {42, 52, 63, 63}, m = "invokeSuspend", n = {"httpRequestComplete", "httpRequestComplete", Ee.f34789n, "httpRequestComplete", Ee.f34789n, "httpRequestComplete"}, s = {"I$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f50122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f50123c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f50125e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ File f50126f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, File file, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f50125e = str;
            this.f50126f = file;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super t.a> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return d.this.new a(this.f50125e, this.f50126f, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x0158 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x016f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0170  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01f3  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x01fd  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0221  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 586
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public d(@NotNull h0 connectivityService, @NotNull com.moloco.sdk.internal.error.b errorReportingService, @NotNull HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(connectivityService, "connectivityService");
        Intrinsics.checkNotNullParameter(errorReportingService, "errorReportingService");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.f50117a = connectivityService;
        this.f50118b = errorReportingService;
        this.f50119c = httpClient;
        this.f50120d = "LegacyMediaDownloader";
    }

    public static final long a(g0 delayMillis, int i10) {
        Intrinsics.checkNotNullParameter(delayMillis, "$this$delayMillis");
        return 100L;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.v
    @Nullable
    public Object a(@NotNull String str, @NotNull File file, @NotNull jc.c<? super t.a> cVar) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new a(str, file, null), cVar);
    }

    public final Object a(String str, jc.c<? super HttpResponse> cVar) {
        HttpClient httpClient = this.f50119c;
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        HttpRequestKt.url(aVar, str);
        HttpRequestRetryKt.retry(aVar, new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.q
            @Override // oc.l
            public final Object invoke(Object obj) {
                return d.a(this.f50180a, (HttpRequestRetryConfig) obj);
            }
        });
        aVar.setMethod(HttpMethod.f69424b.getGet());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static final kotlin.m a(final d dVar, HttpRequestRetryConfig retry) {
        Intrinsics.checkNotNullParameter(retry, "$this$retry");
        retry.setMaxRetries(10);
        HttpRequestRetryConfig.delayMillis$default(retry, false, new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.k
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Long.valueOf(d.a((g0) obj, ((Integer) obj2).intValue()));
            }
        }, 1, null);
        retry.retryOnException(10, true);
        retry.retryOnServerErrors(10);
        retry.modifyRequest(new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.n
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return d.a(this.f50179a, (i0) obj, (io.ktor.client.request.a) obj2);
            }
        });
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(d dVar, i0 modifyRequest, io.ktor.client.request.a it) {
        Intrinsics.checkNotNullParameter(modifyRequest, "$this$modifyRequest");
        Intrinsics.checkNotNullParameter(it, "it");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, dVar.f50120d, "Retry attempt #" + modifyRequest.getRetryCount() + " for " + modifyRequest.getRequest().getUrl(), null, false, 12, null);
        return kotlin.m.f77947a;
    }

    public final String a(boolean z10) {
        if (z10) {
            return "HTTP_REQUEST_COMPLETE_TIMEOUT";
        }
        return "HTTP_REQUEST_NOT_COMPLETE_TIMEOUT";
    }
}
