package io.ktor.client.plugins;

import io.ktor.client.call.DelegatedCallKt;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ByteChannelUtilsKt;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class BodyProgressKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f68740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AttributeKey f68741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68742c;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ka.b.class);
        KType kTypeTypeOf2 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(ka.b.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f68740a = new AttributeKey("UploadProgressListenerAttributeKey", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(ka.b.class);
        try {
            kTypeTypeOf2 = Reflection.typeOf(ka.b.class);
        } catch (Throwable unused2) {
        }
        f68741b = new AttributeKey("DownloadProgressListenerAttributeKey", new ua.a(orCreateKotlinClass2, kTypeTypeOf2));
        f68742c = CreatePluginUtilsKt.createClientPlugin("BodyProgress", new oc.l() { // from class: io.ktor.client.plugins.a
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BodyProgressKt.c((io.ktor.client.plugins.api.d) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.on(AfterRenderHook.f68739a, new BodyProgressKt$BodyProgress$1$1(null));
        createClientPlugin.on(AfterReceiveHook.f68738a, new BodyProgressKt$BodyProgress$1$2(null));
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel d(ByteReadChannel byteReadChannel, HttpResponse replaceResponse) {
        Intrinsics.checkNotNullParameter(replaceResponse, "$this$replaceResponse");
        return byteReadChannel;
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getBodyProgress() {
        return f68742c;
    }

    public static final void onDownload(@NotNull io.ktor.client.request.a aVar, @Nullable ka.b bVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (bVar == null) {
            aVar.getAttributes().remove(f68741b);
        } else {
            aVar.getAttributes().put(f68741b, bVar);
        }
    }

    public static final void onUpload(@NotNull io.ktor.client.request.a aVar, @Nullable ka.b bVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (bVar == null) {
            aVar.getAttributes().remove(f68740a);
        } else {
            aVar.getAttributes().put(f68740a, bVar);
        }
    }

    @NotNull
    public static final HttpResponse withObservableDownload(@NotNull HttpResponse httpResponse, @NotNull ka.b listener) {
        Intrinsics.checkNotNullParameter(httpResponse, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final ByteReadChannel byteReadChannelObservable = ByteChannelUtilsKt.observable(httpResponse.getRawContent(), httpResponse.getCoroutineContext(), HttpMessagePropertiesKt.contentLength(httpResponse), listener);
        return DelegatedCallKt.replaceResponse$default(httpResponse.getCall(), null, new oc.l() { // from class: io.ktor.client.plugins.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BodyProgressKt.d(byteReadChannelObservable, (HttpResponse) obj);
            }
        }, 1, null).getResponse();
    }
}
