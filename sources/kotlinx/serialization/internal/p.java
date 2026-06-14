package kotlinx.serialization.internal;

import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class p implements SerializerCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.l f79370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f79371b;

    public static final class a implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KClass f79373b;

        public a(KClass kClass) {
            this.f79373b = kClass;
        }

        @Override // oc.a
        public final Object invoke() {
            return new j((KSerializer) p.this.getCompute().invoke(this.f79373b));
        }
    }

    public p(@NotNull oc.l compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f79370a = compute;
        this.f79371b = new r();
    }

    @Override // kotlinx.serialization.internal.SerializerCache
    @Nullable
    public KSerializer get(@NotNull KClass<Object> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.f79371b.get(JvmClassMappingKt.getJavaClass((KClass) key));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        c1 c1Var = (c1) obj;
        Object orSetWithLock = c1Var.reference.get();
        if (orSetWithLock == null) {
            orSetWithLock = c1Var.getOrSetWithLock(new a(key));
        }
        return ((j) orSetWithLock).f79334a;
    }

    @NotNull
    public final oc.l getCompute() {
        return this.f79370a;
    }

    @Override // kotlinx.serialization.internal.SerializerCache
    public boolean isStored(@NotNull KClass<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f79371b.isStored(JvmClassMappingKt.getJavaClass((KClass) key));
    }
}
