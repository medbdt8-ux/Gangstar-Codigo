package io.ktor.client.engine;

import io.ktor.client.engine.HttpClientEngineFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface HttpClientEngineFactory {

    public static final class DefaultImpls {
        /* JADX INFO: Access modifiers changed from: private */
        public static m b(HttpClientEngineConfig httpClientEngineConfig) {
            Intrinsics.checkNotNullParameter(httpClientEngineConfig, "<this>");
            return m.f77947a;
        }

        public static /* synthetic */ HttpClientEngine create$default(HttpClientEngineFactory httpClientEngineFactory, l lVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i10 & 1) != 0) {
                lVar = new l() { // from class: io.ktor.client.engine.f
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        return HttpClientEngineFactory.DefaultImpls.b((HttpClientEngineConfig) obj2);
                    }
                };
            }
            return httpClientEngineFactory.create(lVar);
        }
    }

    @NotNull
    HttpClientEngine create(@NotNull l lVar);
}
