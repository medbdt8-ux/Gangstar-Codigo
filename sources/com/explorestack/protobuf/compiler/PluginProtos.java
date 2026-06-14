package com.explorestack.protobuf.compiler;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.CodedInputStream;
import com.explorestack.protobuf.CodedOutputStream;
import com.explorestack.protobuf.DescriptorProtos;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.ExtensionRegistry;
import com.explorestack.protobuf.ExtensionRegistryLite;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.UnknownFieldSet;
import com.explorestack.protobuf.a;
import com.explorestack.protobuf.a1;
import com.explorestack.protobuf.c0;
import com.explorestack.protobuf.c1;
import com.explorestack.protobuf.d0;
import com.explorestack.protobuf.d1;
import com.explorestack.protobuf.f1;
import com.explorestack.protobuf.j1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PluginProtos {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Descriptors.Descriptor f14648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final GeneratedMessageV3.f f14649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Descriptors.Descriptor f14650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final GeneratedMessageV3.f f14651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Descriptors.Descriptor f14652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final GeneratedMessageV3.f f14653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Descriptors.Descriptor f14654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final GeneratedMessageV3.f f14655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Descriptors.FileDescriptor f14656i = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n%google/protobuf/compiler/plugin.proto\u0012\u0018google.protobuf.compiler\u001a google/protobuf/descriptor.proto\"F\n\u0007Version\u0012\r\n\u0005major\u0018\u0001 \u0001(\u0005\u0012\r\n\u0005minor\u0018\u0002 \u0001(\u0005\u0012\r\n\u0005patch\u0018\u0003 \u0001(\u0005\u0012\u000e\n\u0006suffix\u0018\u0004 \u0001(\t\"º\u0001\n\u0014CodeGeneratorRequest\u0012\u0018\n\u0010file_to_generate\u0018\u0001 \u0003(\t\u0012\u0011\n\tparameter\u0018\u0002 \u0001(\t\u00128\n\nproto_file\u0018\u000f \u0003(\u000b2$.google.protobuf.FileDescriptorProto\u0012;\n\u0010compiler_version\u0018\u0003 \u0001(\u000b2!.google.protobuf.compiler.Version\"Á\u0002\n\u0015CodeGeneratorResponse\u0012\r\n\u0005error\u0018\u0001 \u0001(\t\u0012\u001a\n\u0012supported_features\u0018\u0002 \u0001(\u0004\u0012B\n\u0004file\u0018\u000f \u0003(\u000b24.google.protobuf.compiler.CodeGeneratorResponse.File\u001a\u007f\n\u0004File\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0017\n\u000finsertion_point\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007content\u0018\u000f \u0001(\t\u0012?\n\u0013generated_code_info\u0018\u0010 \u0001(\u000b2\".google.protobuf.GeneratedCodeInfo\"8\n\u0007Feature\u0012\u0010\n\fFEATURE_NONE\u0010\u0000\u0012\u001b\n\u0017FEATURE_PROTO3_OPTIONAL\u0010\u0001BW\n\u001ccom.google.protobuf.compilerB\fPluginProtosZ)google.golang.org/protobuf/types/pluginpb"}, new Descriptors.FileDescriptor[]{DescriptorProtos.getDescriptor()});

    public static final class CodeGeneratorRequest extends GeneratedMessageV3 implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final CodeGeneratorRequest f14657a = new CodeGeneratorRequest();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a1 f14658b = new a();
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private Version compilerVersion_;
        private d0 fileToGenerate_;
        private byte memoizedIsInitialized;
        private volatile Object parameter_;
        private List<DescriptorProtos.FileDescriptorProto> protoFile_;

        public static final class Builder extends GeneratedMessageV3.b implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f14659a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private d0 f14660b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Object f14661c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private List f14662e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private f1 f14663f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Version f14664g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private j1 f14665h;

            private void e() {
                if ((this.f14659a & 1) == 0) {
                    this.f14660b = new c0(this.f14660b);
                    this.f14659a |= 1;
                }
            }

            private void f() {
                if ((this.f14659a & 4) == 0) {
                    this.f14662e = new ArrayList(this.f14662e);
                    this.f14659a |= 4;
                }
            }

            private j1 g() {
                if (this.f14665h == null) {
                    this.f14665h = new j1(getCompilerVersion(), getParentForChildren(), isClean());
                    this.f14664g = null;
                }
                return this.f14665h;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return PluginProtos.f14650c;
            }

            private f1 i() {
                if (this.f14663f == null) {
                    this.f14663f = new f1(this.f14662e, (this.f14659a & 4) != 0, getParentForChildren(), isClean());
                    this.f14662e = null;
                }
                return this.f14663f;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    i();
                    g();
                }
            }

            public Builder addAllFileToGenerate(Iterable<String> iterable) {
                e();
                a.AbstractC0274a.addAll((Iterable) iterable, (List) this.f14660b);
                onChanged();
                return this;
            }

            public Builder addAllProtoFile(Iterable<? extends DescriptorProtos.FileDescriptorProto> iterable) {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    f();
                    a.AbstractC0274a.addAll((Iterable) iterable, this.f14662e);
                    onChanged();
                } else {
                    f1Var.addAllMessages(iterable);
                }
                return this;
            }

            public Builder addFileToGenerate(String str) {
                str.getClass();
                e();
                this.f14660b.add(str);
                onChanged();
                return this;
            }

            public Builder addFileToGenerateBytes(ByteString byteString) {
                byteString.getClass();
                e();
                this.f14660b.add(byteString);
                onChanged();
                return this;
            }

            public Builder addProtoFile(DescriptorProtos.FileDescriptorProto fileDescriptorProto) {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    fileDescriptorProto.getClass();
                    f();
                    this.f14662e.add(fileDescriptorProto);
                    onChanged();
                } else {
                    f1Var.addMessage(fileDescriptorProto);
                }
                return this;
            }

            public DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder() {
                return (DescriptorProtos.FileDescriptorProto.Builder) i().addBuilder(DescriptorProtos.FileDescriptorProto.getDefaultInstance());
            }

            public Builder clearCompilerVersion() {
                j1 j1Var = this.f14665h;
                if (j1Var == null) {
                    this.f14664g = null;
                    onChanged();
                } else {
                    j1Var.clear();
                }
                this.f14659a &= -9;
                return this;
            }

            public Builder clearFileToGenerate() {
                this.f14660b = c0.f14644e;
                this.f14659a &= -2;
                onChanged();
                return this;
            }

            public Builder clearParameter() {
                this.f14659a &= -3;
                this.f14661c = CodeGeneratorRequest.getDefaultInstance().getParameter();
                onChanged();
                return this;
            }

            public Builder clearProtoFile() {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    this.f14662e = Collections.emptyList();
                    this.f14659a &= -5;
                    onChanged();
                } else {
                    f1Var.clear();
                }
                return this;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public Version getCompilerVersion() {
                j1 j1Var = this.f14665h;
                if (j1Var != null) {
                    return (Version) j1Var.getMessage();
                }
                Version version = this.f14664g;
                return version == null ? Version.getDefaultInstance() : version;
            }

            public Version.Builder getCompilerVersionBuilder() {
                this.f14659a |= 8;
                onChanged();
                return (Version.Builder) g().getBuilder();
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public d getCompilerVersionOrBuilder() {
                j1 j1Var = this.f14665h;
                if (j1Var != null) {
                    return (d) j1Var.getMessageOrBuilder();
                }
                Version version = this.f14664g;
                return version == null ? Version.getDefaultInstance() : version;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return PluginProtos.f14650c;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public String getFileToGenerate(int i10) {
                return (String) this.f14660b.get(i10);
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public ByteString getFileToGenerateBytes(int i10) {
                return this.f14660b.getByteString(i10);
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public int getFileToGenerateCount() {
                return this.f14660b.size();
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public String getParameter() {
                Object obj = this.f14661c;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.f14661c = stringUtf8;
                }
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public ByteString getParameterBytes() {
                Object obj = this.f14661c;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.f14661c = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public DescriptorProtos.FileDescriptorProto getProtoFile(int i10) {
                f1 f1Var = this.f14663f;
                return f1Var == null ? (DescriptorProtos.FileDescriptorProto) this.f14662e.get(i10) : (DescriptorProtos.FileDescriptorProto) f1Var.getMessage(i10);
            }

            public DescriptorProtos.FileDescriptorProto.Builder getProtoFileBuilder(int i10) {
                return (DescriptorProtos.FileDescriptorProto.Builder) i().getBuilder(i10);
            }

            public List<DescriptorProtos.FileDescriptorProto.Builder> getProtoFileBuilderList() {
                return i().getBuilderList();
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public int getProtoFileCount() {
                f1 f1Var = this.f14663f;
                return f1Var == null ? this.f14662e.size() : f1Var.getCount();
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public List<DescriptorProtos.FileDescriptorProto> getProtoFileList() {
                f1 f1Var = this.f14663f;
                return f1Var == null ? Collections.unmodifiableList(this.f14662e) : f1Var.getMessageList();
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public DescriptorProtos.j getProtoFileOrBuilder(int i10) {
                f1 f1Var = this.f14663f;
                return f1Var == null ? (DescriptorProtos.j) this.f14662e.get(i10) : (DescriptorProtos.j) f1Var.getMessageOrBuilder(i10);
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public List<? extends DescriptorProtos.j> getProtoFileOrBuilderList() {
                f1 f1Var = this.f14663f;
                return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f14662e);
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public boolean hasCompilerVersion() {
                return (this.f14659a & 8) != 0;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public boolean hasParameter() {
                return (this.f14659a & 2) != 0;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return PluginProtos.f14651d.ensureFieldAccessorsInitialized(CodeGeneratorRequest.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                for (int i10 = 0; i10 < getProtoFileCount(); i10++) {
                    if (!getProtoFile(i10).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            public Builder mergeCompilerVersion(Version version) {
                Version version2;
                j1 j1Var = this.f14665h;
                if (j1Var == null) {
                    if ((this.f14659a & 8) == 0 || (version2 = this.f14664g) == null || version2 == Version.getDefaultInstance()) {
                        this.f14664g = version;
                    } else {
                        this.f14664g = Version.newBuilder(this.f14664g).mergeFrom(version).buildPartial();
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(version);
                }
                this.f14659a |= 8;
                return this;
            }

            public Builder removeProtoFile(int i10) {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    f();
                    this.f14662e.remove(i10);
                    onChanged();
                } else {
                    f1Var.remove(i10);
                }
                return this;
            }

            public Builder setCompilerVersion(Version version) {
                j1 j1Var = this.f14665h;
                if (j1Var == null) {
                    version.getClass();
                    this.f14664g = version;
                    onChanged();
                } else {
                    j1Var.setMessage(version);
                }
                this.f14659a |= 8;
                return this;
            }

            public Builder setFileToGenerate(int i10, String str) {
                str.getClass();
                e();
                this.f14660b.set(i10, str);
                onChanged();
                return this;
            }

            public Builder setParameter(String str) {
                str.getClass();
                this.f14659a |= 2;
                this.f14661c = str;
                onChanged();
                return this;
            }

            public Builder setParameterBytes(ByteString byteString) {
                byteString.getClass();
                this.f14659a |= 2;
                this.f14661c = byteString;
                onChanged();
                return this;
            }

            public Builder setProtoFile(int i10, DescriptorProtos.FileDescriptorProto fileDescriptorProto) {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    fileDescriptorProto.getClass();
                    f();
                    this.f14662e.set(i10, fileDescriptorProto);
                    onChanged();
                } else {
                    f1Var.setMessage(i10, fileDescriptorProto);
                }
                return this;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.b
            public d1 getFileToGenerateList() {
                return this.f14660b.getUnmodifiableView();
            }

            private Builder() {
                this.f14660b = c0.f14644e;
                this.f14661c = "";
                this.f14662e = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public CodeGeneratorRequest build() {
                CodeGeneratorRequest codeGeneratorRequestBuildPartial = buildPartial();
                if (codeGeneratorRequestBuildPartial.isInitialized()) {
                    return codeGeneratorRequestBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) codeGeneratorRequestBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public CodeGeneratorRequest buildPartial() {
                CodeGeneratorRequest codeGeneratorRequest = new CodeGeneratorRequest(this);
                int i10 = this.f14659a;
                if ((i10 & 1) != 0) {
                    this.f14660b = this.f14660b.getUnmodifiableView();
                    this.f14659a &= -2;
                }
                codeGeneratorRequest.fileToGenerate_ = this.f14660b;
                int i11 = (i10 & 2) != 0 ? 1 : 0;
                codeGeneratorRequest.parameter_ = this.f14661c;
                f1 f1Var = this.f14663f;
                if (f1Var != null) {
                    codeGeneratorRequest.protoFile_ = f1Var.build();
                } else {
                    if ((this.f14659a & 4) != 0) {
                        this.f14662e = Collections.unmodifiableList(this.f14662e);
                        this.f14659a &= -5;
                    }
                    codeGeneratorRequest.protoFile_ = this.f14662e;
                }
                if ((i10 & 8) != 0) {
                    j1 j1Var = this.f14665h;
                    if (j1Var == null) {
                        codeGeneratorRequest.compilerVersion_ = this.f14664g;
                    } else {
                        codeGeneratorRequest.compilerVersion_ = (Version) j1Var.build();
                    }
                    i11 |= 2;
                }
                codeGeneratorRequest.bitField0_ = i11;
                onBuilt();
                return codeGeneratorRequest;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public CodeGeneratorRequest getDefaultInstanceForType() {
                return CodeGeneratorRequest.getDefaultInstance();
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

            public DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder(int i10) {
                return (DescriptorProtos.FileDescriptorProto.Builder) i().addBuilder(i10, DescriptorProtos.FileDescriptorProto.getDefaultInstance());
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
                this.f14660b = c0.f14644e;
                int i10 = this.f14659a;
                this.f14661c = "";
                this.f14659a = i10 & (-4);
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    this.f14662e = Collections.emptyList();
                    this.f14659a &= -5;
                } else {
                    f1Var.clear();
                }
                j1 j1Var = this.f14665h;
                if (j1Var == null) {
                    this.f14664g = null;
                } else {
                    j1Var.clear();
                }
                this.f14659a &= -9;
                return this;
            }

            public Builder addProtoFile(int i10, DescriptorProtos.FileDescriptorProto fileDescriptorProto) {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    fileDescriptorProto.getClass();
                    f();
                    this.f14662e.add(i10, fileDescriptorProto);
                    onChanged();
                } else {
                    f1Var.addMessage(i10, fileDescriptorProto);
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
                if (message instanceof CodeGeneratorRequest) {
                    return mergeFrom((CodeGeneratorRequest) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder setCompilerVersion(Version.Builder builder) {
                j1 j1Var = this.f14665h;
                if (j1Var == null) {
                    this.f14664g = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
                }
                this.f14659a |= 8;
                return this;
            }

            public Builder setProtoFile(int i10, DescriptorProtos.FileDescriptorProto.Builder builder) {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    f();
                    this.f14662e.set(i10, builder.build());
                    onChanged();
                } else {
                    f1Var.setMessage(i10, builder.build());
                }
                return this;
            }

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f14660b = c0.f14644e;
                this.f14661c = "";
                this.f14662e = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            public Builder mergeFrom(CodeGeneratorRequest codeGeneratorRequest) {
                if (codeGeneratorRequest == CodeGeneratorRequest.getDefaultInstance()) {
                    return this;
                }
                if (!codeGeneratorRequest.fileToGenerate_.isEmpty()) {
                    if (this.f14660b.isEmpty()) {
                        this.f14660b = codeGeneratorRequest.fileToGenerate_;
                        this.f14659a &= -2;
                    } else {
                        e();
                        this.f14660b.addAll(codeGeneratorRequest.fileToGenerate_);
                    }
                    onChanged();
                }
                if (codeGeneratorRequest.hasParameter()) {
                    this.f14659a |= 2;
                    this.f14661c = codeGeneratorRequest.parameter_;
                    onChanged();
                }
                if (this.f14663f == null) {
                    if (!codeGeneratorRequest.protoFile_.isEmpty()) {
                        if (this.f14662e.isEmpty()) {
                            this.f14662e = codeGeneratorRequest.protoFile_;
                            this.f14659a &= -5;
                        } else {
                            f();
                            this.f14662e.addAll(codeGeneratorRequest.protoFile_);
                        }
                        onChanged();
                    }
                } else if (!codeGeneratorRequest.protoFile_.isEmpty()) {
                    if (!this.f14663f.isEmpty()) {
                        this.f14663f.addAllMessages(codeGeneratorRequest.protoFile_);
                    } else {
                        this.f14663f.dispose();
                        this.f14663f = null;
                        this.f14662e = codeGeneratorRequest.protoFile_;
                        this.f14659a &= -5;
                        this.f14663f = GeneratedMessageV3.alwaysUseFieldBuilders ? i() : null;
                    }
                }
                if (codeGeneratorRequest.hasCompilerVersion()) {
                    mergeCompilerVersion(codeGeneratorRequest.getCompilerVersion());
                }
                mergeUnknownFields(((GeneratedMessageV3) codeGeneratorRequest).unknownFields);
                onChanged();
                return this;
            }

            public Builder addProtoFile(DescriptorProtos.FileDescriptorProto.Builder builder) {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    f();
                    this.f14662e.add(builder.build());
                    onChanged();
                } else {
                    f1Var.addMessage(builder.build());
                }
                return this;
            }

            public Builder addProtoFile(int i10, DescriptorProtos.FileDescriptorProto.Builder builder) {
                f1 f1Var = this.f14663f;
                if (f1Var == null) {
                    f();
                    this.f14662e.add(i10, builder.build());
                    onChanged();
                } else {
                    f1Var.addMessage(i10, builder.build());
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorRequest.f14658b     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorRequest r3 = (com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorRequest) r3     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mergeFrom(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.explorestack.protobuf.MessageLite r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorRequest r4 = (com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorRequest) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.mergeFrom(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorRequest$Builder");
            }
        }

        static class a extends com.explorestack.protobuf.b {
            a() {
            }

            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public CodeGeneratorRequest parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new CodeGeneratorRequest(codedInputStream, extensionRegistryLite);
            }
        }

        public static CodeGeneratorRequest getDefaultInstance() {
            return f14657a;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return PluginProtos.f14650c;
        }

        public static Builder newBuilder() {
            return f14657a.toBuilder();
        }

        public static CodeGeneratorRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseDelimitedWithIOException(f14658b, inputStream);
        }

        public static CodeGeneratorRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CodeGeneratorRequest) f14658b.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return f14658b;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CodeGeneratorRequest)) {
                return super.equals(obj);
            }
            CodeGeneratorRequest codeGeneratorRequest = (CodeGeneratorRequest) obj;
            if (!getFileToGenerateList().equals(codeGeneratorRequest.getFileToGenerateList()) || hasParameter() != codeGeneratorRequest.hasParameter()) {
                return false;
            }
            if ((!hasParameter() || getParameter().equals(codeGeneratorRequest.getParameter())) && getProtoFileList().equals(codeGeneratorRequest.getProtoFileList()) && hasCompilerVersion() == codeGeneratorRequest.hasCompilerVersion()) {
                return (!hasCompilerVersion() || getCompilerVersion().equals(codeGeneratorRequest.getCompilerVersion())) && this.unknownFields.equals(codeGeneratorRequest.unknownFields);
            }
            return false;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public Version getCompilerVersion() {
            Version version = this.compilerVersion_;
            return version == null ? Version.getDefaultInstance() : version;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public d getCompilerVersionOrBuilder() {
            Version version = this.compilerVersion_;
            return version == null ? Version.getDefaultInstance() : version;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public String getFileToGenerate(int i10) {
            return (String) this.fileToGenerate_.get(i10);
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public ByteString getFileToGenerateBytes(int i10) {
            return this.fileToGenerate_.getByteString(i10);
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public int getFileToGenerateCount() {
            return this.fileToGenerate_.size();
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public String getParameter() {
            Object obj = this.parameter_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.parameter_ = stringUtf8;
            }
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public ByteString getParameterBytes() {
            Object obj = this.parameter_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.parameter_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return f14658b;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public DescriptorProtos.FileDescriptorProto getProtoFile(int i10) {
            return this.protoFile_.get(i10);
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public int getProtoFileCount() {
            return this.protoFile_.size();
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public List<DescriptorProtos.FileDescriptorProto> getProtoFileList() {
            return this.protoFile_;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public DescriptorProtos.j getProtoFileOrBuilder(int i10) {
            return this.protoFile_.get(i10);
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public List<? extends DescriptorProtos.j> getProtoFileOrBuilderList() {
            return this.protoFile_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSizeNoTag = 0;
            for (int i11 = 0; i11 < this.fileToGenerate_.size(); i11++) {
                iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.fileToGenerate_.getRaw(i11));
            }
            int size = iComputeStringSizeNoTag + getFileToGenerateList().size();
            if ((this.bitField0_ & 1) != 0) {
                size += GeneratedMessageV3.computeStringSize(2, this.parameter_);
            }
            if ((this.bitField0_ & 2) != 0) {
                size += CodedOutputStream.computeMessageSize(3, getCompilerVersion());
            }
            for (int i12 = 0; i12 < this.protoFile_.size(); i12++) {
                size += CodedOutputStream.computeMessageSize(15, this.protoFile_.get(i12));
            }
            int serializedSize = size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public boolean hasCompilerVersion() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public boolean hasParameter() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getFileToGenerateCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getFileToGenerateList().hashCode();
            }
            if (hasParameter()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getParameter().hashCode();
            }
            if (getProtoFileCount() > 0) {
                iHashCode = (((iHashCode * 37) + 15) * 53) + getProtoFileList().hashCode();
            }
            if (hasCompilerVersion()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getCompilerVersion().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return PluginProtos.f14651d.ensureFieldAccessorsInitialized(CodeGeneratorRequest.class, Builder.class);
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
            for (int i10 = 0; i10 < getProtoFileCount(); i10++) {
                if (!getProtoFile(i10).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.g gVar) {
            return new CodeGeneratorRequest();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            for (int i10 = 0; i10 < this.fileToGenerate_.size(); i10++) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.fileToGenerate_.getRaw(i10));
            }
            if ((this.bitField0_ & 1) != 0) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.parameter_);
            }
            if ((this.bitField0_ & 2) != 0) {
                codedOutputStream.writeMessage(3, getCompilerVersion());
            }
            for (int i11 = 0; i11 < this.protoFile_.size(); i11++) {
                codedOutputStream.writeMessage(15, this.protoFile_.get(i11));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static Builder newBuilder(CodeGeneratorRequest codeGeneratorRequest) {
            return f14657a.toBuilder().mergeFrom(codeGeneratorRequest);
        }

        public static CodeGeneratorRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CodeGeneratorRequest) f14658b.parseFrom(byteBuffer, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.b
        public d1 getFileToGenerateList() {
            return this.fileToGenerate_;
        }

        private CodeGeneratorRequest(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static CodeGeneratorRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseDelimitedWithIOException(f14658b, inputStream, extensionRegistryLite);
        }

        public static CodeGeneratorRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CodeGeneratorRequest) f14658b.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public CodeGeneratorRequest getDefaultInstanceForType() {
            return f14657a;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == f14657a ? new Builder() : new Builder().mergeFrom(this);
        }

        public static CodeGeneratorRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CodeGeneratorRequest) f14658b.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private CodeGeneratorRequest() {
            this.memoizedIsInitialized = (byte) -1;
            this.fileToGenerate_ = c0.f14644e;
            this.parameter_ = "";
            this.protoFile_ = Collections.emptyList();
        }

        public static CodeGeneratorRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CodeGeneratorRequest) f14658b.parseFrom(bArr);
        }

        public static CodeGeneratorRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CodeGeneratorRequest) f14658b.parseFrom(bArr, extensionRegistryLite);
        }

        public static CodeGeneratorRequest parseFrom(InputStream inputStream) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(f14658b, inputStream);
        }

        public static CodeGeneratorRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(f14658b, inputStream, extensionRegistryLite);
        }

        private CodeGeneratorRequest(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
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
                                ByteString bytes = codedInputStream.readBytes();
                                if ((i10 & 1) == 0) {
                                    this.fileToGenerate_ = new c0();
                                    i10 |= 1;
                                }
                                this.fileToGenerate_.add(bytes);
                            } else if (tag == 18) {
                                ByteString bytes2 = codedInputStream.readBytes();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.parameter_ = bytes2;
                            } else if (tag == 26) {
                                Version.Builder builder = (this.bitField0_ & 2) != 0 ? this.compilerVersion_.toBuilder() : null;
                                Version version = (Version) codedInputStream.readMessage(Version.f14682b, extensionRegistryLite);
                                this.compilerVersion_ = version;
                                if (builder != null) {
                                    builder.mergeFrom(version);
                                    this.compilerVersion_ = builder.buildPartial();
                                }
                                this.bitField0_ |= 2;
                            } else if (tag != 122) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                if ((i10 & 4) == 0) {
                                    this.protoFile_ = new ArrayList();
                                    i10 |= 4;
                                }
                                this.protoFile_.add((DescriptorProtos.FileDescriptorProto) codedInputStream.readMessage(DescriptorProtos.FileDescriptorProto.f13817b, extensionRegistryLite));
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
                        this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
                    }
                    if ((i10 & 4) != 0) {
                        this.protoFile_ = Collections.unmodifiableList(this.protoFile_);
                    }
                    this.unknownFields = bVarNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if ((i10 & 1) != 0) {
                this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
            }
            if ((i10 & 4) != 0) {
                this.protoFile_ = Collections.unmodifiableList(this.protoFile_);
            }
            this.unknownFields = bVarNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static CodeGeneratorRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(f14658b, codedInputStream);
        }

        public static CodeGeneratorRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(f14658b, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class CodeGeneratorResponse extends GeneratedMessageV3 implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final CodeGeneratorResponse f14666a = new CodeGeneratorResponse();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a1 f14667b = new a();
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object error_;
        private List<File> file_;
        private byte memoizedIsInitialized;
        private long supportedFeatures_;

        public enum Feature implements c1 {
            FEATURE_NONE(0),
            FEATURE_PROTO3_OPTIONAL(1);

            public static final int FEATURE_NONE_VALUE = 0;
            public static final int FEATURE_PROTO3_OPTIONAL_VALUE = 1;
            private final int value;
            private static final Internal.d internalValueMap = new a();
            private static final Feature[] VALUES = values();

            static class a implements Internal.d {
                a() {
                }

                @Override // com.explorestack.protobuf.Internal.d
                public Feature findValueByNumber(int i10) {
                    return Feature.forNumber(i10);
                }
            }

            Feature(int i10) {
                this.value = i10;
            }

            public static Feature forNumber(int i10) {
                if (i10 == 0) {
                    return FEATURE_NONE;
                }
                if (i10 != 1) {
                    return null;
                }
                return FEATURE_PROTO3_OPTIONAL;
            }

            public static final Descriptors.EnumDescriptor getDescriptor() {
                return CodeGeneratorResponse.getDescriptor().getEnumTypes().get(0);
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
                return this.value;
            }

            @Override // com.explorestack.protobuf.c1
            public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                return getDescriptor().getValues().get(ordinal());
            }

            @Deprecated
            public static Feature valueOf(int i10) {
                return forNumber(i10);
            }

            public static Feature valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() == getDescriptor()) {
                    return VALUES[enumValueDescriptor.getIndex()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public static final class File extends GeneratedMessageV3 implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final File f14673a = new File();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a1 f14674b = new a();
            private static final long serialVersionUID = 0;
            private int bitField0_;
            private volatile Object content_;
            private DescriptorProtos.GeneratedCodeInfo generatedCodeInfo_;
            private volatile Object insertionPoint_;
            private byte memoizedIsInitialized;
            private volatile Object name_;

            static class a extends com.explorestack.protobuf.b {
                a() {
                }

                @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
                public File parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new File(codedInputStream, extensionRegistryLite);
                }
            }

            public static File getDefaultInstance() {
                return f14673a;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return PluginProtos.f14654g;
            }

            public static Builder newBuilder() {
                return f14673a.toBuilder();
            }

            public static File parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (File) GeneratedMessageV3.parseDelimitedWithIOException(f14674b, inputStream);
            }

            public static File parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (File) f14674b.parseFrom(byteBuffer);
            }

            public static a1 parser() {
                return f14674b;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof File)) {
                    return super.equals(obj);
                }
                File file = (File) obj;
                if (hasName() != file.hasName()) {
                    return false;
                }
                if ((hasName() && !getName().equals(file.getName())) || hasInsertionPoint() != file.hasInsertionPoint()) {
                    return false;
                }
                if ((hasInsertionPoint() && !getInsertionPoint().equals(file.getInsertionPoint())) || hasContent() != file.hasContent()) {
                    return false;
                }
                if ((!hasContent() || getContent().equals(file.getContent())) && hasGeneratedCodeInfo() == file.hasGeneratedCodeInfo()) {
                    return (!hasGeneratedCodeInfo() || getGeneratedCodeInfo().equals(file.getGeneratedCodeInfo())) && this.unknownFields.equals(file.unknownFields);
                }
                return false;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public String getContent() {
                Object obj = this.content_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.content_ = stringUtf8;
                }
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public ByteString getContentBytes() {
                Object obj = this.content_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.content_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo() {
                DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = this.generatedCodeInfo_;
                return generatedCodeInfo == null ? DescriptorProtos.GeneratedCodeInfo.getDefaultInstance() : generatedCodeInfo;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public DescriptorProtos.m getGeneratedCodeInfoOrBuilder() {
                DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = this.generatedCodeInfo_;
                return generatedCodeInfo == null ? DescriptorProtos.GeneratedCodeInfo.getDefaultInstance() : generatedCodeInfo;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public String getInsertionPoint() {
                Object obj = this.insertionPoint_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.insertionPoint_ = stringUtf8;
                }
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public ByteString getInsertionPointBytes() {
                Object obj = this.insertionPoint_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.insertionPoint_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.name_ = stringUtf8;
                }
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public ByteString getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public a1 getParserForType() {
                return f14674b;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
            public int getSerializedSize() {
                int i10 = this.memoizedSize;
                if (i10 != -1) {
                    return i10;
                }
                int iComputeStringSize = (this.bitField0_ & 1) != 0 ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
                if ((this.bitField0_ & 2) != 0) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.insertionPoint_);
                }
                if ((this.bitField0_ & 4) != 0) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(15, this.content_);
                }
                if ((this.bitField0_ & 8) != 0) {
                    iComputeStringSize += CodedOutputStream.computeMessageSize(16, getGeneratedCodeInfo());
                }
                int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public boolean hasContent() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public boolean hasGeneratedCodeInfo() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public boolean hasInsertionPoint() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
            public boolean hasName() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
            public int hashCode() {
                int i10 = this.memoizedHashCode;
                if (i10 != 0) {
                    return i10;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasName()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
                }
                if (hasInsertionPoint()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getInsertionPoint().hashCode();
                }
                if (hasContent()) {
                    iHashCode = (((iHashCode * 37) + 15) * 53) + getContent().hashCode();
                }
                if (hasGeneratedCodeInfo()) {
                    iHashCode = (((iHashCode * 37) + 16) * 53) + getGeneratedCodeInfo().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return PluginProtos.f14655h.ensureFieldAccessorsInitialized(File.class, Builder.class);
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
                return new File();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.explorestack.protobuf.GeneratedMessageV3
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
                return new Builder(cVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if ((this.bitField0_ & 1) != 0) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
                }
                if ((this.bitField0_ & 2) != 0) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.insertionPoint_);
                }
                if ((this.bitField0_ & 4) != 0) {
                    GeneratedMessageV3.writeString(codedOutputStream, 15, this.content_);
                }
                if ((this.bitField0_ & 8) != 0) {
                    codedOutputStream.writeMessage(16, getGeneratedCodeInfo());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }

            public static final class Builder extends GeneratedMessageV3.b implements b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private int f14675a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private Object f14676b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private Object f14677c;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private Object f14678e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private DescriptorProtos.GeneratedCodeInfo f14679f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private j1 f14680g;

                private j1 e() {
                    if (this.f14680g == null) {
                        this.f14680g = new j1(getGeneratedCodeInfo(), getParentForChildren(), isClean());
                        this.f14679f = null;
                    }
                    return this.f14680g;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return PluginProtos.f14654g;
                }

                private void maybeForceBuilderInitialization() {
                    if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                        e();
                    }
                }

                public Builder clearContent() {
                    this.f14675a &= -5;
                    this.f14678e = File.getDefaultInstance().getContent();
                    onChanged();
                    return this;
                }

                public Builder clearGeneratedCodeInfo() {
                    j1 j1Var = this.f14680g;
                    if (j1Var == null) {
                        this.f14679f = null;
                        onChanged();
                    } else {
                        j1Var.clear();
                    }
                    this.f14675a &= -9;
                    return this;
                }

                public Builder clearInsertionPoint() {
                    this.f14675a &= -3;
                    this.f14677c = File.getDefaultInstance().getInsertionPoint();
                    onChanged();
                    return this;
                }

                public Builder clearName() {
                    this.f14675a &= -2;
                    this.f14676b = File.getDefaultInstance().getName();
                    onChanged();
                    return this;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public String getContent() {
                    Object obj = this.f14678e;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    ByteString byteString = (ByteString) obj;
                    String stringUtf8 = byteString.toStringUtf8();
                    if (byteString.isValidUtf8()) {
                        this.f14678e = stringUtf8;
                    }
                    return stringUtf8;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public ByteString getContentBytes() {
                    Object obj = this.f14678e;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.f14678e = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return PluginProtos.f14654g;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo() {
                    j1 j1Var = this.f14680g;
                    if (j1Var != null) {
                        return (DescriptorProtos.GeneratedCodeInfo) j1Var.getMessage();
                    }
                    DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = this.f14679f;
                    return generatedCodeInfo == null ? DescriptorProtos.GeneratedCodeInfo.getDefaultInstance() : generatedCodeInfo;
                }

                public DescriptorProtos.GeneratedCodeInfo.Builder getGeneratedCodeInfoBuilder() {
                    this.f14675a |= 8;
                    onChanged();
                    return (DescriptorProtos.GeneratedCodeInfo.Builder) e().getBuilder();
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public DescriptorProtos.m getGeneratedCodeInfoOrBuilder() {
                    j1 j1Var = this.f14680g;
                    if (j1Var != null) {
                        return (DescriptorProtos.m) j1Var.getMessageOrBuilder();
                    }
                    DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = this.f14679f;
                    return generatedCodeInfo == null ? DescriptorProtos.GeneratedCodeInfo.getDefaultInstance() : generatedCodeInfo;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public String getInsertionPoint() {
                    Object obj = this.f14677c;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    ByteString byteString = (ByteString) obj;
                    String stringUtf8 = byteString.toStringUtf8();
                    if (byteString.isValidUtf8()) {
                        this.f14677c = stringUtf8;
                    }
                    return stringUtf8;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public ByteString getInsertionPointBytes() {
                    Object obj = this.f14677c;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.f14677c = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public String getName() {
                    Object obj = this.f14676b;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    ByteString byteString = (ByteString) obj;
                    String stringUtf8 = byteString.toStringUtf8();
                    if (byteString.isValidUtf8()) {
                        this.f14676b = stringUtf8;
                    }
                    return stringUtf8;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public ByteString getNameBytes() {
                    Object obj = this.f14676b;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.f14676b = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public boolean hasContent() {
                    return (this.f14675a & 4) != 0;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public boolean hasGeneratedCodeInfo() {
                    return (this.f14675a & 8) != 0;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public boolean hasInsertionPoint() {
                    return (this.f14675a & 2) != 0;
                }

                @Override // com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.b
                public boolean hasName() {
                    return (this.f14675a & 1) != 0;
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.b
                protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                    return PluginProtos.f14655h.ensureFieldAccessorsInitialized(File.class, Builder.class);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeGeneratedCodeInfo(DescriptorProtos.GeneratedCodeInfo generatedCodeInfo) {
                    DescriptorProtos.GeneratedCodeInfo generatedCodeInfo2;
                    j1 j1Var = this.f14680g;
                    if (j1Var == null) {
                        if ((this.f14675a & 8) == 0 || (generatedCodeInfo2 = this.f14679f) == null || generatedCodeInfo2 == DescriptorProtos.GeneratedCodeInfo.getDefaultInstance()) {
                            this.f14679f = generatedCodeInfo;
                        } else {
                            this.f14679f = DescriptorProtos.GeneratedCodeInfo.newBuilder(this.f14679f).mergeFrom(generatedCodeInfo).buildPartial();
                        }
                        onChanged();
                    } else {
                        j1Var.mergeFrom(generatedCodeInfo);
                    }
                    this.f14675a |= 8;
                    return this;
                }

                public Builder setContent(String str) {
                    str.getClass();
                    this.f14675a |= 4;
                    this.f14678e = str;
                    onChanged();
                    return this;
                }

                public Builder setContentBytes(ByteString byteString) {
                    byteString.getClass();
                    this.f14675a |= 4;
                    this.f14678e = byteString;
                    onChanged();
                    return this;
                }

                public Builder setGeneratedCodeInfo(DescriptorProtos.GeneratedCodeInfo generatedCodeInfo) {
                    j1 j1Var = this.f14680g;
                    if (j1Var == null) {
                        generatedCodeInfo.getClass();
                        this.f14679f = generatedCodeInfo;
                        onChanged();
                    } else {
                        j1Var.setMessage(generatedCodeInfo);
                    }
                    this.f14675a |= 8;
                    return this;
                }

                public Builder setInsertionPoint(String str) {
                    str.getClass();
                    this.f14675a |= 2;
                    this.f14677c = str;
                    onChanged();
                    return this;
                }

                public Builder setInsertionPointBytes(ByteString byteString) {
                    byteString.getClass();
                    this.f14675a |= 2;
                    this.f14677c = byteString;
                    onChanged();
                    return this;
                }

                public Builder setName(String str) {
                    str.getClass();
                    this.f14675a |= 1;
                    this.f14676b = str;
                    onChanged();
                    return this;
                }

                public Builder setNameBytes(ByteString byteString) {
                    byteString.getClass();
                    this.f14675a |= 1;
                    this.f14676b = byteString;
                    onChanged();
                    return this;
                }

                private Builder() {
                    this.f14676b = "";
                    this.f14677c = "";
                    this.f14678e = "";
                    maybeForceBuilderInitialization();
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public File build() {
                    File fileBuildPartial = buildPartial();
                    if (fileBuildPartial.isInitialized()) {
                        return fileBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) fileBuildPartial);
                }

                @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                public File buildPartial() {
                    File file = new File(this);
                    int i10 = this.f14675a;
                    int i11 = (i10 & 1) != 0 ? 1 : 0;
                    file.name_ = this.f14676b;
                    if ((i10 & 2) != 0) {
                        i11 |= 2;
                    }
                    file.insertionPoint_ = this.f14677c;
                    if ((i10 & 4) != 0) {
                        i11 |= 4;
                    }
                    file.content_ = this.f14678e;
                    if ((i10 & 8) != 0) {
                        j1 j1Var = this.f14680g;
                        if (j1Var == null) {
                            file.generatedCodeInfo_ = this.f14679f;
                        } else {
                            file.generatedCodeInfo_ = (DescriptorProtos.GeneratedCodeInfo) j1Var.build();
                        }
                        i11 |= 8;
                    }
                    file.bitField0_ = i11;
                    onBuilt();
                    return file;
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
                public File getDefaultInstanceForType() {
                    return File.getDefaultInstance();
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
                    this.f14676b = "";
                    int i10 = this.f14675a;
                    this.f14677c = "";
                    this.f14678e = "";
                    this.f14675a = i10 & (-8);
                    j1 j1Var = this.f14680g;
                    if (j1Var == null) {
                        this.f14679f = null;
                    } else {
                        j1Var.clear();
                    }
                    this.f14675a &= -9;
                    return this;
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
                /* JADX INFO: renamed from: clone */
                public Builder mo4615clone() {
                    return (Builder) super.mo4615clone();
                }

                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof File) {
                        return mergeFrom((File) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder setGeneratedCodeInfo(DescriptorProtos.GeneratedCodeInfo.Builder builder) {
                    j1 j1Var = this.f14680g;
                    if (j1Var == null) {
                        this.f14679f = builder.build();
                        onChanged();
                    } else {
                        j1Var.setMessage(builder.build());
                    }
                    this.f14675a |= 8;
                    return this;
                }

                private Builder(GeneratedMessageV3.c cVar) {
                    super(cVar);
                    this.f14676b = "";
                    this.f14677c = "";
                    this.f14678e = "";
                    maybeForceBuilderInitialization();
                }

                public Builder mergeFrom(File file) {
                    if (file == File.getDefaultInstance()) {
                        return this;
                    }
                    if (file.hasName()) {
                        this.f14675a |= 1;
                        this.f14676b = file.name_;
                        onChanged();
                    }
                    if (file.hasInsertionPoint()) {
                        this.f14675a |= 2;
                        this.f14677c = file.insertionPoint_;
                        onChanged();
                    }
                    if (file.hasContent()) {
                        this.f14675a |= 4;
                        this.f14678e = file.content_;
                        onChanged();
                    }
                    if (file.hasGeneratedCodeInfo()) {
                        mergeGeneratedCodeInfo(file.getGeneratedCodeInfo());
                    }
                    mergeUnknownFields(((GeneratedMessageV3) file).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
                @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.f14674b     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                        com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorResponse$File r3 = (com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) r3     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                        if (r3 == 0) goto Le
                        r2.mergeFrom(r3)
                    Le:
                        return r2
                    Lf:
                        r3 = move-exception
                        goto L1f
                    L11:
                        r3 = move-exception
                        com.explorestack.protobuf.MessageLite r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                        com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorResponse$File r4 = (com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) r4     // Catch: java.lang.Throwable -> Lf
                        java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                        throw r3     // Catch: java.lang.Throwable -> L1d
                    L1d:
                        r3 = move-exception
                        r0 = r4
                    L1f:
                        if (r0 == 0) goto L24
                        r2.mergeFrom(r0)
                    L24:
                        throw r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorResponse$File$Builder");
                }
            }

            public static Builder newBuilder(File file) {
                return f14673a.toBuilder().mergeFrom(file);
            }

            public static File parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (File) f14674b.parseFrom(byteBuffer, extensionRegistryLite);
            }

            private File(GeneratedMessageV3.b bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static File parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (File) GeneratedMessageV3.parseDelimitedWithIOException(f14674b, inputStream, extensionRegistryLite);
            }

            public static File parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (File) f14674b.parseFrom(byteString);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public File getDefaultInstanceForType() {
                return f14673a;
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder toBuilder() {
                return this == f14673a ? new Builder() : new Builder().mergeFrom(this);
            }

            public static File parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (File) f14674b.parseFrom(byteString, extensionRegistryLite);
            }

            @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            private File() {
                this.memoizedIsInitialized = (byte) -1;
                this.name_ = "";
                this.insertionPoint_ = "";
                this.content_ = "";
            }

            public static File parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (File) f14674b.parseFrom(bArr);
            }

            public static File parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (File) f14674b.parseFrom(bArr, extensionRegistryLite);
            }

            public static File parseFrom(InputStream inputStream) throws IOException {
                return (File) GeneratedMessageV3.parseWithIOException(f14674b, inputStream);
            }

            public static File parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (File) GeneratedMessageV3.parseWithIOException(f14674b, inputStream, extensionRegistryLite);
            }

            private File(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    ByteString bytes = codedInputStream.readBytes();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.name_ = bytes;
                                } else if (tag == 18) {
                                    ByteString bytes2 = codedInputStream.readBytes();
                                    this.bitField0_ |= 2;
                                    this.insertionPoint_ = bytes2;
                                } else if (tag == 122) {
                                    ByteString bytes3 = codedInputStream.readBytes();
                                    this.bitField0_ |= 4;
                                    this.content_ = bytes3;
                                } else if (tag != 130) {
                                    if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                } else {
                                    DescriptorProtos.GeneratedCodeInfo.Builder builder = (this.bitField0_ & 8) != 0 ? this.generatedCodeInfo_.toBuilder() : null;
                                    DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = (DescriptorProtos.GeneratedCodeInfo) codedInputStream.readMessage(DescriptorProtos.GeneratedCodeInfo.f13868b, extensionRegistryLite);
                                    this.generatedCodeInfo_ = generatedCodeInfo;
                                    if (builder != null) {
                                        builder.mergeFrom(generatedCodeInfo);
                                        this.generatedCodeInfo_ = builder.buildPartial();
                                    }
                                    this.bitField0_ |= 8;
                                }
                            }
                            z10 = true;
                        } catch (InvalidProtocolBufferException e10) {
                            throw e10.setUnfinishedMessage(this);
                        } catch (IOException e11) {
                            throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th) {
                        this.unknownFields = bVarNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = bVarNewBuilder.build();
                makeExtensionsImmutable();
            }

            public static File parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (File) GeneratedMessageV3.parseWithIOException(f14674b, codedInputStream);
            }

            public static File parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (File) GeneratedMessageV3.parseWithIOException(f14674b, codedInputStream, extensionRegistryLite);
            }
        }

        static class a extends com.explorestack.protobuf.b {
            a() {
            }

            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public CodeGeneratorResponse parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new CodeGeneratorResponse(codedInputStream, extensionRegistryLite);
            }
        }

        public interface b extends MessageOrBuilder {
            String getContent();

            ByteString getContentBytes();

            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo();

            DescriptorProtos.m getGeneratedCodeInfoOrBuilder();

            String getInsertionPoint();

            ByteString getInsertionPointBytes();

            String getName();

            ByteString getNameBytes();

            boolean hasContent();

            boolean hasGeneratedCodeInfo();

            boolean hasInsertionPoint();

            boolean hasName();

            @Override // com.explorestack.protobuf.MessageOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static CodeGeneratorResponse getDefaultInstance() {
            return f14666a;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return PluginProtos.f14652e;
        }

        public static Builder newBuilder() {
            return f14666a.toBuilder();
        }

        public static CodeGeneratorResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseDelimitedWithIOException(f14667b, inputStream);
        }

        public static CodeGeneratorResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CodeGeneratorResponse) f14667b.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return f14667b;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CodeGeneratorResponse)) {
                return super.equals(obj);
            }
            CodeGeneratorResponse codeGeneratorResponse = (CodeGeneratorResponse) obj;
            if (hasError() != codeGeneratorResponse.hasError()) {
                return false;
            }
            if ((!hasError() || getError().equals(codeGeneratorResponse.getError())) && hasSupportedFeatures() == codeGeneratorResponse.hasSupportedFeatures()) {
                return (!hasSupportedFeatures() || getSupportedFeatures() == codeGeneratorResponse.getSupportedFeatures()) && getFileList().equals(codeGeneratorResponse.getFileList()) && this.unknownFields.equals(codeGeneratorResponse.unknownFields);
            }
            return false;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public String getError() {
            Object obj = this.error_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.error_ = stringUtf8;
            }
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public ByteString getErrorBytes() {
            Object obj = this.error_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.error_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public File getFile(int i10) {
            return this.file_.get(i10);
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public int getFileCount() {
            return this.file_.size();
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public List<File> getFileList() {
            return this.file_;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public b getFileOrBuilder(int i10) {
            return this.file_.get(i10);
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public List<? extends b> getFileOrBuilderList() {
            return this.file_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return f14667b;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? GeneratedMessageV3.computeStringSize(1, this.error_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt64Size(2, this.supportedFeatures_);
            }
            for (int i11 = 0; i11 < this.file_.size(); i11++) {
                iComputeStringSize += CodedOutputStream.computeMessageSize(15, this.file_.get(i11));
            }
            int serializedSize = iComputeStringSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public long getSupportedFeatures() {
            return this.supportedFeatures_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public boolean hasError() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.c
        public boolean hasSupportedFeatures() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasError()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getError().hashCode();
            }
            if (hasSupportedFeatures()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + Internal.hashLong(getSupportedFeatures());
            }
            if (getFileCount() > 0) {
                iHashCode = (((iHashCode * 37) + 15) * 53) + getFileList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return PluginProtos.f14653f.ensureFieldAccessorsInitialized(CodeGeneratorResponse.class, Builder.class);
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
            return new CodeGeneratorResponse();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.error_);
            }
            if ((this.bitField0_ & 2) != 0) {
                codedOutputStream.writeUInt64(2, this.supportedFeatures_);
            }
            for (int i10 = 0; i10 < this.file_.size(); i10++) {
                codedOutputStream.writeMessage(15, this.file_.get(i10));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f14668a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Object f14669b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f14670c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private List f14671e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private f1 f14672f;

            private void e() {
                if ((this.f14668a & 4) == 0) {
                    this.f14671e = new ArrayList(this.f14671e);
                    this.f14668a |= 4;
                }
            }

            private f1 f() {
                if (this.f14672f == null) {
                    this.f14672f = new f1(this.f14671e, (this.f14668a & 4) != 0, getParentForChildren(), isClean());
                    this.f14671e = null;
                }
                return this.f14672f;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return PluginProtos.f14652e;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    f();
                }
            }

            public Builder addAllFile(Iterable<? extends File> iterable) {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    e();
                    a.AbstractC0274a.addAll((Iterable) iterable, this.f14671e);
                    onChanged();
                } else {
                    f1Var.addAllMessages(iterable);
                }
                return this;
            }

            public Builder addFile(File file) {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    file.getClass();
                    e();
                    this.f14671e.add(file);
                    onChanged();
                } else {
                    f1Var.addMessage(file);
                }
                return this;
            }

            public File.Builder addFileBuilder() {
                return (File.Builder) f().addBuilder(File.getDefaultInstance());
            }

            public Builder clearError() {
                this.f14668a &= -2;
                this.f14669b = CodeGeneratorResponse.getDefaultInstance().getError();
                onChanged();
                return this;
            }

            public Builder clearFile() {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    this.f14671e = Collections.emptyList();
                    this.f14668a &= -5;
                    onChanged();
                } else {
                    f1Var.clear();
                }
                return this;
            }

            public Builder clearSupportedFeatures() {
                this.f14668a &= -3;
                this.f14670c = 0L;
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return PluginProtos.f14652e;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public String getError() {
                Object obj = this.f14669b;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.f14669b = stringUtf8;
                }
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public ByteString getErrorBytes() {
                Object obj = this.f14669b;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.f14669b = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public File getFile(int i10) {
                f1 f1Var = this.f14672f;
                return f1Var == null ? (File) this.f14671e.get(i10) : (File) f1Var.getMessage(i10);
            }

            public File.Builder getFileBuilder(int i10) {
                return (File.Builder) f().getBuilder(i10);
            }

            public List<File.Builder> getFileBuilderList() {
                return f().getBuilderList();
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public int getFileCount() {
                f1 f1Var = this.f14672f;
                return f1Var == null ? this.f14671e.size() : f1Var.getCount();
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public List<File> getFileList() {
                f1 f1Var = this.f14672f;
                return f1Var == null ? Collections.unmodifiableList(this.f14671e) : f1Var.getMessageList();
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public b getFileOrBuilder(int i10) {
                f1 f1Var = this.f14672f;
                return f1Var == null ? (b) this.f14671e.get(i10) : (b) f1Var.getMessageOrBuilder(i10);
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public List<? extends b> getFileOrBuilderList() {
                f1 f1Var = this.f14672f;
                return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.f14671e);
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public long getSupportedFeatures() {
                return this.f14670c;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public boolean hasError() {
                return (this.f14668a & 1) != 0;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.c
            public boolean hasSupportedFeatures() {
                return (this.f14668a & 2) != 0;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return PluginProtos.f14653f.ensureFieldAccessorsInitialized(CodeGeneratorResponse.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder removeFile(int i10) {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    e();
                    this.f14671e.remove(i10);
                    onChanged();
                } else {
                    f1Var.remove(i10);
                }
                return this;
            }

            public Builder setError(String str) {
                str.getClass();
                this.f14668a |= 1;
                this.f14669b = str;
                onChanged();
                return this;
            }

            public Builder setErrorBytes(ByteString byteString) {
                byteString.getClass();
                this.f14668a |= 1;
                this.f14669b = byteString;
                onChanged();
                return this;
            }

            public Builder setFile(int i10, File file) {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    file.getClass();
                    e();
                    this.f14671e.set(i10, file);
                    onChanged();
                } else {
                    f1Var.setMessage(i10, file);
                }
                return this;
            }

            public Builder setSupportedFeatures(long j10) {
                this.f14668a |= 2;
                this.f14670c = j10;
                onChanged();
                return this;
            }

            private Builder() {
                this.f14669b = "";
                this.f14671e = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public CodeGeneratorResponse build() {
                CodeGeneratorResponse codeGeneratorResponseBuildPartial = buildPartial();
                if (codeGeneratorResponseBuildPartial.isInitialized()) {
                    return codeGeneratorResponseBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) codeGeneratorResponseBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public CodeGeneratorResponse buildPartial() {
                CodeGeneratorResponse codeGeneratorResponse = new CodeGeneratorResponse(this);
                int i10 = this.f14668a;
                int i11 = (i10 & 1) != 0 ? 1 : 0;
                codeGeneratorResponse.error_ = this.f14669b;
                if ((i10 & 2) != 0) {
                    codeGeneratorResponse.supportedFeatures_ = this.f14670c;
                    i11 |= 2;
                }
                f1 f1Var = this.f14672f;
                if (f1Var != null) {
                    codeGeneratorResponse.file_ = f1Var.build();
                } else {
                    if ((this.f14668a & 4) != 0) {
                        this.f14671e = Collections.unmodifiableList(this.f14671e);
                        this.f14668a &= -5;
                    }
                    codeGeneratorResponse.file_ = this.f14671e;
                }
                codeGeneratorResponse.bitField0_ = i11;
                onBuilt();
                return codeGeneratorResponse;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public CodeGeneratorResponse getDefaultInstanceForType() {
                return CodeGeneratorResponse.getDefaultInstance();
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

            public File.Builder addFileBuilder(int i10) {
                return (File.Builder) f().addBuilder(i10, File.getDefaultInstance());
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
                this.f14669b = "";
                int i10 = this.f14668a;
                this.f14670c = 0L;
                this.f14668a = i10 & (-4);
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    this.f14671e = Collections.emptyList();
                    this.f14668a &= -5;
                } else {
                    f1Var.clear();
                }
                return this;
            }

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f14669b = "";
                this.f14671e = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            public Builder addFile(int i10, File file) {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    file.getClass();
                    e();
                    this.f14671e.add(i10, file);
                    onChanged();
                } else {
                    f1Var.addMessage(i10, file);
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
                if (message instanceof CodeGeneratorResponse) {
                    return mergeFrom((CodeGeneratorResponse) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder setFile(int i10, File.Builder builder) {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    e();
                    this.f14671e.set(i10, builder.build());
                    onChanged();
                } else {
                    f1Var.setMessage(i10, builder.build());
                }
                return this;
            }

            public Builder mergeFrom(CodeGeneratorResponse codeGeneratorResponse) {
                if (codeGeneratorResponse == CodeGeneratorResponse.getDefaultInstance()) {
                    return this;
                }
                if (codeGeneratorResponse.hasError()) {
                    this.f14668a |= 1;
                    this.f14669b = codeGeneratorResponse.error_;
                    onChanged();
                }
                if (codeGeneratorResponse.hasSupportedFeatures()) {
                    setSupportedFeatures(codeGeneratorResponse.getSupportedFeatures());
                }
                if (this.f14672f == null) {
                    if (!codeGeneratorResponse.file_.isEmpty()) {
                        if (this.f14671e.isEmpty()) {
                            this.f14671e = codeGeneratorResponse.file_;
                            this.f14668a &= -5;
                        } else {
                            e();
                            this.f14671e.addAll(codeGeneratorResponse.file_);
                        }
                        onChanged();
                    }
                } else if (!codeGeneratorResponse.file_.isEmpty()) {
                    if (!this.f14672f.isEmpty()) {
                        this.f14672f.addAllMessages(codeGeneratorResponse.file_);
                    } else {
                        this.f14672f.dispose();
                        this.f14672f = null;
                        this.f14671e = codeGeneratorResponse.file_;
                        this.f14668a &= -5;
                        this.f14672f = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) codeGeneratorResponse).unknownFields);
                onChanged();
                return this;
            }

            public Builder addFile(File.Builder builder) {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    e();
                    this.f14671e.add(builder.build());
                    onChanged();
                } else {
                    f1Var.addMessage(builder.build());
                }
                return this;
            }

            public Builder addFile(int i10, File.Builder builder) {
                f1 f1Var = this.f14672f;
                if (f1Var == null) {
                    e();
                    this.f14671e.add(i10, builder.build());
                    onChanged();
                } else {
                    f1Var.addMessage(i10, builder.build());
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.f14667b     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorResponse r3 = (com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse) r3     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mergeFrom(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.explorestack.protobuf.MessageLite r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorResponse r4 = (com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.mergeFrom(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorResponse$Builder");
            }
        }

        public static Builder newBuilder(CodeGeneratorResponse codeGeneratorResponse) {
            return f14666a.toBuilder().mergeFrom(codeGeneratorResponse);
        }

        public static CodeGeneratorResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CodeGeneratorResponse) f14667b.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private CodeGeneratorResponse(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static CodeGeneratorResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseDelimitedWithIOException(f14667b, inputStream, extensionRegistryLite);
        }

        public static CodeGeneratorResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CodeGeneratorResponse) f14667b.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public CodeGeneratorResponse getDefaultInstanceForType() {
            return f14666a;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == f14666a ? new Builder() : new Builder().mergeFrom(this);
        }

        public static CodeGeneratorResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CodeGeneratorResponse) f14667b.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private CodeGeneratorResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.error_ = "";
            this.file_ = Collections.emptyList();
        }

        public static CodeGeneratorResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CodeGeneratorResponse) f14667b.parseFrom(bArr);
        }

        public static CodeGeneratorResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CodeGeneratorResponse) f14667b.parseFrom(bArr, extensionRegistryLite);
        }

        public static CodeGeneratorResponse parseFrom(InputStream inputStream) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(f14667b, inputStream);
        }

        private CodeGeneratorResponse(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
            boolean z10 = false;
            char c10 = 0;
            while (!z10) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                ByteString bytes = codedInputStream.readBytes();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.error_ = bytes;
                            } else if (tag == 16) {
                                this.bitField0_ |= 2;
                                this.supportedFeatures_ = codedInputStream.readUInt64();
                            } else if (tag != 122) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                if ((c10 & 4) == 0) {
                                    this.file_ = new ArrayList();
                                    c10 = 4;
                                }
                                this.file_.add((File) codedInputStream.readMessage(File.f14674b, extensionRegistryLite));
                            }
                        }
                        z10 = true;
                    } catch (InvalidProtocolBufferException e10) {
                        throw e10.setUnfinishedMessage(this);
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if ((c10 & 4) != 0) {
                        this.file_ = Collections.unmodifiableList(this.file_);
                    }
                    this.unknownFields = bVarNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if ((c10 & 4) != 0) {
                this.file_ = Collections.unmodifiableList(this.file_);
            }
            this.unknownFields = bVarNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static CodeGeneratorResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(f14667b, inputStream, extensionRegistryLite);
        }

        public static CodeGeneratorResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(f14667b, codedInputStream);
        }

        public static CodeGeneratorResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(f14667b, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class Version extends GeneratedMessageV3 implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Version f14681a = new Version();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a1 f14682b = new a();
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private int major_;
        private byte memoizedIsInitialized;
        private int minor_;
        private int patch_;
        private volatile Object suffix_;

        static class a extends com.explorestack.protobuf.b {
            a() {
            }

            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public Version parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Version(codedInputStream, extensionRegistryLite);
            }
        }

        public static Version getDefaultInstance() {
            return f14681a;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return PluginProtos.f14648a;
        }

        public static Builder newBuilder() {
            return f14681a.toBuilder();
        }

        public static Version parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Version) GeneratedMessageV3.parseDelimitedWithIOException(f14682b, inputStream);
        }

        public static Version parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Version) f14682b.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return f14682b;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Version)) {
                return super.equals(obj);
            }
            Version version = (Version) obj;
            if (hasMajor() != version.hasMajor()) {
                return false;
            }
            if ((hasMajor() && getMajor() != version.getMajor()) || hasMinor() != version.hasMinor()) {
                return false;
            }
            if ((hasMinor() && getMinor() != version.getMinor()) || hasPatch() != version.hasPatch()) {
                return false;
            }
            if ((!hasPatch() || getPatch() == version.getPatch()) && hasSuffix() == version.hasSuffix()) {
                return (!hasSuffix() || getSuffix().equals(version.getSuffix())) && this.unknownFields.equals(version.unknownFields);
            }
            return false;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public int getMajor() {
            return this.major_;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public int getMinor() {
            return this.minor_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return f14682b;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public int getPatch() {
            return this.patch_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeInt32Size = (this.bitField0_ & 1) != 0 ? CodedOutputStream.computeInt32Size(1, this.major_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeInt32Size += CodedOutputStream.computeInt32Size(2, this.minor_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeInt32Size += CodedOutputStream.computeInt32Size(3, this.patch_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeInt32Size += GeneratedMessageV3.computeStringSize(4, this.suffix_);
            }
            int serializedSize = iComputeInt32Size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public String getSuffix() {
            Object obj = this.suffix_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.suffix_ = stringUtf8;
            }
            return stringUtf8;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public ByteString getSuffixBytes() {
            Object obj = this.suffix_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.suffix_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public boolean hasMajor() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public boolean hasMinor() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public boolean hasPatch() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.explorestack.protobuf.compiler.PluginProtos.d
        public boolean hasSuffix() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasMajor()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getMajor();
            }
            if (hasMinor()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMinor();
            }
            if (hasPatch()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getPatch();
            }
            if (hasSuffix()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getSuffix().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return PluginProtos.f14649b.ensureFieldAccessorsInitialized(Version.class, Builder.class);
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
            return new Version();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                codedOutputStream.writeInt32(1, this.major_);
            }
            if ((this.bitField0_ & 2) != 0) {
                codedOutputStream.writeInt32(2, this.minor_);
            }
            if ((this.bitField0_ & 4) != 0) {
                codedOutputStream.writeInt32(3, this.patch_);
            }
            if ((this.bitField0_ & 8) != 0) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.suffix_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f14683a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f14684b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f14685c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f14686e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f14687f;

            public static final Descriptors.Descriptor getDescriptor() {
                return PluginProtos.f14648a;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public Builder clearMajor() {
                this.f14683a &= -2;
                this.f14684b = 0;
                onChanged();
                return this;
            }

            public Builder clearMinor() {
                this.f14683a &= -3;
                this.f14685c = 0;
                onChanged();
                return this;
            }

            public Builder clearPatch() {
                this.f14683a &= -5;
                this.f14686e = 0;
                onChanged();
                return this;
            }

            public Builder clearSuffix() {
                this.f14683a &= -9;
                this.f14687f = Version.getDefaultInstance().getSuffix();
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return PluginProtos.f14648a;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public int getMajor() {
                return this.f14684b;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public int getMinor() {
                return this.f14685c;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public int getPatch() {
                return this.f14686e;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public String getSuffix() {
                Object obj = this.f14687f;
                if (obj instanceof String) {
                    return (String) obj;
                }
                ByteString byteString = (ByteString) obj;
                String stringUtf8 = byteString.toStringUtf8();
                if (byteString.isValidUtf8()) {
                    this.f14687f = stringUtf8;
                }
                return stringUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public ByteString getSuffixBytes() {
                Object obj = this.f14687f;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.f14687f = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public boolean hasMajor() {
                return (this.f14683a & 1) != 0;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public boolean hasMinor() {
                return (this.f14683a & 2) != 0;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public boolean hasPatch() {
                return (this.f14683a & 4) != 0;
            }

            @Override // com.explorestack.protobuf.compiler.PluginProtos.d
            public boolean hasSuffix() {
                return (this.f14683a & 8) != 0;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return PluginProtos.f14649b.ensureFieldAccessorsInitialized(Version.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setMajor(int i10) {
                this.f14683a |= 1;
                this.f14684b = i10;
                onChanged();
                return this;
            }

            public Builder setMinor(int i10) {
                this.f14683a |= 2;
                this.f14685c = i10;
                onChanged();
                return this;
            }

            public Builder setPatch(int i10) {
                this.f14683a |= 4;
                this.f14686e = i10;
                onChanged();
                return this;
            }

            public Builder setSuffix(String str) {
                str.getClass();
                this.f14683a |= 8;
                this.f14687f = str;
                onChanged();
                return this;
            }

            public Builder setSuffixBytes(ByteString byteString) {
                byteString.getClass();
                this.f14683a |= 8;
                this.f14687f = byteString;
                onChanged();
                return this;
            }

            private Builder() {
                this.f14687f = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Version build() {
                Version versionBuildPartial = buildPartial();
                if (versionBuildPartial.isInitialized()) {
                    return versionBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) versionBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Version buildPartial() {
                int i10;
                Version version = new Version(this);
                int i11 = this.f14683a;
                if ((i11 & 1) != 0) {
                    version.major_ = this.f14684b;
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((i11 & 2) != 0) {
                    version.minor_ = this.f14685c;
                    i10 |= 2;
                }
                if ((i11 & 4) != 0) {
                    version.patch_ = this.f14686e;
                    i10 |= 4;
                }
                if ((i11 & 8) != 0) {
                    i10 |= 8;
                }
                version.suffix_ = this.f14687f;
                version.bitField0_ = i10;
                onBuilt();
                return version;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public Version getDefaultInstanceForType() {
                return Version.getDefaultInstance();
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
                this.f14684b = 0;
                int i10 = this.f14683a;
                this.f14685c = 0;
                this.f14686e = 0;
                this.f14687f = "";
                this.f14683a = i10 & (-16);
                return this;
            }

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.f14687f = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
            /* JADX INFO: renamed from: clone */
            public Builder mo4615clone() {
                return (Builder) super.mo4615clone();
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Version) {
                    return mergeFrom((Version) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Version version) {
                if (version == Version.getDefaultInstance()) {
                    return this;
                }
                if (version.hasMajor()) {
                    setMajor(version.getMajor());
                }
                if (version.hasMinor()) {
                    setMinor(version.getMinor());
                }
                if (version.hasPatch()) {
                    setPatch(version.getPatch());
                }
                if (version.hasSuffix()) {
                    this.f14683a |= 8;
                    this.f14687f = version.suffix_;
                    onChanged();
                }
                mergeUnknownFields(((GeneratedMessageV3) version).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.explorestack.protobuf.compiler.PluginProtos.Version.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = com.explorestack.protobuf.compiler.PluginProtos.Version.f14682b     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    com.explorestack.protobuf.compiler.PluginProtos$Version r3 = (com.explorestack.protobuf.compiler.PluginProtos.Version) r3     // Catch: java.lang.Throwable -> Lf com.explorestack.protobuf.InvalidProtocolBufferException -> L11
                    if (r3 == 0) goto Le
                    r2.mergeFrom(r3)
                Le:
                    return r2
                Lf:
                    r3 = move-exception
                    goto L1f
                L11:
                    r3 = move-exception
                    com.explorestack.protobuf.MessageLite r4 = r3.getUnfinishedMessage()     // Catch: java.lang.Throwable -> Lf
                    com.explorestack.protobuf.compiler.PluginProtos$Version r4 = (com.explorestack.protobuf.compiler.PluginProtos.Version) r4     // Catch: java.lang.Throwable -> Lf
                    java.io.IOException r3 = r3.unwrapIOException()     // Catch: java.lang.Throwable -> L1d
                    throw r3     // Catch: java.lang.Throwable -> L1d
                L1d:
                    r3 = move-exception
                    r0 = r4
                L1f:
                    if (r0 == 0) goto L24
                    r2.mergeFrom(r0)
                L24:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.compiler.PluginProtos.Version.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):com.explorestack.protobuf.compiler.PluginProtos$Version$Builder");
            }
        }

        public static Builder newBuilder(Version version) {
            return f14681a.toBuilder().mergeFrom(version);
        }

        public static Version parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Version) f14682b.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private Version(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Version parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Version) GeneratedMessageV3.parseDelimitedWithIOException(f14682b, inputStream, extensionRegistryLite);
        }

        public static Version parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Version) f14682b.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public Version getDefaultInstanceForType() {
            return f14681a;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == f14681a ? new Builder() : new Builder().mergeFrom(this);
        }

        public static Version parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Version) f14682b.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private Version() {
            this.memoizedIsInitialized = (byte) -1;
            this.suffix_ = "";
        }

        public static Version parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Version) f14682b.parseFrom(bArr);
        }

        public static Version parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Version) f14682b.parseFrom(bArr, extensionRegistryLite);
        }

        public static Version parseFrom(InputStream inputStream) throws IOException {
            return (Version) GeneratedMessageV3.parseWithIOException(f14682b, inputStream);
        }

        private Version(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.bitField0_ |= 1;
                                this.major_ = codedInputStream.readInt32();
                            } else if (tag == 16) {
                                this.bitField0_ |= 2;
                                this.minor_ = codedInputStream.readInt32();
                            } else if (tag == 24) {
                                this.bitField0_ |= 4;
                                this.patch_ = codedInputStream.readInt32();
                            } else if (tag != 34) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                ByteString bytes = codedInputStream.readBytes();
                                this.bitField0_ |= 8;
                                this.suffix_ = bytes;
                            }
                        }
                        z10 = true;
                    } catch (InvalidProtocolBufferException e10) {
                        throw e10.setUnfinishedMessage(this);
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    this.unknownFields = bVarNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            this.unknownFields = bVarNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static Version parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Version) GeneratedMessageV3.parseWithIOException(f14682b, inputStream, extensionRegistryLite);
        }

        public static Version parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Version) GeneratedMessageV3.parseWithIOException(f14682b, codedInputStream);
        }

        public static Version parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Version) GeneratedMessageV3.parseWithIOException(f14682b, codedInputStream, extensionRegistryLite);
        }
    }

    public interface b extends MessageOrBuilder {
        Version getCompilerVersion();

        d getCompilerVersionOrBuilder();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        String getFileToGenerate(int i10);

        ByteString getFileToGenerateBytes(int i10);

        int getFileToGenerateCount();

        List<String> getFileToGenerateList();

        String getParameter();

        ByteString getParameterBytes();

        DescriptorProtos.FileDescriptorProto getProtoFile(int i10);

        int getProtoFileCount();

        List<DescriptorProtos.FileDescriptorProto> getProtoFileList();

        DescriptorProtos.j getProtoFileOrBuilder(int i10);

        List<? extends DescriptorProtos.j> getProtoFileOrBuilderList();

        boolean hasCompilerVersion();

        boolean hasParameter();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface c extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        String getError();

        ByteString getErrorBytes();

        CodeGeneratorResponse.File getFile(int i10);

        int getFileCount();

        List<CodeGeneratorResponse.File> getFileList();

        CodeGeneratorResponse.b getFileOrBuilder(int i10);

        List<? extends CodeGeneratorResponse.b> getFileOrBuilderList();

        long getSupportedFeatures();

        boolean hasError();

        boolean hasSupportedFeatures();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface d extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        int getMajor();

        int getMinor();

        int getPatch();

        String getSuffix();

        ByteString getSuffixBytes();

        boolean hasMajor();

        boolean hasMinor();

        boolean hasPatch();

        boolean hasSuffix();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
        Descriptors.Descriptor descriptor = getDescriptor().getMessageTypes().get(0);
        f14648a = descriptor;
        f14649b = new GeneratedMessageV3.f(descriptor, new String[]{"Major", "Minor", "Patch", "Suffix"});
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(1);
        f14650c = descriptor2;
        f14651d = new GeneratedMessageV3.f(descriptor2, new String[]{"FileToGenerate", "Parameter", "ProtoFile", "CompilerVersion"});
        Descriptors.Descriptor descriptor3 = getDescriptor().getMessageTypes().get(2);
        f14652e = descriptor3;
        f14653f = new GeneratedMessageV3.f(descriptor3, new String[]{"Error", "SupportedFeatures", "File"});
        Descriptors.Descriptor descriptor4 = descriptor3.getNestedTypes().get(0);
        f14654g = descriptor4;
        f14655h = new GeneratedMessageV3.f(descriptor4, new String[]{"Name", "InsertionPoint", "Content", "GeneratedCodeInfo"});
        DescriptorProtos.getDescriptor();
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return f14656i;
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }
}
