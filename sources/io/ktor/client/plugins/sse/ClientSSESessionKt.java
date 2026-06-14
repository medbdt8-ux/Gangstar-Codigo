package io.ktor.client.plugins.sse;

import io.ktor.sse.TypedServerSentEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes10.dex */
public final class ClientSSESessionKt {
    public static final /* synthetic */ <T> T deserialize(h0 h0Var, String str) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        if (str == null) {
            return null;
        }
        oc.p deserializer = h0Var.getDeserializer();
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        T t10 = (T) deserializer.invoke(new ua.a(orCreateKotlinClass, null), str);
        Intrinsics.reifiedOperationMarker(2, "T");
        return t10;
    }

    public static final /* synthetic */ <T> T deserialize(h0 h0Var, TypedServerSentEvent<String> event) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        String data = event.getData();
        if (data == null) {
            return null;
        }
        oc.p deserializer = h0Var.getDeserializer();
        Intrinsics.reifiedOperationMarker(4, "T?");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T?");
        } catch (Throwable unused) {
        }
        T t10 = (T) deserializer.invoke(new ua.a(orCreateKotlinClass, null), data);
        Intrinsics.reifiedOperationMarker(2, "T?");
        return t10;
    }
}
