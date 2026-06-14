package kotlinx.serialization;

import cd.a;
import cd.g;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h extends AbstractPolymorphicSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KClass f79249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f79250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.f f79251c;

    public h(@NotNull KClass<Object> baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        this.f79249a = baseClass;
        this.f79250b = b0.emptyList();
        this.f79251c = kotlin.g.lazy(LazyThreadSafetyMode.f77505b, new oc.a() { // from class: kotlinx.serialization.f
            @Override // oc.a
            public final Object invoke() {
                return h.d(this.f79247a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor d(final h hVar) {
        return ContextAwareKt.withContext(SerialDescriptorsKt.buildSerialDescriptor("kotlinx.serialization.Polymorphic", a.C0119a.f5269a, new SerialDescriptor[0], new oc.l() { // from class: kotlinx.serialization.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return h.e(this.f79248a, (ClassSerialDescriptorBuilder) obj);
            }
        }), hVar.getBaseClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m e(h hVar, ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "type", BuiltinSerializersKt.serializer(kotlin.jvm.internal.r.f77944a).getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "value", SerialDescriptorsKt.buildSerialDescriptor$default("kotlinx.serialization.Polymorphic<" + hVar.getBaseClass().getSimpleName() + '>', g.a.f5293a, new SerialDescriptor[0], null, 8, null), null, false, 12, null);
        buildSerialDescriptor.setAnnotations(hVar.f79250b);
        return kotlin.m.f77947a;
    }

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
    @NotNull
    public KClass<Object> getBaseClass() {
        return this.f79249a;
    }

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f79251c.getValue();
    }

    @NotNull
    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + getBaseClass() + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull KClass<Object> baseClass, @NotNull Annotation[] classAnnotations) {
        this(baseClass);
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this.f79250b = kotlin.collections.n.asList(classAnnotations);
    }
}
