package io.ktor.client.call;

import io.ktor.client.statement.HttpResponse;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpClientCallKt {
    public static final /* synthetic */ <T> Object body(HttpResponse httpResponse, jc.c<? super T> cVar) {
        HttpClientCall call = httpResponse.getCall();
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        ua.a aVar = new ua.a(orCreateKotlinClass, null);
        InlineMarker.mark(0);
        Object objBodyNullable = call.bodyNullable(aVar, cVar);
        InlineMarker.mark(1);
        Intrinsics.reifiedOperationMarker(1, "T");
        return objBodyNullable;
    }

    @Nullable
    public static final <T> Object body(@NotNull HttpResponse httpResponse, @NotNull ua.a aVar, @NotNull jc.c<? super T> cVar) {
        Object objBodyNullable = httpResponse.getCall().bodyNullable(aVar, cVar);
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        return objBodyNullable;
    }

    public static final /* synthetic */ <T> Object body(HttpClientCall httpClientCall, jc.c<? super T> cVar) {
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        ua.a aVar = new ua.a(orCreateKotlinClass, null);
        InlineMarker.mark(0);
        Object objBodyNullable = httpClientCall.bodyNullable(aVar, cVar);
        InlineMarker.mark(1);
        Intrinsics.reifiedOperationMarker(1, "T");
        return objBodyNullable;
    }
}
