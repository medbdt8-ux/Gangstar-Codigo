package io.ktor.client;

import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.engine.HttpClientEngineFactory;
import java.io.IOException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpClientKt {
    @NotNull
    public static final <T extends HttpClientEngineConfig> HttpClient HttpClient(@NotNull HttpClientEngineFactory engineFactory, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(engineFactory, "engineFactory");
        Intrinsics.checkNotNullParameter(block, "block");
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        block.invoke(httpClientConfig);
        final HttpClientEngine httpClientEngineCreate = engineFactory.create(httpClientConfig.getEngineConfig$ktor_client_core());
        HttpClient httpClient = new HttpClient(httpClientEngineCreate, httpClientConfig, true);
        CoroutineContext.Element element = httpClient.getCoroutineContext().get(Job.Q8);
        Intrinsics.checkNotNull(element);
        ((Job) element).invokeOnCompletion(new oc.l() { // from class: io.ktor.client.l
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpClientKt.d(httpClientEngineCreate, (Throwable) obj);
            }
        });
        return httpClient;
    }

    public static /* synthetic */ HttpClient HttpClient$default(HttpClientEngineFactory httpClientEngineFactory, oc.l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.k
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return HttpClientKt.c((HttpClientConfig) obj2);
                }
            };
        }
        return HttpClient(httpClientEngineFactory, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(HttpClientConfig httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(HttpClientEngine httpClientEngine, Throwable th) throws IOException {
        httpClientEngine.close();
        return m.f77947a;
    }

    @NotNull
    public static final HttpClient HttpClient(@NotNull HttpClientEngine engine, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(block, "block");
        HttpClientConfig httpClientConfig = new HttpClientConfig();
        block.invoke(httpClientConfig);
        return new HttpClient(engine, httpClientConfig, false);
    }
}
