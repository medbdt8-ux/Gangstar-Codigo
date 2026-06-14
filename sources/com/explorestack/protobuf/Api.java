package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.Method;
import com.explorestack.protobuf.Mixin;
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
public final class Api extends GeneratedMessageV3 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Api f13529a = new Api();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a1 f13530b = new a();
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private List<Method> methods_;
    private List<Mixin> mixins_;
    private volatile Object name_;
    private List<Option> options_;
    private SourceContext sourceContext_;
    private int syntax_;
    private volatile Object version_;

    public static final class Builder extends GeneratedMessageV3.b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f13532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f13533c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f1 f13534e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f13535f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private f1 f13536g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Object f13537h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private SourceContext f13538i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private j1 f13539j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List f13540k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f1 f13541l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f13542m;

        /* synthetic */ Builder(a aVar) {
            this();
        }

        private void e() {
            if ((this.f13531a & 4) == 0) {
                this.f13540k = new ArrayList(this.f13540k);
                this.f13531a |= 4;
            }
        }

        private void ensureMethodsIsMutable() {
            if ((this.f13531a & 1) == 0) {
                this.f13533c = new ArrayList(this.f13533c);
                this.f13531a |= 1;
            }
        }

        private void f() {
            if ((this.f13531a & 2) == 0) {
                this.f13535f = new ArrayList(this.f13535f);
                this.f13531a |= 2;
            }
        }

        private f1 g() {
            if (this.f13541l == null) {
                this.f13541l = new f1(this.f13540k, (this.f13531a & 4) != 0, getParentForChildren(), isClean());
                this.f13540k = null;
            }
            return this.f13541l;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ApiProto.f13543a;
        }

        private f1 getMethodsFieldBuilder() {
            if (this.f13534e == null) {
                this.f13534e = new f1(this.f13533c, (this.f13531a & 1) != 0, getParentForChildren(), isClean());
                this.f13533c = null;
            }
            return this.f13534e;
        }

        private f1 i() {
            if (this.f13536g == null) {
                this.f13536g = new f1(this.f13535f, (this.f13531a & 2) != 0, getParentForChildren(), isClean());
                this.f13535f = null;
            }
            return this.f13536g;
        }

        private j1 j() {
            if (this.f13539j == null) {
                this.f13539j = new j1(getSourceContext(), getParentForChildren(), isClean());
                this.f13538i = null;
            }
            return this.f13539j;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getMethodsFieldBuilder();
                i();
                g();
            }
        }

        public Builder addAllMethods(Iterable<? extends Method> iterable) {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                ensureMethodsIsMutable();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f13533c);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addAllMixins(Iterable<? extends Mixin> iterable) {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                e();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f13540k);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addAllOptions(Iterable<? extends Option> iterable) {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                f();
                a.AbstractC0274a.addAll((Iterable) iterable, this.f13535f);
                onChanged();
            } else {
                f1Var.addAllMessages(iterable);
            }
            return this;
        }

        public Builder addMethods(Method method) {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                method.getClass();
                ensureMethodsIsMutable();
                this.f13533c.add(method);
                onChanged();
            } else {
                f1Var.addMessage(method);
            }
            return this;
        }

        public Method.Builder addMethodsBuilder() {
            return (Method.Builder) getMethodsFieldBuilder().addBuilder(Method.getDefaultInstance());
        }

        public Builder addMixins(Mixin mixin) {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                mixin.getClass();
                e();
                this.f13540k.add(mixin);
                onChanged();
            } else {
                f1Var.addMessage(mixin);
            }
            return this;
        }

        public Mixin.Builder addMixinsBuilder() {
            return (Mixin.Builder) g().addBuilder(Mixin.getDefaultInstance());
        }

        public Builder addOptions(Option option) {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                option.getClass();
                f();
                this.f13535f.add(option);
                onChanged();
            } else {
                f1Var.addMessage(option);
            }
            return this;
        }

        public Option.Builder addOptionsBuilder() {
            return (Option.Builder) i().addBuilder(Option.getDefaultInstance());
        }

        public Builder clearMethods() {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                this.f13533c = Collections.emptyList();
                this.f13531a &= -2;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearMixins() {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                this.f13540k = Collections.emptyList();
                this.f13531a &= -5;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearName() {
            this.f13532b = Api.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public Builder clearOptions() {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                this.f13535f = Collections.emptyList();
                this.f13531a &= -3;
                onChanged();
            } else {
                f1Var.clear();
            }
            return this;
        }

        public Builder clearSourceContext() {
            if (this.f13539j == null) {
                this.f13538i = null;
                onChanged();
            } else {
                this.f13538i = null;
                this.f13539j = null;
            }
            return this;
        }

        public Builder clearSyntax() {
            this.f13542m = 0;
            onChanged();
            return this;
        }

        public Builder clearVersion() {
            this.f13537h = Api.getDefaultInstance().getVersion();
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ApiProto.f13543a;
        }

        @Override // com.explorestack.protobuf.f
        public Method getMethods(int i10) {
            f1 f1Var = this.f13534e;
            return f1Var == null ? (Method) this.f13533c.get(i10) : (Method) f1Var.getMessage(i10);
        }

        public Method.Builder getMethodsBuilder(int i10) {
            return (Method.Builder) getMethodsFieldBuilder().getBuilder(i10);
        }

        public List<Method.Builder> getMethodsBuilderList() {
            return getMethodsFieldBuilder().getBuilderList();
        }

        @Override // com.explorestack.protobuf.f
        public int getMethodsCount() {
            f1 f1Var = this.f13534e;
            return f1Var == null ? this.f13533c.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.f
        public List<Method> getMethodsList() {
            f1 f1Var = this.f13534e;
            return f1Var == null ? Collections.unmodifiableList(this.f13533c) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.f
        public r0 getMethodsOrBuilder(int i10) {
            f1 f1Var = this.f13534e;
            return f1Var == null ? (r0) this.f13533c.get(i10) : (r0) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.f
        public List<? extends r0> getMethodsOrBuilderList() {
            f1 f1Var = this.f13534e;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f13533c);
        }

        @Override // com.explorestack.protobuf.f
        public Mixin getMixins(int i10) {
            f1 f1Var = this.f13541l;
            return f1Var == null ? (Mixin) this.f13540k.get(i10) : (Mixin) f1Var.getMessage(i10);
        }

        public Mixin.Builder getMixinsBuilder(int i10) {
            return (Mixin.Builder) g().getBuilder(i10);
        }

        public List<Mixin.Builder> getMixinsBuilderList() {
            return g().getBuilderList();
        }

        @Override // com.explorestack.protobuf.f
        public int getMixinsCount() {
            f1 f1Var = this.f13541l;
            return f1Var == null ? this.f13540k.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.f
        public List<Mixin> getMixinsList() {
            f1 f1Var = this.f13541l;
            return f1Var == null ? Collections.unmodifiableList(this.f13540k) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.f
        public s0 getMixinsOrBuilder(int i10) {
            f1 f1Var = this.f13541l;
            return f1Var == null ? (s0) this.f13540k.get(i10) : (s0) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.f
        public List<? extends s0> getMixinsOrBuilderList() {
            f1 f1Var = this.f13541l;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f13540k);
        }

        @Override // com.explorestack.protobuf.f
        public String getName() {
            Object obj = this.f13532b;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f13532b = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.f
        public ByteString getNameBytes() {
            Object obj = this.f13532b;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f13532b = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.f
        public Option getOptions(int i10) {
            f1 f1Var = this.f13536g;
            return f1Var == null ? (Option) this.f13535f.get(i10) : (Option) f1Var.getMessage(i10);
        }

        public Option.Builder getOptionsBuilder(int i10) {
            return (Option.Builder) i().getBuilder(i10);
        }

        public List<Option.Builder> getOptionsBuilderList() {
            return i().getBuilderList();
        }

        @Override // com.explorestack.protobuf.f
        public int getOptionsCount() {
            f1 f1Var = this.f13536g;
            return f1Var == null ? this.f13535f.size() : f1Var.getCount();
        }

        @Override // com.explorestack.protobuf.f
        public List<Option> getOptionsList() {
            f1 f1Var = this.f13536g;
            return f1Var == null ? Collections.unmodifiableList(this.f13535f) : f1Var.getMessageList();
        }

        @Override // com.explorestack.protobuf.f
        public z0 getOptionsOrBuilder(int i10) {
            f1 f1Var = this.f13536g;
            return f1Var == null ? (z0) this.f13535f.get(i10) : (z0) f1Var.getMessageOrBuilder(i10);
        }

        @Override // com.explorestack.protobuf.f
        public List<? extends z0> getOptionsOrBuilderList() {
            f1 f1Var = this.f13536g;
            return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f13535f);
        }

        @Override // com.explorestack.protobuf.f
        public SourceContext getSourceContext() {
            j1 j1Var = this.f13539j;
            if (j1Var != null) {
                return (SourceContext) j1Var.getMessage();
            }
            SourceContext sourceContext = this.f13538i;
            return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
        }

        public SourceContext.Builder getSourceContextBuilder() {
            onChanged();
            return (SourceContext.Builder) j().getBuilder();
        }

        @Override // com.explorestack.protobuf.f
        public l1 getSourceContextOrBuilder() {
            j1 j1Var = this.f13539j;
            if (j1Var != null) {
                return (l1) j1Var.getMessageOrBuilder();
            }
            SourceContext sourceContext = this.f13538i;
            return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
        }

        @Override // com.explorestack.protobuf.f
        public Syntax getSyntax() {
            Syntax syntaxValueOf = Syntax.valueOf(this.f13542m);
            return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
        }

        @Override // com.explorestack.protobuf.f
        public int getSyntaxValue() {
            return this.f13542m;
        }

        @Override // com.explorestack.protobuf.f
        public String getVersion() {
            Object obj = this.f13537h;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.f13537h = stringUtf8;
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.f
        public ByteString getVersionBytes() {
            Object obj = this.f13537h;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.f13537h = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.f
        public boolean hasSourceContext() {
            return (this.f13539j == null && this.f13538i == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return ApiProto.f13544b.ensureFieldAccessorsInitialized(Api.class, Builder.class);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeSourceContext(SourceContext sourceContext) {
            j1 j1Var = this.f13539j;
            if (j1Var == null) {
                SourceContext sourceContext2 = this.f13538i;
                if (sourceContext2 != null) {
                    this.f13538i = SourceContext.newBuilder(sourceContext2).mergeFrom(sourceContext).buildPartial();
                } else {
                    this.f13538i = sourceContext;
                }
                onChanged();
            } else {
                j1Var.mergeFrom(sourceContext);
            }
            return this;
        }

        public Builder removeMethods(int i10) {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                ensureMethodsIsMutable();
                this.f13533c.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder removeMixins(int i10) {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                e();
                this.f13540k.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder removeOptions(int i10) {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                f();
                this.f13535f.remove(i10);
                onChanged();
            } else {
                f1Var.remove(i10);
            }
            return this;
        }

        public Builder setMethods(int i10, Method method) {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                method.getClass();
                ensureMethodsIsMutable();
                this.f13533c.set(i10, method);
                onChanged();
            } else {
                f1Var.setMessage(i10, method);
            }
            return this;
        }

        public Builder setMixins(int i10, Mixin mixin) {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                mixin.getClass();
                e();
                this.f13540k.set(i10, mixin);
                onChanged();
            } else {
                f1Var.setMessage(i10, mixin);
            }
            return this;
        }

        public Builder setName(String str) {
            str.getClass();
            this.f13532b = str;
            onChanged();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f13532b = byteString;
            onChanged();
            return this;
        }

        public Builder setOptions(int i10, Option option) {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                option.getClass();
                f();
                this.f13535f.set(i10, option);
                onChanged();
            } else {
                f1Var.setMessage(i10, option);
            }
            return this;
        }

        public Builder setSourceContext(SourceContext sourceContext) {
            j1 j1Var = this.f13539j;
            if (j1Var == null) {
                sourceContext.getClass();
                this.f13538i = sourceContext;
                onChanged();
            } else {
                j1Var.setMessage(sourceContext);
            }
            return this;
        }

        public Builder setSyntax(Syntax syntax) {
            syntax.getClass();
            this.f13542m = syntax.getNumber();
            onChanged();
            return this;
        }

        public Builder setSyntaxValue(int i10) {
            this.f13542m = i10;
            onChanged();
            return this;
        }

        public Builder setVersion(String str) {
            str.getClass();
            this.f13537h = str;
            onChanged();
            return this;
        }

        public Builder setVersionBytes(ByteString byteString) {
            byteString.getClass();
            com.explorestack.protobuf.a.checkByteStringIsUtf8(byteString);
            this.f13537h = byteString;
            onChanged();
            return this;
        }

        /* synthetic */ Builder(GeneratedMessageV3.c cVar, a aVar) {
            this(cVar);
        }

        private Builder() {
            this.f13532b = "";
            this.f13533c = Collections.emptyList();
            this.f13535f = Collections.emptyList();
            this.f13537h = "";
            this.f13540k = Collections.emptyList();
            this.f13542m = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Api build() {
            Api apiBuildPartial = buildPartial();
            if (apiBuildPartial.isInitialized()) {
                return apiBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) apiBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Api buildPartial() {
            Api api = new Api(this, (a) null);
            api.name_ = this.f13532b;
            f1 f1Var = this.f13534e;
            if (f1Var != null) {
                api.methods_ = f1Var.build();
            } else {
                if ((this.f13531a & 1) != 0) {
                    this.f13533c = Collections.unmodifiableList(this.f13533c);
                    this.f13531a &= -2;
                }
                api.methods_ = this.f13533c;
            }
            f1 f1Var2 = this.f13536g;
            if (f1Var2 != null) {
                api.options_ = f1Var2.build();
            } else {
                if ((this.f13531a & 2) != 0) {
                    this.f13535f = Collections.unmodifiableList(this.f13535f);
                    this.f13531a &= -3;
                }
                api.options_ = this.f13535f;
            }
            api.version_ = this.f13537h;
            j1 j1Var = this.f13539j;
            if (j1Var == null) {
                api.sourceContext_ = this.f13538i;
            } else {
                api.sourceContext_ = (SourceContext) j1Var.build();
            }
            f1 f1Var3 = this.f13541l;
            if (f1Var3 != null) {
                api.mixins_ = f1Var3.build();
            } else {
                if ((this.f13531a & 4) != 0) {
                    this.f13540k = Collections.unmodifiableList(this.f13540k);
                    this.f13531a &= -5;
                }
                api.mixins_ = this.f13540k;
            }
            api.syntax_ = this.f13542m;
            onBuilt();
            return api;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public Api getDefaultInstanceForType() {
            return Api.getDefaultInstance();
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

        public Method.Builder addMethodsBuilder(int i10) {
            return (Method.Builder) getMethodsFieldBuilder().addBuilder(i10, Method.getDefaultInstance());
        }

        public Mixin.Builder addMixinsBuilder(int i10) {
            return (Mixin.Builder) g().addBuilder(i10, Mixin.getDefaultInstance());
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
            this.f13532b = "";
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                this.f13533c = Collections.emptyList();
                this.f13531a &= -2;
            } else {
                f1Var.clear();
            }
            f1 f1Var2 = this.f13536g;
            if (f1Var2 == null) {
                this.f13535f = Collections.emptyList();
                this.f13531a &= -3;
            } else {
                f1Var2.clear();
            }
            this.f13537h = "";
            if (this.f13539j == null) {
                this.f13538i = null;
            } else {
                this.f13538i = null;
                this.f13539j = null;
            }
            f1 f1Var3 = this.f13541l;
            if (f1Var3 == null) {
                this.f13540k = Collections.emptyList();
                this.f13531a &= -5;
            } else {
                f1Var3.clear();
            }
            this.f13542m = 0;
            return this;
        }

        public Builder setSourceContext(SourceContext.Builder builder) {
            j1 j1Var = this.f13539j;
            if (j1Var == null) {
                this.f13538i = builder.build();
                onChanged();
            } else {
                j1Var.setMessage(builder.build());
            }
            return this;
        }

        public Builder addMethods(int i10, Method method) {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                method.getClass();
                ensureMethodsIsMutable();
                this.f13533c.add(i10, method);
                onChanged();
            } else {
                f1Var.addMessage(i10, method);
            }
            return this;
        }

        public Builder addMixins(int i10, Mixin mixin) {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                mixin.getClass();
                e();
                this.f13540k.add(i10, mixin);
                onChanged();
            } else {
                f1Var.addMessage(i10, mixin);
            }
            return this;
        }

        public Builder addOptions(int i10, Option option) {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                option.getClass();
                f();
                this.f13535f.add(i10, option);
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
            if (message instanceof Api) {
                return mergeFrom((Api) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setMethods(int i10, Method.Builder builder) {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                ensureMethodsIsMutable();
                this.f13533c.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        public Builder setMixins(int i10, Mixin.Builder builder) {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                e();
                this.f13540k.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        public Builder setOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                f();
                this.f13535f.set(i10, builder.build());
                onChanged();
            } else {
                f1Var.setMessage(i10, builder.build());
            }
            return this;
        }

        public Builder mergeFrom(Api api) {
            if (api == Api.getDefaultInstance()) {
                return this;
            }
            if (!api.getName().isEmpty()) {
                this.f13532b = api.name_;
                onChanged();
            }
            if (this.f13534e == null) {
                if (!api.methods_.isEmpty()) {
                    if (this.f13533c.isEmpty()) {
                        this.f13533c = api.methods_;
                        this.f13531a &= -2;
                    } else {
                        ensureMethodsIsMutable();
                        this.f13533c.addAll(api.methods_);
                    }
                    onChanged();
                }
            } else if (!api.methods_.isEmpty()) {
                if (!this.f13534e.isEmpty()) {
                    this.f13534e.addAllMessages(api.methods_);
                } else {
                    this.f13534e.dispose();
                    this.f13534e = null;
                    this.f13533c = api.methods_;
                    this.f13531a &= -2;
                    this.f13534e = GeneratedMessageV3.alwaysUseFieldBuilders ? getMethodsFieldBuilder() : null;
                }
            }
            if (this.f13536g == null) {
                if (!api.options_.isEmpty()) {
                    if (this.f13535f.isEmpty()) {
                        this.f13535f = api.options_;
                        this.f13531a &= -3;
                    } else {
                        f();
                        this.f13535f.addAll(api.options_);
                    }
                    onChanged();
                }
            } else if (!api.options_.isEmpty()) {
                if (!this.f13536g.isEmpty()) {
                    this.f13536g.addAllMessages(api.options_);
                } else {
                    this.f13536g.dispose();
                    this.f13536g = null;
                    this.f13535f = api.options_;
                    this.f13531a &= -3;
                    this.f13536g = GeneratedMessageV3.alwaysUseFieldBuilders ? i() : null;
                }
            }
            if (!api.getVersion().isEmpty()) {
                this.f13537h = api.version_;
                onChanged();
            }
            if (api.hasSourceContext()) {
                mergeSourceContext(api.getSourceContext());
            }
            if (this.f13541l == null) {
                if (!api.mixins_.isEmpty()) {
                    if (this.f13540k.isEmpty()) {
                        this.f13540k = api.mixins_;
                        this.f13531a &= -5;
                    } else {
                        e();
                        this.f13540k.addAll(api.mixins_);
                    }
                    onChanged();
                }
            } else if (!api.mixins_.isEmpty()) {
                if (!this.f13541l.isEmpty()) {
                    this.f13541l.addAllMessages(api.mixins_);
                } else {
                    this.f13541l.dispose();
                    this.f13541l = null;
                    this.f13540k = api.mixins_;
                    this.f13531a &= -5;
                    this.f13541l = GeneratedMessageV3.alwaysUseFieldBuilders ? g() : null;
                }
            }
            if (api.syntax_ != 0) {
                setSyntaxValue(api.getSyntaxValue());
            }
            mergeUnknownFields(api.unknownFields);
            onChanged();
            return this;
        }

        private Builder(GeneratedMessageV3.c cVar) {
            super(cVar);
            this.f13532b = "";
            this.f13533c = Collections.emptyList();
            this.f13535f = Collections.emptyList();
            this.f13537h = "";
            this.f13540k = Collections.emptyList();
            this.f13542m = 0;
            maybeForceBuilderInitialization();
        }

        public Builder addMethods(Method.Builder builder) {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                ensureMethodsIsMutable();
                this.f13533c.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addMixins(Mixin.Builder builder) {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                e();
                this.f13540k.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addOptions(Option.Builder builder) {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                f();
                this.f13535f.add(builder.build());
                onChanged();
            } else {
                f1Var.addMessage(builder.build());
            }
            return this;
        }

        public Builder addMethods(int i10, Method.Builder builder) {
            f1 f1Var = this.f13534e;
            if (f1Var == null) {
                ensureMethodsIsMutable();
                this.f13533c.add(i10, builder.build());
                onChanged();
            } else {
                f1Var.addMessage(i10, builder.build());
            }
            return this;
        }

        public Builder addMixins(int i10, Mixin.Builder builder) {
            f1 f1Var = this.f13541l;
            if (f1Var == null) {
                e();
                this.f13540k.add(i10, builder.build());
                onChanged();
            } else {
                f1Var.addMessage(i10, builder.build());
            }
            return this;
        }

        public Builder addOptions(int i10, Option.Builder builder) {
            f1 f1Var = this.f13536g;
            if (f1Var == null) {
                f();
                this.f13535f.add(i10, builder.build());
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
        public com.explorestack.protobuf.Api.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.Api.access$1000()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                com.explorestack.protobuf.Api r3 = (com.explorestack.protobuf.Api) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                com.explorestack.protobuf.Api r4 = (com.explorestack.protobuf.Api) r4     // Catch: java.lang.Throwable -> L11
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
            throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.Api.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.Api$Builder");
        }
    }

    static class a extends b {
        a() {
        }

        @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
        public Api parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new Api(codedInputStream, extensionRegistryLite, null);
        }
    }

    /* synthetic */ Api(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, a aVar) {
        this(codedInputStream, extensionRegistryLite);
    }

    public static Api getDefaultInstance() {
        return f13529a;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ApiProto.f13543a;
    }

    public static Builder newBuilder() {
        return f13529a.toBuilder();
    }

    public static Api parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Api) GeneratedMessageV3.parseDelimitedWithIOException(f13530b, inputStream);
    }

    public static Api parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Api) f13530b.parseFrom(byteBuffer);
    }

    public static a1 parser() {
        return f13530b;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Api)) {
            return super.equals(obj);
        }
        Api api = (Api) obj;
        if (getName().equals(api.getName()) && getMethodsList().equals(api.getMethodsList()) && getOptionsList().equals(api.getOptionsList()) && getVersion().equals(api.getVersion()) && hasSourceContext() == api.hasSourceContext()) {
            return (!hasSourceContext() || getSourceContext().equals(api.getSourceContext())) && getMixinsList().equals(api.getMixinsList()) && this.syntax_ == api.syntax_ && this.unknownFields.equals(api.unknownFields);
        }
        return false;
    }

    @Override // com.explorestack.protobuf.f
    public Method getMethods(int i10) {
        return this.methods_.get(i10);
    }

    @Override // com.explorestack.protobuf.f
    public int getMethodsCount() {
        return this.methods_.size();
    }

    @Override // com.explorestack.protobuf.f
    public List<Method> getMethodsList() {
        return this.methods_;
    }

    @Override // com.explorestack.protobuf.f
    public r0 getMethodsOrBuilder(int i10) {
        return this.methods_.get(i10);
    }

    @Override // com.explorestack.protobuf.f
    public List<? extends r0> getMethodsOrBuilderList() {
        return this.methods_;
    }

    @Override // com.explorestack.protobuf.f
    public Mixin getMixins(int i10) {
        return this.mixins_.get(i10);
    }

    @Override // com.explorestack.protobuf.f
    public int getMixinsCount() {
        return this.mixins_.size();
    }

    @Override // com.explorestack.protobuf.f
    public List<Mixin> getMixinsList() {
        return this.mixins_;
    }

    @Override // com.explorestack.protobuf.f
    public s0 getMixinsOrBuilder(int i10) {
        return this.mixins_.get(i10);
    }

    @Override // com.explorestack.protobuf.f
    public List<? extends s0> getMixinsOrBuilderList() {
        return this.mixins_;
    }

    @Override // com.explorestack.protobuf.f
    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.f
    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.name_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.f
    public Option getOptions(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.f
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // com.explorestack.protobuf.f
    public List<Option> getOptionsList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.f
    public z0 getOptionsOrBuilder(int i10) {
        return this.options_.get(i10);
    }

    @Override // com.explorestack.protobuf.f
    public List<? extends z0> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        return f13530b;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        for (int i11 = 0; i11 < this.methods_.size(); i11++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, this.methods_.get(i11));
        }
        for (int i12 = 0; i12 < this.options_.size(); i12++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(3, this.options_.get(i12));
        }
        if (!getVersionBytes().isEmpty()) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.version_);
        }
        if (this.sourceContext_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(5, getSourceContext());
        }
        for (int i13 = 0; i13 < this.mixins_.size(); i13++) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(6, this.mixins_.get(i13));
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(7, this.syntax_);
        }
        int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.f
    public SourceContext getSourceContext() {
        SourceContext sourceContext = this.sourceContext_;
        return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
    }

    @Override // com.explorestack.protobuf.f
    public l1 getSourceContextOrBuilder() {
        return getSourceContext();
    }

    @Override // com.explorestack.protobuf.f
    public Syntax getSyntax() {
        Syntax syntaxValueOf = Syntax.valueOf(this.syntax_);
        return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
    }

    @Override // com.explorestack.protobuf.f
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.explorestack.protobuf.f
    public String getVersion() {
        Object obj = this.version_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.version_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.explorestack.protobuf.f
    public ByteString getVersionBytes() {
        Object obj = this.version_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.version_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.f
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
        if (getMethodsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getMethodsList().hashCode();
        }
        if (getOptionsCount() > 0) {
            iHashCode = (((iHashCode * 37) + 3) * 53) + getOptionsList().hashCode();
        }
        int iHashCode2 = (((iHashCode * 37) + 4) * 53) + getVersion().hashCode();
        if (hasSourceContext()) {
            iHashCode2 = (((iHashCode2 * 37) + 5) * 53) + getSourceContext().hashCode();
        }
        if (getMixinsCount() > 0) {
            iHashCode2 = (((iHashCode2 * 37) + 6) * 53) + getMixinsList().hashCode();
        }
        int iHashCode3 = (((((iHashCode2 * 37) + 7) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
        return ApiProto.f13544b.ensureFieldAccessorsInitialized(Api.class, Builder.class);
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
        return new Api();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.explorestack.protobuf.GeneratedMessageV3
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
        return new Builder(cVar, null);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
        }
        for (int i10 = 0; i10 < this.methods_.size(); i10++) {
            codedOutputStream.writeMessage(2, this.methods_.get(i10));
        }
        for (int i11 = 0; i11 < this.options_.size(); i11++) {
            codedOutputStream.writeMessage(3, this.options_.get(i11));
        }
        if (!getVersionBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.version_);
        }
        if (this.sourceContext_ != null) {
            codedOutputStream.writeMessage(5, getSourceContext());
        }
        for (int i12 = 0; i12 < this.mixins_.size(); i12++) {
            codedOutputStream.writeMessage(6, this.mixins_.get(i12));
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            codedOutputStream.writeEnum(7, this.syntax_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }

    /* synthetic */ Api(GeneratedMessageV3.b bVar, a aVar) {
        this(bVar);
    }

    public static Builder newBuilder(Api api) {
        return f13529a.toBuilder().mergeFrom(api);
    }

    public static Api parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Api) f13530b.parseFrom(byteBuffer, extensionRegistryLite);
    }

    private Api(GeneratedMessageV3.b bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Api parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Api) GeneratedMessageV3.parseDelimitedWithIOException(f13530b, inputStream, extensionRegistryLite);
    }

    public static Api parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Api) f13530b.parseFrom(byteString);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public Api getDefaultInstanceForType() {
        return f13529a;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == f13529a ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static Api parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Api) f13530b.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private Api() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.methods_ = Collections.emptyList();
        this.options_ = Collections.emptyList();
        this.version_ = "";
        this.mixins_ = Collections.emptyList();
        this.syntax_ = 0;
    }

    public static Api parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Api) f13530b.parseFrom(bArr);
    }

    public static Api parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Api) f13530b.parseFrom(bArr, extensionRegistryLite);
    }

    public static Api parseFrom(InputStream inputStream) throws IOException {
        return (Api) GeneratedMessageV3.parseWithIOException(f13530b, inputStream);
    }

    public static Api parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Api) GeneratedMessageV3.parseWithIOException(f13530b, inputStream, extensionRegistryLite);
    }

    public static Api parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Api) GeneratedMessageV3.parseWithIOException(f13530b, codedInputStream);
    }

    private Api(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                this.methods_ = new ArrayList();
                                i10 |= 1;
                            }
                            this.methods_.add((Method) codedInputStream.readMessage(Method.parser(), extensionRegistryLite));
                        } else if (tag == 26) {
                            if ((i10 & 2) == 0) {
                                this.options_ = new ArrayList();
                                i10 |= 2;
                            }
                            this.options_.add((Option) codedInputStream.readMessage(Option.parser(), extensionRegistryLite));
                        } else if (tag == 34) {
                            this.version_ = codedInputStream.readStringRequireUtf8();
                        } else if (tag == 42) {
                            SourceContext sourceContext = this.sourceContext_;
                            SourceContext.Builder builder = sourceContext != null ? sourceContext.toBuilder() : null;
                            SourceContext sourceContext2 = (SourceContext) codedInputStream.readMessage(SourceContext.parser(), extensionRegistryLite);
                            this.sourceContext_ = sourceContext2;
                            if (builder != null) {
                                builder.mergeFrom(sourceContext2);
                                this.sourceContext_ = builder.buildPartial();
                            }
                        } else if (tag == 50) {
                            if ((i10 & 4) == 0) {
                                this.mixins_ = new ArrayList();
                                i10 |= 4;
                            }
                            this.mixins_.add((Mixin) codedInputStream.readMessage(Mixin.parser(), extensionRegistryLite));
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
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((i10 & 1) != 0) {
                    this.methods_ = Collections.unmodifiableList(this.methods_);
                }
                if ((i10 & 2) != 0) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                if ((i10 & 4) != 0) {
                    this.mixins_ = Collections.unmodifiableList(this.mixins_);
                }
                this.unknownFields = bVarNewBuilder.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i10 & 1) != 0) {
            this.methods_ = Collections.unmodifiableList(this.methods_);
        }
        if ((i10 & 2) != 0) {
            this.options_ = Collections.unmodifiableList(this.options_);
        }
        if ((i10 & 4) != 0) {
            this.mixins_ = Collections.unmodifiableList(this.mixins_);
        }
        this.unknownFields = bVarNewBuilder.build();
        makeExtensionsImmutable();
    }

    public static Api parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Api) GeneratedMessageV3.parseWithIOException(f13530b, codedInputStream, extensionRegistryLite);
    }
}
