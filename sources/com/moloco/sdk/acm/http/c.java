package com.moloco.sdk.acm.http;

import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.UserAgentKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f47817a = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.acm.http.h
        @Override // oc.a
        public final Object invoke() {
            return c.a();
        }
    });

    public static final HttpClient a() {
        return HttpClientJvmKt.HttpClient(new l() { // from class: com.moloco.sdk.acm.http.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return c.a((HttpClientConfig) obj);
            }
        });
    }

    public static final HttpClient b() {
        return (HttpClient) f47817a.getValue();
    }

    @NotNull
    public static final HttpClient c() {
        return b();
    }

    public static final m a(HttpClientConfig HttpClient) {
        Intrinsics.checkNotNullParameter(HttpClient, "$this$HttpClient");
        HttpClientConfig.install$default(HttpClient, UserAgentKt.getUserAgent(), null, 2, null);
        HttpClientConfig.install$default(HttpClient, HttpTimeoutKt.getHttpTimeout(), null, 2, null);
        return m.f77947a;
    }
}
