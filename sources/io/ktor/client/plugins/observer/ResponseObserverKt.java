package io.ktor.client.plugins.observer;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ResponseObserverKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68988a = CreatePluginUtilsKt.createClientPlugin("ResponseObserver", AnonymousClass1.f68989e, new l() { // from class: io.ktor.client.plugins.observer.d
        @Override // oc.l
        public final Object invoke(Object obj) {
            return ResponseObserverKt.c((io.ktor.client.plugins.api.d) obj);
        }
    });

    /* JADX INFO: renamed from: io.ktor.client.plugins.observer.ResponseObserverKt$ResponseObserver$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements oc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass1 f68989e = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ResponseObserverConfig.class, "<init>", "<init>()V", 0);
        }

        @Override // oc.a
        public final ResponseObserverConfig invoke() {
            return new ResponseObserverConfig();
        }
    }

    public static final void ResponseObserver(@NotNull HttpClientConfig<?> httpClientConfig, @NotNull final p block) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        httpClientConfig.install(f68988a, new l() { // from class: io.ktor.client.plugins.observer.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return ResponseObserverKt.d(block, (ResponseObserverConfig) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        p responseHandler$ktor_client_core = ((ResponseObserverConfig) createClientPlugin.getPluginConfig()).getResponseHandler$ktor_client_core();
        createClientPlugin.on(AfterReceiveHook.f68984a, new ResponseObserverKt$ResponseObserver$2$1(((ResponseObserverConfig) createClientPlugin.getPluginConfig()).getFilter$ktor_client_core(), createClientPlugin, responseHandler$ktor_client_core, null));
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(p pVar, ResponseObserverConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setResponseHandler$ktor_client_core(pVar);
        return m.f77947a;
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getResponseObserver() {
        return f68988a;
    }

    public static /* synthetic */ void getResponseObserver$annotations() {
    }
}
