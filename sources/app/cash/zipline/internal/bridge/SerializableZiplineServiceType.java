package app.cash.zipline.internal.bridge;

import app.cash.zipline.internal.bridge.SerializableZiplineFunction;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.n
public final class SerializableZiplineServiceType implements g.k {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final KSerializer[] f4764c = {null, new kotlinx.serialization.internal.c(SerializableZiplineFunction.a.f4763a)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4766b;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4767a;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            f4767a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("app.cash.zipline.internal.bridge.SerializableZiplineServiceType", aVar, 2);
            pluginGeneratedSerialDescriptor.addElement("name", false);
            pluginGeneratedSerialDescriptor.addElement("functions", false);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{d2.f79301a, SerializableZiplineServiceType.f4764c[1]};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public final SerializableZiplineServiceType deserialize(@NotNull Decoder decoder) {
            List list;
            String strDecodeStringElement;
            int i10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = SerializableZiplineServiceType.f4764c;
            z1 z1Var = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], null);
                i10 = 3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                List list2 = null;
                String strDecodeStringElement2 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i11 |= 1;
                    } else {
                        if (iDecodeElementIndex != 1) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], list2);
                        i11 |= 2;
                    }
                }
                list = list2;
                strDecodeStringElement = strDecodeStringElement2;
                i10 = i11;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new SerializableZiplineServiceType(i10, strDecodeStringElement, list, z1Var);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public final void serialize(@NotNull Encoder encoder, @NotNull SerializableZiplineServiceType value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            SerializableZiplineServiceType.write$Self$zipline_release(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        }
    }

    public static final class b {
        private b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f4767a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public static final class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(((SerializableZiplineFunction) obj).getSignature(), ((SerializableZiplineFunction) obj2).getSignature());
        }
    }

    public /* synthetic */ SerializableZiplineServiceType(int i10, String str, List list, z1 z1Var) {
        if (3 != (i10 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 3, a.f4767a.getDescriptor());
        }
        this.f4765a = str;
        this.f4766b = list;
    }

    public static final /* synthetic */ void write$Self$zipline_release(SerializableZiplineServiceType serializableZiplineServiceType, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = f4764c;
        compositeEncoder.encodeStringElement(serialDescriptor, 0, serializableZiplineServiceType.getName());
        compositeEncoder.encodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], serializableZiplineServiceType.getFunctions());
    }

    @Override // g.k
    @NotNull
    public List<SerializableZiplineFunction> getFunctions() {
        return this.f4766b;
    }

    @Override // g.k
    @NotNull
    public String getName() {
        return this.f4765a;
    }

    public SerializableZiplineServiceType(@NotNull String name, @NotNull List<SerializableZiplineFunction> functions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(functions, "functions");
        this.f4765a = name;
        this.f4766b = functions;
    }

    public SerializableZiplineServiceType(@NotNull g.k type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String name = type.getName();
        List<g.e> functions = type.getFunctions();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(functions, 10));
        Iterator<T> it = functions.iterator();
        while (it.hasNext()) {
            arrayList.add(new SerializableZiplineFunction((g.e) it.next()));
        }
        this(name, kotlin.collections.b0.sortedWith(arrayList, new c()));
    }
}
