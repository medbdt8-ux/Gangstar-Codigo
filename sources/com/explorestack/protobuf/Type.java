package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.Field;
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
public final class Type extends GeneratedMessageV3 implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Type f14468a = new Type();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a1 f14469b = new a();
    private static final long serialVersionUID = 0;
    private List<Field> fields_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private d0 oneofs_;
    private List<Option> options_;
    private SourceContext sourceContext_;
    private int syntax_;

    public static final class Builder extends GeneratedMessageV3.b implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f14471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f14472c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f1 f14473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d0 f14474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List f14475g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private f1 f14476h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private SourceContext f14477i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private j1 f14478j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f14479k;

        /* synthetic */ Builder(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private void e() {
            if ((this.f14470a & 1) == 0) {
                this.f14472c = new ArrayList(this.f14472c);
                this.f14470a |= 1;
            }
        }

        private void f() {
            if ((this.f14470a & 2) == 0) {
                this.f14474f = new c0(this.f14474f);
                this.f14470a |= 2;
            }
        }

        private void g() {
            if ((this.f14470a & 4) == 0) {
                this.f14475g = new ArrayList(this.f14475g);
                this.f14470a |= 4;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return TypeProto.f14480a;
        }

        private f1 i() {
            if (this.f14473e == null) {
                this.f14473e = new f1(this.f14472c, (this.f14470a & 1) != 0, getParentForChildren(), isClean());
                this.f14472c = null;
            }
            return this.f14473e;
        }

        private f1 j() {
            if (this.f14476h == null) {
                this.f14476h = new f1(this.f14475g, (this.f14470a & 4) != 0, getParentForChildren(), isClean());
                this.f14475g = null;
            }
            return this.f14476h;
        }

        private j1 k() {
            if (this.f14478j == null) {
                this.f14478j = new j1(getSourceContext(), getParentForChildren(), isClean());
                this.f14477i = null;
            }
            return this.f14478j;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                i();
                j();
            }
        }

        public Builder addAllFields(Iterable<? extends Field> iterable) {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                e();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f14472c);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addAllOneofs(Iterable<String> iterable) {
            f();
            a.AbstractC0274a.addAll((Iterable) iterable, (List) this.f14474f);
            onChanged();
            return this;
        }

        public Builder addAllOptions(Iterable<? extends Option> iterable) {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                g();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f14475g);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addFields(Field field) {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                field.getClass();
                e();
                this.f14472c.add(field);
                onChanged();
            } else {
                f1Var.addMessage(field);
            }
            return this;
        }

        public Field.Builder addFieldsBuilder() {
            return (Field.Builder) i().addBuilder(Field.getDefaultInstance());
        }

        public Builder addOneofs(String str) {
            str.getClass();
            f();
            this.f14474f.add(str);
            onChanged();
            return this;
        }

        public Builder addOneofsBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            f();
            this.f14474f.add(byteString);
            onChanged();
            return this;
        }

        public Builder addOptions(Option option) {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                option.getClass();
                g();
                this.f14475g.add(option);
                onChanged();
            } else {
                f1Var.addMessage(option);
            }
            return this;
        }

        public Option.Builder addOptionsBuilder() {
            return (Option.Builder) j().addBuilder(Option.getDefaultInstance());
        }

        public Builder clearFields() {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                this.f14472c = Collections.emptyList();
                this.f14470a &= -2;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearName() {
            this.f14471b = Type.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public Builder clearOneofs() {
            this.f14474f = c0.f14644e;
            this.f14470a &= -3;
            onChanged();
            return this;
        }

        public Builder clearOptions() {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                this.f14475g = Collections.emptyList();
                this.f14470a &= -5;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearSourceContext() {
            if (this.f14478j == null) {
                this.f14477i = null;
                onChanged();
            } else {
                this.f14477i = null;
                this.f14478j = null;
            }
            return this;
        }

        public Builder clearSyntax() {
            this.f14479k = 0;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return TypeProto.f14480a;
        }

        @Override // com.explorestack.protobuf.r1
        public Field getFields(int i10) {
            f1 f1Var = this.f14473e;
            return f1Var == null ? (Field) this.f14472c.get(i10) : (Field) f1Var.getMessage(i10);
        }

        public Field.Builder getFieldsBuilder(int i10) {
            return (Field.Builder) i().getBuilder(i10);
        }

        public List<Field.Builder> getFieldsBuilderList() {
            return i().getBuilderList();
        }

        @Override // com.explorestack.protobuf.r1
        public int getFieldsCount() {
            f1 f1Var = this.f14473e;
            return f1Var == null ? this.f14472c.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.r1
        public List<Field> getFieldsList() {
            f1 f1Var = this.f14473e;
            return f1Var == null ? Collections.unmodifiableList(this.f14472c) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.r1
        public w getFieldsOrBuilder(int i10) {
            f1 f1Var = this.f14473e;
            return f1Var == null ? (w) this.f14472c.get(i10) : (w) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.r1
        public List<? extends w> getFieldsOrBuilderList() {
            f1 f1Var = this.f14473e;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f14472c);
        }

        @Override // com.explorestack.protobuf.r1
        public String getName() {
            Object obj = this.f14471b;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f14471b = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.r1
        public ByteString getNameBytes() {
            Object obj = this.f14471b;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f14471b = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.r1
        public String getOneofs(int i10) {
            return (String) this.f14474f.get(i10);
        }

        @Override // com.explorestack.protobuf.r1
        public ByteString getOneofsBytes(int i10) {
            return this.f14474f.getByteString(i10);
        }

        @Override // com.explorestack.protobuf.r1
        public int getOneofsCount() {
            return this.f14474f.size();
        }

        @Override // com.explorestack.protobuf.r1
        public Option getOptions(int i10) {
            f1 f1Var = this.f14476h;
            return f1Var == null ? (Option) this.f14475g.get(i10) : (Option) f1Var.getMessage(i10);
        }

        public Option.Builder getOptionsBuilder(int i10) {
            return (Option.Builder) j().getBuilder(i10);
        }

        public List<Option.Builder> getOptionsBuilderList() {
            return j().getBuilderList();
        }

        @Override // com.explorestack.protobuf.r1
        public int getOptionsCount() {
            f1 f1Var = this.f14476h;
            return f1Var == null ? this.f14475g.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.r1
        public List<Option> getOptionsList() {
            f1 f1Var = this.f14476h;
            return f1Var == null ? Collections.unmodifiableList(this.f14475g) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.r1
        public z0 getOptionsOrBuilder(int i10) {
            f1 f1Var = this.f14476h;
            return f1Var == null ? (z0) this.f14475g.get(i10) : (z0) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.r1
        public List<? extends z0> getOptionsOrBuilderList() {
            f1 f1Var = this.f14476h;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f14475g);
        }

        @Override // com.explorestack.protobuf.r1
        public SourceContext getSourceContext() {
            j1 j1Var = this.f14478j;
            if (j1Var != null) {
                return (SourceContext) j1Var.getMessage();
            }
            SourceContext sourceContext = this.f14477i;
            return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
        }

        public SourceContext.Builder getSourceContextBuilder() {
            onChanged();
            return (SourceContext.Builder) k().getBuilder();
        }

        @Override // com.explorestack.protobuf.r1
        public l1 getSourceContextOrBuilder() {
            j1 j1Var = this.f14478j;
            if (j1Var != null) {
                return (l1) j1Var.getMessageOrBuilder();
            }
            SourceContext sourceContext = this.f14477i;
            return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
        }

        @Override // com.explorestack.protobuf.r1
        public Syntax getSyntax() {
            Syntax syntaxValueOf = Syntax.valueOf(this.f14479k);
            return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
        }

        @Override // com.explorestack.protobuf.r1
        public int getSyntaxValue() {
            return this.f14479k;
        }

        @Override // com.explorestack.protobuf.r1
        public boolean hasSourceContext() {
            return (this.f14478j == null && this.f14477i == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return TypeProto.f14481b.ensureFieldAccessorsInitialized(Type.class, Builder.class);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeSourceContext(SourceContext sourceContext) {
            j1 j1Var = this.f14478j;
            if (j1Var == null) {
                SourceContext sourceContext2 = this.f14477i;
                if (sourceContext2 != null) {
                    this.f14477i = SourceContext.newBuilder(sourceContext2).mergeFrom(sourceContext).buildPartial();
                } else {
                    this.f14477i = sourceContext;
                }
                onChanged();
            } else {
                j1Var.mergeFrom(sourceContext);
            }
            return this;
        }

        public Builder removeFields(int i10) {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                e();
                this.f14472c.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder removeOptions(int i10) {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                g();
                this.f14475g.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder setFields(int i10, Field field) {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                field.getClass();
                e();
                this.f14472c.set(i10, field);
                onChanged();
            } else {
                f1Var.setMessage(i10, field);
            }
            return this;
        }

        public Builder setName(String str) {
            str.getClass();
            this.f14471b = str;
            onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f14471b = byteString;
            onChanged();
            return this;
        }

        public Builder setOneofs(int i10, String str) {
            str.getClass();
            f();
            this.f14474f.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setOptions(int i10, Option option) {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                option.getClass();
                g();
                this.f14475g.set(i10, option);
                onChanged();
            } else {
                f1Var.setMessage(i10, option);
            }
            return this;
        }

        public Builder setSourceContext(SourceContext sourceContext) {
            j1 j1Var = this.f14478j;
            if (j1Var == null) {
                sourceContext.getClass();
                this.f14477i = sourceContext;
                onChanged();
            } else {
                j1Var.setMessage(sourceContext);
            }
            return this;
        }

        public Builder setSyntax(Syntax syntax) {
            syntax.getClass();
            this.f14479k = syntax.getNumber();
            onChanged();
            return this;
        }

        public Builder setSyntaxValue(int i10) {
            this.f14479k = i10;
            onChanged();
            return this;
        }

        /* synthetic */ Builder(a aVar) {
            this();
        }

        @Override // com.explorestack.protobuf.r1
        public d1 getOneofsList() {
            return this.f14474f.getUnmodifiableView();
        }

        private Builder() {
            this.f14471b = "";
            this.f14472c = Collections.emptyList();
            this.f14474f = c0.f14644e;
            this.f14475g = Collections.emptyList();
            this.f14479k = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Type build() {
            Type typeBuildPartial = buildPartial();
            if (typeBuildPartial.isInitialized()) {
                return typeBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) typeBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Type buildPartial() {
            Type type = new Type(this, (a) null);
            type.name_ = this.f14471b;
            f1 f1Var = this.f14473e;
            if (f1Var != null) {
                type.fields_ = f1Var.build();
            } else {
                if ((this.f14470a & 1) != 0) {
                    this.f14472c = Collections.unmodifiableList(this.f14472c);
                    this.f14470a &= -2;
                }
                type.fields_ = this.f14472c;
            }
            if ((this.f14470a & 2) != 0) {
                this.f14474f = this.f14474f.getUnmodifiableView();
                this.f14470a &= -3;
            }
            type.oneofs_ = this.f14474f;
            f1 f1Var2 = this.f14476h;
            if (f1Var2 != null) {
                type.options_ = f1Var2.build();
            } else {
                if ((this.f14470a & 4) != 0) {
                    this.f14475g = Collections.unmodifiableList(this.f14475g);
                    this.f14470a &= -5;
                }
                type.options_ = this.f14475g;
            }
            j1 j1Var = this.f14478j;
            if (j1Var == null) {
                type.sourceContext_ = this.f14477i;
            } else {
                type.sourceContext_ = (SourceContext) j1Var.build();
            }
            type.syntax_ = this.f14479k;
            onBuilt();
            return type;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public Type getDefaultInstanceForType() {
            return Type.getDefaultInstance();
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

        public Field.Builder addFieldsBuilder(int i10) {
            return (Field.Builder) i().addBuilder(i10, Field.getDefaultInstance());
        }

        public Option.Builder addOptionsBuilder(int i10) {
            return (Option.Builder) j().addBuilder(i10, Option.getDefaultInstance());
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
            this.f14471b = "";
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                this.f14472c = Collections.emptyList();
                this.f14470a &= -2;
            } else {
                f1Var.clear();
            }
            this.f14474f = c0.f14644e;
            this.f14470a &= -3;
            f1 f1Var2 = this.f14476h;
            if (f1Var2 == null) {
                this.f14475g = Collections.emptyList();
                this.f14470a &= -5;
            } else {
                f1Var2.clear();
            }
            if (this.f14478j == null) {
                this.f14477i = null;
            } else {
                this.f14477i = null;
                this.f14478j = null;
            }
            this.f14479k = 0;
            return this;
        }

        public Builder setSourceContext(SourceContext.Builder builder) {
            j1 j1Var = this.f14478j;
            if (j1Var == null) {
                this.f14477i = builder.build();
                onChanged();
            } else {
                j1Var.setMessage(builder.build());
            }
            return this;
        }

        public Builder addFields(int i10, Field field) {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                field.getClass();
                e();
                this.f14472c.add(i10, field);
                onChanged();
            } else {
                f1Var.addMessage(i10, field);
            }
            return this;
        }

        public Builder addOptions(int i10, Option option) {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                option.getClass();
                g();
                this.f14475g.add(i10, option);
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
            if (message instanceof Type) {
                return mergeFrom((Type) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setFields(int i10, Field.Builder builder) {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                e();
                this.f14472c.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        public Builder setOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                g();
                this.f14475g.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        private Builder(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f14471b = "";
            this.f14472c = Collections.emptyList();
            this.f14474f = c0.f14644e;
            this.f14475g = Collections.emptyList();
            this.f14479k = 0;
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(Type type) {
            if (type == Type.getDefaultInstance()) {
                return this;
            }
            if (!type.getName().isEmpty()) {
                this.f14471b = type.name_;
                onChanged();
            }
            if (this.f14473e == null) {
                if (!type.fields_.isEmpty()) {
                    if (this.f14472c.isEmpty()) {
                        this.f14472c = type.fields_;
                        this.f14470a &= -2;
                    } else {
                        e();
                        this.f14472c.addAll(type.fields_);
                    }
                    onChanged();
                }
            } else if (!type.fields_.isEmpty()) {
                if (!this.f14473e.isEmpty()) {
                    this.f14473e.addAllMessages(type.fields_);
                } else {
                    this.f14473e.dispose();
                    this.f14473e = null;
                    this.f14472c = type.fields_;
                    this.f14470a &= -2;
                    this.f14473e = GeneratedMessageV3.alwaysUseFieldBuilders ? i() : null;
                }
            }
            if (!type.oneofs_.isEmpty()) {
                if (this.f14474f.isEmpty()) {
                    this.f14474f = type.oneofs_;
                    this.f14470a &= -3;
                } else {
                    f();
                    this.f14474f.addAll(type.oneofs_);
                }
                onChanged();
            }
            if (this.f14476h == null) {
                if (!type.options_.isEmpty()) {
                    if (this.f14475g.isEmpty()) {
                        this.f14475g = type.options_;
                        this.f14470a &= -5;
                    } else {
                        g();
                        this.f14475g.addAll(type.options_);
                    }
                    onChanged();
                }
            } else if (!type.options_.isEmpty()) {
                if (!this.f14476h.isEmpty()) {
                    this.f14476h.addAllMessages(type.options_);
                } else {
                    this.f14476h.dispose();
                    this.f14476h = null;
                    this.f14475g = type.options_;
                    this.f14470a &= -5;
                    this.f14476h = GeneratedMessageV3.alwaysUseFieldBuilders ? j() : null;
                }
            }
            if (type.hasSourceContext()) {
                mergeSourceContext(type.getSourceContext());
            }
            if (type.syntax_ != 0) {
                setSyntaxValue(type.getSyntaxValue());
            }
            mergeUnknownFields(type.unknownFields);
            onChanged();
            return this;
        }

        public Builder addFields(Field.Builder builder) {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                e();
                this.f14472c.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addOptions(Option.Builder builder) {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                g();
                this.f14475g.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addFields(int i10, Field.Builder builder) {
            f1 f1Var = this.f14473e;
            if (f1Var == null) {
                e();
                this.f14472c.add(i10, builder.build());
                onChanged();
            } else {
                f1Var.addMessage(i10, builder.build());
            }
            return this;
        }

        public Builder addOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f14476h;
            if (f1Var == null) {
                g();
                this.f14475g.add(i10, builder.build());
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
        public com.explorestack.protobuf.Type.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.Type.access$900()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                com.explorestack.protobuf.Type r3 = (com.explorestack.protobuf.Type) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                com.explorestack.protobuf.Type r4 = (com.explorestack.protobuf.Type) r4     // Catch: java.lang.Throwable -> L11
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
            throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.Type.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.Type$Builder");
        }
    }

    static class a extends b {
        a() {
        }

        @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
        public Type parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new Type(codedInputStream, extensionRegistryLite, null);
        }
    }

    /* synthetic */ Type(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, a aVar) {
        this(codedInputStream, extensionRegistryLite);
    }

    public static Type getDefaultInstance() {
        return f14468a;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return TypeProto.f14480a;
    }

    public static Builder newBuilder() {
        return f14468a.toBuilder();
    }

    public static Type parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Type) GeneratedMessageV3.parseDelimitedWithIOException(f14469b, inputStream);
    }

    public static Type parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Type) f14469b.parseFrom(byteBuffer);
    }

    public static a1 parser() {
        return f14469b;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Type)) {
            return super.equals(obj);
        }
        Type type = (Type) obj;
        if (getName().equals(type.getName()) && getFieldsList().equals(type.getFieldsList()) && getOneofsList().equals(type.getOneofsList()) && getOptionsList().equals(type.getOptionsList()) && hasSourceContext() == type.hasSourceContext()) {
            return (!hasSourceContext() || getSourceContext().equals(type.getSourceContext())) && this.syntax_ == type.syntax_ && this.unknownFields.equals(type.unknownFields);
        }
        return false;
    }

    @Override // com.explorestack.protobuf.r1
    public Field getFields(int i10) {
        return this.fields_.get(i10);
    }

    @Override // com.explorestack.protobuf.r1
    public int getFieldsCount() {
        return this.fields_.size();
    }

    @Override // com.explorestack.protobuf.r1
    public List<Field> getFieldsList() {
        return this.fields_;
    }

    @Override // com.explorestack.protobuf.r1
    public w getFieldsOrBuilder(int i10) {
        return this.fields_.get(i10);
    }

    @Override // com.explorestack.protobuf.r1
    public List<? extends w> getFieldsOrBuilderList() {
        return this.fields_;
    }

    @Override // com.explorestack.protobuf.r1
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.r1
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.name_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.r1
    public String getOneofs(int i10) {
        return (String) this.oneofs_.get(i10);
    }

    @Override // com.explorestack.protobuf.r1
    public ByteString getOneofsBytes(int i10) {
        return this.oneofs_.getByteString(i10);
    }

    @Override // com.explorestack.protobuf.r1
    public int getOneofsCount() {
        return this.oneofs_.size();
    }

    @Override // com.explorestack.protobuf.r1
    public Option getOptions(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.r1
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // com.explorestack.protobuf.r1
    public List<Option> getOptionsList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.r1
    public z0 getOptionsOrBuilder(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.r1
    public List<? extends z0> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        return f14469b;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        for (int i11 = 0; i11 < this.fields_.size(); i11++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, this.fields_.get(i11));
        }
        int iComputeStringSizeNoTag = 0;
        for (int i12 = 0; i12 < this.oneofs_.size(); i12++) {
            iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.oneofs_.getRaw(i12));
        }
        int size = iComputeStringSize + iComputeStringSizeNoTag + getOneofsList().size();
        for (int i13 = 0; i13 < this.options_.size(); i13++) {
            size += CodedOutputStream.computeMessageSize(4, this.options_.get(i13));
        }
        if (this.sourceContext_ != null) {
            size += CodedOutputStream.computeMessageSize(5, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            size += CodedOutputStream.computeEnumSize(6, this.syntax_);
        }
        int serializedSize = size + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.r1
    public SourceContext getSourceContext() {
        SourceContext sourceContext = this.sourceContext_;
        return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
    }

    @Override // com.explorestack.protobuf.r1
    public l1 getSourceContextOrBuilder() {
        return getSourceContext();
    }

    @Override // com.explorestack.protobuf.r1
    public Syntax getSyntax() {
        Syntax syntaxValueOf = Syntax.valueOf(this.syntax_);
        return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
    }

    @Override // com.explorestack.protobuf.r1
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.explorestack.protobuf.r1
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
        if (getFieldsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getFieldsList().hashCode();
        }
        if (getOneofsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getOneofsList().hashCode();
        }
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 4) * 53) + getOptionsList().hashCode();
        }
        if (hasSourceContext()) {
            iHashCode = (((iHashCode * 37) + 5) * 53) + getSourceContext().hashCode();
        }
        int iHashCode2 = (((((iHashCode * 37) + 6) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
        return TypeProto.f14481b.ensureFieldAccessorsInitialized(Type.class, Builder.class);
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
        return new Type();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.explorestack.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
        return new Builder(cVar, null);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
        }
        for (int i10 = 0; i10 < this.fields_.size(); i10++) {
            codedOutputStream.writeMessage(2, this.fields_.get(i10));
        }
        for (int i11 = 0; i11 < this.oneofs_.size(); i11++) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.oneofs_.getRaw(i11));
        }
        for (int i12 = 0; i12 < this.options_.size(); i12++) {
            codedOutputStream.writeMessage(4, this.options_.get(i12));
        }
        if (this.sourceContext_ != null) {
            codedOutputStream.writeMessage(5, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            codedOutputStream.writeEnum(6, this.syntax_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Type(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static Builder newBuilder(Type type) {
        return f14468a.toBuilder().mergeFrom(type);
    }

    public static Type parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Type) f14469b.parseFrom(byteBuffer, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.r1
    public d1 getOneofsList() {
        return this.oneofs_;
    }

    private Type(GeneratedMessageV3.b bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Type parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Type) GeneratedMessageV3.parseDelimitedWithIOException(f14469b, inputStream, extensionRegistryLite);
    }

    public static Type parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Type) f14469b.parseFrom(byteString);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public Type getDefaultInstanceForType() {
        return f14468a;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == f14468a ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static Type parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Type) f14469b.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private Type() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.fields_ = Collections.emptyList();
        this.oneofs_ = c0.f14644e;
        this.options_ = Collections.emptyList();
        this.syntax_ = 0;
    }

    public static Type parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Type) f14469b.parseFrom(bArr);
    }

    public static Type parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Type) f14469b.parseFrom(bArr, extensionRegistryLite);
    }

    public static Type parseFrom(InputStream inputStream) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(f14469b, inputStream);
    }

    public static Type parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(f14469b, inputStream, extensionRegistryLite);
    }

    public static Type parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(f14469b, codedInputStream);
    }

    private Type(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int tag = codedInputStream.readTag();
                    if (tag != 0) {
                        if (tag == 10) {
                            this.name_ = codedInputStream.readStringRequireUtf8();
                        } else if (tag == 18) {
                            if ((i10 & 1) == 0) {
                                this.fields_ = new ArrayList();
                                i10 |= 1;
                            }
                            this.fields_.add((Field) codedInputStream.readMessage(Field.parser(), extensionRegistryLite));
                        } else if (tag == 26) {
                            String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                            if ((i10 & 2) == 0) {
                                this.oneofs_ = new c0();
                                i10 |= 2;
                            }
                            this.oneofs_.add(stringRequireUtf8);
                        } else if (tag == 34) {
                            if ((i10 & 4) == 0) {
                                this.options_ = new ArrayList();
                                i10 |= 4;
                            }
                            this.options_.add((Option) codedInputStream.readMessage(Option.parser(), extensionRegistryLite));
                        } else if (tag == 42) {
                            SourceContext sourceContext = this.sourceContext_;
                            SourceContext.Builder builder = sourceContext != null ? sourceContext.toBuilder() : null;
                            SourceContext sourceContext2 = (SourceContext) codedInputStream.readMessage(SourceContext.parser(), extensionRegistryLite);
                            this.sourceContext_ = sourceContext2;
                            if (builder != null) {
                                builder.mergeFrom(sourceContext2);
                                this.sourceContext_ = builder.buildPartial();
                            }
                        } else if (tag != 48) {
                            if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                            }
                        } else {
                            this.syntax_ = codedInputStream.readEnum();
                        }
                    }
                    z10 = true;
                } catch (InvalidProtocolBufferException e10) {
                    throw e10.setUnfinishedMessage(this);
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((i10 & 1) != 0) {
                    this.fields_ = Collections.unmodifiableList(this.fields_);
                }
                if ((i10 & 2) != 0) {
                    this.oneofs_ = this.oneofs_.getUnmodifiableView();
                }
                if ((i10 & 4) != 0) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = bVarNewBuilder.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i10 & 1) != 0) {
            this.fields_ = Collections.unmodifiableList(this.fields_);
        }
        if ((i10 & 2) != 0) {
            this.oneofs_ = this.oneofs_.getUnmodifiableView();
        }
        if ((i10 & 4) != 0) {
            this.options_ = Collections.unmodifiableList(this.options_);
        }
        this.unknownFields = bVarNewBuilder.build();
        makeExtensionsImmutable();
    }

    public static Type parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(f14469b, codedInputStream, extensionRegistryLite);
    }
}
