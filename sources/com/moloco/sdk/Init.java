package com.moloco.sdk;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.moloco.sdk.ConfigsOuterClass;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class Init {

    public static final class SDKInitResponse extends GeneratedMessageLite<SDKInitResponse, c> implements b {
        public static final int AD_SERVER_URL_FIELD_NUMBER = 6;
        public static final int AD_UNITS_FIELD_NUMBER = 4;
        public static final int APP_ID_FIELD_NUMBER = 1;
        public static final int BID_TOKEN_CONFIG_FIELD_NUMBER = 12;
        public static final int CONFIGS_FIELD_NUMBER = 16;
        public static final int COUNTRY_ISO2_CODE_FIELD_NUMBER = 7;
        public static final int COUNTRY_ISO3_CODE_FIELD_NUMBER = 3;
        public static final int CRASH_REPORTING_CONFIG_FIELD_NUMBER = 15;
        private static final SDKInitResponse DEFAULT_INSTANCE;
        public static final int DIRECT_ADS_CONFIG_FIELD_NUMBER = 18;
        public static final int EVENT_COLLECTION_CONFIG_FIELD_NUMBER = 11;
        public static final int EXPERIMENTAL_FEATURE_FLAGS_FIELD_NUMBER = 13;
        public static final int GEO_FIELD_NUMBER = 10;
        public static final int ILRD_CONFIG_FIELD_NUMBER = 17;
        public static final int OPERATIONAL_METRICS_CONFIG_FIELD_NUMBER = 14;
        private static volatile Parser<SDKInitResponse> PARSER = null;
        public static final int PLATFORM_ID_FIELD_NUMBER = 8;
        public static final int PUBLISHER_ID_FIELD_NUMBER = 2;
        public static final int RESOLVED_REGION_FIELD_NUMBER = 5;
        public static final int VERIFY_BANNER_VISIBLE_FIELD_NUMBER = 9;
        private BidTokenConfig bidTokenConfig_;
        private ConfigsOuterClass.Configs configs_;
        private CrashReportingConfig crashReportingConfig_;
        private DirectAdsConfig directAdsConfig_;
        private EventCollectionConfig eventCollectionConfig_;
        private Geo geo_;
        private ILRDConfig ilrdConfig_;
        private OperationalMetricsConfig operationalMetricsConfig_;
        private int resolvedRegion_;
        private boolean verifyBannerVisible_;
        private String appId_ = "";
        private String publisherId_ = "";
        private String countryIso3Code_ = "";
        private Internal.ProtobufList<AdUnit> adUnits_ = GeneratedMessageLite.emptyProtobufList();
        private String adServerUrl_ = "";
        private String countryIso2Code_ = "";
        private String platformId_ = "";
        private Internal.ProtobufList<ExperimentalFeatureFlag> experimentalFeatureFlags_ = GeneratedMessageLite.emptyProtobufList();

        public static final class AdUnit extends GeneratedMessageLite<AdUnit, a> implements a {
            public static final int AD_FREQUENCY_FIELD_NUMBER = 3;
            public static final int BID_FLOOR_FIELD_NUMBER = 4;
            private static final AdUnit DEFAULT_INSTANCE;
            public static final int ID_FIELD_NUMBER = 1;
            public static final int NAME_FIELD_NUMBER = 5;
            public static final int NATIVE_FIELD_NUMBER = 6;
            private static volatile Parser<AdUnit> PARSER = null;
            public static final int TYPE_FIELD_NUMBER = 2;
            private int adFrequency_;
            private float bidFloor_;
            private String id_ = "";
            private String name_ = "";
            private Native native_;
            private int type_;

            public enum InventoryType implements Internal.EnumLite {
                INVALID(0),
                BANNER(1),
                INTERSTITIAL(2),
                NATIVE(3),
                REWARD_VIDEO(4),
                MREC(6),
                UNRECOGNIZED(-1);


                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47565i = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public InventoryType findValueByNumber(int i10) {
                        return InventoryType.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47567a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return InventoryType.forNumber(i10) != null;
                    }
                }

                InventoryType(int i10) {
                    this.value = i10;
                }

                public static InventoryType forNumber(int i10) {
                    if (i10 == 0) {
                        return INVALID;
                    }
                    if (i10 == 1) {
                        return BANNER;
                    }
                    if (i10 == 2) {
                        return INTERSTITIAL;
                    }
                    if (i10 == 3) {
                        return NATIVE;
                    }
                    if (i10 == 4) {
                        return REWARD_VIDEO;
                    }
                    if (i10 != 6) {
                        return null;
                    }
                    return MREC;
                }

                public static Internal.EnumLiteMap<InventoryType> internalGetValueMap() {
                    return f47565i;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47567a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    if (this != UNRECOGNIZED) {
                        return this.value;
                    }
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }

                @Deprecated
                public static InventoryType valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public static final class Native extends GeneratedMessageLite<Native, a> implements b {
                private static final Native DEFAULT_INSTANCE;
                private static volatile Parser<Native> PARSER = null;
                public static final int TYPE_FIELD_NUMBER = 1;
                private int type_;

                public enum Type implements Internal.EnumLite {
                    UNKNOWN_TYPE(0),
                    LOGO(1),
                    IMAGE(2),
                    VIDEO(3),
                    UNRECOGNIZED(-1);


                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47573g = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public Type findValueByNumber(int i10) {
                            return Type.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47575a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return Type.forNumber(i10) != null;
                        }
                    }

                    Type(int i10) {
                        this.value = i10;
                    }

                    public static Type forNumber(int i10) {
                        if (i10 == 0) {
                            return UNKNOWN_TYPE;
                        }
                        if (i10 == 1) {
                            return LOGO;
                        }
                        if (i10 == 2) {
                            return IMAGE;
                        }
                        if (i10 != 3) {
                            return null;
                        }
                        return VIDEO;
                    }

                    public static Internal.EnumLiteMap<Type> internalGetValueMap() {
                        return f47573g;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47575a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        if (this != UNRECOGNIZED) {
                            return this.value;
                        }
                        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                    }

                    @Deprecated
                    public static Type valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public static final class a extends GeneratedMessageLite.Builder implements b {
                    public a clearType() {
                        copyOnWrite();
                        ((Native) this.instance).clearType();
                        return this;
                    }

                    @Override // com.moloco.sdk.Init.SDKInitResponse.AdUnit.b
                    public Type getType() {
                        return ((Native) this.instance).getType();
                    }

                    @Override // com.moloco.sdk.Init.SDKInitResponse.AdUnit.b
                    public int getTypeValue() {
                        return ((Native) this.instance).getTypeValue();
                    }

                    public a setType(Type type) {
                        copyOnWrite();
                        ((Native) this.instance).e(type);
                        return this;
                    }

                    public a setTypeValue(int i10) {
                        copyOnWrite();
                        ((Native) this.instance).setTypeValue(i10);
                        return this;
                    }

                    private a() {
                        super(Native.DEFAULT_INSTANCE);
                    }
                }

                static {
                    Native r02 = new Native();
                    DEFAULT_INSTANCE = r02;
                    GeneratedMessageLite.registerDefaultInstance(Native.class, r02);
                }

                private Native() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void clearType() {
                    this.type_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void e(Type type) {
                    this.type_ = type.getNumber();
                }

                public static Native getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static a newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static Native parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Native) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Native parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Native> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setTypeValue(int i10) {
                    this.type_ = i10;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47594a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Native();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"type_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Native> defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                synchronized (Native.class) {
                                    try {
                                        defaultInstanceBasedParser = PARSER;
                                        if (defaultInstanceBasedParser == null) {
                                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                            PARSER = defaultInstanceBasedParser;
                                        }
                                    } finally {
                                    }
                                    break;
                                }
                            }
                            return defaultInstanceBasedParser;
                        case 6:
                            return (byte) 1;
                        case 7:
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.AdUnit.b
                public Type getType() {
                    Type typeForNumber = Type.forNumber(this.type_);
                    return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.AdUnit.b
                public int getTypeValue() {
                    return this.type_;
                }

                public static a newBuilder(Native r12) {
                    return DEFAULT_INSTANCE.createBuilder(r12);
                }

                public static Native parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Native) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Native parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Native parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Native parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Native parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Native parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Native parseFrom(InputStream inputStream) throws IOException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Native parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Native parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Native parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Native) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder implements a {
                public a clearAdFrequency() {
                    copyOnWrite();
                    ((AdUnit) this.instance).r();
                    return this;
                }

                public a clearBidFloor() {
                    copyOnWrite();
                    ((AdUnit) this.instance).s();
                    return this;
                }

                public a clearId() {
                    copyOnWrite();
                    ((AdUnit) this.instance).t();
                    return this;
                }

                public a clearName() {
                    copyOnWrite();
                    ((AdUnit) this.instance).clearName();
                    return this;
                }

                public a clearNative() {
                    copyOnWrite();
                    ((AdUnit) this.instance).u();
                    return this;
                }

                public a clearType() {
                    copyOnWrite();
                    ((AdUnit) this.instance).clearType();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public int getAdFrequency() {
                    return ((AdUnit) this.instance).getAdFrequency();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public float getBidFloor() {
                    return ((AdUnit) this.instance).getBidFloor();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public String getId() {
                    return ((AdUnit) this.instance).getId();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public ByteString getIdBytes() {
                    return ((AdUnit) this.instance).getIdBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public String getName() {
                    return ((AdUnit) this.instance).getName();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public ByteString getNameBytes() {
                    return ((AdUnit) this.instance).getNameBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public Native getNative() {
                    return ((AdUnit) this.instance).getNative();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public InventoryType getType() {
                    return ((AdUnit) this.instance).getType();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public int getTypeValue() {
                    return ((AdUnit) this.instance).getTypeValue();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.a
                public boolean hasNative() {
                    return ((AdUnit) this.instance).hasNative();
                }

                public a mergeNative(Native r22) {
                    copyOnWrite();
                    ((AdUnit) this.instance).v(r22);
                    return this;
                }

                public a setAdFrequency(int i10) {
                    copyOnWrite();
                    ((AdUnit) this.instance).w(i10);
                    return this;
                }

                public a setBidFloor(float f10) {
                    copyOnWrite();
                    ((AdUnit) this.instance).x(f10);
                    return this;
                }

                public a setId(String str) {
                    copyOnWrite();
                    ((AdUnit) this.instance).y(str);
                    return this;
                }

                public a setIdBytes(ByteString byteString) {
                    copyOnWrite();
                    ((AdUnit) this.instance).z(byteString);
                    return this;
                }

                public a setName(String str) {
                    copyOnWrite();
                    ((AdUnit) this.instance).setName(str);
                    return this;
                }

                public a setNameBytes(ByteString byteString) {
                    copyOnWrite();
                    ((AdUnit) this.instance).setNameBytes(byteString);
                    return this;
                }

                public a setNative(Native r22) {
                    copyOnWrite();
                    ((AdUnit) this.instance).A(r22);
                    return this;
                }

                public a setType(InventoryType inventoryType) {
                    copyOnWrite();
                    ((AdUnit) this.instance).B(inventoryType);
                    return this;
                }

                public a setTypeValue(int i10) {
                    copyOnWrite();
                    ((AdUnit) this.instance).setTypeValue(i10);
                    return this;
                }

                private a() {
                    super(AdUnit.DEFAULT_INSTANCE);
                }

                public a setNative(Native.a aVar) {
                    copyOnWrite();
                    ((AdUnit) this.instance).A((Native) aVar.build());
                    return this;
                }
            }

            public interface b extends MessageLiteOrBuilder {
                Native.Type getType();

                int getTypeValue();
            }

            static {
                AdUnit adUnit = new AdUnit();
                DEFAULT_INSTANCE = adUnit;
                GeneratedMessageLite.registerDefaultInstance(AdUnit.class, adUnit);
            }

            private AdUnit() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void A(Native r12) {
                r12.getClass();
                this.native_ = r12;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void B(InventoryType inventoryType) {
                this.type_ = inventoryType.getNumber();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearName() {
                this.name_ = getDefaultInstance().getName();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearType() {
                this.type_ = 0;
            }

            public static AdUnit getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static AdUnit parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (AdUnit) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static AdUnit parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<AdUnit> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void r() {
                this.adFrequency_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void s() {
                this.bidFloor_ = 0.0f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setName(String str) {
                str.getClass();
                this.name_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNameBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.name_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTypeValue(int i10) {
                this.type_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void t() {
                this.id_ = getDefaultInstance().getId();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void u() {
                this.native_ = null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void v(Native r32) {
                r32.getClass();
                Native r02 = this.native_;
                if (r02 == null || r02 == Native.getDefaultInstance()) {
                    this.native_ = r32;
                } else {
                    this.native_ = (Native) ((Native.a) Native.newBuilder(this.native_).mergeFrom(r32)).buildPartial();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void w(int i10) {
                this.adFrequency_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void x(float f10) {
                this.bidFloor_ = f10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void y(String str) {
                str.getClass();
                this.id_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void z(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.id_ = byteString.toStringUtf8();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new AdUnit();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u0004\u0004\u0001\u0005Ȉ\u0006\t", new Object[]{"id_", "type_", "adFrequency_", "bidFloor_", "name_", "native_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<AdUnit> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (AdUnit.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public int getAdFrequency() {
                return this.adFrequency_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public float getBidFloor() {
                return this.bidFloor_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public String getId() {
                return this.id_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public ByteString getIdBytes() {
                return ByteString.copyFromUtf8(this.id_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public String getName() {
                return this.name_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public ByteString getNameBytes() {
                return ByteString.copyFromUtf8(this.name_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public Native getNative() {
                Native r02 = this.native_;
                return r02 == null ? Native.getDefaultInstance() : r02;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public InventoryType getType() {
                InventoryType inventoryTypeForNumber = InventoryType.forNumber(this.type_);
                return inventoryTypeForNumber == null ? InventoryType.UNRECOGNIZED : inventoryTypeForNumber;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public int getTypeValue() {
                return this.type_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.a
            public boolean hasNative() {
                return this.native_ != null;
            }

            public static a newBuilder(AdUnit adUnit) {
                return DEFAULT_INSTANCE.createBuilder(adUnit);
            }

            public static AdUnit parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AdUnit) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static AdUnit parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static AdUnit parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static AdUnit parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static AdUnit parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static AdUnit parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static AdUnit parseFrom(InputStream inputStream) throws IOException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static AdUnit parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static AdUnit parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static AdUnit parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AdUnit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class BidTokenConfig extends GeneratedMessageLite<BidTokenConfig, a> implements b {
            public static final int BID_TOKEN_URL_FIELD_NUMBER = 2;
            private static final BidTokenConfig DEFAULT_INSTANCE;
            private static volatile Parser<BidTokenConfig> PARSER;
            private String bidTokenUrl_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements b {
                public a clearBidTokenUrl() {
                    copyOnWrite();
                    ((BidTokenConfig) this.instance).e();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.b
                public String getBidTokenUrl() {
                    return ((BidTokenConfig) this.instance).getBidTokenUrl();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.b
                public ByteString getBidTokenUrlBytes() {
                    return ((BidTokenConfig) this.instance).getBidTokenUrlBytes();
                }

                public a setBidTokenUrl(String str) {
                    copyOnWrite();
                    ((BidTokenConfig) this.instance).f(str);
                    return this;
                }

                public a setBidTokenUrlBytes(ByteString byteString) {
                    copyOnWrite();
                    ((BidTokenConfig) this.instance).g(byteString);
                    return this;
                }

                private a() {
                    super(BidTokenConfig.DEFAULT_INSTANCE);
                }
            }

            static {
                BidTokenConfig bidTokenConfig = new BidTokenConfig();
                DEFAULT_INSTANCE = bidTokenConfig;
                GeneratedMessageLite.registerDefaultInstance(BidTokenConfig.class, bidTokenConfig);
            }

            private BidTokenConfig() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                this.bidTokenUrl_ = getDefaultInstance().getBidTokenUrl();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f(String str) {
                str.getClass();
                this.bidTokenUrl_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.bidTokenUrl_ = byteString.toStringUtf8();
            }

            public static BidTokenConfig getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static BidTokenConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BidTokenConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static BidTokenConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<BidTokenConfig> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new BidTokenConfig();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"bidTokenUrl_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<BidTokenConfig> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (BidTokenConfig.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.b
            public String getBidTokenUrl() {
                return this.bidTokenUrl_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.b
            public ByteString getBidTokenUrlBytes() {
                return ByteString.copyFromUtf8(this.bidTokenUrl_);
            }

            public static a newBuilder(BidTokenConfig bidTokenConfig) {
                return DEFAULT_INSTANCE.createBuilder(bidTokenConfig);
            }

            public static BidTokenConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BidTokenConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static BidTokenConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static BidTokenConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static BidTokenConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static BidTokenConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static BidTokenConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static BidTokenConfig parseFrom(InputStream inputStream) throws IOException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static BidTokenConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static BidTokenConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static BidTokenConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BidTokenConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class CrashReportingConfig extends GeneratedMessageLite<CrashReportingConfig, a> implements d {
            private static final CrashReportingConfig DEFAULT_INSTANCE;
            public static final int ENABLED_FIELD_NUMBER = 1;
            private static volatile Parser<CrashReportingConfig> PARSER = null;
            public static final int URL_FIELD_NUMBER = 2;
            private boolean enabled_;
            private String url_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements d {
                public a clearEnabled() {
                    copyOnWrite();
                    ((CrashReportingConfig) this.instance).clearEnabled();
                    return this;
                }

                public a clearUrl() {
                    copyOnWrite();
                    ((CrashReportingConfig) this.instance).g();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.d
                public boolean getEnabled() {
                    return ((CrashReportingConfig) this.instance).getEnabled();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.d
                public String getUrl() {
                    return ((CrashReportingConfig) this.instance).getUrl();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.d
                public ByteString getUrlBytes() {
                    return ((CrashReportingConfig) this.instance).getUrlBytes();
                }

                public a setEnabled(boolean z10) {
                    copyOnWrite();
                    ((CrashReportingConfig) this.instance).setEnabled(z10);
                    return this;
                }

                public a setUrl(String str) {
                    copyOnWrite();
                    ((CrashReportingConfig) this.instance).h(str);
                    return this;
                }

                public a setUrlBytes(ByteString byteString) {
                    copyOnWrite();
                    ((CrashReportingConfig) this.instance).i(byteString);
                    return this;
                }

                private a() {
                    super(CrashReportingConfig.DEFAULT_INSTANCE);
                }
            }

            static {
                CrashReportingConfig crashReportingConfig = new CrashReportingConfig();
                DEFAULT_INSTANCE = crashReportingConfig;
                GeneratedMessageLite.registerDefaultInstance(CrashReportingConfig.class, crashReportingConfig);
            }

            private CrashReportingConfig() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnabled() {
                this.enabled_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g() {
                this.url_ = getDefaultInstance().getUrl();
            }

            public static CrashReportingConfig getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h(String str) {
                str.getClass();
                this.url_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.url_ = byteString.toStringUtf8();
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static CrashReportingConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (CrashReportingConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static CrashReportingConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<CrashReportingConfig> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnabled(boolean z10) {
                this.enabled_ = z10;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new CrashReportingConfig();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002Ȉ", new Object[]{"enabled_", "url_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<CrashReportingConfig> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (CrashReportingConfig.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.d
            public boolean getEnabled() {
                return this.enabled_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.d
            public String getUrl() {
                return this.url_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.d
            public ByteString getUrlBytes() {
                return ByteString.copyFromUtf8(this.url_);
            }

            public static a newBuilder(CrashReportingConfig crashReportingConfig) {
                return DEFAULT_INSTANCE.createBuilder(crashReportingConfig);
            }

            public static CrashReportingConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (CrashReportingConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static CrashReportingConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static CrashReportingConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static CrashReportingConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static CrashReportingConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static CrashReportingConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static CrashReportingConfig parseFrom(InputStream inputStream) throws IOException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static CrashReportingConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static CrashReportingConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static CrashReportingConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (CrashReportingConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class DirectAdsConfig extends GeneratedMessageLite<DirectAdsConfig, a> implements e {
            private static final DirectAdsConfig DEFAULT_INSTANCE;
            private static volatile Parser<DirectAdsConfig> PARSER = null;
            public static final int URL_FIELD_NUMBER = 1;
            private String url_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements e {
                public a clearUrl() {
                    copyOnWrite();
                    ((DirectAdsConfig) this.instance).e();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.e
                public String getUrl() {
                    return ((DirectAdsConfig) this.instance).getUrl();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.e
                public ByteString getUrlBytes() {
                    return ((DirectAdsConfig) this.instance).getUrlBytes();
                }

                public a setUrl(String str) {
                    copyOnWrite();
                    ((DirectAdsConfig) this.instance).f(str);
                    return this;
                }

                public a setUrlBytes(ByteString byteString) {
                    copyOnWrite();
                    ((DirectAdsConfig) this.instance).g(byteString);
                    return this;
                }

                private a() {
                    super(DirectAdsConfig.DEFAULT_INSTANCE);
                }
            }

            static {
                DirectAdsConfig directAdsConfig = new DirectAdsConfig();
                DEFAULT_INSTANCE = directAdsConfig;
                GeneratedMessageLite.registerDefaultInstance(DirectAdsConfig.class, directAdsConfig);
            }

            private DirectAdsConfig() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                this.url_ = getDefaultInstance().getUrl();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f(String str) {
                str.getClass();
                this.url_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.url_ = byteString.toStringUtf8();
            }

            public static DirectAdsConfig getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static DirectAdsConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (DirectAdsConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static DirectAdsConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<DirectAdsConfig> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new DirectAdsConfig();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"url_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<DirectAdsConfig> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (DirectAdsConfig.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.e
            public String getUrl() {
                return this.url_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.e
            public ByteString getUrlBytes() {
                return ByteString.copyFromUtf8(this.url_);
            }

            public static a newBuilder(DirectAdsConfig directAdsConfig) {
                return DEFAULT_INSTANCE.createBuilder(directAdsConfig);
            }

            public static DirectAdsConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DirectAdsConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static DirectAdsConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static DirectAdsConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static DirectAdsConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static DirectAdsConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static DirectAdsConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static DirectAdsConfig parseFrom(InputStream inputStream) throws IOException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static DirectAdsConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static DirectAdsConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static DirectAdsConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DirectAdsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class EventCollectionConfig extends GeneratedMessageLite<EventCollectionConfig, a> implements f {
            public static final int APP_BACKGROUND_TRACKING_URL_FIELD_NUMBER = 3;
            public static final int APP_FOREGROUND_TRACKING_URL_FIELD_NUMBER = 4;
            private static final EventCollectionConfig DEFAULT_INSTANCE;
            public static final int EVENT_COLLECTION_ENABLED_FIELD_NUMBER = 1;
            public static final int MREF_COLLECTION_ENABLED_FIELD_NUMBER = 2;
            private static volatile Parser<EventCollectionConfig> PARSER;
            private String appBackgroundTrackingUrl_ = "";
            private String appForegroundTrackingUrl_ = "";
            private boolean eventCollectionEnabled_;
            private boolean mrefCollectionEnabled_;

            public static final class a extends GeneratedMessageLite.Builder implements f {
                public a clearAppBackgroundTrackingUrl() {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).l();
                    return this;
                }

                public a clearAppForegroundTrackingUrl() {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).m();
                    return this;
                }

                public a clearEventCollectionEnabled() {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).n();
                    return this;
                }

                public a clearMrefCollectionEnabled() {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).o();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.f
                public String getAppBackgroundTrackingUrl() {
                    return ((EventCollectionConfig) this.instance).getAppBackgroundTrackingUrl();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.f
                public ByteString getAppBackgroundTrackingUrlBytes() {
                    return ((EventCollectionConfig) this.instance).getAppBackgroundTrackingUrlBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.f
                public String getAppForegroundTrackingUrl() {
                    return ((EventCollectionConfig) this.instance).getAppForegroundTrackingUrl();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.f
                public ByteString getAppForegroundTrackingUrlBytes() {
                    return ((EventCollectionConfig) this.instance).getAppForegroundTrackingUrlBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.f
                public boolean getEventCollectionEnabled() {
                    return ((EventCollectionConfig) this.instance).getEventCollectionEnabled();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.f
                public boolean getMrefCollectionEnabled() {
                    return ((EventCollectionConfig) this.instance).getMrefCollectionEnabled();
                }

                public a setAppBackgroundTrackingUrl(String str) {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).p(str);
                    return this;
                }

                public a setAppBackgroundTrackingUrlBytes(ByteString byteString) {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).q(byteString);
                    return this;
                }

                public a setAppForegroundTrackingUrl(String str) {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).r(str);
                    return this;
                }

                public a setAppForegroundTrackingUrlBytes(ByteString byteString) {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).s(byteString);
                    return this;
                }

                public a setEventCollectionEnabled(boolean z10) {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).t(z10);
                    return this;
                }

                public a setMrefCollectionEnabled(boolean z10) {
                    copyOnWrite();
                    ((EventCollectionConfig) this.instance).u(z10);
                    return this;
                }

                private a() {
                    super(EventCollectionConfig.DEFAULT_INSTANCE);
                }
            }

            static {
                EventCollectionConfig eventCollectionConfig = new EventCollectionConfig();
                DEFAULT_INSTANCE = eventCollectionConfig;
                GeneratedMessageLite.registerDefaultInstance(EventCollectionConfig.class, eventCollectionConfig);
            }

            private EventCollectionConfig() {
            }

            public static EventCollectionConfig getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l() {
                this.appBackgroundTrackingUrl_ = getDefaultInstance().getAppBackgroundTrackingUrl();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m() {
                this.appForegroundTrackingUrl_ = getDefaultInstance().getAppForegroundTrackingUrl();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void n() {
                this.eventCollectionEnabled_ = false;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void o() {
                this.mrefCollectionEnabled_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void p(String str) {
                str.getClass();
                this.appBackgroundTrackingUrl_ = str;
            }

            public static EventCollectionConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (EventCollectionConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static EventCollectionConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<EventCollectionConfig> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void q(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.appBackgroundTrackingUrl_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void r(String str) {
                str.getClass();
                this.appForegroundTrackingUrl_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void s(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.appForegroundTrackingUrl_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void t(boolean z10) {
                this.eventCollectionEnabled_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void u(boolean z10) {
                this.mrefCollectionEnabled_ = z10;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new EventCollectionConfig();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003Ȉ\u0004Ȉ", new Object[]{"eventCollectionEnabled_", "mrefCollectionEnabled_", "appBackgroundTrackingUrl_", "appForegroundTrackingUrl_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<EventCollectionConfig> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (EventCollectionConfig.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.f
            public String getAppBackgroundTrackingUrl() {
                return this.appBackgroundTrackingUrl_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.f
            public ByteString getAppBackgroundTrackingUrlBytes() {
                return ByteString.copyFromUtf8(this.appBackgroundTrackingUrl_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.f
            public String getAppForegroundTrackingUrl() {
                return this.appForegroundTrackingUrl_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.f
            public ByteString getAppForegroundTrackingUrlBytes() {
                return ByteString.copyFromUtf8(this.appForegroundTrackingUrl_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.f
            public boolean getEventCollectionEnabled() {
                return this.eventCollectionEnabled_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.f
            public boolean getMrefCollectionEnabled() {
                return this.mrefCollectionEnabled_;
            }

            public static a newBuilder(EventCollectionConfig eventCollectionConfig) {
                return DEFAULT_INSTANCE.createBuilder(eventCollectionConfig);
            }

            public static EventCollectionConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (EventCollectionConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static EventCollectionConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static EventCollectionConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static EventCollectionConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static EventCollectionConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static EventCollectionConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static EventCollectionConfig parseFrom(InputStream inputStream) throws IOException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static EventCollectionConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static EventCollectionConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static EventCollectionConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (EventCollectionConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class ExperimentalFeatureFlag extends GeneratedMessageLite<ExperimentalFeatureFlag, a> implements g {
            private static final ExperimentalFeatureFlag DEFAULT_INSTANCE;
            public static final int NAME_FIELD_NUMBER = 1;
            private static volatile Parser<ExperimentalFeatureFlag> PARSER = null;
            public static final int VALUE_FIELD_NUMBER = 2;
            private String name_ = "";
            private String value_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements g {
                public a clearName() {
                    copyOnWrite();
                    ((ExperimentalFeatureFlag) this.instance).clearName();
                    return this;
                }

                public a clearValue() {
                    copyOnWrite();
                    ((ExperimentalFeatureFlag) this.instance).clearValue();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.g
                public String getName() {
                    return ((ExperimentalFeatureFlag) this.instance).getName();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.g
                public ByteString getNameBytes() {
                    return ((ExperimentalFeatureFlag) this.instance).getNameBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.g
                public String getValue() {
                    return ((ExperimentalFeatureFlag) this.instance).getValue();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.g
                public ByteString getValueBytes() {
                    return ((ExperimentalFeatureFlag) this.instance).getValueBytes();
                }

                public a setName(String str) {
                    copyOnWrite();
                    ((ExperimentalFeatureFlag) this.instance).setName(str);
                    return this;
                }

                public a setNameBytes(ByteString byteString) {
                    copyOnWrite();
                    ((ExperimentalFeatureFlag) this.instance).setNameBytes(byteString);
                    return this;
                }

                public a setValue(String str) {
                    copyOnWrite();
                    ((ExperimentalFeatureFlag) this.instance).setValue(str);
                    return this;
                }

                public a setValueBytes(ByteString byteString) {
                    copyOnWrite();
                    ((ExperimentalFeatureFlag) this.instance).setValueBytes(byteString);
                    return this;
                }

                private a() {
                    super(ExperimentalFeatureFlag.DEFAULT_INSTANCE);
                }
            }

            static {
                ExperimentalFeatureFlag experimentalFeatureFlag = new ExperimentalFeatureFlag();
                DEFAULT_INSTANCE = experimentalFeatureFlag;
                GeneratedMessageLite.registerDefaultInstance(ExperimentalFeatureFlag.class, experimentalFeatureFlag);
            }

            private ExperimentalFeatureFlag() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearName() {
                this.name_ = getDefaultInstance().getName();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearValue() {
                this.value_ = getDefaultInstance().getValue();
            }

            public static ExperimentalFeatureFlag getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static ExperimentalFeatureFlag parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ExperimentalFeatureFlag parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ExperimentalFeatureFlag> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setName(String str) {
                str.getClass();
                this.name_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNameBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.name_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setValue(String str) {
                str.getClass();
                this.value_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setValueBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.value_ = byteString.toStringUtf8();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ExperimentalFeatureFlag();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "value_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ExperimentalFeatureFlag> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (ExperimentalFeatureFlag.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.g
            public String getName() {
                return this.name_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.g
            public ByteString getNameBytes() {
                return ByteString.copyFromUtf8(this.name_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.g
            public String getValue() {
                return this.value_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.g
            public ByteString getValueBytes() {
                return ByteString.copyFromUtf8(this.value_);
            }

            public static a newBuilder(ExperimentalFeatureFlag experimentalFeatureFlag) {
                return DEFAULT_INSTANCE.createBuilder(experimentalFeatureFlag);
            }

            public static ExperimentalFeatureFlag parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ExperimentalFeatureFlag parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ExperimentalFeatureFlag parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ExperimentalFeatureFlag parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ExperimentalFeatureFlag parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ExperimentalFeatureFlag parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ExperimentalFeatureFlag parseFrom(InputStream inputStream) throws IOException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ExperimentalFeatureFlag parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ExperimentalFeatureFlag parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ExperimentalFeatureFlag parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ExperimentalFeatureFlag) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Geo extends GeneratedMessageLite<Geo, a> implements h {
            public static final int CITY_FIELD_NUMBER = 6;
            public static final int COUNTRY_ISO2_CODE_FIELD_NUMBER = 2;
            public static final int COUNTRY_ISO3_CODE_FIELD_NUMBER = 1;
            private static final Geo DEFAULT_INSTANCE;
            public static final int LATITUDE_FIELD_NUMBER = 3;
            public static final int LONGITUDE_FIELD_NUMBER = 4;
            private static volatile Parser<Geo> PARSER = null;
            public static final int REGION_FIELD_NUMBER = 7;
            public static final int ZIP_CODE_FIELD_NUMBER = 5;
            private float latitude_;
            private float longitude_;
            private String countryIso3Code_ = "";
            private String countryIso2Code_ = "";
            private String zipCode_ = "";
            private String city_ = "";
            private String region_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements h {
                public a clearCity() {
                    copyOnWrite();
                    ((Geo) this.instance).u();
                    return this;
                }

                public a clearCountryIso2Code() {
                    copyOnWrite();
                    ((Geo) this.instance).v();
                    return this;
                }

                public a clearCountryIso3Code() {
                    copyOnWrite();
                    ((Geo) this.instance).w();
                    return this;
                }

                public a clearLatitude() {
                    copyOnWrite();
                    ((Geo) this.instance).x();
                    return this;
                }

                public a clearLongitude() {
                    copyOnWrite();
                    ((Geo) this.instance).y();
                    return this;
                }

                public a clearRegion() {
                    copyOnWrite();
                    ((Geo) this.instance).z();
                    return this;
                }

                public a clearZipCode() {
                    copyOnWrite();
                    ((Geo) this.instance).A();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public String getCity() {
                    return ((Geo) this.instance).getCity();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public ByteString getCityBytes() {
                    return ((Geo) this.instance).getCityBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public String getCountryIso2Code() {
                    return ((Geo) this.instance).getCountryIso2Code();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public ByteString getCountryIso2CodeBytes() {
                    return ((Geo) this.instance).getCountryIso2CodeBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public String getCountryIso3Code() {
                    return ((Geo) this.instance).getCountryIso3Code();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public ByteString getCountryIso3CodeBytes() {
                    return ((Geo) this.instance).getCountryIso3CodeBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public float getLatitude() {
                    return ((Geo) this.instance).getLatitude();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public float getLongitude() {
                    return ((Geo) this.instance).getLongitude();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public String getRegion() {
                    return ((Geo) this.instance).getRegion();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public ByteString getRegionBytes() {
                    return ((Geo) this.instance).getRegionBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public String getZipCode() {
                    return ((Geo) this.instance).getZipCode();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.h
                public ByteString getZipCodeBytes() {
                    return ((Geo) this.instance).getZipCodeBytes();
                }

                public a setCity(String str) {
                    copyOnWrite();
                    ((Geo) this.instance).B(str);
                    return this;
                }

                public a setCityBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Geo) this.instance).C(byteString);
                    return this;
                }

                public a setCountryIso2Code(String str) {
                    copyOnWrite();
                    ((Geo) this.instance).D(str);
                    return this;
                }

                public a setCountryIso2CodeBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Geo) this.instance).E(byteString);
                    return this;
                }

                public a setCountryIso3Code(String str) {
                    copyOnWrite();
                    ((Geo) this.instance).F(str);
                    return this;
                }

                public a setCountryIso3CodeBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Geo) this.instance).G(byteString);
                    return this;
                }

                public a setLatitude(float f10) {
                    copyOnWrite();
                    ((Geo) this.instance).H(f10);
                    return this;
                }

                public a setLongitude(float f10) {
                    copyOnWrite();
                    ((Geo) this.instance).I(f10);
                    return this;
                }

                public a setRegion(String str) {
                    copyOnWrite();
                    ((Geo) this.instance).J(str);
                    return this;
                }

                public a setRegionBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Geo) this.instance).K(byteString);
                    return this;
                }

                public a setZipCode(String str) {
                    copyOnWrite();
                    ((Geo) this.instance).L(str);
                    return this;
                }

                public a setZipCodeBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Geo) this.instance).M(byteString);
                    return this;
                }

                private a() {
                    super(Geo.DEFAULT_INSTANCE);
                }
            }

            static {
                Geo geo = new Geo();
                DEFAULT_INSTANCE = geo;
                GeneratedMessageLite.registerDefaultInstance(Geo.class, geo);
            }

            private Geo() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void A() {
                this.zipCode_ = getDefaultInstance().getZipCode();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void B(String str) {
                str.getClass();
                this.city_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void C(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.city_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void D(String str) {
                str.getClass();
                this.countryIso2Code_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void E(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.countryIso2Code_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void F(String str) {
                str.getClass();
                this.countryIso3Code_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void G(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.countryIso3Code_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void H(float f10) {
                this.latitude_ = f10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void I(float f10) {
                this.longitude_ = f10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void J(String str) {
                str.getClass();
                this.region_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void K(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.region_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void L(String str) {
                str.getClass();
                this.zipCode_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void M(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.zipCode_ = byteString.toStringUtf8();
            }

            public static Geo getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Geo parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Geo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Geo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Geo> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void u() {
                this.city_ = getDefaultInstance().getCity();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void v() {
                this.countryIso2Code_ = getDefaultInstance().getCountryIso2Code();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void w() {
                this.countryIso3Code_ = getDefaultInstance().getCountryIso3Code();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void x() {
                this.latitude_ = 0.0f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void y() {
                this.longitude_ = 0.0f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void z() {
                this.region_ = getDefaultInstance().getRegion();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Geo();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0001\u0004\u0001\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"countryIso3Code_", "countryIso2Code_", "latitude_", "longitude_", "zipCode_", "city_", "region_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Geo> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (Geo.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public String getCity() {
                return this.city_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public ByteString getCityBytes() {
                return ByteString.copyFromUtf8(this.city_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public String getCountryIso2Code() {
                return this.countryIso2Code_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public ByteString getCountryIso2CodeBytes() {
                return ByteString.copyFromUtf8(this.countryIso2Code_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public String getCountryIso3Code() {
                return this.countryIso3Code_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public ByteString getCountryIso3CodeBytes() {
                return ByteString.copyFromUtf8(this.countryIso3Code_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public float getLatitude() {
                return this.latitude_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public float getLongitude() {
                return this.longitude_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public String getRegion() {
                return this.region_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public ByteString getRegionBytes() {
                return ByteString.copyFromUtf8(this.region_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public String getZipCode() {
                return this.zipCode_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.h
            public ByteString getZipCodeBytes() {
                return ByteString.copyFromUtf8(this.zipCode_);
            }

            public static a newBuilder(Geo geo) {
                return DEFAULT_INSTANCE.createBuilder(geo);
            }

            public static Geo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Geo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Geo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Geo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Geo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Geo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Geo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Geo parseFrom(InputStream inputStream) throws IOException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Geo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Geo parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Geo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Geo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class ILRDConfig extends GeneratedMessageLite<ILRDConfig, b> implements i {
            private static final ILRDConfig DEFAULT_INSTANCE;
            public static final int ENABLED_FIELD_NUMBER = 1;
            public static final int MAX_BATCH_SIZE_FIELD_NUMBER = 5;
            public static final int MAX_SESSION_LEN_FIELD_NUMBER = 6;
            private static volatile Parser<ILRDConfig> PARSER = null;
            public static final int RAW_IMP_URL_FIELD_NUMBER = 2;
            public static final int RETRY_COUNT_FIELD_NUMBER = 4;
            public static final int SESSION_EXP_FIELD_NUMBER = 3;
            public static final int SUPPORTED_NETWORKS_FIELD_NUMBER = 8;
            public static final int UPLOAD_INTERVAL_FIELD_NUMBER = 7;
            private static final Internal.ListAdapter.Converter<Integer, SupportedNetworks> supportedNetworks_converter_ = new a();
            private boolean enabled_;
            private int maxBatchSize_;
            private int maxSessionLen_;
            private int retryCount_;
            private int sessionExp_;
            private int supportedNetworksMemoizedSerializedSize;
            private int uploadInterval_;
            private String rawImpUrl_ = "";
            private Internal.IntList supportedNetworks_ = GeneratedMessageLite.emptyIntList();

            class a implements Internal.ListAdapter.Converter {
                a() {
                }

                @Override // com.google.protobuf.Internal.ListAdapter.Converter
                public SupportedNetworks convert(Integer num) {
                    SupportedNetworks supportedNetworksForNumber = SupportedNetworks.forNumber(num.intValue());
                    return supportedNetworksForNumber == null ? SupportedNetworks.UNRECOGNIZED : supportedNetworksForNumber;
                }
            }

            public static final class b extends GeneratedMessageLite.Builder implements i {
                public b addAllSupportedNetworks(Iterable<? extends SupportedNetworks> iterable) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).x(iterable);
                    return this;
                }

                public b addAllSupportedNetworksValue(Iterable<Integer> iterable) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).y(iterable);
                    return this;
                }

                public b addSupportedNetworks(SupportedNetworks supportedNetworks) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).z(supportedNetworks);
                    return this;
                }

                public b addSupportedNetworksValue(int i10) {
                    ((ILRDConfig) this.instance).A(i10);
                    return this;
                }

                public b clearEnabled() {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).clearEnabled();
                    return this;
                }

                public b clearMaxBatchSize() {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).clearMaxBatchSize();
                    return this;
                }

                public b clearMaxSessionLen() {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).B();
                    return this;
                }

                public b clearRawImpUrl() {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).C();
                    return this;
                }

                public b clearRetryCount() {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).D();
                    return this;
                }

                public b clearSessionExp() {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).E();
                    return this;
                }

                public b clearSupportedNetworks() {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).F();
                    return this;
                }

                public b clearUploadInterval() {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).G();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public boolean getEnabled() {
                    return ((ILRDConfig) this.instance).getEnabled();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public int getMaxBatchSize() {
                    return ((ILRDConfig) this.instance).getMaxBatchSize();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public int getMaxSessionLen() {
                    return ((ILRDConfig) this.instance).getMaxSessionLen();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public String getRawImpUrl() {
                    return ((ILRDConfig) this.instance).getRawImpUrl();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public ByteString getRawImpUrlBytes() {
                    return ((ILRDConfig) this.instance).getRawImpUrlBytes();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public int getRetryCount() {
                    return ((ILRDConfig) this.instance).getRetryCount();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public int getSessionExp() {
                    return ((ILRDConfig) this.instance).getSessionExp();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public SupportedNetworks getSupportedNetworks(int i10) {
                    return ((ILRDConfig) this.instance).getSupportedNetworks(i10);
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public int getSupportedNetworksCount() {
                    return ((ILRDConfig) this.instance).getSupportedNetworksCount();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public List<SupportedNetworks> getSupportedNetworksList() {
                    return ((ILRDConfig) this.instance).getSupportedNetworksList();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public int getSupportedNetworksValue(int i10) {
                    return ((ILRDConfig) this.instance).getSupportedNetworksValue(i10);
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public List<Integer> getSupportedNetworksValueList() {
                    return Collections.unmodifiableList(((ILRDConfig) this.instance).getSupportedNetworksValueList());
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.i
                public int getUploadInterval() {
                    return ((ILRDConfig) this.instance).getUploadInterval();
                }

                public b setEnabled(boolean z10) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).setEnabled(z10);
                    return this;
                }

                public b setMaxBatchSize(int i10) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).setMaxBatchSize(i10);
                    return this;
                }

                public b setMaxSessionLen(int i10) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).I(i10);
                    return this;
                }

                public b setRawImpUrl(String str) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).J(str);
                    return this;
                }

                public b setRawImpUrlBytes(ByteString byteString) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).K(byteString);
                    return this;
                }

                public b setRetryCount(int i10) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).L(i10);
                    return this;
                }

                public b setSessionExp(int i10) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).M(i10);
                    return this;
                }

                public b setSupportedNetworks(int i10, SupportedNetworks supportedNetworks) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).N(i10, supportedNetworks);
                    return this;
                }

                public b setSupportedNetworksValue(int i10, int i11) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).O(i10, i11);
                    return this;
                }

                public b setUploadInterval(int i10) {
                    copyOnWrite();
                    ((ILRDConfig) this.instance).P(i10);
                    return this;
                }

                private b() {
                    super(ILRDConfig.DEFAULT_INSTANCE);
                }
            }

            static {
                ILRDConfig iLRDConfig = new ILRDConfig();
                DEFAULT_INSTANCE = iLRDConfig;
                GeneratedMessageLite.registerDefaultInstance(ILRDConfig.class, iLRDConfig);
            }

            private ILRDConfig() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void A(int i10) {
                H();
                this.supportedNetworks_.addInt(i10);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void B() {
                this.maxSessionLen_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void C() {
                this.rawImpUrl_ = getDefaultInstance().getRawImpUrl();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void D() {
                this.retryCount_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void E() {
                this.sessionExp_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void F() {
                this.supportedNetworks_ = GeneratedMessageLite.emptyIntList();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void G() {
                this.uploadInterval_ = 0;
            }

            private void H() {
                Internal.IntList intList = this.supportedNetworks_;
                if (intList.isModifiable()) {
                    return;
                }
                this.supportedNetworks_ = GeneratedMessageLite.mutableCopy(intList);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void I(int i10) {
                this.maxSessionLen_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void J(String str) {
                str.getClass();
                this.rawImpUrl_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void K(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.rawImpUrl_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void L(int i10) {
                this.retryCount_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void M(int i10) {
                this.sessionExp_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void N(int i10, SupportedNetworks supportedNetworks) {
                supportedNetworks.getClass();
                H();
                this.supportedNetworks_.setInt(i10, supportedNetworks.getNumber());
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void O(int i10, int i11) {
                H();
                this.supportedNetworks_.setInt(i10, i11);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void P(int i10) {
                this.uploadInterval_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnabled() {
                this.enabled_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearMaxBatchSize() {
                this.maxBatchSize_ = 0;
            }

            public static ILRDConfig getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static b newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static ILRDConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ILRDConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ILRDConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ILRDConfig> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnabled(boolean z10) {
                this.enabled_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setMaxBatchSize(int i10) {
                this.maxBatchSize_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void x(Iterable iterable) {
                H();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    this.supportedNetworks_.addInt(((SupportedNetworks) it.next()).getNumber());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void y(Iterable iterable) {
                H();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    this.supportedNetworks_.addInt(((Integer) it.next()).intValue());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void z(SupportedNetworks supportedNetworks) {
                supportedNetworks.getClass();
                H();
                this.supportedNetworks_.addInt(supportedNetworks.getNumber());
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ILRDConfig();
                    case 2:
                        return new b();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0001\u0000\u0001\u0007\u0002Ȉ\u0003\u0004\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\b,", new Object[]{"enabled_", "rawImpUrl_", "sessionExp_", "retryCount_", "maxBatchSize_", "maxSessionLen_", "uploadInterval_", "supportedNetworks_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ILRDConfig> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (ILRDConfig.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public boolean getEnabled() {
                return this.enabled_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public int getMaxBatchSize() {
                return this.maxBatchSize_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public int getMaxSessionLen() {
                return this.maxSessionLen_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public String getRawImpUrl() {
                return this.rawImpUrl_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public ByteString getRawImpUrlBytes() {
                return ByteString.copyFromUtf8(this.rawImpUrl_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public int getRetryCount() {
                return this.retryCount_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public int getSessionExp() {
                return this.sessionExp_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public SupportedNetworks getSupportedNetworks(int i10) {
                SupportedNetworks supportedNetworksForNumber = SupportedNetworks.forNumber(this.supportedNetworks_.getInt(i10));
                return supportedNetworksForNumber == null ? SupportedNetworks.UNRECOGNIZED : supportedNetworksForNumber;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public int getSupportedNetworksCount() {
                return this.supportedNetworks_.size();
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public List<SupportedNetworks> getSupportedNetworksList() {
                return new Internal.ListAdapter(this.supportedNetworks_, supportedNetworks_converter_);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public int getSupportedNetworksValue(int i10) {
                return this.supportedNetworks_.getInt(i10);
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public List<Integer> getSupportedNetworksValueList() {
                return this.supportedNetworks_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.i
            public int getUploadInterval() {
                return this.uploadInterval_;
            }

            public static b newBuilder(ILRDConfig iLRDConfig) {
                return DEFAULT_INSTANCE.createBuilder(iLRDConfig);
            }

            public static ILRDConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ILRDConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ILRDConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ILRDConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ILRDConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ILRDConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ILRDConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ILRDConfig parseFrom(InputStream inputStream) throws IOException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ILRDConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ILRDConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ILRDConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ILRDConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class OperationalMetricsConfig extends GeneratedMessageLite<OperationalMetricsConfig, a> implements j {
            private static final OperationalMetricsConfig DEFAULT_INSTANCE;
            public static final int ENABLED_FIELD_NUMBER = 1;
            private static volatile Parser<OperationalMetricsConfig> PARSER = null;
            public static final int POLLING_INTERVAL_SECONDS_FIELD_NUMBER = 3;
            public static final int URL_FIELD_NUMBER = 2;
            private boolean enabled_;
            private int pollingIntervalSeconds_;
            private String url_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements j {
                public a clearEnabled() {
                    copyOnWrite();
                    ((OperationalMetricsConfig) this.instance).clearEnabled();
                    return this;
                }

                public a clearPollingIntervalSeconds() {
                    copyOnWrite();
                    ((OperationalMetricsConfig) this.instance).i();
                    return this;
                }

                public a clearUrl() {
                    copyOnWrite();
                    ((OperationalMetricsConfig) this.instance).j();
                    return this;
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.j
                public boolean getEnabled() {
                    return ((OperationalMetricsConfig) this.instance).getEnabled();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.j
                public int getPollingIntervalSeconds() {
                    return ((OperationalMetricsConfig) this.instance).getPollingIntervalSeconds();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.j
                public String getUrl() {
                    return ((OperationalMetricsConfig) this.instance).getUrl();
                }

                @Override // com.moloco.sdk.Init.SDKInitResponse.j
                public ByteString getUrlBytes() {
                    return ((OperationalMetricsConfig) this.instance).getUrlBytes();
                }

                public a setEnabled(boolean z10) {
                    copyOnWrite();
                    ((OperationalMetricsConfig) this.instance).setEnabled(z10);
                    return this;
                }

                public a setPollingIntervalSeconds(int i10) {
                    copyOnWrite();
                    ((OperationalMetricsConfig) this.instance).k(i10);
                    return this;
                }

                public a setUrl(String str) {
                    copyOnWrite();
                    ((OperationalMetricsConfig) this.instance).l(str);
                    return this;
                }

                public a setUrlBytes(ByteString byteString) {
                    copyOnWrite();
                    ((OperationalMetricsConfig) this.instance).m(byteString);
                    return this;
                }

                private a() {
                    super(OperationalMetricsConfig.DEFAULT_INSTANCE);
                }
            }

            static {
                OperationalMetricsConfig operationalMetricsConfig = new OperationalMetricsConfig();
                DEFAULT_INSTANCE = operationalMetricsConfig;
                GeneratedMessageLite.registerDefaultInstance(OperationalMetricsConfig.class, operationalMetricsConfig);
            }

            private OperationalMetricsConfig() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearEnabled() {
                this.enabled_ = false;
            }

            public static OperationalMetricsConfig getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i() {
                this.pollingIntervalSeconds_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void j() {
                this.url_ = getDefaultInstance().getUrl();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k(int i10) {
                this.pollingIntervalSeconds_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l(String str) {
                str.getClass();
                this.url_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.url_ = byteString.toStringUtf8();
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static OperationalMetricsConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static OperationalMetricsConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<OperationalMetricsConfig> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setEnabled(boolean z10) {
                this.enabled_ = z10;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47594a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new OperationalMetricsConfig();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002Ȉ\u0003\u0004", new Object[]{"enabled_", "url_", "pollingIntervalSeconds_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<OperationalMetricsConfig> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (OperationalMetricsConfig.class) {
                                try {
                                    defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                        PARSER = defaultInstanceBasedParser;
                                    }
                                } finally {
                                }
                                break;
                            }
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.j
            public boolean getEnabled() {
                return this.enabled_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.j
            public int getPollingIntervalSeconds() {
                return this.pollingIntervalSeconds_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.j
            public String getUrl() {
                return this.url_;
            }

            @Override // com.moloco.sdk.Init.SDKInitResponse.j
            public ByteString getUrlBytes() {
                return ByteString.copyFromUtf8(this.url_);
            }

            public static a newBuilder(OperationalMetricsConfig operationalMetricsConfig) {
                return DEFAULT_INSTANCE.createBuilder(operationalMetricsConfig);
            }

            public static OperationalMetricsConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static OperationalMetricsConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static OperationalMetricsConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static OperationalMetricsConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static OperationalMetricsConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static OperationalMetricsConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static OperationalMetricsConfig parseFrom(InputStream inputStream) throws IOException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static OperationalMetricsConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static OperationalMetricsConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static OperationalMetricsConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (OperationalMetricsConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public enum Region implements Internal.EnumLite {
            UNKNOWN_REGION(0),
            US(1),
            ASIA(2),
            EU(3),
            LOCAL(4),
            UNIT(5),
            INDIA(6),
            UNRECOGNIZED(-1);


            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private static final Internal.EnumLiteMap f47584j = new a();
            private final int value;

            class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Region findValueByNumber(int i10) {
                    return Region.forNumber(i10);
                }
            }

            private static final class b implements Internal.EnumVerifier {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final Internal.EnumVerifier f47586a = new b();

                private b() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int i10) {
                    return Region.forNumber(i10) != null;
                }
            }

            Region(int i10) {
                this.value = i10;
            }

            public static Region forNumber(int i10) {
                switch (i10) {
                    case 0:
                        return UNKNOWN_REGION;
                    case 1:
                        return US;
                    case 2:
                        return ASIA;
                    case 3:
                        return EU;
                    case 4:
                        return LOCAL;
                    case 5:
                        return UNIT;
                    case 6:
                        return INDIA;
                    default:
                        return null;
                }
            }

            public static Internal.EnumLiteMap<Region> internalGetValueMap() {
                return f47584j;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return b.f47586a;
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static Region valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public enum SupportedNetworks implements Internal.EnumLite {
            UNKNOWN(0),
            MAX(1),
            LEVEL_PLAY(2),
            UNRECOGNIZED(-1);


            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final Internal.EnumLiteMap f47591f = new a();
            private final int value;

            class a implements Internal.EnumLiteMap {
                a() {
                }

                @Override // com.google.protobuf.Internal.EnumLiteMap
                public SupportedNetworks findValueByNumber(int i10) {
                    return SupportedNetworks.forNumber(i10);
                }
            }

            private static final class b implements Internal.EnumVerifier {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final Internal.EnumVerifier f47593a = new b();

                private b() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int i10) {
                    return SupportedNetworks.forNumber(i10) != null;
                }
            }

            SupportedNetworks(int i10) {
                this.value = i10;
            }

            public static SupportedNetworks forNumber(int i10) {
                if (i10 == 0) {
                    return UNKNOWN;
                }
                if (i10 == 1) {
                    return MAX;
                }
                if (i10 != 2) {
                    return null;
                }
                return LEVEL_PLAY;
            }

            public static Internal.EnumLiteMap<SupportedNetworks> internalGetValueMap() {
                return f47591f;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return b.f47593a;
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static SupportedNetworks valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public interface a extends MessageLiteOrBuilder {
            int getAdFrequency();

            float getBidFloor();

            String getId();

            ByteString getIdBytes();

            String getName();

            ByteString getNameBytes();

            AdUnit.Native getNative();

            AdUnit.InventoryType getType();

            int getTypeValue();

            boolean hasNative();
        }

        public interface b extends MessageLiteOrBuilder {
            String getBidTokenUrl();

            ByteString getBidTokenUrlBytes();
        }

        public static final class c extends GeneratedMessageLite.Builder implements b {
            public c addAdUnits(AdUnit adUnit) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).j0(adUnit);
                return this;
            }

            public c addAllAdUnits(Iterable<? extends AdUnit> iterable) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).k0(iterable);
                return this;
            }

            public c addAllExperimentalFeatureFlags(Iterable<? extends ExperimentalFeatureFlag> iterable) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).l0(iterable);
                return this;
            }

            public c addExperimentalFeatureFlags(ExperimentalFeatureFlag experimentalFeatureFlag) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).n0(experimentalFeatureFlag);
                return this;
            }

            public c clearAdServerUrl() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).o0();
                return this;
            }

            public c clearAdUnits() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).p0();
                return this;
            }

            public c clearAppId() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).q0();
                return this;
            }

            public c clearBidTokenConfig() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).r0();
                return this;
            }

            public c clearConfigs() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).s0();
                return this;
            }

            public c clearCountryIso2Code() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).t0();
                return this;
            }

            public c clearCountryIso3Code() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).u0();
                return this;
            }

            public c clearCrashReportingConfig() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).v0();
                return this;
            }

            public c clearDirectAdsConfig() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).w0();
                return this;
            }

            public c clearEventCollectionConfig() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).x0();
                return this;
            }

            public c clearExperimentalFeatureFlags() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).y0();
                return this;
            }

            public c clearGeo() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).z0();
                return this;
            }

            public c clearIlrdConfig() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).A0();
                return this;
            }

            public c clearOperationalMetricsConfig() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).B0();
                return this;
            }

            public c clearPlatformId() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).C0();
                return this;
            }

            public c clearPublisherId() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).D0();
                return this;
            }

            public c clearResolvedRegion() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).E0();
                return this;
            }

            public c clearVerifyBannerVisible() {
                copyOnWrite();
                ((SDKInitResponse) this.instance).F0();
                return this;
            }

            @Override // com.moloco.sdk.Init.b
            public String getAdServerUrl() {
                return ((SDKInitResponse) this.instance).getAdServerUrl();
            }

            @Override // com.moloco.sdk.Init.b
            public ByteString getAdServerUrlBytes() {
                return ((SDKInitResponse) this.instance).getAdServerUrlBytes();
            }

            @Override // com.moloco.sdk.Init.b
            public AdUnit getAdUnits(int i10) {
                return ((SDKInitResponse) this.instance).getAdUnits(i10);
            }

            @Override // com.moloco.sdk.Init.b
            public int getAdUnitsCount() {
                return ((SDKInitResponse) this.instance).getAdUnitsCount();
            }

            @Override // com.moloco.sdk.Init.b
            public List<AdUnit> getAdUnitsList() {
                return Collections.unmodifiableList(((SDKInitResponse) this.instance).getAdUnitsList());
            }

            @Override // com.moloco.sdk.Init.b
            public String getAppId() {
                return ((SDKInitResponse) this.instance).getAppId();
            }

            @Override // com.moloco.sdk.Init.b
            public ByteString getAppIdBytes() {
                return ((SDKInitResponse) this.instance).getAppIdBytes();
            }

            @Override // com.moloco.sdk.Init.b
            public BidTokenConfig getBidTokenConfig() {
                return ((SDKInitResponse) this.instance).getBidTokenConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public ConfigsOuterClass.Configs getConfigs() {
                return ((SDKInitResponse) this.instance).getConfigs();
            }

            @Override // com.moloco.sdk.Init.b
            public String getCountryIso2Code() {
                return ((SDKInitResponse) this.instance).getCountryIso2Code();
            }

            @Override // com.moloco.sdk.Init.b
            public ByteString getCountryIso2CodeBytes() {
                return ((SDKInitResponse) this.instance).getCountryIso2CodeBytes();
            }

            @Override // com.moloco.sdk.Init.b
            public String getCountryIso3Code() {
                return ((SDKInitResponse) this.instance).getCountryIso3Code();
            }

            @Override // com.moloco.sdk.Init.b
            public ByteString getCountryIso3CodeBytes() {
                return ((SDKInitResponse) this.instance).getCountryIso3CodeBytes();
            }

            @Override // com.moloco.sdk.Init.b
            public CrashReportingConfig getCrashReportingConfig() {
                return ((SDKInitResponse) this.instance).getCrashReportingConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public DirectAdsConfig getDirectAdsConfig() {
                return ((SDKInitResponse) this.instance).getDirectAdsConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public EventCollectionConfig getEventCollectionConfig() {
                return ((SDKInitResponse) this.instance).getEventCollectionConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public ExperimentalFeatureFlag getExperimentalFeatureFlags(int i10) {
                return ((SDKInitResponse) this.instance).getExperimentalFeatureFlags(i10);
            }

            @Override // com.moloco.sdk.Init.b
            public int getExperimentalFeatureFlagsCount() {
                return ((SDKInitResponse) this.instance).getExperimentalFeatureFlagsCount();
            }

            @Override // com.moloco.sdk.Init.b
            public List<ExperimentalFeatureFlag> getExperimentalFeatureFlagsList() {
                return Collections.unmodifiableList(((SDKInitResponse) this.instance).getExperimentalFeatureFlagsList());
            }

            @Override // com.moloco.sdk.Init.b
            public Geo getGeo() {
                return ((SDKInitResponse) this.instance).getGeo();
            }

            @Override // com.moloco.sdk.Init.b
            public ILRDConfig getIlrdConfig() {
                return ((SDKInitResponse) this.instance).getIlrdConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public OperationalMetricsConfig getOperationalMetricsConfig() {
                return ((SDKInitResponse) this.instance).getOperationalMetricsConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public String getPlatformId() {
                return ((SDKInitResponse) this.instance).getPlatformId();
            }

            @Override // com.moloco.sdk.Init.b
            public ByteString getPlatformIdBytes() {
                return ((SDKInitResponse) this.instance).getPlatformIdBytes();
            }

            @Override // com.moloco.sdk.Init.b
            public String getPublisherId() {
                return ((SDKInitResponse) this.instance).getPublisherId();
            }

            @Override // com.moloco.sdk.Init.b
            public ByteString getPublisherIdBytes() {
                return ((SDKInitResponse) this.instance).getPublisherIdBytes();
            }

            @Override // com.moloco.sdk.Init.b
            public Region getResolvedRegion() {
                return ((SDKInitResponse) this.instance).getResolvedRegion();
            }

            @Override // com.moloco.sdk.Init.b
            public int getResolvedRegionValue() {
                return ((SDKInitResponse) this.instance).getResolvedRegionValue();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean getVerifyBannerVisible() {
                return ((SDKInitResponse) this.instance).getVerifyBannerVisible();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean hasBidTokenConfig() {
                return ((SDKInitResponse) this.instance).hasBidTokenConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean hasConfigs() {
                return ((SDKInitResponse) this.instance).hasConfigs();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean hasCrashReportingConfig() {
                return ((SDKInitResponse) this.instance).hasCrashReportingConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean hasDirectAdsConfig() {
                return ((SDKInitResponse) this.instance).hasDirectAdsConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean hasEventCollectionConfig() {
                return ((SDKInitResponse) this.instance).hasEventCollectionConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean hasGeo() {
                return ((SDKInitResponse) this.instance).hasGeo();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean hasIlrdConfig() {
                return ((SDKInitResponse) this.instance).hasIlrdConfig();
            }

            @Override // com.moloco.sdk.Init.b
            public boolean hasOperationalMetricsConfig() {
                return ((SDKInitResponse) this.instance).hasOperationalMetricsConfig();
            }

            public c mergeBidTokenConfig(BidTokenConfig bidTokenConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).I0(bidTokenConfig);
                return this;
            }

            public c mergeConfigs(ConfigsOuterClass.Configs configs) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).J0(configs);
                return this;
            }

            public c mergeCrashReportingConfig(CrashReportingConfig crashReportingConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).K0(crashReportingConfig);
                return this;
            }

            public c mergeDirectAdsConfig(DirectAdsConfig directAdsConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).L0(directAdsConfig);
                return this;
            }

            public c mergeEventCollectionConfig(EventCollectionConfig eventCollectionConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).M0(eventCollectionConfig);
                return this;
            }

            public c mergeGeo(Geo geo) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).N0(geo);
                return this;
            }

            public c mergeIlrdConfig(ILRDConfig iLRDConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).O0(iLRDConfig);
                return this;
            }

            public c mergeOperationalMetricsConfig(OperationalMetricsConfig operationalMetricsConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).P0(operationalMetricsConfig);
                return this;
            }

            public c removeAdUnits(int i10) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).Q0(i10);
                return this;
            }

            public c removeExperimentalFeatureFlags(int i10) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).R0(i10);
                return this;
            }

            public c setAdServerUrl(String str) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).S0(str);
                return this;
            }

            public c setAdServerUrlBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).T0(byteString);
                return this;
            }

            public c setAdUnits(int i10, AdUnit adUnit) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).U0(i10, adUnit);
                return this;
            }

            public c setAppId(String str) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).V0(str);
                return this;
            }

            public c setAppIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).W0(byteString);
                return this;
            }

            public c setBidTokenConfig(BidTokenConfig bidTokenConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).X0(bidTokenConfig);
                return this;
            }

            public c setConfigs(ConfigsOuterClass.Configs configs) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).Y0(configs);
                return this;
            }

            public c setCountryIso2Code(String str) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).Z0(str);
                return this;
            }

            public c setCountryIso2CodeBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).a1(byteString);
                return this;
            }

            public c setCountryIso3Code(String str) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).b1(str);
                return this;
            }

            public c setCountryIso3CodeBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).c1(byteString);
                return this;
            }

            public c setCrashReportingConfig(CrashReportingConfig crashReportingConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).d1(crashReportingConfig);
                return this;
            }

            public c setDirectAdsConfig(DirectAdsConfig directAdsConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).e1(directAdsConfig);
                return this;
            }

            public c setEventCollectionConfig(EventCollectionConfig eventCollectionConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).f1(eventCollectionConfig);
                return this;
            }

            public c setExperimentalFeatureFlags(int i10, ExperimentalFeatureFlag experimentalFeatureFlag) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).g1(i10, experimentalFeatureFlag);
                return this;
            }

            public c setGeo(Geo geo) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).h1(geo);
                return this;
            }

            public c setIlrdConfig(ILRDConfig iLRDConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).i1(iLRDConfig);
                return this;
            }

            public c setOperationalMetricsConfig(OperationalMetricsConfig operationalMetricsConfig) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).j1(operationalMetricsConfig);
                return this;
            }

            public c setPlatformId(String str) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).k1(str);
                return this;
            }

            public c setPlatformIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).l1(byteString);
                return this;
            }

            public c setPublisherId(String str) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).m1(str);
                return this;
            }

            public c setPublisherIdBytes(ByteString byteString) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).n1(byteString);
                return this;
            }

            public c setResolvedRegion(Region region) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).o1(region);
                return this;
            }

            public c setResolvedRegionValue(int i10) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).p1(i10);
                return this;
            }

            public c setVerifyBannerVisible(boolean z10) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).q1(z10);
                return this;
            }

            private c() {
                super(SDKInitResponse.DEFAULT_INSTANCE);
            }

            public c addAdUnits(int i10, AdUnit adUnit) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).i0(i10, adUnit);
                return this;
            }

            public c addExperimentalFeatureFlags(int i10, ExperimentalFeatureFlag experimentalFeatureFlag) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).m0(i10, experimentalFeatureFlag);
                return this;
            }

            public c setAdUnits(int i10, AdUnit.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).U0(i10, (AdUnit) aVar.build());
                return this;
            }

            public c setBidTokenConfig(BidTokenConfig.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).X0((BidTokenConfig) aVar.build());
                return this;
            }

            public c setConfigs(ConfigsOuterClass.Configs.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).Y0((ConfigsOuterClass.Configs) aVar.build());
                return this;
            }

            public c setCrashReportingConfig(CrashReportingConfig.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).d1((CrashReportingConfig) aVar.build());
                return this;
            }

            public c setDirectAdsConfig(DirectAdsConfig.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).e1((DirectAdsConfig) aVar.build());
                return this;
            }

            public c setEventCollectionConfig(EventCollectionConfig.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).f1((EventCollectionConfig) aVar.build());
                return this;
            }

            public c setExperimentalFeatureFlags(int i10, ExperimentalFeatureFlag.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).g1(i10, (ExperimentalFeatureFlag) aVar.build());
                return this;
            }

            public c setGeo(Geo.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).h1((Geo) aVar.build());
                return this;
            }

            public c setIlrdConfig(ILRDConfig.b bVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).i1((ILRDConfig) bVar.build());
                return this;
            }

            public c setOperationalMetricsConfig(OperationalMetricsConfig.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).j1((OperationalMetricsConfig) aVar.build());
                return this;
            }

            public c addAdUnits(AdUnit.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).j0((AdUnit) aVar.build());
                return this;
            }

            public c addExperimentalFeatureFlags(ExperimentalFeatureFlag.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).n0((ExperimentalFeatureFlag) aVar.build());
                return this;
            }

            public c addAdUnits(int i10, AdUnit.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).i0(i10, (AdUnit) aVar.build());
                return this;
            }

            public c addExperimentalFeatureFlags(int i10, ExperimentalFeatureFlag.a aVar) {
                copyOnWrite();
                ((SDKInitResponse) this.instance).m0(i10, (ExperimentalFeatureFlag) aVar.build());
                return this;
            }
        }

        public interface d extends MessageLiteOrBuilder {
            boolean getEnabled();

            String getUrl();

            ByteString getUrlBytes();
        }

        public interface e extends MessageLiteOrBuilder {
            String getUrl();

            ByteString getUrlBytes();
        }

        public interface f extends MessageLiteOrBuilder {
            String getAppBackgroundTrackingUrl();

            ByteString getAppBackgroundTrackingUrlBytes();

            String getAppForegroundTrackingUrl();

            ByteString getAppForegroundTrackingUrlBytes();

            boolean getEventCollectionEnabled();

            boolean getMrefCollectionEnabled();
        }

        public interface g extends MessageLiteOrBuilder {
            String getName();

            ByteString getNameBytes();

            String getValue();

            ByteString getValueBytes();
        }

        public interface h extends MessageLiteOrBuilder {
            String getCity();

            ByteString getCityBytes();

            String getCountryIso2Code();

            ByteString getCountryIso2CodeBytes();

            String getCountryIso3Code();

            ByteString getCountryIso3CodeBytes();

            float getLatitude();

            float getLongitude();

            String getRegion();

            ByteString getRegionBytes();

            String getZipCode();

            ByteString getZipCodeBytes();
        }

        public interface i extends MessageLiteOrBuilder {
            boolean getEnabled();

            int getMaxBatchSize();

            int getMaxSessionLen();

            String getRawImpUrl();

            ByteString getRawImpUrlBytes();

            int getRetryCount();

            int getSessionExp();

            SupportedNetworks getSupportedNetworks(int i10);

            int getSupportedNetworksCount();

            List<SupportedNetworks> getSupportedNetworksList();

            int getSupportedNetworksValue(int i10);

            List<Integer> getSupportedNetworksValueList();

            int getUploadInterval();
        }

        public interface j extends MessageLiteOrBuilder {
            boolean getEnabled();

            int getPollingIntervalSeconds();

            String getUrl();

            ByteString getUrlBytes();
        }

        static {
            SDKInitResponse sDKInitResponse = new SDKInitResponse();
            DEFAULT_INSTANCE = sDKInitResponse;
            GeneratedMessageLite.registerDefaultInstance(SDKInitResponse.class, sDKInitResponse);
        }

        private SDKInitResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A0() {
            this.ilrdConfig_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B0() {
            this.operationalMetricsConfig_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C0() {
            this.platformId_ = getDefaultInstance().getPlatformId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void D0() {
            this.publisherId_ = getDefaultInstance().getPublisherId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E0() {
            this.resolvedRegion_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F0() {
            this.verifyBannerVisible_ = false;
        }

        private void G0() {
            Internal.ProtobufList<AdUnit> protobufList = this.adUnits_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.adUnits_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        private void H0() {
            Internal.ProtobufList<ExperimentalFeatureFlag> protobufList = this.experimentalFeatureFlags_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.experimentalFeatureFlags_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I0(BidTokenConfig bidTokenConfig) {
            bidTokenConfig.getClass();
            BidTokenConfig bidTokenConfig2 = this.bidTokenConfig_;
            if (bidTokenConfig2 == null || bidTokenConfig2 == BidTokenConfig.getDefaultInstance()) {
                this.bidTokenConfig_ = bidTokenConfig;
            } else {
                this.bidTokenConfig_ = (BidTokenConfig) ((BidTokenConfig.a) BidTokenConfig.newBuilder(this.bidTokenConfig_).mergeFrom(bidTokenConfig)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void J0(ConfigsOuterClass.Configs configs) {
            configs.getClass();
            ConfigsOuterClass.Configs configs2 = this.configs_;
            if (configs2 == null || configs2 == ConfigsOuterClass.Configs.getDefaultInstance()) {
                this.configs_ = configs;
            } else {
                this.configs_ = (ConfigsOuterClass.Configs) ((ConfigsOuterClass.Configs.a) ConfigsOuterClass.Configs.newBuilder(this.configs_).mergeFrom(configs)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void K0(CrashReportingConfig crashReportingConfig) {
            crashReportingConfig.getClass();
            CrashReportingConfig crashReportingConfig2 = this.crashReportingConfig_;
            if (crashReportingConfig2 == null || crashReportingConfig2 == CrashReportingConfig.getDefaultInstance()) {
                this.crashReportingConfig_ = crashReportingConfig;
            } else {
                this.crashReportingConfig_ = (CrashReportingConfig) ((CrashReportingConfig.a) CrashReportingConfig.newBuilder(this.crashReportingConfig_).mergeFrom(crashReportingConfig)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void L0(DirectAdsConfig directAdsConfig) {
            directAdsConfig.getClass();
            DirectAdsConfig directAdsConfig2 = this.directAdsConfig_;
            if (directAdsConfig2 == null || directAdsConfig2 == DirectAdsConfig.getDefaultInstance()) {
                this.directAdsConfig_ = directAdsConfig;
            } else {
                this.directAdsConfig_ = (DirectAdsConfig) ((DirectAdsConfig.a) DirectAdsConfig.newBuilder(this.directAdsConfig_).mergeFrom(directAdsConfig)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void M0(EventCollectionConfig eventCollectionConfig) {
            eventCollectionConfig.getClass();
            EventCollectionConfig eventCollectionConfig2 = this.eventCollectionConfig_;
            if (eventCollectionConfig2 == null || eventCollectionConfig2 == EventCollectionConfig.getDefaultInstance()) {
                this.eventCollectionConfig_ = eventCollectionConfig;
            } else {
                this.eventCollectionConfig_ = (EventCollectionConfig) ((EventCollectionConfig.a) EventCollectionConfig.newBuilder(this.eventCollectionConfig_).mergeFrom(eventCollectionConfig)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void N0(Geo geo) {
            geo.getClass();
            Geo geo2 = this.geo_;
            if (geo2 == null || geo2 == Geo.getDefaultInstance()) {
                this.geo_ = geo;
            } else {
                this.geo_ = (Geo) ((Geo.a) Geo.newBuilder(this.geo_).mergeFrom(geo)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void O0(ILRDConfig iLRDConfig) {
            iLRDConfig.getClass();
            ILRDConfig iLRDConfig2 = this.ilrdConfig_;
            if (iLRDConfig2 == null || iLRDConfig2 == ILRDConfig.getDefaultInstance()) {
                this.ilrdConfig_ = iLRDConfig;
            } else {
                this.ilrdConfig_ = (ILRDConfig) ((ILRDConfig.b) ILRDConfig.newBuilder(this.ilrdConfig_).mergeFrom(iLRDConfig)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void P0(OperationalMetricsConfig operationalMetricsConfig) {
            operationalMetricsConfig.getClass();
            OperationalMetricsConfig operationalMetricsConfig2 = this.operationalMetricsConfig_;
            if (operationalMetricsConfig2 == null || operationalMetricsConfig2 == OperationalMetricsConfig.getDefaultInstance()) {
                this.operationalMetricsConfig_ = operationalMetricsConfig;
            } else {
                this.operationalMetricsConfig_ = (OperationalMetricsConfig) ((OperationalMetricsConfig.a) OperationalMetricsConfig.newBuilder(this.operationalMetricsConfig_).mergeFrom(operationalMetricsConfig)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Q0(int i10) {
            G0();
            this.adUnits_.remove(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void R0(int i10) {
            H0();
            this.experimentalFeatureFlags_.remove(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void S0(String str) {
            str.getClass();
            this.adServerUrl_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void T0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.adServerUrl_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void U0(int i10, AdUnit adUnit) {
            adUnit.getClass();
            G0();
            this.adUnits_.set(i10, adUnit);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void V0(String str) {
            str.getClass();
            this.appId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.appId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X0(BidTokenConfig bidTokenConfig) {
            bidTokenConfig.getClass();
            this.bidTokenConfig_ = bidTokenConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Y0(ConfigsOuterClass.Configs configs) {
            configs.getClass();
            this.configs_ = configs;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z0(String str) {
            str.getClass();
            this.countryIso2Code_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a1(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.countryIso2Code_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b1(String str) {
            str.getClass();
            this.countryIso3Code_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c1(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.countryIso3Code_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d1(CrashReportingConfig crashReportingConfig) {
            crashReportingConfig.getClass();
            this.crashReportingConfig_ = crashReportingConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e1(DirectAdsConfig directAdsConfig) {
            directAdsConfig.getClass();
            this.directAdsConfig_ = directAdsConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f1(EventCollectionConfig eventCollectionConfig) {
            eventCollectionConfig.getClass();
            this.eventCollectionConfig_ = eventCollectionConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g1(int i10, ExperimentalFeatureFlag experimentalFeatureFlag) {
            experimentalFeatureFlag.getClass();
            H0();
            this.experimentalFeatureFlags_.set(i10, experimentalFeatureFlag);
        }

        public static SDKInitResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h1(Geo geo) {
            geo.getClass();
            this.geo_ = geo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i0(int i10, AdUnit adUnit) {
            adUnit.getClass();
            G0();
            this.adUnits_.add(i10, adUnit);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i1(ILRDConfig iLRDConfig) {
            iLRDConfig.getClass();
            this.ilrdConfig_ = iLRDConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j0(AdUnit adUnit) {
            adUnit.getClass();
            G0();
            this.adUnits_.add(adUnit);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j1(OperationalMetricsConfig operationalMetricsConfig) {
            operationalMetricsConfig.getClass();
            this.operationalMetricsConfig_ = operationalMetricsConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k0(Iterable iterable) {
            G0();
            AbstractMessageLite.addAll(iterable, (List) this.adUnits_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k1(String str) {
            str.getClass();
            this.platformId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l0(Iterable iterable) {
            H0();
            AbstractMessageLite.addAll(iterable, (List) this.experimentalFeatureFlags_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l1(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.platformId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m0(int i10, ExperimentalFeatureFlag experimentalFeatureFlag) {
            experimentalFeatureFlag.getClass();
            H0();
            this.experimentalFeatureFlags_.add(i10, experimentalFeatureFlag);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m1(String str) {
            str.getClass();
            this.publisherId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n0(ExperimentalFeatureFlag experimentalFeatureFlag) {
            experimentalFeatureFlag.getClass();
            H0();
            this.experimentalFeatureFlags_.add(experimentalFeatureFlag);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n1(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.publisherId_ = byteString.toStringUtf8();
        }

        public static c newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o0() {
            this.adServerUrl_ = getDefaultInstance().getAdServerUrl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o1(Region region) {
            this.resolvedRegion_ = region.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p0() {
            this.adUnits_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p1(int i10) {
            this.resolvedRegion_ = i10;
        }

        public static SDKInitResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKInitResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SDKInitResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q0() {
            this.appId_ = getDefaultInstance().getAppId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q1(boolean z10) {
            this.verifyBannerVisible_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r0() {
            this.bidTokenConfig_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s0() {
            this.configs_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t0() {
            this.countryIso2Code_ = getDefaultInstance().getCountryIso2Code();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u0() {
            this.countryIso3Code_ = getDefaultInstance().getCountryIso3Code();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v0() {
            this.crashReportingConfig_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w0() {
            this.directAdsConfig_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x0() {
            this.eventCollectionConfig_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y0() {
            this.experimentalFeatureFlags_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z0() {
            this.geo_ = null;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47594a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SDKInitResponse();
                case 2:
                    return new c();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0012\u0000\u0000\u0001\u0012\u0012\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u001b\u0005\f\u0006Ȉ\u0007Ȉ\bȈ\t\u0007\n\t\u000b\t\f\t\r\u001b\u000e\t\u000f\t\u0010\t\u0011\t\u0012\t", new Object[]{"appId_", "publisherId_", "countryIso3Code_", "adUnits_", AdUnit.class, "resolvedRegion_", "adServerUrl_", "countryIso2Code_", "platformId_", "verifyBannerVisible_", "geo_", "eventCollectionConfig_", "bidTokenConfig_", "experimentalFeatureFlags_", ExperimentalFeatureFlag.class, "operationalMetricsConfig_", "crashReportingConfig_", "configs_", "ilrdConfig_", "directAdsConfig_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SDKInitResponse> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SDKInitResponse.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.Init.b
        public String getAdServerUrl() {
            return this.adServerUrl_;
        }

        @Override // com.moloco.sdk.Init.b
        public ByteString getAdServerUrlBytes() {
            return ByteString.copyFromUtf8(this.adServerUrl_);
        }

        @Override // com.moloco.sdk.Init.b
        public AdUnit getAdUnits(int i10) {
            return this.adUnits_.get(i10);
        }

        @Override // com.moloco.sdk.Init.b
        public int getAdUnitsCount() {
            return this.adUnits_.size();
        }

        @Override // com.moloco.sdk.Init.b
        public List<AdUnit> getAdUnitsList() {
            return this.adUnits_;
        }

        public a getAdUnitsOrBuilder(int i10) {
            return this.adUnits_.get(i10);
        }

        public List<? extends a> getAdUnitsOrBuilderList() {
            return this.adUnits_;
        }

        @Override // com.moloco.sdk.Init.b
        public String getAppId() {
            return this.appId_;
        }

        @Override // com.moloco.sdk.Init.b
        public ByteString getAppIdBytes() {
            return ByteString.copyFromUtf8(this.appId_);
        }

        @Override // com.moloco.sdk.Init.b
        public BidTokenConfig getBidTokenConfig() {
            BidTokenConfig bidTokenConfig = this.bidTokenConfig_;
            return bidTokenConfig == null ? BidTokenConfig.getDefaultInstance() : bidTokenConfig;
        }

        @Override // com.moloco.sdk.Init.b
        public ConfigsOuterClass.Configs getConfigs() {
            ConfigsOuterClass.Configs configs = this.configs_;
            return configs == null ? ConfigsOuterClass.Configs.getDefaultInstance() : configs;
        }

        @Override // com.moloco.sdk.Init.b
        public String getCountryIso2Code() {
            return this.countryIso2Code_;
        }

        @Override // com.moloco.sdk.Init.b
        public ByteString getCountryIso2CodeBytes() {
            return ByteString.copyFromUtf8(this.countryIso2Code_);
        }

        @Override // com.moloco.sdk.Init.b
        public String getCountryIso3Code() {
            return this.countryIso3Code_;
        }

        @Override // com.moloco.sdk.Init.b
        public ByteString getCountryIso3CodeBytes() {
            return ByteString.copyFromUtf8(this.countryIso3Code_);
        }

        @Override // com.moloco.sdk.Init.b
        public CrashReportingConfig getCrashReportingConfig() {
            CrashReportingConfig crashReportingConfig = this.crashReportingConfig_;
            return crashReportingConfig == null ? CrashReportingConfig.getDefaultInstance() : crashReportingConfig;
        }

        @Override // com.moloco.sdk.Init.b
        public DirectAdsConfig getDirectAdsConfig() {
            DirectAdsConfig directAdsConfig = this.directAdsConfig_;
            return directAdsConfig == null ? DirectAdsConfig.getDefaultInstance() : directAdsConfig;
        }

        @Override // com.moloco.sdk.Init.b
        public EventCollectionConfig getEventCollectionConfig() {
            EventCollectionConfig eventCollectionConfig = this.eventCollectionConfig_;
            return eventCollectionConfig == null ? EventCollectionConfig.getDefaultInstance() : eventCollectionConfig;
        }

        @Override // com.moloco.sdk.Init.b
        public ExperimentalFeatureFlag getExperimentalFeatureFlags(int i10) {
            return this.experimentalFeatureFlags_.get(i10);
        }

        @Override // com.moloco.sdk.Init.b
        public int getExperimentalFeatureFlagsCount() {
            return this.experimentalFeatureFlags_.size();
        }

        @Override // com.moloco.sdk.Init.b
        public List<ExperimentalFeatureFlag> getExperimentalFeatureFlagsList() {
            return this.experimentalFeatureFlags_;
        }

        public g getExperimentalFeatureFlagsOrBuilder(int i10) {
            return this.experimentalFeatureFlags_.get(i10);
        }

        public List<? extends g> getExperimentalFeatureFlagsOrBuilderList() {
            return this.experimentalFeatureFlags_;
        }

        @Override // com.moloco.sdk.Init.b
        public Geo getGeo() {
            Geo geo = this.geo_;
            return geo == null ? Geo.getDefaultInstance() : geo;
        }

        @Override // com.moloco.sdk.Init.b
        public ILRDConfig getIlrdConfig() {
            ILRDConfig iLRDConfig = this.ilrdConfig_;
            return iLRDConfig == null ? ILRDConfig.getDefaultInstance() : iLRDConfig;
        }

        @Override // com.moloco.sdk.Init.b
        public OperationalMetricsConfig getOperationalMetricsConfig() {
            OperationalMetricsConfig operationalMetricsConfig = this.operationalMetricsConfig_;
            return operationalMetricsConfig == null ? OperationalMetricsConfig.getDefaultInstance() : operationalMetricsConfig;
        }

        @Override // com.moloco.sdk.Init.b
        public String getPlatformId() {
            return this.platformId_;
        }

        @Override // com.moloco.sdk.Init.b
        public ByteString getPlatformIdBytes() {
            return ByteString.copyFromUtf8(this.platformId_);
        }

        @Override // com.moloco.sdk.Init.b
        public String getPublisherId() {
            return this.publisherId_;
        }

        @Override // com.moloco.sdk.Init.b
        public ByteString getPublisherIdBytes() {
            return ByteString.copyFromUtf8(this.publisherId_);
        }

        @Override // com.moloco.sdk.Init.b
        public Region getResolvedRegion() {
            Region regionForNumber = Region.forNumber(this.resolvedRegion_);
            return regionForNumber == null ? Region.UNRECOGNIZED : regionForNumber;
        }

        @Override // com.moloco.sdk.Init.b
        public int getResolvedRegionValue() {
            return this.resolvedRegion_;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean getVerifyBannerVisible() {
            return this.verifyBannerVisible_;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean hasBidTokenConfig() {
            return this.bidTokenConfig_ != null;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean hasConfigs() {
            return this.configs_ != null;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean hasCrashReportingConfig() {
            return this.crashReportingConfig_ != null;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean hasDirectAdsConfig() {
            return this.directAdsConfig_ != null;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean hasEventCollectionConfig() {
            return this.eventCollectionConfig_ != null;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean hasGeo() {
            return this.geo_ != null;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean hasIlrdConfig() {
            return this.ilrdConfig_ != null;
        }

        @Override // com.moloco.sdk.Init.b
        public boolean hasOperationalMetricsConfig() {
            return this.operationalMetricsConfig_ != null;
        }

        public static c newBuilder(SDKInitResponse sDKInitResponse) {
            return DEFAULT_INSTANCE.createBuilder(sDKInitResponse);
        }

        public static SDKInitResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SDKInitResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SDKInitResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SDKInitResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SDKInitResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SDKInitResponse parseFrom(InputStream inputStream) throws IOException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SDKInitResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SDKInitResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SDKInitResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKInitResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47594a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f47594a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47594a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47594a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f47594a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47594a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f47594a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f47594a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface b extends MessageLiteOrBuilder {
        String getAdServerUrl();

        ByteString getAdServerUrlBytes();

        SDKInitResponse.AdUnit getAdUnits(int i10);

        int getAdUnitsCount();

        List<SDKInitResponse.AdUnit> getAdUnitsList();

        String getAppId();

        ByteString getAppIdBytes();

        SDKInitResponse.BidTokenConfig getBidTokenConfig();

        ConfigsOuterClass.Configs getConfigs();

        String getCountryIso2Code();

        ByteString getCountryIso2CodeBytes();

        String getCountryIso3Code();

        ByteString getCountryIso3CodeBytes();

        SDKInitResponse.CrashReportingConfig getCrashReportingConfig();

        SDKInitResponse.DirectAdsConfig getDirectAdsConfig();

        SDKInitResponse.EventCollectionConfig getEventCollectionConfig();

        SDKInitResponse.ExperimentalFeatureFlag getExperimentalFeatureFlags(int i10);

        int getExperimentalFeatureFlagsCount();

        List<SDKInitResponse.ExperimentalFeatureFlag> getExperimentalFeatureFlagsList();

        SDKInitResponse.Geo getGeo();

        SDKInitResponse.ILRDConfig getIlrdConfig();

        SDKInitResponse.OperationalMetricsConfig getOperationalMetricsConfig();

        String getPlatformId();

        ByteString getPlatformIdBytes();

        String getPublisherId();

        ByteString getPublisherIdBytes();

        SDKInitResponse.Region getResolvedRegion();

        int getResolvedRegionValue();

        boolean getVerifyBannerVisible();

        boolean hasBidTokenConfig();

        boolean hasConfigs();

        boolean hasCrashReportingConfig();

        boolean hasDirectAdsConfig();

        boolean hasEventCollectionConfig();

        boolean hasGeo();

        boolean hasIlrdConfig();

        boolean hasOperationalMetricsConfig();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
