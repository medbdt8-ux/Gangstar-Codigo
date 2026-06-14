package com.vungle.ads.fpd;

import com.vungle.ads.fpd.Demographic;
import com.vungle.ads.fpd.Location;
import com.vungle.ads.fpd.Revenue;
import com.vungle.ads.fpd.SessionContext;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.m;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.n;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@n
public final class FirstPartyData {

    @NotNull
    public static final b Companion = new b(null);

    @NotNull
    private static final Json JSON = JsonKt.Json$default(null, new l() { // from class: com.vungle.ads.fpd.FirstPartyData$Companion$JSON$1
        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JsonBuilder) obj);
            return m.f77947a;
        }

        public final void invoke(@NotNull JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setPrettyPrint(true);
            Json.setExplicitNulls(false);
            Json.setEncodeDefaults(false);
        }
    }, 1, null);

    @NotNull
    private static final String MODEL_VERSION = "2.0";

    @Nullable
    private Map<String, String> _customData;

    @Nullable
    private volatile Demographic _demographic;

    @Nullable
    private volatile Location _location;

    @Nullable
    private volatile Revenue _revenue;

    @Nullable
    private volatile SessionContext _sessionContext;

    @NotNull
    private final String modelVersion;

    public static final class a implements GeneratedSerializer {

        @NotNull
        public static final a INSTANCE;
        public static final /* synthetic */ SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.FirstPartyData", aVar, 6);
            pluginGeneratedSerialDescriptor.addElement("model_version", true);
            pluginGeneratedSerialDescriptor.addElement("session_context", true);
            pluginGeneratedSerialDescriptor.addElement("demographic", true);
            pluginGeneratedSerialDescriptor.addElement("location", true);
            pluginGeneratedSerialDescriptor.addElement("revenue", true);
            pluginGeneratedSerialDescriptor.addElement("custom_data", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] childSerializers() {
            d2 d2Var = d2.f79301a;
            return new KSerializer[]{d2Var, BuiltinSerializersKt.getNullable(SessionContext.a.INSTANCE), BuiltinSerializersKt.getNullable(Demographic.a.INSTANCE), BuiltinSerializersKt.getNullable(Location.a.INSTANCE), BuiltinSerializersKt.getNullable(Revenue.a.INSTANCE), BuiltinSerializersKt.getNullable(new s0(d2Var, d2Var))};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public FirstPartyData deserialize(@NotNull Decoder decoder) {
            int i10;
            String str;
            Object objDecodeNullableSerializableElement;
            Object objDecodeNullableSerializableElement2;
            Object objDecodeNullableSerializableElement3;
            Object objDecodeNullableSerializableElement4;
            Object objDecodeNullableSerializableElement5;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
            boolean z10 = true;
            String strDecodeStringElement = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, SessionContext.a.INSTANCE, null);
                objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, Demographic.a.INSTANCE, null);
                objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, Location.a.INSTANCE, null);
                objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, Revenue.a.INSTANCE, null);
                d2 d2Var = d2.f79301a;
                objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, new s0(d2Var, d2Var), null);
                str = strDecodeStringElement2;
                i10 = 63;
            } else {
                boolean z11 = true;
                int i11 = 0;
                Object objDecodeNullableSerializableElement6 = null;
                Object objDecodeNullableSerializableElement7 = null;
                Object objDecodeNullableSerializableElement8 = null;
                Object objDecodeNullableSerializableElement9 = null;
                Object objDecodeNullableSerializableElement10 = null;
                while (z11) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z11 = false;
                            z10 = z10;
                            break;
                        case 0:
                            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(descriptor2, 0);
                            i11 |= 1;
                            z10 = z10;
                            break;
                        case 1:
                            objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, SessionContext.a.INSTANCE, objDecodeNullableSerializableElement6);
                            i11 |= 2;
                            z10 = true;
                            break;
                        case 2:
                            objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 2, Demographic.a.INSTANCE, objDecodeNullableSerializableElement7);
                            i11 |= 4;
                            z10 = true;
                            break;
                        case 3:
                            objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, Location.a.INSTANCE, objDecodeNullableSerializableElement8);
                            i11 |= 8;
                            z10 = true;
                            break;
                        case 4:
                            objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, Revenue.a.INSTANCE, objDecodeNullableSerializableElement9);
                            i11 |= 16;
                            z10 = true;
                            break;
                        case 5:
                            d2 d2Var2 = d2.f79301a;
                            objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, new s0(d2Var2, d2Var2), objDecodeNullableSerializableElement10);
                            i11 |= 32;
                            z10 = true;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = i11;
                str = strDecodeStringElement;
                objDecodeNullableSerializableElement = objDecodeNullableSerializableElement6;
                objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement7;
                objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement8;
                objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement9;
                objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement10;
            }
            compositeDecoderBeginStructure.endStructure(descriptor2);
            return new FirstPartyData(i10, str, (SessionContext) objDecodeNullableSerializableElement, (Demographic) objDecodeNullableSerializableElement2, (Location) objDecodeNullableSerializableElement3, (Revenue) objDecodeNullableSerializableElement4, (Map) objDecodeNullableSerializableElement5, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public void serialize(@NotNull Encoder encoder, @NotNull FirstPartyData value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor descriptor2 = getDescriptor();
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
            FirstPartyData.write$Self(value, compositeEncoderBeginStructure, descriptor2);
            compositeEncoderBeginStructure.endStructure(descriptor2);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private b() {
        }
    }

    public FirstPartyData() {
        this.modelVersion = "2.0";
    }

    private static /* synthetic */ void getModelVersion$annotations() {
    }

    private static /* synthetic */ void get_customData$annotations() {
    }

    private static /* synthetic */ void get_demographic$annotations() {
    }

    private static /* synthetic */ void get_location$annotations() {
    }

    private static /* synthetic */ void get_revenue$annotations() {
    }

    private static /* synthetic */ void get_sessionContext$annotations() {
    }

    public static final void write$Self(@NotNull FirstPartyData self, @NotNull CompositeEncoder output, @NotNull SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.modelVersion, "2.0")) {
            output.encodeStringElement(serialDesc, 0, self.modelVersion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self._sessionContext != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, SessionContext.a.INSTANCE, self._sessionContext);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self._demographic != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, Demographic.a.INSTANCE, self._demographic);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self._location != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, Location.a.INSTANCE, self._location);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self._revenue != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, Revenue.a.INSTANCE, self._revenue);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self._customData == null) {
            return;
        }
        d2 d2Var = d2.f79301a;
        output.encodeNullableSerializableElement(serialDesc, 5, new s0(d2Var, d2Var), self._customData);
    }

    public final synchronized void clearAll() {
        try {
            this._sessionContext = null;
            this._demographic = null;
            this._revenue = null;
            this._location = null;
            Map<String, String> map = this._customData;
            if (map != null) {
                map.clear();
            }
            this._customData = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final String debug() {
        Json json = JSON;
        KSerializer kSerializerSerializer = SerializersKt.serializer(json.getSerializersModule(), Reflection.typeOf(FirstPartyData.class));
        Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return json.encodeToString(kSerializerSerializer, this);
    }

    @NotNull
    public final synchronized Map<String, String> getCustomData() {
        Map<String, String> concurrentHashMap;
        concurrentHashMap = this._customData;
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this._customData = concurrentHashMap;
        }
        return concurrentHashMap;
    }

    @NotNull
    public final synchronized Demographic getDemographic() {
        Demographic demographic;
        demographic = this._demographic;
        if (demographic == null) {
            demographic = new Demographic();
            this._demographic = demographic;
        }
        return demographic;
    }

    @NotNull
    public final synchronized Location getLocation() {
        Location location;
        location = this._location;
        if (location == null) {
            location = new Location();
            this._location = location;
        }
        return location;
    }

    @NotNull
    public final synchronized Revenue getRevenue() {
        Revenue revenue;
        revenue = this._revenue;
        if (revenue == null) {
            revenue = new Revenue();
            this._revenue = revenue;
        }
        return revenue;
    }

    @NotNull
    public final synchronized SessionContext getSessionContext() {
        SessionContext sessionContext;
        sessionContext = this._sessionContext;
        if (sessionContext == null) {
            sessionContext = new SessionContext();
            this._sessionContext = sessionContext;
        }
        return sessionContext;
    }

    public /* synthetic */ FirstPartyData(int i10, String str, SessionContext sessionContext, Demographic demographic, Location location, Revenue revenue, Map map, z1 z1Var) {
        this.modelVersion = (i10 & 1) == 0 ? "2.0" : str;
        if ((i10 & 2) == 0) {
            this._sessionContext = null;
        } else {
            this._sessionContext = sessionContext;
        }
        if ((i10 & 4) == 0) {
            this._demographic = null;
        } else {
            this._demographic = demographic;
        }
        if ((i10 & 8) == 0) {
            this._location = null;
        } else {
            this._location = location;
        }
        if ((i10 & 16) == 0) {
            this._revenue = null;
        } else {
            this._revenue = revenue;
        }
        if ((i10 & 32) == 0) {
            this._customData = null;
        } else {
            this._customData = map;
        }
    }
}
