package com.moloco.sdk.acm.http;

import io.ktor.client.HttpClient;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static HttpClient f47814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f47815c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f47813a = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final kotlin.f f47816d = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.acm.http.e
        @Override // oc.a
        public final Object invoke() {
            return b.b();
        }
    });

    public static final f b() {
        HttpClient httpClient = f47814b;
        String str = null;
        if (httpClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("httpClient");
            httpClient = null;
        }
        String str2 = f47815c;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiUrl");
        } else {
            str = str2;
        }
        return new f(httpClient, str);
    }

    public final void a(@NotNull HttpClient httpClient, @NotNull String apiUrl) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        if (f47814b == null) {
            f47814b = httpClient;
            f47815c = apiUrl;
        }
    }

    @NotNull
    public final j a() {
        return (j) f47816d.getValue();
    }
}
