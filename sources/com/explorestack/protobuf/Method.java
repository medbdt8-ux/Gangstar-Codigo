package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.Option;
import com.explorestack.protobuf.UnknownFieldSet;
import com.explorestack.protobuf.a;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Method extends GeneratedMessageV3 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Method f14381a = new Method();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a1 f14382b = new a();
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private List<Option> options_;
    private boolean requestStreaming_;
    private volatile Object requestTypeUrl_;
    private boolean responseStreaming_;
    private volatile Object responseTypeUrl_;
    private int syntax_;

    public static final class Builder extends GeneratedMessageV3.b implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f14384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f14385c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f14386e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f14387f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f14388g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List f14389h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f1 f14390i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f14391j;

        /* synthetic */ Builder(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private void e() {
            if ((this.f14383a & 1) == 0) {
                this.f14389h = new ArrayList(this.f14389h);
                this.f14383a |= 1;
            }
        }

        private f1 f() {
            if (this.f14390i == null) {
                this.f14390i = new f1(this.f14389h, (this.f14383a & 1) != 0, getParentForChildren(), isClean());
                this.f14389h = null;
            }
            return this.f14390i;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ApiProto.f13545c;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                f();
            }
        }

        public Builder addAllOptions(Iterable<? extends Option> iterable) {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                e();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f14389h);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addOptions(Option option) {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                option.getClass();
                e();
                this.f14389h.add(option);
                onChanged();
            } else {
                f1Var.addMessage(option);
            }
            return this;
        }

        public Option.Builder addOptionsBuilder() {
            return (Option.Builder) f().addBuilder(Option.getDefaultInstance());
        }

        public Builder clearName() {
            this.f14384b = Method.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public Builder clearOptions() {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                this.f14389h = Collections.emptyList();
                this.f14383a &= -2;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearRequestStreaming() {
            this.f14386e = false;
            onChanged();
            return this;
        }

        public Builder clearRequestTypeUrl() {
            this.f14385c = Method.getDefaultInstance().getRequestTypeUrl();
            onChanged();
            return this;
        }

        public Builder clearResponseStreaming() {
            this.f14388g = false;
            onChanged();
            return this;
        }

        public Builder clearResponseTypeUrl() {
            this.f14387f = Method.getDefaultInstance().getResponseTypeUrl();
            onChanged();
            return this;
        }

        public Builder clearSyntax() {
            this.f14391j = 0;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ApiProto.f13545c;
        }

        @Override // com.explorestack.protobuf.r0
        public String getName() {
            Object obj = this.f14384b;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f14384b = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.r0
        public ByteString getNameBytes() {
            Object obj = this.f14384b;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f14384b = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.r0
        public Option getOptions(int i10) {
            f1 f1Var = this.f14390i;
            return f1Var == null ? (Option) this.f14389h.get(i10) : (Option) f1Var.getMessage(i10);
        }

        public Option.Builder getOptionsBuilder(int i10) {
            return (Option.Builder) f().getBuilder(i10);
        }

        public List<Option.Builder> getOptionsBuilderList() {
            return f().getBuilderList();
        }

        @Override // com.explorestack.protobuf.r0
        public int getOptionsCount() {
            f1 f1Var = this.f14390i;
            return f1Var == null ? this.f14389h.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.r0
        public List<Option> getOptionsList() {
            f1 f1Var = this.f14390i;
            return f1Var == null ? Collections.unmodifiableList(this.f14389h) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.r0
        public z0 getOptionsOrBuilder(int i10) {
            f1 f1Var = this.f14390i;
            return f1Var == null ? (z0) this.f14389h.get(i10) : (z0) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.r0
        public List<? extends z0> getOptionsOrBuilderList() {
            f1 f1Var = this.f14390i;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f14389h);
        }

        @Override // com.explorestack.protobuf.r0
        public boolean getRequestStreaming() {
            return this.f14386e;
        }

        @Override // com.explorestack.protobuf.r0
        public String getRequestTypeUrl() {
            Object obj = this.f14385c;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f14385c = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.r0
        public ByteString getRequestTypeUrlBytes() {
            Object obj = this.f14385c;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f14385c = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.r0
        public boolean getResponseStreaming() {
            return this.f14388g;
        }

        @Override // com.explorestack.protobuf.r0
        public String getResponseTypeUrl() {
            Object obj = this.f14387f;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f14387f = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.r0
        public ByteString getResponseTypeUrlBytes() {
            Object obj = this.f14387f;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f14387f = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.r0
        public Syntax getSyntax() {
            Syntax syntaxValueOf = Syntax.valueOf(this.f14391j);
            return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
        }

        @Override // com.explorestack.protobuf.r0
        public int getSyntaxValue() {
            return this.f14391j;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return ApiProto.f13546d.ensureFieldAccessorsInitialized(Method.class, Builder.class);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removeOptions(int i10) {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                e();
                this.f14389h.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder setName(String str) {
            str.getClass();
            this.f14384b = str;
            onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f14384b = byteString;
            onChanged();
            return this;
        }

        public Builder setOptions(int i10, Option option) {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                option.getClass();
                e();
                this.f14389h.set(i10, option);
                onChanged();
            } else {
                f1Var.setMessage(i10, option);
            }
            return this;
        }

        public Builder setRequestStreaming(boolean z10) {
            this.f14386e = z10;
            onChanged();
            return this;
        }

        public Builder setRequestTypeUrl(String str) {
            str.getClass();
            this.f14385c = str;
            onChanged();
            return this;
        }

        public Builder setRequestTypeUrlBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f14385c = byteString;
            onChanged();
            return this;
        }

        public Builder setResponseStreaming(boolean z10) {
            this.f14388g = z10;
            onChanged();
            return this;
        }

        public Builder setResponseTypeUrl(String str) {
            str.getClass();
            this.f14387f = str;
            onChanged();
            return this;
        }

        public Builder setResponseTypeUrlBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f14387f = byteString;
            onChanged();
            return this;
        }

        public Builder setSyntax(Syntax syntax) {
            syntax.getClass();
            this.f14391j = syntax.getNumber();
            onChanged();
            return this;
        }

        public Builder setSyntaxValue(int i10) {
            this.f14391j = i10;
            onChanged();
            return this;
        }

        /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.f14384b = "";
            this.f14385c = "";
            this.f14387f = "";
            this.f14389h = Collections.emptyList();
            this.f14391j = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Method build() {
            Method methodBuildPartial = buildPartial();
            if (methodBuildPartial.isInitialized()) {
                return methodBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) methodBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Method buildPartial() {
            Method method = new Method(this, (a) null);
            method.name_ = this.f14384b;
            method.requestTypeUrl_ = this.f14385c;
            method.requestStreaming_ = this.f14386e;
            method.responseTypeUrl_ = this.f14387f;
            method.responseStreaming_ = this.f14388g;
            f1 f1Var = this.f14390i;
            if (f1Var != null) {
                method.options_ = f1Var.build();
            } else {
                if ((this.f14383a & 1) != 0) {
                    this.f14389h = Collections.unmodifiableList(this.f14389h);
                    this.f14383a &= -2;
                }
                method.options_ = this.f14389h;
            }
            method.syntax_ = this.f14391j;
            onBuilt();
            return method;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public Method getDefaultInstanceForType() {
            return Method.getDefaultInstance();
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
            this.f14384b = "";
            this.f14385c = "";
            this.f14386e = false;
            this.f14387f = "";
            this.f14388g = false;
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                this.f14389h = Collections.emptyList();
                this.f14383a &= -2;
            } else {
                f1Var.clear();
            }
            this.f14391j = 0;
            return this;
        }

        public Builder addOptions(int i10, Option option) {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                option.getClass();
                e();
                this.f14389h.add(i10, option);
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
            if (message instanceof Method) {
                return mergeFrom((Method) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                e();
                this.f14389h.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        private Builder(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f14384b = "";
            this.f14385c = "";
            this.f14387f = "";
            this.f14389h = Collections.emptyList();
            this.f14391j = 0;
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(Method method) {
            if (method == Method.getDefaultInstance()) {
                return this;
            }
            if (!method.getName().isEmpty()) {
                this.f14384b = method.name_;
                onChanged();
            }
            if (!method.getRequestTypeUrl().isEmpty()) {
                this.f14385c = method.requestTypeUrl_;
                onChanged();
            }
            if (method.getRequestStreaming()) {
                setRequestStreaming(method.getRequestStreaming());
            }
            if (!method.getResponseTypeUrl().isEmpty()) {
                this.f14387f = method.responseTypeUrl_;
                onChanged();
            }
            if (method.getResponseStreaming()) {
                setResponseStreaming(method.getResponseStreaming());
            }
            if (this.f14390i == null) {
                if (!method.options_.isEmpty()) {
                    if (this.f14389h.isEmpty()) {
                        this.f14389h = method.options_;
                        this.f14383a &= -2;
                    } else {
                        e();
                        this.f14389h.addAll(method.options_);
                    }
                    onChanged();
                }
            } else if (!method.options_.isEmpty()) {
                if (!this.f14390i.isEmpty()) {
                    this.f14390i.addAllMessages(method.options_);
                } else {
                    this.f14390i.dispose();
                    this.f14390i = null;
                    this.f14389h = method.options_;
                    this.f14383a &= -2;
                    this.f14390i = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
                }
            }
            if (method.syntax_ != 0) {
                setSyntaxValue(method.getSyntaxValue());
            }
            mergeUnknownFields(method.unknownFields);
            onChanged();
            return this;
        }

        public Builder addOptions(Option.Builder builder) {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                e();
                this.f14389h.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f14390i;
            if (f1Var == null) {
                e();
                this.f14389h.add(i10, builder.build());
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
        public com.explorestack.protobuf.Method.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.Method.access$1000()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                com.explorestack.protobuf.Method r3 = (com.explorestack.protobuf.Method) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                com.explorestack.protobuf.Method r4 = (com.explorestack.protobuf.Method) r4     // Catch: java.lang.Throwable -> L11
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
            throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.Method.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.Method$Builder");
        }
    }

    static class a extends b {
        a() {
        }

        @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
        public Method parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new Method(codedInputStream, extensionRegistryLite, null);
        }
    }

    /* synthetic */ Method(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, a aVar) {
        this(codedInputStream, extensionRegistryLite);
    }

    public static Method getDefaultInstance() {
        return f14381a;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ApiProto.f13545c;
    }

    public static Builder newBuilder() {
        return f14381a.toBuilder();
    }

    public static Method parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Method) GeneratedMessageV3.parseDelimitedWithIOException(f14382b, inputStream);
    }

    public static Method parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Method) f14382b.parseFrom(byteBuffer);
    }

    public static a1 parser() {
        return f14382b;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Method)) {
            return super.equals(obj);
        }
        Method method = (Method) obj;
        return getName().equals(method.getName()) && getRequestTypeUrl().equals(method.getRequestTypeUrl()) && getRequestStreaming() == method.getRequestStreaming() && getResponseTypeUrl().equals(method.getResponseTypeUrl()) && getResponseStreaming() == method.getResponseStreaming() && getOptionsList().equals(method.getOptionsList()) && this.syntax_ == method.syntax_ && this.unknownFields.equals(method.unknownFields);
    }

    @Override // com.explorestack.protobuf.r0
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.r0
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.name_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.r0
    public Option getOptions(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.r0
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // com.explorestack.protobuf.r0
    public List<Option> getOptionsList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.r0
    public z0 getOptionsOrBuilder(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.r0
    public List<? extends z0> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        return f14382b;
    }

    @Override // com.explorestack.protobuf.r0
    public boolean getRequestStreaming() {
        return this.requestStreaming_;
    }

    @Override // com.explorestack.protobuf.r0
    public String getRequestTypeUrl() {
        Object obj = this.requestTypeUrl_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.requestTypeUrl_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.r0
    public ByteString getRequestTypeUrlBytes() {
        Object obj = this.requestTypeUrl_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.requestTypeUrl_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.r0
    public boolean getResponseStreaming() {
        return this.responseStreaming_;
    }

    @Override // com.explorestack.protobuf.r0
    public String getResponseTypeUrl() {
        Object obj = this.responseTypeUrl_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.responseTypeUrl_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.r0
    public ByteString getResponseTypeUrlBytes() {
        Object obj = this.responseTypeUrl_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.responseTypeUrl_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        if (!getRequestTypeUrlBytes().isEmpty()) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.requestTypeUrl_);
        }
        boolean z10 = this.requestStreaming_;
        if (z10) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(3, z10);
        }
        if (!getResponseTypeUrlBytes().isEmpty()) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.responseTypeUrl_);
        }
        boolean z11 = this.responseStreaming_;
        if (z11) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(5, z11);
        }
        for (int i11 = 0; i11 < this.options_.size(); i11++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(6, this.options_.get(i11));
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(7, this.syntax_);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.r0
    public Syntax getSyntax() {
        Syntax syntaxValueOf = Syntax.valueOf(this.syntax_);
        return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
    }

    @Override // com.explorestack.protobuf.r0
    public int getSyntaxValue() {
        return this.syntax_;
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
        int iHashCode = ((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getRequestTypeUrl().hashCode()) * 37) + 3) * 53) + Internal.hashBoolean(getRequestStreaming())) * 37) + 4) * 53) + getResponseTypeUrl().hashCode()) * 37) + 5) * 53) + Internal.hashBoolean(getResponseStreaming());
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 6) * 53) + getOptionsList().hashCode();
        }
        int iHashCode2 = (((((iHashCode * 37) + 7) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
        return ApiProto.f13546d.ensureFieldAccessorsInitialized(Method.class, Builder.class);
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
        return new Method();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.explorestack.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
        return new Builder(cVar, null);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
        }
        if (!getRequestTypeUrlBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.requestTypeUrl_);
        }
        boolean z10 = this.requestStreaming_;
        if (z10) {
            codedOutputStream.writeBool(3, z10);
        }
        if (!getResponseTypeUrlBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.responseTypeUrl_);
        }
        boolean z11 = this.responseStreaming_;
        if (z11) {
            codedOutputStream.writeBool(5, z11);
        }
        for (int i10 = 0; i10 < this.options_.size(); i10++) {
            codedOutputStream.writeMessage(6, this.options_.get(i10));
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            codedOutputStream.writeEnum(7, this.syntax_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Method(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static Builder newBuilder(Method method) {
        return f14381a.toBuilder().mergeFrom(method);
    }

    public static Method parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Method) f14382b.parseFrom(byteBuffer, extensionRegistryLite);
    }

    private Method(GeneratedMessageV3.b bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Method parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Method) GeneratedMessageV3.parseDelimitedWithIOException(f14382b, inputStream, extensionRegistryLite);
    }

    public static Method parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Method) f14382b.parseFrom(byteString);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public Method getDefaultInstanceForType() {
        return f14381a;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == f14381a ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static Method parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Method) f14382b.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private Method() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.requestTypeUrl_ = "";
        this.responseTypeUrl_ = "";
        this.options_ = Collections.emptyList();
        this.syntax_ = 0;
    }

    public static Method parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Method) f14382b.parseFrom(bArr);
    }

    public static Method parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Method) f14382b.parseFrom(bArr, extensionRegistryLite);
    }

    public static Method parseFrom(InputStream inputStream) throws IOException {
        return (Method) GeneratedMessageV3.parseWithIOException(f14382b, inputStream);
    }

    public static Method parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Method) GeneratedMessageV3.parseWithIOException(f14382b, inputStream, extensionRegistryLite);
    }

    public static Method parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Method) GeneratedMessageV3.parseWithIOException(f14382b, codedInputStream);
    }

    private Method(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.name_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                this.requestTypeUrl_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 24) {
                                this.requestStreaming_ = codedInputStream.readBool();
                            } else if (tag == 34) {
                                this.responseTypeUrl_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 40) {
                                this.responseStreaming_ = codedInputStream.readBool();
                            } else if (tag == 50) {
                                if (!z11) {
                                    this.options_ = new ArrayList();
                                    z11 = true;
                                }
                                this.options_.add((Option) codedInputStream.readMessage(Option.parser(), extensionRegistryLite));
                            } else if (tag != 56) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.syntax_ = codedInputStream.readEnum();
                            }
                        }
                        z10 = true;
                    } catch (InvalidProtocolBufferException e10) {
                        throw e10.setUnfinishedMessage(this);
                    }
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

    public static Method parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Method) GeneratedMessageV3.parseWithIOException(f14382b, codedInputStream, extensionRegistryLite);
    }
}
