package io.ktor.client.plugins;

import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.network.sockets.TimeoutExceptionsKt;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.http.URLProtocolKt;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.net.SocketTimeoutException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpTimeoutKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68824a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpTimeout");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68825b = CreatePluginUtilsKt.createClientPlugin("HttpTimeout", HttpTimeoutKt$HttpTimeout$2.f68826a, new oc.l() { // from class: io.ktor.client.plugins.l0
        @Override // oc.l
        public final Object invoke(Object obj) {
            return HttpTimeoutKt.c((io.ktor.client.plugins.api.d) obj);
        }
    });

    @NotNull
    public static final ConnectTimeoutException ConnectTimeoutException(@NotNull la.u request, @Nullable Throwable th) {
        Object connectTimeoutMillis;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connect timeout has expired [url=");
        sb2.append(request.getUrl());
        sb2.append(", connect_timeout=");
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) request.getCapabilityOrNull(k0.f68977a);
        if (httpTimeoutConfig == null || (connectTimeoutMillis = httpTimeoutConfig.getConnectTimeoutMillis()) == null) {
            connectTimeoutMillis = "unknown";
        }
        sb2.append(connectTimeoutMillis);
        sb2.append(" ms]");
        return new ConnectTimeoutException(sb2.toString(), th);
    }

    public static /* synthetic */ ConnectTimeoutException ConnectTimeoutException$default(la.u uVar, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        return ConnectTimeoutException(uVar, th);
    }

    @NotNull
    public static final SocketTimeoutException SocketTimeoutException(@NotNull la.u request, @Nullable Throwable th) {
        Object socketTimeoutMillis;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Socket timeout has expired [url=");
        sb2.append(request.getUrl());
        sb2.append(", socket_timeout=");
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) request.getCapabilityOrNull(k0.f68977a);
        if (httpTimeoutConfig == null || (socketTimeoutMillis = httpTimeoutConfig.getSocketTimeoutMillis()) == null) {
            socketTimeoutMillis = "unknown";
        }
        sb2.append(socketTimeoutMillis);
        sb2.append("] ms");
        return TimeoutExceptionsKt.SocketTimeoutException(sb2.toString(), th);
    }

    public static /* synthetic */ SocketTimeoutException SocketTimeoutException$default(la.u uVar, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        return SocketTimeoutException(uVar, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.on(Send.f68841a, new HttpTimeoutKt$HttpTimeout$3$1(((HttpTimeoutConfig) createClientPlugin.getPluginConfig()).getRequestTimeoutMillis(), ((HttpTimeoutConfig) createClientPlugin.getPluginConfig()).getConnectTimeoutMillis(), ((HttpTimeoutConfig) createClientPlugin.getPluginConfig()).getSocketTimeoutMillis(), null));
        return kotlin.m.f77947a;
    }

    public static final int convertLongTimeoutToIntWithInfiniteAsZero(long j10) {
        if (j10 == Long.MAX_VALUE) {
            return 0;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        if (j10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j10;
    }

    public static final long convertLongTimeoutToLongWithInfiniteAsZero(long j10) {
        if (j10 == Long.MAX_VALUE) {
            return 0L;
        }
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(Long l10, Long l11, Long l12, boolean z10) {
        return ((!z10 || l10 == null) && l11 == null && l12 == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(kotlinx.coroutines.s sVar, io.ktor.client.request.a aVar, Long l10) {
        if (l10 == null || l10.longValue() == Long.MAX_VALUE) {
            return;
        }
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(sVar, new CoroutineName("request-timeout"), null, new HttpTimeoutKt$applyRequestTimeout$killer$1(l10, aVar, aVar.getExecutionContext(), null), 2, null);
        aVar.getExecutionContext().invokeOnCompletion(new oc.l() { // from class: io.ktor.client.plugins.m0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpTimeoutKt.f(jobLaunch$default, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(Job job, Throwable th) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(io.ktor.client.request.a aVar) {
        return (URLProtocolKt.isWebsocket(aVar.getUrl().getProtocol()) || (aVar.getBody() instanceof la.r) || (aVar.getBody() instanceof io.ktor.client.plugins.sse.d0)) ? false : true;
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getHttpTimeout() {
        return f68825b;
    }

    public static final void timeout(@NotNull io.ktor.client.request.a aVar, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        k0 k0Var = k0.f68977a;
        HttpTimeoutConfig httpTimeoutConfig = new HttpTimeoutConfig(null, null, null, 7, null);
        block.invoke(httpTimeoutConfig);
        aVar.setCapability(k0Var, httpTimeoutConfig);
    }

    public static final <T> T unwrapRequestTimeoutException(@NotNull oc.a block) throws Throwable {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return (T) block.invoke();
        } catch (CancellationException e10) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e10);
        }
    }

    public static /* synthetic */ ConnectTimeoutException ConnectTimeoutException$default(String str, Long l10, Throwable th, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            th = null;
        }
        return ConnectTimeoutException(str, l10, th);
    }

    @NotNull
    public static final ConnectTimeoutException ConnectTimeoutException(@NotNull String url, @Nullable Long l10, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connect timeout has expired [url=");
        sb2.append(url);
        sb2.append(", connect_timeout=");
        Object obj = l10;
        if (l10 == null) {
            obj = "unknown";
        }
        sb2.append(obj);
        sb2.append(" ms]");
        return new ConnectTimeoutException(sb2.toString(), th);
    }
}
