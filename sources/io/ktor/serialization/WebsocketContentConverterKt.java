package io.ktor.serialization;

import io.ktor.websocket.Frame;
import java.nio.charset.Charset;
import jc.c;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes10.dex */
public final class WebsocketContentConverterKt {
    public static final /* synthetic */ <T> Object deserialize(WebsocketContentConverter websocketContentConverter, Frame frame, Charset charset, c<? super T> cVar) {
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        ua.a aVar = new ua.a(orCreateKotlinClass, null);
        InlineMarker.mark(0);
        Object objC = websocketContentConverter.c(charset, aVar, frame, cVar);
        InlineMarker.mark(1);
        Intrinsics.reifiedOperationMarker(1, "T");
        return objC;
    }

    public static /* synthetic */ Object deserialize$default(WebsocketContentConverter websocketContentConverter, Frame frame, Charset charset, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charset = kotlin.text.c.f78271b;
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        ua.a aVar = new ua.a(orCreateKotlinClass, null);
        InlineMarker.mark(0);
        Object objC = websocketContentConverter.c(charset, aVar, frame, cVar);
        InlineMarker.mark(1);
        Intrinsics.reifiedOperationMarker(1, "T");
        return objC;
    }

    public static final /* synthetic */ <T> Object serialize(WebsocketContentConverter websocketContentConverter, T t10, Charset charset, c<? super Frame> cVar) {
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        ua.a aVar = new ua.a(orCreateKotlinClass, null);
        InlineMarker.mark(0);
        Object objA = websocketContentConverter.a(charset, aVar, t10, cVar);
        InlineMarker.mark(1);
        return objA;
    }

    public static /* synthetic */ Object serialize$default(WebsocketContentConverter websocketContentConverter, Object obj, Charset charset, c cVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            charset = kotlin.text.c.f78271b;
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        ua.a aVar = new ua.a(orCreateKotlinClass, null);
        InlineMarker.mark(0);
        Object objA = websocketContentConverter.a(charset, aVar, obj, cVar);
        InlineMarker.mark(1);
        return objA;
    }
}
