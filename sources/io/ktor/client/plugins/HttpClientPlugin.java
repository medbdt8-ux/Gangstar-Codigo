package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.util.AttributeKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface HttpClientPlugin {

    public static final class DefaultImpls {
        /* JADX INFO: Access modifiers changed from: private */
        public static kotlin.m b(Object obj) {
            Intrinsics.checkNotNullParameter(obj, "<this>");
            return kotlin.m.f77947a;
        }

        public static /* synthetic */ Object prepare$default(HttpClientPlugin httpClientPlugin, oc.l lVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepare");
            }
            if ((i10 & 1) != 0) {
                lVar = new oc.l() { // from class: io.ktor.client.plugins.p
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        return HttpClientPlugin.DefaultImpls.b(obj2);
                    }
                };
            }
            return httpClientPlugin.prepare(lVar);
        }
    }

    @NotNull
    AttributeKey<Object> getKey();

    void install(@NotNull Object obj, @NotNull HttpClient httpClient);

    @NotNull
    Object prepare(@NotNull oc.l lVar);
}
