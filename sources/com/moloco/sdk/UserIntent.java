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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class UserIntent {

    public static final class UserAdInteractionExt extends GeneratedMessageLite<UserAdInteractionExt, c> implements b {
        public static final int ADVERTISING_ID_FIELD_NUMBER = 3;
        public static final int APP_BACKGROUNDING_INTERACTION_FIELD_NUMBER = 103;
        public static final int APP_FIELD_NUMBER = 5;
        public static final int APP_FOREGROUNDING_INTERACTION_FIELD_NUMBER = 102;
        public static final int CLICK_INTERACTION_FIELD_NUMBER = 101;
        public static final int CLIENT_TIMESTAMP_FIELD_NUMBER = 2;
        private static final UserAdInteractionExt DEFAULT_INSTANCE;
        public static final int DEVICE_FIELD_NUMBER = 4;
        public static final int IMP_INTERACTION_FIELD_NUMBER = 100;
        public static final int MREF_FIELD_NUMBER = 1;
        public static final int NETWORK_FIELD_NUMBER = 6;
        private static volatile Parser<UserAdInteractionExt> PARSER = null;
        public static final int SDK_FIELD_NUMBER = 7;
        private App app_;
        private long clientTimestamp_;
        private Device device_;
        private Object infoExt_;
        private Network network_;
        private MolocoSDK sdk_;
        private int infoExtCase_ = 0;
        private String mref_ = "";
        private String advertisingId_ = "";

        public static final class App extends GeneratedMessageLite<App, a> implements b {
            private static final App DEFAULT_INSTANCE;
            public static final int ID_FIELD_NUMBER = 1;
            private static volatile Parser<App> PARSER = null;
            public static final int VER_FIELD_NUMBER = 2;
            private String id_ = "";
            private String ver_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements b {
                public a clearId() {
                    copyOnWrite();
                    ((App) this.instance).h();
                    return this;
                }

                public a clearVer() {
                    copyOnWrite();
                    ((App) this.instance).i();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.b
                public String getId() {
                    return ((App) this.instance).getId();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.b
                public ByteString getIdBytes() {
                    return ((App) this.instance).getIdBytes();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.b
                public String getVer() {
                    return ((App) this.instance).getVer();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.b
                public ByteString getVerBytes() {
                    return ((App) this.instance).getVerBytes();
                }

                public a setId(String str) {
                    copyOnWrite();
                    ((App) this.instance).j(str);
                    return this;
                }

                public a setIdBytes(ByteString byteString) {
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
                this.id_ = getDefaultInstance().getId();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i() {
                this.ver_ = getDefaultInstance().getVer();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void j(String str) {
                str.getClass();
                this.id_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.id_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l(String str) {
                str.getClass();
                this.ver_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.ver_ = byteString.toStringUtf8();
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
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new App();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"id_", "ver_"});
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
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.b
            public String getId() {
                return this.id_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.b
            public ByteString getIdBytes() {
                return ByteString.copyFromUtf8(this.id_);
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.b
            public String getVer() {
                return this.ver_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.b
            public ByteString getVerBytes() {
                return ByteString.copyFromUtf8(this.ver_);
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

        public static final class AppBackgroundingInteraction extends GeneratedMessageLite<AppBackgroundingInteraction, a> implements MessageLiteOrBuilder {
            private static final AppBackgroundingInteraction DEFAULT_INSTANCE;
            private static volatile Parser<AppBackgroundingInteraction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
                private a() {
                    super(AppBackgroundingInteraction.DEFAULT_INSTANCE);
                }
            }

            static {
                AppBackgroundingInteraction appBackgroundingInteraction = new AppBackgroundingInteraction();
                DEFAULT_INSTANCE = appBackgroundingInteraction;
                GeneratedMessageLite.registerDefaultInstance(AppBackgroundingInteraction.class, appBackgroundingInteraction);
            }

            private AppBackgroundingInteraction() {
            }

            public static AppBackgroundingInteraction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static AppBackgroundingInteraction parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static AppBackgroundingInteraction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<AppBackgroundingInteraction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new AppBackgroundingInteraction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<AppBackgroundingInteraction> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (AppBackgroundingInteraction.class) {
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

            public static a newBuilder(AppBackgroundingInteraction appBackgroundingInteraction) {
                return DEFAULT_INSTANCE.createBuilder(appBackgroundingInteraction);
            }

            public static AppBackgroundingInteraction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static AppBackgroundingInteraction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static AppBackgroundingInteraction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static AppBackgroundingInteraction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static AppBackgroundingInteraction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static AppBackgroundingInteraction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static AppBackgroundingInteraction parseFrom(InputStream inputStream) throws IOException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static AppBackgroundingInteraction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static AppBackgroundingInteraction parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static AppBackgroundingInteraction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AppBackgroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class AppForegroundingInteraction extends GeneratedMessageLite<AppForegroundingInteraction, a> implements a {
            public static final int BG_TS_MS_FIELD_NUMBER = 1;
            private static final AppForegroundingInteraction DEFAULT_INSTANCE;
            private static volatile Parser<AppForegroundingInteraction> PARSER;
            private long bgTsMs_;

            public static final class a extends GeneratedMessageLite.Builder implements a {
                public a clearBgTsMs() {
                    copyOnWrite();
                    ((AppForegroundingInteraction) this.instance).d();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.a
                public long getBgTsMs() {
                    return ((AppForegroundingInteraction) this.instance).getBgTsMs();
                }

                public a setBgTsMs(long j10) {
                    copyOnWrite();
                    ((AppForegroundingInteraction) this.instance).e(j10);
                    return this;
                }

                private a() {
                    super(AppForegroundingInteraction.DEFAULT_INSTANCE);
                }
            }

            static {
                AppForegroundingInteraction appForegroundingInteraction = new AppForegroundingInteraction();
                DEFAULT_INSTANCE = appForegroundingInteraction;
                GeneratedMessageLite.registerDefaultInstance(AppForegroundingInteraction.class, appForegroundingInteraction);
            }

            private AppForegroundingInteraction() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d() {
                this.bgTsMs_ = 0L;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e(long j10) {
                this.bgTsMs_ = j10;
            }

            public static AppForegroundingInteraction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static AppForegroundingInteraction parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static AppForegroundingInteraction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<AppForegroundingInteraction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new AppForegroundingInteraction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"bgTsMs_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<AppForegroundingInteraction> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (AppForegroundingInteraction.class) {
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

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.a
            public long getBgTsMs() {
                return this.bgTsMs_;
            }

            public static a newBuilder(AppForegroundingInteraction appForegroundingInteraction) {
                return DEFAULT_INSTANCE.createBuilder(appForegroundingInteraction);
            }

            public static AppForegroundingInteraction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static AppForegroundingInteraction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static AppForegroundingInteraction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static AppForegroundingInteraction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static AppForegroundingInteraction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static AppForegroundingInteraction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static AppForegroundingInteraction parseFrom(InputStream inputStream) throws IOException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static AppForegroundingInteraction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static AppForegroundingInteraction parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static AppForegroundingInteraction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (AppForegroundingInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Button extends GeneratedMessageLite<Button, a> implements d {
            private static final Button DEFAULT_INSTANCE;
            private static volatile Parser<Button> PARSER = null;
            public static final int POS_FIELD_NUMBER = 2;
            public static final int SIZE_FIELD_NUMBER = 3;
            public static final int TYPE_FIELD_NUMBER = 1;
            private Position pos_;
            private Size size_;
            private int type_;

            public enum Type implements Internal.EnumLite {
                NONE(0),
                CLOSE(1),
                SKIP(2),
                MUTE(3),
                UNMUTE(4),
                CTA(5),
                REPLAY(6),
                DEC_SKIP(7),
                AD_BADGE(8),
                UNRECOGNIZED(-1);


                /* JADX INFO: renamed from: l, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47640l = new a();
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
                    static final Internal.EnumVerifier f47642a = new b();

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
                    switch (i10) {
                        case 0:
                            return NONE;
                        case 1:
                            return CLOSE;
                        case 2:
                            return SKIP;
                        case 3:
                            return MUTE;
                        case 4:
                            return UNMUTE;
                        case 5:
                            return CTA;
                        case 6:
                            return REPLAY;
                        case 7:
                            return DEC_SKIP;
                        case 8:
                            return AD_BADGE;
                        default:
                            return null;
                    }
                }

                public static Internal.EnumLiteMap<Type> internalGetValueMap() {
                    return f47640l;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47642a;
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

            public static final class a extends GeneratedMessageLite.Builder implements d {
                public a clearPos() {
                    copyOnWrite();
                    ((Button) this.instance).k();
                    return this;
                }

                public a clearSize() {
                    copyOnWrite();
                    ((Button) this.instance).l();
                    return this;
                }

                public a clearType() {
                    copyOnWrite();
                    ((Button) this.instance).clearType();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
                public Position getPos() {
                    return ((Button) this.instance).getPos();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
                public Size getSize() {
                    return ((Button) this.instance).getSize();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
                public Type getType() {
                    return ((Button) this.instance).getType();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
                public int getTypeValue() {
                    return ((Button) this.instance).getTypeValue();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
                public boolean hasPos() {
                    return ((Button) this.instance).hasPos();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
                public boolean hasSize() {
                    return ((Button) this.instance).hasSize();
                }

                public a mergePos(Position position) {
                    copyOnWrite();
                    ((Button) this.instance).m(position);
                    return this;
                }

                public a mergeSize(Size size) {
                    copyOnWrite();
                    ((Button) this.instance).n(size);
                    return this;
                }

                public a setPos(Position position) {
                    copyOnWrite();
                    ((Button) this.instance).o(position);
                    return this;
                }

                public a setSize(Size size) {
                    copyOnWrite();
                    ((Button) this.instance).p(size);
                    return this;
                }

                public a setType(Type type) {
                    copyOnWrite();
                    ((Button) this.instance).q(type);
                    return this;
                }

                public a setTypeValue(int i10) {
                    copyOnWrite();
                    ((Button) this.instance).setTypeValue(i10);
                    return this;
                }

                private a() {
                    super(Button.DEFAULT_INSTANCE);
                }

                public a setPos(Position.a aVar) {
                    copyOnWrite();
                    ((Button) this.instance).o((Position) aVar.build());
                    return this;
                }

                public a setSize(Size.a aVar) {
                    copyOnWrite();
                    ((Button) this.instance).p((Size) aVar.build());
                    return this;
                }
            }

            static {
                Button button = new Button();
                DEFAULT_INSTANCE = button;
                GeneratedMessageLite.registerDefaultInstance(Button.class, button);
            }

            private Button() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearType() {
                this.type_ = 0;
            }

            public static Button getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k() {
                this.pos_ = null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l() {
                this.size_ = null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m(Position position) {
                position.getClass();
                Position position2 = this.pos_;
                if (position2 == null || position2 == Position.getDefaultInstance()) {
                    this.pos_ = position;
                } else {
                    this.pos_ = (Position) ((Position.a) Position.newBuilder(this.pos_).mergeFrom(position)).buildPartial();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void n(Size size) {
                size.getClass();
                Size size2 = this.size_;
                if (size2 == null || size2 == Size.getDefaultInstance()) {
                    this.size_ = size;
                } else {
                    this.size_ = (Size) ((Size.a) Size.newBuilder(this.size_).mergeFrom(size)).buildPartial();
                }
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void o(Position position) {
                position.getClass();
                this.pos_ = position;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void p(Size size) {
                size.getClass();
                this.size_ = size;
            }

            public static Button parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Button) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Button parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Button> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void q(Type type) {
                this.type_ = type.getNumber();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setTypeValue(int i10) {
                this.type_ = i10;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Button();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\t\u0003\t", new Object[]{"type_", "pos_", "size_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Button> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (Button.class) {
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

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
            public Position getPos() {
                Position position = this.pos_;
                return position == null ? Position.getDefaultInstance() : position;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
            public Size getSize() {
                Size size = this.size_;
                return size == null ? Size.getDefaultInstance() : size;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
            public Type getType() {
                Type typeForNumber = Type.forNumber(this.type_);
                return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
            public int getTypeValue() {
                return this.type_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
            public boolean hasPos() {
                return this.pos_ != null;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.d
            public boolean hasSize() {
                return this.size_ != null;
            }

            public static a newBuilder(Button button) {
                return DEFAULT_INSTANCE.createBuilder(button);
            }

            public static Button parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Button) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Button parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Button parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Button parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Button parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Button parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Button parseFrom(InputStream inputStream) throws IOException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Button parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Button parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Button parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class ClickInteraction extends GeneratedMessageLite<ClickInteraction, a> implements e {
            public static final int BUTTONS_FIELD_NUMBER = 5;
            public static final int CLICK_POS_FIELD_NUMBER = 1;
            private static final ClickInteraction DEFAULT_INSTANCE;
            private static volatile Parser<ClickInteraction> PARSER = null;
            public static final int SCREEN_SIZE_FIELD_NUMBER = 2;
            public static final int VIEW_POS_FIELD_NUMBER = 3;
            public static final int VIEW_SIZE_FIELD_NUMBER = 4;
            private Internal.ProtobufList<Button> buttons_ = GeneratedMessageLite.emptyProtobufList();
            private Position clickPos_;
            private Size screenSize_;
            private Position viewPos_;
            private Size viewSize_;

            public static final class a extends GeneratedMessageLite.Builder implements e {
                public a addAllButtons(Iterable<? extends Button> iterable) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).t(iterable);
                    return this;
                }

                public a addButtons(Button button) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).v(button);
                    return this;
                }

                public a clearButtons() {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).w();
                    return this;
                }

                public a clearClickPos() {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).x();
                    return this;
                }

                public a clearScreenSize() {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).clearScreenSize();
                    return this;
                }

                public a clearViewPos() {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).y();
                    return this;
                }

                public a clearViewSize() {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).z();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public Button getButtons(int i10) {
                    return ((ClickInteraction) this.instance).getButtons(i10);
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public int getButtonsCount() {
                    return ((ClickInteraction) this.instance).getButtonsCount();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public List<Button> getButtonsList() {
                    return Collections.unmodifiableList(((ClickInteraction) this.instance).getButtonsList());
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public Position getClickPos() {
                    return ((ClickInteraction) this.instance).getClickPos();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public Size getScreenSize() {
                    return ((ClickInteraction) this.instance).getScreenSize();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public Position getViewPos() {
                    return ((ClickInteraction) this.instance).getViewPos();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public Size getViewSize() {
                    return ((ClickInteraction) this.instance).getViewSize();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public boolean hasClickPos() {
                    return ((ClickInteraction) this.instance).hasClickPos();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public boolean hasScreenSize() {
                    return ((ClickInteraction) this.instance).hasScreenSize();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public boolean hasViewPos() {
                    return ((ClickInteraction) this.instance).hasViewPos();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
                public boolean hasViewSize() {
                    return ((ClickInteraction) this.instance).hasViewSize();
                }

                public a mergeClickPos(Position position) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).B(position);
                    return this;
                }

                public a mergeScreenSize(Size size) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).C(size);
                    return this;
                }

                public a mergeViewPos(Position position) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).D(position);
                    return this;
                }

                public a mergeViewSize(Size size) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).E(size);
                    return this;
                }

                public a removeButtons(int i10) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).F(i10);
                    return this;
                }

                public a setButtons(int i10, Button button) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).G(i10, button);
                    return this;
                }

                public a setClickPos(Position position) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).H(position);
                    return this;
                }

                public a setScreenSize(Size size) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).I(size);
                    return this;
                }

                public a setViewPos(Position position) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).J(position);
                    return this;
                }

                public a setViewSize(Size size) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).K(size);
                    return this;
                }

                private a() {
                    super(ClickInteraction.DEFAULT_INSTANCE);
                }

                public a addButtons(int i10, Button button) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).u(i10, button);
                    return this;
                }

                public a setButtons(int i10, Button.a aVar) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).G(i10, (Button) aVar.build());
                    return this;
                }

                public a setClickPos(Position.a aVar) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).H((Position) aVar.build());
                    return this;
                }

                public a setScreenSize(Size.a aVar) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).I((Size) aVar.build());
                    return this;
                }

                public a setViewPos(Position.a aVar) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).J((Position) aVar.build());
                    return this;
                }

                public a setViewSize(Size.a aVar) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).K((Size) aVar.build());
                    return this;
                }

                public a addButtons(Button.a aVar) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).v((Button) aVar.build());
                    return this;
                }

                public a addButtons(int i10, Button.a aVar) {
                    copyOnWrite();
                    ((ClickInteraction) this.instance).u(i10, (Button) aVar.build());
                    return this;
                }
            }

            static {
                ClickInteraction clickInteraction = new ClickInteraction();
                DEFAULT_INSTANCE = clickInteraction;
                GeneratedMessageLite.registerDefaultInstance(ClickInteraction.class, clickInteraction);
            }

            private ClickInteraction() {
            }

            private void A() {
                Internal.ProtobufList<Button> protobufList = this.buttons_;
                if (protobufList.isModifiable()) {
                    return;
                }
                this.buttons_ = GeneratedMessageLite.mutableCopy(protobufList);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void B(Position position) {
                position.getClass();
                Position position2 = this.clickPos_;
                if (position2 == null || position2 == Position.getDefaultInstance()) {
                    this.clickPos_ = position;
                } else {
                    this.clickPos_ = (Position) ((Position.a) Position.newBuilder(this.clickPos_).mergeFrom(position)).buildPartial();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void C(Size size) {
                size.getClass();
                Size size2 = this.screenSize_;
                if (size2 == null || size2 == Size.getDefaultInstance()) {
                    this.screenSize_ = size;
                } else {
                    this.screenSize_ = (Size) ((Size.a) Size.newBuilder(this.screenSize_).mergeFrom(size)).buildPartial();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void D(Position position) {
                position.getClass();
                Position position2 = this.viewPos_;
                if (position2 == null || position2 == Position.getDefaultInstance()) {
                    this.viewPos_ = position;
                } else {
                    this.viewPos_ = (Position) ((Position.a) Position.newBuilder(this.viewPos_).mergeFrom(position)).buildPartial();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void E(Size size) {
                size.getClass();
                Size size2 = this.viewSize_;
                if (size2 == null || size2 == Size.getDefaultInstance()) {
                    this.viewSize_ = size;
                } else {
                    this.viewSize_ = (Size) ((Size.a) Size.newBuilder(this.viewSize_).mergeFrom(size)).buildPartial();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void F(int i10) {
                A();
                this.buttons_.remove(i10);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void G(int i10, Button button) {
                button.getClass();
                A();
                this.buttons_.set(i10, button);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void H(Position position) {
                position.getClass();
                this.clickPos_ = position;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void I(Size size) {
                size.getClass();
                this.screenSize_ = size;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void J(Position position) {
                position.getClass();
                this.viewPos_ = position;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void K(Size size) {
                size.getClass();
                this.viewSize_ = size;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearScreenSize() {
                this.screenSize_ = null;
            }

            public static ClickInteraction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static ClickInteraction parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ClickInteraction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ClickInteraction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ClickInteraction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void t(Iterable iterable) {
                A();
                AbstractMessageLite.addAll(iterable, (List) this.buttons_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void u(int i10, Button button) {
                button.getClass();
                A();
                this.buttons_.add(i10, button);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void v(Button button) {
                button.getClass();
                A();
                this.buttons_.add(button);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void w() {
                this.buttons_ = GeneratedMessageLite.emptyProtobufList();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void x() {
                this.clickPos_ = null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void y() {
                this.viewPos_ = null;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void z() {
                this.viewSize_ = null;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ClickInteraction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\t\u0002\t\u0003\t\u0004\t\u0005\u001b", new Object[]{"clickPos_", "screenSize_", "viewPos_", "viewSize_", "buttons_", Button.class});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ClickInteraction> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (ClickInteraction.class) {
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

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public Button getButtons(int i10) {
                return this.buttons_.get(i10);
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public int getButtonsCount() {
                return this.buttons_.size();
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public List<Button> getButtonsList() {
                return this.buttons_;
            }

            public d getButtonsOrBuilder(int i10) {
                return this.buttons_.get(i10);
            }

            public List<? extends d> getButtonsOrBuilderList() {
                return this.buttons_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public Position getClickPos() {
                Position position = this.clickPos_;
                return position == null ? Position.getDefaultInstance() : position;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public Size getScreenSize() {
                Size size = this.screenSize_;
                return size == null ? Size.getDefaultInstance() : size;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public Position getViewPos() {
                Position position = this.viewPos_;
                return position == null ? Position.getDefaultInstance() : position;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public Size getViewSize() {
                Size size = this.viewSize_;
                return size == null ? Size.getDefaultInstance() : size;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public boolean hasClickPos() {
                return this.clickPos_ != null;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public boolean hasScreenSize() {
                return this.screenSize_ != null;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public boolean hasViewPos() {
                return this.viewPos_ != null;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.e
            public boolean hasViewSize() {
                return this.viewSize_ != null;
            }

            public static a newBuilder(ClickInteraction clickInteraction) {
                return DEFAULT_INSTANCE.createBuilder(clickInteraction);
            }

            public static ClickInteraction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ClickInteraction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ClickInteraction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ClickInteraction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ClickInteraction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ClickInteraction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ClickInteraction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ClickInteraction parseFrom(InputStream inputStream) throws IOException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ClickInteraction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ClickInteraction parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ClickInteraction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ClickInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Device extends GeneratedMessageLite<Device, a> implements f {
            private static final Device DEFAULT_INSTANCE;
            public static final int MODEL_FIELD_NUMBER = 3;
            public static final int OS_FIELD_NUMBER = 1;
            public static final int OS_VER_FIELD_NUMBER = 2;
            private static volatile Parser<Device> PARSER = null;
            public static final int SCREEN_SCALE_FIELD_NUMBER = 4;
            private int os_;
            private float screenScale_;
            private String osVer_ = "";
            private String model_ = "";

            public enum OsType implements Internal.EnumLite {
                UNKNOWN(0),
                ANDROID(1),
                IOS(2),
                UNRECOGNIZED(-1);


                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47647f = new a();
                private final int value;

                class a implements Internal.EnumLiteMap {
                    a() {
                    }

                    @Override // com.google.protobuf.Internal.EnumLiteMap
                    public OsType findValueByNumber(int i10) {
                        return OsType.forNumber(i10);
                    }
                }

                private static final class b implements Internal.EnumVerifier {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    static final Internal.EnumVerifier f47649a = new b();

                    private b() {
                    }

                    @Override // com.google.protobuf.Internal.EnumVerifier
                    public boolean isInRange(int i10) {
                        return OsType.forNumber(i10) != null;
                    }
                }

                OsType(int i10) {
                    this.value = i10;
                }

                public static OsType forNumber(int i10) {
                    if (i10 == 0) {
                        return UNKNOWN;
                    }
                    if (i10 == 1) {
                        return ANDROID;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return IOS;
                }

                public static Internal.EnumLiteMap<OsType> internalGetValueMap() {
                    return f47647f;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47649a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    if (this != UNRECOGNIZED) {
                        return this.value;
                    }
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }

                @Deprecated
                public static OsType valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder implements f {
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

                public a clearOsVer() {
                    copyOnWrite();
                    ((Device) this.instance).m();
                    return this;
                }

                public a clearScreenScale() {
                    copyOnWrite();
                    ((Device) this.instance).clearScreenScale();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
                public String getModel() {
                    return ((Device) this.instance).getModel();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
                public ByteString getModelBytes() {
                    return ((Device) this.instance).getModelBytes();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
                public OsType getOs() {
                    return ((Device) this.instance).getOs();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
                public int getOsValue() {
                    return ((Device) this.instance).getOsValue();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
                public String getOsVer() {
                    return ((Device) this.instance).getOsVer();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
                public ByteString getOsVerBytes() {
                    return ((Device) this.instance).getOsVerBytes();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
                public float getScreenScale() {
                    return ((Device) this.instance).getScreenScale();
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

                public a setOs(OsType osType) {
                    copyOnWrite();
                    ((Device) this.instance).n(osType);
                    return this;
                }

                public a setOsValue(int i10) {
                    copyOnWrite();
                    ((Device) this.instance).o(i10);
                    return this;
                }

                public a setOsVer(String str) {
                    copyOnWrite();
                    ((Device) this.instance).p(str);
                    return this;
                }

                public a setOsVerBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Device) this.instance).q(byteString);
                    return this;
                }

                public a setScreenScale(float f10) {
                    copyOnWrite();
                    ((Device) this.instance).r(f10);
                    return this;
                }

                private a() {
                    super(Device.DEFAULT_INSTANCE);
                }
            }

            static {
                Device device = new Device();
                DEFAULT_INSTANCE = device;
                GeneratedMessageLite.registerDefaultInstance(Device.class, device);
            }

            private Device() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearModel() {
                this.model_ = getDefaultInstance().getModel();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearOs() {
                this.os_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearScreenScale() {
                this.screenScale_ = 0.0f;
            }

            public static Device getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m() {
                this.osVer_ = getDefaultInstance().getOsVer();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void n(OsType osType) {
                this.os_ = osType.getNumber();
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void o(int i10) {
                this.os_ = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void p(String str) {
                str.getClass();
                this.osVer_ = str;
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
            public void q(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.osVer_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void r(float f10) {
                this.screenScale_ = f10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setModel(String str) {
                str.getClass();
                this.model_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setModelBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.model_ = byteString.toStringUtf8();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Device();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004\u0001", new Object[]{"os_", "osVer_", "model_", "screenScale_"});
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
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
            public String getModel() {
                return this.model_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
            public ByteString getModelBytes() {
                return ByteString.copyFromUtf8(this.model_);
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
            public OsType getOs() {
                OsType osTypeForNumber = OsType.forNumber(this.os_);
                return osTypeForNumber == null ? OsType.UNRECOGNIZED : osTypeForNumber;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
            public int getOsValue() {
                return this.os_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
            public String getOsVer() {
                return this.osVer_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
            public ByteString getOsVerBytes() {
                return ByteString.copyFromUtf8(this.osVer_);
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.f
            public float getScreenScale() {
                return this.screenScale_;
            }

            public static a newBuilder(Device device) {
                return DEFAULT_INSTANCE.createBuilder(device);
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

        public static final class ImpressionInteraction extends GeneratedMessageLite<ImpressionInteraction, a> implements MessageLiteOrBuilder {
            private static final ImpressionInteraction DEFAULT_INSTANCE;
            private static volatile Parser<ImpressionInteraction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
                private a() {
                    super(ImpressionInteraction.DEFAULT_INSTANCE);
                }
            }

            static {
                ImpressionInteraction impressionInteraction = new ImpressionInteraction();
                DEFAULT_INSTANCE = impressionInteraction;
                GeneratedMessageLite.registerDefaultInstance(ImpressionInteraction.class, impressionInteraction);
            }

            private ImpressionInteraction() {
            }

            public static ImpressionInteraction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static ImpressionInteraction parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ImpressionInteraction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ImpressionInteraction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ImpressionInteraction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ImpressionInteraction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ImpressionInteraction> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (ImpressionInteraction.class) {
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

            public static a newBuilder(ImpressionInteraction impressionInteraction) {
                return DEFAULT_INSTANCE.createBuilder(impressionInteraction);
            }

            public static ImpressionInteraction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ImpressionInteraction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ImpressionInteraction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ImpressionInteraction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ImpressionInteraction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ImpressionInteraction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ImpressionInteraction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ImpressionInteraction parseFrom(InputStream inputStream) throws IOException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ImpressionInteraction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ImpressionInteraction parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ImpressionInteraction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ImpressionInteraction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public enum InfoExtCase {
            IMP_INTERACTION(100),
            CLICK_INTERACTION(101),
            APP_FOREGROUNDING_INTERACTION(102),
            APP_BACKGROUNDING_INTERACTION(103),
            INFOEXT_NOT_SET(0);

            private final int value;

            InfoExtCase(int i10) {
                this.value = i10;
            }

            public static InfoExtCase forNumber(int i10) {
                if (i10 == 0) {
                    return INFOEXT_NOT_SET;
                }
                switch (i10) {
                    case 100:
                        return IMP_INTERACTION;
                    case 101:
                        return CLICK_INTERACTION;
                    case 102:
                        return APP_FOREGROUNDING_INTERACTION;
                    case 103:
                        return APP_BACKGROUNDING_INTERACTION;
                    default:
                        return null;
                }
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static InfoExtCase valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public static final class MolocoSDK extends GeneratedMessageLite<MolocoSDK, a> implements g {
            public static final int ADAPTER_VER_FIELD_NUMBER = 2;
            public static final int CORE_VER_FIELD_NUMBER = 1;
            private static final MolocoSDK DEFAULT_INSTANCE;
            private static volatile Parser<MolocoSDK> PARSER;
            private String coreVer_ = "";
            private String adapterVer_ = "";

            public static final class a extends GeneratedMessageLite.Builder implements g {
                public a clearAdapterVer() {
                    copyOnWrite();
                    ((MolocoSDK) this.instance).h();
                    return this;
                }

                public a clearCoreVer() {
                    copyOnWrite();
                    ((MolocoSDK) this.instance).i();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.g
                public String getAdapterVer() {
                    return ((MolocoSDK) this.instance).getAdapterVer();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.g
                public ByteString getAdapterVerBytes() {
                    return ((MolocoSDK) this.instance).getAdapterVerBytes();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.g
                public String getCoreVer() {
                    return ((MolocoSDK) this.instance).getCoreVer();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.g
                public ByteString getCoreVerBytes() {
                    return ((MolocoSDK) this.instance).getCoreVerBytes();
                }

                public a setAdapterVer(String str) {
                    copyOnWrite();
                    ((MolocoSDK) this.instance).j(str);
                    return this;
                }

                public a setAdapterVerBytes(ByteString byteString) {
                    copyOnWrite();
                    ((MolocoSDK) this.instance).k(byteString);
                    return this;
                }

                public a setCoreVer(String str) {
                    copyOnWrite();
                    ((MolocoSDK) this.instance).l(str);
                    return this;
                }

                public a setCoreVerBytes(ByteString byteString) {
                    copyOnWrite();
                    ((MolocoSDK) this.instance).m(byteString);
                    return this;
                }

                private a() {
                    super(MolocoSDK.DEFAULT_INSTANCE);
                }
            }

            static {
                MolocoSDK molocoSDK = new MolocoSDK();
                DEFAULT_INSTANCE = molocoSDK;
                GeneratedMessageLite.registerDefaultInstance(MolocoSDK.class, molocoSDK);
            }

            private MolocoSDK() {
            }

            public static MolocoSDK getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h() {
                this.adapterVer_ = getDefaultInstance().getAdapterVer();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i() {
                this.coreVer_ = getDefaultInstance().getCoreVer();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void j(String str) {
                str.getClass();
                this.adapterVer_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.adapterVer_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void l(String str) {
                str.getClass();
                this.coreVer_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void m(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.coreVer_ = byteString.toStringUtf8();
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static MolocoSDK parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (MolocoSDK) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static MolocoSDK parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<MolocoSDK> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new MolocoSDK();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"coreVer_", "adapterVer_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<MolocoSDK> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (MolocoSDK.class) {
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

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.g
            public String getAdapterVer() {
                return this.adapterVer_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.g
            public ByteString getAdapterVerBytes() {
                return ByteString.copyFromUtf8(this.adapterVer_);
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.g
            public String getCoreVer() {
                return this.coreVer_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.g
            public ByteString getCoreVerBytes() {
                return ByteString.copyFromUtf8(this.coreVer_);
            }

            public static a newBuilder(MolocoSDK molocoSDK) {
                return DEFAULT_INSTANCE.createBuilder(molocoSDK);
            }

            public static MolocoSDK parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (MolocoSDK) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static MolocoSDK parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static MolocoSDK parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static MolocoSDK parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static MolocoSDK parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static MolocoSDK parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static MolocoSDK parseFrom(InputStream inputStream) throws IOException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static MolocoSDK parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static MolocoSDK parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static MolocoSDK parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (MolocoSDK) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Network extends GeneratedMessageLite<Network, a> implements h {
            public static final int CARRIER_FIELD_NUMBER = 2;
            public static final int CONNECTION_TYPE_FIELD_NUMBER = 1;
            private static final Network DEFAULT_INSTANCE;
            private static volatile Parser<Network> PARSER;
            private String carrier_ = "";
            private int connectionType_;

            public enum ConnectionType implements Internal.EnumLite {
                UNKNOWN(0),
                WIFI(1),
                CELLULAR(2),
                UNRECOGNIZED(-1);


                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private static final Internal.EnumLiteMap f47660f = new a();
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
                    static final Internal.EnumVerifier f47662a = new b();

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
                    if (i10 == 0) {
                        return UNKNOWN;
                    }
                    if (i10 == 1) {
                        return WIFI;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return CELLULAR;
                }

                public static Internal.EnumLiteMap<ConnectionType> internalGetValueMap() {
                    return f47660f;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return b.f47662a;
                }

                @Override // com.google.protobuf.Internal.EnumLite
                public final int getNumber() {
                    if (this != UNRECOGNIZED) {
                        return this.value;
                    }
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }

                @Deprecated
                public static ConnectionType valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder implements h {
                public a clearCarrier() {
                    copyOnWrite();
                    ((Network) this.instance).h();
                    return this;
                }

                public a clearConnectionType() {
                    copyOnWrite();
                    ((Network) this.instance).clearConnectionType();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.h
                public String getCarrier() {
                    return ((Network) this.instance).getCarrier();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.h
                public ByteString getCarrierBytes() {
                    return ((Network) this.instance).getCarrierBytes();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.h
                public ConnectionType getConnectionType() {
                    return ((Network) this.instance).getConnectionType();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.h
                public int getConnectionTypeValue() {
                    return ((Network) this.instance).getConnectionTypeValue();
                }

                public a setCarrier(String str) {
                    copyOnWrite();
                    ((Network) this.instance).i(str);
                    return this;
                }

                public a setCarrierBytes(ByteString byteString) {
                    copyOnWrite();
                    ((Network) this.instance).j(byteString);
                    return this;
                }

                public a setConnectionType(ConnectionType connectionType) {
                    copyOnWrite();
                    ((Network) this.instance).k(connectionType);
                    return this;
                }

                public a setConnectionTypeValue(int i10) {
                    copyOnWrite();
                    ((Network) this.instance).setConnectionTypeValue(i10);
                    return this;
                }

                private a() {
                    super(Network.DEFAULT_INSTANCE);
                }
            }

            static {
                Network network = new Network();
                DEFAULT_INSTANCE = network;
                GeneratedMessageLite.registerDefaultInstance(Network.class, network);
            }

            private Network() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearConnectionType() {
                this.connectionType_ = 0;
            }

            public static Network getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h() {
                this.carrier_ = getDefaultInstance().getCarrier();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i(String str) {
                str.getClass();
                this.carrier_ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void j(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.carrier_ = byteString.toStringUtf8();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void k(ConnectionType connectionType) {
                this.connectionType_ = connectionType.getNumber();
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Network parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Network) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Network parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Network> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setConnectionTypeValue(int i10) {
                this.connectionType_ = i10;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Network();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"connectionType_", "carrier_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Network> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (Network.class) {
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

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.h
            public String getCarrier() {
                return this.carrier_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.h
            public ByteString getCarrierBytes() {
                return ByteString.copyFromUtf8(this.carrier_);
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.h
            public ConnectionType getConnectionType() {
                ConnectionType connectionTypeForNumber = ConnectionType.forNumber(this.connectionType_);
                return connectionTypeForNumber == null ? ConnectionType.UNRECOGNIZED : connectionTypeForNumber;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.h
            public int getConnectionTypeValue() {
                return this.connectionType_;
            }

            public static a newBuilder(Network network) {
                return DEFAULT_INSTANCE.createBuilder(network);
            }

            public static Network parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Network) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Network parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Network parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Network parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Network parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Network parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Network parseFrom(InputStream inputStream) throws IOException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Network parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Network parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Network parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Network) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Position extends GeneratedMessageLite<Position, a> implements i {
            private static final Position DEFAULT_INSTANCE;
            private static volatile Parser<Position> PARSER = null;
            public static final int X_FIELD_NUMBER = 1;
            public static final int Y_FIELD_NUMBER = 2;
            private float x_;
            private float y_;

            public static final class a extends GeneratedMessageLite.Builder implements i {
                public a clearX() {
                    copyOnWrite();
                    ((Position) this.instance).f();
                    return this;
                }

                public a clearY() {
                    copyOnWrite();
                    ((Position) this.instance).g();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.i
                public float getX() {
                    return ((Position) this.instance).getX();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.i
                public float getY() {
                    return ((Position) this.instance).getY();
                }

                public a setX(float f10) {
                    copyOnWrite();
                    ((Position) this.instance).h(f10);
                    return this;
                }

                public a setY(float f10) {
                    copyOnWrite();
                    ((Position) this.instance).i(f10);
                    return this;
                }

                private a() {
                    super(Position.DEFAULT_INSTANCE);
                }
            }

            static {
                Position position = new Position();
                DEFAULT_INSTANCE = position;
                GeneratedMessageLite.registerDefaultInstance(Position.class, position);
            }

            private Position() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f() {
                this.x_ = 0.0f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g() {
                this.y_ = 0.0f;
            }

            public static Position getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h(float f10) {
                this.x_ = f10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i(float f10) {
                this.y_ = f10;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Position parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Position) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Position parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Position> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Position();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0001\u0002\u0001", new Object[]{"x_", "y_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Position> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (Position.class) {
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

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.i
            public float getX() {
                return this.x_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.i
            public float getY() {
                return this.y_;
            }

            public static a newBuilder(Position position) {
                return DEFAULT_INSTANCE.createBuilder(position);
            }

            public static Position parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Position) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Position parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Position parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Position parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Position parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Position parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Position parseFrom(InputStream inputStream) throws IOException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Position parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Position parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Position parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Position) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Size extends GeneratedMessageLite<Size, a> implements j {
            private static final Size DEFAULT_INSTANCE;
            public static final int H_FIELD_NUMBER = 2;
            private static volatile Parser<Size> PARSER = null;
            public static final int W_FIELD_NUMBER = 1;
            private float h_;
            private float w_;

            public static final class a extends GeneratedMessageLite.Builder implements j {
                public a clearH() {
                    copyOnWrite();
                    ((Size) this.instance).f();
                    return this;
                }

                public a clearW() {
                    copyOnWrite();
                    ((Size) this.instance).g();
                    return this;
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.j
                public float getH() {
                    return ((Size) this.instance).getH();
                }

                @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.j
                public float getW() {
                    return ((Size) this.instance).getW();
                }

                public a setH(float f10) {
                    copyOnWrite();
                    ((Size) this.instance).h(f10);
                    return this;
                }

                public a setW(float f10) {
                    copyOnWrite();
                    ((Size) this.instance).i(f10);
                    return this;
                }

                private a() {
                    super(Size.DEFAULT_INSTANCE);
                }
            }

            static {
                Size size = new Size();
                DEFAULT_INSTANCE = size;
                GeneratedMessageLite.registerDefaultInstance(Size.class, size);
            }

            private Size() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void f() {
                this.h_ = 0.0f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g() {
                this.w_ = 0.0f;
            }

            public static Size getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void h(float f10) {
                this.h_ = f10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void i(float f10) {
                this.w_ = f10;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Size parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Size) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Size parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Size> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a.f47663a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Size();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0001\u0002\u0001", new Object[]{"w_", "h_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Size> defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            synchronized (Size.class) {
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

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.j
            public float getH() {
                return this.h_;
            }

            @Override // com.moloco.sdk.UserIntent.UserAdInteractionExt.j
            public float getW() {
                return this.w_;
            }

            public static a newBuilder(Size size) {
                return DEFAULT_INSTANCE.createBuilder(size);
            }

            public static Size parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Size) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Size parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Size parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Size parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Size parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Size parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Size parseFrom(InputStream inputStream) throws IOException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Size parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Size parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Size parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Size) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public interface a extends MessageLiteOrBuilder {
            long getBgTsMs();
        }

        public interface b extends MessageLiteOrBuilder {
            String getId();

            ByteString getIdBytes();

            String getVer();

            ByteString getVerBytes();
        }

        public static final class c extends GeneratedMessageLite.Builder implements b {
            public c clearAdvertisingId() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).clearAdvertisingId();
                return this;
            }

            public c clearApp() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).I();
                return this;
            }

            public c clearAppBackgroundingInteraction() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).J();
                return this;
            }

            public c clearAppForegroundingInteraction() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).K();
                return this;
            }

            public c clearClickInteraction() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).L();
                return this;
            }

            public c clearClientTimestamp() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).M();
                return this;
            }

            public c clearDevice() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).N();
                return this;
            }

            public c clearImpInteraction() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).O();
                return this;
            }

            public c clearInfoExt() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).P();
                return this;
            }

            public c clearMref() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).Q();
                return this;
            }

            public c clearNetwork() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).R();
                return this;
            }

            public c clearSdk() {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).S();
                return this;
            }

            @Override // com.moloco.sdk.UserIntent.b
            public String getAdvertisingId() {
                return ((UserAdInteractionExt) this.instance).getAdvertisingId();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public ByteString getAdvertisingIdBytes() {
                return ((UserAdInteractionExt) this.instance).getAdvertisingIdBytes();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public App getApp() {
                return ((UserAdInteractionExt) this.instance).getApp();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public AppBackgroundingInteraction getAppBackgroundingInteraction() {
                return ((UserAdInteractionExt) this.instance).getAppBackgroundingInteraction();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public AppForegroundingInteraction getAppForegroundingInteraction() {
                return ((UserAdInteractionExt) this.instance).getAppForegroundingInteraction();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public ClickInteraction getClickInteraction() {
                return ((UserAdInteractionExt) this.instance).getClickInteraction();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public long getClientTimestamp() {
                return ((UserAdInteractionExt) this.instance).getClientTimestamp();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public Device getDevice() {
                return ((UserAdInteractionExt) this.instance).getDevice();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public ImpressionInteraction getImpInteraction() {
                return ((UserAdInteractionExt) this.instance).getImpInteraction();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public InfoExtCase getInfoExtCase() {
                return ((UserAdInteractionExt) this.instance).getInfoExtCase();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public String getMref() {
                return ((UserAdInteractionExt) this.instance).getMref();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public ByteString getMrefBytes() {
                return ((UserAdInteractionExt) this.instance).getMrefBytes();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public Network getNetwork() {
                return ((UserAdInteractionExt) this.instance).getNetwork();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public MolocoSDK getSdk() {
                return ((UserAdInteractionExt) this.instance).getSdk();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public boolean hasApp() {
                return ((UserAdInteractionExt) this.instance).hasApp();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public boolean hasAppBackgroundingInteraction() {
                return ((UserAdInteractionExt) this.instance).hasAppBackgroundingInteraction();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public boolean hasAppForegroundingInteraction() {
                return ((UserAdInteractionExt) this.instance).hasAppForegroundingInteraction();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public boolean hasClickInteraction() {
                return ((UserAdInteractionExt) this.instance).hasClickInteraction();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public boolean hasDevice() {
                return ((UserAdInteractionExt) this.instance).hasDevice();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public boolean hasImpInteraction() {
                return ((UserAdInteractionExt) this.instance).hasImpInteraction();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public boolean hasNetwork() {
                return ((UserAdInteractionExt) this.instance).hasNetwork();
            }

            @Override // com.moloco.sdk.UserIntent.b
            public boolean hasSdk() {
                return ((UserAdInteractionExt) this.instance).hasSdk();
            }

            public c mergeApp(App app2) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).T(app2);
                return this;
            }

            public c mergeAppBackgroundingInteraction(AppBackgroundingInteraction appBackgroundingInteraction) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).U(appBackgroundingInteraction);
                return this;
            }

            public c mergeAppForegroundingInteraction(AppForegroundingInteraction appForegroundingInteraction) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).V(appForegroundingInteraction);
                return this;
            }

            public c mergeClickInteraction(ClickInteraction clickInteraction) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).W(clickInteraction);
                return this;
            }

            public c mergeDevice(Device device) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).X(device);
                return this;
            }

            public c mergeImpInteraction(ImpressionInteraction impressionInteraction) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).Y(impressionInteraction);
                return this;
            }

            public c mergeNetwork(Network network) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).Z(network);
                return this;
            }

            public c mergeSdk(MolocoSDK molocoSDK) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).a0(molocoSDK);
                return this;
            }

            public c setAdvertisingId(String str) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).b0(str);
                return this;
            }

            public c setAdvertisingIdBytes(ByteString byteString) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).c0(byteString);
                return this;
            }

            public c setApp(App app2) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).d0(app2);
                return this;
            }

            public c setAppBackgroundingInteraction(AppBackgroundingInteraction appBackgroundingInteraction) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).e0(appBackgroundingInteraction);
                return this;
            }

            public c setAppForegroundingInteraction(AppForegroundingInteraction appForegroundingInteraction) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).f0(appForegroundingInteraction);
                return this;
            }

            public c setClickInteraction(ClickInteraction clickInteraction) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).g0(clickInteraction);
                return this;
            }

            public c setClientTimestamp(long j10) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).h0(j10);
                return this;
            }

            public c setDevice(Device device) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).i0(device);
                return this;
            }

            public c setImpInteraction(ImpressionInteraction impressionInteraction) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).j0(impressionInteraction);
                return this;
            }

            public c setMref(String str) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).k0(str);
                return this;
            }

            public c setMrefBytes(ByteString byteString) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).l0(byteString);
                return this;
            }

            public c setNetwork(Network network) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).m0(network);
                return this;
            }

            public c setSdk(MolocoSDK molocoSDK) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).n0(molocoSDK);
                return this;
            }

            private c() {
                super(UserAdInteractionExt.DEFAULT_INSTANCE);
            }

            public c setApp(App.a aVar) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).d0((App) aVar.build());
                return this;
            }

            public c setAppBackgroundingInteraction(AppBackgroundingInteraction.a aVar) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).e0((AppBackgroundingInteraction) aVar.build());
                return this;
            }

            public c setAppForegroundingInteraction(AppForegroundingInteraction.a aVar) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).f0((AppForegroundingInteraction) aVar.build());
                return this;
            }

            public c setClickInteraction(ClickInteraction.a aVar) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).g0((ClickInteraction) aVar.build());
                return this;
            }

            public c setDevice(Device.a aVar) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).i0((Device) aVar.build());
                return this;
            }

            public c setImpInteraction(ImpressionInteraction.a aVar) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).j0((ImpressionInteraction) aVar.build());
                return this;
            }

            public c setNetwork(Network.a aVar) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).m0((Network) aVar.build());
                return this;
            }

            public c setSdk(MolocoSDK.a aVar) {
                copyOnWrite();
                ((UserAdInteractionExt) this.instance).n0((MolocoSDK) aVar.build());
                return this;
            }
        }

        public interface d extends MessageLiteOrBuilder {
            Position getPos();

            Size getSize();

            Button.Type getType();

            int getTypeValue();

            boolean hasPos();

            boolean hasSize();
        }

        public interface e extends MessageLiteOrBuilder {
            Button getButtons(int i10);

            int getButtonsCount();

            List<Button> getButtonsList();

            Position getClickPos();

            Size getScreenSize();

            Position getViewPos();

            Size getViewSize();

            boolean hasClickPos();

            boolean hasScreenSize();

            boolean hasViewPos();

            boolean hasViewSize();
        }

        public interface f extends MessageLiteOrBuilder {
            String getModel();

            ByteString getModelBytes();

            Device.OsType getOs();

            int getOsValue();

            String getOsVer();

            ByteString getOsVerBytes();

            float getScreenScale();
        }

        public interface g extends MessageLiteOrBuilder {
            String getAdapterVer();

            ByteString getAdapterVerBytes();

            String getCoreVer();

            ByteString getCoreVerBytes();
        }

        public interface h extends MessageLiteOrBuilder {
            String getCarrier();

            ByteString getCarrierBytes();

            Network.ConnectionType getConnectionType();

            int getConnectionTypeValue();
        }

        public interface i extends MessageLiteOrBuilder {
            float getX();

            float getY();
        }

        public interface j extends MessageLiteOrBuilder {
            float getH();

            float getW();
        }

        static {
            UserAdInteractionExt userAdInteractionExt = new UserAdInteractionExt();
            DEFAULT_INSTANCE = userAdInteractionExt;
            GeneratedMessageLite.registerDefaultInstance(UserAdInteractionExt.class, userAdInteractionExt);
        }

        private UserAdInteractionExt() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I() {
            this.app_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void J() {
            if (this.infoExtCase_ == 103) {
                this.infoExtCase_ = 0;
                this.infoExt_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void K() {
            if (this.infoExtCase_ == 102) {
                this.infoExtCase_ = 0;
                this.infoExt_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void L() {
            if (this.infoExtCase_ == 101) {
                this.infoExtCase_ = 0;
                this.infoExt_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void M() {
            this.clientTimestamp_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void N() {
            this.device_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void O() {
            if (this.infoExtCase_ == 100) {
                this.infoExtCase_ = 0;
                this.infoExt_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void P() {
            this.infoExtCase_ = 0;
            this.infoExt_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Q() {
            this.mref_ = getDefaultInstance().getMref();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void R() {
            this.network_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void S() {
            this.sdk_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void T(App app2) {
            app2.getClass();
            App app3 = this.app_;
            if (app3 == null || app3 == App.getDefaultInstance()) {
                this.app_ = app2;
            } else {
                this.app_ = (App) ((App.a) App.newBuilder(this.app_).mergeFrom(app2)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void U(AppBackgroundingInteraction appBackgroundingInteraction) {
            appBackgroundingInteraction.getClass();
            if (this.infoExtCase_ != 103 || this.infoExt_ == AppBackgroundingInteraction.getDefaultInstance()) {
                this.infoExt_ = appBackgroundingInteraction;
            } else {
                this.infoExt_ = ((AppBackgroundingInteraction.a) AppBackgroundingInteraction.newBuilder((AppBackgroundingInteraction) this.infoExt_).mergeFrom(appBackgroundingInteraction)).buildPartial();
            }
            this.infoExtCase_ = 103;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void V(AppForegroundingInteraction appForegroundingInteraction) {
            appForegroundingInteraction.getClass();
            if (this.infoExtCase_ != 102 || this.infoExt_ == AppForegroundingInteraction.getDefaultInstance()) {
                this.infoExt_ = appForegroundingInteraction;
            } else {
                this.infoExt_ = ((AppForegroundingInteraction.a) AppForegroundingInteraction.newBuilder((AppForegroundingInteraction) this.infoExt_).mergeFrom(appForegroundingInteraction)).buildPartial();
            }
            this.infoExtCase_ = 102;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W(ClickInteraction clickInteraction) {
            clickInteraction.getClass();
            if (this.infoExtCase_ != 101 || this.infoExt_ == ClickInteraction.getDefaultInstance()) {
                this.infoExt_ = clickInteraction;
            } else {
                this.infoExt_ = ((ClickInteraction.a) ClickInteraction.newBuilder((ClickInteraction) this.infoExt_).mergeFrom(clickInteraction)).buildPartial();
            }
            this.infoExtCase_ = 101;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X(Device device) {
            device.getClass();
            Device device2 = this.device_;
            if (device2 == null || device2 == Device.getDefaultInstance()) {
                this.device_ = device;
            } else {
                this.device_ = (Device) ((Device.a) Device.newBuilder(this.device_).mergeFrom(device)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Y(ImpressionInteraction impressionInteraction) {
            impressionInteraction.getClass();
            if (this.infoExtCase_ != 100 || this.infoExt_ == ImpressionInteraction.getDefaultInstance()) {
                this.infoExt_ = impressionInteraction;
            } else {
                this.infoExt_ = ((ImpressionInteraction.a) ImpressionInteraction.newBuilder((ImpressionInteraction) this.infoExt_).mergeFrom(impressionInteraction)).buildPartial();
            }
            this.infoExtCase_ = 100;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z(Network network) {
            network.getClass();
            Network network2 = this.network_;
            if (network2 == null || network2 == Network.getDefaultInstance()) {
                this.network_ = network;
            } else {
                this.network_ = (Network) ((Network.a) Network.newBuilder(this.network_).mergeFrom(network)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a0(MolocoSDK molocoSDK) {
            molocoSDK.getClass();
            MolocoSDK molocoSDK2 = this.sdk_;
            if (molocoSDK2 == null || molocoSDK2 == MolocoSDK.getDefaultInstance()) {
                this.sdk_ = molocoSDK;
            } else {
                this.sdk_ = (MolocoSDK) ((MolocoSDK.a) MolocoSDK.newBuilder(this.sdk_).mergeFrom(molocoSDK)).buildPartial();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b0(String str) {
            str.getClass();
            this.advertisingId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.advertisingId_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdvertisingId() {
            this.advertisingId_ = getDefaultInstance().getAdvertisingId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d0(App app2) {
            app2.getClass();
            this.app_ = app2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e0(AppBackgroundingInteraction appBackgroundingInteraction) {
            appBackgroundingInteraction.getClass();
            this.infoExt_ = appBackgroundingInteraction;
            this.infoExtCase_ = 103;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f0(AppForegroundingInteraction appForegroundingInteraction) {
            appForegroundingInteraction.getClass();
            this.infoExt_ = appForegroundingInteraction;
            this.infoExtCase_ = 102;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g0(ClickInteraction clickInteraction) {
            clickInteraction.getClass();
            this.infoExt_ = clickInteraction;
            this.infoExtCase_ = 101;
        }

        public static UserAdInteractionExt getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h0(long j10) {
            this.clientTimestamp_ = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i0(Device device) {
            device.getClass();
            this.device_ = device;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j0(ImpressionInteraction impressionInteraction) {
            impressionInteraction.getClass();
            this.infoExt_ = impressionInteraction;
            this.infoExtCase_ = 100;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k0(String str) {
            str.getClass();
            this.mref_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l0(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.mref_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m0(Network network) {
            network.getClass();
            this.network_ = network;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n0(MolocoSDK molocoSDK) {
            molocoSDK.getClass();
            this.sdk_ = molocoSDK;
        }

        public static c newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static UserAdInteractionExt parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UserAdInteractionExt parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<UserAdInteractionExt> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f47663a[methodToInvoke.ordinal()]) {
                case 1:
                    return new UserAdInteractionExt();
                case 2:
                    return new c();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001g\u000b\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003Ȉ\u0004\t\u0005\t\u0006\t\u0007\td<\u0000e<\u0000f<\u0000g<\u0000", new Object[]{"infoExt_", "infoExtCase_", "mref_", "clientTimestamp_", "advertisingId_", "device_", "app_", "network_", "sdk_", ImpressionInteraction.class, ClickInteraction.class, AppForegroundingInteraction.class, AppBackgroundingInteraction.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<UserAdInteractionExt> defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        synchronized (UserAdInteractionExt.class) {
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

        @Override // com.moloco.sdk.UserIntent.b
        public String getAdvertisingId() {
            return this.advertisingId_;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public ByteString getAdvertisingIdBytes() {
            return ByteString.copyFromUtf8(this.advertisingId_);
        }

        @Override // com.moloco.sdk.UserIntent.b
        public App getApp() {
            App app2 = this.app_;
            return app2 == null ? App.getDefaultInstance() : app2;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public AppBackgroundingInteraction getAppBackgroundingInteraction() {
            return this.infoExtCase_ == 103 ? (AppBackgroundingInteraction) this.infoExt_ : AppBackgroundingInteraction.getDefaultInstance();
        }

        @Override // com.moloco.sdk.UserIntent.b
        public AppForegroundingInteraction getAppForegroundingInteraction() {
            return this.infoExtCase_ == 102 ? (AppForegroundingInteraction) this.infoExt_ : AppForegroundingInteraction.getDefaultInstance();
        }

        @Override // com.moloco.sdk.UserIntent.b
        public ClickInteraction getClickInteraction() {
            return this.infoExtCase_ == 101 ? (ClickInteraction) this.infoExt_ : ClickInteraction.getDefaultInstance();
        }

        @Override // com.moloco.sdk.UserIntent.b
        public long getClientTimestamp() {
            return this.clientTimestamp_;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public Device getDevice() {
            Device device = this.device_;
            return device == null ? Device.getDefaultInstance() : device;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public ImpressionInteraction getImpInteraction() {
            return this.infoExtCase_ == 100 ? (ImpressionInteraction) this.infoExt_ : ImpressionInteraction.getDefaultInstance();
        }

        @Override // com.moloco.sdk.UserIntent.b
        public InfoExtCase getInfoExtCase() {
            return InfoExtCase.forNumber(this.infoExtCase_);
        }

        @Override // com.moloco.sdk.UserIntent.b
        public String getMref() {
            return this.mref_;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public ByteString getMrefBytes() {
            return ByteString.copyFromUtf8(this.mref_);
        }

        @Override // com.moloco.sdk.UserIntent.b
        public Network getNetwork() {
            Network network = this.network_;
            return network == null ? Network.getDefaultInstance() : network;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public MolocoSDK getSdk() {
            MolocoSDK molocoSDK = this.sdk_;
            return molocoSDK == null ? MolocoSDK.getDefaultInstance() : molocoSDK;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public boolean hasApp() {
            return this.app_ != null;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public boolean hasAppBackgroundingInteraction() {
            return this.infoExtCase_ == 103;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public boolean hasAppForegroundingInteraction() {
            return this.infoExtCase_ == 102;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public boolean hasClickInteraction() {
            return this.infoExtCase_ == 101;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public boolean hasDevice() {
            return this.device_ != null;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public boolean hasImpInteraction() {
            return this.infoExtCase_ == 100;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public boolean hasNetwork() {
            return this.network_ != null;
        }

        @Override // com.moloco.sdk.UserIntent.b
        public boolean hasSdk() {
            return this.sdk_ != null;
        }

        public static c newBuilder(UserAdInteractionExt userAdInteractionExt) {
            return DEFAULT_INSTANCE.createBuilder(userAdInteractionExt);
        }

        public static UserAdInteractionExt parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static UserAdInteractionExt parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static UserAdInteractionExt parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static UserAdInteractionExt parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static UserAdInteractionExt parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static UserAdInteractionExt parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static UserAdInteractionExt parseFrom(InputStream inputStream) throws IOException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UserAdInteractionExt parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static UserAdInteractionExt parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static UserAdInteractionExt parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UserAdInteractionExt) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47663a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f47663a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47663a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47663a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f47663a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47663a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f47663a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f47663a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface b extends MessageLiteOrBuilder {
        String getAdvertisingId();

        ByteString getAdvertisingIdBytes();

        UserAdInteractionExt.App getApp();

        UserAdInteractionExt.AppBackgroundingInteraction getAppBackgroundingInteraction();

        UserAdInteractionExt.AppForegroundingInteraction getAppForegroundingInteraction();

        UserAdInteractionExt.ClickInteraction getClickInteraction();

        long getClientTimestamp();

        UserAdInteractionExt.Device getDevice();

        UserAdInteractionExt.ImpressionInteraction getImpInteraction();

        UserAdInteractionExt.InfoExtCase getInfoExtCase();

        String getMref();

        ByteString getMrefBytes();

        UserAdInteractionExt.Network getNetwork();

        UserAdInteractionExt.MolocoSDK getSdk();

        boolean hasApp();

        boolean hasAppBackgroundingInteraction();

        boolean hasAppForegroundingInteraction();

        boolean hasClickInteraction();

        boolean hasDevice();

        boolean hasImpInteraction();

        boolean hasNetwork();

        boolean hasSdk();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
