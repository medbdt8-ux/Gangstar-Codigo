package com.moloco.sdk.internal.http;

import com.moloco.sdk.internal.services.a0;
import com.moloco.sdk.internal.services.x;
import com.moloco.sdk.publisher.Moloco;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DefaultRequestKt;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.UserAgentKt;
import io.ktor.client.plugins.p0;
import io.ktor.client.request.HttpRequestKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    @NotNull
    public static final HttpClient a(@NotNull final a0 appInfo, @NotNull final x deviceInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        return HttpClientJvmKt.HttpClient(new l() { // from class: com.moloco.sdk.internal.http.d
            @Override // oc.l
            public final Object invoke(Object obj) {
                return a.a(appInfo, deviceInfo, (HttpClientConfig) obj);
            }
        });
    }

    public static final m a(final a0 a0Var, final x xVar, HttpClientConfig HttpClient) {
        Intrinsics.checkNotNullParameter(HttpClient, "$this$HttpClient");
        HttpClient.install(UserAgentKt.getUserAgent(), new l() { // from class: com.moloco.sdk.internal.http.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return a.a((p0) obj);
            }
        });
        HttpClientConfig.install$default(HttpClient, HttpTimeoutKt.getHttpTimeout(), null, 2, null);
        HttpClientConfig.install$default(HttpClient, HttpRequestRetryKt.getHttpRequestRetry(), null, 2, null);
        DefaultRequestKt.defaultRequest(HttpClient, new l() { // from class: com.moloco.sdk.internal.http.c
            @Override // oc.l
            public final Object invoke(Object obj) {
                return a.a(a0Var, xVar, (DefaultRequest.DefaultRequestBuilder) obj);
            }
        });
        return m.f77947a;
    }

    public static final m a(p0 install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setAgent(com.moloco.sdk.xenoss.sdkdevkit.android.core.b.b().invoke());
        return m.f77947a;
    }

    public static final m a(final a0 a0Var, final x xVar, DefaultRequest.DefaultRequestBuilder defaultRequest) {
        Intrinsics.checkNotNullParameter(defaultRequest, "$this$defaultRequest");
        HttpRequestKt.headers(defaultRequest, new l() { // from class: com.moloco.sdk.internal.http.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return a.a(a0Var, xVar, (na.x) obj);
            }
        });
        return m.f77947a;
    }

    public static final m a(a0 a0Var, x xVar, na.x headers) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        headers.append("X-Moloco-App-Info", "AppBundle/" + a0Var.b() + "; AppVersion/" + a0Var.c() + "; AppKey/" + Moloco.INSTANCE.getAppKey$moloco_sdk_release() + ';');
        headers.append("X-Moloco-Device-Info", "make/" + xVar.t() + "; model/" + xVar.v() + "; hwv/" + xVar.r() + "; osv/" + xVar.x() + "; OS/Android;");
        headers.append("X-Moloco-SDK-Info", "SdkVersion/4.2.1");
        return m.f77947a;
    }
}
