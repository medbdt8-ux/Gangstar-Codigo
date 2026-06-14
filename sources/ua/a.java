package ua;

import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KClass f82751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KType f82752b;

    public a(@NotNull KClass<?> type, @Nullable KType kType) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f82751a = type;
        this.f82752b = kType;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        KType kType = this.f82752b;
        if (kType == null) {
            a aVar = (a) obj;
            if (aVar.f82752b == null) {
                return Intrinsics.areEqual(this.f82751a, aVar.f82751a);
            }
        }
        return Intrinsics.areEqual(kType, ((a) obj).f82752b);
    }

    @Nullable
    public final KType getKotlinType() {
        return this.f82752b;
    }

    @NotNull
    public final KClass<?> getType() {
        return this.f82751a;
    }

    public int hashCode() {
        KType kType = this.f82752b;
        return kType != null ? kType.hashCode() : this.f82751a.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TypeInfo(");
        Object obj = this.f82752b;
        if (obj == null) {
            obj = this.f82751a;
        }
        sb2.append(obj);
        sb2.append(')');
        return sb2.toString();
    }

    public /* synthetic */ a(KClass kClass, KType kType, int i10, l lVar) {
        this(kClass, (i10 & 2) != 0 ? null : kType);
    }

    public /* synthetic */ a(KClass kClass, Type type, KType kType, int i10, l lVar) {
        this(kClass, type, (i10 & 4) != 0 ? null : kType);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull KClass<?> type, @NotNull Type reifiedType, @Nullable KType kType) {
        this(type, kType);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reifiedType, "reifiedType");
    }
}
