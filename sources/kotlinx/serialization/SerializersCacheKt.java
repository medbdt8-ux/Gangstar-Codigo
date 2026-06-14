package kotlinx.serialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.CachingKt;
import kotlinx.serialization.internal.ParametrizedSerializerCache;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.SerializerCache;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SerializersCacheKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SerializerCache f79215a = CachingKt.createCache(new oc.l() { // from class: kotlinx.serialization.p
        @Override // oc.l
        public final Object invoke(Object obj) {
            return SerializersCacheKt.k((KClass) obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SerializerCache f79216b = CachingKt.createCache(new oc.l() { // from class: kotlinx.serialization.q
        @Override // oc.l
        public final Object invoke(Object obj) {
            return SerializersCacheKt.l((KClass) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ParametrizedSerializerCache f79217c = CachingKt.createParametrizedCache(new oc.p() { // from class: kotlinx.serialization.r
        @Override // oc.p
        public final Object invoke(Object obj, Object obj2) {
            return SerializersCacheKt.g((KClass) obj, (List) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ParametrizedSerializerCache f79218d = CachingKt.createParametrizedCache(new oc.p() { // from class: kotlinx.serialization.s
        @Override // oc.p
        public final Object invoke(Object obj, Object obj2) {
            return SerializersCacheKt.i((KClass) obj, (List) obj2);
        }
    });

    @Nullable
    public static final KSerializer findCachedSerializer(@NotNull KClass<Object> clazz, boolean z10) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (z10) {
            return f79216b.get(clazz);
        }
        KSerializer kSerializer = f79215a.get(clazz);
        if (kSerializer != null) {
            return kSerializer;
        }
        return null;
    }

    @NotNull
    public static final Object findParametrizedCachedSerializer(@NotNull KClass<Object> clazz, @NotNull List<? extends KType> types, boolean z10) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        return !z10 ? f79217c.mo8888getgIAlus(clazz, types) : f79218d.mo8888getgIAlus(clazz, types);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer g(KClass clazz, final List types) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        List<KSerializer> listSerializersForParameters = SerializersKt.serializersForParameters(SerializersModuleBuildersKt.EmptySerializersModule(), types, true);
        Intrinsics.checkNotNull(listSerializersForParameters);
        return SerializersKt.parametrizedSerializerOrNull(clazz, listSerializersForParameters, new oc.a() { // from class: kotlinx.serialization.t
            @Override // oc.a
            public final Object invoke() {
                return SerializersCacheKt.h(types);
            }
        });
    }

    @NotNull
    public static final SerializerCache<? extends Object> getSERIALIZERS_CACHE() {
        return f79215a;
    }

    public static /* synthetic */ void getSERIALIZERS_CACHE$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClassifier h(List list) {
        return ((KType) list.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer i(KClass clazz, final List types) {
        KSerializer nullable;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(types, "types");
        List<KSerializer> listSerializersForParameters = SerializersKt.serializersForParameters(SerializersModuleBuildersKt.EmptySerializersModule(), types, true);
        Intrinsics.checkNotNull(listSerializersForParameters);
        KSerializer kSerializerParametrizedSerializerOrNull = SerializersKt.parametrizedSerializerOrNull(clazz, listSerializersForParameters, new oc.a() { // from class: kotlinx.serialization.u
            @Override // oc.a
            public final Object invoke() {
                return SerializersCacheKt.j(types);
            }
        });
        if (kSerializerParametrizedSerializerOrNull == null || (nullable = BuiltinSerializersKt.getNullable(kSerializerParametrizedSerializerOrNull)) == null) {
            return null;
        }
        return nullable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClassifier j(List list) {
        return ((KType) list.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer k(KClass it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KSerializer kSerializerSerializerOrNull = SerializersKt.serializerOrNull(it);
        if (kSerializerSerializerOrNull != null) {
            return kSerializerSerializerOrNull;
        }
        if (PlatformKt.isInterface(it)) {
            return new h(it);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer l(KClass it) {
        KSerializer nullable;
        Intrinsics.checkNotNullParameter(it, "it");
        KSerializer kSerializerSerializerOrNull = SerializersKt.serializerOrNull(it);
        if (kSerializerSerializerOrNull == null) {
            kSerializerSerializerOrNull = PlatformKt.isInterface(it) ? new h(it) : null;
        }
        if (kSerializerSerializerOrNull == null || (nullable = BuiltinSerializersKt.getNullable(kSerializerSerializerOrNull)) == null) {
            return null;
        }
        return nullable;
    }

    @Nullable
    public static final h polymorphicIfInterface(@NotNull KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        if (PlatformKt.isInterface(kClass)) {
            return new h(kClass);
        }
        return null;
    }
}
