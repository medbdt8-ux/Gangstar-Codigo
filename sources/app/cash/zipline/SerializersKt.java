package app.cash.zipline;

import app.cash.zipline.internal.bridge.f0;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SerializersKt {
    @NotNull
    public static final <T extends ZiplineService> KSerializer ziplineServiceSerializer(@NotNull f0 ziplineServiceAdapter) {
        Intrinsics.checkNotNullParameter(ziplineServiceAdapter, "ziplineServiceAdapter");
        return ziplineServiceAdapter;
    }

    public static /* synthetic */ KSerializer ziplineServiceSerializer$default(KClass kClass, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = b0.emptyList();
        }
        return ziplineServiceSerializer(kClass, list);
    }

    @NotNull
    public static final <T extends ZiplineService> KSerializer ziplineServiceSerializer() {
        throw new IllegalStateException("unexpected call to ziplineServiceSerializer(): is the Zipline plugin configured?");
    }

    @NotNull
    public static final <T extends ZiplineService> KSerializer ziplineServiceSerializer(@NotNull KClass<?> kClass, @NotNull List<? extends KSerializer> typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        throw new IllegalStateException("unexpected call to ziplineServiceSerializer(): is the Zipline plugin configured?");
    }
}
