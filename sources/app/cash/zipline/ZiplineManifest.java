package app.cash.zipline;

import app.cash.zipline.ZiplineManifest;
import app.cash.zipline.internal.SignaturePayloadKt;
import app.cash.zipline.internal.TopologicalSortKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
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
import kotlinx.serialization.internal.c;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.internal.y0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.n;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@n
public final class ZiplineManifest {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final KSerializer[] f4668g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Unsigned f4669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f4670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f4674f;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Iterable b(Map map, String id2) {
            List<String> dependsOnIds;
            Intrinsics.checkNotNullParameter(id2, "id");
            Module module = (Module) map.get(id2);
            if (module != null && (dependsOnIds = module.getDependsOnIds()) != null) {
                return dependsOnIds;
            }
            throw new IllegalArgumentException("Unexpected [id=" + id2 + "] is not found in modules keys");
        }

        public final /* synthetic */ ZiplineManifest create(Map modules, String str, String str2, String str3, Long l10, String str4) {
            Intrinsics.checkNotNullParameter(modules, "modules");
            return create(modules, str, str2, str3, l10, str4, o0.emptyMap());
        }

        @NotNull
        public final ZiplineManifest decodeJson(@NotNull String s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            if (s10.length() <= 655360) {
                Json jsonForManifest = app.cash.zipline.internal.SerializersKt.getJsonForManifest();
                jsonForManifest.getSerializersModule();
                return (ZiplineManifest) jsonForManifest.decodeFromString(ZiplineManifest.Companion.serializer(), s10);
            }
            throw new IllegalStateException(("manifest larger than 655360: " + s10.length()).toString());
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f4685a;
        }

        private Companion() {
        }

        @NotNull
        public final ZiplineManifest create(@NotNull final Map<String, Module> modules, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l10, @Nullable String str4, @NotNull Map<String, String> metadata) {
            Intrinsics.checkNotNullParameter(modules, "modules");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            List list = TopologicalSortKt.topologicalSort(b0.toList(modules.keySet()), new oc.l() { // from class: g.h
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return ZiplineManifest.Companion.b(modules, (String) obj);
                }
            });
            Unsigned unsigned = new Unsigned(o0.emptyMap(), l10, str4);
            List list2 = list;
            LinkedHashMap linkedHashMap = new LinkedHashMap(m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(list2, 10)), 16));
            for (Object obj : list2) {
                String str5 = (String) obj;
                Module module = modules.get(str5);
                if (module != null) {
                    linkedHashMap.put(obj, module);
                } else {
                    throw new IllegalArgumentException("Unexpected [id=" + str5 + "] is not found in modules keys");
                }
            }
            return new ZiplineManifest(unsigned, linkedHashMap, str2 == null ? (String) b0.last(list) : str2, str, str3, o0.toMap(metadata), null);
        }
    }

    @n
    public static final class Unsigned {

        @NotNull
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final KSerializer[] f4680d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f4681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Long f4682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f4683c;

        public /* synthetic */ class a implements GeneratedSerializer {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f4684a;

            @NotNull
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                f4684a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("app.cash.zipline.ZiplineManifest.Unsigned", aVar, 3);
                pluginGeneratedSerialDescriptor.addElement("signatures", true);
                pluginGeneratedSerialDescriptor.addElement("freshAtEpochMs", true);
                pluginGeneratedSerialDescriptor.addElement("baseUrl", true);
                descriptor = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public final KSerializer[] childSerializers() {
                return new KSerializer[]{Unsigned.f4680d[0], BuiltinSerializersKt.getNullable(y0.f79425a), BuiltinSerializersKt.getNullable(d2.f79301a)};
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
            @NotNull
            public final Unsigned deserialize(@NotNull Decoder decoder) {
                int i10;
                Map map;
                Long l10;
                String str;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
                KSerializer[] kSerializerArr = Unsigned.f4680d;
                Map map2 = null;
                if (compositeDecoderBeginStructure.decodeSequentially()) {
                    map = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, kSerializerArr[0], null);
                    l10 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, y0.f79425a, null);
                    str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, null);
                    i10 = 7;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    Long l11 = null;
                    String str2 = null;
                    while (z10) {
                        int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                        if (iDecodeElementIndex == -1) {
                            z10 = false;
                        } else if (iDecodeElementIndex == 0) {
                            map2 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, kSerializerArr[0], map2);
                            i11 |= 1;
                        } else if (iDecodeElementIndex == 1) {
                            l11 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, y0.f79425a, l11);
                            i11 |= 2;
                        } else {
                            if (iDecodeElementIndex != 2) {
                                throw new UnknownFieldException(iDecodeElementIndex);
                            }
                            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, str2);
                            i11 |= 4;
                        }
                    }
                    i10 = i11;
                    map = map2;
                    l10 = l11;
                    str = str2;
                }
                compositeDecoderBeginStructure.endStructure(serialDescriptor);
                return new Unsigned(i10, map, l10, str, (z1) null);
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
            @NotNull
            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
            public final void serialize(@NotNull Encoder encoder, @NotNull Unsigned value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
                Unsigned.write$Self$zipline_release(value, compositeEncoderBeginStructure, serialDescriptor);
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
                return a.f4684a;
            }

            public /* synthetic */ b(l lVar) {
                this();
            }
        }

        static {
            d2 d2Var = d2.f79301a;
            f4680d = new KSerializer[]{new s0(d2Var, d2Var), null, null};
        }

        public Unsigned() {
            this((Map) null, (Long) null, (String) null, 7, (l) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Unsigned copy$default(Unsigned unsigned, Map map, Long l10, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                map = unsigned.f4681a;
            }
            if ((i10 & 2) != 0) {
                l10 = unsigned.f4682b;
            }
            if ((i10 & 4) != 0) {
                str = unsigned.f4683c;
            }
            return unsigned.copy(map, l10, str);
        }

        public static final /* synthetic */ void write$Self$zipline_release(Unsigned unsigned, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            KSerializer[] kSerializerArr = f4680d;
            if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 0) || !Intrinsics.areEqual(unsigned.f4681a, o0.emptyMap())) {
                compositeEncoder.encodeSerializableElement(serialDescriptor, 0, kSerializerArr[0], unsigned.f4681a);
            }
            if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 1) || unsigned.f4682b != null) {
                compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 1, y0.f79425a, unsigned.f4682b);
            }
            if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) && unsigned.f4683c == null) {
                return;
            }
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 2, d2.f79301a, unsigned.f4683c);
        }

        @NotNull
        public final Map<String, String> component1() {
            return this.f4681a;
        }

        @Nullable
        public final Long component2() {
            return this.f4682b;
        }

        @Nullable
        public final String component3() {
            return this.f4683c;
        }

        @NotNull
        public final Unsigned copy(@NotNull Map<String, String> signatures, @Nullable Long l10, @Nullable String str) {
            Intrinsics.checkNotNullParameter(signatures, "signatures");
            return new Unsigned(signatures, l10, str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Unsigned)) {
                return false;
            }
            Unsigned unsigned = (Unsigned) obj;
            return Intrinsics.areEqual(this.f4681a, unsigned.f4681a) && Intrinsics.areEqual(this.f4682b, unsigned.f4682b) && Intrinsics.areEqual(this.f4683c, unsigned.f4683c);
        }

        @Nullable
        public final String getBaseUrl() {
            return this.f4683c;
        }

        @Nullable
        public final Long getFreshAtEpochMs() {
            return this.f4682b;
        }

        @NotNull
        public final Map<String, String> getSignatures() {
            return this.f4681a;
        }

        public int hashCode() {
            int iHashCode = this.f4681a.hashCode() * 31;
            Long l10 = this.f4682b;
            int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str = this.f4683c;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Unsigned(signatures=" + this.f4681a + ", freshAtEpochMs=" + this.f4682b + ", baseUrl=" + this.f4683c + ")";
        }

        public /* synthetic */ Unsigned(int i10, Map map, Long l10, String str, z1 z1Var) {
            this.f4681a = (i10 & 1) == 0 ? o0.emptyMap() : map;
            if ((i10 & 2) == 0) {
                this.f4682b = null;
            } else {
                this.f4682b = l10;
            }
            if ((i10 & 4) == 0) {
                this.f4683c = null;
            } else {
                this.f4683c = str;
            }
        }

        public Unsigned(@NotNull Map<String, String> signatures, @Nullable Long l10, @Nullable String str) {
            Intrinsics.checkNotNullParameter(signatures, "signatures");
            this.f4681a = signatures;
            this.f4682b = l10;
            this.f4683c = str;
        }

        public /* synthetic */ Unsigned(Map map, Long l10, String str, int i10, l lVar) {
            this((i10 & 1) != 0 ? o0.emptyMap() : map, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : str);
        }
    }

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4685a;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            f4685a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("app.cash.zipline.ZiplineManifest", aVar, 6);
            pluginGeneratedSerialDescriptor.addElement("unsigned", true);
            pluginGeneratedSerialDescriptor.addElement("modules", true);
            pluginGeneratedSerialDescriptor.addElement("mainModuleId", false);
            pluginGeneratedSerialDescriptor.addElement("mainFunction", true);
            pluginGeneratedSerialDescriptor.addElement("version", true);
            pluginGeneratedSerialDescriptor.addElement("metadata", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            KSerializer[] kSerializerArr = ZiplineManifest.f4668g;
            KSerializer kSerializer = kSerializerArr[1];
            d2 d2Var = d2.f79301a;
            return new KSerializer[]{Unsigned.a.f4684a, kSerializer, d2Var, BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), kSerializerArr[5]};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public final ZiplineManifest deserialize(@NotNull Decoder decoder) {
            int i10;
            Unsigned unsigned;
            Map map;
            String str;
            String str2;
            String str3;
            Map map2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            KSerializer[] kSerializerArr = ZiplineManifest.f4668g;
            int i11 = 3;
            Unsigned unsigned2 = null;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                Unsigned unsigned3 = (Unsigned) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, Unsigned.a.f4684a, null);
                Map map3 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], null);
                String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                d2 d2Var = d2.f79301a;
                String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, d2Var, null);
                String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, d2Var, null);
                map2 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], null);
                unsigned = unsigned3;
                str2 = str4;
                str3 = str5;
                str = strDecodeStringElement;
                i10 = 63;
                map = map3;
            } else {
                boolean z10 = true;
                int i12 = 0;
                Map map4 = null;
                String strDecodeStringElement2 = null;
                String str6 = null;
                String str7 = null;
                Map map5 = null;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            i11 = 3;
                            break;
                        case 0:
                            unsigned2 = (Unsigned) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, Unsigned.a.f4684a, unsigned2);
                            i12 |= 1;
                            i11 = 3;
                            break;
                        case 1:
                            map4 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], map4);
                            i12 |= 2;
                            break;
                        case 2:
                            strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                            i12 |= 4;
                            break;
                        case 3:
                            str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i11, d2.f79301a, str6);
                            i12 |= 8;
                            break;
                        case 4:
                            str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, d2.f79301a, str7);
                            i12 |= 16;
                            break;
                        case 5:
                            map5 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, kSerializerArr[5], map5);
                            i12 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = i12;
                unsigned = unsigned2;
                map = map4;
                str = strDecodeStringElement2;
                str2 = str6;
                str3 = str7;
                map2 = map5;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new ZiplineManifest(i10, unsigned, map, str, str2, str3, map2, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public final void serialize(@NotNull Encoder encoder, @NotNull ZiplineManifest value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            ZiplineManifest.write$Self$zipline_release(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public KSerializer[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
        }
    }

    static {
        d2 d2Var = d2.f79301a;
        f4668g = new KSerializer[]{null, new s0(d2Var, Module.a.f4679a), null, null, null, new s0(d2Var, d2Var)};
    }

    public /* synthetic */ ZiplineManifest(Unsigned unsigned, Map map, String str, String str2, String str3, Map map2, l lVar) {
        this(unsigned, map, str, str2, str3, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable c(ZiplineManifest ziplineManifest, String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Object obj = ziplineManifest.f4670b.get(id2);
        Intrinsics.checkNotNull(obj);
        return ((Module) obj).getDependsOnIds();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZiplineManifest copy$default(ZiplineManifest ziplineManifest, Unsigned unsigned, Map map, String str, String str2, String str3, Map map2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            unsigned = ziplineManifest.f4669a;
        }
        if ((i10 & 2) != 0) {
            map = ziplineManifest.f4670b;
        }
        Map map3 = map;
        if ((i10 & 4) != 0) {
            str = ziplineManifest.f4671c;
        }
        String str4 = str;
        if ((i10 & 8) != 0) {
            str2 = ziplineManifest.f4672d;
        }
        String str5 = str2;
        if ((i10 & 16) != 0) {
            str3 = ziplineManifest.f4673e;
        }
        String str6 = str3;
        if ((i10 & 32) != 0) {
            map2 = ziplineManifest.f4674f;
        }
        return ziplineManifest.copy(unsigned, map3, str4, str5, str6, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable d(ZiplineManifest ziplineManifest, String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Object obj = ziplineManifest.f4670b.get(id2);
        Intrinsics.checkNotNull(obj);
        return ((Module) obj).getDependsOnIds();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void write$Self$zipline_release(app.cash.zipline.ZiplineManifest r10, kotlinx.serialization.encoding.CompositeEncoder r11, kotlinx.serialization.descriptors.SerialDescriptor r12) {
        /*
            kotlinx.serialization.KSerializer[] r0 = app.cash.zipline.ZiplineManifest.f4668g
            r1 = 0
            boolean r2 = r11.shouldEncodeElementDefault(r12, r1)
            if (r2 == 0) goto La
            goto L1d
        La:
            app.cash.zipline.ZiplineManifest$Unsigned r2 = r10.f4669a
            app.cash.zipline.ZiplineManifest$Unsigned r9 = new app.cash.zipline.ZiplineManifest$Unsigned
            r7 = 7
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r9)
            if (r2 != 0) goto L24
        L1d:
            app.cash.zipline.ZiplineManifest$Unsigned$a r2 = app.cash.zipline.ZiplineManifest.Unsigned.a.f4684a
            app.cash.zipline.ZiplineManifest$Unsigned r3 = r10.f4669a
            r11.encodeSerializableElement(r12, r1, r2, r3)
        L24:
            r1 = 1
            boolean r2 = r11.shouldEncodeElementDefault(r12, r1)
            if (r2 == 0) goto L2c
            goto L38
        L2c:
            java.util.Map r2 = r10.f4670b
            java.util.Map r3 = kotlin.collections.o0.emptyMap()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L41
        L38:
            r2 = r0[r1]
            kotlinx.serialization.o r2 = (kotlinx.serialization.o) r2
            java.util.Map r3 = r10.f4670b
            r11.encodeSerializableElement(r12, r1, r2, r3)
        L41:
            java.lang.String r1 = r10.f4671c
            r2 = 2
            r11.encodeStringElement(r12, r2, r1)
            r1 = 3
            boolean r2 = r11.shouldEncodeElementDefault(r12, r1)
            if (r2 == 0) goto L4f
            goto L53
        L4f:
            java.lang.String r2 = r10.f4672d
            if (r2 == 0) goto L5a
        L53:
            kotlinx.serialization.internal.d2 r2 = kotlinx.serialization.internal.d2.f79301a
            java.lang.String r3 = r10.f4672d
            r11.encodeNullableSerializableElement(r12, r1, r2, r3)
        L5a:
            r1 = 4
            boolean r2 = r11.shouldEncodeElementDefault(r12, r1)
            if (r2 == 0) goto L62
            goto L66
        L62:
            java.lang.String r2 = r10.f4673e
            if (r2 == 0) goto L6d
        L66:
            kotlinx.serialization.internal.d2 r2 = kotlinx.serialization.internal.d2.f79301a
            java.lang.String r3 = r10.f4673e
            r11.encodeNullableSerializableElement(r12, r1, r2, r3)
        L6d:
            r1 = 5
            boolean r2 = r11.shouldEncodeElementDefault(r12, r1)
            if (r2 == 0) goto L75
            goto L81
        L75:
            java.util.Map r2 = r10.f4674f
            java.util.Map r3 = kotlin.collections.o0.emptyMap()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L8a
        L81:
            r0 = r0[r1]
            kotlinx.serialization.o r0 = (kotlinx.serialization.o) r0
            java.util.Map r10 = r10.f4674f
            r11.encodeSerializableElement(r12, r1, r0, r10)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.ZiplineManifest.write$Self$zipline_release(app.cash.zipline.ZiplineManifest, kotlinx.serialization.encoding.CompositeEncoder, kotlinx.serialization.descriptors.SerialDescriptor):void");
    }

    @NotNull
    public final Unsigned component1() {
        return this.f4669a;
    }

    @NotNull
    public final Map<String, Module> component2() {
        return this.f4670b;
    }

    @NotNull
    public final String component3() {
        return this.f4671c;
    }

    @Nullable
    public final String component4() {
        return this.f4672d;
    }

    @Nullable
    public final String component5() {
        return this.f4673e;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.f4674f;
    }

    @NotNull
    public final ZiplineManifest copy(@NotNull Unsigned unsigned, @NotNull Map<String, Module> modules, @NotNull String mainModuleId, @Nullable String str, @Nullable String str2, @NotNull Map<String, String> metadata) {
        Intrinsics.checkNotNullParameter(unsigned, "unsigned");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(mainModuleId, "mainModuleId");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new ZiplineManifest(unsigned, modules, mainModuleId, str, str2, metadata);
    }

    @NotNull
    public final String encodeJson() {
        Json jsonForManifest = app.cash.zipline.internal.SerializersKt.getJsonForManifest();
        jsonForManifest.getSerializersModule();
        String strEncodeToString = jsonForManifest.encodeToString(Companion.serializer(), this);
        if (strEncodeToString.length() <= 655360) {
            return strEncodeToString;
        }
        throw new IllegalStateException(("manifest larger than 655360: " + strEncodeToString.length()).toString());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZiplineManifest)) {
            return false;
        }
        ZiplineManifest ziplineManifest = (ZiplineManifest) obj;
        return Intrinsics.areEqual(this.f4669a, ziplineManifest.f4669a) && Intrinsics.areEqual(this.f4670b, ziplineManifest.f4670b) && Intrinsics.areEqual(this.f4671c, ziplineManifest.f4671c) && Intrinsics.areEqual(this.f4672d, ziplineManifest.f4672d) && Intrinsics.areEqual(this.f4673e, ziplineManifest.f4673e) && Intrinsics.areEqual(this.f4674f, ziplineManifest.f4674f);
    }

    @Nullable
    public final String getBaseUrl() {
        return this.f4669a.getBaseUrl();
    }

    @Nullable
    public final Long getFreshAtEpochMs() {
        return this.f4669a.getFreshAtEpochMs();
    }

    @Nullable
    public final String getMainFunction() {
        return this.f4672d;
    }

    @NotNull
    public final String getMainModuleId() {
        return this.f4671c;
    }

    @NotNull
    public final Map<String, String> getMetadata() {
        return this.f4674f;
    }

    @NotNull
    public final Map<String, Module> getModules() {
        return this.f4670b;
    }

    @NotNull
    public final ByteString getSignaturePayload() {
        return ByteString.f81071c.encodeUtf8(SignaturePayloadKt.signaturePayload(encodeJson()));
    }

    @NotNull
    public final Map<String, String> getSignatures() {
        return this.f4669a.getSignatures();
    }

    @NotNull
    public final Unsigned getUnsigned() {
        return this.f4669a;
    }

    @Nullable
    public final String getVersion() {
        return this.f4673e;
    }

    public int hashCode() {
        int iHashCode = ((((this.f4669a.hashCode() * 31) + this.f4670b.hashCode()) * 31) + this.f4671c.hashCode()) * 31;
        String str = this.f4672d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f4673e;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f4674f.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZiplineManifest(unsigned=" + this.f4669a + ", modules=" + this.f4670b + ", mainModuleId=" + this.f4671c + ", mainFunction=" + this.f4672d + ", version=" + this.f4673e + ", metadata=" + this.f4674f + ")";
    }

    public /* synthetic */ ZiplineManifest(int i10, Unsigned unsigned, Map map, String str, String str2, String str3, Map map2, z1 z1Var) {
        if (4 != (i10 & 4)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 4, a.f4685a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            unsigned = new Unsigned((Map) null, (Long) null, (String) null, 7, (l) null);
        }
        this.f4669a = unsigned;
        if ((i10 & 2) == 0) {
            this.f4670b = o0.emptyMap();
        } else {
            this.f4670b = map;
        }
        this.f4671c = str;
        if ((i10 & 8) == 0) {
            this.f4672d = null;
        } else {
            this.f4672d = str2;
        }
        if ((i10 & 16) == 0) {
            this.f4673e = null;
        } else {
            this.f4673e = str3;
        }
        if ((i10 & 32) == 0) {
            this.f4674f = o0.emptyMap();
        } else {
            this.f4674f = map2;
        }
        if (!TopologicalSortKt.isTopologicallySorted(b0.toList(this.f4670b.keySet()), new oc.l() { // from class: g.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return ZiplineManifest.d(this.f54818a, (String) obj);
            }
        })) {
            throw new IllegalArgumentException("Modules are not topologically sorted and can not be loaded");
        }
    }

    public static /* synthetic */ ZiplineManifest copy$default(ZiplineManifest ziplineManifest, Map map, Long l10, String str, Map map2, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = ziplineManifest.getSignatures();
        }
        if ((i10 & 2) != 0) {
            l10 = ziplineManifest.getFreshAtEpochMs();
        }
        Long l11 = l10;
        if ((i10 & 4) != 0) {
            str = ziplineManifest.getBaseUrl();
        }
        String str5 = str;
        if ((i10 & 8) != 0) {
            map2 = ziplineManifest.f4670b;
        }
        Map map3 = map2;
        if ((i10 & 16) != 0) {
            str2 = ziplineManifest.f4671c;
        }
        String str6 = str2;
        if ((i10 & 32) != 0) {
            str3 = ziplineManifest.f4672d;
        }
        String str7 = str3;
        if ((i10 & 64) != 0) {
            str4 = ziplineManifest.f4673e;
        }
        return ziplineManifest.copy(map, l11, str5, map3, str6, str7, str4);
    }

    public final /* synthetic */ ZiplineManifest copy(Map signatures, Long l10, String str, Map modules, String mainModuleId, String str2, String str3) {
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(mainModuleId, "mainModuleId");
        return copy(this.f4669a.copy(signatures, l10, str), modules, mainModuleId, str2, str3, this.f4674f);
    }

    @n
    public static final class Module {

        @NotNull
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final KSerializer[] f4675d = {null, null, new c(d2.f79301a)};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteString f4677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f4678c;

        public /* synthetic */ class a implements GeneratedSerializer {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f4679a;

            @NotNull
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                f4679a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("app.cash.zipline.ZiplineManifest.Module", aVar, 3);
                pluginGeneratedSerialDescriptor.addElement("url", false);
                pluginGeneratedSerialDescriptor.addElement("sha256", false);
                pluginGeneratedSerialDescriptor.addElement("dependsOnIds", true);
                descriptor = pluginGeneratedSerialDescriptor;
            }

            private a() {
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer
            @NotNull
            public final KSerializer[] childSerializers() {
                return new KSerializer[]{d2.f79301a, app.cash.zipline.internal.a.f4697a, Module.f4675d[2]};
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
            @NotNull
            public final Module deserialize(@NotNull Decoder decoder) {
                int i10;
                String str;
                ByteString byteString;
                List list;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
                KSerializer[] kSerializerArr = Module.f4675d;
                String strDecodeStringElement = null;
                if (compositeDecoderBeginStructure.decodeSequentially()) {
                    String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                    ByteString byteString2 = (ByteString) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, app.cash.zipline.internal.a.f4697a, null);
                    list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], null);
                    str = strDecodeStringElement2;
                    i10 = 7;
                    byteString = byteString2;
                } else {
                    boolean z10 = true;
                    int i11 = 0;
                    ByteString byteString3 = null;
                    List list2 = null;
                    while (z10) {
                        int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                        if (iDecodeElementIndex == -1) {
                            z10 = false;
                        } else if (iDecodeElementIndex == 0) {
                            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                            i11 |= 1;
                        } else if (iDecodeElementIndex == 1) {
                            byteString3 = (ByteString) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, app.cash.zipline.internal.a.f4697a, byteString3);
                            i11 |= 2;
                        } else {
                            if (iDecodeElementIndex != 2) {
                                throw new UnknownFieldException(iDecodeElementIndex);
                            }
                            list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], list2);
                            i11 |= 4;
                        }
                    }
                    i10 = i11;
                    str = strDecodeStringElement;
                    byteString = byteString3;
                    list = list2;
                }
                compositeDecoderBeginStructure.endStructure(serialDescriptor);
                return new Module(i10, str, byteString, list, (z1) null);
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
            @NotNull
            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }

            @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
            public final void serialize(@NotNull Encoder encoder, @NotNull Module value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
                Module.write$Self$zipline_release(value, compositeEncoderBeginStructure, serialDescriptor);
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
                return a.f4679a;
            }

            public /* synthetic */ b(l lVar) {
                this();
            }
        }

        public /* synthetic */ Module(int i10, String str, ByteString byteString, List list, z1 z1Var) {
            if (3 != (i10 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i10, 3, a.f4679a.getDescriptor());
            }
            this.f4676a = str;
            this.f4677b = byteString;
            if ((i10 & 4) == 0) {
                this.f4678c = b0.emptyList();
            } else {
                this.f4678c = list;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Module copy$default(Module module, String str, ByteString byteString, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = module.f4676a;
            }
            if ((i10 & 2) != 0) {
                byteString = module.f4677b;
            }
            if ((i10 & 4) != 0) {
                list = module.f4678c;
            }
            return module.copy(str, byteString, list);
        }

        @n(with = app.cash.zipline.internal.a.class)
        public static /* synthetic */ void getSha256$annotations() {
        }

        public static final /* synthetic */ void write$Self$zipline_release(Module module, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
            KSerializer[] kSerializerArr = f4675d;
            compositeEncoder.encodeStringElement(serialDescriptor, 0, module.f4676a);
            compositeEncoder.encodeSerializableElement(serialDescriptor, 1, app.cash.zipline.internal.a.f4697a, module.f4677b);
            if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) && Intrinsics.areEqual(module.f4678c, b0.emptyList())) {
                return;
            }
            compositeEncoder.encodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], module.f4678c);
        }

        @NotNull
        public final String component1() {
            return this.f4676a;
        }

        @NotNull
        public final ByteString component2() {
            return this.f4677b;
        }

        @NotNull
        public final List<String> component3() {
            return this.f4678c;
        }

        @NotNull
        public final Module copy(@NotNull String url, @NotNull ByteString sha256, @NotNull List<String> dependsOnIds) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(dependsOnIds, "dependsOnIds");
            return new Module(url, sha256, dependsOnIds);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Module)) {
                return false;
            }
            Module module = (Module) obj;
            return Intrinsics.areEqual(this.f4676a, module.f4676a) && Intrinsics.areEqual(this.f4677b, module.f4677b) && Intrinsics.areEqual(this.f4678c, module.f4678c);
        }

        @NotNull
        public final List<String> getDependsOnIds() {
            return this.f4678c;
        }

        @NotNull
        public final ByteString getSha256() {
            return this.f4677b;
        }

        @NotNull
        public final String getUrl() {
            return this.f4676a;
        }

        public int hashCode() {
            return (((this.f4676a.hashCode() * 31) + this.f4677b.hashCode()) * 31) + this.f4678c.hashCode();
        }

        @NotNull
        public String toString() {
            return "Module(url=" + this.f4676a + ", sha256=" + this.f4677b + ", dependsOnIds=" + this.f4678c + ")";
        }

        public Module(@NotNull String url, @NotNull ByteString sha256, @NotNull List<String> dependsOnIds) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(dependsOnIds, "dependsOnIds");
            this.f4676a = url;
            this.f4677b = sha256;
            this.f4678c = dependsOnIds;
        }

        public /* synthetic */ Module(String str, ByteString byteString, List list, int i10, l lVar) {
            this(str, byteString, (i10 & 4) != 0 ? b0.emptyList() : list);
        }
    }

    public final /* synthetic */ ZiplineManifest copy(Unsigned unsigned, Map modules, String mainModuleId, String str, String str2) {
        Intrinsics.checkNotNullParameter(unsigned, "unsigned");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(mainModuleId, "mainModuleId");
        return copy(unsigned, modules, mainModuleId, str, str2, this.f4674f);
    }

    @NotNull
    public final ZiplineManifest copy(@NotNull Map<String, String> signatures, @Nullable Long l10, @Nullable String str, @NotNull Map<String, Module> modules, @NotNull String mainModuleId, @Nullable String str2, @Nullable String str3, @NotNull Map<String, String> metadata) {
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(mainModuleId, "mainModuleId");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return copy(this.f4669a.copy(signatures, l10, str), modules, mainModuleId, str2, str3, o0.toMap(metadata));
    }

    private ZiplineManifest(Unsigned unsigned, Map map, String str, String str2, String str3, Map map2) {
        this.f4669a = unsigned;
        this.f4670b = map;
        this.f4671c = str;
        this.f4672d = str2;
        this.f4673e = str3;
        this.f4674f = map2;
        if (!TopologicalSortKt.isTopologicallySorted(b0.toList(map.keySet()), new oc.l() { // from class: g.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return ZiplineManifest.c(this.f54817a, (String) obj);
            }
        })) {
            throw new IllegalArgumentException("Modules are not topologically sorted and can not be loaded");
        }
    }

    public static /* synthetic */ ZiplineManifest copy$default(ZiplineManifest ziplineManifest, Unsigned unsigned, Map map, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            unsigned = ziplineManifest.f4669a;
        }
        if ((i10 & 2) != 0) {
            map = ziplineManifest.f4670b;
        }
        Map map2 = map;
        if ((i10 & 4) != 0) {
            str = ziplineManifest.f4671c;
        }
        String str4 = str;
        if ((i10 & 8) != 0) {
            str2 = ziplineManifest.f4672d;
        }
        String str5 = str2;
        if ((i10 & 16) != 0) {
            str3 = ziplineManifest.f4673e;
        }
        return ziplineManifest.copy(unsigned, map2, str4, str5, str3);
    }
}
