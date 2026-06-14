package io.ktor.client.plugins;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UserAgentKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68833a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.UserAgent");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68834b = CreatePluginUtilsKt.createClientPlugin("UserAgent", UserAgentKt$UserAgent$2.f68835a, new oc.l() { // from class: io.ktor.client.plugins.r0
        @Override // oc.l
        public final Object invoke(Object obj) {
            return UserAgentKt.f((io.ktor.client.plugins.api.d) obj);
        }
    });

    public static final void BrowserUserAgent(@NotNull HttpClientConfig<?> httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        httpClientConfig.install(f68834b, new oc.l() { // from class: io.ktor.client.plugins.s0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return UserAgentKt.d((p0) obj);
            }
        });
    }

    public static final void CurlUserAgent(@NotNull HttpClientConfig<?> httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        httpClientConfig.install(f68834b, new oc.l() { // from class: io.ktor.client.plugins.q0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return UserAgentKt.e((p0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(p0 install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setAgent("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Ubuntu Chromium/70.0.3538.77 Chrome/70.0.3538.77 Safari/537.36");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m e(p0 install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setAgent("curl/7.61.0");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.onRequest(new UserAgentKt$UserAgent$3$1(((p0) createClientPlugin.getPluginConfig()).getAgent(), null));
        return kotlin.m.f77947a;
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getUserAgent() {
        return f68834b;
    }
}
