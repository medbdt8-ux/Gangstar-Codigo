package kotlinx.serialization.json.internal;

import cd.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.b;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.modules.SerializersModuleCollector;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k0 implements SerializersModuleCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f79579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f79580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f79581c;

    public k0(@NotNull JsonConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f79579a = configuration.getClassDiscriminator();
        this.f79580b = configuration.getUseArrayPolymorphism();
        this.f79581c = configuration.getClassDiscriminatorMode() != ClassDiscriminatorMode.f79439a;
    }

    private final void c(SerialDescriptor serialDescriptor, KClass kClass) {
        int elementsCount = serialDescriptor.getElementsCount();
        for (int i10 = 0; i10 < elementsCount; i10++) {
            String elementName = serialDescriptor.getElementName(i10);
            if (Intrinsics.areEqual(elementName, this.f79579a)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + kClass + " has property '" + elementName + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    private final void d(SerialDescriptor serialDescriptor, KClass kClass) {
        cd.g kind = serialDescriptor.getKind();
        if ((kind instanceof cd.a) || Intrinsics.areEqual(kind, g.a.f5293a)) {
            throw new IllegalArgumentException("Serializer for " + kClass.getSimpleName() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        }
        if (!this.f79580b && this.f79581c) {
            if (Intrinsics.areEqual(kind, b.C1073b.f79242a) || Intrinsics.areEqual(kind, b.c.f79243a) || (kind instanceof cd.b) || (kind instanceof g.b)) {
                throw new IllegalArgumentException("Serializer for " + kClass.getSimpleName() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
            }
        }
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public /* bridge */ /* synthetic */ void contextual(@NotNull KClass kClass, @NotNull KSerializer kSerializer) {
        super.contextual(kClass, kSerializer);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <Base, Sub extends Base> void polymorphic(@NotNull KClass<Base> baseClass, @NotNull KClass<Sub> actualClass, @NotNull KSerializer actualSerializer) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(actualClass, "actualClass");
        Intrinsics.checkNotNullParameter(actualSerializer, "actualSerializer");
        SerialDescriptor descriptor = actualSerializer.getDescriptor();
        d(descriptor, actualClass);
        if (this.f79580b || !this.f79581c) {
            return;
        }
        c(descriptor, actualClass);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public /* bridge */ /* synthetic */ void polymorphicDefault(@NotNull KClass kClass, @NotNull oc.l lVar) {
        super.polymorphicDefault(kClass, lVar);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <Base> void polymorphicDefaultDeserializer(@NotNull KClass<Base> baseClass, @NotNull oc.l defaultDeserializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultDeserializerProvider, "defaultDeserializerProvider");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <Base> void polymorphicDefaultSerializer(@NotNull KClass<Base> baseClass, @NotNull oc.l defaultSerializerProvider) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(defaultSerializerProvider, "defaultSerializerProvider");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public <T> void contextual(@NotNull KClass<T> kClass, @NotNull oc.l provider) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
