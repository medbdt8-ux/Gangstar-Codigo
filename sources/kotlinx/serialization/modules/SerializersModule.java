package kotlinx.serialization.modules;

import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.d;
import kotlinx.serialization.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SerializersModule {
    public /* synthetic */ SerializersModule(l lVar) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KSerializer getContextual$default(SerializersModule serializersModule, KClass kClass, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i10 & 2) != 0) {
            list = b0.emptyList();
        }
        return serializersModule.getContextual(kClass, list);
    }

    public static /* synthetic */ void getHasInterfaceContextualSerializers$kotlinx_serialization_core$annotations() {
    }

    public abstract void dumpTo(@NotNull SerializersModuleCollector serializersModuleCollector);

    public final /* synthetic */ KSerializer getContextual(KClass kclass) {
        Intrinsics.checkNotNullParameter(kclass, "kclass");
        return getContextual(kclass, b0.emptyList());
    }

    @Nullable
    public abstract <T> KSerializer getContextual(@NotNull KClass<T> kClass, @NotNull List<? extends KSerializer> list);

    public abstract boolean getHasInterfaceContextualSerializers$kotlinx_serialization_core();

    @Nullable
    public abstract <T> d getPolymorphic(@NotNull KClass<? super T> kClass, @Nullable String str);

    @Nullable
    public abstract <T> o getPolymorphic(@NotNull KClass<? super T> kClass, @NotNull T t10);

    private SerializersModule() {
    }
}
