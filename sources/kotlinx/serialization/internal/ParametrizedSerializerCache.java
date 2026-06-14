package kotlinx.serialization.internal;

import java.util.List;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface ParametrizedSerializerCache<T> {

    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: get-gIAlu-s$default, reason: not valid java name */
    static /* synthetic */ Object m8887getgIAlus$default(ParametrizedSerializerCache parametrizedSerializerCache, KClass kClass, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get-gIAlu-s");
        }
        if ((i10 & 2) != 0) {
            list = kotlin.collections.b0.emptyList();
        }
        return parametrizedSerializerCache.mo8888getgIAlus(kClass, list);
    }

    @NotNull
    /* JADX INFO: renamed from: get-gIAlu-s, reason: not valid java name */
    Object mo8888getgIAlus(@NotNull KClass<Object> kClass, @NotNull List<? extends KType> list);
}
