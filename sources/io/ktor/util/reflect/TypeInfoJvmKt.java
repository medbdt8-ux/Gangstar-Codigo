package io.ktor.util.reflect;

import java.lang.reflect.Type;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.a;

/* JADX INFO: loaded from: classes10.dex */
public final class TypeInfoJvmKt {
    public static /* synthetic */ void Type$annotations() {
    }

    @NotNull
    public static final Type getPlatformType(@NotNull KType kType) {
        Intrinsics.checkNotNullParameter(kType, "<this>");
        return TypesJVMKt.getJavaType(kType);
    }

    public static /* synthetic */ void getPlatformType$annotations(KType kType) {
    }

    @NotNull
    public static final Type getReifiedType(@NotNull a aVar) {
        Type javaType;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        KType kotlinType = aVar.getKotlinType();
        return (kotlinType == null || (javaType = TypesJVMKt.getJavaType(kotlinType)) == null) ? JvmClassMappingKt.getJavaClass((KClass) aVar.getType()) : javaType;
    }

    public static final boolean instanceOf(@NotNull Object obj, @NotNull KClass<?> type) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        return JvmClassMappingKt.getJavaClass((KClass) type).isInstance(obj);
    }

    @NotNull
    public static final a typeInfoImpl(@NotNull Type reifiedType, @NotNull KClass<?> kClass, @Nullable KType kType) {
        Intrinsics.checkNotNullParameter(reifiedType, "reifiedType");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        return new a(kClass, kType);
    }

    public static /* synthetic */ void getReifiedType$annotations(a aVar) {
    }
}
