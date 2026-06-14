package com.vungle.ads.internal.model;

import com.ironsource.N6;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.f;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.y0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@n
public final class DeviceNode {

    @NotNull
    public static final b Companion = new b(null);

    @Nullable
    private final String carrier;

    @Nullable
    private VungleExt ext;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f54132h;

    @Nullable
    private String ifa;

    @Nullable
    private Integer lmt;

    @NotNull
    private final String make;

    @NotNull
    private final String model;

    @NotNull
    private final String os;

    @NotNull
    private final String osv;

    /* JADX INFO: renamed from: ua, reason: collision with root package name */
    @Nullable
    private String f54133ua;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f54134w;

    @n
    public static final class VungleExt {

        @NotNull
        public static final b Companion = new b(null);

        @Nullable
        private String amazonAdvertisingId;

        @Nullable
        private String appSetId;

        @Nullable
        private Integer appSetIdScope;
        private float batteryLevel;
        private int batterySaverEnabled;

        @Nullable
        private String batteryState;

        @Nullable
        private String connectionType;

        @Nullable
        private String connectionTypeDetail;

        @Nullable
        private String gaid;
        private boolean isGooglePlayServicesAvailable;
        private boolean isSideloadEnabled;
        private boolean isTv;

        @Nullable
        private String language;

        @Nullable
        private String locale;

        @Nullable
        private Long obt;

        @Nullable
        private Long oit;

        @Nullable
        private Long ort;
        private int sdCardAvailable;

        @Nullable
        private Long sit;
        private int soundEnabled;

        @Nullable
        private String timeZone;
        private float volumeLevel;

        public static final class a implements GeneratedSerializer {

            @NotNull
            public static final a INSTANCE;
            public static final /* synthetic */ SerialDescriptor descriptor;

            static {
                a aVar = new a();
                INSTANCE = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode.VungleExt", aVar, 22);
                pluginGeneratedSerialDescriptor.addElement("is_google_play_services_available", true);
                pluginGeneratedSerialDescriptor.addElement("app_set_id", true);
                pluginGeneratedSerialDescriptor.addElement("app_set_id_scope", true);
                pluginGeneratedSerialDescriptor.addElement("battery_level", true);
                pluginGeneratedSerialDescriptor.addElement("battery_state", true);
                pluginGeneratedSerialDescriptor.addElement("battery_saver_enabled", true);
                pluginGeneratedSerialDescriptor.addElement("connection_type", true);
                pluginGeneratedSerialDescriptor.addElement("connection_type_detail", true);
                pluginGeneratedSerialDescriptor.addElement("locale", true);
                pluginGeneratedSerialDescriptor.addElement("language", true);
                pluginGeneratedSerialDescriptor.addElement("time_zone", true);
                pluginGeneratedSerialDescriptor.addElement("volume_level", true);
                pluginGeneratedSerialDescriptor.addElement("sound_enabled", true);
                pluginGeneratedSerialDescriptor.addElement("is_tv", true);
                pluginGeneratedSerialDescriptor.addElement("sd_card_available", true);
                pluginGeneratedSerialDescriptor.addElement("is_sideload_enabled", true);
                pluginGeneratedSerialDescriptor.addElement(N6.V0, true);
                pluginGeneratedSerialDescriptor.addElement("amazon_advertising_id", true);
                pluginGeneratedSerialDescriptor.addElement("sit", true);
                pluginGeneratedSerialDescriptor.addElement("oit", true);
                pluginGeneratedSerialDescriptor.addElement("ort", true);
                pluginGeneratedSerialDescriptor.addElement("obt", true);
                descriptor = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public KSerializer[] childSerializers() {
                d2 d2Var = d2.f79301a;
                KSerializer nullable = BuiltinSerializersKt.getNullable(d2Var);
                o0 o0Var = o0.f79366a;
                KSerializer nullable2 = BuiltinSerializersKt.getNullable(o0Var);
                KSerializer nullable3 = BuiltinSerializersKt.getNullable(d2Var);
                KSerializer nullable4 = BuiltinSerializersKt.getNullable(d2Var);
                KSerializer nullable5 = BuiltinSerializersKt.getNullable(d2Var);
                KSerializer nullable6 = BuiltinSerializersKt.getNullable(d2Var);
                KSerializer nullable7 = BuiltinSerializersKt.getNullable(d2Var);
                KSerializer nullable8 = BuiltinSerializersKt.getNullable(d2Var);
                KSerializer nullable9 = BuiltinSerializersKt.getNullable(d2Var);
                KSerializer nullable10 = BuiltinSerializersKt.getNullable(d2Var);
                y0 y0Var = y0.f79425a;
                KSerializer nullable11 = BuiltinSerializersKt.getNullable(y0Var);
                KSerializer nullable12 = BuiltinSerializersKt.getNullable(y0Var);
                KSerializer nullable13 = BuiltinSerializersKt.getNullable(y0Var);
                KSerializer nullable14 = BuiltinSerializersKt.getNullable(y0Var);
                f fVar = f.f79309a;
                g0 g0Var = g0.f79317a;
                return new KSerializer[]{fVar, nullable, nullable2, g0Var, nullable3, o0Var, nullable4, nullable5, nullable6, nullable7, nullable8, g0Var, o0Var, fVar, o0Var, fVar, nullable9, nullable10, nullable11, nullable12, nullable13, nullable14};
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
            @NotNull
            public VungleExt deserialize(@NotNull Decoder decoder) {
                Object objDecodeNullableSerializableElement;
                Object objDecodeNullableSerializableElement2;
                Object obj;
                Object obj2;
                int i10;
                Object objDecodeNullableSerializableElement3;
                Object obj3;
                Object objDecodeNullableSerializableElement4;
                Object objDecodeNullableSerializableElement5;
                Object objDecodeNullableSerializableElement6;
                boolean z10;
                float f10;
                Object objDecodeNullableSerializableElement7;
                Object objDecodeNullableSerializableElement8;
                int i11;
                boolean z11;
                boolean z12;
                int i12;
                int i13;
                float f11;
                Object objDecodeNullableSerializableElement9;
                Object objDecodeNullableSerializableElement10;
                Object objDecodeNullableSerializableElement11;
                Object obj4;
                int i14;
                Object obj5;
                Object obj6;
                Object obj7;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                SerialDescriptor descriptor2 = getDescriptor();
                CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
                int i15 = 0;
                if (compositeDecoderBeginStructure.decodeSequentially()) {
                    boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 0);
                    d2 d2Var = d2.f79301a;
                    Object objDecodeNullableSerializableElement12 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, d2Var, null);
                    objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, o0.f79366a, null);
                    float fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 3);
                    objDecodeNullableSerializableElement11 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, d2Var, null);
                    int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                    objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, d2Var, null);
                    objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, d2Var, null);
                    objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, d2Var, null);
                    objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, d2Var, null);
                    objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, d2Var, null);
                    float fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 11);
                    int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 12);
                    boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 13);
                    int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 14);
                    boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 15);
                    obj2 = objDecodeNullableSerializableElement12;
                    Object objDecodeNullableSerializableElement13 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 16, d2Var, null);
                    Object objDecodeNullableSerializableElement14 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 17, d2Var, null);
                    y0 y0Var = y0.f79425a;
                    obj3 = objDecodeNullableSerializableElement14;
                    objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 18, y0Var, null);
                    Object objDecodeNullableSerializableElement15 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 19, y0Var, null);
                    objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 20, y0Var, null);
                    f10 = fDecodeFloatElement;
                    i10 = 4194303;
                    i11 = iDecodeIntElement2;
                    i13 = iDecodeIntElement;
                    f11 = fDecodeFloatElement2;
                    z10 = zDecodeBooleanElement3;
                    i12 = iDecodeIntElement3;
                    z12 = zDecodeBooleanElement2;
                    z11 = zDecodeBooleanElement;
                    objDecodeNullableSerializableElement = objDecodeNullableSerializableElement15;
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 21, y0Var, null);
                    obj = objDecodeNullableSerializableElement13;
                } else {
                    objDecodeNullableSerializableElement = null;
                    boolean z13 = true;
                    Object objDecodeNullableSerializableElement16 = null;
                    Object objDecodeNullableSerializableElement17 = null;
                    Object objDecodeNullableSerializableElement18 = null;
                    Object objDecodeNullableSerializableElement19 = null;
                    Object objDecodeNullableSerializableElement20 = null;
                    objDecodeNullableSerializableElement2 = null;
                    Object objDecodeNullableSerializableElement21 = null;
                    Object objDecodeNullableSerializableElement22 = null;
                    Object objDecodeNullableSerializableElement23 = null;
                    Object objDecodeNullableSerializableElement24 = null;
                    Object objDecodeNullableSerializableElement25 = null;
                    Object objDecodeNullableSerializableElement26 = null;
                    boolean zDecodeBooleanElement4 = false;
                    int iDecodeIntElement4 = 0;
                    boolean zDecodeBooleanElement5 = false;
                    boolean zDecodeBooleanElement6 = false;
                    int iDecodeIntElement5 = 0;
                    int iDecodeIntElement6 = 0;
                    float fDecodeFloatElement3 = 0.0f;
                    float fDecodeFloatElement4 = 0.0f;
                    Object objDecodeNullableSerializableElement27 = null;
                    while (z13) {
                        Object obj8 = objDecodeNullableSerializableElement16;
                        int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                        switch (iDecodeElementIndex) {
                            case -1:
                                obj5 = objDecodeNullableSerializableElement20;
                                obj6 = objDecodeNullableSerializableElement26;
                                z13 = false;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement26 = obj6;
                                objDecodeNullableSerializableElement20 = obj5;
                                break;
                            case 0:
                                obj5 = objDecodeNullableSerializableElement20;
                                obj6 = objDecodeNullableSerializableElement26;
                                zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 0);
                                i15 |= 1;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement17 = objDecodeNullableSerializableElement17;
                                objDecodeNullableSerializableElement26 = obj6;
                                objDecodeNullableSerializableElement20 = obj5;
                                break;
                            case 1:
                                i15 |= 2;
                                objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement17 = objDecodeNullableSerializableElement17;
                                objDecodeNullableSerializableElement26 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, d2.f79301a, objDecodeNullableSerializableElement26);
                                objDecodeNullableSerializableElement16 = obj8;
                                break;
                            case 2:
                                objDecodeNullableSerializableElement16 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, o0.f79366a, obj8);
                                i15 |= 4;
                                objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement17 = objDecodeNullableSerializableElement17;
                                break;
                            case 3:
                                obj7 = objDecodeNullableSerializableElement17;
                                fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 3);
                                i15 |= 8;
                                objDecodeNullableSerializableElement20 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement17 = obj7;
                                objDecodeNullableSerializableElement16 = obj8;
                                break;
                            case 4:
                                obj7 = objDecodeNullableSerializableElement17;
                                i15 |= 16;
                                objDecodeNullableSerializableElement20 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, d2.f79301a, objDecodeNullableSerializableElement20);
                                objDecodeNullableSerializableElement17 = obj7;
                                objDecodeNullableSerializableElement16 = obj8;
                                break;
                            case 5:
                                obj4 = objDecodeNullableSerializableElement20;
                                iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                                i15 |= 32;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 6:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement17 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, d2.f79301a, objDecodeNullableSerializableElement17);
                                i15 |= 64;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 7:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement18 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, d2.f79301a, objDecodeNullableSerializableElement18);
                                i15 |= 128;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 8:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement25 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, d2.f79301a, objDecodeNullableSerializableElement25);
                                i15 |= 256;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 9:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement24 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, d2.f79301a, objDecodeNullableSerializableElement24);
                                i15 |= 512;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 10:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement23 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, d2.f79301a, objDecodeNullableSerializableElement23);
                                i15 |= 1024;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 11:
                                obj4 = objDecodeNullableSerializableElement20;
                                fDecodeFloatElement4 = compositeDecoderBeginStructure.decodeFloatElement(descriptor2, 11);
                                i15 |= 2048;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 12:
                                obj4 = objDecodeNullableSerializableElement20;
                                iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 12);
                                i15 |= 4096;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 13:
                                obj4 = objDecodeNullableSerializableElement20;
                                zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 13);
                                i15 |= 8192;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 14:
                                obj4 = objDecodeNullableSerializableElement20;
                                iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 14);
                                i15 |= 16384;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 15:
                                obj4 = objDecodeNullableSerializableElement20;
                                zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(descriptor2, 15);
                                i15 |= 32768;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 16:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement19 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 16, d2.f79301a, objDecodeNullableSerializableElement19);
                                i14 = 65536;
                                i15 |= i14;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 17:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement22 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 17, d2.f79301a, objDecodeNullableSerializableElement22);
                                i14 = 131072;
                                i15 |= i14;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 18:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement21 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 18, y0.f79425a, objDecodeNullableSerializableElement21);
                                i14 = 262144;
                                i15 |= i14;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 19:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 19, y0.f79425a, objDecodeNullableSerializableElement);
                                i14 = 524288;
                                i15 |= i14;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 20:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement27 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 20, y0.f79425a, objDecodeNullableSerializableElement27);
                                i14 = 1048576;
                                i15 |= i14;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            case 21:
                                obj4 = objDecodeNullableSerializableElement20;
                                objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 21, y0.f79425a, objDecodeNullableSerializableElement2);
                                i14 = 2097152;
                                i15 |= i14;
                                objDecodeNullableSerializableElement16 = obj8;
                                objDecodeNullableSerializableElement20 = obj4;
                                break;
                            default:
                                throw new UnknownFieldException(iDecodeElementIndex);
                        }
                    }
                    Object obj9 = objDecodeNullableSerializableElement20;
                    Object obj10 = objDecodeNullableSerializableElement26;
                    Object obj11 = objDecodeNullableSerializableElement16;
                    obj = objDecodeNullableSerializableElement19;
                    obj2 = obj10;
                    i10 = i15;
                    objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement21;
                    obj3 = objDecodeNullableSerializableElement22;
                    objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement23;
                    objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement24;
                    objDecodeNullableSerializableElement6 = objDecodeNullableSerializableElement25;
                    z10 = zDecodeBooleanElement4;
                    f10 = fDecodeFloatElement3;
                    objDecodeNullableSerializableElement7 = obj11;
                    objDecodeNullableSerializableElement8 = objDecodeNullableSerializableElement17;
                    i11 = iDecodeIntElement4;
                    z11 = zDecodeBooleanElement5;
                    z12 = zDecodeBooleanElement6;
                    i12 = iDecodeIntElement5;
                    i13 = iDecodeIntElement6;
                    f11 = fDecodeFloatElement4;
                    objDecodeNullableSerializableElement9 = objDecodeNullableSerializableElement18;
                    objDecodeNullableSerializableElement10 = objDecodeNullableSerializableElement27;
                    objDecodeNullableSerializableElement11 = obj9;
                }
                compositeDecoderBeginStructure.endStructure(descriptor2);
                return new VungleExt(i10, z11, (String) obj2, (Integer) objDecodeNullableSerializableElement7, f10, (String) objDecodeNullableSerializableElement11, i13, (String) objDecodeNullableSerializableElement8, (String) objDecodeNullableSerializableElement9, (String) objDecodeNullableSerializableElement6, (String) objDecodeNullableSerializableElement5, (String) objDecodeNullableSerializableElement4, f11, i11, z12, i12, z10, (String) obj, (String) obj3, (Long) objDecodeNullableSerializableElement3, (Long) objDecodeNullableSerializableElement, (Long) objDecodeNullableSerializableElement10, (Long) objDecodeNullableSerializableElement2, (z1) null);
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
            @NotNull
            public SerialDescriptor getDescriptor() {
                return descriptor;
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
            public void serialize(@NotNull Encoder encoder, @NotNull VungleExt value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                SerialDescriptor descriptor2 = getDescriptor();
                CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
                VungleExt.write$Self(value, compositeEncoderBeginStructure, descriptor2);
                compositeEncoderBeginStructure.endStructure(descriptor2);
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public KSerializer[] typeParametersSerializers() {
                return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
            }
        }

        public static final class b {
            public /* synthetic */ b(l lVar) {
                this();
            }

            @NotNull
            public final KSerializer serializer() {
                return a.INSTANCE;
            }

            private b() {
            }
        }

        public VungleExt() {
            this(false, (String) null, (Integer) null, 0.0f, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, false, 0, false, (String) null, (String) null, (Long) null, (Long) null, (Long) null, (Long) null, 4194303, (l) null);
        }

        public static /* synthetic */ void getAmazonAdvertisingId$annotations() {
        }

        public static /* synthetic */ void getAppSetId$annotations() {
        }

        public static /* synthetic */ void getAppSetIdScope$annotations() {
        }

        public static /* synthetic */ void getBatteryLevel$annotations() {
        }

        public static /* synthetic */ void getBatterySaverEnabled$annotations() {
        }

        public static /* synthetic */ void getBatteryState$annotations() {
        }

        public static /* synthetic */ void getConnectionType$annotations() {
        }

        public static /* synthetic */ void getConnectionTypeDetail$annotations() {
        }

        public static /* synthetic */ void getGaid$annotations() {
        }

        public static /* synthetic */ void getLanguage$annotations() {
        }

        public static /* synthetic */ void getLocale$annotations() {
        }

        public static /* synthetic */ void getObt$annotations() {
        }

        public static /* synthetic */ void getOit$annotations() {
        }

        public static /* synthetic */ void getOrt$annotations() {
        }

        public static /* synthetic */ void getSdCardAvailable$annotations() {
        }

        public static /* synthetic */ void getSit$annotations() {
        }

        public static /* synthetic */ void getSoundEnabled$annotations() {
        }

        public static /* synthetic */ void getTimeZone$annotations() {
        }

        public static /* synthetic */ void getVolumeLevel$annotations() {
        }

        public static /* synthetic */ void isGooglePlayServicesAvailable$annotations() {
        }

        public static /* synthetic */ void isSideloadEnabled$annotations() {
        }

        public static /* synthetic */ void isTv$annotations() {
        }

        public static final void write$Self(@NotNull VungleExt self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
            Intrinsics.checkNotNullParameter(self, "self");
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.isGooglePlayServicesAvailable) {
                output.encodeBooleanElement(serialDesc, 0, self.isGooglePlayServicesAvailable);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.appSetId != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, d2.f79301a, self.appSetId);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.appSetIdScope != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, o0.f79366a, self.appSetIdScope);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual((Object) Float.valueOf(self.batteryLevel), (Object) Float.valueOf(0.0f))) {
                output.encodeFloatElement(serialDesc, 3, self.batteryLevel);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.batteryState != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, d2.f79301a, self.batteryState);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 5) || self.batterySaverEnabled != 0) {
                output.encodeIntElement(serialDesc, 5, self.batterySaverEnabled);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.connectionType != null) {
                output.encodeNullableSerializableElement(serialDesc, 6, d2.f79301a, self.connectionType);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.connectionTypeDetail != null) {
                output.encodeNullableSerializableElement(serialDesc, 7, d2.f79301a, self.connectionTypeDetail);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.locale != null) {
                output.encodeNullableSerializableElement(serialDesc, 8, d2.f79301a, self.locale);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || self.language != null) {
                output.encodeNullableSerializableElement(serialDesc, 9, d2.f79301a, self.language);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.timeZone != null) {
                output.encodeNullableSerializableElement(serialDesc, 10, d2.f79301a, self.timeZone);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual((Object) Float.valueOf(self.volumeLevel), (Object) Float.valueOf(0.0f))) {
                output.encodeFloatElement(serialDesc, 11, self.volumeLevel);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 12) || self.soundEnabled != 1) {
                output.encodeIntElement(serialDesc, 12, self.soundEnabled);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 13) || self.isTv) {
                output.encodeBooleanElement(serialDesc, 13, self.isTv);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 14) || self.sdCardAvailable != 1) {
                output.encodeIntElement(serialDesc, 14, self.sdCardAvailable);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 15) || self.isSideloadEnabled) {
                output.encodeBooleanElement(serialDesc, 15, self.isSideloadEnabled);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 16) || self.gaid != null) {
                output.encodeNullableSerializableElement(serialDesc, 16, d2.f79301a, self.gaid);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 17) || self.amazonAdvertisingId != null) {
                output.encodeNullableSerializableElement(serialDesc, 17, d2.f79301a, self.amazonAdvertisingId);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 18) || self.sit != null) {
                output.encodeNullableSerializableElement(serialDesc, 18, y0.f79425a, self.sit);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 19) || self.oit != null) {
                output.encodeNullableSerializableElement(serialDesc, 19, y0.f79425a, self.oit);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 20) || self.ort != null) {
                output.encodeNullableSerializableElement(serialDesc, 20, y0.f79425a, self.ort);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 21) && self.obt == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 21, y0.f79425a, self.obt);
        }

        public final boolean component1() {
            return this.isGooglePlayServicesAvailable;
        }

        @Nullable
        public final String component10() {
            return this.language;
        }

        @Nullable
        public final String component11() {
            return this.timeZone;
        }

        public final float component12() {
            return this.volumeLevel;
        }

        public final int component13() {
            return this.soundEnabled;
        }

        public final boolean component14() {
            return this.isTv;
        }

        public final int component15() {
            return this.sdCardAvailable;
        }

        public final boolean component16() {
            return this.isSideloadEnabled;
        }

        @Nullable
        public final String component17() {
            return this.gaid;
        }

        @Nullable
        public final String component18() {
            return this.amazonAdvertisingId;
        }

        @Nullable
        public final Long component19() {
            return this.sit;
        }

        @Nullable
        public final String component2() {
            return this.appSetId;
        }

        @Nullable
        public final Long component20() {
            return this.oit;
        }

        @Nullable
        public final Long component21() {
            return this.ort;
        }

        @Nullable
        public final Long component22() {
            return this.obt;
        }

        @Nullable
        public final Integer component3() {
            return this.appSetIdScope;
        }

        public final float component4() {
            return this.batteryLevel;
        }

        @Nullable
        public final String component5() {
            return this.batteryState;
        }

        public final int component6() {
            return this.batterySaverEnabled;
        }

        @Nullable
        public final String component7() {
            return this.connectionType;
        }

        @Nullable
        public final String component8() {
            return this.connectionTypeDetail;
        }

        @Nullable
        public final String component9() {
            return this.locale;
        }

        @NotNull
        public final VungleExt copy(boolean z10, @Nullable String str, @Nullable Integer num, float f10, @Nullable String str2, int i10, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, float f11, int i11, boolean z11, int i12, boolean z12, @Nullable String str8, @Nullable String str9, @Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13) {
            return new VungleExt(z10, str, num, f10, str2, i10, str3, str4, str5, str6, str7, f11, i11, z11, i12, z12, str8, str9, l10, l11, l12, l13);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VungleExt)) {
                return false;
            }
            VungleExt vungleExt = (VungleExt) obj;
            return this.isGooglePlayServicesAvailable == vungleExt.isGooglePlayServicesAvailable && Intrinsics.areEqual(this.appSetId, vungleExt.appSetId) && Intrinsics.areEqual(this.appSetIdScope, vungleExt.appSetIdScope) && Intrinsics.areEqual((Object) Float.valueOf(this.batteryLevel), (Object) Float.valueOf(vungleExt.batteryLevel)) && Intrinsics.areEqual(this.batteryState, vungleExt.batteryState) && this.batterySaverEnabled == vungleExt.batterySaverEnabled && Intrinsics.areEqual(this.connectionType, vungleExt.connectionType) && Intrinsics.areEqual(this.connectionTypeDetail, vungleExt.connectionTypeDetail) && Intrinsics.areEqual(this.locale, vungleExt.locale) && Intrinsics.areEqual(this.language, vungleExt.language) && Intrinsics.areEqual(this.timeZone, vungleExt.timeZone) && Intrinsics.areEqual((Object) Float.valueOf(this.volumeLevel), (Object) Float.valueOf(vungleExt.volumeLevel)) && this.soundEnabled == vungleExt.soundEnabled && this.isTv == vungleExt.isTv && this.sdCardAvailable == vungleExt.sdCardAvailable && this.isSideloadEnabled == vungleExt.isSideloadEnabled && Intrinsics.areEqual(this.gaid, vungleExt.gaid) && Intrinsics.areEqual(this.amazonAdvertisingId, vungleExt.amazonAdvertisingId) && Intrinsics.areEqual(this.sit, vungleExt.sit) && Intrinsics.areEqual(this.oit, vungleExt.oit) && Intrinsics.areEqual(this.ort, vungleExt.ort) && Intrinsics.areEqual(this.obt, vungleExt.obt);
        }

        @Nullable
        public final String getAmazonAdvertisingId() {
            return this.amazonAdvertisingId;
        }

        @Nullable
        public final String getAppSetId() {
            return this.appSetId;
        }

        @Nullable
        public final Integer getAppSetIdScope() {
            return this.appSetIdScope;
        }

        public final float getBatteryLevel() {
            return this.batteryLevel;
        }

        public final int getBatterySaverEnabled() {
            return this.batterySaverEnabled;
        }

        @Nullable
        public final String getBatteryState() {
            return this.batteryState;
        }

        @Nullable
        public final String getConnectionType() {
            return this.connectionType;
        }

        @Nullable
        public final String getConnectionTypeDetail() {
            return this.connectionTypeDetail;
        }

        @Nullable
        public final String getGaid() {
            return this.gaid;
        }

        @Nullable
        public final String getLanguage() {
            return this.language;
        }

        @Nullable
        public final String getLocale() {
            return this.locale;
        }

        @Nullable
        public final Long getObt() {
            return this.obt;
        }

        @Nullable
        public final Long getOit() {
            return this.oit;
        }

        @Nullable
        public final Long getOrt() {
            return this.ort;
        }

        public final int getSdCardAvailable() {
            return this.sdCardAvailable;
        }

        @Nullable
        public final Long getSit() {
            return this.sit;
        }

        public final int getSoundEnabled() {
            return this.soundEnabled;
        }

        @Nullable
        public final String getTimeZone() {
            return this.timeZone;
        }

        public final float getVolumeLevel() {
            return this.volumeLevel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v44 */
        /* JADX WARN: Type inference failed for: r0v45 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r2v33, types: [int] */
        /* JADX WARN: Type inference failed for: r2v37 */
        /* JADX WARN: Type inference failed for: r2v46 */
        public int hashCode() {
            boolean z10 = this.isGooglePlayServicesAvailable;
            ?? r02 = z10;
            if (z10) {
                r02 = 1;
            }
            int i10 = r02 * 31;
            String str = this.appSetId;
            int iHashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.appSetIdScope;
            int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Float.hashCode(this.batteryLevel)) * 31;
            String str2 = this.batteryState;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.batterySaverEnabled)) * 31;
            String str3 = this.connectionType;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.connectionTypeDetail;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.locale;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.language;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.timeZone;
            int iHashCode8 = (((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + Float.hashCode(this.volumeLevel)) * 31) + Integer.hashCode(this.soundEnabled)) * 31;
            boolean z11 = this.isTv;
            ?? r22 = z11;
            if (z11) {
                r22 = 1;
            }
            int iHashCode9 = (((iHashCode8 + r22) * 31) + Integer.hashCode(this.sdCardAvailable)) * 31;
            boolean z12 = this.isSideloadEnabled;
            int i11 = (iHashCode9 + (z12 ? 1 : z12)) * 31;
            String str8 = this.gaid;
            int iHashCode10 = (i11 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.amazonAdvertisingId;
            int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
            Long l10 = this.sit;
            int iHashCode12 = (iHashCode11 + (l10 == null ? 0 : l10.hashCode())) * 31;
            Long l11 = this.oit;
            int iHashCode13 = (iHashCode12 + (l11 == null ? 0 : l11.hashCode())) * 31;
            Long l12 = this.ort;
            int iHashCode14 = (iHashCode13 + (l12 == null ? 0 : l12.hashCode())) * 31;
            Long l13 = this.obt;
            return iHashCode14 + (l13 != null ? l13.hashCode() : 0);
        }

        public final boolean isGooglePlayServicesAvailable() {
            return this.isGooglePlayServicesAvailable;
        }

        public final boolean isSideloadEnabled() {
            return this.isSideloadEnabled;
        }

        public final boolean isTv() {
            return this.isTv;
        }

        public final void setAmazonAdvertisingId(@Nullable String str) {
            this.amazonAdvertisingId = str;
        }

        public final void setAppSetId(@Nullable String str) {
            this.appSetId = str;
        }

        public final void setAppSetIdScope(@Nullable Integer num) {
            this.appSetIdScope = num;
        }

        public final void setBatteryLevel(float f10) {
            this.batteryLevel = f10;
        }

        public final void setBatterySaverEnabled(int i10) {
            this.batterySaverEnabled = i10;
        }

        public final void setBatteryState(@Nullable String str) {
            this.batteryState = str;
        }

        public final void setConnectionType(@Nullable String str) {
            this.connectionType = str;
        }

        public final void setConnectionTypeDetail(@Nullable String str) {
            this.connectionTypeDetail = str;
        }

        public final void setGaid(@Nullable String str) {
            this.gaid = str;
        }

        public final void setGooglePlayServicesAvailable(boolean z10) {
            this.isGooglePlayServicesAvailable = z10;
        }

        public final void setLanguage(@Nullable String str) {
            this.language = str;
        }

        public final void setLocale(@Nullable String str) {
            this.locale = str;
        }

        public final void setObt(@Nullable Long l10) {
            this.obt = l10;
        }

        public final void setOit(@Nullable Long l10) {
            this.oit = l10;
        }

        public final void setOrt(@Nullable Long l10) {
            this.ort = l10;
        }

        public final void setSdCardAvailable(int i10) {
            this.sdCardAvailable = i10;
        }

        public final void setSideloadEnabled(boolean z10) {
            this.isSideloadEnabled = z10;
        }

        public final void setSit(@Nullable Long l10) {
            this.sit = l10;
        }

        public final void setSoundEnabled(int i10) {
            this.soundEnabled = i10;
        }

        public final void setTimeZone(@Nullable String str) {
            this.timeZone = str;
        }

        public final void setTv(boolean z10) {
            this.isTv = z10;
        }

        public final void setVolumeLevel(float f10) {
            this.volumeLevel = f10;
        }

        @NotNull
        public String toString() {
            return "VungleExt(isGooglePlayServicesAvailable=" + this.isGooglePlayServicesAvailable + ", appSetId=" + this.appSetId + ", appSetIdScope=" + this.appSetIdScope + ", batteryLevel=" + this.batteryLevel + ", batteryState=" + this.batteryState + ", batterySaverEnabled=" + this.batterySaverEnabled + ", connectionType=" + this.connectionType + ", connectionTypeDetail=" + this.connectionTypeDetail + ", locale=" + this.locale + ", language=" + this.language + ", timeZone=" + this.timeZone + ", volumeLevel=" + this.volumeLevel + ", soundEnabled=" + this.soundEnabled + ", isTv=" + this.isTv + ", sdCardAvailable=" + this.sdCardAvailable + ", isSideloadEnabled=" + this.isSideloadEnabled + ", gaid=" + this.gaid + ", amazonAdvertisingId=" + this.amazonAdvertisingId + ", sit=" + this.sit + ", oit=" + this.oit + ", ort=" + this.ort + ", obt=" + this.obt + ')';
        }

        public /* synthetic */ VungleExt(int i10, boolean z10, String str, Integer num, float f10, String str2, int i11, String str3, String str4, String str5, String str6, String str7, float f11, int i12, boolean z11, int i13, boolean z12, String str8, String str9, Long l10, Long l11, Long l12, Long l13, z1 z1Var) {
            if ((i10 & 1) == 0) {
                this.isGooglePlayServicesAvailable = false;
            } else {
                this.isGooglePlayServicesAvailable = z10;
            }
            if ((i10 & 2) == 0) {
                this.appSetId = null;
            } else {
                this.appSetId = str;
            }
            if ((i10 & 4) == 0) {
                this.appSetIdScope = null;
            } else {
                this.appSetIdScope = num;
            }
            if ((i10 & 8) == 0) {
                this.batteryLevel = 0.0f;
            } else {
                this.batteryLevel = f10;
            }
            if ((i10 & 16) == 0) {
                this.batteryState = null;
            } else {
                this.batteryState = str2;
            }
            if ((i10 & 32) == 0) {
                this.batterySaverEnabled = 0;
            } else {
                this.batterySaverEnabled = i11;
            }
            if ((i10 & 64) == 0) {
                this.connectionType = null;
            } else {
                this.connectionType = str3;
            }
            if ((i10 & 128) == 0) {
                this.connectionTypeDetail = null;
            } else {
                this.connectionTypeDetail = str4;
            }
            if ((i10 & 256) == 0) {
                this.locale = null;
            } else {
                this.locale = str5;
            }
            if ((i10 & 512) == 0) {
                this.language = null;
            } else {
                this.language = str6;
            }
            if ((i10 & 1024) == 0) {
                this.timeZone = null;
            } else {
                this.timeZone = str7;
            }
            if ((i10 & 2048) == 0) {
                this.volumeLevel = 0.0f;
            } else {
                this.volumeLevel = f11;
            }
            if ((i10 & 4096) == 0) {
                this.soundEnabled = 1;
            } else {
                this.soundEnabled = i12;
            }
            if ((i10 & 8192) == 0) {
                this.isTv = false;
            } else {
                this.isTv = z11;
            }
            if ((i10 & 16384) == 0) {
                this.sdCardAvailable = 1;
            } else {
                this.sdCardAvailable = i13;
            }
            if ((32768 & i10) == 0) {
                this.isSideloadEnabled = false;
            } else {
                this.isSideloadEnabled = z12;
            }
            if ((65536 & i10) == 0) {
                this.gaid = null;
            } else {
                this.gaid = str8;
            }
            if ((131072 & i10) == 0) {
                this.amazonAdvertisingId = null;
            } else {
                this.amazonAdvertisingId = str9;
            }
            if ((262144 & i10) == 0) {
                this.sit = null;
            } else {
                this.sit = l10;
            }
            if ((524288 & i10) == 0) {
                this.oit = null;
            } else {
                this.oit = l11;
            }
            if ((1048576 & i10) == 0) {
                this.ort = null;
            } else {
                this.ort = l12;
            }
            if ((i10 & 2097152) == 0) {
                this.obt = null;
            } else {
                this.obt = l13;
            }
        }

        public VungleExt(boolean z10, @Nullable String str, @Nullable Integer num, float f10, @Nullable String str2, int i10, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, float f11, int i11, boolean z11, int i12, boolean z12, @Nullable String str8, @Nullable String str9, @Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13) {
            this.isGooglePlayServicesAvailable = z10;
            this.appSetId = str;
            this.appSetIdScope = num;
            this.batteryLevel = f10;
            this.batteryState = str2;
            this.batterySaverEnabled = i10;
            this.connectionType = str3;
            this.connectionTypeDetail = str4;
            this.locale = str5;
            this.language = str6;
            this.timeZone = str7;
            this.volumeLevel = f11;
            this.soundEnabled = i11;
            this.isTv = z11;
            this.sdCardAvailable = i12;
            this.isSideloadEnabled = z12;
            this.gaid = str8;
            this.amazonAdvertisingId = str9;
            this.sit = l10;
            this.oit = l11;
            this.ort = l12;
            this.obt = l13;
        }

        public /* synthetic */ VungleExt(boolean z10, String str, Integer num, float f10, String str2, int i10, String str3, String str4, String str5, String str6, String str7, float f11, int i11, boolean z11, int i12, boolean z12, String str8, String str9, Long l10, Long l11, Long l12, Long l13, int i13, l lVar) {
            this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? null : str, (i13 & 4) != 0 ? null : num, (i13 & 8) != 0 ? 0.0f : f10, (i13 & 16) != 0 ? null : str2, (i13 & 32) != 0 ? 0 : i10, (i13 & 64) != 0 ? null : str3, (i13 & 128) != 0 ? null : str4, (i13 & 256) != 0 ? null : str5, (i13 & 512) != 0 ? null : str6, (i13 & 1024) != 0 ? null : str7, (i13 & 2048) == 0 ? f11 : 0.0f, (i13 & 4096) != 0 ? 1 : i11, (i13 & 8192) != 0 ? false : z11, (i13 & 16384) == 0 ? i12 : 1, (32768 & i13) != 0 ? false : z12, (i13 & 65536) != 0 ? null : str8, (i13 & 131072) != 0 ? null : str9, (i13 & 262144) != 0 ? null : l10, (i13 & 524288) != 0 ? null : l11, (i13 & 1048576) != 0 ? null : l12, (i13 & 2097152) != 0 ? null : l13);
        }
    }

    public static final class a implements GeneratedSerializer {

        @NotNull
        public static final a INSTANCE;
        public static final /* synthetic */ SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.DeviceNode", aVar, 11);
            pluginGeneratedSerialDescriptor.addElement(N6.f35436t, false);
            pluginGeneratedSerialDescriptor.addElement("model", false);
            pluginGeneratedSerialDescriptor.addElement(N6.G, false);
            pluginGeneratedSerialDescriptor.addElement(N6.Q0, true);
            pluginGeneratedSerialDescriptor.addElement(N6.F, false);
            pluginGeneratedSerialDescriptor.addElement("w", false);
            pluginGeneratedSerialDescriptor.addElement("h", false);
            pluginGeneratedSerialDescriptor.addElement(N6.f35389d0, true);
            pluginGeneratedSerialDescriptor.addElement("ifa", true);
            pluginGeneratedSerialDescriptor.addElement("lmt", true);
            pluginGeneratedSerialDescriptor.addElement("ext", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] childSerializers() {
            d2 d2Var = d2.f79301a;
            KSerializer nullable = BuiltinSerializersKt.getNullable(d2Var);
            o0 o0Var = o0.f79366a;
            return new KSerializer[]{d2Var, d2Var, d2Var, nullable, d2Var, o0Var, o0Var, BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(o0Var), BuiltinSerializersKt.getNullable(VungleExt.a.INSTANCE)};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public DeviceNode deserialize(@NotNull Decoder decoder) {
            int i10;
            Object objDecodeNullableSerializableElement;
            Object objDecodeNullableSerializableElement2;
            Object objDecodeNullableSerializableElement3;
            Object objDecodeNullableSerializableElement4;
            Object objDecodeNullableSerializableElement5;
            int i11;
            int i12;
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
            int i13 = 10;
            int i14 = 9;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
                d2 d2Var = d2.f79301a;
                objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, d2Var, null);
                String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 4);
                int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 6);
                objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, d2Var, null);
                objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, d2Var, null);
                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 9, o0.f79366a, null);
                objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 10, VungleExt.a.INSTANCE, null);
                str = strDecodeStringElement;
                i10 = iDecodeIntElement2;
                i11 = iDecodeIntElement;
                str4 = strDecodeStringElement4;
                str3 = strDecodeStringElement3;
                str2 = strDecodeStringElement2;
                i12 = 2047;
            } else {
                boolean z10 = true;
                int iDecodeIntElement3 = 0;
                int i15 = 0;
                Object objDecodeNullableSerializableElement6 = null;
                Object objDecodeNullableSerializableElement7 = null;
                Object objDecodeNullableSerializableElement8 = null;
                Object objDecodeNullableSerializableElement9 = null;
                String strDecodeStringElement5 = null;
                String strDecodeStringElement6 = null;
                String strDecodeStringElement7 = null;
                String strDecodeStringElement8 = null;
                Object objDecodeNullableSerializableElement10 = null;
                int iDecodeIntElement4 = 0;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            i13 = 10;
                            break;
                        case 0:
                            strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                            i15 |= 1;
                            i13 = 10;
                            i14 = 9;
                            break;
                        case 1:
                            strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 1);
                            i15 |= 2;
                            i13 = 10;
                            i14 = 9;
                            break;
                        case 2:
                            strDecodeStringElement7 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 2);
                            i15 |= 4;
                            i13 = 10;
                            i14 = 9;
                            break;
                        case 3:
                            objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, d2.f79301a, objDecodeNullableSerializableElement10);
                            i15 |= 8;
                            i13 = 10;
                            i14 = 9;
                            break;
                        case 4:
                            strDecodeStringElement8 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 4);
                            i15 |= 16;
                            i13 = 10;
                            break;
                        case 5:
                            iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 5);
                            i15 |= 32;
                            break;
                        case 6:
                            iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(descriptor2, 6);
                            i15 |= 64;
                            break;
                        case 7:
                            objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, d2.f79301a, objDecodeNullableSerializableElement9);
                            i15 |= 128;
                            break;
                        case 8:
                            objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, d2.f79301a, objDecodeNullableSerializableElement8);
                            i15 |= 256;
                            break;
                        case 9:
                            objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, i14, o0.f79366a, objDecodeNullableSerializableElement6);
                            i15 |= 512;
                            break;
                        case 10:
                            objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, i13, VungleExt.a.INSTANCE, objDecodeNullableSerializableElement7);
                            i15 |= 1024;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = iDecodeIntElement3;
                objDecodeNullableSerializableElement = objDecodeNullableSerializableElement6;
                objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement7;
                objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement8;
                objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement9;
                objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement10;
                i11 = iDecodeIntElement4;
                i12 = i15;
                str = strDecodeStringElement5;
                str2 = strDecodeStringElement6;
                str3 = strDecodeStringElement7;
                str4 = strDecodeStringElement8;
            }
            compositeDecoderBeginStructure.endStructure(descriptor2);
            return new DeviceNode(i12, str, str2, str3, (String) objDecodeNullableSerializableElement5, str4, i11, i10, (String) objDecodeNullableSerializableElement4, (String) objDecodeNullableSerializableElement3, (Integer) objDecodeNullableSerializableElement, (VungleExt) objDecodeNullableSerializableElement2, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public void serialize(@NotNull Encoder encoder, @NotNull DeviceNode value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
            DeviceNode.write$Self(value, compositeEncoderBeginStructure, descriptor2);
            compositeEncoderBeginStructure.endStructure(descriptor2);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private b() {
        }
    }

    public /* synthetic */ DeviceNode(int i10, String str, String str2, String str3, String str4, String str5, int i11, int i12, String str6, String str7, Integer num, VungleExt vungleExt, z1 z1Var) {
        if (119 != (i10 & Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE)) {
            PluginExceptionsKt.throwMissingFieldException(i10, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, a.INSTANCE.getDescriptor());
        }
        this.make = str;
        this.model = str2;
        this.osv = str3;
        if ((i10 & 8) == 0) {
            this.carrier = null;
        } else {
            this.carrier = str4;
        }
        this.os = str5;
        this.f54134w = i11;
        this.f54132h = i12;
        if ((i10 & 128) == 0) {
            this.f54133ua = null;
        } else {
            this.f54133ua = str6;
        }
        if ((i10 & 256) == 0) {
            this.ifa = null;
        } else {
            this.ifa = str7;
        }
        if ((i10 & 512) == 0) {
            this.lmt = null;
        } else {
            this.lmt = num;
        }
        if ((i10 & 1024) == 0) {
            this.ext = null;
        } else {
            this.ext = vungleExt;
        }
    }

    public static final void write$Self(@NotNull DeviceNode self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeStringElement(serialDesc, 0, self.make);
        output.encodeStringElement(serialDesc, 1, self.model);
        output.encodeStringElement(serialDesc, 2, self.osv);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.carrier != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, d2.f79301a, self.carrier);
        }
        output.encodeStringElement(serialDesc, 4, self.os);
        output.encodeIntElement(serialDesc, 5, self.f54134w);
        output.encodeIntElement(serialDesc, 6, self.f54132h);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.f54133ua != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, d2.f79301a, self.f54133ua);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.ifa != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, d2.f79301a, self.ifa);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.lmt != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, o0.f79366a, self.lmt);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 10) && self.ext == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 10, VungleExt.a.INSTANCE, self.ext);
    }

    @NotNull
    public final String component1() {
        return this.make;
    }

    @Nullable
    public final Integer component10() {
        return this.lmt;
    }

    @Nullable
    public final VungleExt component11() {
        return this.ext;
    }

    @NotNull
    public final String component2() {
        return this.model;
    }

    @NotNull
    public final String component3() {
        return this.osv;
    }

    @Nullable
    public final String component4() {
        return this.carrier;
    }

    @NotNull
    public final String component5() {
        return this.os;
    }

    public final int component6() {
        return this.f54134w;
    }

    public final int component7() {
        return this.f54132h;
    }

    @Nullable
    public final String component8() {
        return this.f54133ua;
    }

    @Nullable
    public final String component9() {
        return this.ifa;
    }

    @NotNull
    public final DeviceNode copy(@NotNull String make, @NotNull String model, @NotNull String osv, @Nullable String str, @NotNull String os, int i10, int i11, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable VungleExt vungleExt) {
        Intrinsics.checkNotNullParameter(make, "make");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(osv, "osv");
        Intrinsics.checkNotNullParameter(os, "os");
        return new DeviceNode(make, model, osv, str, os, i10, i11, str2, str3, num, vungleExt);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceNode)) {
            return false;
        }
        DeviceNode deviceNode = (DeviceNode) obj;
        return Intrinsics.areEqual(this.make, deviceNode.make) && Intrinsics.areEqual(this.model, deviceNode.model) && Intrinsics.areEqual(this.osv, deviceNode.osv) && Intrinsics.areEqual(this.carrier, deviceNode.carrier) && Intrinsics.areEqual(this.os, deviceNode.os) && this.f54134w == deviceNode.f54134w && this.f54132h == deviceNode.f54132h && Intrinsics.areEqual(this.f54133ua, deviceNode.f54133ua) && Intrinsics.areEqual(this.ifa, deviceNode.ifa) && Intrinsics.areEqual(this.lmt, deviceNode.lmt) && Intrinsics.areEqual(this.ext, deviceNode.ext);
    }

    @Nullable
    public final String getCarrier() {
        return this.carrier;
    }

    @Nullable
    public final VungleExt getExt() {
        return this.ext;
    }

    public final int getH() {
        return this.f54132h;
    }

    @Nullable
    public final String getIfa() {
        return this.ifa;
    }

    @Nullable
    public final Integer getLmt() {
        return this.lmt;
    }

    @NotNull
    public final String getMake() {
        return this.make;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final String getOs() {
        return this.os;
    }

    @NotNull
    public final String getOsv() {
        return this.osv;
    }

    @Nullable
    public final String getUa() {
        return this.f54133ua;
    }

    public final int getW() {
        return this.f54134w;
    }

    public int hashCode() {
        int iHashCode = ((((this.make.hashCode() * 31) + this.model.hashCode()) * 31) + this.osv.hashCode()) * 31;
        String str = this.carrier;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.os.hashCode()) * 31) + Integer.hashCode(this.f54134w)) * 31) + Integer.hashCode(this.f54132h)) * 31;
        String str2 = this.f54133ua;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ifa;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.lmt;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        VungleExt vungleExt = this.ext;
        return iHashCode5 + (vungleExt != null ? vungleExt.hashCode() : 0);
    }

    public final void setExt(@Nullable VungleExt vungleExt) {
        this.ext = vungleExt;
    }

    public final void setH(int i10) {
        this.f54132h = i10;
    }

    public final void setIfa(@Nullable String str) {
        this.ifa = str;
    }

    public final void setLmt(@Nullable Integer num) {
        this.lmt = num;
    }

    public final void setUa(@Nullable String str) {
        this.f54133ua = str;
    }

    public final void setW(int i10) {
        this.f54134w = i10;
    }

    @NotNull
    public String toString() {
        return "DeviceNode(make=" + this.make + ", model=" + this.model + ", osv=" + this.osv + ", carrier=" + this.carrier + ", os=" + this.os + ", w=" + this.f54134w + ", h=" + this.f54132h + ", ua=" + this.f54133ua + ", ifa=" + this.ifa + ", lmt=" + this.lmt + ", ext=" + this.ext + ')';
    }

    public DeviceNode(@NotNull String make, @NotNull String model, @NotNull String osv, @Nullable String str, @NotNull String os, int i10, int i11, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable VungleExt vungleExt) {
        Intrinsics.checkNotNullParameter(make, "make");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(osv, "osv");
        Intrinsics.checkNotNullParameter(os, "os");
        this.make = make;
        this.model = model;
        this.osv = osv;
        this.carrier = str;
        this.os = os;
        this.f54134w = i10;
        this.f54132h = i11;
        this.f54133ua = str2;
        this.ifa = str3;
        this.lmt = num;
        this.ext = vungleExt;
    }

    public /* synthetic */ DeviceNode(String str, String str2, String str3, String str4, String str5, int i10, int i11, String str6, String str7, Integer num, VungleExt vungleExt, int i12, l lVar) {
        this(str, str2, str3, (i12 & 8) != 0 ? null : str4, str5, i10, i11, (i12 & 128) != 0 ? null : str6, (i12 & 256) != 0 ? null : str7, (i12 & 512) != 0 ? null : num, (i12 & 1024) != 0 ? null : vungleExt);
    }
}
