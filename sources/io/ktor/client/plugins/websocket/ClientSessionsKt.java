package io.ktor.client.plugins.websocket;

import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.serialization.WebsocketContentConverter;
import io.ktor.serialization.WebsocketConverterNotFoundException;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ClientSessionsKt {
    @Nullable
    public static final WebsocketContentConverter getConverter(@NotNull s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        WebSockets webSockets = (WebSockets) HttpClientPluginKt.pluginOrNull(sVar.getCall().getClient(), WebSockets.f69076d);
        if (webSockets == null) {
            return null;
        }
        webSockets.getContentConverter();
        return null;
    }

    @Nullable
    public static final <T> Object receiveDeserialized(@NotNull s sVar, @NotNull ua.a aVar, @NotNull jc.c<? super T> cVar) throws WebsocketConverterNotFoundException {
        getConverter(sVar);
        throw new WebsocketConverterNotFoundException("No converter was found for websocket", null, 2, null);
    }

    @Nullable
    public static final Object sendSerialized(@NotNull s sVar, @Nullable Object obj, @NotNull ua.a aVar, @NotNull jc.c<? super kotlin.m> cVar) throws WebsocketConverterNotFoundException {
        getConverter(sVar);
        throw new WebsocketConverterNotFoundException("No converter was found for websocket", null, 2, null);
    }

    public static final /* synthetic */ <T> Object receiveDeserialized(s sVar, jc.c<? super T> cVar) throws WebsocketConverterNotFoundException {
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        ua.a aVar = new ua.a(orCreateKotlinClass, null);
        InlineMarker.mark(0);
        Object objReceiveDeserialized = receiveDeserialized(sVar, aVar, cVar);
        InlineMarker.mark(1);
        return objReceiveDeserialized;
    }

    public static final /* synthetic */ <T> Object sendSerialized(s sVar, T t10, jc.c<? super kotlin.m> cVar) throws WebsocketConverterNotFoundException {
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        ua.a aVar = new ua.a(orCreateKotlinClass, null);
        InlineMarker.mark(0);
        sendSerialized(sVar, t10, aVar, cVar);
        InlineMarker.mark(1);
        return kotlin.m.f77947a;
    }
}
