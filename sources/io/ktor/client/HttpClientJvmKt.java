package io.ktor.client;

import io.ktor.client.engine.HttpClientEngineFactory;
import java.util.Iterator;
import java.util.ServiceLoader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpClientJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HttpClientEngineFactory f68656a;

    static {
        HttpClientEngineFactory factory;
        Iterator it = ServiceLoader.load(i.class, i.class.getClassLoader()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        i iVar = (i) kotlin.sequences.i.firstOrNull(kotlin.sequences.i.asSequence(it));
        if (iVar == null || (factory = iVar.getFactory()) == null) {
            throw new IllegalStateException("Failed to find HTTP client engine implementation: consider adding client engine dependency. See https://ktor.io/docs/http-client-engines.html");
        }
        f68656a = factory;
    }

    @NotNull
    public static final HttpClient HttpClient(@NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return HttpClientKt.HttpClient(f68656a, block);
    }

    public static /* synthetic */ HttpClient HttpClient$default(oc.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.j
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return HttpClientJvmKt.b((HttpClientConfig) obj2);
                }
            };
        }
        return HttpClient(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m b(HttpClientConfig httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        return m.f77947a;
    }
}
