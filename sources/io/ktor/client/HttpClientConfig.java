package io.ktor.client;

import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.PlatformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpClientConfig<T extends HttpClientEngineConfig> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f68654g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f68648a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f68649b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f68650c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private oc.l f68651d = new oc.l() { // from class: io.ktor.client.f
        @Override // oc.l
        public final Object invoke(Object obj) {
            return HttpClientConfig.h((HttpClientEngineConfig) obj);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f68652e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f68653f = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f68655h = PlatformUtils.f69832a.getIS_DEVELOPMENT_MODE();

    /* JADX INFO: Access modifiers changed from: private */
    public static final m g(oc.l lVar, oc.l lVar2, HttpClientEngineConfig httpClientEngineConfig) {
        Intrinsics.checkNotNullParameter(httpClientEngineConfig, "<this>");
        lVar.invoke(httpClientEngineConfig);
        lVar2.invoke(httpClientEngineConfig);
        return m.f77947a;
    }

    public static /* synthetic */ void getDevelopmentMode$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m h(HttpClientEngineConfig httpClientEngineConfig) {
        Intrinsics.checkNotNullParameter(httpClientEngineConfig, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m i(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return m.f77947a;
    }

    public static /* synthetic */ void install$default(HttpClientConfig httpClientConfig, HttpClientPlugin httpClientPlugin, oc.l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.e
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return HttpClientConfig.i(obj2);
                }
            };
        }
        httpClientConfig.install(httpClientPlugin, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m j(oc.l lVar, oc.l lVar2, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (lVar != null) {
            lVar.invoke(obj);
        }
        lVar2.invoke(obj);
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m k(HttpClientPlugin httpClientPlugin, HttpClient scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Attributes attributes = (Attributes) scope.getAttributes().computeIfAbsent(HttpClientPluginKt.getPLUGIN_INSTALLED_LIST(), new oc.a() { // from class: io.ktor.client.h
            @Override // oc.a
            public final Object invoke() {
                return HttpClientConfig.l();
            }
        });
        Object obj = ((HttpClientConfig) scope.getConfig$ktor_client_core()).f68649b.get(httpClientPlugin.getKey());
        Intrinsics.checkNotNull(obj);
        Object objPrepare = httpClientPlugin.prepare((oc.l) obj);
        httpClientPlugin.install(objPrepare, scope);
        attributes.put(httpClientPlugin.getKey(), objPrepare);
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Attributes l() {
        return AttributesJvmKt.Attributes(true);
    }

    @NotNull
    public final HttpClientConfig<T> clone() {
        HttpClientConfig<T> httpClientConfig = new HttpClientConfig<>();
        httpClientConfig.plusAssign(this);
        return httpClientConfig;
    }

    public final void engine(@NotNull final oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final oc.l lVar = this.f68651d;
        this.f68651d = new oc.l() { // from class: io.ktor.client.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpClientConfig.g(lVar, block, (HttpClientEngineConfig) obj);
            }
        };
    }

    public final boolean getDevelopmentMode() {
        return this.f68655h;
    }

    @NotNull
    public final oc.l getEngineConfig$ktor_client_core() {
        return this.f68651d;
    }

    public final boolean getExpectSuccess() {
        return this.f68654g;
    }

    public final boolean getFollowRedirects() {
        return this.f68652e;
    }

    public final boolean getUseDefaultTransformers() {
        return this.f68653f;
    }

    public final <TBuilder, TPlugin> void install(@NotNull final HttpClientPlugin plugin, @NotNull final oc.l configure) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(configure, "configure");
        final oc.l lVar = (oc.l) this.f68649b.get(plugin.getKey());
        this.f68649b.put(plugin.getKey(), new oc.l() { // from class: io.ktor.client.c
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpClientConfig.j(lVar, configure, obj);
            }
        });
        if (this.f68648a.containsKey(plugin.getKey())) {
            return;
        }
        this.f68648a.put(plugin.getKey(), new oc.l() { // from class: io.ktor.client.d
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpClientConfig.k(plugin, (HttpClient) obj);
            }
        });
    }

    public final void plusAssign(@NotNull HttpClientConfig<? extends T> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.f68652e = other.f68652e;
        this.f68653f = other.f68653f;
        this.f68654g = other.f68654g;
        this.f68648a.putAll(other.f68648a);
        this.f68649b.putAll(other.f68649b);
        this.f68650c.putAll(other.f68650c);
    }

    public final void setDevelopmentMode(boolean z10) {
        this.f68655h = z10;
    }

    public final void setEngineConfig$ktor_client_core(@NotNull oc.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.f68651d = lVar;
    }

    public final void setExpectSuccess(boolean z10) {
        this.f68654g = z10;
    }

    public final void setFollowRedirects(boolean z10) {
        this.f68652e = z10;
    }

    public final void setUseDefaultTransformers(boolean z10) {
        this.f68653f = z10;
    }

    public final void install(@NotNull String key, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68650c.put(key, block);
    }

    public final void install(@NotNull HttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        Iterator it = this.f68648a.values().iterator();
        while (it.hasNext()) {
            ((oc.l) it.next()).invoke(client);
        }
        Iterator it2 = this.f68650c.values().iterator();
        while (it2.hasNext()) {
            ((oc.l) it2.next()).invoke(client);
        }
    }
}
