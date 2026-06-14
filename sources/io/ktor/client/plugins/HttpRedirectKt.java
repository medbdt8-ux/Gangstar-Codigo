package io.ktor.client.plugins;

import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.plugins.api.Send;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpRedirectKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f68786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final vd.c f68787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ma.a f68788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68789d;

    static {
        HttpMethod.a aVar = HttpMethod.f69424b;
        f68786a = kotlin.collections.s0.setOf((Object[]) new HttpMethod[]{aVar.getGet(), aVar.getHead()});
        f68787b = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpRedirect");
        f68788c = new ma.a();
        f68789d = CreatePluginUtilsKt.createClientPlugin("HttpRedirect", HttpRedirectKt$HttpRedirect$1.f68790e, new oc.l() { // from class: io.ktor.client.plugins.s
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpRedirectKt.b((io.ktor.client.plugins.api.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.on(Send.f68841a, new HttpRedirectKt$HttpRedirect$2$1(((r) createClientPlugin.getPluginConfig()).getCheckHttpMethod(), ((r) createClientPlugin.getPluginConfig()).getAllowHttpsDowngrade(), createClientPlugin, null));
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0196 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.ktor.client.plugins.api.Send$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r14v2, types: [T, io.ktor.client.request.a] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r20v0, types: [T, io.ktor.client.call.HttpClientCall, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T] */
    /* JADX WARN: Type inference failed for: r6v1, types: [io.ktor.client.request.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0197 -> B:35:0x019e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(io.ktor.client.plugins.api.Send.a r18, io.ktor.client.request.a r19, io.ktor.client.call.HttpClientCall r20, boolean r21, io.ktor.client.HttpClient r22, jc.c r23) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRedirectKt.c(io.ktor.client.plugins.api.Send$a, io.ktor.client.request.a, io.ktor.client.call.HttpClientCall, boolean, io.ktor.client.HttpClient, jc.c):java.lang.Object");
    }

    private static final boolean d(HttpStatusCode httpStatusCode) {
        int value = httpStatusCode.getValue();
        HttpStatusCode.a aVar = HttpStatusCode.f69446c;
        return value == aVar.getMovedPermanently().getValue() || value == aVar.getFound().getValue() || value == aVar.getTemporaryRedirect().getValue() || value == aVar.getPermanentRedirect().getValue() || value == aVar.getSeeOther().getValue();
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getHttpRedirect() {
        return f68789d;
    }

    public static /* synthetic */ void getHttpRedirect$annotations() {
    }

    @NotNull
    public static final ma.a getHttpResponseRedirectEvent() {
        return f68788c;
    }
}
