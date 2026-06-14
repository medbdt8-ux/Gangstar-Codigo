package kotlinx.serialization.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class t implements SerializerCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.l f79392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f79393b;

    public t(@NotNull oc.l compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f79392a = compute;
        this.f79393b = new ConcurrentHashMap();
    }

    @Override // kotlinx.serialization.internal.SerializerCache
    @Nullable
    public KSerializer get(@NotNull KClass<Object> key) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f79393b;
        Class javaClass = JvmClassMappingKt.getJavaClass((KClass) key);
        Object jVar = concurrentHashMap.get(javaClass);
        if (jVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(javaClass, (jVar = new j((KSerializer) this.f79392a.invoke(key))))) != null) {
            jVar = objPutIfAbsent;
        }
        return ((j) jVar).f79334a;
    }

    @Override // kotlinx.serialization.internal.SerializerCache
    public boolean isStored(@NotNull KClass<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f79393b.containsKey(JvmClassMappingKt.getJavaClass((KClass) key));
    }
}
