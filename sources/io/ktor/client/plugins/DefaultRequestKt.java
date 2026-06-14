package io.ktor.client.plugins;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultRequestKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68749a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.DefaultRequest");

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(oc.l lVar, DefaultRequest.DefaultRequestBuilder install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        lVar.invoke(install);
        return kotlin.m.f77947a;
    }

    public static final void defaultRequest(@NotNull HttpClientConfig<?> httpClientConfig, @NotNull final oc.l block) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        httpClientConfig.install(DefaultRequest.f68743b, new oc.l() { // from class: io.ktor.client.plugins.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return DefaultRequestKt.b(block, (DefaultRequest.DefaultRequestBuilder) obj);
            }
        });
    }
}
