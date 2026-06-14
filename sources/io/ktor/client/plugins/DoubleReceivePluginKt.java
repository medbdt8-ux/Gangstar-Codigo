package io.ktor.client.plugins;

import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DoubleReceivePluginKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f68763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AttributeKey f68764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final kotlin.f f68765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68767e;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(kotlin.m.class);
        KType kTypeTypeOf2 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(kotlin.m.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f68763a = new AttributeKey("SkipSaveBody", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(kotlin.m.class);
        try {
            kTypeTypeOf2 = Reflection.typeOf(kotlin.m.class);
        } catch (Throwable unused2) {
        }
        f68764b = new AttributeKey("ResponseBodySaved", new ua.a(orCreateKotlinClass2, kTypeTypeOf2));
        f68765c = kotlin.g.lazy(new oc.a() { // from class: io.ktor.client.plugins.h
            @Override // oc.a
            public final Object invoke() {
                return DoubleReceivePluginKt.d();
            }
        });
        f68766d = CreatePluginUtilsKt.createClientPlugin("SaveBody", new oc.l() { // from class: io.ktor.client.plugins.i
            @Override // oc.l
            public final Object invoke(Object obj) {
                return DoubleReceivePluginKt.e((io.ktor.client.plugins.api.d) obj);
            }
        });
        f68767e = CreatePluginUtilsKt.createClientPlugin("DoubleReceivePlugin", DoubleReceivePluginKt$SaveBodyPlugin$1.f68768e, new oc.l() { // from class: io.ktor.client.plugins.j
            @Override // oc.l
            public final Object invoke(Object obj) {
                return DoubleReceivePluginKt.f((io.ktor.client.plugins.api.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vd.c d() {
        return KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.SaveBody");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m e(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.getClient().getReceivePipeline().intercept(HttpReceivePipeline.f69207h.getBefore(), new DoubleReceivePluginKt$SaveBody$1$1(null));
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        if (((SaveBodyPluginConfig) createClientPlugin.getPluginConfig()).getDisabled()) {
            g().warn("It is no longer possible to disable body saving for all requests. Use client.prepareRequest(...).execute { ... } syntax to prevent saving the body in memory.\n\nThis API is deprecated and will be removed in Ktor 4.0.0\nIf you were relying on this functionality, share your use case by commenting on this issue: https://youtrack.jetbrains.com/issue/KTOR-8367/");
        } else {
            g().warn("The SaveBodyPlugin plugin is deprecated and can be safely removed. Request bodies are now saved in memory by default for all non-streaming responses.");
        }
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vd.c g() {
        return (vd.c) f68765c.getValue();
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getSaveBody() {
        return f68766d;
    }

    public static /* synthetic */ void getSaveBody$annotations() {
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getSaveBodyPlugin() {
        return f68767e;
    }

    public static /* synthetic */ void getSaveBodyPlugin$annotations() {
    }

    public static final boolean isSaved(@NotNull HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "<this>");
        return httpResponse.getCall().getAttributes().contains(f68764b);
    }

    public static final void skipSaveBody(@NotNull io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.getAttributes().put(f68763a, kotlin.m.f77947a);
    }

    public static final void skipSavingBody(@NotNull io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        g().warn("Skipping of body saving for a specific request is no longer allowed.\nUse client.prepareRequest(...).execute { ... } syntax to prevent saving the body in memory.\n\nThis API is deprecated and will be removed in Ktor 4.0.0\nIf you were relying on this functionality, share your use case by commenting on this issue: https://youtrack.jetbrains.com/issue/KTOR-8367/");
    }
}
