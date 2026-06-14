package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.Option;
import com.explorestack.protobuf.UnknownFieldSet;
import com.explorestack.protobuf.a;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.gameloft.adsmanager.JavaUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Field extends GeneratedMessageV3 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Field f14029a = new Field();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a1 f14030b = new a();
    private static final long serialVersionUID = 0;
    private int cardinality_;
    private volatile Object defaultValue_;
    private volatile Object jsonName_;
    private int kind_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private int number_;
    private int oneofIndex_;
    private List<Option> options_;
    private boolean packed_;
    private volatile Object typeUrl_;

    public static final class Builder extends GeneratedMessageV3.b implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14033c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f14034e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f14035f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Object f14036g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f14037h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f14038i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f14039j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f1 f14040k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Object f14041l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Object f14042m;

        /* synthetic */ Builder(a aVar) {
            this();
        }

        private void e() {
            if ((this.f14031a & 1) == 0) {
                this.f14039j = new ArrayList(this.f14039j);
                this.f14031a |= 1;
            }
        }

        private f1 f() {
            if (this.f14040k == null) {
                this.f14040k = new f1(this.f14039j, (this.f14031a & 1) != 0, getParentForChildren(), isClean());
                this.f14039j = null;
            }
            return this.f14040k;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TypeProto.f14482c;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                f();
            }
        }

        public Builder addAllOptions(Iterable<? extends Option> iterable) {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                e();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f14039j);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addOptions(Option option) {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                option.getClass();
                e();
                this.f14039j.add(option);
                onChanged();
            } else {
                f1Var.addMessage(option);
            }
            return this;
        }

        public Option.Builder addOptionsBuilder() {
            return (Option.Builder) f().addBuilder(Option.getDefaultInstance());
        }

        public Builder clearCardinality() {
            this.f14033c = 0;
            onChanged();
            return this;
        }

        public Builder clearDefaultValue() {
            this.f14042m = Field.getDefaultInstance().getDefaultValue();
            onChanged();
            return this;
        }

        public Builder clearJsonName() {
            this.f14041l = Field.getDefaultInstance().getJsonName();
            onChanged();
            return this;
        }

        public Builder clearKind() {
            this.f14032b = 0;
            onChanged();
            return this;
        }

        public Builder clearName() {
            this.f14035f = Field.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public Builder clearNumber() {
            this.f14034e = 0;
            onChanged();
            return this;
        }

        public Builder clearOneofIndex() {
            this.f14037h = 0;
            onChanged();
            return this;
        }

        public Builder clearOptions() {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                this.f14039j = Collections.emptyList();
                this.f14031a &= -2;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearPacked() {
            this.f14038i = false;
            onChanged();
            return this;
        }

        public Builder clearTypeUrl() {
            this.f14036g = Field.getDefaultInstance().getTypeUrl();
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.w
        public Cardinality getCardinality() {
            Cardinality cardinalityValueOf = Cardinality.valueOf(this.f14033c);
            return cardinalityValueOf == null ? Cardinality.UNRECOGNIZED : cardinalityValueOf;
        }

        @Override // com.explorestack.protobuf.w
        public int getCardinalityValue() {
            return this.f14033c;
        }

        @Override // com.explorestack.protobuf.w
        public String getDefaultValue() {
            Object obj = this.f14042m;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f14042m = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.w
        public ByteString getDefaultValueBytes() {
            Object obj = this.f14042m;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f14042m = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return TypeProto.f14482c;
        }

        @Override // com.explorestack.protobuf.w
        public String getJsonName() {
            Object obj = this.f14041l;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f14041l = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.w
        public ByteString getJsonNameBytes() {
            Object obj = this.f14041l;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f14041l = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.w
        public Kind getKind() {
            Kind kindValueOf = Kind.valueOf(this.f14032b);
            return kindValueOf == null ? Kind.UNRECOGNIZED : kindValueOf;
        }

        @Override // com.explorestack.protobuf.w
        public int getKindValue() {
            return this.f14032b;
        }

        @Override // com.explorestack.protobuf.w
        public String getName() {
            Object obj = this.f14035f;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f14035f = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.w
        public ByteString getNameBytes() {
            Object obj = this.f14035f;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f14035f = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.w
        public int getNumber() {
            return this.f14034e;
        }

        @Override // com.explorestack.protobuf.w
        public int getOneofIndex() {
            return this.f14037h;
        }

        @Override // com.explorestack.protobuf.w
        public Option getOptions(int i10) {
            f1 f1Var = this.f14040k;
            return f1Var == null ? (Option) this.f14039j.get(i10) : (Option) f1Var.getMessage(i10);
        }

        public Option.Builder getOptionsBuilder(int i10) {
            return (Option.Builder) f().getBuilder(i10);
        }

        public List<Option.Builder> getOptionsBuilderList() {
            return f().getBuilderList();
        }

        @Override // com.explorestack.protobuf.w
        public int getOptionsCount() {
            f1 f1Var = this.f14040k;
            return f1Var == null ? this.f14039j.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.w
        public List<Option> getOptionsList() {
            f1 f1Var = this.f14040k;
            return f1Var == null ? Collections.unmodifiableList(this.f14039j) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.w
        public z0 getOptionsOrBuilder(int i10) {
            f1 f1Var = this.f14040k;
            return f1Var == null ? (z0) this.f14039j.get(i10) : (z0) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.w
        public List<? extends z0> getOptionsOrBuilderList() {
            f1 f1Var = this.f14040k;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f14039j);
        }

        @Override // com.explorestack.protobuf.w
        public boolean getPacked() {
            return this.f14038i;
        }

        @Override // com.explorestack.protobuf.w
        public String getTypeUrl() {
            Object obj = this.f14036g;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f14036g = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.w
        public ByteString getTypeUrlBytes() {
            Object obj = this.f14036g;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f14036g = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return TypeProto.f14483d.ensureFieldAccessorsInitialized(Field.class, Builder.class);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removeOptions(int i10) {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                e();
                this.f14039j.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder setCardinality(Cardinality cardinality) {
            cardinality.getClass();
            this.f14033c = cardinality.getNumber();
            onChanged();
            return this;
        }

        public Builder setCardinalityValue(int i10) {
            this.f14033c = i10;
            onChanged();
            return this;
        }

        public Builder setDefaultValue(String str) {
            str.getClass();
            this.f14042m = str;
            onChanged();
            return this;
        }

        public Builder setDefaultValueBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f14042m = byteString;
            onChanged();
            return this;
        }

        public Builder setJsonName(String str) {
            str.getClass();
            this.f14041l = str;
            onChanged();
            return this;
        }

        public Builder setJsonNameBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f14041l = byteString;
            onChanged();
            return this;
        }

        public Builder setKind(Kind kind) {
            kind.getClass();
            this.f14032b = kind.getNumber();
            onChanged();
            return this;
        }

        public Builder setKindValue(int i10) {
            this.f14032b = i10;
            onChanged();
            return this;
        }

        public Builder setName(String str) {
            str.getClass();
            this.f14035f = str;
            onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f14035f = byteString;
            onChanged();
            return this;
        }

        public Builder setNumber(int i10) {
            this.f14034e = i10;
            onChanged();
            return this;
        }

        public Builder setOneofIndex(int i10) {
            this.f14037h = i10;
            onChanged();
            return this;
        }

        public Builder setOptions(int i10, Option option) {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                option.getClass();
                e();
                this.f14039j.set(i10, option);
                onChanged();
            } else {
                f1Var.setMessage(i10, option);
            }
            return this;
        }

        public Builder setPacked(boolean z10) {
            this.f14038i = z10;
            onChanged();
            return this;
        }

        public Builder setTypeUrl(String str) {
            str.getClass();
            this.f14036g = str;
            onChanged();
            return this;
        }

        public Builder setTypeUrlBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f14036g = byteString;
            onChanged();
            return this;
        }

        /* synthetic */ Builder(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private Builder() {
            this.f14032b = 0;
            this.f14033c = 0;
            this.f14035f = "";
            this.f14036g = "";
            this.f14039j = Collections.emptyList();
            this.f14041l = "";
            this.f14042m = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Field build() {
            Field fieldBuildPartial = buildPartial();
            if (fieldBuildPartial.isInitialized()) {
                return fieldBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) fieldBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Field buildPartial() {
            Field field = new Field(this, (a) null);
            field.kind_ = this.f14032b;
            field.cardinality_ = this.f14033c;
            field.number_ = this.f14034e;
            field.name_ = this.f14035f;
            field.typeUrl_ = this.f14036g;
            field.oneofIndex_ = this.f14037h;
            field.packed_ = this.f14038i;
            f1 f1Var = this.f14040k;
            if (f1Var != null) {
                field.options_ = f1Var.build();
            } else {
                if ((this.f14031a & 1) != 0) {
                    this.f14039j = Collections.unmodifiableList(this.f14039j);
                    this.f14031a &= -2;
                }
                field.options_ = this.f14039j;
            }
            field.jsonName_ = this.f14041l;
            field.defaultValue_ = this.f14042m;
            onBuilt();
            return field;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public Field getDefaultInstanceForType() {
            return Field.getDefaultInstance();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.setField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10, Object obj) {
            return (Builder) super.setRepeatedField(fieldDescriptor, i10, obj);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        public Option.Builder addOptionsBuilder(int i10) {
            return (Option.Builder) f().addBuilder(i10, Option.getDefaultInstance());
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder) super.clearOneof(oneofDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.f14032b = 0;
            this.f14033c = 0;
            this.f14034e = 0;
            this.f14035f = "";
            this.f14036g = "";
            this.f14037h = 0;
            this.f14038i = false;
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                this.f14039j = Collections.emptyList();
                this.f14031a &= -2;
            } else {
                f1Var.clear();
            }
            this.f14041l = "";
            this.f14042m = "";
            return this;
        }

        public Builder addOptions(int i10, Option option) {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                option.getClass();
                e();
                this.f14039j.add(i10, option);
                onChanged();
            } else {
                f1Var.addMessage(i10, option);
            }
            return this;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
        /* JADX INFO: renamed from: clone */
        public Builder mo4615clone() {
            return (Builder) super.mo4615clone();
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof Field) {
                return mergeFrom((Field) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                e();
                this.f14039j.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        public Builder mergeFrom(Field field) {
            if (field == Field.getDefaultInstance()) {
                return this;
            }
            if (field.kind_ != 0) {
                setKindValue(field.getKindValue());
            }
            if (field.cardinality_ != 0) {
                setCardinalityValue(field.getCardinalityValue());
            }
            if (field.getNumber() != 0) {
                setNumber(field.getNumber());
            }
            if (!field.getName().isEmpty()) {
                this.f14035f = field.name_;
                onChanged();
            }
            if (!field.getTypeUrl().isEmpty()) {
                this.f14036g = field.typeUrl_;
                onChanged();
            }
            if (field.getOneofIndex() != 0) {
                setOneofIndex(field.getOneofIndex());
            }
            if (field.getPacked()) {
                setPacked(field.getPacked());
            }
            if (this.f14040k == null) {
                if (!field.options_.isEmpty()) {
                    if (this.f14039j.isEmpty()) {
                        this.f14039j = field.options_;
                        this.f14031a &= -2;
                    } else {
                        e();
                        this.f14039j.addAll(field.options_);
                    }
                    onChanged();
                }
            } else if (!field.options_.isEmpty()) {
                if (!this.f14040k.isEmpty()) {
                    this.f14040k.addAllMessages(field.options_);
                } else {
                    this.f14040k.dispose();
                    this.f14040k = null;
                    this.f14039j = field.options_;
                    this.f14031a &= -2;
                    this.f14040k = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
                }
            }
            if (!field.getJsonName().isEmpty()) {
                this.f14041l = field.jsonName_;
                onChanged();
            }
            if (!field.getDefaultValue().isEmpty()) {
                this.f14042m = field.defaultValue_;
                onChanged();
            }
            mergeUnknownFields(field.unknownFields);
            onChanged();
            return this;
        }

        private Builder(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f14032b = 0;
            this.f14033c = 0;
            this.f14035f = "";
            this.f14036g = "";
            this.f14039j = Collections.emptyList();
            this.f14041l = "";
            this.f14042m = "";
            maybeForceBuilderInitialization();
        }

        public Builder addOptions(Option.Builder builder) {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                e();
                this.f14039j.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f14040k;
            if (f1Var == null) {
                e();
                this.f14039j.add(i10, builder.build());
                onChanged();
            } else {
                f1Var.addMessage(i10, builder.build());
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.explorestack.protobuf.Field.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.Field.access$1300()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                com.explorestack.protobuf.Field r3 = (com.explorestack.protobuf.Field) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                if (r3 == 0) goto L10
                r2.mergeFrom(r3)
            L10:
                return r2
            L11:
                r3 = move-exception
                goto L21
            L13:
                r3 = move-exception
                com.explorestack.protobuf.MessageLite r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> L11
                com.explorestack.protobuf.Field r4 = (com.explorestack.protobuf.Field) r4     // Catch: java.lang.Throwable -> L11
                java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1f
                throw r3     // Catch: java.lang.Throwable -> L1f
            L1f:
                r3 = move-exception
                r0 = r4
            L21:
                if (r0 == 0) goto L26
                r2.mergeFrom(r0)
            L26:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.Field.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.Field$Builder");
        }
    }

    public enum Cardinality implements c1 {
        CARDINALITY_UNKNOWN(0),
        CARDINALITY_OPTIONAL(1),
        CARDINALITY_REQUIRED(2),
        CARDINALITY_REPEATED(3),
        UNRECOGNIZED(-1);

        public static final int CARDINALITY_OPTIONAL_VALUE = 1;
        public static final int CARDINALITY_REPEATED_VALUE = 3;
        public static final int CARDINALITY_REQUIRED_VALUE = 2;
        public static final int CARDINALITY_UNKNOWN_VALUE = 0;
        private final int value;
        private static final Internal.d internalValueMap = new a();
        private static final Cardinality[] VALUES = values();

        static class a implements Internal.d {
            a() {
            }

            @Override // com.explorestack.protobuf.Internal.d
            public Cardinality findValueByNumber(int i10) {
                return Cardinality.forNumber(i10);
            }
        }

        Cardinality(int i10) {
            this.value = i10;
        }

        public static Cardinality forNumber(int i10) {
            if (i10 == 0) {
                return CARDINALITY_UNKNOWN;
            }
            if (i10 == 1) {
                return CARDINALITY_OPTIONAL;
            }
            if (i10 == 2) {
                return CARDINALITY_REQUIRED;
            }
            if (i10 != 3) {
                return null;
            }
            return CARDINALITY_REPEATED;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Field.getDescriptor().getEnumTypes().get(1);
        }

        public static Internal.d internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.explorestack.protobuf.c1
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.explorestack.protobuf.c1, com.explorestack.protobuf.Internal.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Override // com.explorestack.protobuf.c1
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        @Deprecated
        public static Cardinality valueOf(int i10) {
            return forNumber(i10);
        }

        public static Cardinality valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public enum Kind implements c1 {
        TYPE_UNKNOWN(0),
        TYPE_DOUBLE(1),
        TYPE_FLOAT(2),
        TYPE_INT64(3),
        TYPE_UINT64(4),
        TYPE_INT32(5),
        TYPE_FIXED64(6),
        TYPE_FIXED32(7),
        TYPE_BOOL(8),
        TYPE_STRING(9),
        TYPE_GROUP(10),
        TYPE_MESSAGE(11),
        TYPE_BYTES(12),
        TYPE_UINT32(13),
        TYPE_ENUM(14),
        TYPE_SFIXED32(15),
        TYPE_SFIXED64(16),
        TYPE_SINT32(17),
        TYPE_SINT64(18),
        UNRECOGNIZED(-1);

        public static final int TYPE_BOOL_VALUE = 8;
        public static final int TYPE_BYTES_VALUE = 12;
        public static final int TYPE_DOUBLE_VALUE = 1;
        public static final int TYPE_ENUM_VALUE = 14;
        public static final int TYPE_FIXED32_VALUE = 7;
        public static final int TYPE_FIXED64_VALUE = 6;
        public static final int TYPE_FLOAT_VALUE = 2;
        public static final int TYPE_GROUP_VALUE = 10;
        public static final int TYPE_INT32_VALUE = 5;
        public static final int TYPE_INT64_VALUE = 3;
        public static final int TYPE_MESSAGE_VALUE = 11;
        public static final int TYPE_SFIXED32_VALUE = 15;
        public static final int TYPE_SFIXED64_VALUE = 16;
        public static final int TYPE_SINT32_VALUE = 17;
        public static final int TYPE_SINT64_VALUE = 18;
        public static final int TYPE_STRING_VALUE = 9;
        public static final int TYPE_UINT32_VALUE = 13;
        public static final int TYPE_UINT64_VALUE = 4;
        public static final int TYPE_UNKNOWN_VALUE = 0;
        private final int value;
        private static final Internal.d internalValueMap = new a();
        private static final Kind[] VALUES = values();

        static class a implements Internal.d {
            a() {
            }

            @Override // com.explorestack.protobuf.Internal.d
            public Kind findValueByNumber(int i10) {
                return Kind.forNumber(i10);
            }
        }

        Kind(int i10) {
            this.value = i10;
        }

        public static Kind forNumber(int i10) {
            switch (i10) {
                case 0:
                    return TYPE_UNKNOWN;
                case 1:
                    return TYPE_DOUBLE;
                case 2:
                    return TYPE_FLOAT;
                case 3:
                    return TYPE_INT64;
                case 4:
                    return TYPE_UINT64;
                case 5:
                    return TYPE_INT32;
                case 6:
                    return TYPE_FIXED64;
                case 7:
                    return TYPE_FIXED32;
                case 8:
                    return TYPE_BOOL;
                case 9:
                    return TYPE_STRING;
                case 10:
                    return TYPE_GROUP;
                case 11:
                    return TYPE_MESSAGE;
                case 12:
                    return TYPE_BYTES;
                case 13:
                    return TYPE_UINT32;
                case 14:
                    return TYPE_ENUM;
                case 15:
                    return TYPE_SFIXED32;
                case 16:
                    return TYPE_SFIXED64;
                case 17:
                    return TYPE_SINT32;
                case 18:
                    return TYPE_SINT64;
                default:
                    return null;
            }
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Field.getDescriptor().getEnumTypes().get(0);
        }

        public static Internal.d internalGetValueMap() {
            return internalValueMap;
        }

        @Override // com.explorestack.protobuf.c1
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.explorestack.protobuf.c1, com.explorestack.protobuf.Internal.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Override // com.explorestack.protobuf.c1
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        @Deprecated
        public static Kind valueOf(int i10) {
            return forNumber(i10);
        }

        public static Kind valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    static class a extends b {
        a() {
        }

        @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
        public Field parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new Field(codedInputStream, extensionRegistryLite, null);
        }
    }

    /* synthetic */ Field(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, a aVar) {
        this(codedInputStream, extensionRegistryLite);
    }

    public static Field getDefaultInstance() {
        return f14029a;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TypeProto.f14482c;
    }

    public static Builder newBuilder() {
        return f14029a.toBuilder();
    }

    public static Field parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Field) GeneratedMessageV3.parseDelimitedWithIOException(f14030b, inputStream);
    }

    public static Field parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Field) f14030b.parseFrom(byteBuffer);
    }

    public static a1 parser() {
        return f14030b;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Field)) {
            return super.equals(obj);
        }
        Field field = (Field) obj;
        return this.kind_ == field.kind_ && this.cardinality_ == field.cardinality_ && getNumber() == field.getNumber() && getName().equals(field.getName()) && getTypeUrl().equals(field.getTypeUrl()) && getOneofIndex() == field.getOneofIndex() && getPacked() == field.getPacked() && getOptionsList().equals(field.getOptionsList()) && getJsonName().equals(field.getJsonName()) && getDefaultValue().equals(field.getDefaultValue()) && this.unknownFields.equals(field.unknownFields);
    }

    @Override // com.explorestack.protobuf.w
    public Cardinality getCardinality() {
        Cardinality cardinalityValueOf = Cardinality.valueOf(this.cardinality_);
        return cardinalityValueOf == null ? Cardinality.UNRECOGNIZED : cardinalityValueOf;
    }

    @Override // com.explorestack.protobuf.w
    public int getCardinalityValue() {
        return this.cardinality_;
    }

    @Override // com.explorestack.protobuf.w
    public String getDefaultValue() {
        Object obj = this.defaultValue_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.defaultValue_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.w
    public ByteString getDefaultValueBytes() {
        Object obj = this.defaultValue_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.defaultValue_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.w
    public String getJsonName() {
        Object obj = this.jsonName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.jsonName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.w
    public ByteString getJsonNameBytes() {
        Object obj = this.jsonName_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.jsonName_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.w
    public Kind getKind() {
        Kind kindValueOf = Kind.valueOf(this.kind_);
        return kindValueOf == null ? Kind.UNRECOGNIZED : kindValueOf;
    }

    @Override // com.explorestack.protobuf.w
    public int getKindValue() {
        return this.kind_;
    }

    @Override // com.explorestack.protobuf.w
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.w
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.name_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.w
    public int getNumber() {
        return this.number_;
    }

    @Override // com.explorestack.protobuf.w
    public int getOneofIndex() {
        return this.oneofIndex_;
    }

    @Override // com.explorestack.protobuf.w
    public Option getOptions(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.w
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // com.explorestack.protobuf.w
    public List<Option> getOptionsList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.w
    public z0 getOptionsOrBuilder(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.w
    public List<? extends z0> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.w
    public boolean getPacked() {
        return this.packed_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        return f14030b;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeEnumSize = this.kind_ != Kind.TYPE_UNKNOWN.getNumber() ? CodedOutputStream.computeEnumSize(1, this.kind_) : 0;
        if (this.cardinality_ != Cardinality.CARDINALITY_UNKNOWN.getNumber()) {
            iComputeEnumSize += CodedOutputStream.computeEnumSize(2, this.cardinality_);
        }
        int i11 = this.number_;
        if (i11 != 0) {
            iComputeEnumSize += CodedOutputStream.computeInt32Size(3, i11);
        }
        if (!getNameBytes().isEmpty()) {
            iComputeEnumSize += GeneratedMessageV3.computeStringSize(4, this.name_);
        }
        if (!getTypeUrlBytes().isEmpty()) {
            iComputeEnumSize += GeneratedMessageV3.computeStringSize(6, this.typeUrl_);
        }
        int i12 = this.oneofIndex_;
        if (i12 != 0) {
            iComputeEnumSize += CodedOutputStream.computeInt32Size(7, i12);
        }
        boolean z10 = this.packed_;
        if (z10) {
            iComputeEnumSize += CodedOutputStream.computeBoolSize(8, z10);
        }
        for (int i13 = 0; i13 < this.options_.size(); i13++) {
            iComputeEnumSize += CodedOutputStream.computeMessageSize(9, this.options_.get(i13));
        }
        if (!getJsonNameBytes().isEmpty()) {
            iComputeEnumSize += GeneratedMessageV3.computeStringSize(10, this.jsonName_);
        }
        if (!getDefaultValueBytes().isEmpty()) {
            iComputeEnumSize += GeneratedMessageV3.computeStringSize(11, this.defaultValue_);
        }
        int serializedSize = iComputeEnumSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.w
    public String getTypeUrl() {
        Object obj = this.typeUrl_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.typeUrl_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.w
    public ByteString getTypeUrlBytes() {
        Object obj = this.typeUrl_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.typeUrl_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.kind_) * 37) + 2) * 53) + this.cardinality_) * 37) + 3) * 53) + getNumber()) * 37) + 4) * 53) + getName().hashCode()) * 37) + 6) * 53) + getTypeUrl().hashCode()) * 37) + 7) * 53) + getOneofIndex()) * 37) + 8) * 53) + Internal.hashBoolean(getPacked());
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 9) * 53) + getOptionsList().hashCode();
        }
        int iHashCode2 = (((((((((iHashCode * 37) + 10) * 53) + getJsonName().hashCode()) * 37) + 11) * 53) + getDefaultValue().hashCode()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
        return TypeProto.f14483d.ensureFieldAccessorsInitialized(Field.class, Builder.class);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    protected Object newInstance(GeneratedMessageV3.g gVar) {
        return new Field();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.kind_ != Kind.TYPE_UNKNOWN.getNumber()) {
            codedOutputStream.writeEnum(1, this.kind_);
        }
        if (this.cardinality_ != Cardinality.CARDINALITY_UNKNOWN.getNumber()) {
            codedOutputStream.writeEnum(2, this.cardinality_);
        }
        int i10 = this.number_;
        if (i10 != 0) {
            codedOutputStream.writeInt32(3, i10);
        }
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.name_);
        }
        if (!getTypeUrlBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 6, this.typeUrl_);
        }
        int i11 = this.oneofIndex_;
        if (i11 != 0) {
            codedOutputStream.writeInt32(7, i11);
        }
        boolean z10 = this.packed_;
        if (z10) {
            codedOutputStream.writeBool(8, z10);
        }
        for (int i12 = 0; i12 < this.options_.size(); i12++) {
            codedOutputStream.writeMessage(9, this.options_.get(i12));
        }
        if (!getJsonNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 10, this.jsonName_);
        }
        if (!getDefaultValueBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 11, this.defaultValue_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.explorestack.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
        return new Builder(cVar, null);
    }

    /* synthetic */ Field(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static Builder newBuilder(Field field) {
        return f14029a.toBuilder().mergeFrom(field);
    }

    public static Field parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Field) f14030b.parseFrom(byteBuffer, extensionRegistryLite);
    }

    private Field(GeneratedMessageV3.b bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Field parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Field) GeneratedMessageV3.parseDelimitedWithIOException(f14030b, inputStream, extensionRegistryLite);
    }

    public static Field parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Field) f14030b.parseFrom(byteString);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public Field getDefaultInstanceForType() {
        return f14029a;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == f14029a ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static Field parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Field) f14030b.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private Field() {
        this.memoizedIsInitialized = (byte) -1;
        this.kind_ = 0;
        this.cardinality_ = 0;
        this.name_ = "";
        this.typeUrl_ = "";
        this.options_ = Collections.emptyList();
        this.jsonName_ = "";
        this.defaultValue_ = "";
    }

    public static Field parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Field) f14030b.parseFrom(bArr);
    }

    public static Field parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Field) f14030b.parseFrom(bArr, extensionRegistryLite);
    }

    public static Field parseFrom(InputStream inputStream) throws IOException {
        return (Field) GeneratedMessageV3.parseWithIOException(f14030b, inputStream);
    }

    public static Field parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Field) GeneratedMessageV3.parseWithIOException(f14030b, inputStream, extensionRegistryLite);
    }

    public static Field parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Field) GeneratedMessageV3.parseWithIOException(f14030b, codedInputStream);
    }

    public static Field parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Field) GeneratedMessageV3.parseWithIOException(f14030b, codedInputStream, extensionRegistryLite);
    }

    private Field(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int tag = codedInputStream.readTag();
                    switch (tag) {
                        case 0:
                            z10 = true;
                            break;
                        case 8:
                            this.kind_ = codedInputStream.readEnum();
                            break;
                        case 16:
                            this.cardinality_ = codedInputStream.readEnum();
                            break;
                        case 24:
                            this.number_ = codedInputStream.readInt32();
                            break;
                        case 34:
                            this.name_ = codedInputStream.readStringRequireUtf8();
                            break;
                        case 50:
                            this.typeUrl_ = codedInputStream.readStringRequireUtf8();
                            break;
                        case 56:
                            this.oneofIndex_ = codedInputStream.readInt32();
                            break;
                        case 64:
                            this.packed_ = codedInputStream.readBool();
                            break;
                        case TokenParametersOuterClass$TokenParameters.ENCRYPTEDTOPICS_FIELD_NUMBER /* 74 */:
                            if (!z11) {
                                this.options_ = new ArrayList();
                                z11 = true;
                            }
                            this.options_.add((Option) codedInputStream.readMessage(Option.parser(), extensionRegistryLite));
                            break;
                        case 82:
                            this.jsonName_ = codedInputStream.readStringRequireUtf8();
                            break;
                        case JavaUtils.Constants.TABLET_HEIGHT_DP /* 90 */:
                            this.defaultValue_ = codedInputStream.readStringRequireUtf8();
                            break;
                        default:
                            if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                z10 = true;
                            }
                            break;
                    }
                } catch (InvalidProtocolBufferException e10) {
                    throw e10.setUnfinishedMessage(this);
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if (z11) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = bVarNewBuilder.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (z11) {
            this.options_ = Collections.unmodifiableList(this.options_);
        }
        this.unknownFields = bVarNewBuilder.build();
        makeExtensionsImmutable();
    }
}
