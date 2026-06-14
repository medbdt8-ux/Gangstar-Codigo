package ed;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.modules.SerializersModuleBuilder;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KClass f54651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KSerializer f54652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f54653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f54654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l f54655e;

    public a(@NotNull KClass<Object> baseClass, @Nullable KSerializer kSerializer) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.f54651a = baseClass;
        this.f54652b = kSerializer;
        this.f54653c = new ArrayList();
    }

    public final void buildTo(@NotNull SerializersModuleBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        KSerializer kSerializer = this.f54652b;
        if (kSerializer != null) {
            KClass kClass = this.f54651a;
            SerializersModuleBuilder.registerPolymorphicSerializer$default(builder, kClass, kClass, kSerializer, false, 8, null);
        }
        for (Pair pair : this.f54653c) {
            KClass kClass2 = (KClass) pair.component1();
            KSerializer kSerializer2 = (KSerializer) pair.component2();
            KClass kClass3 = this.f54651a;
            Intrinsics.checkNotNull(kClass2, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>");
            Intrinsics.checkNotNull(kSerializer2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            SerializersModuleBuilder.registerPolymorphicSerializer$default(builder, kClass3, kClass2, kSerializer2, false, 8, null);
        }
        l lVar = this.f54654d;
        if (lVar != null) {
            builder.registerDefaultPolymorphicSerializer(this.f54651a, lVar, false);
        }
        l lVar2 = this.f54655e;
        if (lVar2 != null) {
            builder.registerDefaultPolymorphicDeserializer(this.f54651a, lVar2, false);
        }
    }

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public final void m7943default(@NotNull l defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
        defaultDeserializer(defaultSerializerProvider);
    }

    public final void defaultDeserializer(@NotNull l defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
        if (this.f54655e == null) {
            this.f54655e = defaultDeserializerProvider;
            return;
        }
        throw new IllegalArgumentException(("Default deserializer provider is already registered for class " + this.f54651a + ": " + this.f54655e).toString());
    }

    public final <T> void subclass(@NotNull KClass<T> subclass, @NotNull KSerializer serializer) {
        Intrinsics.checkNotNullParameter(subclass, "subclass");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f54653c.add(TuplesKt.to(subclass, serializer));
    }

    public /* synthetic */ a(KClass kClass, KSerializer kSerializer, int i10, kotlin.jvm.internal.l lVar) {
        this(kClass, (i10 & 2) != 0 ? null : kSerializer);
    }
}
