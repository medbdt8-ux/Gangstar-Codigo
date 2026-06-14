package io.ktor.client.request;

import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.k;
import io.ktor.util.AttributeKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RequestBodyKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f69163a;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ua.a.class);
        try {
            kTypeTypeOf = Reflection.typeOf(ua.a.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f69163a = new AttributeKey("BodyTypeAttributeKey", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    @NotNull
    public static final AttributeKey<ua.a> getBodyTypeAttributeKey() {
        return f69163a;
    }

    public static final /* synthetic */ <T> void setBody(a aVar, T t10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (t10 == null) {
            aVar.setBody(k.f69630a);
            Intrinsics.reifiedOperationMarker(4, "T");
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            try {
                Intrinsics.reifiedOperationMarker(6, "T");
            } catch (Throwable unused) {
            }
            aVar.setBodyType(new ua.a(orCreateKotlinClass, null));
            return;
        }
        if (t10 instanceof OutgoingContent) {
            aVar.setBody(t10);
            aVar.setBodyType(null);
            return;
        }
        aVar.setBody(t10);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused2) {
        }
        aVar.setBodyType(new ua.a(orCreateKotlinClass2, null));
    }

    public static final void setBody(@NotNull a aVar, @Nullable Object obj, @NotNull ua.a bodyType) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(bodyType, "bodyType");
        if (obj == null) {
            obj = k.f69630a;
        }
        aVar.setBody(obj);
        aVar.setBodyType(bodyType);
    }
}
