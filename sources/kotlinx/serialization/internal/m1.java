package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.b;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m1 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f79354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f79355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.f f79356c;

    public m1(@NotNull final String serialName, @NotNull Object objectInstance) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        this.f79354a = objectInstance;
        this.f79355b = kotlin.collections.b0.emptyList();
        this.f79356c = kotlin.g.lazy(LazyThreadSafetyMode.f77505b, new oc.a() { // from class: kotlinx.serialization.internal.k1
            @Override // oc.a
            public final Object invoke() {
                return m1.c(serialName, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SerialDescriptor c(String str, final m1 m1Var) {
        return SerialDescriptorsKt.buildSerialDescriptor(str, b.d.f79244a, new SerialDescriptor[0], new oc.l() { // from class: kotlinx.serialization.internal.l1
            @Override // oc.l
            public final Object invoke(Object obj) {
                return m1.d(this.f79349a, (ClassSerialDescriptorBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(m1 m1Var, ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        buildSerialDescriptor.setAnnotations(m1Var.f79355b);
        return kotlin.m.f77947a;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public Object deserialize(@NotNull Decoder decoder) {
        int iDecodeElementIndex;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
        if (compositeDecoderBeginStructure.decodeSequentially() || (iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor())) == -1) {
            kotlin.m mVar = kotlin.m.f77947a;
            compositeDecoderBeginStructure.endStructure(descriptor);
            return this.f79354a;
        }
        throw new SerializationException("Unexpected index " + iDecodeElementIndex);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f79356c.getValue();
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.beginStructure(getDescriptor()).endStructure(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m1(@NotNull String serialName, @NotNull Object objectInstance, @NotNull Annotation[] classAnnotations) {
        this(serialName, objectInstance);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this.f79355b = kotlin.collections.n.asList(classAnnotations);
    }
}
