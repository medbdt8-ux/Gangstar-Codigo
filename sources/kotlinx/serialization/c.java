package kotlinx.serialization;

import cd.g;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.internal.t1;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KClass f79220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KSerializer f79221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f79222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SerialDescriptor f79223d;

    public c(@NotNull KClass<Object> serializableClass, @Nullable KSerializer kSerializer, @NotNull KSerializer[] typeArgumentsSerializers) {
        Intrinsics.checkNotNullParameter(serializableClass, "serializableClass");
        Intrinsics.checkNotNullParameter(typeArgumentsSerializers, "typeArgumentsSerializers");
        this.f79220a = serializableClass;
        this.f79221b = kSerializer;
        this.f79222c = kotlin.collections.n.asList(typeArgumentsSerializers);
        this.f79223d = ContextAwareKt.withContext(SerialDescriptorsKt.buildSerialDescriptor("kotlinx.serialization.ContextualSerializer", g.a.f5293a, new SerialDescriptor[0], new oc.l() { // from class: kotlinx.serialization.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return c.b(this.f79219a, (ClassSerialDescriptorBuilder) obj);
            }
        }), serializableClass);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(c cVar, ClassSerialDescriptorBuilder buildSerialDescriptor) {
        SerialDescriptor descriptor;
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        KSerializer kSerializer = cVar.f79221b;
        List<Annotation> annotations = (kSerializer == null || (descriptor = kSerializer.getDescriptor()) == null) ? null : descriptor.getAnnotations();
        if (annotations == null) {
            annotations = b0.emptyList();
        }
        buildSerialDescriptor.setAnnotations(annotations);
        return kotlin.m.f77947a;
    }

    private final KSerializer c(SerializersModule serializersModule) {
        KSerializer contextual = serializersModule.getContextual(this.f79220a, this.f79222c);
        if (contextual != null || (contextual = this.f79221b) != null) {
            return contextual;
        }
        Platform_commonKt.serializerNotRegistered(this.f79220a);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public Object deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.decodeSerializableValue(c(decoder.getSerializersModule()));
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f79223d;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.encodeSerializableValue(c(encoder.getSerializersModule()), value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@NotNull KClass<Object> serializableClass) {
        this(serializableClass, null, t1.f79394a);
        Intrinsics.checkNotNullParameter(serializableClass, "serializableClass");
    }
}
