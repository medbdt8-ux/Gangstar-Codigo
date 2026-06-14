package io.ktor.client.plugins;

import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpRequestLifecycleKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68791a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpRequestLifecycle");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68792b = CreatePluginUtilsKt.createClientPlugin("RequestLifecycle", new oc.l() { // from class: io.ktor.client.plugins.v
        @Override // oc.l
        public final Object invoke(Object obj) {
            return HttpRequestLifecycleKt.d((io.ktor.client.plugins.api.d) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.on(SetupRequestContext.f68832a, new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(createClientPlugin, null));
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(final CompletableJob completableJob, Job job) {
        final kotlinx.coroutines.z zVarInvokeOnCompletion = job.invokeOnCompletion(new oc.l() { // from class: io.ktor.client.plugins.t
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpRequestLifecycleKt.f(completableJob, (Throwable) obj);
            }
        });
        completableJob.invokeOnCompletion(new oc.l() { // from class: io.ktor.client.plugins.u
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpRequestLifecycleKt.g(zVarInvokeOnCompletion, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(CompletableJob completableJob, Throwable th) {
        if (th != null) {
            f68791a.trace("Cancelling request because engine Job failed with error: " + th);
            JobKt.cancel(completableJob, "Engine failed", th);
        } else {
            f68791a.trace("Cancelling request because engine Job completed");
            completableJob.complete();
        }
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m g(kotlinx.coroutines.z zVar, Throwable th) {
        zVar.dispose();
        return kotlin.m.f77947a;
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getHttpRequestLifecycle() {
        return f68792b;
    }
}
