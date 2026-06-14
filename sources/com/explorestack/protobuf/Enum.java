package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.EnumValue;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.Option;
import com.explorestack.protobuf.SourceContext;
import com.explorestack.protobuf.UnknownFieldSet;
import com.explorestack.protobuf.a;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Enum extends GeneratedMessageV3 implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Enum f13985a = new Enum();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a1 f13986b = new a();
    private static final long serialVersionUID = 0;
    private List<EnumValue> enumvalue_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private List<Option> options_;
    private SourceContext sourceContext_;
    private int syntax_;

    public static final class Builder extends GeneratedMessageV3.b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f13988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f13989c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f1 f13990e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f13991f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private f1 f13992g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private SourceContext f13993h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private j1 f13994i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13995j;

        /* synthetic */ Builder(a aVar) {
            this();
        }

        private void e() {
            if ((this.f13987a & 1) == 0) {
                this.f13989c = new ArrayList(this.f13989c);
                this.f13987a |= 1;
            }
        }

        private void f() {
            if ((this.f13987a & 2) == 0) {
                this.f13991f = new ArrayList(this.f13991f);
                this.f13987a |= 2;
            }
        }

        private f1 g() {
            if (this.f13990e == null) {
                this.f13990e = new f1(this.f13989c, (this.f13987a & 1) != 0, getParentForChildren(), isClean());
                this.f13989c = null;
            }
            return this.f13990e;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TypeProto.f14484e;
        }

        private f1 i() {
            if (this.f13992g == null) {
                this.f13992g = new f1(this.f13991f, (this.f13987a & 2) != 0, getParentForChildren(), isClean());
                this.f13991f = null;
            }
            return this.f13992g;
        }

        private j1 j() {
            if (this.f13994i == null) {
                this.f13994i = new j1(getSourceContext(), getParentForChildren(), isClean());
                this.f13993h = null;
            }
            return this.f13994i;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                g();
                i();
            }
        }

        public Builder addAllEnumvalue(Iterable<? extends EnumValue> iterable) {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                e();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f13989c);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addAllOptions(Iterable<? extends Option> iterable) {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                f();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f13991f);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addEnumvalue(EnumValue enumValue) {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                enumValue.getClass();
                e();
                this.f13989c.add(enumValue);
                onChanged();
            } else {
                f1Var.addMessage(enumValue);
            }
            return this;
        }

        public EnumValue.Builder addEnumvalueBuilder() {
            return (EnumValue.Builder) g().addBuilder(EnumValue.getDefaultInstance());
        }

        public Builder addOptions(Option option) {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                option.getClass();
                f();
                this.f13991f.add(option);
                onChanged();
            } else {
                f1Var.addMessage(option);
            }
            return this;
        }

        public Option.Builder addOptionsBuilder() {
            return (Option.Builder) i().addBuilder(Option.getDefaultInstance());
        }

        public Builder clearEnumvalue() {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                this.f13989c = Collections.emptyList();
                this.f13987a &= -2;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearName() {
            this.f13988b = Enum.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public Builder clearOptions() {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                this.f13991f = Collections.emptyList();
                this.f13987a &= -3;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearSourceContext() {
            if (this.f13994i == null) {
                this.f13993h = null;
                onChanged();
            } else {
                this.f13993h = null;
                this.f13994i = null;
            }
            return this;
        }

        public Builder clearSyntax() {
            this.f13995j = 0;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return TypeProto.f14484e;
        }

        @Override // com.explorestack.protobuf.o
        public EnumValue getEnumvalue(int i10) {
            f1 f1Var = this.f13990e;
            return f1Var == null ? (EnumValue) this.f13989c.get(i10) : (EnumValue) f1Var.getMessage(i10);
        }

        public EnumValue.Builder getEnumvalueBuilder(int i10) {
            return (EnumValue.Builder) g().getBuilder(i10);
        }

        public List<EnumValue.Builder> getEnumvalueBuilderList() {
            return g().getBuilderList();
        }

        @Override // com.explorestack.protobuf.o
        public int getEnumvalueCount() {
            f1 f1Var = this.f13990e;
            return f1Var == null ? this.f13989c.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.o
        public List<EnumValue> getEnumvalueList() {
            f1 f1Var = this.f13990e;
            return f1Var == null ? Collections.unmodifiableList(this.f13989c) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.o
        public p getEnumvalueOrBuilder(int i10) {
            f1 f1Var = this.f13990e;
            return f1Var == null ? (p) this.f13989c.get(i10) : (p) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.o
        public List<? extends p> getEnumvalueOrBuilderList() {
            f1 f1Var = this.f13990e;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f13989c);
        }

        @Override // com.explorestack.protobuf.o
        public String getName() {
            Object obj = this.f13988b;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f13988b = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.o
        public ByteString getNameBytes() {
            Object obj = this.f13988b;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f13988b = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.o
        public Option getOptions(int i10) {
            f1 f1Var = this.f13992g;
            return f1Var == null ? (Option) this.f13991f.get(i10) : (Option) f1Var.getMessage(i10);
        }

        public Option.Builder getOptionsBuilder(int i10) {
            return (Option.Builder) i().getBuilder(i10);
        }

        public List<Option.Builder> getOptionsBuilderList() {
            return i().getBuilderList();
        }

        @Override // com.explorestack.protobuf.o
        public int getOptionsCount() {
            f1 f1Var = this.f13992g;
            return f1Var == null ? this.f13991f.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.o
        public List<Option> getOptionsList() {
            f1 f1Var = this.f13992g;
            return f1Var == null ? Collections.unmodifiableList(this.f13991f) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.o
        public z0 getOptionsOrBuilder(int i10) {
            f1 f1Var = this.f13992g;
            return f1Var == null ? (z0) this.f13991f.get(i10) : (z0) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.o
        public List<? extends z0> getOptionsOrBuilderList() {
            f1 f1Var = this.f13992g;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f13991f);
        }

        @Override // com.explorestack.protobuf.o
        public SourceContext getSourceContext() {
            j1 j1Var = this.f13994i;
            if (j1Var != null) {
                return (SourceContext) j1Var.getMessage();
            }
            SourceContext sourceContext = this.f13993h;
            return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
        }

        public SourceContext.Builder getSourceContextBuilder() {
            onChanged();
            return (SourceContext.Builder) j().getBuilder();
        }

        @Override // com.explorestack.protobuf.o
        public l1 getSourceContextOrBuilder() {
            j1 j1Var = this.f13994i;
            if (j1Var != null) {
                return (l1) j1Var.getMessageOrBuilder();
            }
            SourceContext sourceContext = this.f13993h;
            return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
        }

        @Override // com.explorestack.protobuf.o
        public Syntax getSyntax() {
            Syntax syntaxValueOf = Syntax.valueOf(this.f13995j);
            return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
        }

        @Override // com.explorestack.protobuf.o
        public int getSyntaxValue() {
            return this.f13995j;
        }

        @Override // com.explorestack.protobuf.o
        public boolean hasSourceContext() {
            return (this.f13994i == null && this.f13993h == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return TypeProto.f14485f.ensureFieldAccessorsInitialized(Enum.class, Builder.class);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeSourceContext(SourceContext sourceContext) {
            j1 j1Var = this.f13994i;
            if (j1Var == null) {
                SourceContext sourceContext2 = this.f13993h;
                if (sourceContext2 != null) {
                    this.f13993h = SourceContext.newBuilder(sourceContext2).mergeFrom(sourceContext).buildPartial();
                } else {
                    this.f13993h = sourceContext;
                }
                onChanged();
            } else {
                j1Var.mergeFrom(sourceContext);
            }
            return this;
        }

        public Builder removeEnumvalue(int i10) {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                e();
                this.f13989c.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder removeOptions(int i10) {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                f();
                this.f13991f.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder setEnumvalue(int i10, EnumValue enumValue) {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                enumValue.getClass();
                e();
                this.f13989c.set(i10, enumValue);
                onChanged();
            } else {
                f1Var.setMessage(i10, enumValue);
            }
            return this;
        }

        public Builder setName(String str) {
            str.getClass();
            this.f13988b = str;
            onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f13988b = byteString;
            onChanged();
            return this;
        }

        public Builder setOptions(int i10, Option option) {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                option.getClass();
                f();
                this.f13991f.set(i10, option);
                onChanged();
            } else {
                f1Var.setMessage(i10, option);
            }
            return this;
        }

        public Builder setSourceContext(SourceContext sourceContext) {
            j1 j1Var = this.f13994i;
            if (j1Var == null) {
                sourceContext.getClass();
                this.f13993h = sourceContext;
                onChanged();
            } else {
                j1Var.setMessage(sourceContext);
            }
            return this;
        }

        public Builder setSyntax(Syntax syntax) {
            syntax.getClass();
            this.f13995j = syntax.getNumber();
            onChanged();
            return this;
        }

        public Builder setSyntaxValue(int i10) {
            this.f13995j = i10;
            onChanged();
            return this;
        }

        /* synthetic */ Builder(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private Builder() {
            this.f13988b = "";
            this.f13989c = Collections.emptyList();
            this.f13991f = Collections.emptyList();
            this.f13995j = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Enum build() {
            Enum enumBuildPartial = buildPartial();
            if (enumBuildPartial.isInitialized()) {
                return enumBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) enumBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Enum buildPartial() {
            Enum r02 = new Enum(this, (a) null);
            r02.name_ = this.f13988b;
            f1 f1Var = this.f13990e;
            if (f1Var != null) {
                r02.enumvalue_ = f1Var.build();
            } else {
                if ((this.f13987a & 1) != 0) {
                    this.f13989c = Collections.unmodifiableList(this.f13989c);
                    this.f13987a &= -2;
                }
                r02.enumvalue_ = this.f13989c;
            }
            f1 f1Var2 = this.f13992g;
            if (f1Var2 != null) {
                r02.options_ = f1Var2.build();
            } else {
                if ((this.f13987a & 2) != 0) {
                    this.f13991f = Collections.unmodifiableList(this.f13991f);
                    this.f13987a &= -3;
                }
                r02.options_ = this.f13991f;
            }
            j1 j1Var = this.f13994i;
            if (j1Var == null) {
                r02.sourceContext_ = this.f13993h;
            } else {
                r02.sourceContext_ = (SourceContext) j1Var.build();
            }
            r02.syntax_ = this.f13995j;
            onBuilt();
            return r02;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public Enum getDefaultInstanceForType() {
            return Enum.getDefaultInstance();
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

        public EnumValue.Builder addEnumvalueBuilder(int i10) {
            return (EnumValue.Builder) g().addBuilder(i10, EnumValue.getDefaultInstance());
        }

        public Option.Builder addOptionsBuilder(int i10) {
            return (Option.Builder) i().addBuilder(i10, Option.getDefaultInstance());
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
            this.f13988b = "";
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                this.f13989c = Collections.emptyList();
                this.f13987a &= -2;
            } else {
                f1Var.clear();
            }
            f1 f1Var2 = this.f13992g;
            if (f1Var2 == null) {
                this.f13991f = Collections.emptyList();
                this.f13987a &= -3;
            } else {
                f1Var2.clear();
            }
            if (this.f13994i == null) {
                this.f13993h = null;
            } else {
                this.f13993h = null;
                this.f13994i = null;
            }
            this.f13995j = 0;
            return this;
        }

        public Builder setSourceContext(SourceContext.Builder builder) {
            j1 j1Var = this.f13994i;
            if (j1Var == null) {
                this.f13993h = builder.build();
                onChanged();
            } else {
                j1Var.setMessage(builder.build());
            }
            return this;
        }

        public Builder addEnumvalue(int i10, EnumValue enumValue) {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                enumValue.getClass();
                e();
                this.f13989c.add(i10, enumValue);
                onChanged();
            } else {
                f1Var.addMessage(i10, enumValue);
            }
            return this;
        }

        public Builder addOptions(int i10, Option option) {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                option.getClass();
                f();
                this.f13991f.add(i10, option);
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
            if (message instanceof Enum) {
                return mergeFrom((Enum) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setEnumvalue(int i10, EnumValue.Builder builder) {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                e();
                this.f13989c.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        public Builder setOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                f();
                this.f13991f.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        private Builder(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f13988b = "";
            this.f13989c = Collections.emptyList();
            this.f13991f = Collections.emptyList();
            this.f13995j = 0;
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(Enum r42) {
            if (r42 == Enum.getDefaultInstance()) {
                return this;
            }
            if (!r42.getName().isEmpty()) {
                this.f13988b = r42.name_;
                onChanged();
            }
            if (this.f13990e == null) {
                if (!r42.enumvalue_.isEmpty()) {
                    if (this.f13989c.isEmpty()) {
                        this.f13989c = r42.enumvalue_;
                        this.f13987a &= -2;
                    } else {
                        e();
                        this.f13989c.addAll(r42.enumvalue_);
                    }
                    onChanged();
                }
            } else if (!r42.enumvalue_.isEmpty()) {
                if (!this.f13990e.isEmpty()) {
                    this.f13990e.addAllMessages(r42.enumvalue_);
                } else {
                    this.f13990e.dispose();
                    this.f13990e = null;
                    this.f13989c = r42.enumvalue_;
                    this.f13987a &= -2;
                    this.f13990e = GeneratedMessageV3.alwaysUseFieldBuilders ? g() : null;
                }
            }
            if (this.f13992g == null) {
                if (!r42.options_.isEmpty()) {
                    if (this.f13991f.isEmpty()) {
                        this.f13991f = r42.options_;
                        this.f13987a &= -3;
                    } else {
                        f();
                        this.f13991f.addAll(r42.options_);
                    }
                    onChanged();
                }
            } else if (!r42.options_.isEmpty()) {
                if (!this.f13992g.isEmpty()) {
                    this.f13992g.addAllMessages(r42.options_);
                } else {
                    this.f13992g.dispose();
                    this.f13992g = null;
                    this.f13991f = r42.options_;
                    this.f13987a &= -3;
                    this.f13992g = GeneratedMessageV3.alwaysUseFieldBuilders ? i() : null;
                }
            }
            if (r42.hasSourceContext()) {
                mergeSourceContext(r42.getSourceContext());
            }
            if (r42.syntax_ != 0) {
                setSyntaxValue(r42.getSyntaxValue());
            }
            mergeUnknownFields(r42.unknownFields);
            onChanged();
            return this;
        }

        public Builder addEnumvalue(EnumValue.Builder builder) {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                e();
                this.f13989c.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addOptions(Option.Builder builder) {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                f();
                this.f13991f.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addEnumvalue(int i10, EnumValue.Builder builder) {
            f1 f1Var = this.f13990e;
            if (f1Var == null) {
                e();
                this.f13989c.add(i10, builder.build());
                onChanged();
            } else {
                f1Var.addMessage(i10, builder.build());
            }
            return this;
        }

        public Builder addOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f13992g;
            if (f1Var == null) {
                f();
                this.f13991f.add(i10, builder.build());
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
        public com.explorestack.protobuf.Enum.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.Enum.access$800()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                com.explorestack.protobuf.Enum r3 = (com.explorestack.protobuf.Enum) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                com.explorestack.protobuf.Enum r4 = (com.explorestack.protobuf.Enum) r4     // Catch: java.lang.Throwable -> L11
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
            throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.Enum.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.Enum$Builder");
        }
    }

    static class a extends b {
        a() {
        }

        @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
        public Enum parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new Enum(codedInputStream, extensionRegistryLite, null);
        }
    }

    /* synthetic */ Enum(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, a aVar) {
        this(codedInputStream, extensionRegistryLite);
    }

    public static Enum getDefaultInstance() {
        return f13985a;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TypeProto.f14484e;
    }

    public static Builder newBuilder() {
        return f13985a.toBuilder();
    }

    public static Enum parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Enum) GeneratedMessageV3.parseDelimitedWithIOException(f13986b, inputStream);
    }

    public static Enum parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Enum) f13986b.parseFrom(byteBuffer);
    }

    public static a1 parser() {
        return f13986b;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Enum)) {
            return super.equals(obj);
        }
        Enum r52 = (Enum) obj;
        if (getName().equals(r52.getName()) && getEnumvalueList().equals(r52.getEnumvalueList()) && getOptionsList().equals(r52.getOptionsList()) && hasSourceContext() == r52.hasSourceContext()) {
            return (!hasSourceContext() || getSourceContext().equals(r52.getSourceContext())) && this.syntax_ == r52.syntax_ && this.unknownFields.equals(r52.unknownFields);
        }
        return false;
    }

    @Override // com.explorestack.protobuf.o
    public EnumValue getEnumvalue(int i10) {
        return this.enumvalue_.get(i10);
    }

    @Override // com.explorestack.protobuf.o
    public int getEnumvalueCount() {
        return this.enumvalue_.size();
    }

    @Override // com.explorestack.protobuf.o
    public List<EnumValue> getEnumvalueList() {
        return this.enumvalue_;
    }

    @Override // com.explorestack.protobuf.o
    public p getEnumvalueOrBuilder(int i10) {
        return this.enumvalue_.get(i10);
    }

    @Override // com.explorestack.protobuf.o
    public List<? extends p> getEnumvalueOrBuilderList() {
        return this.enumvalue_;
    }

    @Override // com.explorestack.protobuf.o
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.o
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.name_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.o
    public Option getOptions(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.o
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // com.explorestack.protobuf.o
    public List<Option> getOptionsList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.o
    public z0 getOptionsOrBuilder(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.o
    public List<? extends z0> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        return f13986b;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        for (int i11 = 0; i11 < this.enumvalue_.size(); i11++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, this.enumvalue_.get(i11));
        }
        for (int i12 = 0; i12 < this.options_.size(); i12++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(3, this.options_.get(i12));
        }
        if (this.sourceContext_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(4, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(5, this.syntax_);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.o
    public SourceContext getSourceContext() {
        SourceContext sourceContext = this.sourceContext_;
        return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
    }

    @Override // com.explorestack.protobuf.o
    public l1 getSourceContextOrBuilder() {
        return getSourceContext();
    }

    @Override // com.explorestack.protobuf.o
    public Syntax getSyntax() {
        Syntax syntaxValueOf = Syntax.valueOf(this.syntax_);
        return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
    }

    @Override // com.explorestack.protobuf.o
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.explorestack.protobuf.o
    public boolean hasSourceContext() {
        return this.sourceContext_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode();
        if (getEnumvalueCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getEnumvalueList().hashCode();
        }
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getOptionsList().hashCode();
        }
        if (hasSourceContext()) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getSourceContext().hashCode();
        }
        int iHashCode2 = (((((iHashCode * 37) + 5) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
        return TypeProto.f14485f.ensureFieldAccessorsInitialized(Enum.class, Builder.class);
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
        return new Enum();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.explorestack.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
        return new Builder(cVar, null);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
        }
        for (int i10 = 0; i10 < this.enumvalue_.size(); i10++) {
            codedOutputStream.writeMessage(2, this.enumvalue_.get(i10));
        }
        for (int i11 = 0; i11 < this.options_.size(); i11++) {
            codedOutputStream.writeMessage(3, this.options_.get(i11));
        }
        if (this.sourceContext_ != null) {
            codedOutputStream.writeMessage(4, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            codedOutputStream.writeEnum(5, this.syntax_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Enum(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static Builder newBuilder(Enum r12) {
        return f13985a.toBuilder().mergeFrom(r12);
    }

    public static Enum parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Enum) f13986b.parseFrom(byteBuffer, extensionRegistryLite);
    }

    private Enum(GeneratedMessageV3.b bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Enum parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Enum) GeneratedMessageV3.parseDelimitedWithIOException(f13986b, inputStream, extensionRegistryLite);
    }

    public static Enum parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Enum) f13986b.parseFrom(byteString);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public Enum getDefaultInstanceForType() {
        return f13985a;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == f13985a ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static Enum parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Enum) f13986b.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private Enum() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.enumvalue_ = Collections.emptyList();
        this.options_ = Collections.emptyList();
        this.syntax_ = 0;
    }

    public static Enum parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Enum) f13986b.parseFrom(bArr);
    }

    public static Enum parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Enum) f13986b.parseFrom(bArr, extensionRegistryLite);
    }

    public static Enum parseFrom(InputStream inputStream) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(f13986b, inputStream);
    }

    public static Enum parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(f13986b, inputStream, extensionRegistryLite);
    }

    private Enum(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.name_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                if ((i10 & 1) == 0) {
                                    this.enumvalue_ = new ArrayList();
                                    i10 |= 1;
                                }
                                this.enumvalue_.add((EnumValue) codedInputStream.readMessage(EnumValue.parser(), extensionRegistryLite));
                            } else if (tag == 26) {
                                if ((i10 & 2) == 0) {
                                    this.options_ = new ArrayList();
                                    i10 |= 2;
                                }
                                this.options_.add((Option) codedInputStream.readMessage(Option.parser(), extensionRegistryLite));
                            } else if (tag == 34) {
                                SourceContext sourceContext = this.sourceContext_;
                                SourceContext.Builder builder = sourceContext != null ? sourceContext.toBuilder() : null;
                                SourceContext sourceContext2 = (SourceContext) codedInputStream.readMessage(SourceContext.parser(), extensionRegistryLite);
                                this.sourceContext_ = sourceContext2;
                                if (builder != null) {
                                    builder.mergeFrom(sourceContext2);
                                    this.sourceContext_ = builder.buildPartial();
                                }
                            } else if (tag != 40) {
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
                if ((i10 & 1) != 0) {
                    this.enumvalue_ = Collections.unmodifiableList(this.enumvalue_);
                }
                if ((i10 & 2) != 0) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = bVarNewBuilder.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i10 & 1) != 0) {
            this.enumvalue_ = Collections.unmodifiableList(this.enumvalue_);
        }
        if ((i10 & 2) != 0) {
            this.options_ = Collections.unmodifiableList(this.options_);
        }
        this.unknownFields = bVarNewBuilder.build();
        makeExtensionsImmutable();
    }

    public static Enum parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(f13986b, codedInputStream);
    }

    public static Enum parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(f13986b, codedInputStream, extensionRegistryLite);
    }
}
