package io.ktor.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AttributeKey<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ua.a f69806b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AttributeKey(@NotNull String name) {
        this(name, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public static /* synthetic */ AttributeKey copy$default(AttributeKey attributeKey, String str, ua.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = attributeKey.f69805a;
        }
        if ((i10 & 2) != 0) {
            aVar = attributeKey.f69806b;
        }
        return attributeKey.copy(str, aVar);
    }

    @NotNull
    public final String component1() {
        return this.f69805a;
    }

    @NotNull
    public final AttributeKey<T> copy(@NotNull String name, @NotNull ua.a type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        return new AttributeKey<>(name, type);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributeKey)) {
            return false;
        }
        AttributeKey attributeKey = (AttributeKey) obj;
        return Intrinsics.areEqual(this.f69805a, attributeKey.f69805a) && Intrinsics.areEqual(this.f69806b, attributeKey.f69806b);
    }

    @NotNull
    public final String getName() {
        return this.f69805a;
    }

    public int hashCode() {
        return (this.f69805a.hashCode() * 31) + this.f69806b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AttributeKey: " + this.f69805a;
    }

    public AttributeKey(@NotNull String name, @NotNull ua.a type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f69805a = name;
        this.f69806b = type;
        if (kotlin.text.j.isBlank(name)) {
            throw new IllegalArgumentException("Name can't be blank");
        }
    }

    public /* synthetic */ AttributeKey(String str, ua.a aVar, int i10, kotlin.jvm.internal.l lVar) {
        KType kTypeTypeOf;
        if ((i10 & 2) != 0) {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            try {
                kTypeTypeOf = Reflection.typeOf(Object.class);
            } catch (Throwable unused) {
                kTypeTypeOf = null;
            }
            aVar = new ua.a(orCreateKotlinClass, kTypeTypeOf);
        }
        this(str, aVar);
    }
}
