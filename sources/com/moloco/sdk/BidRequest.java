package com.moloco.sdk;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.common.C;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.ironsource.R5;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class BidRequest {

    public static final class SdkBidRequest extends GeneratedMessageLite<SdkBidRequest, b> implements b {
        public static final int APP_FIELD_NUMBER = 1;
        private static final SdkBidRequest DEFAULT_INSTANCE;
        public static final int DEVICE_FIELD_NUMBER = 2;
        public static final int IMP_FIELD_NUMBER = 3;
        private static volatile Parser<SdkBidRequest> PARSER = null;
        public static final int REGS_FIELD_NUMBER = 4;
        public static final int TMAX_FIELD_NUMBER = 5;
        public static final int USER_FIELD_NUMBER = 6;
        private App app_;
        private int bitField0_;
        private Device device_;
        private Imp imp_;
        private byte memoizedIsInitialized = 2;
        private Regs regs_;
        private int tmax_;
        private User user_;

        public static final class App extends GeneratedMessageLite<App, a> implements a {
            public static final int BUNDLE_FIELD_NUMBER = 1;
            private static final App DEFAULT_INSTANCE;
            private static volatile Parser<App> PARSER = null;
            public static final int VER_FIELD_NUMBER = 2;
            private int bitField0_;
            private byte memoizedIsInitialized = 2;
            private String bundle_ = "";
            private String ver_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements a {
                public a clearBundle() {
                    copyOnWrite();
                    ((App) this.instance).h();
                    return this;
                }

                public a clearVer() {
                    copyOnWrite();
                    ((App) this.instance).i();
                    return this;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
                public String getBundle() {
                    return ((App) this.instance).getBundle();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
                public ByteString getBundleBytes() {
                    return ((App) this.instance).getBundleBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
                public String getVer() {
                    return ((App) this.instance).getVer();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
                public ByteString getVerBytes() {
                    return ((App) this.instance).getVerBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
                public boolean hasBundle() {
                    return ((App) this.instance).hasBundle();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
                public boolean hasVer() {
                    return ((App) this.instance).hasVer();
                }

                public a setBundle(String str) {
                    copyOnWrite();
                    ((App) this.instance).j(str);
                    return this;
                }

                public a setBundleBytes(ByteString byteString) {
                    copyOnWrite();
                    ((App) this.instance).k(byteString);
                    return this;
                }

                public a setVer(String str) {
                    copyOnWrite();
                    ((App) this.instance).l(str);
                    return this;
                }

                public a setVerBytes(ByteString byteString) {
                    copyOnWrite();
                    ((App) this.instance).m(byteString);
                    return this;
                }

                private a() {
                    super(App.DEFAULT_INSTANCE);
                }
            }

            static {
                App app2 = new App();
                DEFAULT_INSTANCE = app2;
                GeneratedMessageLite.registerDefaultInstance(App.class, app2);
            }

            private App() {
            }

            public static App getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h() {
                this.bitField0_ &= -2;
                this.bundle_ = getDefaultInstance().getBundle();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i() {
                this.bitField0_ &= -3;
                this.ver_ = getDefaultInstance().getVer();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void j(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.bundle_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k(ByteString byteString) {
                this.bundle_ = byteString.toStringUtf8();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l(String str) {
                str.getClass();
                this.bitField0_ |= 2;
                this.ver_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m(ByteString byteString) {
                this.ver_ = byteString.toStringUtf8();
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static App parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (App) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static App parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<App> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47515a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new App();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔈ\u0001", new Object[]{"bitField0_", "bundle_", "ver_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<App> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (App.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
            public String getBundle() {
                return this.bundle_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
            public ByteString getBundleBytes() {
                return ByteString.copyFromUtf8(this.bundle_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
            public String getVer() {
                return this.ver_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
            public ByteString getVerBytes() {
                return ByteString.copyFromUtf8(this.ver_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
            public boolean hasBundle() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.a
            public boolean hasVer() {
                return (this.bitField0_ & 2) != 0;
            }

            public static a newBuilder(App app2) {
                return DEFAULT_INSTANCE.createBuilder(app2);
            }

            public static App parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (App) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static App parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static App parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static App parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static App parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static App parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static App parseFrom(InputStream inputStream) throws IOException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static App parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static App parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static App parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (App) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Device extends GeneratedMessageLite.ExtendableMessage<Device, a> implements c {
            public static final int CARRIER_FIELD_NUMBER = 10;
            public static final int CONNECTIONTYPE_FIELD_NUMBER = 17;
            private static final Device DEFAULT_INSTANCE;
            public static final int DEVICETYPE_FIELD_NUMBER = 18;
            public static final int DIDMD5_FIELD_NUMBER = 6;
            public static final int DIDSHA1_FIELD_NUMBER = 5;
            public static final int DNT_FIELD_NUMBER = 1;
            public static final int DPIDMD5_FIELD_NUMBER = 8;
            public static final int DPIDSHA1_FIELD_NUMBER = 7;
            public static final int FLASHVER_FIELD_NUMBER = 19;
            public static final int GEOFETCH_FIELD_NUMBER = 29;
            public static final int GEO_FIELD_NUMBER = 4;
            public static final int HWV_FIELD_NUMBER = 24;
            public static final int H_FIELD_NUMBER = 26;
            public static final int IFA_FIELD_NUMBER = 20;
            public static final int IPV6_FIELD_NUMBER = 9;
            public static final int IP_FIELD_NUMBER = 3;
            public static final int JS_FIELD_NUMBER = 16;
            public static final int LANGB_FIELD_NUMBER = 32;
            public static final int LANGUAGE_FIELD_NUMBER = 11;
            public static final int LMT_FIELD_NUMBER = 23;
            public static final int MACMD5_FIELD_NUMBER = 22;
            public static final int MACSHA1_FIELD_NUMBER = 21;
            public static final int MAKE_FIELD_NUMBER = 12;
            public static final int MCCMNC_FIELD_NUMBER = 30;
            public static final int MODEL_FIELD_NUMBER = 13;
            public static final int OSV_FIELD_NUMBER = 15;
            public static final int OS_FIELD_NUMBER = 14;
            private static volatile Parser<Device> PARSER = null;
            public static final int PPI_FIELD_NUMBER = 27;
            public static final int PXRATIO_FIELD_NUMBER = 28;
            public static final int SUA_FIELD_NUMBER = 31;
            public static final int UA_FIELD_NUMBER = 2;
            public static final int W_FIELD_NUMBER = 25;
            private int bitField0_;
            private int connectiontype_;
            private boolean dnt_;
            private Geo geo_;
            private boolean geofetch_;
            private int h_;
            private boolean js_;
            private boolean lmt_;
            private int ppi_;
            private double pxratio_;
            private UserAgent sua_;
            private int w_;
            private byte memoizedIsInitialized = 2;
            private String ua_ = "";
            private String ip_ = "";
            private String ipv6_ = "";
            private int devicetype_ = 1;
            private String make_ = "";
            private String model_ = "";
            private String os_ = "";
            private String osv_ = "";
            private String hwv_ = "";
            private String flashver_ = "";
            private String language_ = "";
            private String langb_ = "";
            private String carrier_ = "";
            private String mccmnc_ = "";
            private String ifa_ = "";
            private String didsha1_ = "";
            private String didmd5_ = "";
            private String dpidsha1_ = "";
            private String dpidmd5_ = "";
            private String macsha1_ = "";
            private String macmd5_ = "";

            public enum ConnectionType implements Internal.EnumLite {
                CONNECTION_UNKNOWN(0),
                ETHERNET(1),
                WIFI(2),
                CELL_UNKNOWN(3),
                CELL_2G(4),
                CELL_3G(5),
                CELL_4G(6),
                CELL_5G(7);


                /* JADX INFO: renamed from: j, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47231j = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ConnectionType findValueByNumber(int i10) {
                        return ConnectionType.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47233a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return ConnectionType.forNumber(i10) != null;
                    }
                }

                ConnectionType(int i10) {
                    this.value = i10;
                }

                public static ConnectionType forNumber(int i10) {
                    switch (i10) {
                        case 0:
                            return CONNECTION_UNKNOWN;
                        case 1:
                            return ETHERNET;
                        case 2:
                            return WIFI;
                        case 3:
                            return CELL_UNKNOWN;
                        case 4:
                            return CELL_2G;
                        case 5:
                            return CELL_3G;
                        case 6:
                            return CELL_4G;
                        case 7:
                            return CELL_5G;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumLiteMap<ConnectionType> internalGetValueMap() {
                    return f47231j;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47233a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static ConnectionType valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public enum DeviceType implements Internal.EnumLite {
                MOBILE(1),
                PERSONAL_COMPUTER(2),
                CONNECTED_TV(3),
                HIGHEND_PHONE(4),
                TABLET(5),
                CONNECTED_DEVICE(6),
                SET_TOP_BOX(7),
                OOH_DEVICE(8);


                /* JADX INFO: renamed from: j, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47242j = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public DeviceType findValueByNumber(int i10) {
                        return DeviceType.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47244a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return DeviceType.forNumber(i10) != null;
                    }
                }

                DeviceType(int i10) {
                    this.value = i10;
                }

                public static DeviceType forNumber(int i10) {
                    switch (i10) {
                        case 1:
                            return MOBILE;
                        case 2:
                            return PERSONAL_COMPUTER;
                        case 3:
                            return CONNECTED_TV;
                        case 4:
                            return HIGHEND_PHONE;
                        case 5:
                            return TABLET;
                        case 6:
                            return CONNECTED_DEVICE;
                        case 7:
                            return SET_TOP_BOX;
                        case 8:
                            return OOH_DEVICE;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumLiteMap<DeviceType> internalGetValueMap() {
                    return f47242j;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47244a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static DeviceType valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public static final class Geo extends GeneratedMessageLite.ExtendableMessage<Geo, a> implements b {
                public static final int ACCURACY_FIELD_NUMBER = 11;
                public static final int CITY_FIELD_NUMBER = 7;
                public static final int COUNTRY_FIELD_NUMBER = 3;
                private static final Geo DEFAULT_INSTANCE;
                public static final int IPSERVICE_FIELD_NUMBER = 13;
                public static final int LASTFIX_FIELD_NUMBER = 12;
                public static final int LAT_FIELD_NUMBER = 1;
                public static final int LON_FIELD_NUMBER = 2;
                public static final int METRO_FIELD_NUMBER = 6;
                private static volatile Parser<Geo> PARSER = null;
                public static final int REGIONFIPS104_FIELD_NUMBER = 5;
                public static final int REGION_FIELD_NUMBER = 4;
                public static final int TYPE_FIELD_NUMBER = 9;
                public static final int UTCOFFSET_FIELD_NUMBER = 10;
                public static final int ZIP_FIELD_NUMBER = 8;
                private int accuracy_;
                private int bitField0_;
                private int lastfix_;
                private double lat_;
                private double lon_;
                private int utcoffset_;
                private byte memoizedIsInitialized = 2;
                private String country_ = "";
                private String region_ = "";
                private String regionfips104_ = "";
                private String metro_ = "";
                private String city_ = "";
                private String zip_ = "";
                private int type_ = 1;
                private int ipservice_ = 1;

                public enum LocationService implements Internal.EnumLite {
                    IP2LOCATION(1),
                    NEUSTAR(2),
                    MAXMIND(3),
                    NETACUITY(4);


                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47249f = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public LocationService findValueByNumber(int i10) {
                            return LocationService.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47251a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return LocationService.forNumber(i10) != null;
                        }
                    }

                    LocationService(int i10) {
                        this.value = i10;
                    }

                    public static LocationService forNumber(int i10) {
                        if (i10 == 1) {
                            return IP2LOCATION;
                        }
                        if (i10 == 2) {
                            return NEUSTAR;
                        }
                        if (i10 == 3) {
                            return MAXMIND;
                        }
                        if (i10 != 4) {
                            return null;
                        }
                        return NETACUITY;
                    }

                    public static Internal.EnumLiteMap<LocationService> internalGetValueMap() {
                        return f47249f;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47251a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static LocationService valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public enum LocationType implements Internal.EnumLite {
                    GPS_LOCATION(1),
                    IP(2),
                    USER_PROVIDED(3);


                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47255e = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public LocationType findValueByNumber(int i10) {
                            return LocationType.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47257a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return LocationType.forNumber(i10) != null;
                        }
                    }

                    LocationType(int i10) {
                        this.value = i10;
                    }

                    public static LocationType forNumber(int i10) {
                        if (i10 == 1) {
                            return GPS_LOCATION;
                        }
                        if (i10 == 2) {
                            return IP;
                        }
                        if (i10 != 3) {
                            return null;
                        }
                        return USER_PROVIDED;
                    }

                    public static Internal.EnumLiteMap<LocationType> internalGetValueMap() {
                        return f47255e;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47257a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static LocationType valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public static final class a extends GeneratedMessageLite.ExtendableBuilder implements b {
                    public a clearAccuracy() {
                        copyOnWrite();
                        ((Geo) this.instance).H();
                        return this;
                    }

                    public a clearCity() {
                        copyOnWrite();
                        ((Geo) this.instance).I();
                        return this;
                    }

                    public a clearCountry() {
                        copyOnWrite();
                        ((Geo) this.instance).J();
                        return this;
                    }

                    public a clearIpservice() {
                        copyOnWrite();
                        ((Geo) this.instance).K();
                        return this;
                    }

                    public a clearLastfix() {
                        copyOnWrite();
                        ((Geo) this.instance).L();
                        return this;
                    }

                    public a clearLat() {
                        copyOnWrite();
                        ((Geo) this.instance).M();
                        return this;
                    }

                    public a clearLon() {
                        copyOnWrite();
                        ((Geo) this.instance).N();
                        return this;
                    }

                    public a clearMetro() {
                        copyOnWrite();
                        ((Geo) this.instance).O();
                        return this;
                    }

                    public a clearRegion() {
                        copyOnWrite();
                        ((Geo) this.instance).P();
                        return this;
                    }

                    public a clearRegionfips104() {
                        copyOnWrite();
                        ((Geo) this.instance).Q();
                        return this;
                    }

                    public a clearType() {
                        copyOnWrite();
                        ((Geo) this.instance).clearType();
                        return this;
                    }

                    public a clearUtcoffset() {
                        copyOnWrite();
                        ((Geo) this.instance).R();
                        return this;
                    }

                    public a clearZip() {
                        copyOnWrite();
                        ((Geo) this.instance).S();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public int getAccuracy() {
                        return ((Geo) this.instance).getAccuracy();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public String getCity() {
                        return ((Geo) this.instance).getCity();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public ByteString getCityBytes() {
                        return ((Geo) this.instance).getCityBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public String getCountry() {
                        return ((Geo) this.instance).getCountry();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public ByteString getCountryBytes() {
                        return ((Geo) this.instance).getCountryBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public LocationService getIpservice() {
                        return ((Geo) this.instance).getIpservice();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public int getLastfix() {
                        return ((Geo) this.instance).getLastfix();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public double getLat() {
                        return ((Geo) this.instance).getLat();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public double getLon() {
                        return ((Geo) this.instance).getLon();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public String getMetro() {
                        return ((Geo) this.instance).getMetro();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public ByteString getMetroBytes() {
                        return ((Geo) this.instance).getMetroBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public String getRegion() {
                        return ((Geo) this.instance).getRegion();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public ByteString getRegionBytes() {
                        return ((Geo) this.instance).getRegionBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public String getRegionfips104() {
                        return ((Geo) this.instance).getRegionfips104();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public ByteString getRegionfips104Bytes() {
                        return ((Geo) this.instance).getRegionfips104Bytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public LocationType getType() {
                        return ((Geo) this.instance).getType();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public int getUtcoffset() {
                        return ((Geo) this.instance).getUtcoffset();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public String getZip() {
                        return ((Geo) this.instance).getZip();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public ByteString getZipBytes() {
                        return ((Geo) this.instance).getZipBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasAccuracy() {
                        return ((Geo) this.instance).hasAccuracy();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasCity() {
                        return ((Geo) this.instance).hasCity();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasCountry() {
                        return ((Geo) this.instance).hasCountry();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasIpservice() {
                        return ((Geo) this.instance).hasIpservice();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasLastfix() {
                        return ((Geo) this.instance).hasLastfix();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasLat() {
                        return ((Geo) this.instance).hasLat();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasLon() {
                        return ((Geo) this.instance).hasLon();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasMetro() {
                        return ((Geo) this.instance).hasMetro();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasRegion() {
                        return ((Geo) this.instance).hasRegion();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasRegionfips104() {
                        return ((Geo) this.instance).hasRegionfips104();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasType() {
                        return ((Geo) this.instance).hasType();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasUtcoffset() {
                        return ((Geo) this.instance).hasUtcoffset();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                    public boolean hasZip() {
                        return ((Geo) this.instance).hasZip();
                    }

                    public a setAccuracy(int i10) {
                        copyOnWrite();
                        ((Geo) this.instance).T(i10);
                        return this;
                    }

                    public a setCity(String str) {
                        copyOnWrite();
                        ((Geo) this.instance).U(str);
                        return this;
                    }

                    public a setCityBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Geo) this.instance).V(byteString);
                        return this;
                    }

                    public a setCountry(String str) {
                        copyOnWrite();
                        ((Geo) this.instance).W(str);
                        return this;
                    }

                    public a setCountryBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Geo) this.instance).X(byteString);
                        return this;
                    }

                    public a setIpservice(LocationService locationService) {
                        copyOnWrite();
                        ((Geo) this.instance).Y(locationService);
                        return this;
                    }

                    public a setLastfix(int i10) {
                        copyOnWrite();
                        ((Geo) this.instance).Z(i10);
                        return this;
                    }

                    public a setLat(double d10) {
                        copyOnWrite();
                        ((Geo) this.instance).a0(d10);
                        return this;
                    }

                    public a setLon(double d10) {
                        copyOnWrite();
                        ((Geo) this.instance).b0(d10);
                        return this;
                    }

                    public a setMetro(String str) {
                        copyOnWrite();
                        ((Geo) this.instance).c0(str);
                        return this;
                    }

                    public a setMetroBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Geo) this.instance).d0(byteString);
                        return this;
                    }

                    public a setRegion(String str) {
                        copyOnWrite();
                        ((Geo) this.instance).e0(str);
                        return this;
                    }

                    public a setRegionBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Geo) this.instance).f0(byteString);
                        return this;
                    }

                    public a setRegionfips104(String str) {
                        copyOnWrite();
                        ((Geo) this.instance).g0(str);
                        return this;
                    }

                    public a setRegionfips104Bytes(ByteString byteString) {
                        copyOnWrite();
                        ((Geo) this.instance).h0(byteString);
                        return this;
                    }

                    public a setType(LocationType locationType) {
                        copyOnWrite();
                        ((Geo) this.instance).i0(locationType);
                        return this;
                    }

                    public a setUtcoffset(int i10) {
                        copyOnWrite();
                        ((Geo) this.instance).j0(i10);
                        return this;
                    }

                    public a setZip(String str) {
                        copyOnWrite();
                        ((Geo) this.instance).k0(str);
                        return this;
                    }

                    public a setZipBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Geo) this.instance).l0(byteString);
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
                public void H() {
                    this.bitField0_ &= -513;
                    this.accuracy_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void I() {
                    this.bitField0_ &= -65;
                    this.city_ = getDefaultInstance().getCity();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void J() {
                    this.bitField0_ &= -5;
                    this.country_ = getDefaultInstance().getCountry();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void K() {
                    this.bitField0_ &= -2049;
                    this.ipservice_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void L() {
                    this.bitField0_ &= -1025;
                    this.lastfix_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void M() {
                    this.bitField0_ &= -2;
                    this.lat_ = 0.0d;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void N() {
                    this.bitField0_ &= -3;
                    this.lon_ = 0.0d;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void O() {
                    this.bitField0_ &= -33;
                    this.metro_ = getDefaultInstance().getMetro();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void P() {
                    this.bitField0_ &= -9;
                    this.region_ = getDefaultInstance().getRegion();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Q() {
                    this.bitField0_ &= -17;
                    this.regionfips104_ = getDefaultInstance().getRegionfips104();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void R() {
                    this.bitField0_ &= -4097;
                    this.utcoffset_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void S() {
                    this.bitField0_ &= -129;
                    this.zip_ = getDefaultInstance().getZip();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void T(int i10) {
                    this.bitField0_ |= 512;
                    this.accuracy_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void U(String str) {
                    str.getClass();
                    this.bitField0_ |= 64;
                    this.city_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void V(ByteString byteString) {
                    this.city_ = byteString.toStringUtf8();
                    this.bitField0_ |= 64;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void W(String str) {
                    str.getClass();
                    this.bitField0_ |= 4;
                    this.country_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void X(ByteString byteString) {
                    this.country_ = byteString.toStringUtf8();
                    this.bitField0_ |= 4;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Y(LocationService locationService) {
                    this.ipservice_ = locationService.getNumber();
                    this.bitField0_ |= 2048;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Z(int i10) {
                    this.bitField0_ |= 1024;
                    this.lastfix_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void a0(double d10) {
                    this.bitField0_ |= 1;
                    this.lat_ = d10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void b0(double d10) {
                    this.bitField0_ |= 2;
                    this.lon_ = d10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void c0(String str) {
                    str.getClass();
                    this.bitField0_ |= 32;
                    this.metro_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void clearType() {
                    this.bitField0_ &= -257;
                    this.type_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void d0(ByteString byteString) {
                    this.metro_ = byteString.toStringUtf8();
                    this.bitField0_ |= 32;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void e0(String str) {
                    str.getClass();
                    this.bitField0_ |= 8;
                    this.region_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void f0(ByteString byteString) {
                    this.region_ = byteString.toStringUtf8();
                    this.bitField0_ |= 8;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void g0(String str) {
                    str.getClass();
                    this.bitField0_ |= 16;
                    this.regionfips104_ = str;
                }

                public static Geo getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void h0(ByteString byteString) {
                    this.regionfips104_ = byteString.toStringUtf8();
                    this.bitField0_ |= 16;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void i0(LocationType locationType) {
                    this.type_ = locationType.getNumber();
                    this.bitField0_ |= 256;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void j0(int i10) {
                    this.bitField0_ |= 4096;
                    this.utcoffset_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void k0(String str) {
                    str.getClass();
                    this.bitField0_ |= 128;
                    this.zip_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void l0(ByteString byteString) {
                    this.zip_ = byteString.toStringUtf8();
                    this.bitField0_ |= 128;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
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

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Geo();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဌ\b\nင\f\u000bင\t\fင\n\rဌ\u000b", new Object[]{"bitField0_", "lat_", "lon_", "country_", "region_", "regionfips104_", "metro_", "city_", "zip_", "type_", LocationType.internalGetVerifier(), "utcoffset_", "accuracy_", "lastfix_", "ipservice_", LocationService.internalGetVerifier()});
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
                            return Byte.valueOf(this.memoizedIsInitialized);
                        case 7:
                            this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public int getAccuracy() {
                    return this.accuracy_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public String getCity() {
                    return this.city_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public ByteString getCityBytes() {
                    return ByteString.copyFromUtf8(this.city_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public String getCountry() {
                    return this.country_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public ByteString getCountryBytes() {
                    return ByteString.copyFromUtf8(this.country_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public LocationService getIpservice() {
                    LocationService locationServiceForNumber = LocationService.forNumber(this.ipservice_);
                    return locationServiceForNumber == null ? LocationService.IP2LOCATION : locationServiceForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public int getLastfix() {
                    return this.lastfix_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public double getLat() {
                    return this.lat_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public double getLon() {
                    return this.lon_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public String getMetro() {
                    return this.metro_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public ByteString getMetroBytes() {
                    return ByteString.copyFromUtf8(this.metro_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public String getRegion() {
                    return this.region_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public ByteString getRegionBytes() {
                    return ByteString.copyFromUtf8(this.region_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public String getRegionfips104() {
                    return this.regionfips104_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public ByteString getRegionfips104Bytes() {
                    return ByteString.copyFromUtf8(this.regionfips104_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public LocationType getType() {
                    LocationType locationTypeForNumber = LocationType.forNumber(this.type_);
                    return locationTypeForNumber == null ? LocationType.GPS_LOCATION : locationTypeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public int getUtcoffset() {
                    return this.utcoffset_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public String getZip() {
                    return this.zip_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public ByteString getZipBytes() {
                    return ByteString.copyFromUtf8(this.zip_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasAccuracy() {
                    return (this.bitField0_ & 512) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasCity() {
                    return (this.bitField0_ & 64) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasCountry() {
                    return (this.bitField0_ & 4) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasIpservice() {
                    return (this.bitField0_ & 2048) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasLastfix() {
                    return (this.bitField0_ & 1024) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasLat() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasLon() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasMetro() {
                    return (this.bitField0_ & 32) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasRegion() {
                    return (this.bitField0_ & 8) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasRegionfips104() {
                    return (this.bitField0_ & 16) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasType() {
                    return (this.bitField0_ & 256) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasUtcoffset() {
                    return (this.bitField0_ & 4096) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.b
                public boolean hasZip() {
                    return (this.bitField0_ & 128) != 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static a newBuilder(Geo geo) {
                    return (a) DEFAULT_INSTANCE.createBuilder(geo);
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

            public static final class UserAgent extends GeneratedMessageLite<UserAgent, b> implements c {
                public static final int ARCHITECTURE_FIELD_NUMBER = 4;
                public static final int BITNESS_FIELD_NUMBER = 5;
                public static final int BROWSERS_FIELD_NUMBER = 1;
                private static final UserAgent DEFAULT_INSTANCE;
                public static final int MOBILE_FIELD_NUMBER = 3;
                public static final int MODEL_FIELD_NUMBER = 6;
                private static volatile Parser<UserAgent> PARSER = null;
                public static final int PLATFORM_FIELD_NUMBER = 2;
                public static final int SOURCE_FIELD_NUMBER = 7;
                private int bitField0_;
                private boolean mobile_;
                private BrandVersion platform_;
                private int source_;
                private Internal.ProtobufList<BrandVersion> browsers_ = GeneratedMessageLite.emptyProtobufList();
                private String architecture_ = "";
                private String bitness_ = "";
                private String model_ = "";

                public static final class BrandVersion extends GeneratedMessageLite<BrandVersion, a> implements a {
                    public static final int BRAND_FIELD_NUMBER = 1;
                    private static final BrandVersion DEFAULT_INSTANCE;
                    private static volatile Parser<BrandVersion> PARSER = null;
                    public static final int VERSION_FIELD_NUMBER = 2;
                    private int bitField0_;
                    private String brand_ = "";
                    private Internal.ProtobufList<String> version_ = GeneratedMessageLite.emptyProtobufList();

                    public static final class a extends GeneratedMessageLite.Builder implements a {
                        public a addAllVersion(Iterable<String> iterable) {
                            copyOnWrite();
                            ((BrandVersion) this.instance).j(iterable);
                            return this;
                        }

                        public a addVersion(String str) {
                            copyOnWrite();
                            ((BrandVersion) this.instance).k(str);
                            return this;
                        }

                        public a addVersionBytes(ByteString byteString) {
                            copyOnWrite();
                            ((BrandVersion) this.instance).l(byteString);
                            return this;
                        }

                        public a clearBrand() {
                            copyOnWrite();
                            ((BrandVersion) this.instance).m();
                            return this;
                        }

                        public a clearVersion() {
                            copyOnWrite();
                            ((BrandVersion) this.instance).clearVersion();
                            return this;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                        public String getBrand() {
                            return ((BrandVersion) this.instance).getBrand();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                        public ByteString getBrandBytes() {
                            return ((BrandVersion) this.instance).getBrandBytes();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                        public String getVersion(int i10) {
                            return ((BrandVersion) this.instance).getVersion(i10);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                        public ByteString getVersionBytes(int i10) {
                            return ((BrandVersion) this.instance).getVersionBytes(i10);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                        public int getVersionCount() {
                            return ((BrandVersion) this.instance).getVersionCount();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                        public List<String> getVersionList() {
                            return Collections.unmodifiableList(((BrandVersion) this.instance).getVersionList());
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                        public boolean hasBrand() {
                            return ((BrandVersion) this.instance).hasBrand();
                        }

                        public a setBrand(String str) {
                            copyOnWrite();
                            ((BrandVersion) this.instance).o(str);
                            return this;
                        }

                        public a setBrandBytes(ByteString byteString) {
                            copyOnWrite();
                            ((BrandVersion) this.instance).p(byteString);
                            return this;
                        }

                        public a setVersion(int i10, String str) {
                            copyOnWrite();
                            ((BrandVersion) this.instance).q(i10, str);
                            return this;
                        }

                        private a() {
                            super(BrandVersion.DEFAULT_INSTANCE);
                        }
                    }

                    static {
                        BrandVersion brandVersion = new BrandVersion();
                        DEFAULT_INSTANCE = brandVersion;
                        GeneratedMessageLite.registerDefaultInstance(BrandVersion.class, brandVersion);
                    }

                    private BrandVersion() {
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void clearVersion() {
                        this.version_ = GeneratedMessageLite.emptyProtobufList();
                    }

                    public static BrandVersion getDefaultInstance() {
                        return DEFAULT_INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void j(Iterable iterable) {
                        n();
                        AbstractMessageLite.addAll(iterable, (List) this.version_);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void k(String str) {
                        str.getClass();
                        n();
                        this.version_.add(str);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void l(ByteString byteString) {
                        n();
                        this.version_.add(byteString.toStringUtf8());
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void m() {
                        this.bitField0_ &= -2;
                        this.brand_ = getDefaultInstance().getBrand();
                    }

                    private void n() {
                        Internal.ProtobufList<String> protobufList = this.version_;
                        if (protobufList.isModifiable()) {
                            return;
                        }
                        this.version_ = GeneratedMessageLite.mutableCopy(protobufList);
                    }

                    public static a newBuilder() {
                        return DEFAULT_INSTANCE.createBuilder();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void o(String str) {
                        str.getClass();
                        this.bitField0_ |= 1;
                        this.brand_ = str;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void p(ByteString byteString) {
                        this.brand_ = byteString.toStringUtf8();
                        this.bitField0_ |= 1;
                    }

                    public static BrandVersion parseDelimitedFrom(InputStream inputStream) throws IOException {
                        return (BrandVersion) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                    }

                    public static BrandVersion parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                    }

                    public static Parser<BrandVersion> parser() {
                        return DEFAULT_INSTANCE.getParserForType();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void q(int i10, String str) {
                        str.getClass();
                        n();
                        this.version_.set(i10, str);
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                        switch (a.f47515a[methodToInvoke.ordinal()]) {
                            case 1:
                                return new BrandVersion();
                            case 2:
                                return new a();
                            case 3:
                                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001a", new Object[]{"bitField0_", "brand_", "version_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<BrandVersion> defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    synchronized (BrandVersion.class) {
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

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                    public String getBrand() {
                        return this.brand_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                    public ByteString getBrandBytes() {
                        return ByteString.copyFromUtf8(this.brand_);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                    public String getVersion(int i10) {
                        return this.version_.get(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                    public ByteString getVersionBytes(int i10) {
                        return ByteString.copyFromUtf8(this.version_.get(i10));
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                    public int getVersionCount() {
                        return this.version_.size();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                    public List<String> getVersionList() {
                        return this.version_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.UserAgent.a
                    public boolean hasBrand() {
                        return (this.bitField0_ & 1) != 0;
                    }

                    public static a newBuilder(BrandVersion brandVersion) {
                        return DEFAULT_INSTANCE.createBuilder(brandVersion);
                    }

                    public static BrandVersion parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (BrandVersion) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                    }

                    public static BrandVersion parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                    }

                    public static BrandVersion parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                    }

                    public static BrandVersion parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                    }

                    public static BrandVersion parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                    }

                    public static BrandVersion parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                    }

                    public static BrandVersion parseFrom(InputStream inputStream) throws IOException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                    }

                    public static BrandVersion parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                    }

                    public static BrandVersion parseFrom(CodedInputStream codedInputStream) throws IOException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                    }

                    public static BrandVersion parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (BrandVersion) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                    }
                }

                public enum UserAgentSource implements Internal.EnumLite {
                    UNKNOWN_SOURCE(0),
                    CLIENT_HINTS_LOW_ENTROPY(1),
                    CLIENT_HINTS_HIGH_ENTROPY(2),
                    USER_AGENT_STRING(3);


                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47262f = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public UserAgentSource findValueByNumber(int i10) {
                            return UserAgentSource.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47264a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return UserAgentSource.forNumber(i10) != null;
                        }
                    }

                    UserAgentSource(int i10) {
                        this.value = i10;
                    }

                    public static UserAgentSource forNumber(int i10) {
                        if (i10 == 0) {
                            return UNKNOWN_SOURCE;
                        }
                        if (i10 == 1) {
                            return CLIENT_HINTS_LOW_ENTROPY;
                        }
                        if (i10 == 2) {
                            return CLIENT_HINTS_HIGH_ENTROPY;
                        }
                        if (i10 != 3) {
                            return null;
                        }
                        return USER_AGENT_STRING;
                    }

                    public static Internal.EnumLiteMap<UserAgentSource> internalGetValueMap() {
                        return f47262f;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47264a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static UserAgentSource valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public interface a extends MessageLiteOrBuilder {
                    String getBrand();

                    ByteString getBrandBytes();

                    String getVersion(int i10);

                    ByteString getVersionBytes(int i10);

                    int getVersionCount();

                    List<String> getVersionList();

                    boolean hasBrand();
                }

                public static final class b extends GeneratedMessageLite.Builder implements c {
                    public b addAllBrowsers(Iterable<? extends BrandVersion> iterable) {
                        copyOnWrite();
                        ((UserAgent) this.instance).x(iterable);
                        return this;
                    }

                    public b addBrowsers(BrandVersion brandVersion) {
                        copyOnWrite();
                        ((UserAgent) this.instance).z(brandVersion);
                        return this;
                    }

                    public b clearArchitecture() {
                        copyOnWrite();
                        ((UserAgent) this.instance).A();
                        return this;
                    }

                    public b clearBitness() {
                        copyOnWrite();
                        ((UserAgent) this.instance).B();
                        return this;
                    }

                    public b clearBrowsers() {
                        copyOnWrite();
                        ((UserAgent) this.instance).C();
                        return this;
                    }

                    public b clearMobile() {
                        copyOnWrite();
                        ((UserAgent) this.instance).D();
                        return this;
                    }

                    public b clearModel() {
                        copyOnWrite();
                        ((UserAgent) this.instance).clearModel();
                        return this;
                    }

                    public b clearPlatform() {
                        copyOnWrite();
                        ((UserAgent) this.instance).clearPlatform();
                        return this;
                    }

                    public b clearSource() {
                        copyOnWrite();
                        ((UserAgent) this.instance).E();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public String getArchitecture() {
                        return ((UserAgent) this.instance).getArchitecture();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public ByteString getArchitectureBytes() {
                        return ((UserAgent) this.instance).getArchitectureBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public String getBitness() {
                        return ((UserAgent) this.instance).getBitness();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public ByteString getBitnessBytes() {
                        return ((UserAgent) this.instance).getBitnessBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public BrandVersion getBrowsers(int i10) {
                        return ((UserAgent) this.instance).getBrowsers(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public int getBrowsersCount() {
                        return ((UserAgent) this.instance).getBrowsersCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public List<BrandVersion> getBrowsersList() {
                        return Collections.unmodifiableList(((UserAgent) this.instance).getBrowsersList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public boolean getMobile() {
                        return ((UserAgent) this.instance).getMobile();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public String getModel() {
                        return ((UserAgent) this.instance).getModel();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public ByteString getModelBytes() {
                        return ((UserAgent) this.instance).getModelBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public BrandVersion getPlatform() {
                        return ((UserAgent) this.instance).getPlatform();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public UserAgentSource getSource() {
                        return ((UserAgent) this.instance).getSource();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public boolean hasArchitecture() {
                        return ((UserAgent) this.instance).hasArchitecture();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public boolean hasBitness() {
                        return ((UserAgent) this.instance).hasBitness();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public boolean hasMobile() {
                        return ((UserAgent) this.instance).hasMobile();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public boolean hasModel() {
                        return ((UserAgent) this.instance).hasModel();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public boolean hasPlatform() {
                        return ((UserAgent) this.instance).hasPlatform();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                    public boolean hasSource() {
                        return ((UserAgent) this.instance).hasSource();
                    }

                    public b mergePlatform(BrandVersion brandVersion) {
                        copyOnWrite();
                        ((UserAgent) this.instance).G(brandVersion);
                        return this;
                    }

                    public b removeBrowsers(int i10) {
                        copyOnWrite();
                        ((UserAgent) this.instance).H(i10);
                        return this;
                    }

                    public b setArchitecture(String str) {
                        copyOnWrite();
                        ((UserAgent) this.instance).I(str);
                        return this;
                    }

                    public b setArchitectureBytes(ByteString byteString) {
                        copyOnWrite();
                        ((UserAgent) this.instance).J(byteString);
                        return this;
                    }

                    public b setBitness(String str) {
                        copyOnWrite();
                        ((UserAgent) this.instance).K(str);
                        return this;
                    }

                    public b setBitnessBytes(ByteString byteString) {
                        copyOnWrite();
                        ((UserAgent) this.instance).L(byteString);
                        return this;
                    }

                    public b setBrowsers(int i10, BrandVersion brandVersion) {
                        copyOnWrite();
                        ((UserAgent) this.instance).M(i10, brandVersion);
                        return this;
                    }

                    public b setMobile(boolean z10) {
                        copyOnWrite();
                        ((UserAgent) this.instance).N(z10);
                        return this;
                    }

                    public b setModel(String str) {
                        copyOnWrite();
                        ((UserAgent) this.instance).setModel(str);
                        return this;
                    }

                    public b setModelBytes(ByteString byteString) {
                        copyOnWrite();
                        ((UserAgent) this.instance).setModelBytes(byteString);
                        return this;
                    }

                    public b setPlatform(BrandVersion brandVersion) {
                        copyOnWrite();
                        ((UserAgent) this.instance).O(brandVersion);
                        return this;
                    }

                    public b setSource(UserAgentSource userAgentSource) {
                        copyOnWrite();
                        ((UserAgent) this.instance).P(userAgentSource);
                        return this;
                    }

                    private b() {
                        super(UserAgent.DEFAULT_INSTANCE);
                    }

                    public b addBrowsers(int i10, BrandVersion brandVersion) {
                        copyOnWrite();
                        ((UserAgent) this.instance).y(i10, brandVersion);
                        return this;
                    }

                    public b setBrowsers(int i10, BrandVersion.a aVar) {
                        copyOnWrite();
                        ((UserAgent) this.instance).M(i10, (BrandVersion) aVar.build());
                        return this;
                    }

                    public b setPlatform(BrandVersion.a aVar) {
                        copyOnWrite();
                        ((UserAgent) this.instance).O((BrandVersion) aVar.build());
                        return this;
                    }

                    public b addBrowsers(BrandVersion.a aVar) {
                        copyOnWrite();
                        ((UserAgent) this.instance).z((BrandVersion) aVar.build());
                        return this;
                    }

                    public b addBrowsers(int i10, BrandVersion.a aVar) {
                        copyOnWrite();
                        ((UserAgent) this.instance).y(i10, (BrandVersion) aVar.build());
                        return this;
                    }
                }

                static {
                    UserAgent userAgent = new UserAgent();
                    DEFAULT_INSTANCE = userAgent;
                    GeneratedMessageLite.registerDefaultInstance(UserAgent.class, userAgent);
                }

                private UserAgent() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void A() {
                    this.bitField0_ &= -5;
                    this.architecture_ = getDefaultInstance().getArchitecture();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void B() {
                    this.bitField0_ &= -9;
                    this.bitness_ = getDefaultInstance().getBitness();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void C() {
                    this.browsers_ = GeneratedMessageLite.emptyProtobufList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void D() {
                    this.bitField0_ &= -3;
                    this.mobile_ = false;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void E() {
                    this.bitField0_ &= -33;
                    this.source_ = 0;
                }

                private void F() {
                    Internal.ProtobufList<BrandVersion> protobufList = this.browsers_;
                    if (protobufList.isModifiable()) {
                        return;
                    }
                    this.browsers_ = GeneratedMessageLite.mutableCopy(protobufList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void G(BrandVersion brandVersion) {
                    brandVersion.getClass();
                    BrandVersion brandVersion2 = this.platform_;
                    if (brandVersion2 == null || brandVersion2 == BrandVersion.getDefaultInstance()) {
                        this.platform_ = brandVersion;
                    } else {
                        this.platform_ = (BrandVersion) ((BrandVersion.a) BrandVersion.newBuilder(this.platform_).mergeFrom(brandVersion)).buildPartial();
                    }
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void H(int i10) {
                    F();
                    this.browsers_.remove(i10);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void I(String str) {
                    str.getClass();
                    this.bitField0_ |= 4;
                    this.architecture_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void J(ByteString byteString) {
                    this.architecture_ = byteString.toStringUtf8();
                    this.bitField0_ |= 4;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void K(String str) {
                    str.getClass();
                    this.bitField0_ |= 8;
                    this.bitness_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void L(ByteString byteString) {
                    this.bitness_ = byteString.toStringUtf8();
                    this.bitField0_ |= 8;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void M(int i10, BrandVersion brandVersion) {
                    brandVersion.getClass();
                    F();
                    this.browsers_.set(i10, brandVersion);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void N(boolean z10) {
                    this.bitField0_ |= 2;
                    this.mobile_ = z10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void O(BrandVersion brandVersion) {
                    brandVersion.getClass();
                    this.platform_ = brandVersion;
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void P(UserAgentSource userAgentSource) {
                    this.source_ = userAgentSource.getNumber();
                    this.bitField0_ |= 32;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void clearModel() {
                    this.bitField0_ &= -17;
                    this.model_ = getDefaultInstance().getModel();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void clearPlatform() {
                    this.platform_ = null;
                    this.bitField0_ &= -2;
                }

                public static UserAgent getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static b newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                public static UserAgent parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (UserAgent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static UserAgent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<UserAgent> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setModel(String str) {
                    str.getClass();
                    this.bitField0_ |= 16;
                    this.model_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setModelBytes(ByteString byteString) {
                    this.model_ = byteString.toStringUtf8();
                    this.bitField0_ |= 16;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void x(Iterable iterable) {
                    F();
                    AbstractMessageLite.addAll(iterable, (List) this.browsers_);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void y(int i10, BrandVersion brandVersion) {
                    brandVersion.getClass();
                    F();
                    this.browsers_.add(i10, brandVersion);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void z(BrandVersion brandVersion) {
                    brandVersion.getClass();
                    F();
                    this.browsers_.add(brandVersion);
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new UserAgent();
                        case 2:
                            return new b();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဇ\u0001\u0004ဈ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဌ\u0005", new Object[]{"bitField0_", "browsers_", BrandVersion.class, "platform_", "mobile_", "architecture_", "bitness_", "model_", "source_", UserAgentSource.internalGetVerifier()});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<UserAgent> defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                synchronized (UserAgent.class) {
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

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public String getArchitecture() {
                    return this.architecture_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public ByteString getArchitectureBytes() {
                    return ByteString.copyFromUtf8(this.architecture_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public String getBitness() {
                    return this.bitness_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public ByteString getBitnessBytes() {
                    return ByteString.copyFromUtf8(this.bitness_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public BrandVersion getBrowsers(int i10) {
                    return this.browsers_.get(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public int getBrowsersCount() {
                    return this.browsers_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public List<BrandVersion> getBrowsersList() {
                    return this.browsers_;
                }

                public a getBrowsersOrBuilder(int i10) {
                    return this.browsers_.get(i10);
                }

                public List<? extends a> getBrowsersOrBuilderList() {
                    return this.browsers_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public boolean getMobile() {
                    return this.mobile_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public String getModel() {
                    return this.model_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public ByteString getModelBytes() {
                    return ByteString.copyFromUtf8(this.model_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public BrandVersion getPlatform() {
                    BrandVersion brandVersion = this.platform_;
                    return brandVersion == null ? BrandVersion.getDefaultInstance() : brandVersion;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public UserAgentSource getSource() {
                    UserAgentSource userAgentSourceForNumber = UserAgentSource.forNumber(this.source_);
                    return userAgentSourceForNumber == null ? UserAgentSource.UNKNOWN_SOURCE : userAgentSourceForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public boolean hasArchitecture() {
                    return (this.bitField0_ & 4) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public boolean hasBitness() {
                    return (this.bitField0_ & 8) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public boolean hasMobile() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public boolean hasModel() {
                    return (this.bitField0_ & 16) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public boolean hasPlatform() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Device.c
                public boolean hasSource() {
                    return (this.bitField0_ & 32) != 0;
                }

                public static b newBuilder(UserAgent userAgent) {
                    return DEFAULT_INSTANCE.createBuilder(userAgent);
                }

                public static UserAgent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (UserAgent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static UserAgent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static UserAgent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static UserAgent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static UserAgent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static UserAgent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static UserAgent parseFrom(InputStream inputStream) throws IOException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static UserAgent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static UserAgent parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static UserAgent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (UserAgent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.ExtendableBuilder implements c {
                public a clearCarrier() {
                    copyOnWrite();
                    ((Device) this.instance).J0();
                    return this;
                }

                public a clearConnectiontype() {
                    copyOnWrite();
                    ((Device) this.instance).K0();
                    return this;
                }

                public a clearDevicetype() {
                    copyOnWrite();
                    ((Device) this.instance).L0();
                    return this;
                }

                @Deprecated
                public a clearDidmd5() {
                    copyOnWrite();
                    ((Device) this.instance).M0();
                    return this;
                }

                @Deprecated
                public a clearDidsha1() {
                    copyOnWrite();
                    ((Device) this.instance).N0();
                    return this;
                }

                public a clearDnt() {
                    copyOnWrite();
                    ((Device) this.instance).O0();
                    return this;
                }

                @Deprecated
                public a clearDpidmd5() {
                    copyOnWrite();
                    ((Device) this.instance).P0();
                    return this;
                }

                @Deprecated
                public a clearDpidsha1() {
                    copyOnWrite();
                    ((Device) this.instance).Q0();
                    return this;
                }

                public a clearFlashver() {
                    copyOnWrite();
                    ((Device) this.instance).R0();
                    return this;
                }

                public a clearGeo() {
                    copyOnWrite();
                    ((Device) this.instance).S0();
                    return this;
                }

                public a clearGeofetch() {
                    copyOnWrite();
                    ((Device) this.instance).T0();
                    return this;
                }

                public a clearH() {
                    copyOnWrite();
                    ((Device) this.instance).U0();
                    return this;
                }

                public a clearHwv() {
                    copyOnWrite();
                    ((Device) this.instance).V0();
                    return this;
                }

                public a clearIfa() {
                    copyOnWrite();
                    ((Device) this.instance).W0();
                    return this;
                }

                public a clearIp() {
                    copyOnWrite();
                    ((Device) this.instance).X0();
                    return this;
                }

                public a clearIpv6() {
                    copyOnWrite();
                    ((Device) this.instance).Y0();
                    return this;
                }

                public a clearJs() {
                    copyOnWrite();
                    ((Device) this.instance).Z0();
                    return this;
                }

                public a clearLangb() {
                    copyOnWrite();
                    ((Device) this.instance).a1();
                    return this;
                }

                public a clearLanguage() {
                    copyOnWrite();
                    ((Device) this.instance).clearLanguage();
                    return this;
                }

                public a clearLmt() {
                    copyOnWrite();
                    ((Device) this.instance).b1();
                    return this;
                }

                @Deprecated
                public a clearMacmd5() {
                    copyOnWrite();
                    ((Device) this.instance).c1();
                    return this;
                }

                @Deprecated
                public a clearMacsha1() {
                    copyOnWrite();
                    ((Device) this.instance).d1();
                    return this;
                }

                public a clearMake() {
                    copyOnWrite();
                    ((Device) this.instance).clearMake();
                    return this;
                }

                public a clearMccmnc() {
                    copyOnWrite();
                    ((Device) this.instance).e1();
                    return this;
                }

                public a clearModel() {
                    copyOnWrite();
                    ((Device) this.instance).clearModel();
                    return this;
                }

                public a clearOs() {
                    copyOnWrite();
                    ((Device) this.instance).clearOs();
                    return this;
                }

                public a clearOsv() {
                    copyOnWrite();
                    ((Device) this.instance).f1();
                    return this;
                }

                public a clearPpi() {
                    copyOnWrite();
                    ((Device) this.instance).g1();
                    return this;
                }

                public a clearPxratio() {
                    copyOnWrite();
                    ((Device) this.instance).h1();
                    return this;
                }

                public a clearSua() {
                    copyOnWrite();
                    ((Device) this.instance).i1();
                    return this;
                }

                public a clearUa() {
                    copyOnWrite();
                    ((Device) this.instance).j1();
                    return this;
                }

                public a clearW() {
                    copyOnWrite();
                    ((Device) this.instance).k1();
                    return this;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getCarrier() {
                    return ((Device) this.instance).getCarrier();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getCarrierBytes() {
                    return ((Device) this.instance).getCarrierBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ConnectionType getConnectiontype() {
                    return ((Device) this.instance).getConnectiontype();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public DeviceType getDevicetype() {
                    return ((Device) this.instance).getDevicetype();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public String getDidmd5() {
                    return ((Device) this.instance).getDidmd5();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public ByteString getDidmd5Bytes() {
                    return ((Device) this.instance).getDidmd5Bytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public String getDidsha1() {
                    return ((Device) this.instance).getDidsha1();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public ByteString getDidsha1Bytes() {
                    return ((Device) this.instance).getDidsha1Bytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean getDnt() {
                    return ((Device) this.instance).getDnt();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public String getDpidmd5() {
                    return ((Device) this.instance).getDpidmd5();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public ByteString getDpidmd5Bytes() {
                    return ((Device) this.instance).getDpidmd5Bytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public String getDpidsha1() {
                    return ((Device) this.instance).getDpidsha1();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public ByteString getDpidsha1Bytes() {
                    return ((Device) this.instance).getDpidsha1Bytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getFlashver() {
                    return ((Device) this.instance).getFlashver();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getFlashverBytes() {
                    return ((Device) this.instance).getFlashverBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public Geo getGeo() {
                    return ((Device) this.instance).getGeo();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean getGeofetch() {
                    return ((Device) this.instance).getGeofetch();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public int getH() {
                    return ((Device) this.instance).getH();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getHwv() {
                    return ((Device) this.instance).getHwv();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getHwvBytes() {
                    return ((Device) this.instance).getHwvBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getIfa() {
                    return ((Device) this.instance).getIfa();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getIfaBytes() {
                    return ((Device) this.instance).getIfaBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getIp() {
                    return ((Device) this.instance).getIp();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getIpBytes() {
                    return ((Device) this.instance).getIpBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getIpv6() {
                    return ((Device) this.instance).getIpv6();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getIpv6Bytes() {
                    return ((Device) this.instance).getIpv6Bytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean getJs() {
                    return ((Device) this.instance).getJs();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getLangb() {
                    return ((Device) this.instance).getLangb();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getLangbBytes() {
                    return ((Device) this.instance).getLangbBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getLanguage() {
                    return ((Device) this.instance).getLanguage();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getLanguageBytes() {
                    return ((Device) this.instance).getLanguageBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean getLmt() {
                    return ((Device) this.instance).getLmt();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public String getMacmd5() {
                    return ((Device) this.instance).getMacmd5();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public ByteString getMacmd5Bytes() {
                    return ((Device) this.instance).getMacmd5Bytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public String getMacsha1() {
                    return ((Device) this.instance).getMacsha1();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public ByteString getMacsha1Bytes() {
                    return ((Device) this.instance).getMacsha1Bytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getMake() {
                    return ((Device) this.instance).getMake();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getMakeBytes() {
                    return ((Device) this.instance).getMakeBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getMccmnc() {
                    return ((Device) this.instance).getMccmnc();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getMccmncBytes() {
                    return ((Device) this.instance).getMccmncBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getModel() {
                    return ((Device) this.instance).getModel();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getModelBytes() {
                    return ((Device) this.instance).getModelBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getOs() {
                    return ((Device) this.instance).getOs();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getOsBytes() {
                    return ((Device) this.instance).getOsBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getOsv() {
                    return ((Device) this.instance).getOsv();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getOsvBytes() {
                    return ((Device) this.instance).getOsvBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public int getPpi() {
                    return ((Device) this.instance).getPpi();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public double getPxratio() {
                    return ((Device) this.instance).getPxratio();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public UserAgent getSua() {
                    return ((Device) this.instance).getSua();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public String getUa() {
                    return ((Device) this.instance).getUa();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public ByteString getUaBytes() {
                    return ((Device) this.instance).getUaBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public int getW() {
                    return ((Device) this.instance).getW();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasCarrier() {
                    return ((Device) this.instance).hasCarrier();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasConnectiontype() {
                    return ((Device) this.instance).hasConnectiontype();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasDevicetype() {
                    return ((Device) this.instance).hasDevicetype();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public boolean hasDidmd5() {
                    return ((Device) this.instance).hasDidmd5();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public boolean hasDidsha1() {
                    return ((Device) this.instance).hasDidsha1();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasDnt() {
                    return ((Device) this.instance).hasDnt();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public boolean hasDpidmd5() {
                    return ((Device) this.instance).hasDpidmd5();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public boolean hasDpidsha1() {
                    return ((Device) this.instance).hasDpidsha1();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasFlashver() {
                    return ((Device) this.instance).hasFlashver();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasGeo() {
                    return ((Device) this.instance).hasGeo();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasGeofetch() {
                    return ((Device) this.instance).hasGeofetch();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasH() {
                    return ((Device) this.instance).hasH();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasHwv() {
                    return ((Device) this.instance).hasHwv();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasIfa() {
                    return ((Device) this.instance).hasIfa();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasIp() {
                    return ((Device) this.instance).hasIp();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasIpv6() {
                    return ((Device) this.instance).hasIpv6();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasJs() {
                    return ((Device) this.instance).hasJs();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasLangb() {
                    return ((Device) this.instance).hasLangb();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasLanguage() {
                    return ((Device) this.instance).hasLanguage();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasLmt() {
                    return ((Device) this.instance).hasLmt();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public boolean hasMacmd5() {
                    return ((Device) this.instance).hasMacmd5();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                @Deprecated
                public boolean hasMacsha1() {
                    return ((Device) this.instance).hasMacsha1();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasMake() {
                    return ((Device) this.instance).hasMake();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasMccmnc() {
                    return ((Device) this.instance).hasMccmnc();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasModel() {
                    return ((Device) this.instance).hasModel();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasOs() {
                    return ((Device) this.instance).hasOs();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasOsv() {
                    return ((Device) this.instance).hasOsv();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasPpi() {
                    return ((Device) this.instance).hasPpi();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasPxratio() {
                    return ((Device) this.instance).hasPxratio();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasSua() {
                    return ((Device) this.instance).hasSua();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasUa() {
                    return ((Device) this.instance).hasUa();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
                public boolean hasW() {
                    return ((Device) this.instance).hasW();
                }

                public a mergeGeo(Geo geo) {
                    copyOnWrite();
                    ((Device) this.instance).l1(geo);
                    return this;
                }

                public a mergeSua(UserAgent userAgent) {
                    copyOnWrite();
                    ((Device) this.instance).m1(userAgent);
                    return this;
                }

                public a setCarrier(String str) {
                    copyOnWrite();
                    ((Device) this.instance).n1(str);
                    return this;
                }

                public a setCarrierBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).o1(byteString);
                    return this;
                }

                public a setConnectiontype(ConnectionType connectionType) {
                    copyOnWrite();
                    ((Device) this.instance).p1(connectionType);
                    return this;
                }

                public a setDevicetype(DeviceType deviceType) {
                    copyOnWrite();
                    ((Device) this.instance).q1(deviceType);
                    return this;
                }

                @Deprecated
                public a setDidmd5(String str) {
                    copyOnWrite();
                    ((Device) this.instance).r1(str);
                    return this;
                }

                @Deprecated
                public a setDidmd5Bytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).s1(byteString);
                    return this;
                }

                @Deprecated
                public a setDidsha1(String str) {
                    copyOnWrite();
                    ((Device) this.instance).t1(str);
                    return this;
                }

                @Deprecated
                public a setDidsha1Bytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).u1(byteString);
                    return this;
                }

                public a setDnt(boolean z10) {
                    copyOnWrite();
                    ((Device) this.instance).v1(z10);
                    return this;
                }

                @Deprecated
                public a setDpidmd5(String str) {
                    copyOnWrite();
                    ((Device) this.instance).w1(str);
                    return this;
                }

                @Deprecated
                public a setDpidmd5Bytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).x1(byteString);
                    return this;
                }

                @Deprecated
                public a setDpidsha1(String str) {
                    copyOnWrite();
                    ((Device) this.instance).y1(str);
                    return this;
                }

                @Deprecated
                public a setDpidsha1Bytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).z1(byteString);
                    return this;
                }

                public a setFlashver(String str) {
                    copyOnWrite();
                    ((Device) this.instance).A1(str);
                    return this;
                }

                public a setFlashverBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).B1(byteString);
                    return this;
                }

                public a setGeo(Geo geo) {
                    copyOnWrite();
                    ((Device) this.instance).C1(geo);
                    return this;
                }

                public a setGeofetch(boolean z10) {
                    copyOnWrite();
                    ((Device) this.instance).D1(z10);
                    return this;
                }

                public a setH(int i10) {
                    copyOnWrite();
                    ((Device) this.instance).E1(i10);
                    return this;
                }

                public a setHwv(String str) {
                    copyOnWrite();
                    ((Device) this.instance).F1(str);
                    return this;
                }

                public a setHwvBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).G1(byteString);
                    return this;
                }

                public a setIfa(String str) {
                    copyOnWrite();
                    ((Device) this.instance).H1(str);
                    return this;
                }

                public a setIfaBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).I1(byteString);
                    return this;
                }

                public a setIp(String str) {
                    copyOnWrite();
                    ((Device) this.instance).J1(str);
                    return this;
                }

                public a setIpBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).K1(byteString);
                    return this;
                }

                public a setIpv6(String str) {
                    copyOnWrite();
                    ((Device) this.instance).L1(str);
                    return this;
                }

                public a setIpv6Bytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).M1(byteString);
                    return this;
                }

                public a setJs(boolean z10) {
                    copyOnWrite();
                    ((Device) this.instance).N1(z10);
                    return this;
                }

                public a setLangb(String str) {
                    copyOnWrite();
                    ((Device) this.instance).O1(str);
                    return this;
                }

                public a setLangbBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).P1(byteString);
                    return this;
                }

                public a setLanguage(String str) {
                    copyOnWrite();
                    ((Device) this.instance).setLanguage(str);
                    return this;
                }

                public a setLanguageBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).setLanguageBytes(byteString);
                    return this;
                }

                public a setLmt(boolean z10) {
                    copyOnWrite();
                    ((Device) this.instance).Q1(z10);
                    return this;
                }

                @Deprecated
                public a setMacmd5(String str) {
                    copyOnWrite();
                    ((Device) this.instance).R1(str);
                    return this;
                }

                @Deprecated
                public a setMacmd5Bytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).S1(byteString);
                    return this;
                }

                @Deprecated
                public a setMacsha1(String str) {
                    copyOnWrite();
                    ((Device) this.instance).T1(str);
                    return this;
                }

                @Deprecated
                public a setMacsha1Bytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).U1(byteString);
                    return this;
                }

                public a setMake(String str) {
                    copyOnWrite();
                    ((Device) this.instance).setMake(str);
                    return this;
                }

                public a setMakeBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).setMakeBytes(byteString);
                    return this;
                }

                public a setMccmnc(String str) {
                    copyOnWrite();
                    ((Device) this.instance).V1(str);
                    return this;
                }

                public a setMccmncBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).W1(byteString);
                    return this;
                }

                public a setModel(String str) {
                    copyOnWrite();
                    ((Device) this.instance).setModel(str);
                    return this;
                }

                public a setModelBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).setModelBytes(byteString);
                    return this;
                }

                public a setOs(String str) {
                    copyOnWrite();
                    ((Device) this.instance).setOs(str);
                    return this;
                }

                public a setOsBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).setOsBytes(byteString);
                    return this;
                }

                public a setOsv(String str) {
                    copyOnWrite();
                    ((Device) this.instance).X1(str);
                    return this;
                }

                public a setOsvBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).Y1(byteString);
                    return this;
                }

                public a setPpi(int i10) {
                    copyOnWrite();
                    ((Device) this.instance).Z1(i10);
                    return this;
                }

                public a setPxratio(double d10) {
                    copyOnWrite();
                    ((Device) this.instance).a2(d10);
                    return this;
                }

                public a setSua(UserAgent userAgent) {
                    copyOnWrite();
                    ((Device) this.instance).b2(userAgent);
                    return this;
                }

                public a setUa(String str) {
                    copyOnWrite();
                    ((Device) this.instance).c2(str);
                    return this;
                }

                public a setUaBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).d2(byteString);
                    return this;
                }

                public a setW(int i10) {
                    copyOnWrite();
                    ((Device) this.instance).e2(i10);
                    return this;
                }

                private a() {
                    super(Device.DEFAULT_INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public a setGeo(Geo.a aVar) {
                    copyOnWrite();
                    ((Device) this.instance).C1((Geo) aVar.build());
                    return this;
                }

                public a setSua(UserAgent.b bVar) {
                    copyOnWrite();
                    ((Device) this.instance).b2((UserAgent) bVar.build());
                    return this;
                }
            }

            public interface b extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                int getAccuracy();

                String getCity();

                ByteString getCityBytes();

                String getCountry();

                ByteString getCountryBytes();

                Geo.LocationService getIpservice();

                int getLastfix();

                double getLat();

                double getLon();

                String getMetro();

                ByteString getMetroBytes();

                String getRegion();

                ByteString getRegionBytes();

                String getRegionfips104();

                ByteString getRegionfips104Bytes();

                Geo.LocationType getType();

                int getUtcoffset();

                String getZip();

                ByteString getZipBytes();

                boolean hasAccuracy();

                boolean hasCity();

                boolean hasCountry();

                boolean hasIpservice();

                boolean hasLastfix();

                boolean hasLat();

                boolean hasLon();

                boolean hasMetro();

                boolean hasRegion();

                boolean hasRegionfips104();

                boolean hasType();

                boolean hasUtcoffset();

                boolean hasZip();
            }

            public interface c extends MessageLiteOrBuilder {
                String getArchitecture();

                ByteString getArchitectureBytes();

                String getBitness();

                ByteString getBitnessBytes();

                UserAgent.BrandVersion getBrowsers(int i10);

                int getBrowsersCount();

                List<UserAgent.BrandVersion> getBrowsersList();

                boolean getMobile();

                String getModel();

                ByteString getModelBytes();

                UserAgent.BrandVersion getPlatform();

                UserAgent.UserAgentSource getSource();

                boolean hasArchitecture();

                boolean hasBitness();

                boolean hasMobile();

                boolean hasModel();

                boolean hasPlatform();

                boolean hasSource();
            }

            static {
                Device device = new Device();
                DEFAULT_INSTANCE = device;
                GeneratedMessageLite.registerDefaultInstance(Device.class, device);
            }

            private Device() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void A1(String str) {
                str.getClass();
                this.bitField0_ |= 524288;
                this.flashver_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void B1(ByteString byteString) {
                this.flashver_ = byteString.toStringUtf8();
                this.bitField0_ |= 524288;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void C1(Geo geo) {
                geo.getClass();
                this.geo_ = geo;
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void D1(boolean z10) {
                this.bitField0_ |= 262144;
                this.geofetch_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void E1(int i10) {
                this.bitField0_ |= 16384;
                this.h_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void F1(String str) {
                str.getClass();
                this.bitField0_ |= 4096;
                this.hwv_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void G1(ByteString byteString) {
                this.hwv_ = byteString.toStringUtf8();
                this.bitField0_ |= 4096;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void H1(String str) {
                str.getClass();
                this.bitField0_ |= 33554432;
                this.ifa_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void I1(ByteString byteString) {
                this.ifa_ = byteString.toStringUtf8();
                this.bitField0_ |= 33554432;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void J0() {
                this.bitField0_ &= -4194305;
                this.carrier_ = getDefaultInstance().getCarrier();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void J1(String str) {
                str.getClass();
                this.bitField0_ |= 32;
                this.ip_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void K0() {
                this.bitField0_ &= -16777217;
                this.connectiontype_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void K1(ByteString byteString) {
                this.ip_ = byteString.toStringUtf8();
                this.bitField0_ |= 32;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void L0() {
                this.bitField0_ &= -129;
                this.devicetype_ = 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void L1(String str) {
                str.getClass();
                this.bitField0_ |= 64;
                this.ipv6_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void M0() {
                this.bitField0_ &= -134217729;
                this.didmd5_ = getDefaultInstance().getDidmd5();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void M1(ByteString byteString) {
                this.ipv6_ = byteString.toStringUtf8();
                this.bitField0_ |= 64;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void N0() {
                this.bitField0_ &= -67108865;
                this.didsha1_ = getDefaultInstance().getDidsha1();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void N1(boolean z10) {
                this.bitField0_ |= 131072;
                this.js_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void O0() {
                this.bitField0_ &= -3;
                this.dnt_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void O1(String str) {
                str.getClass();
                this.bitField0_ |= 2097152;
                this.langb_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void P0() {
                this.bitField0_ &= -536870913;
                this.dpidmd5_ = getDefaultInstance().getDpidmd5();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void P1(ByteString byteString) {
                this.langb_ = byteString.toStringUtf8();
                this.bitField0_ |= 2097152;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Q0() {
                this.bitField0_ &= -268435457;
                this.dpidsha1_ = getDefaultInstance().getDpidsha1();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Q1(boolean z10) {
                this.bitField0_ |= 4;
                this.lmt_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void R0() {
                this.bitField0_ &= -524289;
                this.flashver_ = getDefaultInstance().getFlashver();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void R1(String str) {
                str.getClass();
                this.bitField0_ |= Integer.MIN_VALUE;
                this.macmd5_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void S0() {
                this.geo_ = null;
                this.bitField0_ &= -2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void S1(ByteString byteString) {
                this.macmd5_ = byteString.toStringUtf8();
                this.bitField0_ |= Integer.MIN_VALUE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void T0() {
                this.bitField0_ &= -262145;
                this.geofetch_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void T1(String str) {
                str.getClass();
                this.bitField0_ |= 1073741824;
                this.macsha1_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void U0() {
                this.bitField0_ &= -16385;
                this.h_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void U1(ByteString byteString) {
                this.macsha1_ = byteString.toStringUtf8();
                this.bitField0_ |= 1073741824;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void V0() {
                this.bitField0_ &= -4097;
                this.hwv_ = getDefaultInstance().getHwv();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void V1(String str) {
                str.getClass();
                this.bitField0_ |= 8388608;
                this.mccmnc_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void W0() {
                this.bitField0_ &= -33554433;
                this.ifa_ = getDefaultInstance().getIfa();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void W1(ByteString byteString) {
                this.mccmnc_ = byteString.toStringUtf8();
                this.bitField0_ |= 8388608;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void X0() {
                this.bitField0_ &= -33;
                this.ip_ = getDefaultInstance().getIp();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void X1(String str) {
                str.getClass();
                this.bitField0_ |= 2048;
                this.osv_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Y0() {
                this.bitField0_ &= -65;
                this.ipv6_ = getDefaultInstance().getIpv6();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Y1(ByteString byteString) {
                this.osv_ = byteString.toStringUtf8();
                this.bitField0_ |= 2048;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Z0() {
                this.bitField0_ &= -131073;
                this.js_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Z1(int i10) {
                this.bitField0_ |= 32768;
                this.ppi_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a1() {
                this.bitField0_ &= -2097153;
                this.langb_ = getDefaultInstance().getLangb();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a2(double d10) {
                this.bitField0_ |= 65536;
                this.pxratio_ = d10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b1() {
                this.bitField0_ &= -5;
                this.lmt_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b2(UserAgent userAgent) {
                userAgent.getClass();
                this.sua_ = userAgent;
                this.bitField0_ |= 16;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void c1() {
                this.bitField0_ &= Integer.MAX_VALUE;
                this.macmd5_ = getDefaultInstance().getMacmd5();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void c2(String str) {
                str.getClass();
                this.bitField0_ |= 8;
                this.ua_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearLanguage() {
                this.bitField0_ &= -1048577;
                this.language_ = getDefaultInstance().getLanguage();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearMake() {
                this.bitField0_ &= -257;
                this.make_ = getDefaultInstance().getMake();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearModel() {
                this.bitField0_ &= -513;
                this.model_ = getDefaultInstance().getModel();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearOs() {
                this.bitField0_ &= -1025;
                this.os_ = getDefaultInstance().getOs();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d1() {
                this.bitField0_ &= -1073741825;
                this.macsha1_ = getDefaultInstance().getMacsha1();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d2(ByteString byteString) {
                this.ua_ = byteString.toStringUtf8();
                this.bitField0_ |= 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e1() {
                this.bitField0_ &= -8388609;
                this.mccmnc_ = getDefaultInstance().getMccmnc();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e2(int i10) {
                this.bitField0_ |= 8192;
                this.w_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f1() {
                this.bitField0_ &= -2049;
                this.osv_ = getDefaultInstance().getOsv();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g1() {
                this.bitField0_ &= -32769;
                this.ppi_ = 0;
            }

            public static Device getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h1() {
                this.bitField0_ &= -65537;
                this.pxratio_ = 0.0d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i1() {
                this.sua_ = null;
                this.bitField0_ &= -17;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void j1() {
                this.bitField0_ &= -9;
                this.ua_ = getDefaultInstance().getUa();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k1() {
                this.bitField0_ &= -8193;
                this.w_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void l1(Geo geo) {
                geo.getClass();
                Geo geo2 = this.geo_;
                if (geo2 == null || geo2 == Geo.getDefaultInstance()) {
                    this.geo_ = geo;
                } else {
                    this.geo_ = (Geo) ((Geo.a) Geo.newBuilder(this.geo_).mergeFrom(geo)).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m1(UserAgent userAgent) {
                userAgent.getClass();
                UserAgent userAgent2 = this.sua_;
                if (userAgent2 == null || userAgent2 == UserAgent.getDefaultInstance()) {
                    this.sua_ = userAgent;
                } else {
                    this.sua_ = (UserAgent) ((UserAgent.b) UserAgent.newBuilder(this.sua_).mergeFrom(userAgent)).buildPartial();
                }
                this.bitField0_ |= 16;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void n1(String str) {
                str.getClass();
                this.bitField0_ |= 4194304;
                this.carrier_ = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void o1(ByteString byteString) {
                this.carrier_ = byteString.toStringUtf8();
                this.bitField0_ |= 4194304;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void p1(ConnectionType connectionType) {
                this.connectiontype_ = connectionType.getNumber();
                this.bitField0_ |= 16777216;
            }

            public static Device parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Device) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Device parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Device> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void q1(DeviceType deviceType) {
                this.devicetype_ = deviceType.getNumber();
                this.bitField0_ |= 128;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void r1(String str) {
                str.getClass();
                this.bitField0_ |= C.BUFFER_FLAG_FIRST_SAMPLE;
                this.didmd5_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void s1(ByteString byteString) {
                this.didmd5_ = byteString.toStringUtf8();
                this.bitField0_ |= C.BUFFER_FLAG_FIRST_SAMPLE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setLanguage(String str) {
                str.getClass();
                this.bitField0_ |= 1048576;
                this.language_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setLanguageBytes(ByteString byteString) {
                this.language_ = byteString.toStringUtf8();
                this.bitField0_ |= 1048576;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setMake(String str) {
                str.getClass();
                this.bitField0_ |= 256;
                this.make_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setMakeBytes(ByteString byteString) {
                this.make_ = byteString.toStringUtf8();
                this.bitField0_ |= 256;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setModel(String str) {
                str.getClass();
                this.bitField0_ |= 512;
                this.model_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setModelBytes(ByteString byteString) {
                this.model_ = byteString.toStringUtf8();
                this.bitField0_ |= 512;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setOs(String str) {
                str.getClass();
                this.bitField0_ |= 1024;
                this.os_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setOsBytes(ByteString byteString) {
                this.os_ = byteString.toStringUtf8();
                this.bitField0_ |= 1024;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void t1(String str) {
                str.getClass();
                this.bitField0_ |= AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                this.didsha1_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void u1(ByteString byteString) {
                this.didsha1_ = byteString.toStringUtf8();
                this.bitField0_ |= AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void v1(boolean z10) {
                this.bitField0_ |= 2;
                this.dnt_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void w1(String str) {
                str.getClass();
                this.bitField0_ |= 536870912;
                this.dpidmd5_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void x1(ByteString byteString) {
                this.dpidmd5_ = byteString.toStringUtf8();
                this.bitField0_ |= 536870912;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void y1(String str) {
                str.getClass();
                this.bitField0_ |= 268435456;
                this.dpidsha1_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void z1(ByteString byteString) {
                this.dpidsha1_ = byteString.toStringUtf8();
                this.bitField0_ |= 268435456;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47515a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Device();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001 \u0000\u0001\u0001  \u0000\u0000\u0001\u0001ဇ\u0001\u0002ဈ\u0003\u0003ဈ\u0005\u0004ᐉ\u0000\u0005ဈ\u001a\u0006ဈ\u001b\u0007ဈ\u001c\bဈ\u001d\tဈ\u0006\nဈ\u0016\u000bဈ\u0014\fဈ\b\rဈ\t\u000eဈ\n\u000fဈ\u000b\u0010ဇ\u0011\u0011ဌ\u0018\u0012ဌ\u0007\u0013ဈ\u0013\u0014ဈ\u0019\u0015ဈ\u001e\u0016ဈ\u001f\u0017ဇ\u0002\u0018ဈ\f\u0019င\r\u001aင\u000e\u001bင\u000f\u001cက\u0010\u001dဇ\u0012\u001eဈ\u0017\u001fဉ\u0004 ဈ\u0015", new Object[]{"bitField0_", "dnt_", "ua_", "ip_", "geo_", "didsha1_", "didmd5_", "dpidsha1_", "dpidmd5_", "ipv6_", "carrier_", "language_", "make_", "model_", "os_", "osv_", "js_", "connectiontype_", ConnectionType.internalGetVerifier(), "devicetype_", DeviceType.internalGetVerifier(), "flashver_", "ifa_", "macsha1_", "macmd5_", "lmt_", "hwv_", "w_", "h_", "ppi_", "pxratio_", "geofetch_", "mccmnc_", "sua_", "langb_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Device> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (Device.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getCarrier() {
                return this.carrier_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getCarrierBytes() {
                return ByteString.copyFromUtf8(this.carrier_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ConnectionType getConnectiontype() {
                ConnectionType connectionTypeForNumber = ConnectionType.forNumber(this.connectiontype_);
                return connectionTypeForNumber == null ? ConnectionType.CONNECTION_UNKNOWN : connectionTypeForNumber;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public DeviceType getDevicetype() {
                DeviceType deviceTypeForNumber = DeviceType.forNumber(this.devicetype_);
                return deviceTypeForNumber == null ? DeviceType.MOBILE : deviceTypeForNumber;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public String getDidmd5() {
                return this.didmd5_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public ByteString getDidmd5Bytes() {
                return ByteString.copyFromUtf8(this.didmd5_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public String getDidsha1() {
                return this.didsha1_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public ByteString getDidsha1Bytes() {
                return ByteString.copyFromUtf8(this.didsha1_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean getDnt() {
                return this.dnt_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public String getDpidmd5() {
                return this.dpidmd5_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public ByteString getDpidmd5Bytes() {
                return ByteString.copyFromUtf8(this.dpidmd5_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public String getDpidsha1() {
                return this.dpidsha1_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public ByteString getDpidsha1Bytes() {
                return ByteString.copyFromUtf8(this.dpidsha1_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getFlashver() {
                return this.flashver_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getFlashverBytes() {
                return ByteString.copyFromUtf8(this.flashver_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public Geo getGeo() {
                Geo geo = this.geo_;
                return geo == null ? Geo.getDefaultInstance() : geo;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean getGeofetch() {
                return this.geofetch_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public int getH() {
                return this.h_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getHwv() {
                return this.hwv_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getHwvBytes() {
                return ByteString.copyFromUtf8(this.hwv_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getIfa() {
                return this.ifa_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getIfaBytes() {
                return ByteString.copyFromUtf8(this.ifa_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getIp() {
                return this.ip_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getIpBytes() {
                return ByteString.copyFromUtf8(this.ip_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getIpv6() {
                return this.ipv6_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getIpv6Bytes() {
                return ByteString.copyFromUtf8(this.ipv6_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean getJs() {
                return this.js_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getLangb() {
                return this.langb_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getLangbBytes() {
                return ByteString.copyFromUtf8(this.langb_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getLanguage() {
                return this.language_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getLanguageBytes() {
                return ByteString.copyFromUtf8(this.language_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean getLmt() {
                return this.lmt_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public String getMacmd5() {
                return this.macmd5_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public ByteString getMacmd5Bytes() {
                return ByteString.copyFromUtf8(this.macmd5_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public String getMacsha1() {
                return this.macsha1_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public ByteString getMacsha1Bytes() {
                return ByteString.copyFromUtf8(this.macsha1_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getMake() {
                return this.make_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getMakeBytes() {
                return ByteString.copyFromUtf8(this.make_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getMccmnc() {
                return this.mccmnc_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getMccmncBytes() {
                return ByteString.copyFromUtf8(this.mccmnc_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getModel() {
                return this.model_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getModelBytes() {
                return ByteString.copyFromUtf8(this.model_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getOs() {
                return this.os_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getOsBytes() {
                return ByteString.copyFromUtf8(this.os_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getOsv() {
                return this.osv_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getOsvBytes() {
                return ByteString.copyFromUtf8(this.osv_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public int getPpi() {
                return this.ppi_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public double getPxratio() {
                return this.pxratio_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public UserAgent getSua() {
                UserAgent userAgent = this.sua_;
                return userAgent == null ? UserAgent.getDefaultInstance() : userAgent;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public String getUa() {
                return this.ua_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public ByteString getUaBytes() {
                return ByteString.copyFromUtf8(this.ua_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public int getW() {
                return this.w_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasCarrier() {
                return (this.bitField0_ & 4194304) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasConnectiontype() {
                return (this.bitField0_ & 16777216) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasDevicetype() {
                return (this.bitField0_ & 128) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public boolean hasDidmd5() {
                return (this.bitField0_ & C.BUFFER_FLAG_FIRST_SAMPLE) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public boolean hasDidsha1() {
                return (this.bitField0_ & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasDnt() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public boolean hasDpidmd5() {
                return (this.bitField0_ & 536870912) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public boolean hasDpidsha1() {
                return (this.bitField0_ & 268435456) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasFlashver() {
                return (this.bitField0_ & 524288) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasGeo() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasGeofetch() {
                return (this.bitField0_ & 262144) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasH() {
                return (this.bitField0_ & 16384) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasHwv() {
                return (this.bitField0_ & 4096) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasIfa() {
                return (this.bitField0_ & 33554432) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasIp() {
                return (this.bitField0_ & 32) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasIpv6() {
                return (this.bitField0_ & 64) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasJs() {
                return (this.bitField0_ & 131072) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasLangb() {
                return (this.bitField0_ & 2097152) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasLanguage() {
                return (this.bitField0_ & 1048576) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasLmt() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public boolean hasMacmd5() {
                return (this.bitField0_ & Integer.MIN_VALUE) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            @Deprecated
            public boolean hasMacsha1() {
                return (this.bitField0_ & 1073741824) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasMake() {
                return (this.bitField0_ & 256) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasMccmnc() {
                return (this.bitField0_ & 8388608) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasModel() {
                return (this.bitField0_ & 512) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasOs() {
                return (this.bitField0_ & 1024) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasOsv() {
                return (this.bitField0_ & 2048) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasPpi() {
                return (this.bitField0_ & 32768) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasPxratio() {
                return (this.bitField0_ & 65536) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasSua() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasUa() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.c
            public boolean hasW() {
                return (this.bitField0_ & 8192) != 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static a newBuilder(Device device) {
                return (a) DEFAULT_INSTANCE.createBuilder(device);
            }

            public static Device parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Device) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Device parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Device parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Device parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Device parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Device parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Device parseFrom(InputStream inputStream) throws IOException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Device parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Device parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Device parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Device) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Imp extends GeneratedMessageLite.ExtendableMessage<Imp, c> implements d {
            public static final int AUDIO_FIELD_NUMBER = 15;
            public static final int BANNER_FIELD_NUMBER = 2;
            public static final int BIDFLOORCUR_FIELD_NUMBER = 9;
            public static final int BIDFLOOR_FIELD_NUMBER = 8;
            public static final int CLICKBROWSER_FIELD_NUMBER = 16;
            private static final Imp DEFAULT_INSTANCE;
            public static final int DISPLAYMANAGERVER_FIELD_NUMBER = 5;
            public static final int DISPLAYMANAGER_FIELD_NUMBER = 4;
            public static final int EXP_FIELD_NUMBER = 14;
            public static final int ID_FIELD_NUMBER = 1;
            public static final int IFRAMEBUSTER_FIELD_NUMBER = 10;
            public static final int INSTL_FIELD_NUMBER = 6;
            public static final int METRIC_FIELD_NUMBER = 17;
            public static final int NATIVE_FIELD_NUMBER = 13;
            private static volatile Parser<Imp> PARSER = null;
            public static final int PMP_FIELD_NUMBER = 11;
            public static final int RWDD_FIELD_NUMBER = 18;
            public static final int SECURE_FIELD_NUMBER = 12;
            public static final int SSAI_FIELD_NUMBER = 19;
            public static final int TAGID_FIELD_NUMBER = 7;
            public static final int VIDEO_FIELD_NUMBER = 3;
            private Audio audio_;
            private Banner banner_;
            private double bidfloor_;
            private int bitField0_;
            private boolean clickbrowser_;
            private int exp_;
            private boolean instl_;
            private Native native_;
            private Pmp pmp_;
            private boolean rwdd_;
            private boolean secure_;
            private int ssai_;
            private Video video_;
            private byte memoizedIsInitialized = 2;
            private String id_ = "";
            private String displaymanager_ = "";
            private String displaymanagerver_ = "";
            private String tagid_ = "";
            private String bidfloorcur_ = "USD";
            private Internal.ProtobufList<String> iframebuster_ = GeneratedMessageLite.emptyProtobufList();
            private Internal.ProtobufList<Metric> metric_ = GeneratedMessageLite.emptyProtobufList();

            public enum APIFramework implements Internal.EnumLite {
                VPAID_1(1),
                VPAID_2(2),
                MRAID_1(3),
                ORMMA(4),
                MRAID_2(5),
                MRAID_3(6),
                OMID_1(7),
                SIMID_1_0(8),
                SIMID_1_1(9);


                /* JADX INFO: renamed from: k, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47274k = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public APIFramework findValueByNumber(int i10) {
                        return APIFramework.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47276a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return APIFramework.forNumber(i10) != null;
                    }
                }

                APIFramework(int i10) {
                    this.value = i10;
                }

                public static APIFramework forNumber(int i10) {
                    switch (i10) {
                        case 1:
                            return VPAID_1;
                        case 2:
                            return VPAID_2;
                        case 3:
                            return MRAID_1;
                        case 4:
                            return ORMMA;
                        case 5:
                            return MRAID_2;
                        case 6:
                            return MRAID_3;
                        case 7:
                            return OMID_1;
                        case 8:
                            return SIMID_1_0;
                        case 9:
                            return SIMID_1_1;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumLiteMap<APIFramework> internalGetValueMap() {
                    return f47274k;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47276a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static APIFramework valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public enum AdPosition implements Internal.EnumLite {
                UNKNOWN(0),
                ABOVE_THE_FOLD(1),
                LOCKED(2),
                BELOW_THE_FOLD(3),
                HEADER(4),
                FOOTER(5),
                SIDEBAR(6),
                AD_POSITION_FULLSCREEN(7);


                /* JADX INFO: renamed from: j, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47285j = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public AdPosition findValueByNumber(int i10) {
                        return AdPosition.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47287a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return AdPosition.forNumber(i10) != null;
                    }
                }

                AdPosition(int i10) {
                    this.value = i10;
                }

                public static AdPosition forNumber(int i10) {
                    switch (i10) {
                        case 0:
                            return UNKNOWN;
                        case 1:
                            return ABOVE_THE_FOLD;
                        case 2:
                            return LOCKED;
                        case 3:
                            return BELOW_THE_FOLD;
                        case 4:
                            return HEADER;
                        case 5:
                            return FOOTER;
                        case 6:
                            return SIDEBAR;
                        case 7:
                            return AD_POSITION_FULLSCREEN;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumLiteMap<AdPosition> internalGetValueMap() {
                    return f47285j;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47287a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static AdPosition valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public static final class Audio extends GeneratedMessageLite.ExtendableMessage<Audio, f> implements a {
                public static final int API_FIELD_NUMBER = 13;
                public static final int BATTR_FIELD_NUMBER = 7;
                public static final int COMPANIONAD_FIELD_NUMBER = 12;
                public static final int COMPANIONTYPE_FIELD_NUMBER = 20;
                private static final Audio DEFAULT_INSTANCE;
                public static final int DELIVERY_FIELD_NUMBER = 11;
                public static final int FEED_FIELD_NUMBER = 22;
                public static final int MAXBITRATE_FIELD_NUMBER = 10;
                public static final int MAXDURATION_FIELD_NUMBER = 3;
                public static final int MAXEXTENDED_FIELD_NUMBER = 8;
                public static final int MAXSEQ_FIELD_NUMBER = 21;
                public static final int MIMES_FIELD_NUMBER = 1;
                public static final int MINBITRATE_FIELD_NUMBER = 9;
                public static final int MINCPMPERSEC_FIELD_NUMBER = 30;
                public static final int MINDURATION_FIELD_NUMBER = 2;
                public static final int NVOL_FIELD_NUMBER = 24;
                private static volatile Parser<Audio> PARSER = null;
                public static final int PODDUR_FIELD_NUMBER = 25;
                public static final int PODID_FIELD_NUMBER = 27;
                public static final int PODSEQ_FIELD_NUMBER = 28;
                public static final int PROTOCOLS_FIELD_NUMBER = 4;
                public static final int RQDDURS_FIELD_NUMBER = 26;
                public static final int SEQUENCE_FIELD_NUMBER = 6;
                public static final int SLOTINPOD_FIELD_NUMBER = 29;
                public static final int STARTDELAY_FIELD_NUMBER = 5;
                public static final int STITCHED_FIELD_NUMBER = 23;
                private int apiMemoizedSerializedSize;
                private int battrMemoizedSerializedSize;
                private int bitField0_;
                private int companiontypeMemoizedSerializedSize;
                private int deliveryMemoizedSerializedSize;
                private int maxbitrate_;
                private int maxduration_;
                private int maxextended_;
                private int maxseq_;
                private int minbitrate_;
                private double mincpmpersec_;
                private int minduration_;
                private int nvol_;
                private int poddur_;
                private int podseq_;
                private int protocolsMemoizedSerializedSize;
                private int slotinpod_;
                private int startdelay_;
                private boolean stitched_;
                private static final Internal.ListAdapter.Converter<Integer, Protocol> protocols_converter_ = new a();
                private static final Internal.ListAdapter.Converter<Integer, CreativeAttribute> battr_converter_ = new b();
                private static final Internal.ListAdapter.Converter<Integer, ContentDeliveryMethod> delivery_converter_ = new c();
                private static final Internal.ListAdapter.Converter<Integer, APIFramework> api_converter_ = new d();
                private static final Internal.ListAdapter.Converter<Integer, CompanionType> companiontype_converter_ = new e();
                private int rqddursMemoizedSerializedSize = -1;
                private byte memoizedIsInitialized = 2;
                private Internal.ProtobufList<String> mimes_ = GeneratedMessageLite.emptyProtobufList();
                private Internal.IntList protocols_ = GeneratedMessageLite.emptyIntList();
                private Internal.IntList rqddurs_ = GeneratedMessageLite.emptyIntList();
                private String podid_ = "";
                private int sequence_ = 1;
                private Internal.IntList battr_ = GeneratedMessageLite.emptyIntList();
                private Internal.IntList delivery_ = GeneratedMessageLite.emptyIntList();
                private Internal.ProtobufList<Banner> companionad_ = GeneratedMessageLite.emptyProtobufList();
                private Internal.IntList api_ = GeneratedMessageLite.emptyIntList();
                private Internal.IntList companiontype_ = GeneratedMessageLite.emptyIntList();
                private int feed_ = 1;

                public enum FeedType implements Internal.EnumLite {
                    MUSIC_SERVICE(1),
                    BROADCAST(2),
                    PODCAST(3);


                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47291e = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public FeedType findValueByNumber(int i10) {
                            return FeedType.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47293a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return FeedType.forNumber(i10) != null;
                        }
                    }

                    FeedType(int i10) {
                        this.value = i10;
                    }

                    public static FeedType forNumber(int i10) {
                        if (i10 == 1) {
                            return MUSIC_SERVICE;
                        }
                        if (i10 == 2) {
                            return BROADCAST;
                        }
                        if (i10 != 3) {
                            return null;
                        }
                        return PODCAST;
                    }

                    public static Internal.EnumLiteMap<FeedType> internalGetValueMap() {
                        return f47291e;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47293a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static FeedType valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public enum VolumeNormalizationMode implements Internal.EnumLite {
                    NONE(0),
                    AVERAGE_VOLUME(1),
                    PEAK_VOLUME(2),
                    LOUDNESS(3),
                    CUSTOM_VOLUME(4);


                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47299g = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public VolumeNormalizationMode findValueByNumber(int i10) {
                            return VolumeNormalizationMode.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47301a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return VolumeNormalizationMode.forNumber(i10) != null;
                        }
                    }

                    VolumeNormalizationMode(int i10) {
                        this.value = i10;
                    }

                    public static VolumeNormalizationMode forNumber(int i10) {
                        if (i10 == 0) {
                            return NONE;
                        }
                        if (i10 == 1) {
                            return AVERAGE_VOLUME;
                        }
                        if (i10 == 2) {
                            return PEAK_VOLUME;
                        }
                        if (i10 == 3) {
                            return LOUDNESS;
                        }
                        if (i10 != 4) {
                            return null;
                        }
                        return CUSTOM_VOLUME;
                    }

                    public static Internal.EnumLiteMap<VolumeNormalizationMode> internalGetValueMap() {
                        return f47299g;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47301a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static VolumeNormalizationMode valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                class a implements Internal.ListAdapter.Converter {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public Protocol convert(Integer num) {
                        Protocol protocolForNumber = Protocol.forNumber(num.intValue());
                        return protocolForNumber == null ? Protocol.VAST_1_0 : protocolForNumber;
                    }
                }

                class b implements Internal.ListAdapter.Converter {
                    b() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public CreativeAttribute convert(Integer num) {
                        CreativeAttribute creativeAttributeForNumber = CreativeAttribute.forNumber(num.intValue());
                        return creativeAttributeForNumber == null ? CreativeAttribute.AUDIO_AUTO_PLAY : creativeAttributeForNumber;
                    }
                }

                class c implements Internal.ListAdapter.Converter {
                    c() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public ContentDeliveryMethod convert(Integer num) {
                        ContentDeliveryMethod contentDeliveryMethodForNumber = ContentDeliveryMethod.forNumber(num.intValue());
                        return contentDeliveryMethodForNumber == null ? ContentDeliveryMethod.STREAMING : contentDeliveryMethodForNumber;
                    }
                }

                class d implements Internal.ListAdapter.Converter {
                    d() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public APIFramework convert(Integer num) {
                        APIFramework aPIFrameworkForNumber = APIFramework.forNumber(num.intValue());
                        return aPIFrameworkForNumber == null ? APIFramework.VPAID_1 : aPIFrameworkForNumber;
                    }
                }

                class e implements Internal.ListAdapter.Converter {
                    e() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public CompanionType convert(Integer num) {
                        CompanionType companionTypeForNumber = CompanionType.forNumber(num.intValue());
                        return companionTypeForNumber == null ? CompanionType.STATIC : companionTypeForNumber;
                    }
                }

                public static final class f extends GeneratedMessageLite.ExtendableBuilder implements a {
                    public f addAllApi(Iterable<? extends APIFramework> iterable) {
                        copyOnWrite();
                        ((Audio) this.instance).r0(iterable);
                        return this;
                    }

                    public f addAllBattr(Iterable<? extends CreativeAttribute> iterable) {
                        copyOnWrite();
                        ((Audio) this.instance).s0(iterable);
                        return this;
                    }

                    public f addAllCompanionad(Iterable<? extends Banner> iterable) {
                        copyOnWrite();
                        ((Audio) this.instance).t0(iterable);
                        return this;
                    }

                    public f addAllCompaniontype(Iterable<? extends CompanionType> iterable) {
                        copyOnWrite();
                        ((Audio) this.instance).u0(iterable);
                        return this;
                    }

                    public f addAllDelivery(Iterable<? extends ContentDeliveryMethod> iterable) {
                        copyOnWrite();
                        ((Audio) this.instance).v0(iterable);
                        return this;
                    }

                    public f addAllMimes(Iterable<String> iterable) {
                        copyOnWrite();
                        ((Audio) this.instance).w0(iterable);
                        return this;
                    }

                    public f addAllProtocols(Iterable<? extends Protocol> iterable) {
                        copyOnWrite();
                        ((Audio) this.instance).x0(iterable);
                        return this;
                    }

                    public f addAllRqddurs(Iterable<? extends Integer> iterable) {
                        copyOnWrite();
                        ((Audio) this.instance).y0(iterable);
                        return this;
                    }

                    public f addApi(APIFramework aPIFramework) {
                        copyOnWrite();
                        ((Audio) this.instance).z0(aPIFramework);
                        return this;
                    }

                    public f addBattr(CreativeAttribute creativeAttribute) {
                        copyOnWrite();
                        ((Audio) this.instance).A0(creativeAttribute);
                        return this;
                    }

                    public f addCompanionad(Banner banner) {
                        copyOnWrite();
                        ((Audio) this.instance).C0(banner);
                        return this;
                    }

                    public f addCompaniontype(CompanionType companionType) {
                        copyOnWrite();
                        ((Audio) this.instance).D0(companionType);
                        return this;
                    }

                    public f addDelivery(ContentDeliveryMethod contentDeliveryMethod) {
                        copyOnWrite();
                        ((Audio) this.instance).E0(contentDeliveryMethod);
                        return this;
                    }

                    public f addMimes(String str) {
                        copyOnWrite();
                        ((Audio) this.instance).F0(str);
                        return this;
                    }

                    public f addMimesBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Audio) this.instance).G0(byteString);
                        return this;
                    }

                    public f addProtocols(Protocol protocol) {
                        copyOnWrite();
                        ((Audio) this.instance).H0(protocol);
                        return this;
                    }

                    public f addRqddurs(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).I0(i10);
                        return this;
                    }

                    public f clearApi() {
                        copyOnWrite();
                        ((Audio) this.instance).J0();
                        return this;
                    }

                    public f clearBattr() {
                        copyOnWrite();
                        ((Audio) this.instance).K0();
                        return this;
                    }

                    public f clearCompanionad() {
                        copyOnWrite();
                        ((Audio) this.instance).L0();
                        return this;
                    }

                    public f clearCompaniontype() {
                        copyOnWrite();
                        ((Audio) this.instance).M0();
                        return this;
                    }

                    public f clearDelivery() {
                        copyOnWrite();
                        ((Audio) this.instance).N0();
                        return this;
                    }

                    public f clearFeed() {
                        copyOnWrite();
                        ((Audio) this.instance).O0();
                        return this;
                    }

                    public f clearMaxbitrate() {
                        copyOnWrite();
                        ((Audio) this.instance).P0();
                        return this;
                    }

                    public f clearMaxduration() {
                        copyOnWrite();
                        ((Audio) this.instance).Q0();
                        return this;
                    }

                    public f clearMaxextended() {
                        copyOnWrite();
                        ((Audio) this.instance).R0();
                        return this;
                    }

                    public f clearMaxseq() {
                        copyOnWrite();
                        ((Audio) this.instance).S0();
                        return this;
                    }

                    public f clearMimes() {
                        copyOnWrite();
                        ((Audio) this.instance).T0();
                        return this;
                    }

                    public f clearMinbitrate() {
                        copyOnWrite();
                        ((Audio) this.instance).U0();
                        return this;
                    }

                    public f clearMincpmpersec() {
                        copyOnWrite();
                        ((Audio) this.instance).V0();
                        return this;
                    }

                    public f clearMinduration() {
                        copyOnWrite();
                        ((Audio) this.instance).W0();
                        return this;
                    }

                    public f clearNvol() {
                        copyOnWrite();
                        ((Audio) this.instance).X0();
                        return this;
                    }

                    public f clearPoddur() {
                        copyOnWrite();
                        ((Audio) this.instance).Y0();
                        return this;
                    }

                    public f clearPodid() {
                        copyOnWrite();
                        ((Audio) this.instance).Z0();
                        return this;
                    }

                    public f clearPodseq() {
                        copyOnWrite();
                        ((Audio) this.instance).a1();
                        return this;
                    }

                    public f clearProtocols() {
                        copyOnWrite();
                        ((Audio) this.instance).b1();
                        return this;
                    }

                    public f clearRqddurs() {
                        copyOnWrite();
                        ((Audio) this.instance).c1();
                        return this;
                    }

                    @Deprecated
                    public f clearSequence() {
                        copyOnWrite();
                        ((Audio) this.instance).d1();
                        return this;
                    }

                    public f clearSlotinpod() {
                        copyOnWrite();
                        ((Audio) this.instance).e1();
                        return this;
                    }

                    public f clearStartdelay() {
                        copyOnWrite();
                        ((Audio) this.instance).f1();
                        return this;
                    }

                    public f clearStitched() {
                        copyOnWrite();
                        ((Audio) this.instance).g1();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public APIFramework getApi(int i10) {
                        return ((Audio) this.instance).getApi(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getApiCount() {
                        return ((Audio) this.instance).getApiCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public List<APIFramework> getApiList() {
                        return ((Audio) this.instance).getApiList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public CreativeAttribute getBattr(int i10) {
                        return ((Audio) this.instance).getBattr(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getBattrCount() {
                        return ((Audio) this.instance).getBattrCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public List<CreativeAttribute> getBattrList() {
                        return ((Audio) this.instance).getBattrList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public Banner getCompanionad(int i10) {
                        return ((Audio) this.instance).getCompanionad(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getCompanionadCount() {
                        return ((Audio) this.instance).getCompanionadCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public List<Banner> getCompanionadList() {
                        return Collections.unmodifiableList(((Audio) this.instance).getCompanionadList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public CompanionType getCompaniontype(int i10) {
                        return ((Audio) this.instance).getCompaniontype(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getCompaniontypeCount() {
                        return ((Audio) this.instance).getCompaniontypeCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public List<CompanionType> getCompaniontypeList() {
                        return ((Audio) this.instance).getCompaniontypeList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public ContentDeliveryMethod getDelivery(int i10) {
                        return ((Audio) this.instance).getDelivery(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getDeliveryCount() {
                        return ((Audio) this.instance).getDeliveryCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public List<ContentDeliveryMethod> getDeliveryList() {
                        return ((Audio) this.instance).getDeliveryList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public FeedType getFeed() {
                        return ((Audio) this.instance).getFeed();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getMaxbitrate() {
                        return ((Audio) this.instance).getMaxbitrate();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getMaxduration() {
                        return ((Audio) this.instance).getMaxduration();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getMaxextended() {
                        return ((Audio) this.instance).getMaxextended();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getMaxseq() {
                        return ((Audio) this.instance).getMaxseq();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public String getMimes(int i10) {
                        return ((Audio) this.instance).getMimes(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public ByteString getMimesBytes(int i10) {
                        return ((Audio) this.instance).getMimesBytes(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getMimesCount() {
                        return ((Audio) this.instance).getMimesCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public List<String> getMimesList() {
                        return Collections.unmodifiableList(((Audio) this.instance).getMimesList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getMinbitrate() {
                        return ((Audio) this.instance).getMinbitrate();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public double getMincpmpersec() {
                        return ((Audio) this.instance).getMincpmpersec();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getMinduration() {
                        return ((Audio) this.instance).getMinduration();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public VolumeNormalizationMode getNvol() {
                        return ((Audio) this.instance).getNvol();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getPoddur() {
                        return ((Audio) this.instance).getPoddur();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public String getPodid() {
                        return ((Audio) this.instance).getPodid();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public ByteString getPodidBytes() {
                        return ((Audio) this.instance).getPodidBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public PodSequence getPodseq() {
                        return ((Audio) this.instance).getPodseq();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public Protocol getProtocols(int i10) {
                        return ((Audio) this.instance).getProtocols(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getProtocolsCount() {
                        return ((Audio) this.instance).getProtocolsCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public List<Protocol> getProtocolsList() {
                        return ((Audio) this.instance).getProtocolsList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getRqddurs(int i10) {
                        return ((Audio) this.instance).getRqddurs(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getRqddursCount() {
                        return ((Audio) this.instance).getRqddursCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public List<Integer> getRqddursList() {
                        return Collections.unmodifiableList(((Audio) this.instance).getRqddursList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    @Deprecated
                    public int getSequence() {
                        return ((Audio) this.instance).getSequence();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public SlotPositionInPod getSlotinpod() {
                        return ((Audio) this.instance).getSlotinpod();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public int getStartdelay() {
                        return ((Audio) this.instance).getStartdelay();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean getStitched() {
                        return ((Audio) this.instance).getStitched();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasFeed() {
                        return ((Audio) this.instance).hasFeed();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasMaxbitrate() {
                        return ((Audio) this.instance).hasMaxbitrate();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasMaxduration() {
                        return ((Audio) this.instance).hasMaxduration();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasMaxextended() {
                        return ((Audio) this.instance).hasMaxextended();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasMaxseq() {
                        return ((Audio) this.instance).hasMaxseq();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasMinbitrate() {
                        return ((Audio) this.instance).hasMinbitrate();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasMincpmpersec() {
                        return ((Audio) this.instance).hasMincpmpersec();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasMinduration() {
                        return ((Audio) this.instance).hasMinduration();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasNvol() {
                        return ((Audio) this.instance).hasNvol();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasPoddur() {
                        return ((Audio) this.instance).hasPoddur();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasPodid() {
                        return ((Audio) this.instance).hasPodid();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasPodseq() {
                        return ((Audio) this.instance).hasPodseq();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    @Deprecated
                    public boolean hasSequence() {
                        return ((Audio) this.instance).hasSequence();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasSlotinpod() {
                        return ((Audio) this.instance).hasSlotinpod();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasStartdelay() {
                        return ((Audio) this.instance).hasStartdelay();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                    public boolean hasStitched() {
                        return ((Audio) this.instance).hasStitched();
                    }

                    public f removeCompanionad(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).p1(i10);
                        return this;
                    }

                    public f setApi(int i10, APIFramework aPIFramework) {
                        copyOnWrite();
                        ((Audio) this.instance).q1(i10, aPIFramework);
                        return this;
                    }

                    public f setBattr(int i10, CreativeAttribute creativeAttribute) {
                        copyOnWrite();
                        ((Audio) this.instance).r1(i10, creativeAttribute);
                        return this;
                    }

                    public f setCompanionad(int i10, Banner banner) {
                        copyOnWrite();
                        ((Audio) this.instance).s1(i10, banner);
                        return this;
                    }

                    public f setCompaniontype(int i10, CompanionType companionType) {
                        copyOnWrite();
                        ((Audio) this.instance).t1(i10, companionType);
                        return this;
                    }

                    public f setDelivery(int i10, ContentDeliveryMethod contentDeliveryMethod) {
                        copyOnWrite();
                        ((Audio) this.instance).u1(i10, contentDeliveryMethod);
                        return this;
                    }

                    public f setFeed(FeedType feedType) {
                        copyOnWrite();
                        ((Audio) this.instance).v1(feedType);
                        return this;
                    }

                    public f setMaxbitrate(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).w1(i10);
                        return this;
                    }

                    public f setMaxduration(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).x1(i10);
                        return this;
                    }

                    public f setMaxextended(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).y1(i10);
                        return this;
                    }

                    public f setMaxseq(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).z1(i10);
                        return this;
                    }

                    public f setMimes(int i10, String str) {
                        copyOnWrite();
                        ((Audio) this.instance).A1(i10, str);
                        return this;
                    }

                    public f setMinbitrate(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).B1(i10);
                        return this;
                    }

                    public f setMincpmpersec(double d10) {
                        copyOnWrite();
                        ((Audio) this.instance).C1(d10);
                        return this;
                    }

                    public f setMinduration(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).D1(i10);
                        return this;
                    }

                    public f setNvol(VolumeNormalizationMode volumeNormalizationMode) {
                        copyOnWrite();
                        ((Audio) this.instance).E1(volumeNormalizationMode);
                        return this;
                    }

                    public f setPoddur(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).F1(i10);
                        return this;
                    }

                    public f setPodid(String str) {
                        copyOnWrite();
                        ((Audio) this.instance).G1(str);
                        return this;
                    }

                    public f setPodidBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Audio) this.instance).H1(byteString);
                        return this;
                    }

                    public f setPodseq(PodSequence podSequence) {
                        copyOnWrite();
                        ((Audio) this.instance).I1(podSequence);
                        return this;
                    }

                    public f setProtocols(int i10, Protocol protocol) {
                        copyOnWrite();
                        ((Audio) this.instance).J1(i10, protocol);
                        return this;
                    }

                    public f setRqddurs(int i10, int i11) {
                        copyOnWrite();
                        ((Audio) this.instance).K1(i10, i11);
                        return this;
                    }

                    @Deprecated
                    public f setSequence(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).L1(i10);
                        return this;
                    }

                    public f setSlotinpod(SlotPositionInPod slotPositionInPod) {
                        copyOnWrite();
                        ((Audio) this.instance).M1(slotPositionInPod);
                        return this;
                    }

                    public f setStartdelay(int i10) {
                        copyOnWrite();
                        ((Audio) this.instance).N1(i10);
                        return this;
                    }

                    public f setStitched(boolean z10) {
                        copyOnWrite();
                        ((Audio) this.instance).O1(z10);
                        return this;
                    }

                    private f() {
                        super(Audio.DEFAULT_INSTANCE);
                    }

                    public f addCompanionad(int i10, Banner banner) {
                        copyOnWrite();
                        ((Audio) this.instance).B0(i10, banner);
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public f setCompanionad(int i10, Banner.e eVar) {
                        copyOnWrite();
                        ((Audio) this.instance).s1(i10, (Banner) eVar.build());
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public f addCompanionad(Banner.e eVar) {
                        copyOnWrite();
                        ((Audio) this.instance).C0((Banner) eVar.build());
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public f addCompanionad(int i10, Banner.e eVar) {
                        copyOnWrite();
                        ((Audio) this.instance).B0(i10, (Banner) eVar.build());
                        return this;
                    }
                }

                static {
                    Audio audio = new Audio();
                    DEFAULT_INSTANCE = audio;
                    GeneratedMessageLite.registerDefaultInstance(Audio.class, audio);
                }

                private Audio() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void A0(CreativeAttribute creativeAttribute) {
                    creativeAttribute.getClass();
                    i1();
                    this.battr_.addInt(creativeAttribute.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void A1(int i10, String str) {
                    str.getClass();
                    m1();
                    this.mimes_.set(i10, str);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void B0(int i10, Banner banner) {
                    banner.getClass();
                    j1();
                    this.companionad_.add(i10, banner);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void B1(int i10) {
                    this.bitField0_ |= 1024;
                    this.minbitrate_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void C0(Banner banner) {
                    banner.getClass();
                    j1();
                    this.companionad_.add(banner);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void C1(double d10) {
                    this.bitField0_ |= 256;
                    this.mincpmpersec_ = d10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void D0(CompanionType companionType) {
                    companionType.getClass();
                    k1();
                    this.companiontype_.addInt(companionType.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void D1(int i10) {
                    this.bitField0_ |= 1;
                    this.minduration_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void E0(ContentDeliveryMethod contentDeliveryMethod) {
                    contentDeliveryMethod.getClass();
                    l1();
                    this.delivery_.addInt(contentDeliveryMethod.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void E1(VolumeNormalizationMode volumeNormalizationMode) {
                    this.nvol_ = volumeNormalizationMode.getNumber();
                    this.bitField0_ |= 32768;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void F0(String str) {
                    str.getClass();
                    m1();
                    this.mimes_.add(str);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void F1(int i10) {
                    this.bitField0_ |= 4;
                    this.poddur_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void G0(ByteString byteString) {
                    m1();
                    this.mimes_.add(byteString.toStringUtf8());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void G1(String str) {
                    str.getClass();
                    this.bitField0_ |= 16;
                    this.podid_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void H0(Protocol protocol) {
                    protocol.getClass();
                    n1();
                    this.protocols_.addInt(protocol.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void H1(ByteString byteString) {
                    this.podid_ = byteString.toStringUtf8();
                    this.bitField0_ |= 16;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void I0(int i10) {
                    o1();
                    this.rqddurs_.addInt(i10);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void I1(PodSequence podSequence) {
                    this.podseq_ = podSequence.getNumber();
                    this.bitField0_ |= 32;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void J0() {
                    this.api_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void J1(int i10, Protocol protocol) {
                    protocol.getClass();
                    n1();
                    this.protocols_.setInt(i10, protocol.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void K0() {
                    this.battr_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void K1(int i10, int i11) {
                    o1();
                    this.rqddurs_.setInt(i10, i11);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void L0() {
                    this.companionad_ = GeneratedMessageLite.emptyProtobufList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void L1(int i10) {
                    this.bitField0_ |= 64;
                    this.sequence_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void M0() {
                    this.companiontype_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void M1(SlotPositionInPod slotPositionInPod) {
                    this.slotinpod_ = slotPositionInPod.getNumber();
                    this.bitField0_ |= 128;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void N0() {
                    this.delivery_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void N1(int i10) {
                    this.bitField0_ |= 8;
                    this.startdelay_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void O0() {
                    this.bitField0_ &= -8193;
                    this.feed_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void O1(boolean z10) {
                    this.bitField0_ |= 16384;
                    this.stitched_ = z10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void P0() {
                    this.bitField0_ &= -2049;
                    this.maxbitrate_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Q0() {
                    this.bitField0_ &= -3;
                    this.maxduration_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void R0() {
                    this.bitField0_ &= -513;
                    this.maxextended_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void S0() {
                    this.bitField0_ &= -4097;
                    this.maxseq_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void T0() {
                    this.mimes_ = GeneratedMessageLite.emptyProtobufList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void U0() {
                    this.bitField0_ &= -1025;
                    this.minbitrate_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void V0() {
                    this.bitField0_ &= -257;
                    this.mincpmpersec_ = 0.0d;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void W0() {
                    this.bitField0_ &= -2;
                    this.minduration_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void X0() {
                    this.bitField0_ &= -32769;
                    this.nvol_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Y0() {
                    this.bitField0_ &= -5;
                    this.poddur_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Z0() {
                    this.bitField0_ &= -17;
                    this.podid_ = getDefaultInstance().getPodid();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void a1() {
                    this.bitField0_ &= -33;
                    this.podseq_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void b1() {
                    this.protocols_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void c1() {
                    this.rqddurs_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void d1() {
                    this.bitField0_ &= -65;
                    this.sequence_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void e1() {
                    this.bitField0_ &= -129;
                    this.slotinpod_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void f1() {
                    this.bitField0_ &= -9;
                    this.startdelay_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void g1() {
                    this.bitField0_ &= -16385;
                    this.stitched_ = false;
                }

                public static Audio getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                private void h1() {
                    Internal.IntList intList = this.api_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.api_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void i1() {
                    Internal.IntList intList = this.battr_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.battr_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void j1() {
                    Internal.ProtobufList<Banner> protobufList = this.companionad_;
                    if (protobufList.isModifiable()) {
                        return;
                    }
                    this.companionad_ = GeneratedMessageLite.mutableCopy(protobufList);
                }

                private void k1() {
                    Internal.IntList intList = this.companiontype_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.companiontype_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void l1() {
                    Internal.IntList intList = this.delivery_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.delivery_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void m1() {
                    Internal.ProtobufList<String> protobufList = this.mimes_;
                    if (protobufList.isModifiable()) {
                        return;
                    }
                    this.mimes_ = GeneratedMessageLite.mutableCopy(protobufList);
                }

                private void n1() {
                    Internal.IntList intList = this.protocols_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.protocols_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static f newBuilder() {
                    return (f) DEFAULT_INSTANCE.createBuilder();
                }

                private void o1() {
                    Internal.IntList intList = this.rqddurs_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.rqddurs_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void p1(int i10) {
                    j1();
                    this.companionad_.remove(i10);
                }

                public static Audio parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Audio) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Audio parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Audio> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void q1(int i10, APIFramework aPIFramework) {
                    aPIFramework.getClass();
                    h1();
                    this.api_.setInt(i10, aPIFramework.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void r0(Iterable iterable) {
                    h1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.api_.addInt(((APIFramework) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void r1(int i10, CreativeAttribute creativeAttribute) {
                    creativeAttribute.getClass();
                    i1();
                    this.battr_.setInt(i10, creativeAttribute.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void s0(Iterable iterable) {
                    i1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.battr_.addInt(((CreativeAttribute) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void s1(int i10, Banner banner) {
                    banner.getClass();
                    j1();
                    this.companionad_.set(i10, banner);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void t0(Iterable iterable) {
                    j1();
                    AbstractMessageLite.addAll(iterable, (List) this.companionad_);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void t1(int i10, CompanionType companionType) {
                    companionType.getClass();
                    k1();
                    this.companiontype_.setInt(i10, companionType.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void u0(Iterable iterable) {
                    k1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.companiontype_.addInt(((CompanionType) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void u1(int i10, ContentDeliveryMethod contentDeliveryMethod) {
                    contentDeliveryMethod.getClass();
                    l1();
                    this.delivery_.setInt(i10, contentDeliveryMethod.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void v0(Iterable iterable) {
                    l1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.delivery_.addInt(((ContentDeliveryMethod) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void v1(FeedType feedType) {
                    this.feed_ = feedType.getNumber();
                    this.bitField0_ |= 8192;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void w0(Iterable iterable) {
                    m1();
                    AbstractMessageLite.addAll(iterable, (List) this.mimes_);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void w1(int i10) {
                    this.bitField0_ |= 2048;
                    this.maxbitrate_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void x0(Iterable iterable) {
                    n1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.protocols_.addInt(((Protocol) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void x1(int i10) {
                    this.bitField0_ |= 2;
                    this.maxduration_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void y0(Iterable iterable) {
                    o1();
                    AbstractMessageLite.addAll(iterable, (List) this.rqddurs_);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void y1(int i10) {
                    this.bitField0_ |= 512;
                    this.maxextended_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void z0(APIFramework aPIFramework) {
                    aPIFramework.getClass();
                    h1();
                    this.api_.addInt(aPIFramework.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void z1(int i10) {
                    this.bitField0_ |= 4096;
                    this.maxseq_ = i10;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Audio();
                        case 2:
                            return new f();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0018\u0000\u0001\u0001\u001e\u0018\u0000\b\u0001\u0001\u001a\u0002င\u0000\u0003င\u0001\u0004,\u0005င\u0003\u0006င\u0006\u0007,\bင\t\tင\n\nင\u000b\u000b,\fЛ\r,\u0014,\u0015င\f\u0016ဌ\r\u0017ဇ\u000e\u0018ဌ\u000f\u0019င\u0002\u001a'\u001bဈ\u0004\u001cဌ\u0005\u001dဌ\u0007\u001eက\b", new Object[]{"bitField0_", "mimes_", "minduration_", "maxduration_", "protocols_", Protocol.internalGetVerifier(), "startdelay_", "sequence_", "battr_", CreativeAttribute.internalGetVerifier(), "maxextended_", "minbitrate_", "maxbitrate_", "delivery_", ContentDeliveryMethod.internalGetVerifier(), "companionad_", Banner.class, "api_", APIFramework.internalGetVerifier(), "companiontype_", CompanionType.internalGetVerifier(), "maxseq_", "feed_", FeedType.internalGetVerifier(), "stitched_", "nvol_", VolumeNormalizationMode.internalGetVerifier(), "poddur_", "rqddurs_", "podid_", "podseq_", PodSequence.internalGetVerifier(), "slotinpod_", SlotPositionInPod.internalGetVerifier(), "mincpmpersec_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Audio> defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                synchronized (Audio.class) {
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
                            return Byte.valueOf(this.memoizedIsInitialized);
                        case 7:
                            this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public APIFramework getApi(int i10) {
                    APIFramework aPIFrameworkForNumber = APIFramework.forNumber(this.api_.getInt(i10));
                    return aPIFrameworkForNumber == null ? APIFramework.VPAID_1 : aPIFrameworkForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getApiCount() {
                    return this.api_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public List<APIFramework> getApiList() {
                    return new Internal.ListAdapter(this.api_, api_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public CreativeAttribute getBattr(int i10) {
                    CreativeAttribute creativeAttributeForNumber = CreativeAttribute.forNumber(this.battr_.getInt(i10));
                    return creativeAttributeForNumber == null ? CreativeAttribute.AUDIO_AUTO_PLAY : creativeAttributeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getBattrCount() {
                    return this.battr_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public List<CreativeAttribute> getBattrList() {
                    return new Internal.ListAdapter(this.battr_, battr_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public Banner getCompanionad(int i10) {
                    return this.companionad_.get(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getCompanionadCount() {
                    return this.companionad_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public List<Banner> getCompanionadList() {
                    return this.companionad_;
                }

                public b getCompanionadOrBuilder(int i10) {
                    return this.companionad_.get(i10);
                }

                public List<? extends b> getCompanionadOrBuilderList() {
                    return this.companionad_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public CompanionType getCompaniontype(int i10) {
                    CompanionType companionTypeForNumber = CompanionType.forNumber(this.companiontype_.getInt(i10));
                    return companionTypeForNumber == null ? CompanionType.STATIC : companionTypeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getCompaniontypeCount() {
                    return this.companiontype_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public List<CompanionType> getCompaniontypeList() {
                    return new Internal.ListAdapter(this.companiontype_, companiontype_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public ContentDeliveryMethod getDelivery(int i10) {
                    ContentDeliveryMethod contentDeliveryMethodForNumber = ContentDeliveryMethod.forNumber(this.delivery_.getInt(i10));
                    return contentDeliveryMethodForNumber == null ? ContentDeliveryMethod.STREAMING : contentDeliveryMethodForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getDeliveryCount() {
                    return this.delivery_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public List<ContentDeliveryMethod> getDeliveryList() {
                    return new Internal.ListAdapter(this.delivery_, delivery_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public FeedType getFeed() {
                    FeedType feedTypeForNumber = FeedType.forNumber(this.feed_);
                    return feedTypeForNumber == null ? FeedType.MUSIC_SERVICE : feedTypeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getMaxbitrate() {
                    return this.maxbitrate_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getMaxduration() {
                    return this.maxduration_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getMaxextended() {
                    return this.maxextended_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getMaxseq() {
                    return this.maxseq_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public String getMimes(int i10) {
                    return this.mimes_.get(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public ByteString getMimesBytes(int i10) {
                    return ByteString.copyFromUtf8(this.mimes_.get(i10));
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getMimesCount() {
                    return this.mimes_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public List<String> getMimesList() {
                    return this.mimes_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getMinbitrate() {
                    return this.minbitrate_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public double getMincpmpersec() {
                    return this.mincpmpersec_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getMinduration() {
                    return this.minduration_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public VolumeNormalizationMode getNvol() {
                    VolumeNormalizationMode volumeNormalizationModeForNumber = VolumeNormalizationMode.forNumber(this.nvol_);
                    return volumeNormalizationModeForNumber == null ? VolumeNormalizationMode.NONE : volumeNormalizationModeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getPoddur() {
                    return this.poddur_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public String getPodid() {
                    return this.podid_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public ByteString getPodidBytes() {
                    return ByteString.copyFromUtf8(this.podid_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public PodSequence getPodseq() {
                    PodSequence podSequenceForNumber = PodSequence.forNumber(this.podseq_);
                    return podSequenceForNumber == null ? PodSequence.POD_SEQUENCE_ANY : podSequenceForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public Protocol getProtocols(int i10) {
                    Protocol protocolForNumber = Protocol.forNumber(this.protocols_.getInt(i10));
                    return protocolForNumber == null ? Protocol.VAST_1_0 : protocolForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getProtocolsCount() {
                    return this.protocols_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public List<Protocol> getProtocolsList() {
                    return new Internal.ListAdapter(this.protocols_, protocols_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getRqddurs(int i10) {
                    return this.rqddurs_.getInt(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getRqddursCount() {
                    return this.rqddurs_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public List<Integer> getRqddursList() {
                    return this.rqddurs_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                @Deprecated
                public int getSequence() {
                    return this.sequence_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public SlotPositionInPod getSlotinpod() {
                    SlotPositionInPod slotPositionInPodForNumber = SlotPositionInPod.forNumber(this.slotinpod_);
                    return slotPositionInPodForNumber == null ? SlotPositionInPod.SLOT_POSITION_POD_ANY : slotPositionInPodForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public int getStartdelay() {
                    return this.startdelay_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean getStitched() {
                    return this.stitched_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasFeed() {
                    return (this.bitField0_ & 8192) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasMaxbitrate() {
                    return (this.bitField0_ & 2048) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasMaxduration() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasMaxextended() {
                    return (this.bitField0_ & 512) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasMaxseq() {
                    return (this.bitField0_ & 4096) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasMinbitrate() {
                    return (this.bitField0_ & 1024) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasMincpmpersec() {
                    return (this.bitField0_ & 256) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasMinduration() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasNvol() {
                    return (this.bitField0_ & 32768) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasPoddur() {
                    return (this.bitField0_ & 4) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasPodid() {
                    return (this.bitField0_ & 16) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasPodseq() {
                    return (this.bitField0_ & 32) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                @Deprecated
                public boolean hasSequence() {
                    return (this.bitField0_ & 64) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasSlotinpod() {
                    return (this.bitField0_ & 128) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasStartdelay() {
                    return (this.bitField0_ & 8) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.a
                public boolean hasStitched() {
                    return (this.bitField0_ & 16384) != 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static f newBuilder(Audio audio) {
                    return (f) DEFAULT_INSTANCE.createBuilder(audio);
                }

                public static Audio parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Audio) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Audio parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Audio parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Audio parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Audio parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Audio parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Audio parseFrom(InputStream inputStream) throws IOException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Audio parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Audio parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Audio parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Audio) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class Banner extends GeneratedMessageLite.ExtendableMessage<Banner, e> implements b {
                public static final int API_FIELD_NUMBER = 10;
                public static final int BATTR_FIELD_NUMBER = 6;
                public static final int BTYPE_FIELD_NUMBER = 5;
                private static final Banner DEFAULT_INSTANCE;
                public static final int EXPDIR_FIELD_NUMBER = 9;
                public static final int FORMAT_FIELD_NUMBER = 15;
                public static final int HMAX_FIELD_NUMBER = 12;
                public static final int HMIN_FIELD_NUMBER = 14;
                public static final int H_FIELD_NUMBER = 2;
                public static final int ID_FIELD_NUMBER = 3;
                public static final int MIMES_FIELD_NUMBER = 7;
                private static volatile Parser<Banner> PARSER = null;
                public static final int POS_FIELD_NUMBER = 4;
                public static final int TOPFRAME_FIELD_NUMBER = 8;
                public static final int VCM_FIELD_NUMBER = 16;
                public static final int WMAX_FIELD_NUMBER = 11;
                public static final int WMIN_FIELD_NUMBER = 13;
                public static final int W_FIELD_NUMBER = 1;
                private int apiMemoizedSerializedSize;
                private int battrMemoizedSerializedSize;
                private int bitField0_;
                private int btypeMemoizedSerializedSize;
                private int expdirMemoizedSerializedSize;
                private int h_;
                private int hmax_;
                private int hmin_;
                private int pos_;
                private boolean topframe_;
                private boolean vcm_;
                private int w_;
                private int wmax_;
                private int wmin_;
                private static final Internal.ListAdapter.Converter<Integer, BannerAdType> btype_converter_ = new a();
                private static final Internal.ListAdapter.Converter<Integer, CreativeAttribute> battr_converter_ = new b();
                private static final Internal.ListAdapter.Converter<Integer, ExpandableDirection> expdir_converter_ = new c();
                private static final Internal.ListAdapter.Converter<Integer, APIFramework> api_converter_ = new d();
                private byte memoizedIsInitialized = 2;
                private Internal.ProtobufList<Format> format_ = GeneratedMessageLite.emptyProtobufList();
                private String id_ = "";
                private Internal.IntList btype_ = GeneratedMessageLite.emptyIntList();
                private Internal.IntList battr_ = GeneratedMessageLite.emptyIntList();
                private Internal.ProtobufList<String> mimes_ = GeneratedMessageLite.emptyProtobufList();
                private Internal.IntList expdir_ = GeneratedMessageLite.emptyIntList();
                private Internal.IntList api_ = GeneratedMessageLite.emptyIntList();

                public enum BannerAdType implements Internal.EnumLite {
                    XHTML_TEXT_AD(1),
                    XHTML_BANNER_AD(2),
                    JAVASCRIPT_AD(3),
                    IFRAME(4);


                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47306f = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public BannerAdType findValueByNumber(int i10) {
                            return BannerAdType.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47308a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return BannerAdType.forNumber(i10) != null;
                        }
                    }

                    BannerAdType(int i10) {
                        this.value = i10;
                    }

                    public static BannerAdType forNumber(int i10) {
                        if (i10 == 1) {
                            return XHTML_TEXT_AD;
                        }
                        if (i10 == 2) {
                            return XHTML_BANNER_AD;
                        }
                        if (i10 == 3) {
                            return JAVASCRIPT_AD;
                        }
                        if (i10 != 4) {
                            return null;
                        }
                        return IFRAME;
                    }

                    public static Internal.EnumLiteMap<BannerAdType> internalGetValueMap() {
                        return f47306f;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47308a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static BannerAdType valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public enum ExpandableDirection implements Internal.EnumLite {
                    LEFT(1),
                    RIGHT(2),
                    UP(3),
                    DOWN(4),
                    EXPANDABLE_FULLSCREEN(5),
                    RESIZE_MINIMIZE(6);


                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47315h = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public ExpandableDirection findValueByNumber(int i10) {
                            return ExpandableDirection.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47317a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return ExpandableDirection.forNumber(i10) != null;
                        }
                    }

                    ExpandableDirection(int i10) {
                        this.value = i10;
                    }

                    public static ExpandableDirection forNumber(int i10) {
                        switch (i10) {
                            case 1:
                                return LEFT;
                            case 2:
                                return RIGHT;
                            case 3:
                                return UP;
                            case 4:
                                return DOWN;
                            case 5:
                                return EXPANDABLE_FULLSCREEN;
                            case 6:
                                return RESIZE_MINIMIZE;
                            default:
                                return null;
                        }
                    }

                    public static Internal.EnumLiteMap<ExpandableDirection> internalGetValueMap() {
                        return f47315h;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47317a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static ExpandableDirection valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public static final class Format extends GeneratedMessageLite.ExtendableMessage<Format, a> implements f {
                    private static final Format DEFAULT_INSTANCE;
                    public static final int HRATIO_FIELD_NUMBER = 4;
                    public static final int H_FIELD_NUMBER = 2;
                    private static volatile Parser<Format> PARSER = null;
                    public static final int WMIN_FIELD_NUMBER = 5;
                    public static final int WRATIO_FIELD_NUMBER = 3;
                    public static final int W_FIELD_NUMBER = 1;
                    private int bitField0_;
                    private int h_;
                    private int hratio_;
                    private byte memoizedIsInitialized = 2;
                    private int w_;
                    private int wmin_;
                    private int wratio_;

                    public static final class a extends GeneratedMessageLite.ExtendableBuilder implements f {
                        public a clearH() {
                            copyOnWrite();
                            ((Format) this.instance).l();
                            return this;
                        }

                        public a clearHratio() {
                            copyOnWrite();
                            ((Format) this.instance).m();
                            return this;
                        }

                        public a clearW() {
                            copyOnWrite();
                            ((Format) this.instance).n();
                            return this;
                        }

                        public a clearWmin() {
                            copyOnWrite();
                            ((Format) this.instance).o();
                            return this;
                        }

                        public a clearWratio() {
                            copyOnWrite();
                            ((Format) this.instance).p();
                            return this;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public int getH() {
                            return ((Format) this.instance).getH();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public int getHratio() {
                            return ((Format) this.instance).getHratio();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public int getW() {
                            return ((Format) this.instance).getW();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public int getWmin() {
                            return ((Format) this.instance).getWmin();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public int getWratio() {
                            return ((Format) this.instance).getWratio();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public boolean hasH() {
                            return ((Format) this.instance).hasH();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public boolean hasHratio() {
                            return ((Format) this.instance).hasHratio();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public boolean hasW() {
                            return ((Format) this.instance).hasW();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public boolean hasWmin() {
                            return ((Format) this.instance).hasWmin();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                        public boolean hasWratio() {
                            return ((Format) this.instance).hasWratio();
                        }

                        public a setH(int i10) {
                            copyOnWrite();
                            ((Format) this.instance).q(i10);
                            return this;
                        }

                        public a setHratio(int i10) {
                            copyOnWrite();
                            ((Format) this.instance).r(i10);
                            return this;
                        }

                        public a setW(int i10) {
                            copyOnWrite();
                            ((Format) this.instance).s(i10);
                            return this;
                        }

                        public a setWmin(int i10) {
                            copyOnWrite();
                            ((Format) this.instance).t(i10);
                            return this;
                        }

                        public a setWratio(int i10) {
                            copyOnWrite();
                            ((Format) this.instance).u(i10);
                            return this;
                        }

                        private a() {
                            super(Format.DEFAULT_INSTANCE);
                        }
                    }

                    static {
                        Format format = new Format();
                        DEFAULT_INSTANCE = format;
                        GeneratedMessageLite.registerDefaultInstance(Format.class, format);
                    }

                    private Format() {
                    }

                    public static Format getDefaultInstance() {
                        return DEFAULT_INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void l() {
                        this.bitField0_ &= -3;
                        this.h_ = 0;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void m() {
                        this.bitField0_ &= -9;
                        this.hratio_ = 0;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void n() {
                        this.bitField0_ &= -2;
                        this.w_ = 0;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static a newBuilder() {
                        return (a) DEFAULT_INSTANCE.createBuilder();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void o() {
                        this.bitField0_ &= -17;
                        this.wmin_ = 0;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void p() {
                        this.bitField0_ &= -5;
                        this.wratio_ = 0;
                    }

                    public static Format parseDelimitedFrom(InputStream inputStream) throws IOException {
                        return (Format) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                    }

                    public static Format parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                    }

                    public static Parser<Format> parser() {
                        return DEFAULT_INSTANCE.getParserForType();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void q(int i10) {
                        this.bitField0_ |= 2;
                        this.h_ = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void r(int i10) {
                        this.bitField0_ |= 8;
                        this.hratio_ = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void s(int i10) {
                        this.bitField0_ |= 1;
                        this.w_ = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void t(int i10) {
                        this.bitField0_ |= 16;
                        this.wmin_ = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void u(int i10) {
                        this.bitField0_ |= 4;
                        this.wratio_ = i10;
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                        switch (a.f47515a[methodToInvoke.ordinal()]) {
                            case 1:
                                return new Format();
                            case 2:
                                return new a();
                            case 3:
                                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"bitField0_", "w_", "h_", "wratio_", "hratio_", "wmin_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<Format> defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    synchronized (Format.class) {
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
                                return Byte.valueOf(this.memoizedIsInitialized);
                            case 7:
                                this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                                return null;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public int getH() {
                        return this.h_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public int getHratio() {
                        return this.hratio_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public int getW() {
                        return this.w_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public int getWmin() {
                        return this.wmin_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public int getWratio() {
                        return this.wratio_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public boolean hasH() {
                        return (this.bitField0_ & 2) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public boolean hasHratio() {
                        return (this.bitField0_ & 8) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public boolean hasW() {
                        return (this.bitField0_ & 1) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public boolean hasWmin() {
                        return (this.bitField0_ & 16) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Banner.f
                    public boolean hasWratio() {
                        return (this.bitField0_ & 4) != 0;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static a newBuilder(Format format) {
                        return (a) DEFAULT_INSTANCE.createBuilder(format);
                    }

                    public static Format parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (Format) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                    }

                    public static Format parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                    }

                    public static Format parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                    }

                    public static Format parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                    }

                    public static Format parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                    }

                    public static Format parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                    }

                    public static Format parseFrom(InputStream inputStream) throws IOException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                    }

                    public static Format parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                    }

                    public static Format parseFrom(CodedInputStream codedInputStream) throws IOException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                    }

                    public static Format parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (Format) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                    }
                }

                class a implements Internal.ListAdapter.Converter {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public BannerAdType convert(Integer num) {
                        BannerAdType bannerAdTypeForNumber = BannerAdType.forNumber(num.intValue());
                        return bannerAdTypeForNumber == null ? BannerAdType.XHTML_TEXT_AD : bannerAdTypeForNumber;
                    }
                }

                class b implements Internal.ListAdapter.Converter {
                    b() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public CreativeAttribute convert(Integer num) {
                        CreativeAttribute creativeAttributeForNumber = CreativeAttribute.forNumber(num.intValue());
                        return creativeAttributeForNumber == null ? CreativeAttribute.AUDIO_AUTO_PLAY : creativeAttributeForNumber;
                    }
                }

                class c implements Internal.ListAdapter.Converter {
                    c() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public ExpandableDirection convert(Integer num) {
                        ExpandableDirection expandableDirectionForNumber = ExpandableDirection.forNumber(num.intValue());
                        return expandableDirectionForNumber == null ? ExpandableDirection.LEFT : expandableDirectionForNumber;
                    }
                }

                class d implements Internal.ListAdapter.Converter {
                    d() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public APIFramework convert(Integer num) {
                        APIFramework aPIFrameworkForNumber = APIFramework.forNumber(num.intValue());
                        return aPIFrameworkForNumber == null ? APIFramework.VPAID_1 : aPIFrameworkForNumber;
                    }
                }

                public static final class e extends GeneratedMessageLite.ExtendableBuilder implements b {
                    public e addAllApi(Iterable<? extends APIFramework> iterable) {
                        copyOnWrite();
                        ((Banner) this.instance).X(iterable);
                        return this;
                    }

                    public e addAllBattr(Iterable<? extends CreativeAttribute> iterable) {
                        copyOnWrite();
                        ((Banner) this.instance).Y(iterable);
                        return this;
                    }

                    public e addAllBtype(Iterable<? extends BannerAdType> iterable) {
                        copyOnWrite();
                        ((Banner) this.instance).Z(iterable);
                        return this;
                    }

                    public e addAllExpdir(Iterable<? extends ExpandableDirection> iterable) {
                        copyOnWrite();
                        ((Banner) this.instance).a0(iterable);
                        return this;
                    }

                    public e addAllFormat(Iterable<? extends Format> iterable) {
                        copyOnWrite();
                        ((Banner) this.instance).b0(iterable);
                        return this;
                    }

                    public e addAllMimes(Iterable<String> iterable) {
                        copyOnWrite();
                        ((Banner) this.instance).c0(iterable);
                        return this;
                    }

                    public e addApi(APIFramework aPIFramework) {
                        copyOnWrite();
                        ((Banner) this.instance).d0(aPIFramework);
                        return this;
                    }

                    public e addBattr(CreativeAttribute creativeAttribute) {
                        copyOnWrite();
                        ((Banner) this.instance).e0(creativeAttribute);
                        return this;
                    }

                    public e addBtype(BannerAdType bannerAdType) {
                        copyOnWrite();
                        ((Banner) this.instance).f0(bannerAdType);
                        return this;
                    }

                    public e addExpdir(ExpandableDirection expandableDirection) {
                        copyOnWrite();
                        ((Banner) this.instance).g0(expandableDirection);
                        return this;
                    }

                    public e addFormat(Format format) {
                        copyOnWrite();
                        ((Banner) this.instance).i0(format);
                        return this;
                    }

                    public e addMimes(String str) {
                        copyOnWrite();
                        ((Banner) this.instance).j0(str);
                        return this;
                    }

                    public e addMimesBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Banner) this.instance).k0(byteString);
                        return this;
                    }

                    public e clearApi() {
                        copyOnWrite();
                        ((Banner) this.instance).l0();
                        return this;
                    }

                    public e clearBattr() {
                        copyOnWrite();
                        ((Banner) this.instance).m0();
                        return this;
                    }

                    public e clearBtype() {
                        copyOnWrite();
                        ((Banner) this.instance).n0();
                        return this;
                    }

                    public e clearExpdir() {
                        copyOnWrite();
                        ((Banner) this.instance).o0();
                        return this;
                    }

                    public e clearFormat() {
                        copyOnWrite();
                        ((Banner) this.instance).p0();
                        return this;
                    }

                    public e clearH() {
                        copyOnWrite();
                        ((Banner) this.instance).q0();
                        return this;
                    }

                    @Deprecated
                    public e clearHmax() {
                        copyOnWrite();
                        ((Banner) this.instance).r0();
                        return this;
                    }

                    @Deprecated
                    public e clearHmin() {
                        copyOnWrite();
                        ((Banner) this.instance).s0();
                        return this;
                    }

                    public e clearId() {
                        copyOnWrite();
                        ((Banner) this.instance).t0();
                        return this;
                    }

                    public e clearMimes() {
                        copyOnWrite();
                        ((Banner) this.instance).u0();
                        return this;
                    }

                    public e clearPos() {
                        copyOnWrite();
                        ((Banner) this.instance).v0();
                        return this;
                    }

                    public e clearTopframe() {
                        copyOnWrite();
                        ((Banner) this.instance).w0();
                        return this;
                    }

                    public e clearVcm() {
                        copyOnWrite();
                        ((Banner) this.instance).x0();
                        return this;
                    }

                    public e clearW() {
                        copyOnWrite();
                        ((Banner) this.instance).y0();
                        return this;
                    }

                    @Deprecated
                    public e clearWmax() {
                        copyOnWrite();
                        ((Banner) this.instance).z0();
                        return this;
                    }

                    @Deprecated
                    public e clearWmin() {
                        copyOnWrite();
                        ((Banner) this.instance).A0();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public APIFramework getApi(int i10) {
                        return ((Banner) this.instance).getApi(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public int getApiCount() {
                        return ((Banner) this.instance).getApiCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public List<APIFramework> getApiList() {
                        return ((Banner) this.instance).getApiList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public CreativeAttribute getBattr(int i10) {
                        return ((Banner) this.instance).getBattr(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public int getBattrCount() {
                        return ((Banner) this.instance).getBattrCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public List<CreativeAttribute> getBattrList() {
                        return ((Banner) this.instance).getBattrList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public BannerAdType getBtype(int i10) {
                        return ((Banner) this.instance).getBtype(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public int getBtypeCount() {
                        return ((Banner) this.instance).getBtypeCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public List<BannerAdType> getBtypeList() {
                        return ((Banner) this.instance).getBtypeList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public ExpandableDirection getExpdir(int i10) {
                        return ((Banner) this.instance).getExpdir(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public int getExpdirCount() {
                        return ((Banner) this.instance).getExpdirCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public List<ExpandableDirection> getExpdirList() {
                        return ((Banner) this.instance).getExpdirList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public Format getFormat(int i10) {
                        return ((Banner) this.instance).getFormat(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public int getFormatCount() {
                        return ((Banner) this.instance).getFormatCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public List<Format> getFormatList() {
                        return Collections.unmodifiableList(((Banner) this.instance).getFormatList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public int getH() {
                        return ((Banner) this.instance).getH();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    @Deprecated
                    public int getHmax() {
                        return ((Banner) this.instance).getHmax();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    @Deprecated
                    public int getHmin() {
                        return ((Banner) this.instance).getHmin();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public String getId() {
                        return ((Banner) this.instance).getId();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public ByteString getIdBytes() {
                        return ((Banner) this.instance).getIdBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public String getMimes(int i10) {
                        return ((Banner) this.instance).getMimes(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public ByteString getMimesBytes(int i10) {
                        return ((Banner) this.instance).getMimesBytes(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public int getMimesCount() {
                        return ((Banner) this.instance).getMimesCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public List<String> getMimesList() {
                        return Collections.unmodifiableList(((Banner) this.instance).getMimesList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public AdPosition getPos() {
                        return ((Banner) this.instance).getPos();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public boolean getTopframe() {
                        return ((Banner) this.instance).getTopframe();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public boolean getVcm() {
                        return ((Banner) this.instance).getVcm();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public int getW() {
                        return ((Banner) this.instance).getW();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    @Deprecated
                    public int getWmax() {
                        return ((Banner) this.instance).getWmax();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    @Deprecated
                    public int getWmin() {
                        return ((Banner) this.instance).getWmin();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public boolean hasH() {
                        return ((Banner) this.instance).hasH();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    @Deprecated
                    public boolean hasHmax() {
                        return ((Banner) this.instance).hasHmax();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    @Deprecated
                    public boolean hasHmin() {
                        return ((Banner) this.instance).hasHmin();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public boolean hasId() {
                        return ((Banner) this.instance).hasId();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public boolean hasPos() {
                        return ((Banner) this.instance).hasPos();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public boolean hasTopframe() {
                        return ((Banner) this.instance).hasTopframe();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public boolean hasVcm() {
                        return ((Banner) this.instance).hasVcm();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    public boolean hasW() {
                        return ((Banner) this.instance).hasW();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    @Deprecated
                    public boolean hasWmax() {
                        return ((Banner) this.instance).hasWmax();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                    @Deprecated
                    public boolean hasWmin() {
                        return ((Banner) this.instance).hasWmin();
                    }

                    public e removeFormat(int i10) {
                        copyOnWrite();
                        ((Banner) this.instance).H0(i10);
                        return this;
                    }

                    public e setApi(int i10, APIFramework aPIFramework) {
                        copyOnWrite();
                        ((Banner) this.instance).I0(i10, aPIFramework);
                        return this;
                    }

                    public e setBattr(int i10, CreativeAttribute creativeAttribute) {
                        copyOnWrite();
                        ((Banner) this.instance).J0(i10, creativeAttribute);
                        return this;
                    }

                    public e setBtype(int i10, BannerAdType bannerAdType) {
                        copyOnWrite();
                        ((Banner) this.instance).K0(i10, bannerAdType);
                        return this;
                    }

                    public e setExpdir(int i10, ExpandableDirection expandableDirection) {
                        copyOnWrite();
                        ((Banner) this.instance).L0(i10, expandableDirection);
                        return this;
                    }

                    public e setFormat(int i10, Format format) {
                        copyOnWrite();
                        ((Banner) this.instance).M0(i10, format);
                        return this;
                    }

                    public e setH(int i10) {
                        copyOnWrite();
                        ((Banner) this.instance).N0(i10);
                        return this;
                    }

                    @Deprecated
                    public e setHmax(int i10) {
                        copyOnWrite();
                        ((Banner) this.instance).O0(i10);
                        return this;
                    }

                    @Deprecated
                    public e setHmin(int i10) {
                        copyOnWrite();
                        ((Banner) this.instance).P0(i10);
                        return this;
                    }

                    public e setId(String str) {
                        copyOnWrite();
                        ((Banner) this.instance).Q0(str);
                        return this;
                    }

                    public e setIdBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Banner) this.instance).R0(byteString);
                        return this;
                    }

                    public e setMimes(int i10, String str) {
                        copyOnWrite();
                        ((Banner) this.instance).S0(i10, str);
                        return this;
                    }

                    public e setPos(AdPosition adPosition) {
                        copyOnWrite();
                        ((Banner) this.instance).T0(adPosition);
                        return this;
                    }

                    public e setTopframe(boolean z10) {
                        copyOnWrite();
                        ((Banner) this.instance).U0(z10);
                        return this;
                    }

                    public e setVcm(boolean z10) {
                        copyOnWrite();
                        ((Banner) this.instance).V0(z10);
                        return this;
                    }

                    public e setW(int i10) {
                        copyOnWrite();
                        ((Banner) this.instance).W0(i10);
                        return this;
                    }

                    @Deprecated
                    public e setWmax(int i10) {
                        copyOnWrite();
                        ((Banner) this.instance).X0(i10);
                        return this;
                    }

                    @Deprecated
                    public e setWmin(int i10) {
                        copyOnWrite();
                        ((Banner) this.instance).Y0(i10);
                        return this;
                    }

                    private e() {
                        super(Banner.DEFAULT_INSTANCE);
                    }

                    public e addFormat(int i10, Format format) {
                        copyOnWrite();
                        ((Banner) this.instance).h0(i10, format);
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public e setFormat(int i10, Format.a aVar) {
                        copyOnWrite();
                        ((Banner) this.instance).M0(i10, (Format) aVar.build());
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public e addFormat(Format.a aVar) {
                        copyOnWrite();
                        ((Banner) this.instance).i0((Format) aVar.build());
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public e addFormat(int i10, Format.a aVar) {
                        copyOnWrite();
                        ((Banner) this.instance).h0(i10, (Format) aVar.build());
                        return this;
                    }
                }

                public interface f extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                    int getH();

                    int getHratio();

                    int getW();

                    int getWmin();

                    int getWratio();

                    boolean hasH();

                    boolean hasHratio();

                    boolean hasW();

                    boolean hasWmin();

                    boolean hasWratio();
                }

                static {
                    Banner banner = new Banner();
                    DEFAULT_INSTANCE = banner;
                    GeneratedMessageLite.registerDefaultInstance(Banner.class, banner);
                }

                private Banner() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void A0() {
                    this.bitField0_ &= -257;
                    this.wmin_ = 0;
                }

                private void B0() {
                    Internal.IntList intList = this.api_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.api_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void C0() {
                    Internal.IntList intList = this.battr_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.battr_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void D0() {
                    Internal.IntList intList = this.btype_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.btype_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void E0() {
                    Internal.IntList intList = this.expdir_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.expdir_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void F0() {
                    Internal.ProtobufList<Format> protobufList = this.format_;
                    if (protobufList.isModifiable()) {
                        return;
                    }
                    this.format_ = GeneratedMessageLite.mutableCopy(protobufList);
                }

                private void G0() {
                    Internal.ProtobufList<String> protobufList = this.mimes_;
                    if (protobufList.isModifiable()) {
                        return;
                    }
                    this.mimes_ = GeneratedMessageLite.mutableCopy(protobufList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void H0(int i10) {
                    F0();
                    this.format_.remove(i10);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void I0(int i10, APIFramework aPIFramework) {
                    aPIFramework.getClass();
                    B0();
                    this.api_.setInt(i10, aPIFramework.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void J0(int i10, CreativeAttribute creativeAttribute) {
                    creativeAttribute.getClass();
                    C0();
                    this.battr_.setInt(i10, creativeAttribute.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void K0(int i10, BannerAdType bannerAdType) {
                    bannerAdType.getClass();
                    D0();
                    this.btype_.setInt(i10, bannerAdType.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void L0(int i10, ExpandableDirection expandableDirection) {
                    expandableDirection.getClass();
                    E0();
                    this.expdir_.setInt(i10, expandableDirection.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void M0(int i10, Format format) {
                    format.getClass();
                    F0();
                    this.format_.set(i10, format);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void N0(int i10) {
                    this.bitField0_ |= 2;
                    this.h_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void O0(int i10) {
                    this.bitField0_ |= 128;
                    this.hmax_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void P0(int i10) {
                    this.bitField0_ |= 512;
                    this.hmin_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Q0(String str) {
                    str.getClass();
                    this.bitField0_ |= 4;
                    this.id_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void R0(ByteString byteString) {
                    this.id_ = byteString.toStringUtf8();
                    this.bitField0_ |= 4;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void S0(int i10, String str) {
                    str.getClass();
                    G0();
                    this.mimes_.set(i10, str);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void T0(AdPosition adPosition) {
                    this.pos_ = adPosition.getNumber();
                    this.bitField0_ |= 8;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void U0(boolean z10) {
                    this.bitField0_ |= 16;
                    this.topframe_ = z10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void V0(boolean z10) {
                    this.bitField0_ |= 32;
                    this.vcm_ = z10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void W0(int i10) {
                    this.bitField0_ |= 1;
                    this.w_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void X(Iterable iterable) {
                    B0();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.api_.addInt(((APIFramework) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void X0(int i10) {
                    this.bitField0_ |= 64;
                    this.wmax_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Y(Iterable iterable) {
                    C0();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.battr_.addInt(((CreativeAttribute) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Y0(int i10) {
                    this.bitField0_ |= 256;
                    this.wmin_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Z(Iterable iterable) {
                    D0();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.btype_.addInt(((BannerAdType) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void a0(Iterable iterable) {
                    E0();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.expdir_.addInt(((ExpandableDirection) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void b0(Iterable iterable) {
                    F0();
                    AbstractMessageLite.addAll(iterable, (List) this.format_);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void c0(Iterable iterable) {
                    G0();
                    AbstractMessageLite.addAll(iterable, (List) this.mimes_);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void d0(APIFramework aPIFramework) {
                    aPIFramework.getClass();
                    B0();
                    this.api_.addInt(aPIFramework.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void e0(CreativeAttribute creativeAttribute) {
                    creativeAttribute.getClass();
                    C0();
                    this.battr_.addInt(creativeAttribute.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void f0(BannerAdType bannerAdType) {
                    bannerAdType.getClass();
                    D0();
                    this.btype_.addInt(bannerAdType.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void g0(ExpandableDirection expandableDirection) {
                    expandableDirection.getClass();
                    E0();
                    this.expdir_.addInt(expandableDirection.getNumber());
                }

                public static Banner getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void h0(int i10, Format format) {
                    format.getClass();
                    F0();
                    this.format_.add(i10, format);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void i0(Format format) {
                    format.getClass();
                    F0();
                    this.format_.add(format);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void j0(String str) {
                    str.getClass();
                    G0();
                    this.mimes_.add(str);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void k0(ByteString byteString) {
                    G0();
                    this.mimes_.add(byteString.toStringUtf8());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void l0() {
                    this.api_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void m0() {
                    this.battr_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void n0() {
                    this.btype_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static e newBuilder() {
                    return (e) DEFAULT_INSTANCE.createBuilder();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void o0() {
                    this.expdir_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void p0() {
                    this.format_ = GeneratedMessageLite.emptyProtobufList();
                }

                public static Banner parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Banner) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Banner parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Banner> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void q0() {
                    this.bitField0_ &= -3;
                    this.h_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void r0() {
                    this.bitField0_ &= -129;
                    this.hmax_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void s0() {
                    this.bitField0_ &= -513;
                    this.hmin_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void t0() {
                    this.bitField0_ &= -5;
                    this.id_ = getDefaultInstance().getId();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void u0() {
                    this.mimes_ = GeneratedMessageLite.emptyProtobufList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void v0() {
                    this.bitField0_ &= -9;
                    this.pos_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void w0() {
                    this.bitField0_ &= -17;
                    this.topframe_ = false;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void x0() {
                    this.bitField0_ &= -33;
                    this.vcm_ = false;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void y0() {
                    this.bitField0_ &= -2;
                    this.w_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void z0() {
                    this.bitField0_ &= -65;
                    this.wmax_ = 0;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Banner();
                        case 2:
                            return new e();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0006\u0001\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဌ\u0003\u0005,\u0006,\u0007\u001a\bဇ\u0004\t,\n,\u000bင\u0006\fင\u0007\rင\b\u000eင\t\u000fЛ\u0010ဇ\u0005", new Object[]{"bitField0_", "w_", "h_", "id_", "pos_", AdPosition.internalGetVerifier(), "btype_", BannerAdType.internalGetVerifier(), "battr_", CreativeAttribute.internalGetVerifier(), "mimes_", "topframe_", "expdir_", ExpandableDirection.internalGetVerifier(), "api_", APIFramework.internalGetVerifier(), "wmax_", "hmax_", "wmin_", "hmin_", "format_", Format.class, "vcm_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Banner> defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                synchronized (Banner.class) {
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
                            return Byte.valueOf(this.memoizedIsInitialized);
                        case 7:
                            this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public APIFramework getApi(int i10) {
                    APIFramework aPIFrameworkForNumber = APIFramework.forNumber(this.api_.getInt(i10));
                    return aPIFrameworkForNumber == null ? APIFramework.VPAID_1 : aPIFrameworkForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public int getApiCount() {
                    return this.api_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public List<APIFramework> getApiList() {
                    return new Internal.ListAdapter(this.api_, api_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public CreativeAttribute getBattr(int i10) {
                    CreativeAttribute creativeAttributeForNumber = CreativeAttribute.forNumber(this.battr_.getInt(i10));
                    return creativeAttributeForNumber == null ? CreativeAttribute.AUDIO_AUTO_PLAY : creativeAttributeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public int getBattrCount() {
                    return this.battr_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public List<CreativeAttribute> getBattrList() {
                    return new Internal.ListAdapter(this.battr_, battr_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public BannerAdType getBtype(int i10) {
                    BannerAdType bannerAdTypeForNumber = BannerAdType.forNumber(this.btype_.getInt(i10));
                    return bannerAdTypeForNumber == null ? BannerAdType.XHTML_TEXT_AD : bannerAdTypeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public int getBtypeCount() {
                    return this.btype_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public List<BannerAdType> getBtypeList() {
                    return new Internal.ListAdapter(this.btype_, btype_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public ExpandableDirection getExpdir(int i10) {
                    ExpandableDirection expandableDirectionForNumber = ExpandableDirection.forNumber(this.expdir_.getInt(i10));
                    return expandableDirectionForNumber == null ? ExpandableDirection.LEFT : expandableDirectionForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public int getExpdirCount() {
                    return this.expdir_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public List<ExpandableDirection> getExpdirList() {
                    return new Internal.ListAdapter(this.expdir_, expdir_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public Format getFormat(int i10) {
                    return this.format_.get(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public int getFormatCount() {
                    return this.format_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public List<Format> getFormatList() {
                    return this.format_;
                }

                public f getFormatOrBuilder(int i10) {
                    return this.format_.get(i10);
                }

                public List<? extends f> getFormatOrBuilderList() {
                    return this.format_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public int getH() {
                    return this.h_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                @Deprecated
                public int getHmax() {
                    return this.hmax_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                @Deprecated
                public int getHmin() {
                    return this.hmin_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public String getId() {
                    return this.id_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public ByteString getIdBytes() {
                    return ByteString.copyFromUtf8(this.id_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public String getMimes(int i10) {
                    return this.mimes_.get(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public ByteString getMimesBytes(int i10) {
                    return ByteString.copyFromUtf8(this.mimes_.get(i10));
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public int getMimesCount() {
                    return this.mimes_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public List<String> getMimesList() {
                    return this.mimes_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public AdPosition getPos() {
                    AdPosition adPositionForNumber = AdPosition.forNumber(this.pos_);
                    return adPositionForNumber == null ? AdPosition.UNKNOWN : adPositionForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public boolean getTopframe() {
                    return this.topframe_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public boolean getVcm() {
                    return this.vcm_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public int getW() {
                    return this.w_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                @Deprecated
                public int getWmax() {
                    return this.wmax_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                @Deprecated
                public int getWmin() {
                    return this.wmin_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public boolean hasH() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                @Deprecated
                public boolean hasHmax() {
                    return (this.bitField0_ & 128) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                @Deprecated
                public boolean hasHmin() {
                    return (this.bitField0_ & 512) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public boolean hasId() {
                    return (this.bitField0_ & 4) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public boolean hasPos() {
                    return (this.bitField0_ & 8) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public boolean hasTopframe() {
                    return (this.bitField0_ & 16) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public boolean hasVcm() {
                    return (this.bitField0_ & 32) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                public boolean hasW() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                @Deprecated
                public boolean hasWmax() {
                    return (this.bitField0_ & 64) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.b
                @Deprecated
                public boolean hasWmin() {
                    return (this.bitField0_ & 256) != 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static e newBuilder(Banner banner) {
                    return (e) DEFAULT_INSTANCE.createBuilder(banner);
                }

                public static Banner parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Banner) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Banner parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Banner parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Banner parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Banner parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Banner parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Banner parseFrom(InputStream inputStream) throws IOException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Banner parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Banner parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Banner parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Banner) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public enum CompanionType implements Internal.EnumLite {
                STATIC(1),
                HTML(2),
                COMPANION_IFRAME(3);


                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47321e = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public CompanionType findValueByNumber(int i10) {
                        return CompanionType.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47323a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return CompanionType.forNumber(i10) != null;
                    }
                }

                CompanionType(int i10) {
                    this.value = i10;
                }

                public static CompanionType forNumber(int i10) {
                    if (i10 == 1) {
                        return STATIC;
                    }
                    if (i10 == 2) {
                        return HTML;
                    }
                    if (i10 != 3) {
                        return null;
                    }
                    return COMPANION_IFRAME;
                }

                public static Internal.EnumLiteMap<CompanionType> internalGetValueMap() {
                    return f47321e;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47323a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static CompanionType valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public enum ContentDeliveryMethod implements Internal.EnumLite {
                STREAMING(1),
                PROGRESSIVE(2),
                DOWNLOAD(3);


                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47327e = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ContentDeliveryMethod findValueByNumber(int i10) {
                        return ContentDeliveryMethod.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47329a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return ContentDeliveryMethod.forNumber(i10) != null;
                    }
                }

                ContentDeliveryMethod(int i10) {
                    this.value = i10;
                }

                public static ContentDeliveryMethod forNumber(int i10) {
                    if (i10 == 1) {
                        return STREAMING;
                    }
                    if (i10 == 2) {
                        return PROGRESSIVE;
                    }
                    if (i10 != 3) {
                        return null;
                    }
                    return DOWNLOAD;
                }

                public static Internal.EnumLiteMap<ContentDeliveryMethod> internalGetValueMap() {
                    return f47327e;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47329a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static ContentDeliveryMethod valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public enum CreativeAttribute implements Internal.EnumLite {
                AUDIO_AUTO_PLAY(1),
                AUDIO_USER_INITIATED(2),
                EXPANDABLE_AUTOMATIC(3),
                EXPANDABLE_CLICK_INITIATED(4),
                EXPANDABLE_ROLLOVER_INITIATED(5),
                VIDEO_IN_BANNER_AUTO_PLAY(6),
                VIDEO_IN_BANNER_USER_INITIATED(7),
                POP(8),
                PROVOCATIVE_OR_SUGGESTIVE(9),
                ANNOYING(10),
                SURVEYS(11),
                TEXT_ONLY(12),
                USER_INTERACTIVE(13),
                WINDOWS_DIALOG_OR_ALERT_STYLE(14),
                HAS_AUDIO_ON_OFF_BUTTON(15),
                AD_CAN_BE_SKIPPED(16),
                FLASH(17),
                RESPONSIVE(18);


                /* JADX INFO: renamed from: t, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47348t = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public CreativeAttribute findValueByNumber(int i10) {
                        return CreativeAttribute.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47350a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return CreativeAttribute.forNumber(i10) != null;
                    }
                }

                CreativeAttribute(int i10) {
                    this.value = i10;
                }

                public static CreativeAttribute forNumber(int i10) {
                    switch (i10) {
                        case 1:
                            return AUDIO_AUTO_PLAY;
                        case 2:
                            return AUDIO_USER_INITIATED;
                        case 3:
                            return EXPANDABLE_AUTOMATIC;
                        case 4:
                            return EXPANDABLE_CLICK_INITIATED;
                        case 5:
                            return EXPANDABLE_ROLLOVER_INITIATED;
                        case 6:
                            return VIDEO_IN_BANNER_AUTO_PLAY;
                        case 7:
                            return VIDEO_IN_BANNER_USER_INITIATED;
                        case 8:
                            return POP;
                        case 9:
                            return PROVOCATIVE_OR_SUGGESTIVE;
                        case 10:
                            return ANNOYING;
                        case 11:
                            return SURVEYS;
                        case 12:
                            return TEXT_ONLY;
                        case 13:
                            return USER_INTERACTIVE;
                        case 14:
                            return WINDOWS_DIALOG_OR_ALERT_STYLE;
                        case 15:
                            return HAS_AUDIO_ON_OFF_BUTTON;
                        case 16:
                            return AD_CAN_BE_SKIPPED;
                        case 17:
                            return FLASH;
                        case 18:
                            return RESPONSIVE;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumLiteMap<CreativeAttribute> internalGetValueMap() {
                    return f47348t;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47350a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static CreativeAttribute valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public static final class Metric extends GeneratedMessageLite.ExtendableMessage<Metric, a> implements d {
                private static final Metric DEFAULT_INSTANCE;
                private static volatile Parser<Metric> PARSER = null;
                public static final int TYPE_FIELD_NUMBER = 1;
                public static final int VALUE_FIELD_NUMBER = 2;
                public static final int VENDOR_FIELD_NUMBER = 3;
                private int bitField0_;
                private double value_;
                private byte memoizedIsInitialized = 2;
                private String type_ = "";
                private String vendor_ = "";

                public static final class a extends GeneratedMessageLite.ExtendableBuilder implements d {
                    public a clearType() {
                        copyOnWrite();
                        ((Metric) this.instance).clearType();
                        return this;
                    }

                    public a clearValue() {
                        copyOnWrite();
                        ((Metric) this.instance).clearValue();
                        return this;
                    }

                    public a clearVendor() {
                        copyOnWrite();
                        ((Metric) this.instance).j();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                    public String getType() {
                        return ((Metric) this.instance).getType();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                    public ByteString getTypeBytes() {
                        return ((Metric) this.instance).getTypeBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                    public double getValue() {
                        return ((Metric) this.instance).getValue();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                    public String getVendor() {
                        return ((Metric) this.instance).getVendor();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                    public ByteString getVendorBytes() {
                        return ((Metric) this.instance).getVendorBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                    public boolean hasType() {
                        return ((Metric) this.instance).hasType();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                    public boolean hasValue() {
                        return ((Metric) this.instance).hasValue();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                    public boolean hasVendor() {
                        return ((Metric) this.instance).hasVendor();
                    }

                    public a setType(String str) {
                        copyOnWrite();
                        ((Metric) this.instance).setType(str);
                        return this;
                    }

                    public a setTypeBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Metric) this.instance).setTypeBytes(byteString);
                        return this;
                    }

                    public a setValue(double d10) {
                        copyOnWrite();
                        ((Metric) this.instance).setValue(d10);
                        return this;
                    }

                    public a setVendor(String str) {
                        copyOnWrite();
                        ((Metric) this.instance).k(str);
                        return this;
                    }

                    public a setVendorBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Metric) this.instance).l(byteString);
                        return this;
                    }

                    private a() {
                        super(Metric.DEFAULT_INSTANCE);
                    }
                }

                static {
                    Metric metric = new Metric();
                    DEFAULT_INSTANCE = metric;
                    GeneratedMessageLite.registerDefaultInstance(Metric.class, metric);
                }

                private Metric() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void clearType() {
                    this.bitField0_ &= -2;
                    this.type_ = getDefaultInstance().getType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void clearValue() {
                    this.bitField0_ &= -3;
                    this.value_ = 0.0d;
                }

                public static Metric getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void j() {
                    this.bitField0_ &= -5;
                    this.vendor_ = getDefaultInstance().getVendor();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void k(String str) {
                    str.getClass();
                    this.bitField0_ |= 4;
                    this.vendor_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void l(ByteString byteString) {
                    this.vendor_ = byteString.toStringUtf8();
                    this.bitField0_ |= 4;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                public static Metric parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Metric) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Metric parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Metric> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setType(String str) {
                    str.getClass();
                    this.bitField0_ |= 1;
                    this.type_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setTypeBytes(ByteString byteString) {
                    this.type_ = byteString.toStringUtf8();
                    this.bitField0_ |= 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void setValue(double d10) {
                    this.bitField0_ |= 2;
                    this.value_ = d10;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Metric();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002က\u0001\u0003ဈ\u0002", new Object[]{"bitField0_", "type_", "value_", "vendor_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Metric> defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                synchronized (Metric.class) {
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
                            return Byte.valueOf(this.memoizedIsInitialized);
                        case 7:
                            this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                public String getType() {
                    return this.type_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                public ByteString getTypeBytes() {
                    return ByteString.copyFromUtf8(this.type_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                public double getValue() {
                    return this.value_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                public String getVendor() {
                    return this.vendor_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                public ByteString getVendorBytes() {
                    return ByteString.copyFromUtf8(this.vendor_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                public boolean hasType() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                public boolean hasValue() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.d
                public boolean hasVendor() {
                    return (this.bitField0_ & 4) != 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static a newBuilder(Metric metric) {
                    return (a) DEFAULT_INSTANCE.createBuilder(metric);
                }

                public static Metric parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Metric) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Metric parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Metric parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Metric parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Metric parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Metric parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Metric parseFrom(InputStream inputStream) throws IOException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Metric parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Metric parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Metric parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Metric) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class Native extends GeneratedMessageLite.ExtendableMessage<Native, c> implements e {
                public static final int API_FIELD_NUMBER = 3;
                public static final int BATTR_FIELD_NUMBER = 4;
                private static final Native DEFAULT_INSTANCE;
                private static volatile Parser<Native> PARSER = null;
                public static final int REQUEST_FIELD_NUMBER = 1;
                public static final int REQUEST_NATIVE_FIELD_NUMBER = 50;
                public static final int VER_FIELD_NUMBER = 2;
                private static final Internal.ListAdapter.Converter<Integer, APIFramework> api_converter_ = new a();
                private static final Internal.ListAdapter.Converter<Integer, CreativeAttribute> battr_converter_ = new b();
                private int apiMemoizedSerializedSize;
                private int battrMemoizedSerializedSize;
                private int bitField0_;
                private Object requestOneof_;
                private int requestOneofCase_ = 0;
                private byte memoizedIsInitialized = 2;
                private String ver_ = "";
                private Internal.IntList api_ = GeneratedMessageLite.emptyIntList();
                private Internal.IntList battr_ = GeneratedMessageLite.emptyIntList();

                public static final class NativeRequest extends GeneratedMessageLite.ExtendableMessage<NativeRequest, b> implements d {
                    public static final int ASSETS_FIELD_NUMBER = 6;
                    public static final int AURLSUPPORT_FIELD_NUMBER = 11;
                    public static final int CONTEXTSUBTYPE_FIELD_NUMBER = 8;
                    public static final int CONTEXT_FIELD_NUMBER = 7;
                    private static final NativeRequest DEFAULT_INSTANCE;
                    public static final int DURLSUPPORT_FIELD_NUMBER = 12;
                    public static final int EVENTTRACKERS_FIELD_NUMBER = 13;
                    private static volatile Parser<NativeRequest> PARSER = null;
                    public static final int PLCMTCNT_FIELD_NUMBER = 4;
                    public static final int PLCMTTYPE_FIELD_NUMBER = 9;
                    public static final int PRIVACY_FIELD_NUMBER = 14;
                    public static final int SEQ_FIELD_NUMBER = 5;
                    public static final int VER_FIELD_NUMBER = 1;
                    private boolean aurlsupport_;
                    private int bitField0_;
                    private boolean durlsupport_;
                    private boolean privacy_;
                    private int seq_;
                    private byte memoizedIsInitialized = 2;
                    private String ver_ = "";
                    private int context_ = 1;
                    private int contextsubtype_ = 10;
                    private int plcmttype_ = 1;
                    private int plcmtcnt_ = 1;
                    private Internal.ProtobufList<Asset> assets_ = GeneratedMessageLite.emptyProtobufList();
                    private Internal.ProtobufList<EventTrackers> eventtrackers_ = GeneratedMessageLite.emptyProtobufList();

                    public static final class Asset extends GeneratedMessageLite.ExtendableMessage<Asset, a> implements a {
                        public static final int DATA_FIELD_NUMBER = 6;
                        private static final Asset DEFAULT_INSTANCE;
                        public static final int ID_FIELD_NUMBER = 1;
                        public static final int IMG_FIELD_NUMBER = 4;
                        private static volatile Parser<Asset> PARSER = null;
                        public static final int REQUIRED_FIELD_NUMBER = 2;
                        public static final int TITLE_FIELD_NUMBER = 3;
                        public static final int VIDEO_FIELD_NUMBER = 5;
                        private Object assetOneof_;
                        private int bitField0_;
                        private int id_;
                        private boolean required_;
                        private int assetOneofCase_ = 0;
                        private byte memoizedIsInitialized = 2;

                        public enum AssetOneofCase {
                            TITLE(3),
                            IMG(4),
                            VIDEO(5),
                            DATA(6),
                            ASSETONEOF_NOT_SET(0);

                            private final int value;

                            AssetOneofCase(int i10) {
                                this.value = i10;
                            }

                            public static AssetOneofCase forNumber(int i10) {
                                if (i10 == 0) {
                                    return ASSETONEOF_NOT_SET;
                                }
                                if (i10 == 3) {
                                    return TITLE;
                                }
                                if (i10 == 4) {
                                    return IMG;
                                }
                                if (i10 == 5) {
                                    return VIDEO;
                                }
                                if (i10 != 6) {
                                    return null;
                                }
                                return DATA;
                            }

                            public int getNumber() {
                                return this.value;
                            }

                            @Deprecated
                            public static AssetOneofCase valueOf(int i10) {
                                return forNumber(i10);
                            }
                        }

                        public static final class Data extends GeneratedMessageLite.ExtendableMessage<Data, a> implements b {
                            private static final Data DEFAULT_INSTANCE;
                            public static final int LEN_FIELD_NUMBER = 2;
                            private static volatile Parser<Data> PARSER = null;
                            public static final int TYPE_FIELD_NUMBER = 1;
                            private int bitField0_;
                            private int len_;
                            private byte memoizedIsInitialized = 2;
                            private int type_ = 1;

                            public enum DataAssetType implements Internal.EnumLite {
                                SPONSORED(1),
                                DESC(2),
                                RATING(3),
                                LIKES(4),
                                DOWNLOADS(5),
                                PRICE(6),
                                SALEPRICE(7),
                                PHONE(8),
                                ADDRESS(9),
                                DESC2(10),
                                DISPLAYURL(11),
                                CTATEXT(12),
                                EXCHANGE_SPECIFIC(500);


                                /* JADX INFO: renamed from: o, reason: collision with root package name */
                                private static final Internal.EnumLiteMap f47370o = new a();
                                private final int value;

                                class a implements Internal.EnumLiteMap {
                                    a() {
                                    }

                                    @Override // com.google.protobuf.Internal.EnumLiteMap
                                    public DataAssetType findValueByNumber(int i10) {
                                        return DataAssetType.forNumber(i10);
                                    }
                                }

                                private static final class b implements Internal.EnumVerifier {

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    static final Internal.EnumVerifier f47372a = new b();

                                    private b() {
                                    }

                                    @Override // com.google.protobuf.Internal.EnumVerifier
                                    public boolean isInRange(int i10) {
                                        return DataAssetType.forNumber(i10) != null;
                                    }
                                }

                                DataAssetType(int i10) {
                                    this.value = i10;
                                }

                                public static DataAssetType forNumber(int i10) {
                                    if (i10 == 500) {
                                        return EXCHANGE_SPECIFIC;
                                    }
                                    switch (i10) {
                                        case 1:
                                            return SPONSORED;
                                        case 2:
                                            return DESC;
                                        case 3:
                                            return RATING;
                                        case 4:
                                            return LIKES;
                                        case 5:
                                            return DOWNLOADS;
                                        case 6:
                                            return PRICE;
                                        case 7:
                                            return SALEPRICE;
                                        case 8:
                                            return PHONE;
                                        case 9:
                                            return ADDRESS;
                                        case 10:
                                            return DESC2;
                                        case 11:
                                            return DISPLAYURL;
                                        case 12:
                                            return CTATEXT;
                                        default:
                                            return null;
                                    }
                                }

                                public static Internal.EnumLiteMap<DataAssetType> internalGetValueMap() {
                                    return f47370o;
                                }

                                public static Internal.EnumVerifier internalGetVerifier() {
                                    return b.f47372a;
                                }

                                @Override // com.google.protobuf.Internal.EnumLite
                                public final int getNumber() {
                                    return this.value;
                                }

                                @Deprecated
                                public static DataAssetType valueOf(int i10) {
                                    return forNumber(i10);
                                }
                            }

                            public static final class a extends GeneratedMessageLite.ExtendableBuilder implements b {
                                public a clearLen() {
                                    copyOnWrite();
                                    ((Data) this.instance).f();
                                    return this;
                                }

                                public a clearType() {
                                    copyOnWrite();
                                    ((Data) this.instance).clearType();
                                    return this;
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.b
                                public int getLen() {
                                    return ((Data) this.instance).getLen();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.b
                                public DataAssetType getType() {
                                    return ((Data) this.instance).getType();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.b
                                public boolean hasLen() {
                                    return ((Data) this.instance).hasLen();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.b
                                public boolean hasType() {
                                    return ((Data) this.instance).hasType();
                                }

                                public a setLen(int i10) {
                                    copyOnWrite();
                                    ((Data) this.instance).g(i10);
                                    return this;
                                }

                                public a setType(DataAssetType dataAssetType) {
                                    copyOnWrite();
                                    ((Data) this.instance).h(dataAssetType);
                                    return this;
                                }

                                private a() {
                                    super(Data.DEFAULT_INSTANCE);
                                }
                            }

                            static {
                                Data data = new Data();
                                DEFAULT_INSTANCE = data;
                                GeneratedMessageLite.registerDefaultInstance(Data.class, data);
                            }

                            private Data() {
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void clearType() {
                                this.bitField0_ &= -2;
                                this.type_ = 1;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void f() {
                                this.bitField0_ &= -3;
                                this.len_ = 0;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void g(int i10) {
                                this.bitField0_ |= 2;
                                this.len_ = i10;
                            }

                            public static Data getDefaultInstance() {
                                return DEFAULT_INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void h(DataAssetType dataAssetType) {
                                this.type_ = dataAssetType.getNumber();
                                this.bitField0_ |= 1;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static a newBuilder() {
                                return (a) DEFAULT_INSTANCE.createBuilder();
                            }

                            public static Data parseDelimitedFrom(InputStream inputStream) throws IOException {
                                return (Data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                            }

                            public static Data parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                            }

                            public static Parser<Data> parser() {
                                return DEFAULT_INSTANCE.getParserForType();
                            }

                            @Override // com.google.protobuf.GeneratedMessageLite
                            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                                switch (a.f47515a[methodToInvoke.ordinal()]) {
                                    case 1:
                                        return new Data();
                                    case 2:
                                        return new a();
                                    case 3:
                                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔌ\u0000\u0002င\u0001", new Object[]{"bitField0_", "type_", DataAssetType.internalGetVerifier(), "len_"});
                                    case 4:
                                        return DEFAULT_INSTANCE;
                                    case 5:
                                        Parser<Data> defaultInstanceBasedParser = PARSER;
                                        if (defaultInstanceBasedParser == null) {
                                            synchronized (Data.class) {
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
                                        return Byte.valueOf(this.memoizedIsInitialized);
                                    case 7:
                                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                                        return null;
                                    default:
                                        throw new UnsupportedOperationException();
                                }
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.b
                            public int getLen() {
                                return this.len_;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.b
                            public DataAssetType getType() {
                                DataAssetType dataAssetTypeForNumber = DataAssetType.forNumber(this.type_);
                                return dataAssetTypeForNumber == null ? DataAssetType.SPONSORED : dataAssetTypeForNumber;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.b
                            public boolean hasLen() {
                                return (this.bitField0_ & 2) != 0;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.b
                            public boolean hasType() {
                                return (this.bitField0_ & 1) != 0;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static a newBuilder(Data data) {
                                return (a) DEFAULT_INSTANCE.createBuilder(data);
                            }

                            public static Data parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Data) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                            }

                            public static Data parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                            }

                            public static Data parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                            }

                            public static Data parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                            }

                            public static Data parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                            }

                            public static Data parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                            }

                            public static Data parseFrom(InputStream inputStream) throws IOException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                            }

                            public static Data parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                            }

                            public static Data parseFrom(CodedInputStream codedInputStream) throws IOException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                            }

                            public static Data parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Data) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                            }
                        }

                        public static final class Image extends GeneratedMessageLite.ExtendableMessage<Image, a> implements c {
                            private static final Image DEFAULT_INSTANCE;
                            public static final int HMIN_FIELD_NUMBER = 5;
                            public static final int H_FIELD_NUMBER = 3;
                            public static final int MIMES_FIELD_NUMBER = 6;
                            private static volatile Parser<Image> PARSER = null;
                            public static final int TYPE_FIELD_NUMBER = 1;
                            public static final int WMIN_FIELD_NUMBER = 4;
                            public static final int W_FIELD_NUMBER = 2;
                            private int bitField0_;
                            private int h_;
                            private int hmin_;
                            private int w_;
                            private int wmin_;
                            private byte memoizedIsInitialized = 2;
                            private int type_ = 1;
                            private Internal.ProtobufList<String> mimes_ = GeneratedMessageLite.emptyProtobufList();

                            public enum ImageAssetType implements Internal.EnumLite {
                                ICON(1),
                                LOGO(2),
                                MAIN(3);


                                /* JADX INFO: renamed from: e, reason: collision with root package name */
                                private static final Internal.EnumLiteMap f47376e = new a();
                                private final int value;

                                class a implements Internal.EnumLiteMap {
                                    a() {
                                    }

                                    @Override // com.google.protobuf.Internal.EnumLiteMap
                                    public ImageAssetType findValueByNumber(int i10) {
                                        return ImageAssetType.forNumber(i10);
                                    }
                                }

                                private static final class b implements Internal.EnumVerifier {

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    static final Internal.EnumVerifier f47378a = new b();

                                    private b() {
                                    }

                                    @Override // com.google.protobuf.Internal.EnumVerifier
                                    public boolean isInRange(int i10) {
                                        return ImageAssetType.forNumber(i10) != null;
                                    }
                                }

                                ImageAssetType(int i10) {
                                    this.value = i10;
                                }

                                public static ImageAssetType forNumber(int i10) {
                                    if (i10 == 1) {
                                        return ICON;
                                    }
                                    if (i10 == 2) {
                                        return LOGO;
                                    }
                                    if (i10 != 3) {
                                        return null;
                                    }
                                    return MAIN;
                                }

                                public static Internal.EnumLiteMap<ImageAssetType> internalGetValueMap() {
                                    return f47376e;
                                }

                                public static Internal.EnumVerifier internalGetVerifier() {
                                    return b.f47378a;
                                }

                                @Override // com.google.protobuf.Internal.EnumLite
                                public final int getNumber() {
                                    return this.value;
                                }

                                @Deprecated
                                public static ImageAssetType valueOf(int i10) {
                                    return forNumber(i10);
                                }
                            }

                            public static final class a extends GeneratedMessageLite.ExtendableBuilder implements c {
                                public a addAllMimes(Iterable<String> iterable) {
                                    copyOnWrite();
                                    ((Image) this.instance).q(iterable);
                                    return this;
                                }

                                public a addMimes(String str) {
                                    copyOnWrite();
                                    ((Image) this.instance).r(str);
                                    return this;
                                }

                                public a addMimesBytes(ByteString byteString) {
                                    copyOnWrite();
                                    ((Image) this.instance).s(byteString);
                                    return this;
                                }

                                public a clearH() {
                                    copyOnWrite();
                                    ((Image) this.instance).t();
                                    return this;
                                }

                                public a clearHmin() {
                                    copyOnWrite();
                                    ((Image) this.instance).u();
                                    return this;
                                }

                                public a clearMimes() {
                                    copyOnWrite();
                                    ((Image) this.instance).v();
                                    return this;
                                }

                                public a clearType() {
                                    copyOnWrite();
                                    ((Image) this.instance).clearType();
                                    return this;
                                }

                                public a clearW() {
                                    copyOnWrite();
                                    ((Image) this.instance).w();
                                    return this;
                                }

                                public a clearWmin() {
                                    copyOnWrite();
                                    ((Image) this.instance).x();
                                    return this;
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public int getH() {
                                    return ((Image) this.instance).getH();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public int getHmin() {
                                    return ((Image) this.instance).getHmin();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public String getMimes(int i10) {
                                    return ((Image) this.instance).getMimes(i10);
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public ByteString getMimesBytes(int i10) {
                                    return ((Image) this.instance).getMimesBytes(i10);
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public int getMimesCount() {
                                    return ((Image) this.instance).getMimesCount();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public List<String> getMimesList() {
                                    return Collections.unmodifiableList(((Image) this.instance).getMimesList());
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public ImageAssetType getType() {
                                    return ((Image) this.instance).getType();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public int getW() {
                                    return ((Image) this.instance).getW();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public int getWmin() {
                                    return ((Image) this.instance).getWmin();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public boolean hasH() {
                                    return ((Image) this.instance).hasH();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public boolean hasHmin() {
                                    return ((Image) this.instance).hasHmin();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public boolean hasType() {
                                    return ((Image) this.instance).hasType();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public boolean hasW() {
                                    return ((Image) this.instance).hasW();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                                public boolean hasWmin() {
                                    return ((Image) this.instance).hasWmin();
                                }

                                public a setH(int i10) {
                                    copyOnWrite();
                                    ((Image) this.instance).z(i10);
                                    return this;
                                }

                                public a setHmin(int i10) {
                                    copyOnWrite();
                                    ((Image) this.instance).A(i10);
                                    return this;
                                }

                                public a setMimes(int i10, String str) {
                                    copyOnWrite();
                                    ((Image) this.instance).B(i10, str);
                                    return this;
                                }

                                public a setType(ImageAssetType imageAssetType) {
                                    copyOnWrite();
                                    ((Image) this.instance).C(imageAssetType);
                                    return this;
                                }

                                public a setW(int i10) {
                                    copyOnWrite();
                                    ((Image) this.instance).D(i10);
                                    return this;
                                }

                                public a setWmin(int i10) {
                                    copyOnWrite();
                                    ((Image) this.instance).E(i10);
                                    return this;
                                }

                                private a() {
                                    super(Image.DEFAULT_INSTANCE);
                                }
                            }

                            static {
                                Image image = new Image();
                                DEFAULT_INSTANCE = image;
                                GeneratedMessageLite.registerDefaultInstance(Image.class, image);
                            }

                            private Image() {
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void A(int i10) {
                                this.bitField0_ |= 16;
                                this.hmin_ = i10;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void B(int i10, String str) {
                                str.getClass();
                                y();
                                this.mimes_.set(i10, str);
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void C(ImageAssetType imageAssetType) {
                                this.type_ = imageAssetType.getNumber();
                                this.bitField0_ |= 1;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void D(int i10) {
                                this.bitField0_ |= 2;
                                this.w_ = i10;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void E(int i10) {
                                this.bitField0_ |= 8;
                                this.wmin_ = i10;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void clearType() {
                                this.bitField0_ &= -2;
                                this.type_ = 1;
                            }

                            public static Image getDefaultInstance() {
                                return DEFAULT_INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static a newBuilder() {
                                return (a) DEFAULT_INSTANCE.createBuilder();
                            }

                            public static Image parseDelimitedFrom(InputStream inputStream) throws IOException {
                                return (Image) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                            }

                            public static Image parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                            }

                            public static Parser<Image> parser() {
                                return DEFAULT_INSTANCE.getParserForType();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void q(Iterable iterable) {
                                y();
                                AbstractMessageLite.addAll(iterable, (List) this.mimes_);
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void r(String str) {
                                str.getClass();
                                y();
                                this.mimes_.add(str);
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void s(ByteString byteString) {
                                y();
                                this.mimes_.add(byteString.toStringUtf8());
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void t() {
                                this.bitField0_ &= -5;
                                this.h_ = 0;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void u() {
                                this.bitField0_ &= -17;
                                this.hmin_ = 0;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void v() {
                                this.mimes_ = GeneratedMessageLite.emptyProtobufList();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void w() {
                                this.bitField0_ &= -3;
                                this.w_ = 0;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void x() {
                                this.bitField0_ &= -9;
                                this.wmin_ = 0;
                            }

                            private void y() {
                                Internal.ProtobufList<String> protobufList = this.mimes_;
                                if (protobufList.isModifiable()) {
                                    return;
                                }
                                this.mimes_ = GeneratedMessageLite.mutableCopy(protobufList);
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void z(int i10) {
                                this.bitField0_ |= 4;
                                this.h_ = i10;
                            }

                            @Override // com.google.protobuf.GeneratedMessageLite
                            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                                switch (a.f47515a[methodToInvoke.ordinal()]) {
                                    case 1:
                                        return new Image();
                                    case 2:
                                        return new a();
                                    case 3:
                                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006\u001a", new Object[]{"bitField0_", "type_", ImageAssetType.internalGetVerifier(), "w_", "h_", "wmin_", "hmin_", "mimes_"});
                                    case 4:
                                        return DEFAULT_INSTANCE;
                                    case 5:
                                        Parser<Image> defaultInstanceBasedParser = PARSER;
                                        if (defaultInstanceBasedParser == null) {
                                            synchronized (Image.class) {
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
                                        return Byte.valueOf(this.memoizedIsInitialized);
                                    case 7:
                                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                                        return null;
                                    default:
                                        throw new UnsupportedOperationException();
                                }
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public int getH() {
                                return this.h_;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public int getHmin() {
                                return this.hmin_;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public String getMimes(int i10) {
                                return this.mimes_.get(i10);
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public ByteString getMimesBytes(int i10) {
                                return ByteString.copyFromUtf8(this.mimes_.get(i10));
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public int getMimesCount() {
                                return this.mimes_.size();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public List<String> getMimesList() {
                                return this.mimes_;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public ImageAssetType getType() {
                                ImageAssetType imageAssetTypeForNumber = ImageAssetType.forNumber(this.type_);
                                return imageAssetTypeForNumber == null ? ImageAssetType.ICON : imageAssetTypeForNumber;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public int getW() {
                                return this.w_;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public int getWmin() {
                                return this.wmin_;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public boolean hasH() {
                                return (this.bitField0_ & 4) != 0;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public boolean hasHmin() {
                                return (this.bitField0_ & 16) != 0;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public boolean hasType() {
                                return (this.bitField0_ & 1) != 0;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public boolean hasW() {
                                return (this.bitField0_ & 2) != 0;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.c
                            public boolean hasWmin() {
                                return (this.bitField0_ & 8) != 0;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static a newBuilder(Image image) {
                                return (a) DEFAULT_INSTANCE.createBuilder(image);
                            }

                            public static Image parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Image) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                            }

                            public static Image parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                            }

                            public static Image parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                            }

                            public static Image parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                            }

                            public static Image parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                            }

                            public static Image parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                            }

                            public static Image parseFrom(InputStream inputStream) throws IOException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                            }

                            public static Image parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                            }

                            public static Image parseFrom(CodedInputStream codedInputStream) throws IOException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                            }

                            public static Image parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                            }
                        }

                        public static final class Title extends GeneratedMessageLite.ExtendableMessage<Title, a> implements d {
                            private static final Title DEFAULT_INSTANCE;
                            public static final int LEN_FIELD_NUMBER = 1;
                            private static volatile Parser<Title> PARSER;
                            private int bitField0_;
                            private int len_;
                            private byte memoizedIsInitialized = 2;

                            public static final class a extends GeneratedMessageLite.ExtendableBuilder implements d {
                                public a clearLen() {
                                    copyOnWrite();
                                    ((Title) this.instance).d();
                                    return this;
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.d
                                public int getLen() {
                                    return ((Title) this.instance).getLen();
                                }

                                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.d
                                public boolean hasLen() {
                                    return ((Title) this.instance).hasLen();
                                }

                                public a setLen(int i10) {
                                    copyOnWrite();
                                    ((Title) this.instance).e(i10);
                                    return this;
                                }

                                private a() {
                                    super(Title.DEFAULT_INSTANCE);
                                }
                            }

                            static {
                                Title title = new Title();
                                DEFAULT_INSTANCE = title;
                                GeneratedMessageLite.registerDefaultInstance(Title.class, title);
                            }

                            private Title() {
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void d() {
                                this.bitField0_ &= -2;
                                this.len_ = 0;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public void e(int i10) {
                                this.bitField0_ |= 1;
                                this.len_ = i10;
                            }

                            public static Title getDefaultInstance() {
                                return DEFAULT_INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static a newBuilder() {
                                return (a) DEFAULT_INSTANCE.createBuilder();
                            }

                            public static Title parseDelimitedFrom(InputStream inputStream) throws IOException {
                                return (Title) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                            }

                            public static Title parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                            }

                            public static Parser<Title> parser() {
                                return DEFAULT_INSTANCE.getParserForType();
                            }

                            @Override // com.google.protobuf.GeneratedMessageLite
                            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                                switch (a.f47515a[methodToInvoke.ordinal()]) {
                                    case 1:
                                        return new Title();
                                    case 2:
                                        return new a();
                                    case 3:
                                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᔄ\u0000", new Object[]{"bitField0_", "len_"});
                                    case 4:
                                        return DEFAULT_INSTANCE;
                                    case 5:
                                        Parser<Title> defaultInstanceBasedParser = PARSER;
                                        if (defaultInstanceBasedParser == null) {
                                            synchronized (Title.class) {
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
                                        return Byte.valueOf(this.memoizedIsInitialized);
                                    case 7:
                                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                                        return null;
                                    default:
                                        throw new UnsupportedOperationException();
                                }
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.d
                            public int getLen() {
                                return this.len_;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.Asset.d
                            public boolean hasLen() {
                                return (this.bitField0_ & 1) != 0;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public static a newBuilder(Title title) {
                                return (a) DEFAULT_INSTANCE.createBuilder(title);
                            }

                            public static Title parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Title) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                            }

                            public static Title parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                            }

                            public static Title parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                            }

                            public static Title parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                            }

                            public static Title parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                            }

                            public static Title parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                            }

                            public static Title parseFrom(InputStream inputStream) throws IOException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                            }

                            public static Title parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                            }

                            public static Title parseFrom(CodedInputStream codedInputStream) throws IOException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                            }

                            public static Title parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                                return (Title) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                            }
                        }

                        public static final class a extends GeneratedMessageLite.ExtendableBuilder implements a {
                            public a clearAssetOneof() {
                                copyOnWrite();
                                ((Asset) this.instance).s();
                                return this;
                            }

                            public a clearData() {
                                copyOnWrite();
                                ((Asset) this.instance).clearData();
                                return this;
                            }

                            public a clearId() {
                                copyOnWrite();
                                ((Asset) this.instance).t();
                                return this;
                            }

                            public a clearImg() {
                                copyOnWrite();
                                ((Asset) this.instance).u();
                                return this;
                            }

                            public a clearRequired() {
                                copyOnWrite();
                                ((Asset) this.instance).v();
                                return this;
                            }

                            public a clearTitle() {
                                copyOnWrite();
                                ((Asset) this.instance).w();
                                return this;
                            }

                            public a clearVideo() {
                                copyOnWrite();
                                ((Asset) this.instance).x();
                                return this;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public AssetOneofCase getAssetOneofCase() {
                                return ((Asset) this.instance).getAssetOneofCase();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public Data getData() {
                                return ((Asset) this.instance).getData();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public int getId() {
                                return ((Asset) this.instance).getId();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public Image getImg() {
                                return ((Asset) this.instance).getImg();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public boolean getRequired() {
                                return ((Asset) this.instance).getRequired();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public Title getTitle() {
                                return ((Asset) this.instance).getTitle();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public Video getVideo() {
                                return ((Asset) this.instance).getVideo();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public boolean hasData() {
                                return ((Asset) this.instance).hasData();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public boolean hasId() {
                                return ((Asset) this.instance).hasId();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public boolean hasImg() {
                                return ((Asset) this.instance).hasImg();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public boolean hasRequired() {
                                return ((Asset) this.instance).hasRequired();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public boolean hasTitle() {
                                return ((Asset) this.instance).hasTitle();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                            public boolean hasVideo() {
                                return ((Asset) this.instance).hasVideo();
                            }

                            public a mergeData(Data data) {
                                copyOnWrite();
                                ((Asset) this.instance).y(data);
                                return this;
                            }

                            public a mergeImg(Image image) {
                                copyOnWrite();
                                ((Asset) this.instance).z(image);
                                return this;
                            }

                            public a mergeTitle(Title title) {
                                copyOnWrite();
                                ((Asset) this.instance).A(title);
                                return this;
                            }

                            public a mergeVideo(Video video) {
                                copyOnWrite();
                                ((Asset) this.instance).B(video);
                                return this;
                            }

                            public a setData(Data data) {
                                copyOnWrite();
                                ((Asset) this.instance).C(data);
                                return this;
                            }

                            public a setId(int i10) {
                                copyOnWrite();
                                ((Asset) this.instance).D(i10);
                                return this;
                            }

                            public a setImg(Image image) {
                                copyOnWrite();
                                ((Asset) this.instance).E(image);
                                return this;
                            }

                            public a setRequired(boolean z10) {
                                copyOnWrite();
                                ((Asset) this.instance).F(z10);
                                return this;
                            }

                            public a setTitle(Title title) {
                                copyOnWrite();
                                ((Asset) this.instance).G(title);
                                return this;
                            }

                            public a setVideo(Video video) {
                                copyOnWrite();
                                ((Asset) this.instance).H(video);
                                return this;
                            }

                            private a() {
                                super(Asset.DEFAULT_INSTANCE);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public a setData(Data.a aVar) {
                                copyOnWrite();
                                ((Asset) this.instance).C((Data) aVar.build());
                                return this;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public a setImg(Image.a aVar) {
                                copyOnWrite();
                                ((Asset) this.instance).E((Image) aVar.build());
                                return this;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public a setTitle(Title.a aVar) {
                                copyOnWrite();
                                ((Asset) this.instance).G((Title) aVar.build());
                                return this;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public a setVideo(Video.g gVar) {
                                copyOnWrite();
                                ((Asset) this.instance).H((Video) gVar.build());
                                return this;
                            }
                        }

                        public interface b extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                            int getLen();

                            Data.DataAssetType getType();

                            boolean hasLen();

                            boolean hasType();
                        }

                        public interface c extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                            int getH();

                            int getHmin();

                            String getMimes(int i10);

                            ByteString getMimesBytes(int i10);

                            int getMimesCount();

                            List<String> getMimesList();

                            Image.ImageAssetType getType();

                            int getW();

                            int getWmin();

                            boolean hasH();

                            boolean hasHmin();

                            boolean hasType();

                            boolean hasW();

                            boolean hasWmin();
                        }

                        public interface d extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                            int getLen();

                            boolean hasLen();
                        }

                        static {
                            Asset asset = new Asset();
                            DEFAULT_INSTANCE = asset;
                            GeneratedMessageLite.registerDefaultInstance(Asset.class, asset);
                        }

                        private Asset() {
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX WARN: Multi-variable type inference failed */
                        public void A(Title title) {
                            title.getClass();
                            if (this.assetOneofCase_ != 3 || this.assetOneof_ == Title.getDefaultInstance()) {
                                this.assetOneof_ = title;
                            } else {
                                this.assetOneof_ = ((Title.a) Title.newBuilder((Title) this.assetOneof_).mergeFrom(title)).buildPartial();
                            }
                            this.assetOneofCase_ = 3;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX WARN: Multi-variable type inference failed */
                        public void B(Video video) {
                            video.getClass();
                            if (this.assetOneofCase_ != 5 || this.assetOneof_ == Video.getDefaultInstance()) {
                                this.assetOneof_ = video;
                            } else {
                                this.assetOneof_ = ((Video.g) Video.newBuilder((Video) this.assetOneof_).mergeFrom(video)).buildPartial();
                            }
                            this.assetOneofCase_ = 5;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void C(Data data) {
                            data.getClass();
                            this.assetOneof_ = data;
                            this.assetOneofCase_ = 6;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void D(int i10) {
                            this.bitField0_ |= 1;
                            this.id_ = i10;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void E(Image image) {
                            image.getClass();
                            this.assetOneof_ = image;
                            this.assetOneofCase_ = 4;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void F(boolean z10) {
                            this.bitField0_ |= 2;
                            this.required_ = z10;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void G(Title title) {
                            title.getClass();
                            this.assetOneof_ = title;
                            this.assetOneofCase_ = 3;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void H(Video video) {
                            video.getClass();
                            this.assetOneof_ = video;
                            this.assetOneofCase_ = 5;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void clearData() {
                            if (this.assetOneofCase_ == 6) {
                                this.assetOneofCase_ = 0;
                                this.assetOneof_ = null;
                            }
                        }

                        public static Asset getDefaultInstance() {
                            return DEFAULT_INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public static a newBuilder() {
                            return (a) DEFAULT_INSTANCE.createBuilder();
                        }

                        public static Asset parseDelimitedFrom(InputStream inputStream) throws IOException {
                            return (Asset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                        }

                        public static Asset parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                        }

                        public static Parser<Asset> parser() {
                            return DEFAULT_INSTANCE.getParserForType();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void s() {
                            this.assetOneofCase_ = 0;
                            this.assetOneof_ = null;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void t() {
                            this.bitField0_ &= -2;
                            this.id_ = 0;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void u() {
                            if (this.assetOneofCase_ == 4) {
                                this.assetOneofCase_ = 0;
                                this.assetOneof_ = null;
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void v() {
                            this.bitField0_ &= -3;
                            this.required_ = false;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void w() {
                            if (this.assetOneofCase_ == 3) {
                                this.assetOneofCase_ = 0;
                                this.assetOneof_ = null;
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void x() {
                            if (this.assetOneofCase_ == 5) {
                                this.assetOneofCase_ = 0;
                                this.assetOneof_ = null;
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX WARN: Multi-variable type inference failed */
                        public void y(Data data) {
                            data.getClass();
                            if (this.assetOneofCase_ != 6 || this.assetOneof_ == Data.getDefaultInstance()) {
                                this.assetOneof_ = data;
                            } else {
                                this.assetOneof_ = ((Data.a) Data.newBuilder((Data) this.assetOneof_).mergeFrom(data)).buildPartial();
                            }
                            this.assetOneofCase_ = 6;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX WARN: Multi-variable type inference failed */
                        public void z(Image image) {
                            image.getClass();
                            if (this.assetOneofCase_ != 4 || this.assetOneof_ == Image.getDefaultInstance()) {
                                this.assetOneof_ = image;
                            } else {
                                this.assetOneof_ = ((Image.a) Image.newBuilder((Image) this.assetOneof_).mergeFrom(image)).buildPartial();
                            }
                            this.assetOneofCase_ = 4;
                        }

                        @Override // com.google.protobuf.GeneratedMessageLite
                        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                            switch (a.f47515a[methodToInvoke.ordinal()]) {
                                case 1:
                                    return new Asset();
                                case 2:
                                    return new a();
                                case 3:
                                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0005\u0001ᔄ\u0000\u0002ဇ\u0001\u0003ᐼ\u0000\u0004ᐼ\u0000\u0005ᐼ\u0000\u0006ᐼ\u0000", new Object[]{"assetOneof_", "assetOneofCase_", "bitField0_", "id_", "required_", Title.class, Image.class, Video.class, Data.class});
                                case 4:
                                    return DEFAULT_INSTANCE;
                                case 5:
                                    Parser<Asset> defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        synchronized (Asset.class) {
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
                                    return Byte.valueOf(this.memoizedIsInitialized);
                                case 7:
                                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                                    return null;
                                default:
                                    throw new UnsupportedOperationException();
                            }
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public AssetOneofCase getAssetOneofCase() {
                            return AssetOneofCase.forNumber(this.assetOneofCase_);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public Data getData() {
                            return this.assetOneofCase_ == 6 ? (Data) this.assetOneof_ : Data.getDefaultInstance();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public int getId() {
                            return this.id_;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public Image getImg() {
                            return this.assetOneofCase_ == 4 ? (Image) this.assetOneof_ : Image.getDefaultInstance();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public boolean getRequired() {
                            return this.required_;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public Title getTitle() {
                            return this.assetOneofCase_ == 3 ? (Title) this.assetOneof_ : Title.getDefaultInstance();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public Video getVideo() {
                            return this.assetOneofCase_ == 5 ? (Video) this.assetOneof_ : Video.getDefaultInstance();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public boolean hasData() {
                            return this.assetOneofCase_ == 6;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public boolean hasId() {
                            return (this.bitField0_ & 1) != 0;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public boolean hasImg() {
                            return this.assetOneofCase_ == 4;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public boolean hasRequired() {
                            return (this.bitField0_ & 2) != 0;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public boolean hasTitle() {
                            return this.assetOneofCase_ == 3;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.a
                        public boolean hasVideo() {
                            return this.assetOneofCase_ == 5;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public static a newBuilder(Asset asset) {
                            return (a) DEFAULT_INSTANCE.createBuilder(asset);
                        }

                        public static Asset parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                            return (Asset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                        }

                        public static Asset parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                        }

                        public static Asset parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                        }

                        public static Asset parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                        }

                        public static Asset parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                        }

                        public static Asset parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                        }

                        public static Asset parseFrom(InputStream inputStream) throws IOException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                        }

                        public static Asset parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                        }

                        public static Asset parseFrom(CodedInputStream codedInputStream) throws IOException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                        }

                        public static Asset parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                            return (Asset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                        }
                    }

                    public enum ContextSubtype implements Internal.EnumLite {
                        CONTENT_GENERAL_OR_MIXED(10),
                        CONTENT_ARTICLE(11),
                        CONTENT_VIDEO(12),
                        CONTENT_AUDIO(13),
                        CONTENT_IMAGE(14),
                        CONTENT_USER_GENERATED(15),
                        SOCIAL_GENERAL(20),
                        SOCIAL_EMAIL(21),
                        SOCIAL_CHAT_IM(22),
                        PRODUCT_SELLING(30),
                        PRODUCT_MARKETPLACE(31),
                        PRODUCT_REVIEW(32);


                        /* JADX INFO: renamed from: n, reason: collision with root package name */
                        private static final Internal.EnumLiteMap f47391n = new a();
                        private final int value;

                        class a implements Internal.EnumLiteMap {
                            a() {
                            }

                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public ContextSubtype findValueByNumber(int i10) {
                                return ContextSubtype.forNumber(i10);
                            }
                        }

                        private static final class b implements Internal.EnumVerifier {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            static final Internal.EnumVerifier f47393a = new b();

                            private b() {
                            }

                            @Override // com.google.protobuf.Internal.EnumVerifier
                            public boolean isInRange(int i10) {
                                return ContextSubtype.forNumber(i10) != null;
                            }
                        }

                        ContextSubtype(int i10) {
                            this.value = i10;
                        }

                        public static ContextSubtype forNumber(int i10) {
                            switch (i10) {
                                case 10:
                                    return CONTENT_GENERAL_OR_MIXED;
                                case 11:
                                    return CONTENT_ARTICLE;
                                case 12:
                                    return CONTENT_VIDEO;
                                case 13:
                                    return CONTENT_AUDIO;
                                case 14:
                                    return CONTENT_IMAGE;
                                case 15:
                                    return CONTENT_USER_GENERATED;
                                default:
                                    switch (i10) {
                                        case 20:
                                            return SOCIAL_GENERAL;
                                        case 21:
                                            return SOCIAL_EMAIL;
                                        case 22:
                                            return SOCIAL_CHAT_IM;
                                        default:
                                            switch (i10) {
                                                case 30:
                                                    return PRODUCT_SELLING;
                                                case 31:
                                                    return PRODUCT_MARKETPLACE;
                                                case 32:
                                                    return PRODUCT_REVIEW;
                                                default:
                                                    return null;
                                            }
                                    }
                            }
                        }

                        public static Internal.EnumLiteMap<ContextSubtype> internalGetValueMap() {
                            return f47391n;
                        }

                        public static Internal.EnumVerifier internalGetVerifier() {
                            return b.f47393a;
                        }

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        @Deprecated
                        public static ContextSubtype valueOf(int i10) {
                            return forNumber(i10);
                        }
                    }

                    public enum ContextType implements Internal.EnumLite {
                        CONTENT(1),
                        SOCIAL(2),
                        PRODUCT(3);


                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        private static final Internal.EnumLiteMap f47397e = new a();
                        private final int value;

                        class a implements Internal.EnumLiteMap {
                            a() {
                            }

                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public ContextType findValueByNumber(int i10) {
                                return ContextType.forNumber(i10);
                            }
                        }

                        private static final class b implements Internal.EnumVerifier {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            static final Internal.EnumVerifier f47399a = new b();

                            private b() {
                            }

                            @Override // com.google.protobuf.Internal.EnumVerifier
                            public boolean isInRange(int i10) {
                                return ContextType.forNumber(i10) != null;
                            }
                        }

                        ContextType(int i10) {
                            this.value = i10;
                        }

                        public static ContextType forNumber(int i10) {
                            if (i10 == 1) {
                                return CONTENT;
                            }
                            if (i10 == 2) {
                                return SOCIAL;
                            }
                            if (i10 != 3) {
                                return null;
                            }
                            return PRODUCT;
                        }

                        public static Internal.EnumLiteMap<ContextType> internalGetValueMap() {
                            return f47397e;
                        }

                        public static Internal.EnumVerifier internalGetVerifier() {
                            return b.f47399a;
                        }

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        @Deprecated
                        public static ContextType valueOf(int i10) {
                            return forNumber(i10);
                        }
                    }

                    public static final class EventTrackers extends GeneratedMessageLite.ExtendableMessage<EventTrackers, b> implements c {
                        private static final EventTrackers DEFAULT_INSTANCE;
                        public static final int EVENT_FIELD_NUMBER = 1;
                        public static final int METHODS_FIELD_NUMBER = 2;
                        private static volatile Parser<EventTrackers> PARSER;
                        private static final Internal.ListAdapter.Converter<Integer, EventTrackingMethod> methods_converter_ = new a();
                        private int bitField0_;
                        private int event_;
                        private byte memoizedIsInitialized = 2;
                        private Internal.IntList methods_ = GeneratedMessageLite.emptyIntList();

                        public enum EventTrackingMethod implements Internal.EnumLite {
                            IMG(1),
                            JS(2);


                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            private static final Internal.EnumLiteMap f47402c = new a();
                            private final int value;

                            class a implements Internal.EnumLiteMap {
                                a() {
                                }

                                @Override // com.google.protobuf.Internal.EnumLiteMap
                                public EventTrackingMethod findValueByNumber(int i10) {
                                    return EventTrackingMethod.forNumber(i10);
                                }
                            }

                            private static final class b implements Internal.EnumVerifier {

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                static final Internal.EnumVerifier f47404a = new b();

                                private b() {
                                }

                                @Override // com.google.protobuf.Internal.EnumVerifier
                                public boolean isInRange(int i10) {
                                    return EventTrackingMethod.forNumber(i10) != null;
                                }
                            }

                            EventTrackingMethod(int i10) {
                                this.value = i10;
                            }

                            public static EventTrackingMethod forNumber(int i10) {
                                if (i10 == 1) {
                                    return IMG;
                                }
                                if (i10 != 2) {
                                    return null;
                                }
                                return JS;
                            }

                            public static Internal.EnumLiteMap<EventTrackingMethod> internalGetValueMap() {
                                return f47402c;
                            }

                            public static Internal.EnumVerifier internalGetVerifier() {
                                return b.f47404a;
                            }

                            @Override // com.google.protobuf.Internal.EnumLite
                            public final int getNumber() {
                                return this.value;
                            }

                            @Deprecated
                            public static EventTrackingMethod valueOf(int i10) {
                                return forNumber(i10);
                            }
                        }

                        public enum EventType implements Internal.EnumLite {
                            UNKNOWN_EVENT(0),
                            MAKE_BID(6),
                            WIN(1),
                            IMP(2),
                            IMP_EXTRA(14),
                            CLICK(3),
                            POSTBACK(5),
                            INSTALL(4),
                            CUSTOM_ACTION(23),
                            CUSTOM_KPI_ACTION(24),
                            FIRST_PURCHASE(9),
                            PURCHASE(10),
                            LEGACY_FIRST_PURCHASE(11),
                            CALL(12),
                            FIRST_CALL(13),
                            DELIVERY(15),
                            REENGAGE(16),
                            REGISTER(17),
                            AUTHORIZE(20),
                            VAST(7),
                            SPEND(8),
                            OPEN_COMMUNITY(18),
                            INVITE(19),
                            INSTALL_CT(21),
                            INSTALL_VT(22),
                            CUSTOM_ACTION_00(100),
                            CUSTOM_ACTION_01(101),
                            CUSTOM_ACTION_02(102),
                            CUSTOM_ACTION_03(103),
                            CUSTOM_ACTION_04(104),
                            CUSTOM_ACTION_05(105),
                            CUSTOM_ACTION_06(106),
                            CUSTOM_ACTION_07(ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE),
                            CUSTOM_ACTION_08(108),
                            CUSTOM_ACTION_09(109),
                            CUSTOM_ACTION_10(110),
                            CUSTOM_ACTION_11(111),
                            CUSTOM_ACTION_12(112),
                            CUSTOM_ACTION_13(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE),
                            CUSTOM_ACTION_14(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE),
                            CUSTOM_ACTION_15(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);

                            private static final Internal.EnumLiteMap Q = new a();
                            private final int value;

                            class a implements Internal.EnumLiteMap {
                                a() {
                                }

                                @Override // com.google.protobuf.Internal.EnumLiteMap
                                public EventType findValueByNumber(int i10) {
                                    return EventType.forNumber(i10);
                                }
                            }

                            private static final class b implements Internal.EnumVerifier {

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                static final Internal.EnumVerifier f47430a = new b();

                                private b() {
                                }

                                @Override // com.google.protobuf.Internal.EnumVerifier
                                public boolean isInRange(int i10) {
                                    return EventType.forNumber(i10) != null;
                                }
                            }

                            EventType(int i10) {
                                this.value = i10;
                            }

                            public static EventType forNumber(int i10) {
                                switch (i10) {
                                    case 0:
                                        return UNKNOWN_EVENT;
                                    case 1:
                                        return WIN;
                                    case 2:
                                        return IMP;
                                    case 3:
                                        return CLICK;
                                    case 4:
                                        return INSTALL;
                                    case 5:
                                        return POSTBACK;
                                    case 6:
                                        return MAKE_BID;
                                    case 7:
                                        return VAST;
                                    case 8:
                                        return SPEND;
                                    case 9:
                                        return FIRST_PURCHASE;
                                    case 10:
                                        return PURCHASE;
                                    case 11:
                                        return LEGACY_FIRST_PURCHASE;
                                    case 12:
                                        return CALL;
                                    case 13:
                                        return FIRST_CALL;
                                    case 14:
                                        return IMP_EXTRA;
                                    case 15:
                                        return DELIVERY;
                                    case 16:
                                        return REENGAGE;
                                    case 17:
                                        return REGISTER;
                                    case 18:
                                        return OPEN_COMMUNITY;
                                    case 19:
                                        return INVITE;
                                    case 20:
                                        return AUTHORIZE;
                                    case 21:
                                        return INSTALL_CT;
                                    case 22:
                                        return INSTALL_VT;
                                    case 23:
                                        return CUSTOM_ACTION;
                                    case 24:
                                        return CUSTOM_KPI_ACTION;
                                    default:
                                        switch (i10) {
                                            case 100:
                                                return CUSTOM_ACTION_00;
                                            case 101:
                                                return CUSTOM_ACTION_01;
                                            case 102:
                                                return CUSTOM_ACTION_02;
                                            case 103:
                                                return CUSTOM_ACTION_03;
                                            case 104:
                                                return CUSTOM_ACTION_04;
                                            case 105:
                                                return CUSTOM_ACTION_05;
                                            case 106:
                                                return CUSTOM_ACTION_06;
                                            case ERROR_REASON_WAS_EXPIRED_VALUE:
                                                return CUSTOM_ACTION_07;
                                            case 108:
                                                return CUSTOM_ACTION_08;
                                            case 109:
                                                return CUSTOM_ACTION_09;
                                            case 110:
                                                return CUSTOM_ACTION_10;
                                            case 111:
                                                return CUSTOM_ACTION_11;
                                            case 112:
                                                return CUSTOM_ACTION_12;
                                            case ASSET_RESPONSE_DATA_ERROR_VALUE:
                                                return CUSTOM_ACTION_13;
                                            case ASSET_WRITE_ERROR_VALUE:
                                                return CUSTOM_ACTION_14;
                                            case INVALID_INDEX_URL_VALUE:
                                                return CUSTOM_ACTION_15;
                                            default:
                                                return null;
                                        }
                                }
                            }

                            public static Internal.EnumLiteMap<EventType> internalGetValueMap() {
                                return Q;
                            }

                            public static Internal.EnumVerifier internalGetVerifier() {
                                return b.f47430a;
                            }

                            @Override // com.google.protobuf.Internal.EnumLite
                            public final int getNumber() {
                                return this.value;
                            }

                            @Deprecated
                            public static EventType valueOf(int i10) {
                                return forNumber(i10);
                            }
                        }

                        class a implements Internal.ListAdapter.Converter {
                            a() {
                            }

                            @Override // com.google.protobuf.Internal.ListAdapter.Converter
                            public EventTrackingMethod convert(Integer num) {
                                EventTrackingMethod eventTrackingMethodForNumber = EventTrackingMethod.forNumber(num.intValue());
                                return eventTrackingMethodForNumber == null ? EventTrackingMethod.IMG : eventTrackingMethodForNumber;
                            }
                        }

                        public static final class b extends GeneratedMessageLite.ExtendableBuilder implements c {
                            public b addAllMethods(Iterable<? extends EventTrackingMethod> iterable) {
                                copyOnWrite();
                                ((EventTrackers) this.instance).addAllMethods(iterable);
                                return this;
                            }

                            public b addMethods(EventTrackingMethod eventTrackingMethod) {
                                copyOnWrite();
                                ((EventTrackers) this.instance).h(eventTrackingMethod);
                                return this;
                            }

                            public b clearEvent() {
                                copyOnWrite();
                                ((EventTrackers) this.instance).i();
                                return this;
                            }

                            public b clearMethods() {
                                copyOnWrite();
                                ((EventTrackers) this.instance).clearMethods();
                                return this;
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                            public EventType getEvent() {
                                return ((EventTrackers) this.instance).getEvent();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                            public EventTrackingMethod getMethods(int i10) {
                                return ((EventTrackers) this.instance).getMethods(i10);
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                            public int getMethodsCount() {
                                return ((EventTrackers) this.instance).getMethodsCount();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                            public List<EventTrackingMethod> getMethodsList() {
                                return ((EventTrackers) this.instance).getMethodsList();
                            }

                            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                            public boolean hasEvent() {
                                return ((EventTrackers) this.instance).hasEvent();
                            }

                            public b setEvent(EventType eventType) {
                                copyOnWrite();
                                ((EventTrackers) this.instance).j(eventType);
                                return this;
                            }

                            public b setMethods(int i10, EventTrackingMethod eventTrackingMethod) {
                                copyOnWrite();
                                ((EventTrackers) this.instance).k(i10, eventTrackingMethod);
                                return this;
                            }

                            private b() {
                                super(EventTrackers.DEFAULT_INSTANCE);
                            }
                        }

                        static {
                            EventTrackers eventTrackers = new EventTrackers();
                            DEFAULT_INSTANCE = eventTrackers;
                            GeneratedMessageLite.registerDefaultInstance(EventTrackers.class, eventTrackers);
                        }

                        private EventTrackers() {
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void addAllMethods(Iterable iterable) {
                            ensureMethodsIsMutable();
                            Iterator it = iterable.iterator();
                            while (it.hasNext()) {
                                this.methods_.addInt(((EventTrackingMethod) it.next()).getNumber());
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void clearMethods() {
                            this.methods_ = GeneratedMessageLite.emptyIntList();
                        }

                        private void ensureMethodsIsMutable() {
                            Internal.IntList intList = this.methods_;
                            if (intList.isModifiable()) {
                                return;
                            }
                            this.methods_ = GeneratedMessageLite.mutableCopy(intList);
                        }

                        public static EventTrackers getDefaultInstance() {
                            return DEFAULT_INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void h(EventTrackingMethod eventTrackingMethod) {
                            eventTrackingMethod.getClass();
                            ensureMethodsIsMutable();
                            this.methods_.addInt(eventTrackingMethod.getNumber());
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void i() {
                            this.bitField0_ &= -2;
                            this.event_ = 0;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void j(EventType eventType) {
                            this.event_ = eventType.getNumber();
                            this.bitField0_ |= 1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void k(int i10, EventTrackingMethod eventTrackingMethod) {
                            eventTrackingMethod.getClass();
                            ensureMethodsIsMutable();
                            this.methods_.setInt(i10, eventTrackingMethod.getNumber());
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public static b newBuilder() {
                            return (b) DEFAULT_INSTANCE.createBuilder();
                        }

                        public static EventTrackers parseDelimitedFrom(InputStream inputStream) throws IOException {
                            return (EventTrackers) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                        }

                        public static EventTrackers parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                        }

                        public static Parser<EventTrackers> parser() {
                            return DEFAULT_INSTANCE.getParserForType();
                        }

                        @Override // com.google.protobuf.GeneratedMessageLite
                        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                            switch (a.f47515a[methodToInvoke.ordinal()]) {
                                case 1:
                                    return new EventTrackers();
                                case 2:
                                    return new b();
                                case 3:
                                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0001\u0001ᔌ\u0000\u0002\u001e", new Object[]{"bitField0_", "event_", EventType.internalGetVerifier(), "methods_", EventTrackingMethod.internalGetVerifier()});
                                case 4:
                                    return DEFAULT_INSTANCE;
                                case 5:
                                    Parser<EventTrackers> defaultInstanceBasedParser = PARSER;
                                    if (defaultInstanceBasedParser == null) {
                                        synchronized (EventTrackers.class) {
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
                                    return Byte.valueOf(this.memoizedIsInitialized);
                                case 7:
                                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                                    return null;
                                default:
                                    throw new UnsupportedOperationException();
                            }
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                        public EventType getEvent() {
                            EventType eventTypeForNumber = EventType.forNumber(this.event_);
                            return eventTypeForNumber == null ? EventType.UNKNOWN_EVENT : eventTypeForNumber;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                        public EventTrackingMethod getMethods(int i10) {
                            EventTrackingMethod eventTrackingMethodForNumber = EventTrackingMethod.forNumber(this.methods_.getInt(i10));
                            return eventTrackingMethodForNumber == null ? EventTrackingMethod.IMG : eventTrackingMethodForNumber;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                        public int getMethodsCount() {
                            return this.methods_.size();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                        public List<EventTrackingMethod> getMethodsList() {
                            return new Internal.ListAdapter(this.methods_, methods_converter_);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.NativeRequest.c
                        public boolean hasEvent() {
                            return (this.bitField0_ & 1) != 0;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public static b newBuilder(EventTrackers eventTrackers) {
                            return (b) DEFAULT_INSTANCE.createBuilder(eventTrackers);
                        }

                        public static EventTrackers parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                            return (EventTrackers) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                        }

                        public static EventTrackers parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                        }

                        public static EventTrackers parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                        }

                        public static EventTrackers parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                        }

                        public static EventTrackers parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                        }

                        public static EventTrackers parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                        }

                        public static EventTrackers parseFrom(InputStream inputStream) throws IOException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                        }

                        public static EventTrackers parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                        }

                        public static EventTrackers parseFrom(CodedInputStream codedInputStream) throws IOException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                        }

                        public static EventTrackers parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                            return (EventTrackers) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                        }
                    }

                    public enum PlacementType implements Internal.EnumLite {
                        IN_FEED(1),
                        ATOMIC_UNIT(2),
                        OUTSIDE(3),
                        RECOMMENDATION(4);


                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        private static final Internal.EnumLiteMap f47435f = new a();
                        private final int value;

                        class a implements Internal.EnumLiteMap {
                            a() {
                            }

                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public PlacementType findValueByNumber(int i10) {
                                return PlacementType.forNumber(i10);
                            }
                        }

                        private static final class b implements Internal.EnumVerifier {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            static final Internal.EnumVerifier f47437a = new b();

                            private b() {
                            }

                            @Override // com.google.protobuf.Internal.EnumVerifier
                            public boolean isInRange(int i10) {
                                return PlacementType.forNumber(i10) != null;
                            }
                        }

                        PlacementType(int i10) {
                            this.value = i10;
                        }

                        public static PlacementType forNumber(int i10) {
                            if (i10 == 1) {
                                return IN_FEED;
                            }
                            if (i10 == 2) {
                                return ATOMIC_UNIT;
                            }
                            if (i10 == 3) {
                                return OUTSIDE;
                            }
                            if (i10 != 4) {
                                return null;
                            }
                            return RECOMMENDATION;
                        }

                        public static Internal.EnumLiteMap<PlacementType> internalGetValueMap() {
                            return f47435f;
                        }

                        public static Internal.EnumVerifier internalGetVerifier() {
                            return b.f47437a;
                        }

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        @Deprecated
                        public static PlacementType valueOf(int i10) {
                            return forNumber(i10);
                        }
                    }

                    public interface a extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                        Asset.AssetOneofCase getAssetOneofCase();

                        Asset.Data getData();

                        int getId();

                        Asset.Image getImg();

                        boolean getRequired();

                        Asset.Title getTitle();

                        Video getVideo();

                        boolean hasData();

                        boolean hasId();

                        boolean hasImg();

                        boolean hasRequired();

                        boolean hasTitle();

                        boolean hasVideo();
                    }

                    public static final class b extends GeneratedMessageLite.ExtendableBuilder implements d {
                        public b addAllAssets(Iterable<? extends Asset> iterable) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).G(iterable);
                            return this;
                        }

                        public b addAllEventtrackers(Iterable<? extends EventTrackers> iterable) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).H(iterable);
                            return this;
                        }

                        public b addAssets(Asset asset) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).J(asset);
                            return this;
                        }

                        public b addEventtrackers(EventTrackers eventTrackers) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).L(eventTrackers);
                            return this;
                        }

                        public b clearAssets() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).M();
                            return this;
                        }

                        public b clearAurlsupport() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).N();
                            return this;
                        }

                        public b clearContext() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).O();
                            return this;
                        }

                        public b clearContextsubtype() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).P();
                            return this;
                        }

                        public b clearDurlsupport() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).Q();
                            return this;
                        }

                        public b clearEventtrackers() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).R();
                            return this;
                        }

                        public b clearPlcmtcnt() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).S();
                            return this;
                        }

                        public b clearPlcmttype() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).T();
                            return this;
                        }

                        public b clearPrivacy() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).clearPrivacy();
                            return this;
                        }

                        public b clearSeq() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).clearSeq();
                            return this;
                        }

                        public b clearVer() {
                            copyOnWrite();
                            ((NativeRequest) this.instance).U();
                            return this;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public Asset getAssets(int i10) {
                            return ((NativeRequest) this.instance).getAssets(i10);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public int getAssetsCount() {
                            return ((NativeRequest) this.instance).getAssetsCount();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public List<Asset> getAssetsList() {
                            return Collections.unmodifiableList(((NativeRequest) this.instance).getAssetsList());
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean getAurlsupport() {
                            return ((NativeRequest) this.instance).getAurlsupport();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public ContextType getContext() {
                            return ((NativeRequest) this.instance).getContext();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public ContextSubtype getContextsubtype() {
                            return ((NativeRequest) this.instance).getContextsubtype();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean getDurlsupport() {
                            return ((NativeRequest) this.instance).getDurlsupport();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public EventTrackers getEventtrackers(int i10) {
                            return ((NativeRequest) this.instance).getEventtrackers(i10);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public int getEventtrackersCount() {
                            return ((NativeRequest) this.instance).getEventtrackersCount();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public List<EventTrackers> getEventtrackersList() {
                            return Collections.unmodifiableList(((NativeRequest) this.instance).getEventtrackersList());
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public int getPlcmtcnt() {
                            return ((NativeRequest) this.instance).getPlcmtcnt();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public PlacementType getPlcmttype() {
                            return ((NativeRequest) this.instance).getPlcmttype();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean getPrivacy() {
                            return ((NativeRequest) this.instance).getPrivacy();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public int getSeq() {
                            return ((NativeRequest) this.instance).getSeq();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public String getVer() {
                            return ((NativeRequest) this.instance).getVer();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public ByteString getVerBytes() {
                            return ((NativeRequest) this.instance).getVerBytes();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasAurlsupport() {
                            return ((NativeRequest) this.instance).hasAurlsupport();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasContext() {
                            return ((NativeRequest) this.instance).hasContext();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasContextsubtype() {
                            return ((NativeRequest) this.instance).hasContextsubtype();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasDurlsupport() {
                            return ((NativeRequest) this.instance).hasDurlsupport();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasPlcmtcnt() {
                            return ((NativeRequest) this.instance).hasPlcmtcnt();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasPlcmttype() {
                            return ((NativeRequest) this.instance).hasPlcmttype();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasPrivacy() {
                            return ((NativeRequest) this.instance).hasPrivacy();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasSeq() {
                            return ((NativeRequest) this.instance).hasSeq();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                        public boolean hasVer() {
                            return ((NativeRequest) this.instance).hasVer();
                        }

                        public b removeAssets(int i10) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).X(i10);
                            return this;
                        }

                        public b removeEventtrackers(int i10) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).Y(i10);
                            return this;
                        }

                        public b setAssets(int i10, Asset asset) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).Z(i10, asset);
                            return this;
                        }

                        public b setAurlsupport(boolean z10) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).a0(z10);
                            return this;
                        }

                        public b setContext(ContextType contextType) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).b0(contextType);
                            return this;
                        }

                        public b setContextsubtype(ContextSubtype contextSubtype) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).c0(contextSubtype);
                            return this;
                        }

                        public b setDurlsupport(boolean z10) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).d0(z10);
                            return this;
                        }

                        public b setEventtrackers(int i10, EventTrackers eventTrackers) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).e0(i10, eventTrackers);
                            return this;
                        }

                        public b setPlcmtcnt(int i10) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).f0(i10);
                            return this;
                        }

                        public b setPlcmttype(PlacementType placementType) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).g0(placementType);
                            return this;
                        }

                        public b setPrivacy(boolean z10) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).h0(z10);
                            return this;
                        }

                        public b setSeq(int i10) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).setSeq(i10);
                            return this;
                        }

                        public b setVer(String str) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).i0(str);
                            return this;
                        }

                        public b setVerBytes(ByteString byteString) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).j0(byteString);
                            return this;
                        }

                        private b() {
                            super(NativeRequest.DEFAULT_INSTANCE);
                        }

                        public b addAssets(int i10, Asset asset) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).I(i10, asset);
                            return this;
                        }

                        public b addEventtrackers(int i10, EventTrackers eventTrackers) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).K(i10, eventTrackers);
                            return this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public b setAssets(int i10, Asset.a aVar) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).Z(i10, (Asset) aVar.build());
                            return this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public b setEventtrackers(int i10, EventTrackers.b bVar) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).e0(i10, (EventTrackers) bVar.build());
                            return this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public b addAssets(Asset.a aVar) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).J((Asset) aVar.build());
                            return this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public b addEventtrackers(EventTrackers.b bVar) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).L((EventTrackers) bVar.build());
                            return this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public b addAssets(int i10, Asset.a aVar) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).I(i10, (Asset) aVar.build());
                            return this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public b addEventtrackers(int i10, EventTrackers.b bVar) {
                            copyOnWrite();
                            ((NativeRequest) this.instance).K(i10, (EventTrackers) bVar.build());
                            return this;
                        }
                    }

                    public interface c extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                        EventTrackers.EventType getEvent();

                        EventTrackers.EventTrackingMethod getMethods(int i10);

                        int getMethodsCount();

                        List<EventTrackers.EventTrackingMethod> getMethodsList();

                        boolean hasEvent();
                    }

                    static {
                        NativeRequest nativeRequest = new NativeRequest();
                        DEFAULT_INSTANCE = nativeRequest;
                        GeneratedMessageLite.registerDefaultInstance(NativeRequest.class, nativeRequest);
                    }

                    private NativeRequest() {
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void G(Iterable iterable) {
                        V();
                        AbstractMessageLite.addAll(iterable, (List) this.assets_);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void H(Iterable iterable) {
                        W();
                        AbstractMessageLite.addAll(iterable, (List) this.eventtrackers_);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void I(int i10, Asset asset) {
                        asset.getClass();
                        V();
                        this.assets_.add(i10, asset);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void J(Asset asset) {
                        asset.getClass();
                        V();
                        this.assets_.add(asset);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void K(int i10, EventTrackers eventTrackers) {
                        eventTrackers.getClass();
                        W();
                        this.eventtrackers_.add(i10, eventTrackers);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void L(EventTrackers eventTrackers) {
                        eventTrackers.getClass();
                        W();
                        this.eventtrackers_.add(eventTrackers);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void M() {
                        this.assets_ = GeneratedMessageLite.emptyProtobufList();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void N() {
                        this.bitField0_ &= -65;
                        this.aurlsupport_ = false;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void O() {
                        this.bitField0_ &= -3;
                        this.context_ = 1;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void P() {
                        this.bitField0_ &= -5;
                        this.contextsubtype_ = 10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void Q() {
                        this.bitField0_ &= -129;
                        this.durlsupport_ = false;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void R() {
                        this.eventtrackers_ = GeneratedMessageLite.emptyProtobufList();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void S() {
                        this.bitField0_ &= -17;
                        this.plcmtcnt_ = 1;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void T() {
                        this.bitField0_ &= -9;
                        this.plcmttype_ = 1;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void U() {
                        this.bitField0_ &= -2;
                        this.ver_ = getDefaultInstance().getVer();
                    }

                    private void V() {
                        Internal.ProtobufList<Asset> protobufList = this.assets_;
                        if (protobufList.isModifiable()) {
                            return;
                        }
                        this.assets_ = GeneratedMessageLite.mutableCopy(protobufList);
                    }

                    private void W() {
                        Internal.ProtobufList<EventTrackers> protobufList = this.eventtrackers_;
                        if (protobufList.isModifiable()) {
                            return;
                        }
                        this.eventtrackers_ = GeneratedMessageLite.mutableCopy(protobufList);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void X(int i10) {
                        V();
                        this.assets_.remove(i10);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void Y(int i10) {
                        W();
                        this.eventtrackers_.remove(i10);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void Z(int i10, Asset asset) {
                        asset.getClass();
                        V();
                        this.assets_.set(i10, asset);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void a0(boolean z10) {
                        this.bitField0_ |= 64;
                        this.aurlsupport_ = z10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void b0(ContextType contextType) {
                        this.context_ = contextType.getNumber();
                        this.bitField0_ |= 2;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void c0(ContextSubtype contextSubtype) {
                        this.contextsubtype_ = contextSubtype.getNumber();
                        this.bitField0_ |= 4;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void clearPrivacy() {
                        this.bitField0_ &= -257;
                        this.privacy_ = false;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void clearSeq() {
                        this.bitField0_ &= -33;
                        this.seq_ = 0;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void d0(boolean z10) {
                        this.bitField0_ |= 128;
                        this.durlsupport_ = z10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void e0(int i10, EventTrackers eventTrackers) {
                        eventTrackers.getClass();
                        W();
                        this.eventtrackers_.set(i10, eventTrackers);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void f0(int i10) {
                        this.bitField0_ |= 16;
                        this.plcmtcnt_ = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void g0(PlacementType placementType) {
                        this.plcmttype_ = placementType.getNumber();
                        this.bitField0_ |= 8;
                    }

                    public static NativeRequest getDefaultInstance() {
                        return DEFAULT_INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void h0(boolean z10) {
                        this.bitField0_ |= 256;
                        this.privacy_ = z10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void i0(String str) {
                        str.getClass();
                        this.bitField0_ |= 1;
                        this.ver_ = str;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void j0(ByteString byteString) {
                        this.ver_ = byteString.toStringUtf8();
                        this.bitField0_ |= 1;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static b newBuilder() {
                        return (b) DEFAULT_INSTANCE.createBuilder();
                    }

                    public static NativeRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
                        return (NativeRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                    }

                    public static NativeRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                    }

                    public static Parser<NativeRequest> parser() {
                        return DEFAULT_INSTANCE.getParserForType();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void setSeq(int i10) {
                        this.bitField0_ |= 32;
                        this.seq_ = i10;
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                        switch (a.f47515a[methodToInvoke.ordinal()]) {
                            case 1:
                                return new NativeRequest();
                            case 2:
                                return new b();
                            case 3:
                                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u000b\u0000\u0001\u0001\u000e\u000b\u0000\u0002\u0002\u0001ဈ\u0000\u0004င\u0004\u0005င\u0005\u0006Л\u0007ဌ\u0001\bဌ\u0002\tဌ\u0003\u000bဇ\u0006\fဇ\u0007\rЛ\u000eဇ\b", new Object[]{"bitField0_", "ver_", "plcmtcnt_", "seq_", "assets_", Asset.class, "context_", ContextType.internalGetVerifier(), "contextsubtype_", ContextSubtype.internalGetVerifier(), "plcmttype_", PlacementType.internalGetVerifier(), "aurlsupport_", "durlsupport_", "eventtrackers_", EventTrackers.class, "privacy_"});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<NativeRequest> defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    synchronized (NativeRequest.class) {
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
                                return Byte.valueOf(this.memoizedIsInitialized);
                            case 7:
                                this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                                return null;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public Asset getAssets(int i10) {
                        return this.assets_.get(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public int getAssetsCount() {
                        return this.assets_.size();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public List<Asset> getAssetsList() {
                        return this.assets_;
                    }

                    public a getAssetsOrBuilder(int i10) {
                        return this.assets_.get(i10);
                    }

                    public List<? extends a> getAssetsOrBuilderList() {
                        return this.assets_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean getAurlsupport() {
                        return this.aurlsupport_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public ContextType getContext() {
                        ContextType contextTypeForNumber = ContextType.forNumber(this.context_);
                        return contextTypeForNumber == null ? ContextType.CONTENT : contextTypeForNumber;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public ContextSubtype getContextsubtype() {
                        ContextSubtype contextSubtypeForNumber = ContextSubtype.forNumber(this.contextsubtype_);
                        return contextSubtypeForNumber == null ? ContextSubtype.CONTENT_GENERAL_OR_MIXED : contextSubtypeForNumber;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean getDurlsupport() {
                        return this.durlsupport_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public EventTrackers getEventtrackers(int i10) {
                        return this.eventtrackers_.get(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public int getEventtrackersCount() {
                        return this.eventtrackers_.size();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public List<EventTrackers> getEventtrackersList() {
                        return this.eventtrackers_;
                    }

                    public c getEventtrackersOrBuilder(int i10) {
                        return this.eventtrackers_.get(i10);
                    }

                    public List<? extends c> getEventtrackersOrBuilderList() {
                        return this.eventtrackers_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public int getPlcmtcnt() {
                        return this.plcmtcnt_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public PlacementType getPlcmttype() {
                        PlacementType placementTypeForNumber = PlacementType.forNumber(this.plcmttype_);
                        return placementTypeForNumber == null ? PlacementType.IN_FEED : placementTypeForNumber;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean getPrivacy() {
                        return this.privacy_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public int getSeq() {
                        return this.seq_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public String getVer() {
                        return this.ver_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public ByteString getVerBytes() {
                        return ByteString.copyFromUtf8(this.ver_);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasAurlsupport() {
                        return (this.bitField0_ & 64) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasContext() {
                        return (this.bitField0_ & 2) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasContextsubtype() {
                        return (this.bitField0_ & 4) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasDurlsupport() {
                        return (this.bitField0_ & 128) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasPlcmtcnt() {
                        return (this.bitField0_ & 16) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasPlcmttype() {
                        return (this.bitField0_ & 8) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasPrivacy() {
                        return (this.bitField0_ & 256) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasSeq() {
                        return (this.bitField0_ & 32) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Native.d
                    public boolean hasVer() {
                        return (this.bitField0_ & 1) != 0;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static b newBuilder(NativeRequest nativeRequest) {
                        return (b) DEFAULT_INSTANCE.createBuilder(nativeRequest);
                    }

                    public static NativeRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (NativeRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                    }

                    public static NativeRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                    }

                    public static NativeRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                    }

                    public static NativeRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                    }

                    public static NativeRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                    }

                    public static NativeRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                    }

                    public static NativeRequest parseFrom(InputStream inputStream) throws IOException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                    }

                    public static NativeRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                    }

                    public static NativeRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                    }

                    public static NativeRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (NativeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                    }
                }

                public enum RequestOneofCase {
                    REQUEST(1),
                    REQUEST_NATIVE(50),
                    REQUESTONEOF_NOT_SET(0);

                    private final int value;

                    RequestOneofCase(int i10) {
                        this.value = i10;
                    }

                    public static RequestOneofCase forNumber(int i10) {
                        if (i10 == 0) {
                            return REQUESTONEOF_NOT_SET;
                        }
                        if (i10 == 1) {
                            return REQUEST;
                        }
                        if (i10 != 50) {
                            return null;
                        }
                        return REQUEST_NATIVE;
                    }

                    public int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static RequestOneofCase valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                class a implements Internal.ListAdapter.Converter {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public APIFramework convert(Integer num) {
                        APIFramework aPIFrameworkForNumber = APIFramework.forNumber(num.intValue());
                        return aPIFrameworkForNumber == null ? APIFramework.VPAID_1 : aPIFrameworkForNumber;
                    }
                }

                class b implements Internal.ListAdapter.Converter {
                    b() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public CreativeAttribute convert(Integer num) {
                        CreativeAttribute creativeAttributeForNumber = CreativeAttribute.forNumber(num.intValue());
                        return creativeAttributeForNumber == null ? CreativeAttribute.AUDIO_AUTO_PLAY : creativeAttributeForNumber;
                    }
                }

                public static final class c extends GeneratedMessageLite.ExtendableBuilder implements e {
                    public c addAllApi(Iterable<? extends APIFramework> iterable) {
                        copyOnWrite();
                        ((Native) this.instance).t(iterable);
                        return this;
                    }

                    public c addAllBattr(Iterable<? extends CreativeAttribute> iterable) {
                        copyOnWrite();
                        ((Native) this.instance).u(iterable);
                        return this;
                    }

                    public c addApi(APIFramework aPIFramework) {
                        copyOnWrite();
                        ((Native) this.instance).v(aPIFramework);
                        return this;
                    }

                    public c addBattr(CreativeAttribute creativeAttribute) {
                        copyOnWrite();
                        ((Native) this.instance).w(creativeAttribute);
                        return this;
                    }

                    public c clearApi() {
                        copyOnWrite();
                        ((Native) this.instance).x();
                        return this;
                    }

                    public c clearBattr() {
                        copyOnWrite();
                        ((Native) this.instance).y();
                        return this;
                    }

                    public c clearRequest() {
                        copyOnWrite();
                        ((Native) this.instance).z();
                        return this;
                    }

                    public c clearRequestNative() {
                        copyOnWrite();
                        ((Native) this.instance).A();
                        return this;
                    }

                    public c clearRequestOneof() {
                        copyOnWrite();
                        ((Native) this.instance).B();
                        return this;
                    }

                    public c clearVer() {
                        copyOnWrite();
                        ((Native) this.instance).C();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public APIFramework getApi(int i10) {
                        return ((Native) this.instance).getApi(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public int getApiCount() {
                        return ((Native) this.instance).getApiCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public List<APIFramework> getApiList() {
                        return ((Native) this.instance).getApiList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public CreativeAttribute getBattr(int i10) {
                        return ((Native) this.instance).getBattr(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public int getBattrCount() {
                        return ((Native) this.instance).getBattrCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public List<CreativeAttribute> getBattrList() {
                        return ((Native) this.instance).getBattrList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public String getRequest() {
                        return ((Native) this.instance).getRequest();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public ByteString getRequestBytes() {
                        return ((Native) this.instance).getRequestBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public NativeRequest getRequestNative() {
                        return ((Native) this.instance).getRequestNative();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public RequestOneofCase getRequestOneofCase() {
                        return ((Native) this.instance).getRequestOneofCase();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public String getVer() {
                        return ((Native) this.instance).getVer();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public ByteString getVerBytes() {
                        return ((Native) this.instance).getVerBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public boolean hasRequest() {
                        return ((Native) this.instance).hasRequest();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public boolean hasRequestNative() {
                        return ((Native) this.instance).hasRequestNative();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                    public boolean hasVer() {
                        return ((Native) this.instance).hasVer();
                    }

                    public c mergeRequestNative(NativeRequest nativeRequest) {
                        copyOnWrite();
                        ((Native) this.instance).F(nativeRequest);
                        return this;
                    }

                    public c setApi(int i10, APIFramework aPIFramework) {
                        copyOnWrite();
                        ((Native) this.instance).G(i10, aPIFramework);
                        return this;
                    }

                    public c setBattr(int i10, CreativeAttribute creativeAttribute) {
                        copyOnWrite();
                        ((Native) this.instance).H(i10, creativeAttribute);
                        return this;
                    }

                    public c setRequest(String str) {
                        copyOnWrite();
                        ((Native) this.instance).I(str);
                        return this;
                    }

                    public c setRequestBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Native) this.instance).J(byteString);
                        return this;
                    }

                    public c setRequestNative(NativeRequest nativeRequest) {
                        copyOnWrite();
                        ((Native) this.instance).K(nativeRequest);
                        return this;
                    }

                    public c setVer(String str) {
                        copyOnWrite();
                        ((Native) this.instance).L(str);
                        return this;
                    }

                    public c setVerBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Native) this.instance).M(byteString);
                        return this;
                    }

                    private c() {
                        super(Native.DEFAULT_INSTANCE);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public c setRequestNative(NativeRequest.b bVar) {
                        copyOnWrite();
                        ((Native) this.instance).K((NativeRequest) bVar.build());
                        return this;
                    }
                }

                public interface d extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                    NativeRequest.Asset getAssets(int i10);

                    int getAssetsCount();

                    List<NativeRequest.Asset> getAssetsList();

                    boolean getAurlsupport();

                    NativeRequest.ContextType getContext();

                    NativeRequest.ContextSubtype getContextsubtype();

                    boolean getDurlsupport();

                    NativeRequest.EventTrackers getEventtrackers(int i10);

                    int getEventtrackersCount();

                    List<NativeRequest.EventTrackers> getEventtrackersList();

                    int getPlcmtcnt();

                    NativeRequest.PlacementType getPlcmttype();

                    boolean getPrivacy();

                    int getSeq();

                    String getVer();

                    ByteString getVerBytes();

                    boolean hasAurlsupport();

                    boolean hasContext();

                    boolean hasContextsubtype();

                    boolean hasDurlsupport();

                    boolean hasPlcmtcnt();

                    boolean hasPlcmttype();

                    boolean hasPrivacy();

                    boolean hasSeq();

                    boolean hasVer();
                }

                static {
                    Native r02 = new Native();
                    DEFAULT_INSTANCE = r02;
                    GeneratedMessageLite.registerDefaultInstance(Native.class, r02);
                }

                private Native() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void A() {
                    if (this.requestOneofCase_ == 50) {
                        this.requestOneofCase_ = 0;
                        this.requestOneof_ = null;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void B() {
                    this.requestOneofCase_ = 0;
                    this.requestOneof_ = null;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void C() {
                    this.bitField0_ &= -5;
                    this.ver_ = getDefaultInstance().getVer();
                }

                private void D() {
                    Internal.IntList intList = this.api_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.api_ = GeneratedMessageLite.mutableCopy(intList);
                }

                private void E() {
                    Internal.IntList intList = this.battr_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.battr_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                public void F(NativeRequest nativeRequest) {
                    nativeRequest.getClass();
                    if (this.requestOneofCase_ != 50 || this.requestOneof_ == NativeRequest.getDefaultInstance()) {
                        this.requestOneof_ = nativeRequest;
                    } else {
                        this.requestOneof_ = ((NativeRequest.b) NativeRequest.newBuilder((NativeRequest) this.requestOneof_).mergeFrom(nativeRequest)).buildPartial();
                    }
                    this.requestOneofCase_ = 50;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void G(int i10, APIFramework aPIFramework) {
                    aPIFramework.getClass();
                    D();
                    this.api_.setInt(i10, aPIFramework.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void H(int i10, CreativeAttribute creativeAttribute) {
                    creativeAttribute.getClass();
                    E();
                    this.battr_.setInt(i10, creativeAttribute.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void I(String str) {
                    str.getClass();
                    this.requestOneofCase_ = 1;
                    this.requestOneof_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void J(ByteString byteString) {
                    this.requestOneof_ = byteString.toStringUtf8();
                    this.requestOneofCase_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void K(NativeRequest nativeRequest) {
                    nativeRequest.getClass();
                    this.requestOneof_ = nativeRequest;
                    this.requestOneofCase_ = 50;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void L(String str) {
                    str.getClass();
                    this.bitField0_ |= 4;
                    this.ver_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void M(ByteString byteString) {
                    this.ver_ = byteString.toStringUtf8();
                    this.bitField0_ |= 4;
                }

                public static Native getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static c newBuilder() {
                    return (c) DEFAULT_INSTANCE.createBuilder();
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
                public void t(Iterable iterable) {
                    D();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.api_.addInt(((APIFramework) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void u(Iterable iterable) {
                    E();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.battr_.addInt(((CreativeAttribute) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void v(APIFramework aPIFramework) {
                    aPIFramework.getClass();
                    D();
                    this.api_.addInt(aPIFramework.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void w(CreativeAttribute creativeAttribute) {
                    creativeAttribute.getClass();
                    E();
                    this.battr_.addInt(creativeAttribute.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void x() {
                    this.api_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void y() {
                    this.battr_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void z() {
                    if (this.requestOneofCase_ == 1) {
                        this.requestOneofCase_ = 0;
                        this.requestOneof_ = null;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Native();
                        case 2:
                            return new c();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0001\u0001\u00012\u0005\u0000\u0002\u0001\u0001ျ\u0000\u0002ဈ\u0002\u0003,\u0004,2ᐼ\u0000", new Object[]{"requestOneof_", "requestOneofCase_", "bitField0_", "ver_", "api_", APIFramework.internalGetVerifier(), "battr_", CreativeAttribute.internalGetVerifier(), NativeRequest.class});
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
                            return Byte.valueOf(this.memoizedIsInitialized);
                        case 7:
                            this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public APIFramework getApi(int i10) {
                    APIFramework aPIFrameworkForNumber = APIFramework.forNumber(this.api_.getInt(i10));
                    return aPIFrameworkForNumber == null ? APIFramework.VPAID_1 : aPIFrameworkForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public int getApiCount() {
                    return this.api_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public List<APIFramework> getApiList() {
                    return new Internal.ListAdapter(this.api_, api_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public CreativeAttribute getBattr(int i10) {
                    CreativeAttribute creativeAttributeForNumber = CreativeAttribute.forNumber(this.battr_.getInt(i10));
                    return creativeAttributeForNumber == null ? CreativeAttribute.AUDIO_AUTO_PLAY : creativeAttributeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public int getBattrCount() {
                    return this.battr_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public List<CreativeAttribute> getBattrList() {
                    return new Internal.ListAdapter(this.battr_, battr_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public String getRequest() {
                    return this.requestOneofCase_ == 1 ? (String) this.requestOneof_ : "";
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public ByteString getRequestBytes() {
                    return ByteString.copyFromUtf8(this.requestOneofCase_ == 1 ? (String) this.requestOneof_ : "");
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public NativeRequest getRequestNative() {
                    return this.requestOneofCase_ == 50 ? (NativeRequest) this.requestOneof_ : NativeRequest.getDefaultInstance();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public RequestOneofCase getRequestOneofCase() {
                    return RequestOneofCase.forNumber(this.requestOneofCase_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public String getVer() {
                    return this.ver_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public ByteString getVerBytes() {
                    return ByteString.copyFromUtf8(this.ver_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public boolean hasRequest() {
                    return this.requestOneofCase_ == 1;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public boolean hasRequestNative() {
                    return this.requestOneofCase_ == 50;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.e
                public boolean hasVer() {
                    return (this.bitField0_ & 4) != 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static c newBuilder(Native r12) {
                    return (c) DEFAULT_INSTANCE.createBuilder(r12);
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

            public static final class Pmp extends GeneratedMessageLite.ExtendableMessage<Pmp, a> implements f {
                public static final int DEALS_FIELD_NUMBER = 2;
                private static final Pmp DEFAULT_INSTANCE;
                private static volatile Parser<Pmp> PARSER = null;
                public static final int PRIVATE_AUCTION_FIELD_NUMBER = 1;
                private int bitField0_;
                private boolean privateAuction_;
                private byte memoizedIsInitialized = 2;
                private Internal.ProtobufList<Deal> deals_ = GeneratedMessageLite.emptyProtobufList();

                public static final class Deal extends GeneratedMessageLite.ExtendableMessage<Deal, a> implements b {
                    public static final int AT_FIELD_NUMBER = 6;
                    public static final int BIDFLOORCUR_FIELD_NUMBER = 3;
                    public static final int BIDFLOOR_FIELD_NUMBER = 2;
                    private static final Deal DEFAULT_INSTANCE;
                    public static final int ID_FIELD_NUMBER = 1;
                    private static volatile Parser<Deal> PARSER = null;
                    public static final int WADOMAIN_FIELD_NUMBER = 5;
                    public static final int WSEAT_FIELD_NUMBER = 4;
                    private double bidfloor_;
                    private int bitField0_;
                    private byte memoizedIsInitialized = 2;
                    private String id_ = "";
                    private String bidfloorcur_ = "USD";
                    private Internal.ProtobufList<String> wseat_ = GeneratedMessageLite.emptyProtobufList();
                    private Internal.ProtobufList<String> wadomain_ = GeneratedMessageLite.emptyProtobufList();
                    private int at_ = 1;

                    public enum AuctionType implements Internal.EnumLite {
                        FIRST_PRICE(1),
                        SECOND_PRICE(2),
                        FIXED_PRICE(3);


                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        private static final Internal.EnumLiteMap f47445e = new a();
                        private final int value;

                        class a implements Internal.EnumLiteMap {
                            a() {
                            }

                            @Override // com.google.protobuf.Internal.EnumLiteMap
                            public AuctionType findValueByNumber(int i10) {
                                return AuctionType.forNumber(i10);
                            }
                        }

                        private static final class b implements Internal.EnumVerifier {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            static final Internal.EnumVerifier f47447a = new b();

                            private b() {
                            }

                            @Override // com.google.protobuf.Internal.EnumVerifier
                            public boolean isInRange(int i10) {
                                return AuctionType.forNumber(i10) != null;
                            }
                        }

                        AuctionType(int i10) {
                            this.value = i10;
                        }

                        public static AuctionType forNumber(int i10) {
                            if (i10 == 1) {
                                return FIRST_PRICE;
                            }
                            if (i10 == 2) {
                                return SECOND_PRICE;
                            }
                            if (i10 != 3) {
                                return null;
                            }
                            return FIXED_PRICE;
                        }

                        public static Internal.EnumLiteMap<AuctionType> internalGetValueMap() {
                            return f47445e;
                        }

                        public static Internal.EnumVerifier internalGetVerifier() {
                            return b.f47447a;
                        }

                        @Override // com.google.protobuf.Internal.EnumLite
                        public final int getNumber() {
                            return this.value;
                        }

                        @Deprecated
                        public static AuctionType valueOf(int i10) {
                            return forNumber(i10);
                        }
                    }

                    public static final class a extends GeneratedMessageLite.ExtendableBuilder implements b {
                        public a addAllWadomain(Iterable<String> iterable) {
                            copyOnWrite();
                            ((Deal) this.instance).v(iterable);
                            return this;
                        }

                        public a addAllWseat(Iterable<String> iterable) {
                            copyOnWrite();
                            ((Deal) this.instance).w(iterable);
                            return this;
                        }

                        public a addWadomain(String str) {
                            copyOnWrite();
                            ((Deal) this.instance).x(str);
                            return this;
                        }

                        public a addWadomainBytes(ByteString byteString) {
                            copyOnWrite();
                            ((Deal) this.instance).y(byteString);
                            return this;
                        }

                        public a addWseat(String str) {
                            copyOnWrite();
                            ((Deal) this.instance).z(str);
                            return this;
                        }

                        public a addWseatBytes(ByteString byteString) {
                            copyOnWrite();
                            ((Deal) this.instance).A(byteString);
                            return this;
                        }

                        public a clearAt() {
                            copyOnWrite();
                            ((Deal) this.instance).clearAt();
                            return this;
                        }

                        public a clearBidfloor() {
                            copyOnWrite();
                            ((Deal) this.instance).B();
                            return this;
                        }

                        public a clearBidfloorcur() {
                            copyOnWrite();
                            ((Deal) this.instance).C();
                            return this;
                        }

                        public a clearId() {
                            copyOnWrite();
                            ((Deal) this.instance).D();
                            return this;
                        }

                        public a clearWadomain() {
                            copyOnWrite();
                            ((Deal) this.instance).E();
                            return this;
                        }

                        public a clearWseat() {
                            copyOnWrite();
                            ((Deal) this.instance).F();
                            return this;
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public AuctionType getAt() {
                            return ((Deal) this.instance).getAt();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public double getBidfloor() {
                            return ((Deal) this.instance).getBidfloor();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public String getBidfloorcur() {
                            return ((Deal) this.instance).getBidfloorcur();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public ByteString getBidfloorcurBytes() {
                            return ((Deal) this.instance).getBidfloorcurBytes();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public String getId() {
                            return ((Deal) this.instance).getId();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public ByteString getIdBytes() {
                            return ((Deal) this.instance).getIdBytes();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public String getWadomain(int i10) {
                            return ((Deal) this.instance).getWadomain(i10);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public ByteString getWadomainBytes(int i10) {
                            return ((Deal) this.instance).getWadomainBytes(i10);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public int getWadomainCount() {
                            return ((Deal) this.instance).getWadomainCount();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public List<String> getWadomainList() {
                            return Collections.unmodifiableList(((Deal) this.instance).getWadomainList());
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public String getWseat(int i10) {
                            return ((Deal) this.instance).getWseat(i10);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public ByteString getWseatBytes(int i10) {
                            return ((Deal) this.instance).getWseatBytes(i10);
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public int getWseatCount() {
                            return ((Deal) this.instance).getWseatCount();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public List<String> getWseatList() {
                            return Collections.unmodifiableList(((Deal) this.instance).getWseatList());
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public boolean hasAt() {
                            return ((Deal) this.instance).hasAt();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public boolean hasBidfloor() {
                            return ((Deal) this.instance).hasBidfloor();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public boolean hasBidfloorcur() {
                            return ((Deal) this.instance).hasBidfloorcur();
                        }

                        @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                        public boolean hasId() {
                            return ((Deal) this.instance).hasId();
                        }

                        public a setAt(AuctionType auctionType) {
                            copyOnWrite();
                            ((Deal) this.instance).I(auctionType);
                            return this;
                        }

                        public a setBidfloor(double d10) {
                            copyOnWrite();
                            ((Deal) this.instance).J(d10);
                            return this;
                        }

                        public a setBidfloorcur(String str) {
                            copyOnWrite();
                            ((Deal) this.instance).K(str);
                            return this;
                        }

                        public a setBidfloorcurBytes(ByteString byteString) {
                            copyOnWrite();
                            ((Deal) this.instance).L(byteString);
                            return this;
                        }

                        public a setId(String str) {
                            copyOnWrite();
                            ((Deal) this.instance).M(str);
                            return this;
                        }

                        public a setIdBytes(ByteString byteString) {
                            copyOnWrite();
                            ((Deal) this.instance).N(byteString);
                            return this;
                        }

                        public a setWadomain(int i10, String str) {
                            copyOnWrite();
                            ((Deal) this.instance).O(i10, str);
                            return this;
                        }

                        public a setWseat(int i10, String str) {
                            copyOnWrite();
                            ((Deal) this.instance).P(i10, str);
                            return this;
                        }

                        private a() {
                            super(Deal.DEFAULT_INSTANCE);
                        }
                    }

                    static {
                        Deal deal = new Deal();
                        DEFAULT_INSTANCE = deal;
                        GeneratedMessageLite.registerDefaultInstance(Deal.class, deal);
                    }

                    private Deal() {
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void A(ByteString byteString) {
                        H();
                        this.wseat_.add(byteString.toStringUtf8());
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void B() {
                        this.bitField0_ &= -3;
                        this.bidfloor_ = 0.0d;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void C() {
                        this.bitField0_ &= -5;
                        this.bidfloorcur_ = getDefaultInstance().getBidfloorcur();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void D() {
                        this.bitField0_ &= -2;
                        this.id_ = getDefaultInstance().getId();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void E() {
                        this.wadomain_ = GeneratedMessageLite.emptyProtobufList();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void F() {
                        this.wseat_ = GeneratedMessageLite.emptyProtobufList();
                    }

                    private void G() {
                        Internal.ProtobufList<String> protobufList = this.wadomain_;
                        if (protobufList.isModifiable()) {
                            return;
                        }
                        this.wadomain_ = GeneratedMessageLite.mutableCopy(protobufList);
                    }

                    private void H() {
                        Internal.ProtobufList<String> protobufList = this.wseat_;
                        if (protobufList.isModifiable()) {
                            return;
                        }
                        this.wseat_ = GeneratedMessageLite.mutableCopy(protobufList);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void I(AuctionType auctionType) {
                        this.at_ = auctionType.getNumber();
                        this.bitField0_ |= 8;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void J(double d10) {
                        this.bitField0_ |= 2;
                        this.bidfloor_ = d10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void K(String str) {
                        str.getClass();
                        this.bitField0_ |= 4;
                        this.bidfloorcur_ = str;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void L(ByteString byteString) {
                        this.bidfloorcur_ = byteString.toStringUtf8();
                        this.bitField0_ |= 4;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void M(String str) {
                        str.getClass();
                        this.bitField0_ |= 1;
                        this.id_ = str;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void N(ByteString byteString) {
                        this.id_ = byteString.toStringUtf8();
                        this.bitField0_ |= 1;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void O(int i10, String str) {
                        str.getClass();
                        G();
                        this.wadomain_.set(i10, str);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void P(int i10, String str) {
                        str.getClass();
                        H();
                        this.wseat_.set(i10, str);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void clearAt() {
                        this.bitField0_ &= -9;
                        this.at_ = 1;
                    }

                    public static Deal getDefaultInstance() {
                        return DEFAULT_INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static a newBuilder() {
                        return (a) DEFAULT_INSTANCE.createBuilder();
                    }

                    public static Deal parseDelimitedFrom(InputStream inputStream) throws IOException {
                        return (Deal) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                    }

                    public static Deal parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                    }

                    public static Parser<Deal> parser() {
                        return DEFAULT_INSTANCE.getParserForType();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void v(Iterable iterable) {
                        G();
                        AbstractMessageLite.addAll(iterable, (List) this.wadomain_);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void w(Iterable iterable) {
                        H();
                        AbstractMessageLite.addAll(iterable, (List) this.wseat_);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void x(String str) {
                        str.getClass();
                        G();
                        this.wadomain_.add(str);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void y(ByteString byteString) {
                        G();
                        this.wadomain_.add(byteString.toStringUtf8());
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public void z(String str) {
                        str.getClass();
                        H();
                        this.wseat_.add(str);
                    }

                    @Override // com.google.protobuf.GeneratedMessageLite
                    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                        switch (a.f47515a[methodToInvoke.ordinal()]) {
                            case 1:
                                return new Deal();
                            case 2:
                                return new a();
                            case 3:
                                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0001\u0001ᔈ\u0000\u0002က\u0001\u0003ဈ\u0002\u0004\u001a\u0005\u001a\u0006ဌ\u0003", new Object[]{"bitField0_", "id_", "bidfloor_", "bidfloorcur_", "wseat_", "wadomain_", "at_", AuctionType.internalGetVerifier()});
                            case 4:
                                return DEFAULT_INSTANCE;
                            case 5:
                                Parser<Deal> defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    synchronized (Deal.class) {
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
                                return Byte.valueOf(this.memoizedIsInitialized);
                            case 7:
                                this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                                return null;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public AuctionType getAt() {
                        AuctionType auctionTypeForNumber = AuctionType.forNumber(this.at_);
                        return auctionTypeForNumber == null ? AuctionType.FIRST_PRICE : auctionTypeForNumber;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public double getBidfloor() {
                        return this.bidfloor_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public String getBidfloorcur() {
                        return this.bidfloorcur_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public ByteString getBidfloorcurBytes() {
                        return ByteString.copyFromUtf8(this.bidfloorcur_);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public String getId() {
                        return this.id_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public ByteString getIdBytes() {
                        return ByteString.copyFromUtf8(this.id_);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public String getWadomain(int i10) {
                        return this.wadomain_.get(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public ByteString getWadomainBytes(int i10) {
                        return ByteString.copyFromUtf8(this.wadomain_.get(i10));
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public int getWadomainCount() {
                        return this.wadomain_.size();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public List<String> getWadomainList() {
                        return this.wadomain_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public String getWseat(int i10) {
                        return this.wseat_.get(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public ByteString getWseatBytes(int i10) {
                        return ByteString.copyFromUtf8(this.wseat_.get(i10));
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public int getWseatCount() {
                        return this.wseat_.size();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public List<String> getWseatList() {
                        return this.wseat_;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public boolean hasAt() {
                        return (this.bitField0_ & 8) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public boolean hasBidfloor() {
                        return (this.bitField0_ & 2) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public boolean hasBidfloorcur() {
                        return (this.bitField0_ & 4) != 0;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.Pmp.b
                    public boolean hasId() {
                        return (this.bitField0_ & 1) != 0;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static a newBuilder(Deal deal) {
                        return (a) DEFAULT_INSTANCE.createBuilder(deal);
                    }

                    public static Deal parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (Deal) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                    }

                    public static Deal parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                    }

                    public static Deal parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                    }

                    public static Deal parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                    }

                    public static Deal parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                    }

                    public static Deal parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                    }

                    public static Deal parseFrom(InputStream inputStream) throws IOException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                    }

                    public static Deal parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                    }

                    public static Deal parseFrom(CodedInputStream codedInputStream) throws IOException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                    }

                    public static Deal parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        return (Deal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                    }
                }

                public static final class a extends GeneratedMessageLite.ExtendableBuilder implements f {
                    public a addAllDeals(Iterable<? extends Deal> iterable) {
                        copyOnWrite();
                        ((Pmp) this.instance).j(iterable);
                        return this;
                    }

                    public a addDeals(Deal deal) {
                        copyOnWrite();
                        ((Pmp) this.instance).l(deal);
                        return this;
                    }

                    public a clearDeals() {
                        copyOnWrite();
                        ((Pmp) this.instance).m();
                        return this;
                    }

                    public a clearPrivateAuction() {
                        copyOnWrite();
                        ((Pmp) this.instance).n();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                    public Deal getDeals(int i10) {
                        return ((Pmp) this.instance).getDeals(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                    public int getDealsCount() {
                        return ((Pmp) this.instance).getDealsCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                    public List<Deal> getDealsList() {
                        return Collections.unmodifiableList(((Pmp) this.instance).getDealsList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                    public boolean getPrivateAuction() {
                        return ((Pmp) this.instance).getPrivateAuction();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                    public boolean hasPrivateAuction() {
                        return ((Pmp) this.instance).hasPrivateAuction();
                    }

                    public a removeDeals(int i10) {
                        copyOnWrite();
                        ((Pmp) this.instance).p(i10);
                        return this;
                    }

                    public a setDeals(int i10, Deal deal) {
                        copyOnWrite();
                        ((Pmp) this.instance).q(i10, deal);
                        return this;
                    }

                    public a setPrivateAuction(boolean z10) {
                        copyOnWrite();
                        ((Pmp) this.instance).r(z10);
                        return this;
                    }

                    private a() {
                        super(Pmp.DEFAULT_INSTANCE);
                    }

                    public a addDeals(int i10, Deal deal) {
                        copyOnWrite();
                        ((Pmp) this.instance).k(i10, deal);
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public a setDeals(int i10, Deal.a aVar) {
                        copyOnWrite();
                        ((Pmp) this.instance).q(i10, (Deal) aVar.build());
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public a addDeals(Deal.a aVar) {
                        copyOnWrite();
                        ((Pmp) this.instance).l((Deal) aVar.build());
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public a addDeals(int i10, Deal.a aVar) {
                        copyOnWrite();
                        ((Pmp) this.instance).k(i10, (Deal) aVar.build());
                        return this;
                    }
                }

                public interface b extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                    Deal.AuctionType getAt();

                    double getBidfloor();

                    String getBidfloorcur();

                    ByteString getBidfloorcurBytes();

                    String getId();

                    ByteString getIdBytes();

                    String getWadomain(int i10);

                    ByteString getWadomainBytes(int i10);

                    int getWadomainCount();

                    List<String> getWadomainList();

                    String getWseat(int i10);

                    ByteString getWseatBytes(int i10);

                    int getWseatCount();

                    List<String> getWseatList();

                    boolean hasAt();

                    boolean hasBidfloor();

                    boolean hasBidfloorcur();

                    boolean hasId();
                }

                static {
                    Pmp pmp = new Pmp();
                    DEFAULT_INSTANCE = pmp;
                    GeneratedMessageLite.registerDefaultInstance(Pmp.class, pmp);
                }

                private Pmp() {
                }

                public static Pmp getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void j(Iterable iterable) {
                    o();
                    AbstractMessageLite.addAll(iterable, (List) this.deals_);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void k(int i10, Deal deal) {
                    deal.getClass();
                    o();
                    this.deals_.add(i10, deal);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void l(Deal deal) {
                    deal.getClass();
                    o();
                    this.deals_.add(deal);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void m() {
                    this.deals_ = GeneratedMessageLite.emptyProtobufList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void n() {
                    this.bitField0_ &= -2;
                    this.privateAuction_ = false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                private void o() {
                    Internal.ProtobufList<Deal> protobufList = this.deals_;
                    if (protobufList.isModifiable()) {
                        return;
                    }
                    this.deals_ = GeneratedMessageLite.mutableCopy(protobufList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void p(int i10) {
                    o();
                    this.deals_.remove(i10);
                }

                public static Pmp parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Pmp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Pmp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Pmp> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void q(int i10, Deal deal) {
                    deal.getClass();
                    o();
                    this.deals_.set(i10, deal);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void r(boolean z10) {
                    this.bitField0_ |= 1;
                    this.privateAuction_ = z10;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Pmp();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0001\u0001ဇ\u0000\u0002Л", new Object[]{"bitField0_", "privateAuction_", "deals_", Deal.class});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Pmp> defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                synchronized (Pmp.class) {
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
                            return Byte.valueOf(this.memoizedIsInitialized);
                        case 7:
                            this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                public Deal getDeals(int i10) {
                    return this.deals_.get(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                public int getDealsCount() {
                    return this.deals_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                public List<Deal> getDealsList() {
                    return this.deals_;
                }

                public b getDealsOrBuilder(int i10) {
                    return this.deals_.get(i10);
                }

                public List<? extends b> getDealsOrBuilderList() {
                    return this.deals_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                public boolean getPrivateAuction() {
                    return this.privateAuction_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.f
                public boolean hasPrivateAuction() {
                    return (this.bitField0_ & 1) != 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static a newBuilder(Pmp pmp) {
                    return (a) DEFAULT_INSTANCE.createBuilder(pmp);
                }

                public static Pmp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Pmp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Pmp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Pmp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Pmp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Pmp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Pmp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Pmp parseFrom(InputStream inputStream) throws IOException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Pmp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Pmp parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Pmp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Pmp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public enum PodSequence implements Internal.EnumLite {
                POD_SEQUENCE_ANY(0),
                POD_SEQUENCE_LAST(-1),
                POD_SEQUENCE_FIRST(1);


                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47451e = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public PodSequence findValueByNumber(int i10) {
                        return PodSequence.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47453a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return PodSequence.forNumber(i10) != null;
                    }
                }

                PodSequence(int i10) {
                    this.value = i10;
                }

                public static PodSequence forNumber(int i10) {
                    if (i10 == -1) {
                        return POD_SEQUENCE_LAST;
                    }
                    if (i10 == 0) {
                        return POD_SEQUENCE_ANY;
                    }
                    if (i10 != 1) {
                        return null;
                    }
                    return POD_SEQUENCE_FIRST;
                }

                public static Internal.EnumLiteMap<PodSequence> internalGetValueMap() {
                    return f47451e;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47453a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static PodSequence valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public enum Protocol implements Internal.EnumLite {
                VAST_1_0(1),
                VAST_2_0(2),
                VAST_3_0(3),
                VAST_1_0_WRAPPER(4),
                VAST_2_0_WRAPPER(5),
                VAST_3_0_WRAPPER(6),
                VAST_4_0(7),
                VAST_4_0_WRAPPER(8),
                DAAST_1_0(9),
                DAAST_1_0_WRAPPER(10),
                VAST_4_1(11),
                VAST_4_1_WRAPPER(12),
                VAST_4_2(13),
                VAST_4_2_WRAPPER(14);


                /* JADX INFO: renamed from: p, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47468p = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public Protocol findValueByNumber(int i10) {
                        return Protocol.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47470a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return Protocol.forNumber(i10) != null;
                    }
                }

                Protocol(int i10) {
                    this.value = i10;
                }

                public static Protocol forNumber(int i10) {
                    switch (i10) {
                        case 1:
                            return VAST_1_0;
                        case 2:
                            return VAST_2_0;
                        case 3:
                            return VAST_3_0;
                        case 4:
                            return VAST_1_0_WRAPPER;
                        case 5:
                            return VAST_2_0_WRAPPER;
                        case 6:
                            return VAST_3_0_WRAPPER;
                        case 7:
                            return VAST_4_0;
                        case 8:
                            return VAST_4_0_WRAPPER;
                        case 9:
                            return DAAST_1_0;
                        case 10:
                            return DAAST_1_0_WRAPPER;
                        case 11:
                            return VAST_4_1;
                        case 12:
                            return VAST_4_1_WRAPPER;
                        case 13:
                            return VAST_4_2;
                        case 14:
                            return VAST_4_2_WRAPPER;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumLiteMap<Protocol> internalGetValueMap() {
                    return f47468p;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47470a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static Protocol valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public enum ServerSideAdInsertionType implements Internal.EnumLite {
                SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN(0),
                CLIENT_SIDE_ONLY(1),
                SERVER_SIDE_STITCHED_CLIENT_TRACKER(2),
                SERVER_SIDE_ONLY(3);


                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47475f = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public ServerSideAdInsertionType findValueByNumber(int i10) {
                        return ServerSideAdInsertionType.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47477a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return ServerSideAdInsertionType.forNumber(i10) != null;
                    }
                }

                ServerSideAdInsertionType(int i10) {
                    this.value = i10;
                }

                public static ServerSideAdInsertionType forNumber(int i10) {
                    if (i10 == 0) {
                        return SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN;
                    }
                    if (i10 == 1) {
                        return CLIENT_SIDE_ONLY;
                    }
                    if (i10 == 2) {
                        return SERVER_SIDE_STITCHED_CLIENT_TRACKER;
                    }
                    if (i10 != 3) {
                        return null;
                    }
                    return SERVER_SIDE_ONLY;
                }

                public static Internal.EnumLiteMap<ServerSideAdInsertionType> internalGetValueMap() {
                    return f47475f;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47477a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static ServerSideAdInsertionType valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public enum SlotPositionInPod implements Internal.EnumLite {
                SLOT_POSITION_POD_ANY(0),
                SLOT_POSITION_POD_LAST(-1),
                SLOT_POSITION_POD_FIRST(1),
                SLOT_POSITION_POD_FIRST_OR_LAST(2);


                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47482f = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public SlotPositionInPod findValueByNumber(int i10) {
                        return SlotPositionInPod.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47484a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return SlotPositionInPod.forNumber(i10) != null;
                    }
                }

                SlotPositionInPod(int i10) {
                    this.value = i10;
                }

                public static SlotPositionInPod forNumber(int i10) {
                    if (i10 == -1) {
                        return SLOT_POSITION_POD_LAST;
                    }
                    if (i10 == 0) {
                        return SLOT_POSITION_POD_ANY;
                    }
                    if (i10 == 1) {
                        return SLOT_POSITION_POD_FIRST;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return SLOT_POSITION_POD_FIRST_OR_LAST;
                }

                public static Internal.EnumLiteMap<SlotPositionInPod> internalGetValueMap() {
                    return f47482f;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47484a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }

                @Deprecated
                public static SlotPositionInPod valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public static final class Video extends GeneratedMessageLite.ExtendableMessage<Video, g> implements g {
                public static final int API_FIELD_NUMBER = 19;
                public static final int BATTR_FIELD_NUMBER = 10;
                public static final int BOXINGALLOWED_FIELD_NUMBER = 14;
                public static final int COMPANIONAD_FIELD_NUMBER = 18;
                public static final int COMPANIONTYPE_FIELD_NUMBER = 20;
                private static final Video DEFAULT_INSTANCE;
                public static final int DELIVERY_FIELD_NUMBER = 16;
                public static final int H_FIELD_NUMBER = 7;
                public static final int LINEARITY_FIELD_NUMBER = 2;
                public static final int MAXBITRATE_FIELD_NUMBER = 13;
                public static final int MAXDURATION_FIELD_NUMBER = 4;
                public static final int MAXEXTENDED_FIELD_NUMBER = 11;
                public static final int MAXSEQ_FIELD_NUMBER = 28;
                public static final int MIMES_FIELD_NUMBER = 1;
                public static final int MINBITRATE_FIELD_NUMBER = 12;
                public static final int MINCPMPERSEC_FIELD_NUMBER = 34;
                public static final int MINDURATION_FIELD_NUMBER = 3;
                private static volatile Parser<Video> PARSER = null;
                public static final int PLACEMENT_FIELD_NUMBER = 26;
                public static final int PLAYBACKEND_FIELD_NUMBER = 27;
                public static final int PLAYBACKMETHOD_FIELD_NUMBER = 15;
                public static final int PODDUR_FIELD_NUMBER = 29;
                public static final int PODID_FIELD_NUMBER = 30;
                public static final int PODSEQ_FIELD_NUMBER = 31;
                public static final int POS_FIELD_NUMBER = 17;
                public static final int PROTOCOLS_FIELD_NUMBER = 21;
                public static final int PROTOCOL_FIELD_NUMBER = 5;
                public static final int RQDDURS_FIELD_NUMBER = 32;
                public static final int SEQUENCE_FIELD_NUMBER = 9;
                public static final int SKIPAFTER_FIELD_NUMBER = 25;
                public static final int SKIPMIN_FIELD_NUMBER = 24;
                public static final int SKIP_FIELD_NUMBER = 23;
                public static final int SLOTINPOD_FIELD_NUMBER = 33;
                public static final int STARTDELAY_FIELD_NUMBER = 8;
                public static final int W_FIELD_NUMBER = 6;
                private int apiMemoizedSerializedSize;
                private int battrMemoizedSerializedSize;
                private int bitField0_;
                private int companiontypeMemoizedSerializedSize;
                private int deliveryMemoizedSerializedSize;
                private int h_;
                private int maxbitrate_;
                private int maxduration_;
                private int maxextended_;
                private int maxseq_;
                private int minbitrate_;
                private double mincpmpersec_;
                private int minduration_;
                private int placement_;
                private int playbackmethodMemoizedSerializedSize;
                private int poddur_;
                private int podseq_;
                private int pos_;
                private int protocolsMemoizedSerializedSize;
                private boolean skip_;
                private int skipafter_;
                private int skipmin_;
                private int slotinpod_;
                private int startdelay_;
                private int w_;
                private static final Internal.ListAdapter.Converter<Integer, Protocol> protocols_converter_ = new a();
                private static final Internal.ListAdapter.Converter<Integer, CreativeAttribute> battr_converter_ = new b();
                private static final Internal.ListAdapter.Converter<Integer, PlaybackMethod> playbackmethod_converter_ = new c();
                private static final Internal.ListAdapter.Converter<Integer, ContentDeliveryMethod> delivery_converter_ = new d();
                private static final Internal.ListAdapter.Converter<Integer, APIFramework> api_converter_ = new e();
                private static final Internal.ListAdapter.Converter<Integer, CompanionType> companiontype_converter_ = new f();
                private int rqddursMemoizedSerializedSize = -1;
                private byte memoizedIsInitialized = 2;
                private Internal.ProtobufList<String> mimes_ = GeneratedMessageLite.emptyProtobufList();
                private Internal.IntList protocols_ = GeneratedMessageLite.emptyIntList();
                private String podid_ = "";
                private Internal.IntList rqddurs_ = GeneratedMessageLite.emptyIntList();
                private int linearity_ = 1;
                private int sequence_ = 1;
                private Internal.IntList battr_ = GeneratedMessageLite.emptyIntList();
                private boolean boxingallowed_ = true;
                private Internal.IntList playbackmethod_ = GeneratedMessageLite.emptyIntList();
                private int playbackend_ = 1;
                private Internal.IntList delivery_ = GeneratedMessageLite.emptyIntList();
                private Internal.ProtobufList<Banner> companionad_ = GeneratedMessageLite.emptyProtobufList();
                private Internal.IntList api_ = GeneratedMessageLite.emptyIntList();
                private Internal.IntList companiontype_ = GeneratedMessageLite.emptyIntList();
                private int protocol_ = 1;

                public enum PlaybackCessationMode implements Internal.EnumLite {
                    COMPLETION_OR_USER(1),
                    LEAVING_OR_USER(2),
                    LEAVING_CONTINUES_OR_USER(3);


                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47488e = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public PlaybackCessationMode findValueByNumber(int i10) {
                            return PlaybackCessationMode.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47490a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return PlaybackCessationMode.forNumber(i10) != null;
                        }
                    }

                    PlaybackCessationMode(int i10) {
                        this.value = i10;
                    }

                    public static PlaybackCessationMode forNumber(int i10) {
                        if (i10 == 1) {
                            return COMPLETION_OR_USER;
                        }
                        if (i10 == 2) {
                            return LEAVING_OR_USER;
                        }
                        if (i10 != 3) {
                            return null;
                        }
                        return LEAVING_CONTINUES_OR_USER;
                    }

                    public static Internal.EnumLiteMap<PlaybackCessationMode> internalGetValueMap() {
                        return f47488e;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47490a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static PlaybackCessationMode valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public enum PlaybackMethod implements Internal.EnumLite {
                    AUTO_PLAY_SOUND_ON(1),
                    AUTO_PLAY_SOUND_OFF(2),
                    CLICK_TO_PLAY(3),
                    MOUSE_OVER(4),
                    ENTER_SOUND_ON(5),
                    ENTER_SOUND_OFF(6),
                    CONTINUOUS(7);


                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47498i = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public PlaybackMethod findValueByNumber(int i10) {
                            return PlaybackMethod.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47500a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return PlaybackMethod.forNumber(i10) != null;
                        }
                    }

                    PlaybackMethod(int i10) {
                        this.value = i10;
                    }

                    public static PlaybackMethod forNumber(int i10) {
                        switch (i10) {
                            case 1:
                                return AUTO_PLAY_SOUND_ON;
                            case 2:
                                return AUTO_PLAY_SOUND_OFF;
                            case 3:
                                return CLICK_TO_PLAY;
                            case 4:
                                return MOUSE_OVER;
                            case 5:
                                return ENTER_SOUND_ON;
                            case 6:
                                return ENTER_SOUND_OFF;
                            case 7:
                                return CONTINUOUS;
                            default:
                                return null;
                        }
                    }

                    public static Internal.EnumLiteMap<PlaybackMethod> internalGetValueMap() {
                        return f47498i;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47500a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static PlaybackMethod valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public enum VideoLinearity implements Internal.EnumLite {
                    LINEAR(1),
                    NON_LINEAR(2);


                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47503c = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public VideoLinearity findValueByNumber(int i10) {
                            return VideoLinearity.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47505a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return VideoLinearity.forNumber(i10) != null;
                        }
                    }

                    VideoLinearity(int i10) {
                        this.value = i10;
                    }

                    public static VideoLinearity forNumber(int i10) {
                        if (i10 == 1) {
                            return LINEAR;
                        }
                        if (i10 != 2) {
                            return null;
                        }
                        return NON_LINEAR;
                    }

                    public static Internal.EnumLiteMap<VideoLinearity> internalGetValueMap() {
                        return f47503c;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47505a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static VideoLinearity valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                public enum VideoPlacementType implements Internal.EnumLite {
                    UNDEFINED_VIDEO_PLACEMENT(0),
                    IN_STREAM_PLACEMENT(1),
                    IN_BANNER_PLACEMENT(2),
                    IN_ARTICLE_PLACEMENT(3),
                    IN_FEED_PLACEMENT(4),
                    FLOATING_PLACEMENT(5);


                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    private static final Internal.EnumLiteMap f47512h = new a();
                    private final int value;

                    class a implements Internal.EnumLiteMap {
                        a() {
                        }

                        @Override // com.google.protobuf.Internal.EnumLiteMap
                        public VideoPlacementType findValueByNumber(int i10) {
                            return VideoPlacementType.forNumber(i10);
                        }
                    }

                    private static final class b implements Internal.EnumVerifier {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        static final Internal.EnumVerifier f47514a = new b();

                        private b() {
                        }

                        @Override // com.google.protobuf.Internal.EnumVerifier
                        public boolean isInRange(int i10) {
                            return VideoPlacementType.forNumber(i10) != null;
                        }
                    }

                    VideoPlacementType(int i10) {
                        this.value = i10;
                    }

                    public static VideoPlacementType forNumber(int i10) {
                        if (i10 == 0) {
                            return UNDEFINED_VIDEO_PLACEMENT;
                        }
                        if (i10 == 1) {
                            return IN_STREAM_PLACEMENT;
                        }
                        if (i10 == 2) {
                            return IN_BANNER_PLACEMENT;
                        }
                        if (i10 == 3) {
                            return IN_ARTICLE_PLACEMENT;
                        }
                        if (i10 == 4) {
                            return IN_FEED_PLACEMENT;
                        }
                        if (i10 != 5) {
                            return null;
                        }
                        return FLOATING_PLACEMENT;
                    }

                    public static Internal.EnumLiteMap<VideoPlacementType> internalGetValueMap() {
                        return f47512h;
                    }

                    public static Internal.EnumVerifier internalGetVerifier() {
                        return b.f47514a;
                    }

                    @Override // com.google.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }

                    @Deprecated
                    public static VideoPlacementType valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                class a implements Internal.ListAdapter.Converter {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public Protocol convert(Integer num) {
                        Protocol protocolForNumber = Protocol.forNumber(num.intValue());
                        return protocolForNumber == null ? Protocol.VAST_1_0 : protocolForNumber;
                    }
                }

                class b implements Internal.ListAdapter.Converter {
                    b() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public CreativeAttribute convert(Integer num) {
                        CreativeAttribute creativeAttributeForNumber = CreativeAttribute.forNumber(num.intValue());
                        return creativeAttributeForNumber == null ? CreativeAttribute.AUDIO_AUTO_PLAY : creativeAttributeForNumber;
                    }
                }

                class c implements Internal.ListAdapter.Converter {
                    c() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public PlaybackMethod convert(Integer num) {
                        PlaybackMethod playbackMethodForNumber = PlaybackMethod.forNumber(num.intValue());
                        return playbackMethodForNumber == null ? PlaybackMethod.AUTO_PLAY_SOUND_ON : playbackMethodForNumber;
                    }
                }

                class d implements Internal.ListAdapter.Converter {
                    d() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public ContentDeliveryMethod convert(Integer num) {
                        ContentDeliveryMethod contentDeliveryMethodForNumber = ContentDeliveryMethod.forNumber(num.intValue());
                        return contentDeliveryMethodForNumber == null ? ContentDeliveryMethod.STREAMING : contentDeliveryMethodForNumber;
                    }
                }

                class e implements Internal.ListAdapter.Converter {
                    e() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public APIFramework convert(Integer num) {
                        APIFramework aPIFrameworkForNumber = APIFramework.forNumber(num.intValue());
                        return aPIFrameworkForNumber == null ? APIFramework.VPAID_1 : aPIFrameworkForNumber;
                    }
                }

                class f implements Internal.ListAdapter.Converter {
                    f() {
                    }

                    @Override // com.google.protobuf.Internal.ListAdapter.Converter
                    public CompanionType convert(Integer num) {
                        CompanionType companionTypeForNumber = CompanionType.forNumber(num.intValue());
                        return companionTypeForNumber == null ? CompanionType.STATIC : companionTypeForNumber;
                    }
                }

                public static final class g extends GeneratedMessageLite.ExtendableBuilder implements g {
                    public g addAllApi(Iterable<? extends APIFramework> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).L0(iterable);
                        return this;
                    }

                    public g addAllBattr(Iterable<? extends CreativeAttribute> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).M0(iterable);
                        return this;
                    }

                    public g addAllCompanionad(Iterable<? extends Banner> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).N0(iterable);
                        return this;
                    }

                    public g addAllCompaniontype(Iterable<? extends CompanionType> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).O0(iterable);
                        return this;
                    }

                    public g addAllDelivery(Iterable<? extends ContentDeliveryMethod> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).P0(iterable);
                        return this;
                    }

                    public g addAllMimes(Iterable<String> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).Q0(iterable);
                        return this;
                    }

                    public g addAllPlaybackmethod(Iterable<? extends PlaybackMethod> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).R0(iterable);
                        return this;
                    }

                    public g addAllProtocols(Iterable<? extends Protocol> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).S0(iterable);
                        return this;
                    }

                    public g addAllRqddurs(Iterable<? extends Integer> iterable) {
                        copyOnWrite();
                        ((Video) this.instance).T0(iterable);
                        return this;
                    }

                    public g addApi(APIFramework aPIFramework) {
                        copyOnWrite();
                        ((Video) this.instance).U0(aPIFramework);
                        return this;
                    }

                    public g addBattr(CreativeAttribute creativeAttribute) {
                        copyOnWrite();
                        ((Video) this.instance).V0(creativeAttribute);
                        return this;
                    }

                    public g addCompanionad(Banner banner) {
                        copyOnWrite();
                        ((Video) this.instance).X0(banner);
                        return this;
                    }

                    public g addCompaniontype(CompanionType companionType) {
                        copyOnWrite();
                        ((Video) this.instance).Y0(companionType);
                        return this;
                    }

                    public g addDelivery(ContentDeliveryMethod contentDeliveryMethod) {
                        copyOnWrite();
                        ((Video) this.instance).Z0(contentDeliveryMethod);
                        return this;
                    }

                    public g addMimes(String str) {
                        copyOnWrite();
                        ((Video) this.instance).a1(str);
                        return this;
                    }

                    public g addMimesBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Video) this.instance).b1(byteString);
                        return this;
                    }

                    public g addPlaybackmethod(PlaybackMethod playbackMethod) {
                        copyOnWrite();
                        ((Video) this.instance).c1(playbackMethod);
                        return this;
                    }

                    public g addProtocols(Protocol protocol) {
                        copyOnWrite();
                        ((Video) this.instance).d1(protocol);
                        return this;
                    }

                    public g addRqddurs(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).e1(i10);
                        return this;
                    }

                    public g clearApi() {
                        copyOnWrite();
                        ((Video) this.instance).f1();
                        return this;
                    }

                    public g clearBattr() {
                        copyOnWrite();
                        ((Video) this.instance).g1();
                        return this;
                    }

                    public g clearBoxingallowed() {
                        copyOnWrite();
                        ((Video) this.instance).h1();
                        return this;
                    }

                    public g clearCompanionad() {
                        copyOnWrite();
                        ((Video) this.instance).i1();
                        return this;
                    }

                    public g clearCompaniontype() {
                        copyOnWrite();
                        ((Video) this.instance).j1();
                        return this;
                    }

                    public g clearDelivery() {
                        copyOnWrite();
                        ((Video) this.instance).k1();
                        return this;
                    }

                    public g clearH() {
                        copyOnWrite();
                        ((Video) this.instance).l1();
                        return this;
                    }

                    public g clearLinearity() {
                        copyOnWrite();
                        ((Video) this.instance).m1();
                        return this;
                    }

                    public g clearMaxbitrate() {
                        copyOnWrite();
                        ((Video) this.instance).n1();
                        return this;
                    }

                    public g clearMaxduration() {
                        copyOnWrite();
                        ((Video) this.instance).o1();
                        return this;
                    }

                    public g clearMaxextended() {
                        copyOnWrite();
                        ((Video) this.instance).p1();
                        return this;
                    }

                    public g clearMaxseq() {
                        copyOnWrite();
                        ((Video) this.instance).q1();
                        return this;
                    }

                    public g clearMimes() {
                        copyOnWrite();
                        ((Video) this.instance).r1();
                        return this;
                    }

                    public g clearMinbitrate() {
                        copyOnWrite();
                        ((Video) this.instance).s1();
                        return this;
                    }

                    public g clearMincpmpersec() {
                        copyOnWrite();
                        ((Video) this.instance).t1();
                        return this;
                    }

                    public g clearMinduration() {
                        copyOnWrite();
                        ((Video) this.instance).u1();
                        return this;
                    }

                    public g clearPlacement() {
                        copyOnWrite();
                        ((Video) this.instance).v1();
                        return this;
                    }

                    public g clearPlaybackend() {
                        copyOnWrite();
                        ((Video) this.instance).w1();
                        return this;
                    }

                    public g clearPlaybackmethod() {
                        copyOnWrite();
                        ((Video) this.instance).x1();
                        return this;
                    }

                    public g clearPoddur() {
                        copyOnWrite();
                        ((Video) this.instance).y1();
                        return this;
                    }

                    public g clearPodid() {
                        copyOnWrite();
                        ((Video) this.instance).z1();
                        return this;
                    }

                    public g clearPodseq() {
                        copyOnWrite();
                        ((Video) this.instance).A1();
                        return this;
                    }

                    public g clearPos() {
                        copyOnWrite();
                        ((Video) this.instance).B1();
                        return this;
                    }

                    @Deprecated
                    public g clearProtocol() {
                        copyOnWrite();
                        ((Video) this.instance).C1();
                        return this;
                    }

                    public g clearProtocols() {
                        copyOnWrite();
                        ((Video) this.instance).D1();
                        return this;
                    }

                    public g clearRqddurs() {
                        copyOnWrite();
                        ((Video) this.instance).E1();
                        return this;
                    }

                    @Deprecated
                    public g clearSequence() {
                        copyOnWrite();
                        ((Video) this.instance).F1();
                        return this;
                    }

                    public g clearSkip() {
                        copyOnWrite();
                        ((Video) this.instance).G1();
                        return this;
                    }

                    public g clearSkipafter() {
                        copyOnWrite();
                        ((Video) this.instance).H1();
                        return this;
                    }

                    public g clearSkipmin() {
                        copyOnWrite();
                        ((Video) this.instance).I1();
                        return this;
                    }

                    public g clearSlotinpod() {
                        copyOnWrite();
                        ((Video) this.instance).J1();
                        return this;
                    }

                    public g clearStartdelay() {
                        copyOnWrite();
                        ((Video) this.instance).K1();
                        return this;
                    }

                    public g clearW() {
                        copyOnWrite();
                        ((Video) this.instance).L1();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public APIFramework getApi(int i10) {
                        return ((Video) this.instance).getApi(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getApiCount() {
                        return ((Video) this.instance).getApiCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<APIFramework> getApiList() {
                        return ((Video) this.instance).getApiList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public CreativeAttribute getBattr(int i10) {
                        return ((Video) this.instance).getBattr(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getBattrCount() {
                        return ((Video) this.instance).getBattrCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<CreativeAttribute> getBattrList() {
                        return ((Video) this.instance).getBattrList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean getBoxingallowed() {
                        return ((Video) this.instance).getBoxingallowed();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public Banner getCompanionad(int i10) {
                        return ((Video) this.instance).getCompanionad(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getCompanionadCount() {
                        return ((Video) this.instance).getCompanionadCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<Banner> getCompanionadList() {
                        return Collections.unmodifiableList(((Video) this.instance).getCompanionadList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public CompanionType getCompaniontype(int i10) {
                        return ((Video) this.instance).getCompaniontype(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getCompaniontypeCount() {
                        return ((Video) this.instance).getCompaniontypeCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<CompanionType> getCompaniontypeList() {
                        return ((Video) this.instance).getCompaniontypeList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public ContentDeliveryMethod getDelivery(int i10) {
                        return ((Video) this.instance).getDelivery(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getDeliveryCount() {
                        return ((Video) this.instance).getDeliveryCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<ContentDeliveryMethod> getDeliveryList() {
                        return ((Video) this.instance).getDeliveryList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getH() {
                        return ((Video) this.instance).getH();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public VideoLinearity getLinearity() {
                        return ((Video) this.instance).getLinearity();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getMaxbitrate() {
                        return ((Video) this.instance).getMaxbitrate();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getMaxduration() {
                        return ((Video) this.instance).getMaxduration();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getMaxextended() {
                        return ((Video) this.instance).getMaxextended();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getMaxseq() {
                        return ((Video) this.instance).getMaxseq();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public String getMimes(int i10) {
                        return ((Video) this.instance).getMimes(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public ByteString getMimesBytes(int i10) {
                        return ((Video) this.instance).getMimesBytes(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getMimesCount() {
                        return ((Video) this.instance).getMimesCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<String> getMimesList() {
                        return Collections.unmodifiableList(((Video) this.instance).getMimesList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getMinbitrate() {
                        return ((Video) this.instance).getMinbitrate();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public double getMincpmpersec() {
                        return ((Video) this.instance).getMincpmpersec();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getMinduration() {
                        return ((Video) this.instance).getMinduration();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public VideoPlacementType getPlacement() {
                        return ((Video) this.instance).getPlacement();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public PlaybackCessationMode getPlaybackend() {
                        return ((Video) this.instance).getPlaybackend();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public PlaybackMethod getPlaybackmethod(int i10) {
                        return ((Video) this.instance).getPlaybackmethod(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getPlaybackmethodCount() {
                        return ((Video) this.instance).getPlaybackmethodCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<PlaybackMethod> getPlaybackmethodList() {
                        return ((Video) this.instance).getPlaybackmethodList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getPoddur() {
                        return ((Video) this.instance).getPoddur();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public String getPodid() {
                        return ((Video) this.instance).getPodid();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public ByteString getPodidBytes() {
                        return ((Video) this.instance).getPodidBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public PodSequence getPodseq() {
                        return ((Video) this.instance).getPodseq();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public AdPosition getPos() {
                        return ((Video) this.instance).getPos();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    @Deprecated
                    public Protocol getProtocol() {
                        return ((Video) this.instance).getProtocol();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public Protocol getProtocols(int i10) {
                        return ((Video) this.instance).getProtocols(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getProtocolsCount() {
                        return ((Video) this.instance).getProtocolsCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<Protocol> getProtocolsList() {
                        return ((Video) this.instance).getProtocolsList();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getRqddurs(int i10) {
                        return ((Video) this.instance).getRqddurs(i10);
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getRqddursCount() {
                        return ((Video) this.instance).getRqddursCount();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public List<Integer> getRqddursList() {
                        return Collections.unmodifiableList(((Video) this.instance).getRqddursList());
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    @Deprecated
                    public int getSequence() {
                        return ((Video) this.instance).getSequence();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean getSkip() {
                        return ((Video) this.instance).getSkip();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getSkipafter() {
                        return ((Video) this.instance).getSkipafter();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getSkipmin() {
                        return ((Video) this.instance).getSkipmin();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public SlotPositionInPod getSlotinpod() {
                        return ((Video) this.instance).getSlotinpod();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getStartdelay() {
                        return ((Video) this.instance).getStartdelay();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public int getW() {
                        return ((Video) this.instance).getW();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasBoxingallowed() {
                        return ((Video) this.instance).hasBoxingallowed();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasH() {
                        return ((Video) this.instance).hasH();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasLinearity() {
                        return ((Video) this.instance).hasLinearity();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasMaxbitrate() {
                        return ((Video) this.instance).hasMaxbitrate();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasMaxduration() {
                        return ((Video) this.instance).hasMaxduration();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasMaxextended() {
                        return ((Video) this.instance).hasMaxextended();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasMaxseq() {
                        return ((Video) this.instance).hasMaxseq();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasMinbitrate() {
                        return ((Video) this.instance).hasMinbitrate();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasMincpmpersec() {
                        return ((Video) this.instance).hasMincpmpersec();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasMinduration() {
                        return ((Video) this.instance).hasMinduration();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasPlacement() {
                        return ((Video) this.instance).hasPlacement();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasPlaybackend() {
                        return ((Video) this.instance).hasPlaybackend();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasPoddur() {
                        return ((Video) this.instance).hasPoddur();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasPodid() {
                        return ((Video) this.instance).hasPodid();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasPodseq() {
                        return ((Video) this.instance).hasPodseq();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasPos() {
                        return ((Video) this.instance).hasPos();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    @Deprecated
                    public boolean hasProtocol() {
                        return ((Video) this.instance).hasProtocol();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    @Deprecated
                    public boolean hasSequence() {
                        return ((Video) this.instance).hasSequence();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasSkip() {
                        return ((Video) this.instance).hasSkip();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasSkipafter() {
                        return ((Video) this.instance).hasSkipafter();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasSkipmin() {
                        return ((Video) this.instance).hasSkipmin();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasSlotinpod() {
                        return ((Video) this.instance).hasSlotinpod();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasStartdelay() {
                        return ((Video) this.instance).hasStartdelay();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                    public boolean hasW() {
                        return ((Video) this.instance).hasW();
                    }

                    public g removeCompanionad(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).V1(i10);
                        return this;
                    }

                    public g setApi(int i10, APIFramework aPIFramework) {
                        copyOnWrite();
                        ((Video) this.instance).W1(i10, aPIFramework);
                        return this;
                    }

                    public g setBattr(int i10, CreativeAttribute creativeAttribute) {
                        copyOnWrite();
                        ((Video) this.instance).X1(i10, creativeAttribute);
                        return this;
                    }

                    public g setBoxingallowed(boolean z10) {
                        copyOnWrite();
                        ((Video) this.instance).Y1(z10);
                        return this;
                    }

                    public g setCompanionad(int i10, Banner banner) {
                        copyOnWrite();
                        ((Video) this.instance).Z1(i10, banner);
                        return this;
                    }

                    public g setCompaniontype(int i10, CompanionType companionType) {
                        copyOnWrite();
                        ((Video) this.instance).a2(i10, companionType);
                        return this;
                    }

                    public g setDelivery(int i10, ContentDeliveryMethod contentDeliveryMethod) {
                        copyOnWrite();
                        ((Video) this.instance).b2(i10, contentDeliveryMethod);
                        return this;
                    }

                    public g setH(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).c2(i10);
                        return this;
                    }

                    public g setLinearity(VideoLinearity videoLinearity) {
                        copyOnWrite();
                        ((Video) this.instance).d2(videoLinearity);
                        return this;
                    }

                    public g setMaxbitrate(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).e2(i10);
                        return this;
                    }

                    public g setMaxduration(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).f2(i10);
                        return this;
                    }

                    public g setMaxextended(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).g2(i10);
                        return this;
                    }

                    public g setMaxseq(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).h2(i10);
                        return this;
                    }

                    public g setMimes(int i10, String str) {
                        copyOnWrite();
                        ((Video) this.instance).i2(i10, str);
                        return this;
                    }

                    public g setMinbitrate(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).j2(i10);
                        return this;
                    }

                    public g setMincpmpersec(double d10) {
                        copyOnWrite();
                        ((Video) this.instance).k2(d10);
                        return this;
                    }

                    public g setMinduration(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).l2(i10);
                        return this;
                    }

                    public g setPlacement(VideoPlacementType videoPlacementType) {
                        copyOnWrite();
                        ((Video) this.instance).m2(videoPlacementType);
                        return this;
                    }

                    public g setPlaybackend(PlaybackCessationMode playbackCessationMode) {
                        copyOnWrite();
                        ((Video) this.instance).n2(playbackCessationMode);
                        return this;
                    }

                    public g setPlaybackmethod(int i10, PlaybackMethod playbackMethod) {
                        copyOnWrite();
                        ((Video) this.instance).o2(i10, playbackMethod);
                        return this;
                    }

                    public g setPoddur(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).p2(i10);
                        return this;
                    }

                    public g setPodid(String str) {
                        copyOnWrite();
                        ((Video) this.instance).q2(str);
                        return this;
                    }

                    public g setPodidBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Video) this.instance).r2(byteString);
                        return this;
                    }

                    public g setPodseq(PodSequence podSequence) {
                        copyOnWrite();
                        ((Video) this.instance).s2(podSequence);
                        return this;
                    }

                    public g setPos(AdPosition adPosition) {
                        copyOnWrite();
                        ((Video) this.instance).t2(adPosition);
                        return this;
                    }

                    @Deprecated
                    public g setProtocol(Protocol protocol) {
                        copyOnWrite();
                        ((Video) this.instance).u2(protocol);
                        return this;
                    }

                    public g setProtocols(int i10, Protocol protocol) {
                        copyOnWrite();
                        ((Video) this.instance).v2(i10, protocol);
                        return this;
                    }

                    public g setRqddurs(int i10, int i11) {
                        copyOnWrite();
                        ((Video) this.instance).w2(i10, i11);
                        return this;
                    }

                    @Deprecated
                    public g setSequence(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).x2(i10);
                        return this;
                    }

                    public g setSkip(boolean z10) {
                        copyOnWrite();
                        ((Video) this.instance).y2(z10);
                        return this;
                    }

                    public g setSkipafter(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).z2(i10);
                        return this;
                    }

                    public g setSkipmin(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).A2(i10);
                        return this;
                    }

                    public g setSlotinpod(SlotPositionInPod slotPositionInPod) {
                        copyOnWrite();
                        ((Video) this.instance).B2(slotPositionInPod);
                        return this;
                    }

                    public g setStartdelay(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).C2(i10);
                        return this;
                    }

                    public g setW(int i10) {
                        copyOnWrite();
                        ((Video) this.instance).D2(i10);
                        return this;
                    }

                    private g() {
                        super(Video.DEFAULT_INSTANCE);
                    }

                    public g addCompanionad(int i10, Banner banner) {
                        copyOnWrite();
                        ((Video) this.instance).W0(i10, banner);
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public g setCompanionad(int i10, Banner.e eVar) {
                        copyOnWrite();
                        ((Video) this.instance).Z1(i10, (Banner) eVar.build());
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public g addCompanionad(Banner.e eVar) {
                        copyOnWrite();
                        ((Video) this.instance).X0((Banner) eVar.build());
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public g addCompanionad(int i10, Banner.e eVar) {
                        copyOnWrite();
                        ((Video) this.instance).W0(i10, (Banner) eVar.build());
                        return this;
                    }
                }

                static {
                    Video video = new Video();
                    DEFAULT_INSTANCE = video;
                    GeneratedMessageLite.registerDefaultInstance(Video.class, video);
                }

                private Video() {
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void A1() {
                    this.bitField0_ &= -257;
                    this.podseq_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void A2(int i10) {
                    this.bitField0_ |= 4096;
                    this.skipmin_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void B1() {
                    this.bitField0_ &= -4194305;
                    this.pos_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void B2(SlotPositionInPod slotPositionInPod) {
                    this.slotinpod_ = slotPositionInPod.getNumber();
                    this.bitField0_ |= 32768;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void C1() {
                    this.bitField0_ &= -8388609;
                    this.protocol_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void C2(int i10) {
                    this.bitField0_ |= 4;
                    this.startdelay_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void D1() {
                    this.protocols_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void D2(int i10) {
                    this.bitField0_ |= 32;
                    this.w_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void E1() {
                    this.rqddurs_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void F1() {
                    this.bitField0_ &= -16385;
                    this.sequence_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void G1() {
                    this.bitField0_ &= -2049;
                    this.skip_ = false;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void H1() {
                    this.bitField0_ &= -8193;
                    this.skipafter_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void I1() {
                    this.bitField0_ &= -4097;
                    this.skipmin_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void J1() {
                    this.bitField0_ &= -32769;
                    this.slotinpod_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void K1() {
                    this.bitField0_ &= -5;
                    this.startdelay_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void L0(Iterable iterable) {
                    M1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.api_.addInt(((APIFramework) it.next()).getNumber());
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void L1() {
                    this.bitField0_ &= -33;
                    this.w_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void M0(Iterable iterable) {
                    N1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.battr_.addInt(((CreativeAttribute) it.next()).getNumber());
                    }
                }

                private void M1() {
                    Internal.IntList intList = this.api_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.api_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void N0(Iterable iterable) {
                    O1();
                    AbstractMessageLite.addAll(iterable, (List) this.companionad_);
                }

                private void N1() {
                    Internal.IntList intList = this.battr_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.battr_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void O0(Iterable iterable) {
                    P1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.companiontype_.addInt(((CompanionType) it.next()).getNumber());
                    }
                }

                private void O1() {
                    Internal.ProtobufList<Banner> protobufList = this.companionad_;
                    if (protobufList.isModifiable()) {
                        return;
                    }
                    this.companionad_ = GeneratedMessageLite.mutableCopy(protobufList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void P0(Iterable iterable) {
                    Q1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.delivery_.addInt(((ContentDeliveryMethod) it.next()).getNumber());
                    }
                }

                private void P1() {
                    Internal.IntList intList = this.companiontype_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.companiontype_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Q0(Iterable iterable) {
                    R1();
                    AbstractMessageLite.addAll(iterable, (List) this.mimes_);
                }

                private void Q1() {
                    Internal.IntList intList = this.delivery_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.delivery_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void R0(Iterable iterable) {
                    S1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.playbackmethod_.addInt(((PlaybackMethod) it.next()).getNumber());
                    }
                }

                private void R1() {
                    Internal.ProtobufList<String> protobufList = this.mimes_;
                    if (protobufList.isModifiable()) {
                        return;
                    }
                    this.mimes_ = GeneratedMessageLite.mutableCopy(protobufList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void S0(Iterable iterable) {
                    T1();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.protocols_.addInt(((Protocol) it.next()).getNumber());
                    }
                }

                private void S1() {
                    Internal.IntList intList = this.playbackmethod_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.playbackmethod_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void T0(Iterable iterable) {
                    U1();
                    AbstractMessageLite.addAll(iterable, (List) this.rqddurs_);
                }

                private void T1() {
                    Internal.IntList intList = this.protocols_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.protocols_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void U0(APIFramework aPIFramework) {
                    aPIFramework.getClass();
                    M1();
                    this.api_.addInt(aPIFramework.getNumber());
                }

                private void U1() {
                    Internal.IntList intList = this.rqddurs_;
                    if (intList.isModifiable()) {
                        return;
                    }
                    this.rqddurs_ = GeneratedMessageLite.mutableCopy(intList);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void V0(CreativeAttribute creativeAttribute) {
                    creativeAttribute.getClass();
                    N1();
                    this.battr_.addInt(creativeAttribute.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void V1(int i10) {
                    O1();
                    this.companionad_.remove(i10);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void W0(int i10, Banner banner) {
                    banner.getClass();
                    O1();
                    this.companionad_.add(i10, banner);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void W1(int i10, APIFramework aPIFramework) {
                    aPIFramework.getClass();
                    M1();
                    this.api_.setInt(i10, aPIFramework.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void X0(Banner banner) {
                    banner.getClass();
                    O1();
                    this.companionad_.add(banner);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void X1(int i10, CreativeAttribute creativeAttribute) {
                    creativeAttribute.getClass();
                    N1();
                    this.battr_.setInt(i10, creativeAttribute.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Y0(CompanionType companionType) {
                    companionType.getClass();
                    P1();
                    this.companiontype_.addInt(companionType.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Y1(boolean z10) {
                    this.bitField0_ |= 1048576;
                    this.boxingallowed_ = z10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Z0(ContentDeliveryMethod contentDeliveryMethod) {
                    contentDeliveryMethod.getClass();
                    Q1();
                    this.delivery_.addInt(contentDeliveryMethod.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void Z1(int i10, Banner banner) {
                    banner.getClass();
                    O1();
                    this.companionad_.set(i10, banner);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void a1(String str) {
                    str.getClass();
                    R1();
                    this.mimes_.add(str);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void a2(int i10, CompanionType companionType) {
                    companionType.getClass();
                    P1();
                    this.companiontype_.setInt(i10, companionType.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void b1(ByteString byteString) {
                    R1();
                    this.mimes_.add(byteString.toStringUtf8());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void b2(int i10, ContentDeliveryMethod contentDeliveryMethod) {
                    contentDeliveryMethod.getClass();
                    Q1();
                    this.delivery_.setInt(i10, contentDeliveryMethod.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void c1(PlaybackMethod playbackMethod) {
                    playbackMethod.getClass();
                    S1();
                    this.playbackmethod_.addInt(playbackMethod.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void c2(int i10) {
                    this.bitField0_ |= 64;
                    this.h_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void d1(Protocol protocol) {
                    protocol.getClass();
                    T1();
                    this.protocols_.addInt(protocol.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void d2(VideoLinearity videoLinearity) {
                    this.linearity_ = videoLinearity.getNumber();
                    this.bitField0_ |= 1024;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void e1(int i10) {
                    U1();
                    this.rqddurs_.addInt(i10);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void e2(int i10) {
                    this.bitField0_ |= 524288;
                    this.maxbitrate_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void f1() {
                    this.api_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void f2(int i10) {
                    this.bitField0_ |= 2;
                    this.maxduration_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void g1() {
                    this.battr_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void g2(int i10) {
                    this.bitField0_ |= 131072;
                    this.maxextended_ = i10;
                }

                public static Video getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void h1() {
                    this.bitField0_ &= -1048577;
                    this.boxingallowed_ = true;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void h2(int i10) {
                    this.bitField0_ |= 8;
                    this.maxseq_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void i1() {
                    this.companionad_ = GeneratedMessageLite.emptyProtobufList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void i2(int i10, String str) {
                    str.getClass();
                    R1();
                    this.mimes_.set(i10, str);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void j1() {
                    this.companiontype_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void j2(int i10) {
                    this.bitField0_ |= 262144;
                    this.minbitrate_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void k1() {
                    this.delivery_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void k2(double d10) {
                    this.bitField0_ |= 65536;
                    this.mincpmpersec_ = d10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void l1() {
                    this.bitField0_ &= -65;
                    this.h_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void l2(int i10) {
                    this.bitField0_ |= 1;
                    this.minduration_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void m1() {
                    this.bitField0_ &= -1025;
                    this.linearity_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void m2(VideoPlacementType videoPlacementType) {
                    this.placement_ = videoPlacementType.getNumber();
                    this.bitField0_ |= 512;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void n1() {
                    this.bitField0_ &= -524289;
                    this.maxbitrate_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void n2(PlaybackCessationMode playbackCessationMode) {
                    this.playbackend_ = playbackCessationMode.getNumber();
                    this.bitField0_ |= 2097152;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static g newBuilder() {
                    return (g) DEFAULT_INSTANCE.createBuilder();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void o1() {
                    this.bitField0_ &= -3;
                    this.maxduration_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void o2(int i10, PlaybackMethod playbackMethod) {
                    playbackMethod.getClass();
                    S1();
                    this.playbackmethod_.setInt(i10, playbackMethod.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void p1() {
                    this.bitField0_ &= -131073;
                    this.maxextended_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void p2(int i10) {
                    this.bitField0_ |= 16;
                    this.poddur_ = i10;
                }

                public static Video parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Video) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Video parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Video> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void q1() {
                    this.bitField0_ &= -9;
                    this.maxseq_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void q2(String str) {
                    str.getClass();
                    this.bitField0_ |= 128;
                    this.podid_ = str;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void r1() {
                    this.mimes_ = GeneratedMessageLite.emptyProtobufList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void r2(ByteString byteString) {
                    this.podid_ = byteString.toStringUtf8();
                    this.bitField0_ |= 128;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void s1() {
                    this.bitField0_ &= -262145;
                    this.minbitrate_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void s2(PodSequence podSequence) {
                    this.podseq_ = podSequence.getNumber();
                    this.bitField0_ |= 256;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void t1() {
                    this.bitField0_ &= -65537;
                    this.mincpmpersec_ = 0.0d;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void t2(AdPosition adPosition) {
                    this.pos_ = adPosition.getNumber();
                    this.bitField0_ |= 4194304;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void u1() {
                    this.bitField0_ &= -2;
                    this.minduration_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void u2(Protocol protocol) {
                    this.protocol_ = protocol.getNumber();
                    this.bitField0_ |= 8388608;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void v1() {
                    this.bitField0_ &= -513;
                    this.placement_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void v2(int i10, Protocol protocol) {
                    protocol.getClass();
                    T1();
                    this.protocols_.setInt(i10, protocol.getNumber());
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void w1() {
                    this.bitField0_ &= -2097153;
                    this.playbackend_ = 1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void w2(int i10, int i11) {
                    U1();
                    this.rqddurs_.setInt(i10, i11);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void x1() {
                    this.playbackmethod_ = GeneratedMessageLite.emptyIntList();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void x2(int i10) {
                    this.bitField0_ |= 16384;
                    this.sequence_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void y1() {
                    this.bitField0_ &= -17;
                    this.poddur_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void y2(boolean z10) {
                    this.bitField0_ |= 2048;
                    this.skip_ = z10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void z1() {
                    this.bitField0_ &= -129;
                    this.podid_ = getDefaultInstance().getPodid();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void z2(int i10) {
                    this.bitField0_ |= 8192;
                    this.skipafter_ = i10;
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Video();
                        case 2:
                            return new g();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001!\u0000\u0001\u0001\"!\u0000\t\u0001\u0001\u001a\u0002ဌ\n\u0003င\u0000\u0004င\u0001\u0005ဌ\u0017\u0006င\u0005\u0007င\u0006\bင\u0002\tင\u000e\n,\u000bင\u0011\fင\u0012\rင\u0013\u000eဇ\u0014\u000f,\u0010,\u0011ဌ\u0016\u0012Л\u0013,\u0014,\u0015,\u0017ဇ\u000b\u0018င\f\u0019င\r\u001aဌ\t\u001bဌ\u0015\u001cင\u0003\u001dင\u0004\u001eဈ\u0007\u001fဌ\b '!ဌ\u000f\"က\u0010", new Object[]{"bitField0_", "mimes_", "linearity_", VideoLinearity.internalGetVerifier(), "minduration_", "maxduration_", "protocol_", Protocol.internalGetVerifier(), "w_", "h_", "startdelay_", "sequence_", "battr_", CreativeAttribute.internalGetVerifier(), "maxextended_", "minbitrate_", "maxbitrate_", "boxingallowed_", "playbackmethod_", PlaybackMethod.internalGetVerifier(), "delivery_", ContentDeliveryMethod.internalGetVerifier(), "pos_", AdPosition.internalGetVerifier(), "companionad_", Banner.class, "api_", APIFramework.internalGetVerifier(), "companiontype_", CompanionType.internalGetVerifier(), "protocols_", Protocol.internalGetVerifier(), "skip_", "skipmin_", "skipafter_", "placement_", VideoPlacementType.internalGetVerifier(), "playbackend_", PlaybackCessationMode.internalGetVerifier(), "maxseq_", "poddur_", "podid_", "podseq_", PodSequence.internalGetVerifier(), "rqddurs_", "slotinpod_", SlotPositionInPod.internalGetVerifier(), "mincpmpersec_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Video> defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                synchronized (Video.class) {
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
                            return Byte.valueOf(this.memoizedIsInitialized);
                        case 7:
                            this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public APIFramework getApi(int i10) {
                    APIFramework aPIFrameworkForNumber = APIFramework.forNumber(this.api_.getInt(i10));
                    return aPIFrameworkForNumber == null ? APIFramework.VPAID_1 : aPIFrameworkForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getApiCount() {
                    return this.api_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<APIFramework> getApiList() {
                    return new Internal.ListAdapter(this.api_, api_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public CreativeAttribute getBattr(int i10) {
                    CreativeAttribute creativeAttributeForNumber = CreativeAttribute.forNumber(this.battr_.getInt(i10));
                    return creativeAttributeForNumber == null ? CreativeAttribute.AUDIO_AUTO_PLAY : creativeAttributeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getBattrCount() {
                    return this.battr_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<CreativeAttribute> getBattrList() {
                    return new Internal.ListAdapter(this.battr_, battr_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean getBoxingallowed() {
                    return this.boxingallowed_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public Banner getCompanionad(int i10) {
                    return this.companionad_.get(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getCompanionadCount() {
                    return this.companionad_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<Banner> getCompanionadList() {
                    return this.companionad_;
                }

                public b getCompanionadOrBuilder(int i10) {
                    return this.companionad_.get(i10);
                }

                public List<? extends b> getCompanionadOrBuilderList() {
                    return this.companionad_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public CompanionType getCompaniontype(int i10) {
                    CompanionType companionTypeForNumber = CompanionType.forNumber(this.companiontype_.getInt(i10));
                    return companionTypeForNumber == null ? CompanionType.STATIC : companionTypeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getCompaniontypeCount() {
                    return this.companiontype_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<CompanionType> getCompaniontypeList() {
                    return new Internal.ListAdapter(this.companiontype_, companiontype_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public ContentDeliveryMethod getDelivery(int i10) {
                    ContentDeliveryMethod contentDeliveryMethodForNumber = ContentDeliveryMethod.forNumber(this.delivery_.getInt(i10));
                    return contentDeliveryMethodForNumber == null ? ContentDeliveryMethod.STREAMING : contentDeliveryMethodForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getDeliveryCount() {
                    return this.delivery_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<ContentDeliveryMethod> getDeliveryList() {
                    return new Internal.ListAdapter(this.delivery_, delivery_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getH() {
                    return this.h_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public VideoLinearity getLinearity() {
                    VideoLinearity videoLinearityForNumber = VideoLinearity.forNumber(this.linearity_);
                    return videoLinearityForNumber == null ? VideoLinearity.LINEAR : videoLinearityForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getMaxbitrate() {
                    return this.maxbitrate_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getMaxduration() {
                    return this.maxduration_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getMaxextended() {
                    return this.maxextended_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getMaxseq() {
                    return this.maxseq_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public String getMimes(int i10) {
                    return this.mimes_.get(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public ByteString getMimesBytes(int i10) {
                    return ByteString.copyFromUtf8(this.mimes_.get(i10));
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getMimesCount() {
                    return this.mimes_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<String> getMimesList() {
                    return this.mimes_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getMinbitrate() {
                    return this.minbitrate_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public double getMincpmpersec() {
                    return this.mincpmpersec_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getMinduration() {
                    return this.minduration_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public VideoPlacementType getPlacement() {
                    VideoPlacementType videoPlacementTypeForNumber = VideoPlacementType.forNumber(this.placement_);
                    return videoPlacementTypeForNumber == null ? VideoPlacementType.UNDEFINED_VIDEO_PLACEMENT : videoPlacementTypeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public PlaybackCessationMode getPlaybackend() {
                    PlaybackCessationMode playbackCessationModeForNumber = PlaybackCessationMode.forNumber(this.playbackend_);
                    return playbackCessationModeForNumber == null ? PlaybackCessationMode.COMPLETION_OR_USER : playbackCessationModeForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public PlaybackMethod getPlaybackmethod(int i10) {
                    PlaybackMethod playbackMethodForNumber = PlaybackMethod.forNumber(this.playbackmethod_.getInt(i10));
                    return playbackMethodForNumber == null ? PlaybackMethod.AUTO_PLAY_SOUND_ON : playbackMethodForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getPlaybackmethodCount() {
                    return this.playbackmethod_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<PlaybackMethod> getPlaybackmethodList() {
                    return new Internal.ListAdapter(this.playbackmethod_, playbackmethod_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getPoddur() {
                    return this.poddur_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public String getPodid() {
                    return this.podid_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public ByteString getPodidBytes() {
                    return ByteString.copyFromUtf8(this.podid_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public PodSequence getPodseq() {
                    PodSequence podSequenceForNumber = PodSequence.forNumber(this.podseq_);
                    return podSequenceForNumber == null ? PodSequence.POD_SEQUENCE_ANY : podSequenceForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public AdPosition getPos() {
                    AdPosition adPositionForNumber = AdPosition.forNumber(this.pos_);
                    return adPositionForNumber == null ? AdPosition.UNKNOWN : adPositionForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                @Deprecated
                public Protocol getProtocol() {
                    Protocol protocolForNumber = Protocol.forNumber(this.protocol_);
                    return protocolForNumber == null ? Protocol.VAST_1_0 : protocolForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public Protocol getProtocols(int i10) {
                    Protocol protocolForNumber = Protocol.forNumber(this.protocols_.getInt(i10));
                    return protocolForNumber == null ? Protocol.VAST_1_0 : protocolForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getProtocolsCount() {
                    return this.protocols_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<Protocol> getProtocolsList() {
                    return new Internal.ListAdapter(this.protocols_, protocols_converter_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getRqddurs(int i10) {
                    return this.rqddurs_.getInt(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getRqddursCount() {
                    return this.rqddurs_.size();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public List<Integer> getRqddursList() {
                    return this.rqddurs_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                @Deprecated
                public int getSequence() {
                    return this.sequence_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean getSkip() {
                    return this.skip_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getSkipafter() {
                    return this.skipafter_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getSkipmin() {
                    return this.skipmin_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public SlotPositionInPod getSlotinpod() {
                    SlotPositionInPod slotPositionInPodForNumber = SlotPositionInPod.forNumber(this.slotinpod_);
                    return slotPositionInPodForNumber == null ? SlotPositionInPod.SLOT_POSITION_POD_ANY : slotPositionInPodForNumber;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getStartdelay() {
                    return this.startdelay_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public int getW() {
                    return this.w_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasBoxingallowed() {
                    return (this.bitField0_ & 1048576) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasH() {
                    return (this.bitField0_ & 64) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasLinearity() {
                    return (this.bitField0_ & 1024) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasMaxbitrate() {
                    return (this.bitField0_ & 524288) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasMaxduration() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasMaxextended() {
                    return (this.bitField0_ & 131072) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasMaxseq() {
                    return (this.bitField0_ & 8) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasMinbitrate() {
                    return (this.bitField0_ & 262144) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasMincpmpersec() {
                    return (this.bitField0_ & 65536) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasMinduration() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasPlacement() {
                    return (this.bitField0_ & 512) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasPlaybackend() {
                    return (this.bitField0_ & 2097152) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasPoddur() {
                    return (this.bitField0_ & 16) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasPodid() {
                    return (this.bitField0_ & 128) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasPodseq() {
                    return (this.bitField0_ & 256) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasPos() {
                    return (this.bitField0_ & 4194304) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                @Deprecated
                public boolean hasProtocol() {
                    return (this.bitField0_ & 8388608) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                @Deprecated
                public boolean hasSequence() {
                    return (this.bitField0_ & 16384) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasSkip() {
                    return (this.bitField0_ & 2048) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasSkipafter() {
                    return (this.bitField0_ & 8192) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasSkipmin() {
                    return (this.bitField0_ & 4096) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasSlotinpod() {
                    return (this.bitField0_ & 32768) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasStartdelay() {
                    return (this.bitField0_ & 4) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Imp.g
                public boolean hasW() {
                    return (this.bitField0_ & 32) != 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static g newBuilder(Video video) {
                    return (g) DEFAULT_INSTANCE.createBuilder(video);
                }

                public static Video parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Video) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Video parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Video parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Video parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Video parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Video parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Video parseFrom(InputStream inputStream) throws IOException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Video parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Video parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Video parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Video) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public interface a extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                APIFramework getApi(int i10);

                int getApiCount();

                List<APIFramework> getApiList();

                CreativeAttribute getBattr(int i10);

                int getBattrCount();

                List<CreativeAttribute> getBattrList();

                Banner getCompanionad(int i10);

                int getCompanionadCount();

                List<Banner> getCompanionadList();

                CompanionType getCompaniontype(int i10);

                int getCompaniontypeCount();

                List<CompanionType> getCompaniontypeList();

                ContentDeliveryMethod getDelivery(int i10);

                int getDeliveryCount();

                List<ContentDeliveryMethod> getDeliveryList();

                Audio.FeedType getFeed();

                int getMaxbitrate();

                int getMaxduration();

                int getMaxextended();

                int getMaxseq();

                String getMimes(int i10);

                ByteString getMimesBytes(int i10);

                int getMimesCount();

                List<String> getMimesList();

                int getMinbitrate();

                double getMincpmpersec();

                int getMinduration();

                Audio.VolumeNormalizationMode getNvol();

                int getPoddur();

                String getPodid();

                ByteString getPodidBytes();

                PodSequence getPodseq();

                Protocol getProtocols(int i10);

                int getProtocolsCount();

                List<Protocol> getProtocolsList();

                int getRqddurs(int i10);

                int getRqddursCount();

                List<Integer> getRqddursList();

                @Deprecated
                int getSequence();

                SlotPositionInPod getSlotinpod();

                int getStartdelay();

                boolean getStitched();

                boolean hasFeed();

                boolean hasMaxbitrate();

                boolean hasMaxduration();

                boolean hasMaxextended();

                boolean hasMaxseq();

                boolean hasMinbitrate();

                boolean hasMincpmpersec();

                boolean hasMinduration();

                boolean hasNvol();

                boolean hasPoddur();

                boolean hasPodid();

                boolean hasPodseq();

                @Deprecated
                boolean hasSequence();

                boolean hasSlotinpod();

                boolean hasStartdelay();

                boolean hasStitched();
            }

            public interface b extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                APIFramework getApi(int i10);

                int getApiCount();

                List<APIFramework> getApiList();

                CreativeAttribute getBattr(int i10);

                int getBattrCount();

                List<CreativeAttribute> getBattrList();

                Banner.BannerAdType getBtype(int i10);

                int getBtypeCount();

                List<Banner.BannerAdType> getBtypeList();

                Banner.ExpandableDirection getExpdir(int i10);

                int getExpdirCount();

                List<Banner.ExpandableDirection> getExpdirList();

                Banner.Format getFormat(int i10);

                int getFormatCount();

                List<Banner.Format> getFormatList();

                int getH();

                @Deprecated
                int getHmax();

                @Deprecated
                int getHmin();

                String getId();

                ByteString getIdBytes();

                String getMimes(int i10);

                ByteString getMimesBytes(int i10);

                int getMimesCount();

                List<String> getMimesList();

                AdPosition getPos();

                boolean getTopframe();

                boolean getVcm();

                int getW();

                @Deprecated
                int getWmax();

                @Deprecated
                int getWmin();

                boolean hasH();

                @Deprecated
                boolean hasHmax();

                @Deprecated
                boolean hasHmin();

                boolean hasId();

                boolean hasPos();

                boolean hasTopframe();

                boolean hasVcm();

                boolean hasW();

                @Deprecated
                boolean hasWmax();

                @Deprecated
                boolean hasWmin();
            }

            public static final class c extends GeneratedMessageLite.ExtendableBuilder implements d {
                public c addAllIframebuster(Iterable<String> iterable) {
                    copyOnWrite();
                    ((Imp) this.instance).e0(iterable);
                    return this;
                }

                public c addAllMetric(Iterable<? extends Metric> iterable) {
                    copyOnWrite();
                    ((Imp) this.instance).f0(iterable);
                    return this;
                }

                public c addIframebuster(String str) {
                    copyOnWrite();
                    ((Imp) this.instance).g0(str);
                    return this;
                }

                public c addIframebusterBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Imp) this.instance).h0(byteString);
                    return this;
                }

                public c addMetric(Metric metric) {
                    copyOnWrite();
                    ((Imp) this.instance).j0(metric);
                    return this;
                }

                public c clearAudio() {
                    copyOnWrite();
                    ((Imp) this.instance).k0();
                    return this;
                }

                public c clearBanner() {
                    copyOnWrite();
                    ((Imp) this.instance).clearBanner();
                    return this;
                }

                public c clearBidfloor() {
                    copyOnWrite();
                    ((Imp) this.instance).l0();
                    return this;
                }

                public c clearBidfloorcur() {
                    copyOnWrite();
                    ((Imp) this.instance).m0();
                    return this;
                }

                public c clearClickbrowser() {
                    copyOnWrite();
                    ((Imp) this.instance).n0();
                    return this;
                }

                public c clearDisplaymanager() {
                    copyOnWrite();
                    ((Imp) this.instance).o0();
                    return this;
                }

                public c clearDisplaymanagerver() {
                    copyOnWrite();
                    ((Imp) this.instance).p0();
                    return this;
                }

                public c clearExp() {
                    copyOnWrite();
                    ((Imp) this.instance).q0();
                    return this;
                }

                public c clearId() {
                    copyOnWrite();
                    ((Imp) this.instance).r0();
                    return this;
                }

                public c clearIframebuster() {
                    copyOnWrite();
                    ((Imp) this.instance).s0();
                    return this;
                }

                public c clearInstl() {
                    copyOnWrite();
                    ((Imp) this.instance).t0();
                    return this;
                }

                public c clearMetric() {
                    copyOnWrite();
                    ((Imp) this.instance).u0();
                    return this;
                }

                public c clearNative() {
                    copyOnWrite();
                    ((Imp) this.instance).v0();
                    return this;
                }

                public c clearPmp() {
                    copyOnWrite();
                    ((Imp) this.instance).w0();
                    return this;
                }

                public c clearRwdd() {
                    copyOnWrite();
                    ((Imp) this.instance).x0();
                    return this;
                }

                public c clearSecure() {
                    copyOnWrite();
                    ((Imp) this.instance).y0();
                    return this;
                }

                public c clearSsai() {
                    copyOnWrite();
                    ((Imp) this.instance).z0();
                    return this;
                }

                public c clearTagid() {
                    copyOnWrite();
                    ((Imp) this.instance).A0();
                    return this;
                }

                public c clearVideo() {
                    copyOnWrite();
                    ((Imp) this.instance).B0();
                    return this;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public Audio getAudio() {
                    return ((Imp) this.instance).getAudio();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public Banner getBanner() {
                    return ((Imp) this.instance).getBanner();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public double getBidfloor() {
                    return ((Imp) this.instance).getBidfloor();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public String getBidfloorcur() {
                    return ((Imp) this.instance).getBidfloorcur();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public ByteString getBidfloorcurBytes() {
                    return ((Imp) this.instance).getBidfloorcurBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean getClickbrowser() {
                    return ((Imp) this.instance).getClickbrowser();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public String getDisplaymanager() {
                    return ((Imp) this.instance).getDisplaymanager();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public ByteString getDisplaymanagerBytes() {
                    return ((Imp) this.instance).getDisplaymanagerBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public String getDisplaymanagerver() {
                    return ((Imp) this.instance).getDisplaymanagerver();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public ByteString getDisplaymanagerverBytes() {
                    return ((Imp) this.instance).getDisplaymanagerverBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public int getExp() {
                    return ((Imp) this.instance).getExp();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public String getId() {
                    return ((Imp) this.instance).getId();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public ByteString getIdBytes() {
                    return ((Imp) this.instance).getIdBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public String getIframebuster(int i10) {
                    return ((Imp) this.instance).getIframebuster(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public ByteString getIframebusterBytes(int i10) {
                    return ((Imp) this.instance).getIframebusterBytes(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public int getIframebusterCount() {
                    return ((Imp) this.instance).getIframebusterCount();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public List<String> getIframebusterList() {
                    return Collections.unmodifiableList(((Imp) this.instance).getIframebusterList());
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean getInstl() {
                    return ((Imp) this.instance).getInstl();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public Metric getMetric(int i10) {
                    return ((Imp) this.instance).getMetric(i10);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public int getMetricCount() {
                    return ((Imp) this.instance).getMetricCount();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public List<Metric> getMetricList() {
                    return Collections.unmodifiableList(((Imp) this.instance).getMetricList());
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public Native getNative() {
                    return ((Imp) this.instance).getNative();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public Pmp getPmp() {
                    return ((Imp) this.instance).getPmp();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean getRwdd() {
                    return ((Imp) this.instance).getRwdd();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean getSecure() {
                    return ((Imp) this.instance).getSecure();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public ServerSideAdInsertionType getSsai() {
                    return ((Imp) this.instance).getSsai();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public String getTagid() {
                    return ((Imp) this.instance).getTagid();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public ByteString getTagidBytes() {
                    return ((Imp) this.instance).getTagidBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public Video getVideo() {
                    return ((Imp) this.instance).getVideo();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasAudio() {
                    return ((Imp) this.instance).hasAudio();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasBanner() {
                    return ((Imp) this.instance).hasBanner();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasBidfloor() {
                    return ((Imp) this.instance).hasBidfloor();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasBidfloorcur() {
                    return ((Imp) this.instance).hasBidfloorcur();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasClickbrowser() {
                    return ((Imp) this.instance).hasClickbrowser();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasDisplaymanager() {
                    return ((Imp) this.instance).hasDisplaymanager();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasDisplaymanagerver() {
                    return ((Imp) this.instance).hasDisplaymanagerver();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasExp() {
                    return ((Imp) this.instance).hasExp();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasId() {
                    return ((Imp) this.instance).hasId();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasInstl() {
                    return ((Imp) this.instance).hasInstl();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasNative() {
                    return ((Imp) this.instance).hasNative();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasPmp() {
                    return ((Imp) this.instance).hasPmp();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasRwdd() {
                    return ((Imp) this.instance).hasRwdd();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasSecure() {
                    return ((Imp) this.instance).hasSecure();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasSsai() {
                    return ((Imp) this.instance).hasSsai();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasTagid() {
                    return ((Imp) this.instance).hasTagid();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
                public boolean hasVideo() {
                    return ((Imp) this.instance).hasVideo();
                }

                public c mergeAudio(Audio audio) {
                    copyOnWrite();
                    ((Imp) this.instance).E0(audio);
                    return this;
                }

                public c mergeBanner(Banner banner) {
                    copyOnWrite();
                    ((Imp) this.instance).F0(banner);
                    return this;
                }

                public c mergeNative(Native r22) {
                    copyOnWrite();
                    ((Imp) this.instance).G0(r22);
                    return this;
                }

                public c mergePmp(Pmp pmp) {
                    copyOnWrite();
                    ((Imp) this.instance).H0(pmp);
                    return this;
                }

                public c mergeVideo(Video video) {
                    copyOnWrite();
                    ((Imp) this.instance).I0(video);
                    return this;
                }

                public c removeMetric(int i10) {
                    copyOnWrite();
                    ((Imp) this.instance).J0(i10);
                    return this;
                }

                public c setAudio(Audio audio) {
                    copyOnWrite();
                    ((Imp) this.instance).K0(audio);
                    return this;
                }

                public c setBanner(Banner banner) {
                    copyOnWrite();
                    ((Imp) this.instance).L0(banner);
                    return this;
                }

                public c setBidfloor(double d10) {
                    copyOnWrite();
                    ((Imp) this.instance).M0(d10);
                    return this;
                }

                public c setBidfloorcur(String str) {
                    copyOnWrite();
                    ((Imp) this.instance).N0(str);
                    return this;
                }

                public c setBidfloorcurBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Imp) this.instance).O0(byteString);
                    return this;
                }

                public c setClickbrowser(boolean z10) {
                    copyOnWrite();
                    ((Imp) this.instance).P0(z10);
                    return this;
                }

                public c setDisplaymanager(String str) {
                    copyOnWrite();
                    ((Imp) this.instance).Q0(str);
                    return this;
                }

                public c setDisplaymanagerBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Imp) this.instance).R0(byteString);
                    return this;
                }

                public c setDisplaymanagerver(String str) {
                    copyOnWrite();
                    ((Imp) this.instance).S0(str);
                    return this;
                }

                public c setDisplaymanagerverBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Imp) this.instance).T0(byteString);
                    return this;
                }

                public c setExp(int i10) {
                    copyOnWrite();
                    ((Imp) this.instance).U0(i10);
                    return this;
                }

                public c setId(String str) {
                    copyOnWrite();
                    ((Imp) this.instance).V0(str);
                    return this;
                }

                public c setIdBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Imp) this.instance).W0(byteString);
                    return this;
                }

                public c setIframebuster(int i10, String str) {
                    copyOnWrite();
                    ((Imp) this.instance).X0(i10, str);
                    return this;
                }

                public c setInstl(boolean z10) {
                    copyOnWrite();
                    ((Imp) this.instance).Y0(z10);
                    return this;
                }

                public c setMetric(int i10, Metric metric) {
                    copyOnWrite();
                    ((Imp) this.instance).Z0(i10, metric);
                    return this;
                }

                public c setNative(Native r22) {
                    copyOnWrite();
                    ((Imp) this.instance).a1(r22);
                    return this;
                }

                public c setPmp(Pmp pmp) {
                    copyOnWrite();
                    ((Imp) this.instance).b1(pmp);
                    return this;
                }

                public c setRwdd(boolean z10) {
                    copyOnWrite();
                    ((Imp) this.instance).c1(z10);
                    return this;
                }

                public c setSecure(boolean z10) {
                    copyOnWrite();
                    ((Imp) this.instance).d1(z10);
                    return this;
                }

                public c setSsai(ServerSideAdInsertionType serverSideAdInsertionType) {
                    copyOnWrite();
                    ((Imp) this.instance).e1(serverSideAdInsertionType);
                    return this;
                }

                public c setTagid(String str) {
                    copyOnWrite();
                    ((Imp) this.instance).f1(str);
                    return this;
                }

                public c setTagidBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Imp) this.instance).g1(byteString);
                    return this;
                }

                public c setVideo(Video video) {
                    copyOnWrite();
                    ((Imp) this.instance).h1(video);
                    return this;
                }

                private c() {
                    super(Imp.DEFAULT_INSTANCE);
                }

                public c addMetric(int i10, Metric metric) {
                    copyOnWrite();
                    ((Imp) this.instance).i0(i10, metric);
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public c setAudio(Audio.f fVar) {
                    copyOnWrite();
                    ((Imp) this.instance).K0((Audio) fVar.build());
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public c setBanner(Banner.e eVar) {
                    copyOnWrite();
                    ((Imp) this.instance).L0((Banner) eVar.build());
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public c setMetric(int i10, Metric.a aVar) {
                    copyOnWrite();
                    ((Imp) this.instance).Z0(i10, (Metric) aVar.build());
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public c setNative(Native.c cVar) {
                    copyOnWrite();
                    ((Imp) this.instance).a1((Native) cVar.build());
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public c setPmp(Pmp.a aVar) {
                    copyOnWrite();
                    ((Imp) this.instance).b1((Pmp) aVar.build());
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public c setVideo(Video.g gVar) {
                    copyOnWrite();
                    ((Imp) this.instance).h1((Video) gVar.build());
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public c addMetric(Metric.a aVar) {
                    copyOnWrite();
                    ((Imp) this.instance).j0((Metric) aVar.build());
                    return this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public c addMetric(int i10, Metric.a aVar) {
                    copyOnWrite();
                    ((Imp) this.instance).i0(i10, (Metric) aVar.build());
                    return this;
                }
            }

            public interface d extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                String getType();

                ByteString getTypeBytes();

                double getValue();

                String getVendor();

                ByteString getVendorBytes();

                boolean hasType();

                boolean hasValue();

                boolean hasVendor();
            }

            public interface e extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                APIFramework getApi(int i10);

                int getApiCount();

                List<APIFramework> getApiList();

                CreativeAttribute getBattr(int i10);

                int getBattrCount();

                List<CreativeAttribute> getBattrList();

                String getRequest();

                ByteString getRequestBytes();

                Native.NativeRequest getRequestNative();

                Native.RequestOneofCase getRequestOneofCase();

                String getVer();

                ByteString getVerBytes();

                boolean hasRequest();

                boolean hasRequestNative();

                boolean hasVer();
            }

            public interface f extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                Pmp.Deal getDeals(int i10);

                int getDealsCount();

                List<Pmp.Deal> getDealsList();

                boolean getPrivateAuction();

                boolean hasPrivateAuction();
            }

            public interface g extends GeneratedMessageLite.ExtendableMessageOrBuilder {
                APIFramework getApi(int i10);

                int getApiCount();

                List<APIFramework> getApiList();

                CreativeAttribute getBattr(int i10);

                int getBattrCount();

                List<CreativeAttribute> getBattrList();

                boolean getBoxingallowed();

                Banner getCompanionad(int i10);

                int getCompanionadCount();

                List<Banner> getCompanionadList();

                CompanionType getCompaniontype(int i10);

                int getCompaniontypeCount();

                List<CompanionType> getCompaniontypeList();

                ContentDeliveryMethod getDelivery(int i10);

                int getDeliveryCount();

                List<ContentDeliveryMethod> getDeliveryList();

                int getH();

                Video.VideoLinearity getLinearity();

                int getMaxbitrate();

                int getMaxduration();

                int getMaxextended();

                int getMaxseq();

                String getMimes(int i10);

                ByteString getMimesBytes(int i10);

                int getMimesCount();

                List<String> getMimesList();

                int getMinbitrate();

                double getMincpmpersec();

                int getMinduration();

                Video.VideoPlacementType getPlacement();

                Video.PlaybackCessationMode getPlaybackend();

                Video.PlaybackMethod getPlaybackmethod(int i10);

                int getPlaybackmethodCount();

                List<Video.PlaybackMethod> getPlaybackmethodList();

                int getPoddur();

                String getPodid();

                ByteString getPodidBytes();

                PodSequence getPodseq();

                AdPosition getPos();

                @Deprecated
                Protocol getProtocol();

                Protocol getProtocols(int i10);

                int getProtocolsCount();

                List<Protocol> getProtocolsList();

                int getRqddurs(int i10);

                int getRqddursCount();

                List<Integer> getRqddursList();

                @Deprecated
                int getSequence();

                boolean getSkip();

                int getSkipafter();

                int getSkipmin();

                SlotPositionInPod getSlotinpod();

                int getStartdelay();

                int getW();

                boolean hasBoxingallowed();

                boolean hasH();

                boolean hasLinearity();

                boolean hasMaxbitrate();

                boolean hasMaxduration();

                boolean hasMaxextended();

                boolean hasMaxseq();

                boolean hasMinbitrate();

                boolean hasMincpmpersec();

                boolean hasMinduration();

                boolean hasPlacement();

                boolean hasPlaybackend();

                boolean hasPoddur();

                boolean hasPodid();

                boolean hasPodseq();

                boolean hasPos();

                @Deprecated
                boolean hasProtocol();

                @Deprecated
                boolean hasSequence();

                boolean hasSkip();

                boolean hasSkipafter();

                boolean hasSkipmin();

                boolean hasSlotinpod();

                boolean hasStartdelay();

                boolean hasW();
            }

            static {
                Imp imp = new Imp();
                DEFAULT_INSTANCE = imp;
                GeneratedMessageLite.registerDefaultInstance(Imp.class, imp);
            }

            private Imp() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void A0() {
                this.bitField0_ &= -129;
                this.tagid_ = getDefaultInstance().getTagid();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void B0() {
                this.video_ = null;
                this.bitField0_ &= -5;
            }

            private void C0() {
                Internal.ProtobufList<String> protobufList = this.iframebuster_;
                if (protobufList.isModifiable()) {
                    return;
                }
                this.iframebuster_ = GeneratedMessageLite.mutableCopy(protobufList);
            }

            private void D0() {
                Internal.ProtobufList<Metric> protobufList = this.metric_;
                if (protobufList.isModifiable()) {
                    return;
                }
                this.metric_ = GeneratedMessageLite.mutableCopy(protobufList);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void E0(Audio audio) {
                audio.getClass();
                Audio audio2 = this.audio_;
                if (audio2 == null || audio2 == Audio.getDefaultInstance()) {
                    this.audio_ = audio;
                } else {
                    this.audio_ = (Audio) ((Audio.f) Audio.newBuilder(this.audio_).mergeFrom(audio)).buildPartial();
                }
                this.bitField0_ |= 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void F0(Banner banner) {
                banner.getClass();
                Banner banner2 = this.banner_;
                if (banner2 == null || banner2 == Banner.getDefaultInstance()) {
                    this.banner_ = banner;
                } else {
                    this.banner_ = (Banner) ((Banner.e) Banner.newBuilder(this.banner_).mergeFrom(banner)).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void G0(Native r32) {
                r32.getClass();
                Native r02 = this.native_;
                if (r02 == null || r02 == Native.getDefaultInstance()) {
                    this.native_ = r32;
                } else {
                    this.native_ = (Native) ((Native.c) Native.newBuilder(this.native_).mergeFrom(r32)).buildPartial();
                }
                this.bitField0_ |= 32768;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void H0(Pmp pmp) {
                pmp.getClass();
                Pmp pmp2 = this.pmp_;
                if (pmp2 == null || pmp2 == Pmp.getDefaultInstance()) {
                    this.pmp_ = pmp;
                } else {
                    this.pmp_ = (Pmp) ((Pmp.a) Pmp.newBuilder(this.pmp_).mergeFrom(pmp)).buildPartial();
                }
                this.bitField0_ |= 16384;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public void I0(Video video) {
                video.getClass();
                Video video2 = this.video_;
                if (video2 == null || video2 == Video.getDefaultInstance()) {
                    this.video_ = video;
                } else {
                    this.video_ = (Video) ((Video.g) Video.newBuilder(this.video_).mergeFrom(video)).buildPartial();
                }
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void J0(int i10) {
                D0();
                this.metric_.remove(i10);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void K0(Audio audio) {
                audio.getClass();
                this.audio_ = audio;
                this.bitField0_ |= 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void L0(Banner banner) {
                banner.getClass();
                this.banner_ = banner;
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void M0(double d10) {
                this.bitField0_ |= 256;
                this.bidfloor_ = d10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void N0(String str) {
                str.getClass();
                this.bitField0_ |= 512;
                this.bidfloorcur_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void O0(ByteString byteString) {
                this.bidfloorcur_ = byteString.toStringUtf8();
                this.bitField0_ |= 512;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void P0(boolean z10) {
                this.bitField0_ |= 1024;
                this.clickbrowser_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Q0(String str) {
                str.getClass();
                this.bitField0_ |= 16;
                this.displaymanager_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void R0(ByteString byteString) {
                this.displaymanager_ = byteString.toStringUtf8();
                this.bitField0_ |= 16;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void S0(String str) {
                str.getClass();
                this.bitField0_ |= 32;
                this.displaymanagerver_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void T0(ByteString byteString) {
                this.displaymanagerver_ = byteString.toStringUtf8();
                this.bitField0_ |= 32;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void U0(int i10) {
                this.bitField0_ |= 65536;
                this.exp_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void V0(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.id_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void W0(ByteString byteString) {
                this.id_ = byteString.toStringUtf8();
                this.bitField0_ |= 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void X0(int i10, String str) {
                str.getClass();
                C0();
                this.iframebuster_.set(i10, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Y0(boolean z10) {
                this.bitField0_ |= 64;
                this.instl_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void Z0(int i10, Metric metric) {
                metric.getClass();
                D0();
                this.metric_.set(i10, metric);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a1(Native r22) {
                r22.getClass();
                this.native_ = r22;
                this.bitField0_ |= 32768;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b1(Pmp pmp) {
                pmp.getClass();
                this.pmp_ = pmp;
                this.bitField0_ |= 16384;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void c1(boolean z10) {
                this.bitField0_ |= 4096;
                this.rwdd_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearBanner() {
                this.banner_ = null;
                this.bitField0_ &= -3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d1(boolean z10) {
                this.bitField0_ |= 2048;
                this.secure_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e0(Iterable iterable) {
                C0();
                AbstractMessageLite.addAll(iterable, (List) this.iframebuster_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e1(ServerSideAdInsertionType serverSideAdInsertionType) {
                this.ssai_ = serverSideAdInsertionType.getNumber();
                this.bitField0_ |= 8192;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f0(Iterable iterable) {
                D0();
                AbstractMessageLite.addAll(iterable, (List) this.metric_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f1(String str) {
                str.getClass();
                this.bitField0_ |= 128;
                this.tagid_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g0(String str) {
                str.getClass();
                C0();
                this.iframebuster_.add(str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g1(ByteString byteString) {
                this.tagid_ = byteString.toStringUtf8();
                this.bitField0_ |= 128;
            }

            public static Imp getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h0(ByteString byteString) {
                C0();
                this.iframebuster_.add(byteString.toStringUtf8());
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h1(Video video) {
                video.getClass();
                this.video_ = video;
                this.bitField0_ |= 4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i0(int i10, Metric metric) {
                metric.getClass();
                D0();
                this.metric_.add(i10, metric);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void j0(Metric metric) {
                metric.getClass();
                D0();
                this.metric_.add(metric);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k0() {
                this.audio_ = null;
                this.bitField0_ &= -9;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l0() {
                this.bitField0_ &= -257;
                this.bidfloor_ = 0.0d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m0() {
                this.bitField0_ &= -513;
                this.bidfloorcur_ = getDefaultInstance().getBidfloorcur();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void n0() {
                this.bitField0_ &= -1025;
                this.clickbrowser_ = false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static c newBuilder() {
                return (c) DEFAULT_INSTANCE.createBuilder();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void o0() {
                this.bitField0_ &= -17;
                this.displaymanager_ = getDefaultInstance().getDisplaymanager();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void p0() {
                this.bitField0_ &= -33;
                this.displaymanagerver_ = getDefaultInstance().getDisplaymanagerver();
            }

            public static Imp parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Imp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Imp parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Imp> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void q0() {
                this.bitField0_ &= -65537;
                this.exp_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void r0() {
                this.bitField0_ &= -2;
                this.id_ = getDefaultInstance().getId();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void s0() {
                this.iframebuster_ = GeneratedMessageLite.emptyProtobufList();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void t0() {
                this.bitField0_ &= -65;
                this.instl_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void u0() {
                this.metric_ = GeneratedMessageLite.emptyProtobufList();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void v0() {
                this.native_ = null;
                this.bitField0_ &= -32769;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void w0() {
                this.pmp_ = null;
                this.bitField0_ &= -16385;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void x0() {
                this.bitField0_ &= -4097;
                this.rwdd_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void y0() {
                this.bitField0_ &= -2049;
                this.secure_ = false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void z0() {
                this.bitField0_ &= -8193;
                this.ssai_ = 0;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47515a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Imp();
                    case 2:
                        return new c();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0002\u0007\u0001ᔈ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004ဈ\u0004\u0005ဈ\u0005\u0006ဇ\u0006\u0007ဈ\u0007\bက\b\tဈ\t\n\u001a\u000bᐉ\u000e\fဇ\u000b\rᐉ\u000f\u000eင\u0010\u000fᐉ\u0003\u0010ဇ\n\u0011Л\u0012ဇ\f\u0013ဌ\r", new Object[]{"bitField0_", "id_", "banner_", "video_", "displaymanager_", "displaymanagerver_", "instl_", "tagid_", "bidfloor_", "bidfloorcur_", "iframebuster_", "pmp_", "secure_", "native_", "exp_", "audio_", "clickbrowser_", "metric_", Metric.class, "rwdd_", "ssai_", ServerSideAdInsertionType.internalGetVerifier()});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Imp> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (Imp.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public Audio getAudio() {
                Audio audio = this.audio_;
                return audio == null ? Audio.getDefaultInstance() : audio;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public Banner getBanner() {
                Banner banner = this.banner_;
                return banner == null ? Banner.getDefaultInstance() : banner;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public double getBidfloor() {
                return this.bidfloor_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public String getBidfloorcur() {
                return this.bidfloorcur_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public ByteString getBidfloorcurBytes() {
                return ByteString.copyFromUtf8(this.bidfloorcur_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean getClickbrowser() {
                return this.clickbrowser_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public String getDisplaymanager() {
                return this.displaymanager_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public ByteString getDisplaymanagerBytes() {
                return ByteString.copyFromUtf8(this.displaymanager_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public String getDisplaymanagerver() {
                return this.displaymanagerver_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public ByteString getDisplaymanagerverBytes() {
                return ByteString.copyFromUtf8(this.displaymanagerver_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public int getExp() {
                return this.exp_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public String getId() {
                return this.id_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public ByteString getIdBytes() {
                return ByteString.copyFromUtf8(this.id_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public String getIframebuster(int i10) {
                return this.iframebuster_.get(i10);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public ByteString getIframebusterBytes(int i10) {
                return ByteString.copyFromUtf8(this.iframebuster_.get(i10));
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public int getIframebusterCount() {
                return this.iframebuster_.size();
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public List<String> getIframebusterList() {
                return this.iframebuster_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean getInstl() {
                return this.instl_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public Metric getMetric(int i10) {
                return this.metric_.get(i10);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public int getMetricCount() {
                return this.metric_.size();
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public List<Metric> getMetricList() {
                return this.metric_;
            }

            public d getMetricOrBuilder(int i10) {
                return this.metric_.get(i10);
            }

            public List<? extends d> getMetricOrBuilderList() {
                return this.metric_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public Native getNative() {
                Native r02 = this.native_;
                return r02 == null ? Native.getDefaultInstance() : r02;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public Pmp getPmp() {
                Pmp pmp = this.pmp_;
                return pmp == null ? Pmp.getDefaultInstance() : pmp;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean getRwdd() {
                return this.rwdd_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean getSecure() {
                return this.secure_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public ServerSideAdInsertionType getSsai() {
                ServerSideAdInsertionType serverSideAdInsertionTypeForNumber = ServerSideAdInsertionType.forNumber(this.ssai_);
                return serverSideAdInsertionTypeForNumber == null ? ServerSideAdInsertionType.SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN : serverSideAdInsertionTypeForNumber;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public String getTagid() {
                return this.tagid_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public ByteString getTagidBytes() {
                return ByteString.copyFromUtf8(this.tagid_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public Video getVideo() {
                Video video = this.video_;
                return video == null ? Video.getDefaultInstance() : video;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasAudio() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasBanner() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasBidfloor() {
                return (this.bitField0_ & 256) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasBidfloorcur() {
                return (this.bitField0_ & 512) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasClickbrowser() {
                return (this.bitField0_ & 1024) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasDisplaymanager() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasDisplaymanagerver() {
                return (this.bitField0_ & 32) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasExp() {
                return (this.bitField0_ & 65536) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasId() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasInstl() {
                return (this.bitField0_ & 64) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasNative() {
                return (this.bitField0_ & 32768) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasPmp() {
                return (this.bitField0_ & 16384) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasRwdd() {
                return (this.bitField0_ & 4096) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasSecure() {
                return (this.bitField0_ & 2048) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasSsai() {
                return (this.bitField0_ & 8192) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasTagid() {
                return (this.bitField0_ & 128) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.d
            public boolean hasVideo() {
                return (this.bitField0_ & 4) != 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static c newBuilder(Imp imp) {
                return (c) DEFAULT_INSTANCE.createBuilder(imp);
            }

            public static Imp parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Imp) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Imp parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Imp parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Imp parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Imp parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Imp parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Imp parseFrom(InputStream inputStream) throws IOException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Imp parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Imp parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Imp parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Imp) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Regs extends GeneratedMessageLite<Regs, a> implements e {
            public static final int COPPA_FIELD_NUMBER = 1;
            private static final Regs DEFAULT_INSTANCE;
            public static final int EXT_FIELD_NUMBER = 2;
            private static volatile Parser<Regs> PARSER;
            private int bitField0_;
            private boolean coppa_;
            private Ext ext_;
            private byte memoizedIsInitialized = 2;

            public static final class Ext extends GeneratedMessageLite<Ext, a> implements b {
                public static final int CCPA_FIELD_NUMBER = 1;
                private static final Ext DEFAULT_INSTANCE;
                public static final int GDPR_FIELD_NUMBER = 2;
                private static volatile Parser<Ext> PARSER = null;
                public static final int US_PRIVACY_FIELD_NUMBER = 3;
                private int bitField0_;
                private int ccpa_;
                private int gdpr_;
                private byte memoizedIsInitialized = 2;
                private String usPrivacy_ = "";

                public static final class a extends GeneratedMessageLite.Builder implements b {
                    public a clearCcpa() {
                        copyOnWrite();
                        ((Ext) this.instance).i();
                        return this;
                    }

                    public a clearGdpr() {
                        copyOnWrite();
                        ((Ext) this.instance).j();
                        return this;
                    }

                    public a clearUsPrivacy() {
                        copyOnWrite();
                        ((Ext) this.instance).k();
                        return this;
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                    public int getCcpa() {
                        return ((Ext) this.instance).getCcpa();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                    public int getGdpr() {
                        return ((Ext) this.instance).getGdpr();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                    public String getUsPrivacy() {
                        return ((Ext) this.instance).getUsPrivacy();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                    public ByteString getUsPrivacyBytes() {
                        return ((Ext) this.instance).getUsPrivacyBytes();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                    public boolean hasCcpa() {
                        return ((Ext) this.instance).hasCcpa();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                    public boolean hasGdpr() {
                        return ((Ext) this.instance).hasGdpr();
                    }

                    @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                    public boolean hasUsPrivacy() {
                        return ((Ext) this.instance).hasUsPrivacy();
                    }

                    public a setCcpa(int i10) {
                        copyOnWrite();
                        ((Ext) this.instance).l(i10);
                        return this;
                    }

                    public a setGdpr(int i10) {
                        copyOnWrite();
                        ((Ext) this.instance).m(i10);
                        return this;
                    }

                    public a setUsPrivacy(String str) {
                        copyOnWrite();
                        ((Ext) this.instance).n(str);
                        return this;
                    }

                    public a setUsPrivacyBytes(ByteString byteString) {
                        copyOnWrite();
                        ((Ext) this.instance).o(byteString);
                        return this;
                    }

                    private a() {
                        super(Ext.DEFAULT_INSTANCE);
                    }
                }

                static {
                    Ext ext = new Ext();
                    DEFAULT_INSTANCE = ext;
                    GeneratedMessageLite.registerDefaultInstance(Ext.class, ext);
                }

                private Ext() {
                }

                public static Ext getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void i() {
                    this.bitField0_ &= -2;
                    this.ccpa_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void j() {
                    this.bitField0_ &= -3;
                    this.gdpr_ = 0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void k() {
                    this.bitField0_ &= -5;
                    this.usPrivacy_ = getDefaultInstance().getUsPrivacy();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void l(int i10) {
                    this.bitField0_ |= 1;
                    this.ccpa_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void m(int i10) {
                    this.bitField0_ |= 2;
                    this.gdpr_ = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void n(String str) {
                    str.getClass();
                    this.bitField0_ |= 4;
                    this.usPrivacy_ = str;
                }

                public static a newBuilder() {
                    return DEFAULT_INSTANCE.createBuilder();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void o(ByteString byteString) {
                    this.usPrivacy_ = byteString.toStringUtf8();
                    this.bitField0_ |= 4;
                }

                public static Ext parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return (Ext) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Ext parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Ext> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                @Override // com.google.protobuf.GeneratedMessageLite
                protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a.f47515a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Ext();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔈ\u0002", new Object[]{"bitField0_", "ccpa_", "gdpr_", "usPrivacy_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Ext> defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                synchronized (Ext.class) {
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
                            return Byte.valueOf(this.memoizedIsInitialized);
                        case 7:
                            this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                            return null;
                        default:
                            throw new UnsupportedOperationException();
                    }
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                public int getCcpa() {
                    return this.ccpa_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                public int getGdpr() {
                    return this.gdpr_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                public String getUsPrivacy() {
                    return this.usPrivacy_;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                public ByteString getUsPrivacyBytes() {
                    return ByteString.copyFromUtf8(this.usPrivacy_);
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                public boolean hasCcpa() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                public boolean hasGdpr() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.Regs.b
                public boolean hasUsPrivacy() {
                    return (this.bitField0_ & 4) != 0;
                }

                public static a newBuilder(Ext ext) {
                    return DEFAULT_INSTANCE.createBuilder(ext);
                }

                public static Ext parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Ext) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Ext parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Ext parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Ext parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Ext parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Ext parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Ext parseFrom(InputStream inputStream) throws IOException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Ext parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Ext parseFrom(CodedInputStream codedInputStream) throws IOException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Ext parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    return (Ext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder implements e {
                public a clearCoppa() {
                    copyOnWrite();
                    ((Regs) this.instance).g();
                    return this;
                }

                public a clearExt() {
                    copyOnWrite();
                    ((Regs) this.instance).h();
                    return this;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.e
                public boolean getCoppa() {
                    return ((Regs) this.instance).getCoppa();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.e
                public Ext getExt() {
                    return ((Regs) this.instance).getExt();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.e
                public boolean hasCoppa() {
                    return ((Regs) this.instance).hasCoppa();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.e
                public boolean hasExt() {
                    return ((Regs) this.instance).hasExt();
                }

                public a mergeExt(Ext ext) {
                    copyOnWrite();
                    ((Regs) this.instance).i(ext);
                    return this;
                }

                public a setCoppa(boolean z10) {
                    copyOnWrite();
                    ((Regs) this.instance).j(z10);
                    return this;
                }

                public a setExt(Ext ext) {
                    copyOnWrite();
                    ((Regs) this.instance).k(ext);
                    return this;
                }

                private a() {
                    super(Regs.DEFAULT_INSTANCE);
                }

                public a setExt(Ext.a aVar) {
                    copyOnWrite();
                    ((Regs) this.instance).k((Ext) aVar.build());
                    return this;
                }
            }

            public interface b extends MessageLiteOrBuilder {
                int getCcpa();

                int getGdpr();

                String getUsPrivacy();

                ByteString getUsPrivacyBytes();

                boolean hasCcpa();

                boolean hasGdpr();

                boolean hasUsPrivacy();
            }

            static {
                Regs regs = new Regs();
                DEFAULT_INSTANCE = regs;
                GeneratedMessageLite.registerDefaultInstance(Regs.class, regs);
            }

            private Regs() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g() {
                this.bitField0_ &= -2;
                this.coppa_ = false;
            }

            public static Regs getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h() {
                this.ext_ = null;
                this.bitField0_ &= -3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i(Ext ext) {
                ext.getClass();
                Ext ext2 = this.ext_;
                if (ext2 == null || ext2 == Ext.getDefaultInstance()) {
                    this.ext_ = ext;
                } else {
                    this.ext_ = (Ext) ((Ext.a) Ext.newBuilder(this.ext_).mergeFrom(ext)).buildPartial();
                }
                this.bitField0_ |= 2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void j(boolean z10) {
                this.bitField0_ |= 1;
                this.coppa_ = z10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k(Ext ext) {
                ext.getClass();
                this.ext_ = ext;
                this.bitField0_ |= 2;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Regs parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Regs) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Regs parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Regs> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47515a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Regs();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဇ\u0000\u0002ᐉ\u0001", new Object[]{"bitField0_", "coppa_", R5.f35676b});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Regs> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (Regs.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.e
            public boolean getCoppa() {
                return this.coppa_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.e
            public Ext getExt() {
                Ext ext = this.ext_;
                return ext == null ? Ext.getDefaultInstance() : ext;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.e
            public boolean hasCoppa() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.e
            public boolean hasExt() {
                return (this.bitField0_ & 2) != 0;
            }

            public static a newBuilder(Regs regs) {
                return DEFAULT_INSTANCE.createBuilder(regs);
            }

            public static Regs parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Regs) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Regs parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Regs parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Regs parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Regs parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Regs parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Regs parseFrom(InputStream inputStream) throws IOException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Regs parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Regs parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Regs parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Regs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class User extends GeneratedMessageLite<User, a> implements f {
            private static final User DEFAULT_INSTANCE;
            public static final int ID_FIELD_NUMBER = 1;
            private static volatile Parser<User> PARSER;
            private int bitField0_;
            private byte memoizedIsInitialized = 2;
            private String id_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements f {
                public a clearId() {
                    copyOnWrite();
                    ((User) this.instance).e();
                    return this;
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.f
                public String getId() {
                    return ((User) this.instance).getId();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.f
                public ByteString getIdBytes() {
                    return ((User) this.instance).getIdBytes();
                }

                @Override // com.moloco.sdk.BidRequest.SdkBidRequest.f
                public boolean hasId() {
                    return ((User) this.instance).hasId();
                }

                public a setId(String str) {
                    copyOnWrite();
                    ((User) this.instance).f(str);
                    return this;
                }

                public a setIdBytes(ByteString byteString) {
                    copyOnWrite();
                    ((User) this.instance).g(byteString);
                    return this;
                }

                private a() {
                    super(User.DEFAULT_INSTANCE);
                }
            }

            static {
                User user = new User();
                DEFAULT_INSTANCE = user;
                GeneratedMessageLite.registerDefaultInstance(User.class, user);
            }

            private User() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                this.bitField0_ &= -2;
                this.id_ = getDefaultInstance().getId();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.id_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g(ByteString byteString) {
                this.id_ = byteString.toStringUtf8();
                this.bitField0_ |= 1;
            }

            public static User getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static User parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (User) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static User parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<User> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47515a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new User();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᔈ\u0000", new Object[]{"bitField0_", "id_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<User> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (User.class) {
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
                        return Byte.valueOf(this.memoizedIsInitialized);
                    case 7:
                        this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.f
            public String getId() {
                return this.id_;
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.f
            public ByteString getIdBytes() {
                return ByteString.copyFromUtf8(this.id_);
            }

            @Override // com.moloco.sdk.BidRequest.SdkBidRequest.f
            public boolean hasId() {
                return (this.bitField0_ & 1) != 0;
            }

            public static a newBuilder(User user) {
                return DEFAULT_INSTANCE.createBuilder(user);
            }

            public static User parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (User) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static User parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static User parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static User parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static User parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static User parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static User parseFrom(InputStream inputStream) throws IOException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static User parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static User parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static User parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (User) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public interface a extends MessageLiteOrBuilder {
            String getBundle();

            ByteString getBundleBytes();

            String getVer();

            ByteString getVerBytes();

            boolean hasBundle();

            boolean hasVer();
        }

        public static final class b extends GeneratedMessageLite.Builder implements b {
            public b clearApp() {
                copyOnWrite();
                ((SdkBidRequest) this.instance).s();
                return this;
            }

            public b clearDevice() {
                copyOnWrite();
                ((SdkBidRequest) this.instance).t();
                return this;
            }

            public b clearImp() {
                copyOnWrite();
                ((SdkBidRequest) this.instance).u();
                return this;
            }

            public b clearRegs() {
                copyOnWrite();
                ((SdkBidRequest) this.instance).v();
                return this;
            }

            public b clearTmax() {
                copyOnWrite();
                ((SdkBidRequest) this.instance).w();
                return this;
            }

            public b clearUser() {
                copyOnWrite();
                ((SdkBidRequest) this.instance).x();
                return this;
            }

            @Override // com.moloco.sdk.BidRequest.b
            public App getApp() {
                return ((SdkBidRequest) this.instance).getApp();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public Device getDevice() {
                return ((SdkBidRequest) this.instance).getDevice();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public Imp getImp() {
                return ((SdkBidRequest) this.instance).getImp();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public Regs getRegs() {
                return ((SdkBidRequest) this.instance).getRegs();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public int getTmax() {
                return ((SdkBidRequest) this.instance).getTmax();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public User getUser() {
                return ((SdkBidRequest) this.instance).getUser();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public boolean hasApp() {
                return ((SdkBidRequest) this.instance).hasApp();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public boolean hasDevice() {
                return ((SdkBidRequest) this.instance).hasDevice();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public boolean hasImp() {
                return ((SdkBidRequest) this.instance).hasImp();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public boolean hasRegs() {
                return ((SdkBidRequest) this.instance).hasRegs();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public boolean hasTmax() {
                return ((SdkBidRequest) this.instance).hasTmax();
            }

            @Override // com.moloco.sdk.BidRequest.b
            public boolean hasUser() {
                return ((SdkBidRequest) this.instance).hasUser();
            }

            public b mergeApp(App app2) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).y(app2);
                return this;
            }

            public b mergeDevice(Device device) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).z(device);
                return this;
            }

            public b mergeImp(Imp imp) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).A(imp);
                return this;
            }

            public b mergeRegs(Regs regs) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).B(regs);
                return this;
            }

            public b mergeUser(User user) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).C(user);
                return this;
            }

            public b setApp(App app2) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).D(app2);
                return this;
            }

            public b setDevice(Device device) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).E(device);
                return this;
            }

            public b setImp(Imp imp) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).F(imp);
                return this;
            }

            public b setRegs(Regs regs) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).G(regs);
                return this;
            }

            public b setTmax(int i10) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).H(i10);
                return this;
            }

            public b setUser(User user) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).I(user);
                return this;
            }

            private b() {
                super(SdkBidRequest.DEFAULT_INSTANCE);
            }

            public b setApp(App.a aVar) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).D((App) aVar.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b setDevice(Device.a aVar) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).E((Device) aVar.build());
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b setImp(Imp.c cVar) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).F((Imp) cVar.build());
                return this;
            }

            public b setRegs(Regs.a aVar) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).G((Regs) aVar.build());
                return this;
            }

            public b setUser(User.a aVar) {
                copyOnWrite();
                ((SdkBidRequest) this.instance).I((User) aVar.build());
                return this;
            }
        }

        public interface c extends GeneratedMessageLite.ExtendableMessageOrBuilder {
            String getCarrier();

            ByteString getCarrierBytes();

            Device.ConnectionType getConnectiontype();

            Device.DeviceType getDevicetype();

            @Deprecated
            String getDidmd5();

            @Deprecated
            ByteString getDidmd5Bytes();

            @Deprecated
            String getDidsha1();

            @Deprecated
            ByteString getDidsha1Bytes();

            boolean getDnt();

            @Deprecated
            String getDpidmd5();

            @Deprecated
            ByteString getDpidmd5Bytes();

            @Deprecated
            String getDpidsha1();

            @Deprecated
            ByteString getDpidsha1Bytes();

            String getFlashver();

            ByteString getFlashverBytes();

            Device.Geo getGeo();

            boolean getGeofetch();

            int getH();

            String getHwv();

            ByteString getHwvBytes();

            String getIfa();

            ByteString getIfaBytes();

            String getIp();

            ByteString getIpBytes();

            String getIpv6();

            ByteString getIpv6Bytes();

            boolean getJs();

            String getLangb();

            ByteString getLangbBytes();

            String getLanguage();

            ByteString getLanguageBytes();

            boolean getLmt();

            @Deprecated
            String getMacmd5();

            @Deprecated
            ByteString getMacmd5Bytes();

            @Deprecated
            String getMacsha1();

            @Deprecated
            ByteString getMacsha1Bytes();

            String getMake();

            ByteString getMakeBytes();

            String getMccmnc();

            ByteString getMccmncBytes();

            String getModel();

            ByteString getModelBytes();

            String getOs();

            ByteString getOsBytes();

            String getOsv();

            ByteString getOsvBytes();

            int getPpi();

            double getPxratio();

            Device.UserAgent getSua();

            String getUa();

            ByteString getUaBytes();

            int getW();

            boolean hasCarrier();

            boolean hasConnectiontype();

            boolean hasDevicetype();

            @Deprecated
            boolean hasDidmd5();

            @Deprecated
            boolean hasDidsha1();

            boolean hasDnt();

            @Deprecated
            boolean hasDpidmd5();

            @Deprecated
            boolean hasDpidsha1();

            boolean hasFlashver();

            boolean hasGeo();

            boolean hasGeofetch();

            boolean hasH();

            boolean hasHwv();

            boolean hasIfa();

            boolean hasIp();

            boolean hasIpv6();

            boolean hasJs();

            boolean hasLangb();

            boolean hasLanguage();

            boolean hasLmt();

            @Deprecated
            boolean hasMacmd5();

            @Deprecated
            boolean hasMacsha1();

            boolean hasMake();

            boolean hasMccmnc();

            boolean hasModel();

            boolean hasOs();

            boolean hasOsv();

            boolean hasPpi();

            boolean hasPxratio();

            boolean hasSua();

            boolean hasUa();

            boolean hasW();
        }

        public interface d extends GeneratedMessageLite.ExtendableMessageOrBuilder {
            Imp.Audio getAudio();

            Imp.Banner getBanner();

            double getBidfloor();

            String getBidfloorcur();

            ByteString getBidfloorcurBytes();

            boolean getClickbrowser();

            String getDisplaymanager();

            ByteString getDisplaymanagerBytes();

            String getDisplaymanagerver();

            ByteString getDisplaymanagerverBytes();

            int getExp();

            String getId();

            ByteString getIdBytes();

            String getIframebuster(int i10);

            ByteString getIframebusterBytes(int i10);

            int getIframebusterCount();

            List<String> getIframebusterList();

            boolean getInstl();

            Imp.Metric getMetric(int i10);

            int getMetricCount();

            List<Imp.Metric> getMetricList();

            Imp.Native getNative();

            Imp.Pmp getPmp();

            boolean getRwdd();

            boolean getSecure();

            Imp.ServerSideAdInsertionType getSsai();

            String getTagid();

            ByteString getTagidBytes();

            Imp.Video getVideo();

            boolean hasAudio();

            boolean hasBanner();

            boolean hasBidfloor();

            boolean hasBidfloorcur();

            boolean hasClickbrowser();

            boolean hasDisplaymanager();

            boolean hasDisplaymanagerver();

            boolean hasExp();

            boolean hasId();

            boolean hasInstl();

            boolean hasNative();

            boolean hasPmp();

            boolean hasRwdd();

            boolean hasSecure();

            boolean hasSsai();

            boolean hasTagid();

            boolean hasVideo();
        }

        public interface e extends MessageLiteOrBuilder {
            boolean getCoppa();

            Regs.Ext getExt();

            boolean hasCoppa();

            boolean hasExt();
        }

        public interface f extends MessageLiteOrBuilder {
            String getId();

            ByteString getIdBytes();

            boolean hasId();
        }

        static {
            SdkBidRequest sdkBidRequest = new SdkBidRequest();
            DEFAULT_INSTANCE = sdkBidRequest;
            GeneratedMessageLite.registerDefaultInstance(SdkBidRequest.class, sdkBidRequest);
        }

        private SdkBidRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void A(Imp imp) {
            imp.getClass();
            Imp imp2 = this.imp_;
            if (imp2 == null || imp2 == Imp.getDefaultInstance()) {
                this.imp_ = imp;
            } else {
                this.imp_ = (Imp) ((Imp.c) Imp.newBuilder(this.imp_).mergeFrom(imp)).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B(Regs regs) {
            regs.getClass();
            Regs regs2 = this.regs_;
            if (regs2 == null || regs2 == Regs.getDefaultInstance()) {
                this.regs_ = regs;
            } else {
                this.regs_ = (Regs) ((Regs.a) Regs.newBuilder(this.regs_).mergeFrom(regs)).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C(User user) {
            user.getClass();
            User user2 = this.user_;
            if (user2 == null || user2 == User.getDefaultInstance()) {
                this.user_ = user;
            } else {
                this.user_ = (User) ((User.a) User.newBuilder(this.user_).mergeFrom(user)).buildPartial();
            }
            this.bitField0_ |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void D(App app2) {
            app2.getClass();
            this.app_ = app2;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(Device device) {
            device.getClass();
            this.device_ = device;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(Imp imp) {
            imp.getClass();
            this.imp_ = imp;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(Regs regs) {
            regs.getClass();
            this.regs_ = regs;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void H(int i10) {
            this.bitField0_ |= 16;
            this.tmax_ = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I(User user) {
            user.getClass();
            this.user_ = user;
            this.bitField0_ |= 32;
        }

        public static SdkBidRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SdkBidRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SdkBidRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SdkBidRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SdkBidRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s() {
            this.app_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            this.device_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u() {
            this.imp_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v() {
            this.regs_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w() {
            this.bitField0_ &= -17;
            this.tmax_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x() {
            this.user_ = null;
            this.bitField0_ &= -33;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(App app2) {
            app2.getClass();
            App app3 = this.app_;
            if (app3 == null || app3 == App.getDefaultInstance()) {
                this.app_ = app2;
            } else {
                this.app_ = (App) ((App.a) App.newBuilder(this.app_).mergeFrom(app2)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public void z(Device device) {
            device.getClass();
            Device device2 = this.device_;
            if (device2 == null || device2 == Device.getDefaultInstance()) {
                this.device_ = device;
            } else {
                this.device_ = (Device) ((Device.a) Device.newBuilder(this.device_).mergeFrom(device)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47515a[methodToInvoke.ordinal()]) {
                case 1:
                    return new SdkBidRequest();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0005\u0001ᔉ\u0000\u0002ᔉ\u0001\u0003ᔉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006ᐉ\u0005", new Object[]{"bitField0_", "app_", "device_", "imp_", "regs_", "tmax_", "user_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SdkBidRequest> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (SdkBidRequest.class) {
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
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.moloco.sdk.BidRequest.b
        public App getApp() {
            App app2 = this.app_;
            return app2 == null ? App.getDefaultInstance() : app2;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public Device getDevice() {
            Device device = this.device_;
            return device == null ? Device.getDefaultInstance() : device;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public Imp getImp() {
            Imp imp = this.imp_;
            return imp == null ? Imp.getDefaultInstance() : imp;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public Regs getRegs() {
            Regs regs = this.regs_;
            return regs == null ? Regs.getDefaultInstance() : regs;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public int getTmax() {
            return this.tmax_;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public User getUser() {
            User user = this.user_;
            return user == null ? User.getDefaultInstance() : user;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public boolean hasApp() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public boolean hasDevice() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public boolean hasImp() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public boolean hasRegs() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public boolean hasTmax() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.moloco.sdk.BidRequest.b
        public boolean hasUser() {
            return (this.bitField0_ & 32) != 0;
        }

        public static b newBuilder(SdkBidRequest sdkBidRequest) {
            return DEFAULT_INSTANCE.createBuilder(sdkBidRequest);
        }

        public static SdkBidRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SdkBidRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SdkBidRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SdkBidRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SdkBidRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SdkBidRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SdkBidRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SdkBidRequest parseFrom(InputStream inputStream) throws IOException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SdkBidRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SdkBidRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SdkBidRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SdkBidRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47515a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f47515a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47515a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47515a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f47515a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47515a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f47515a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f47515a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface b extends MessageLiteOrBuilder {
        SdkBidRequest.App getApp();

        SdkBidRequest.Device getDevice();

        SdkBidRequest.Imp getImp();

        SdkBidRequest.Regs getRegs();

        int getTmax();

        SdkBidRequest.User getUser();

        boolean hasApp();

        boolean hasDevice();

        boolean hasImp();

        boolean hasRegs();

        boolean hasTmax();

        boolean hasUser();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
