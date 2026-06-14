package app.cash.zipline.internal.bridge;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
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
public final class SerializableZiplineFunction implements g.e {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4762c;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4763a;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            f4763a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("app.cash.zipline.internal.bridge.SerializableZiplineFunction", aVar, 3);
            pluginGeneratedSerialDescriptor.addElement("id", false);
            pluginGeneratedSerialDescriptor.addElement(InAppPurchaseMetaData.KEY_SIGNATURE, false);
            pluginGeneratedSerialDescriptor.addElement("isSuspending", false);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            d2 d2Var = d2.f79301a;
            return new KSerializer[]{d2Var, d2Var, kotlinx.serialization.internal.f.f79309a};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public final SerializableZiplineFunction deserialize(@NotNull Decoder decoder) {
            String str;
            boolean zDecodeBooleanElement;
            String str2;
            int i10;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                str = strDecodeStringElement;
                zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                str2 = strDecodeStringElement2;
                i10 = 7;
            } else {
                String strDecodeStringElement3 = null;
                String strDecodeStringElement4 = null;
                boolean z10 = true;
                boolean zDecodeBooleanElement2 = false;
                int i11 = 0;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    if (iDecodeElementIndex == -1) {
                        z10 = false;
                    } else if (iDecodeElementIndex == 0) {
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i11 |= 1;
                    } else if (iDecodeElementIndex == 1) {
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i11 |= 2;
                    } else {
                        if (iDecodeElementIndex != 2) {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                        i11 |= 4;
                    }
                }
                str = strDecodeStringElement3;
                zDecodeBooleanElement = zDecodeBooleanElement2;
                str2 = strDecodeStringElement4;
                i10 = i11;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new SerializableZiplineFunction(i10, str, str2, zDecodeBooleanElement, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public final void serialize(@NotNull Encoder encoder, @NotNull SerializableZiplineFunction value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            SerializableZiplineFunction.write$Self$zipline_release(value, compositeEncoderBeginStructure, serialDescriptor);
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
            return a.f4763a;
        }

        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    public /* synthetic */ SerializableZiplineFunction(int i10, String str, String str2, boolean z10, z1 z1Var) {
        if (7 != (i10 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 7, a.f4763a.getDescriptor());
        }
        this.f4760a = str;
        this.f4761b = str2;
        this.f4762c = z10;
    }

    public static final /* synthetic */ void write$Self$zipline_release(SerializableZiplineFunction serializableZiplineFunction, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.encodeStringElement(serialDescriptor, 0, serializableZiplineFunction.getId());
        compositeEncoder.encodeStringElement(serialDescriptor, 1, serializableZiplineFunction.getSignature());
        compositeEncoder.encodeBooleanElement(serialDescriptor, 2, serializableZiplineFunction.isSuspending());
    }

    @Override // g.e
    @NotNull
    public String getId() {
        return this.f4760a;
    }

    @Override // g.e
    @NotNull
    public String getSignature() {
        return this.f4761b;
    }

    @Override // g.e
    public boolean isClose() {
        return Intrinsics.areEqual(getSignature(), "fun close(): kotlin.Unit");
    }

    @Override // g.e
    public boolean isSuspending() {
        return this.f4762c;
    }

    public SerializableZiplineFunction(@NotNull String id2, @NotNull String signature, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f4760a = id2;
        this.f4761b = signature;
        this.f4762c = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SerializableZiplineFunction(@NotNull g.e function) {
        this(function.getId(), function.getSignature(), function.isSuspending());
        Intrinsics.checkNotNullParameter(function, "function");
    }
}
