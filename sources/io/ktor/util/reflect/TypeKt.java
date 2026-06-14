package io.ktor.util.reflect;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import org.jetbrains.annotations.NotNull;
import ua.a;

/* JADX INFO: loaded from: classes10.dex */
public final class TypeKt {
    @NotNull
    public static final KSerializer serializer(@NotNull a aVar) {
        KSerializer kSerializerSerializer;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        KType kotlinType = aVar.getKotlinType();
        return (kotlinType == null || (kSerializerSerializer = SerializersKt.serializer(kotlinType)) == null) ? SerializersKt.serializer(aVar.getType()) : kSerializerSerializer;
    }

    public static final /* synthetic */ <T> a typeInfo() {
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
        } catch (Throwable unused) {
        }
        return new a(orCreateKotlinClass, null);
    }

    public static final /* synthetic */ <T> KType typeOfOrNull() {
        try {
            Intrinsics.reifiedOperationMarker(6, "T");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
