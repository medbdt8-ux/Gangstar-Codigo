package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.CodedInputStream;
import com.explorestack.protobuf.CodedOutputStream;
import com.explorestack.protobuf.Descriptors;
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
import com.explorestack.protobuf.b;
import com.explorestack.protobuf.f1;
import com.explorestack.protobuf.j1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class AssetCache extends GeneratedMessageV3 implements AssetCacheOrBuilder {
    private static final AssetCache DEFAULT_INSTANCE = new AssetCache();
    private static final a1 PARSER = new b() { // from class: io.bidmachine.protobuf.sdk.AssetCache.1
        @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
        public AssetCache parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new AssetCache(codedInputStream, extensionRegistryLite);
        }
    };
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;

    public static final class CleanConfiguration extends GeneratedMessageV3 implements CleanConfigurationOrBuilder {
        private static final CleanConfiguration DEFAULT_INSTANCE = new CleanConfiguration();
        private static final a1 PARSER = new b() { // from class: io.bidmachine.protobuf.sdk.AssetCache.CleanConfiguration.1
            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public CleanConfiguration parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new CleanConfiguration(codedInputStream, extensionRegistryLite);
            }
        };
        public static final int TRIGGER_ON_CACHING_FIELD_NUMBER = 2;
        public static final int TRIGGER_ON_DISK_ISSUE_FIELD_NUMBER = 3;
        public static final int TRIGGER_ON_STARTUP_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean triggerOnCaching_;
        private boolean triggerOnDiskIssue_;
        private boolean triggerOnStartup_;

        public static CleanConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_CleanConfiguration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static CleanConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CleanConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CleanConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CleanConfiguration) PARSER.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CleanConfiguration)) {
                return super.equals(obj);
            }
            CleanConfiguration cleanConfiguration = (CleanConfiguration) obj;
            return getTriggerOnStartup() == cleanConfiguration.getTriggerOnStartup() && getTriggerOnCaching() == cleanConfiguration.getTriggerOnCaching() && getTriggerOnDiskIssue() == cleanConfiguration.getTriggerOnDiskIssue() && this.unknownFields.equals(cleanConfiguration.unknownFields);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            boolean z10 = this.triggerOnStartup_;
            int iComputeBoolSize = z10 ? CodedOutputStream.computeBoolSize(1, z10) : 0;
            boolean z11 = this.triggerOnCaching_;
            if (z11) {
                iComputeBoolSize += CodedOutputStream.computeBoolSize(2, z11);
            }
            boolean z12 = this.triggerOnDiskIssue_;
            if (z12) {
                iComputeBoolSize += CodedOutputStream.computeBoolSize(3, z12);
            }
            int serializedSize = iComputeBoolSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.CleanConfigurationOrBuilder
        public boolean getTriggerOnCaching() {
            return this.triggerOnCaching_;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.CleanConfigurationOrBuilder
        public boolean getTriggerOnDiskIssue() {
            return this.triggerOnDiskIssue_;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.CleanConfigurationOrBuilder
        public boolean getTriggerOnStartup() {
            return this.triggerOnStartup_;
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
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashBoolean(getTriggerOnStartup())) * 37) + 2) * 53) + Internal.hashBoolean(getTriggerOnCaching())) * 37) + 3) * 53) + Internal.hashBoolean(getTriggerOnDiskIssue())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_CleanConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(CleanConfiguration.class, Builder.class);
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
            return new CleanConfiguration();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            boolean z10 = this.triggerOnStartup_;
            if (z10) {
                codedOutputStream.writeBool(1, z10);
            }
            boolean z11 = this.triggerOnCaching_;
            if (z11) {
                codedOutputStream.writeBool(2, z11);
            }
            boolean z12 = this.triggerOnDiskIssue_;
            if (z12) {
                codedOutputStream.writeBool(3, z12);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements CleanConfigurationOrBuilder {
            private boolean triggerOnCaching_;
            private boolean triggerOnDiskIssue_;
            private boolean triggerOnStartup_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_CleanConfiguration_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public Builder clearTriggerOnCaching() {
                this.triggerOnCaching_ = false;
                onChanged();
                return this;
            }

            public Builder clearTriggerOnDiskIssue() {
                this.triggerOnDiskIssue_ = false;
                onChanged();
                return this;
            }

            public Builder clearTriggerOnStartup() {
                this.triggerOnStartup_ = false;
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_CleanConfiguration_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.CleanConfigurationOrBuilder
            public boolean getTriggerOnCaching() {
                return this.triggerOnCaching_;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.CleanConfigurationOrBuilder
            public boolean getTriggerOnDiskIssue() {
                return this.triggerOnDiskIssue_;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.CleanConfigurationOrBuilder
            public boolean getTriggerOnStartup() {
                return this.triggerOnStartup_;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_CleanConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(CleanConfiguration.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setTriggerOnCaching(boolean z10) {
                this.triggerOnCaching_ = z10;
                onChanged();
                return this;
            }

            public Builder setTriggerOnDiskIssue(boolean z10) {
                this.triggerOnDiskIssue_ = z10;
                onChanged();
                return this;
            }

            public Builder setTriggerOnStartup(boolean z10) {
                this.triggerOnStartup_ = z10;
                onChanged();
                return this;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public CleanConfiguration build() {
                CleanConfiguration cleanConfigurationBuildPartial = buildPartial();
                if (cleanConfigurationBuildPartial.isInitialized()) {
                    return cleanConfigurationBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) cleanConfigurationBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public CleanConfiguration buildPartial() {
                CleanConfiguration cleanConfiguration = new CleanConfiguration(this);
                cleanConfiguration.triggerOnStartup_ = this.triggerOnStartup_;
                cleanConfiguration.triggerOnCaching_ = this.triggerOnCaching_;
                cleanConfiguration.triggerOnDiskIssue_ = this.triggerOnDiskIssue_;
                onBuilt();
                return cleanConfiguration;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public CleanConfiguration getDefaultInstanceForType() {
                return CleanConfiguration.getDefaultInstance();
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

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.triggerOnStartup_ = false;
                this.triggerOnCaching_ = false;
                this.triggerOnDiskIssue_ = false;
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
            /* JADX INFO: renamed from: clone */
            public Builder mo4615clone() {
                return (Builder) super.mo4615clone();
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof CleanConfiguration) {
                    return mergeFrom((CleanConfiguration) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CleanConfiguration cleanConfiguration) {
                if (cleanConfiguration == CleanConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (cleanConfiguration.getTriggerOnStartup()) {
                    setTriggerOnStartup(cleanConfiguration.getTriggerOnStartup());
                }
                if (cleanConfiguration.getTriggerOnCaching()) {
                    setTriggerOnCaching(cleanConfiguration.getTriggerOnCaching());
                }
                if (cleanConfiguration.getTriggerOnDiskIssue()) {
                    setTriggerOnDiskIssue(cleanConfiguration.getTriggerOnDiskIssue());
                }
                mergeUnknownFields(((GeneratedMessageV3) cleanConfiguration).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public io.bidmachine.protobuf.sdk.AssetCache.CleanConfiguration.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = io.bidmachine.protobuf.sdk.AssetCache.CleanConfiguration.access$1800()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    io.bidmachine.protobuf.sdk.AssetCache$CleanConfiguration r3 = (io.bidmachine.protobuf.sdk.AssetCache.CleanConfiguration) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                    io.bidmachine.protobuf.sdk.AssetCache$CleanConfiguration r4 = (io.bidmachine.protobuf.sdk.AssetCache.CleanConfiguration) r4     // Catch: java.lang.Throwable -> L11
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
                throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.protobuf.sdk.AssetCache.CleanConfiguration.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):io.bidmachine.protobuf.sdk.AssetCache$CleanConfiguration$Builder");
            }
        }

        public static Builder newBuilder(CleanConfiguration cleanConfiguration) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(cleanConfiguration);
        }

        public static CleanConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CleanConfiguration) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private CleanConfiguration(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static CleanConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CleanConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CleanConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CleanConfiguration) PARSER.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public CleanConfiguration getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static CleanConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CleanConfiguration) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private CleanConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static CleanConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CleanConfiguration) PARSER.parseFrom(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        public static CleanConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CleanConfiguration) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        private CleanConfiguration(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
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
                                this.triggerOnStartup_ = codedInputStream.readBool();
                            } else if (tag == 16) {
                                this.triggerOnCaching_ = codedInputStream.readBool();
                            } else if (tag != 24) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.triggerOnDiskIssue_ = codedInputStream.readBool();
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

        public static CleanConfiguration parseFrom(InputStream inputStream) throws IOException {
            return (CleanConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CleanConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CleanConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CleanConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CleanConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CleanConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CleanConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public interface CleanConfigurationOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        boolean getTriggerOnCaching();

        boolean getTriggerOnDiskIssue();

        boolean getTriggerOnStartup();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class Configuration extends GeneratedMessageV3 implements ConfigurationOrBuilder {
        public static final int CLEAN_CONFIGURATION_FIELD_NUMBER = 1;
        public static final int CONNECTION_CONFIGURATION_FIELD_NUMBER = 2;
        private static final Configuration DEFAULT_INSTANCE = new Configuration();
        private static final a1 PARSER = new b() { // from class: io.bidmachine.protobuf.sdk.AssetCache.Configuration.1
            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public Configuration parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Configuration(codedInputStream, extensionRegistryLite);
            }
        };
        public static final int POLICY_CONFIGURATION_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private CleanConfiguration cleanConfiguration_;
        private ConnectionConfiguration connectionConfiguration_;
        private byte memoizedIsInitialized;
        private PolicyConfiguration policyConfiguration_;

        public static Configuration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_Configuration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Configuration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Configuration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Configuration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Configuration)) {
                return super.equals(obj);
            }
            Configuration configuration = (Configuration) obj;
            if (hasCleanConfiguration() != configuration.hasCleanConfiguration()) {
                return false;
            }
            if ((hasCleanConfiguration() && !getCleanConfiguration().equals(configuration.getCleanConfiguration())) || hasConnectionConfiguration() != configuration.hasConnectionConfiguration()) {
                return false;
            }
            if ((!hasConnectionConfiguration() || getConnectionConfiguration().equals(configuration.getConnectionConfiguration())) && hasPolicyConfiguration() == configuration.hasPolicyConfiguration()) {
                return (!hasPolicyConfiguration() || getPolicyConfiguration().equals(configuration.getPolicyConfiguration())) && this.unknownFields.equals(configuration.unknownFields);
            }
            return false;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public CleanConfiguration getCleanConfiguration() {
            CleanConfiguration cleanConfiguration = this.cleanConfiguration_;
            return cleanConfiguration == null ? CleanConfiguration.getDefaultInstance() : cleanConfiguration;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public CleanConfigurationOrBuilder getCleanConfigurationOrBuilder() {
            return getCleanConfiguration();
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public ConnectionConfiguration getConnectionConfiguration() {
            ConnectionConfiguration connectionConfiguration = this.connectionConfiguration_;
            return connectionConfiguration == null ? ConnectionConfiguration.getDefaultInstance() : connectionConfiguration;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public ConnectionConfigurationOrBuilder getConnectionConfigurationOrBuilder() {
            return getConnectionConfiguration();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return PARSER;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public PolicyConfiguration getPolicyConfiguration() {
            PolicyConfiguration policyConfiguration = this.policyConfiguration_;
            return policyConfiguration == null ? PolicyConfiguration.getDefaultInstance() : policyConfiguration;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public PolicyConfigurationOrBuilder getPolicyConfigurationOrBuilder() {
            return getPolicyConfiguration();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeMessageSize = this.cleanConfiguration_ != null ? CodedOutputStream.computeMessageSize(1, getCleanConfiguration()) : 0;
            if (this.connectionConfiguration_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getConnectionConfiguration());
            }
            if (this.policyConfiguration_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(3, getPolicyConfiguration());
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public boolean hasCleanConfiguration() {
            return this.cleanConfiguration_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public boolean hasConnectionConfiguration() {
            return this.connectionConfiguration_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
        public boolean hasPolicyConfiguration() {
            return this.policyConfiguration_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasCleanConfiguration()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getCleanConfiguration().hashCode();
            }
            if (hasConnectionConfiguration()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getConnectionConfiguration().hashCode();
            }
            if (hasPolicyConfiguration()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getPolicyConfiguration().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_Configuration_fieldAccessorTable.ensureFieldAccessorsInitialized(Configuration.class, Builder.class);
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
            return new Configuration();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.cleanConfiguration_ != null) {
                codedOutputStream.writeMessage(1, getCleanConfiguration());
            }
            if (this.connectionConfiguration_ != null) {
                codedOutputStream.writeMessage(2, getConnectionConfiguration());
            }
            if (this.policyConfiguration_ != null) {
                codedOutputStream.writeMessage(3, getPolicyConfiguration());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements ConfigurationOrBuilder {
            private j1 cleanConfigurationBuilder_;
            private CleanConfiguration cleanConfiguration_;
            private j1 connectionConfigurationBuilder_;
            private ConnectionConfiguration connectionConfiguration_;
            private j1 policyConfigurationBuilder_;
            private PolicyConfiguration policyConfiguration_;

            private j1 getCleanConfigurationFieldBuilder() {
                if (this.cleanConfigurationBuilder_ == null) {
                    this.cleanConfigurationBuilder_ = new j1(getCleanConfiguration(), getParentForChildren(), isClean());
                    this.cleanConfiguration_ = null;
                }
                return this.cleanConfigurationBuilder_;
            }

            private j1 getConnectionConfigurationFieldBuilder() {
                if (this.connectionConfigurationBuilder_ == null) {
                    this.connectionConfigurationBuilder_ = new j1(getConnectionConfiguration(), getParentForChildren(), isClean());
                    this.connectionConfiguration_ = null;
                }
                return this.connectionConfigurationBuilder_;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_Configuration_descriptor;
            }

            private j1 getPolicyConfigurationFieldBuilder() {
                if (this.policyConfigurationBuilder_ == null) {
                    this.policyConfigurationBuilder_ = new j1(getPolicyConfiguration(), getParentForChildren(), isClean());
                    this.policyConfiguration_ = null;
                }
                return this.policyConfigurationBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public Builder clearCleanConfiguration() {
                if (this.cleanConfigurationBuilder_ == null) {
                    this.cleanConfiguration_ = null;
                    onChanged();
                } else {
                    this.cleanConfiguration_ = null;
                    this.cleanConfigurationBuilder_ = null;
                }
                return this;
            }

            public Builder clearConnectionConfiguration() {
                if (this.connectionConfigurationBuilder_ == null) {
                    this.connectionConfiguration_ = null;
                    onChanged();
                } else {
                    this.connectionConfiguration_ = null;
                    this.connectionConfigurationBuilder_ = null;
                }
                return this;
            }

            public Builder clearPolicyConfiguration() {
                if (this.policyConfigurationBuilder_ == null) {
                    this.policyConfiguration_ = null;
                    onChanged();
                } else {
                    this.policyConfiguration_ = null;
                    this.policyConfigurationBuilder_ = null;
                }
                return this;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public CleanConfiguration getCleanConfiguration() {
                j1 j1Var = this.cleanConfigurationBuilder_;
                if (j1Var != null) {
                    return (CleanConfiguration) j1Var.getMessage();
                }
                CleanConfiguration cleanConfiguration = this.cleanConfiguration_;
                return cleanConfiguration == null ? CleanConfiguration.getDefaultInstance() : cleanConfiguration;
            }

            public CleanConfiguration.Builder getCleanConfigurationBuilder() {
                onChanged();
                return (CleanConfiguration.Builder) getCleanConfigurationFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public CleanConfigurationOrBuilder getCleanConfigurationOrBuilder() {
                j1 j1Var = this.cleanConfigurationBuilder_;
                if (j1Var != null) {
                    return (CleanConfigurationOrBuilder) j1Var.getMessageOrBuilder();
                }
                CleanConfiguration cleanConfiguration = this.cleanConfiguration_;
                return cleanConfiguration == null ? CleanConfiguration.getDefaultInstance() : cleanConfiguration;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public ConnectionConfiguration getConnectionConfiguration() {
                j1 j1Var = this.connectionConfigurationBuilder_;
                if (j1Var != null) {
                    return (ConnectionConfiguration) j1Var.getMessage();
                }
                ConnectionConfiguration connectionConfiguration = this.connectionConfiguration_;
                return connectionConfiguration == null ? ConnectionConfiguration.getDefaultInstance() : connectionConfiguration;
            }

            public ConnectionConfiguration.Builder getConnectionConfigurationBuilder() {
                onChanged();
                return (ConnectionConfiguration.Builder) getConnectionConfigurationFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public ConnectionConfigurationOrBuilder getConnectionConfigurationOrBuilder() {
                j1 j1Var = this.connectionConfigurationBuilder_;
                if (j1Var != null) {
                    return (ConnectionConfigurationOrBuilder) j1Var.getMessageOrBuilder();
                }
                ConnectionConfiguration connectionConfiguration = this.connectionConfiguration_;
                return connectionConfiguration == null ? ConnectionConfiguration.getDefaultInstance() : connectionConfiguration;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_Configuration_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public PolicyConfiguration getPolicyConfiguration() {
                j1 j1Var = this.policyConfigurationBuilder_;
                if (j1Var != null) {
                    return (PolicyConfiguration) j1Var.getMessage();
                }
                PolicyConfiguration policyConfiguration = this.policyConfiguration_;
                return policyConfiguration == null ? PolicyConfiguration.getDefaultInstance() : policyConfiguration;
            }

            public PolicyConfiguration.Builder getPolicyConfigurationBuilder() {
                onChanged();
                return (PolicyConfiguration.Builder) getPolicyConfigurationFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public PolicyConfigurationOrBuilder getPolicyConfigurationOrBuilder() {
                j1 j1Var = this.policyConfigurationBuilder_;
                if (j1Var != null) {
                    return (PolicyConfigurationOrBuilder) j1Var.getMessageOrBuilder();
                }
                PolicyConfiguration policyConfiguration = this.policyConfiguration_;
                return policyConfiguration == null ? PolicyConfiguration.getDefaultInstance() : policyConfiguration;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public boolean hasCleanConfiguration() {
                return (this.cleanConfigurationBuilder_ == null && this.cleanConfiguration_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public boolean hasConnectionConfiguration() {
                return (this.connectionConfigurationBuilder_ == null && this.connectionConfiguration_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConfigurationOrBuilder
            public boolean hasPolicyConfiguration() {
                return (this.policyConfigurationBuilder_ == null && this.policyConfiguration_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_Configuration_fieldAccessorTable.ensureFieldAccessorsInitialized(Configuration.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeCleanConfiguration(CleanConfiguration cleanConfiguration) {
                j1 j1Var = this.cleanConfigurationBuilder_;
                if (j1Var == null) {
                    CleanConfiguration cleanConfiguration2 = this.cleanConfiguration_;
                    if (cleanConfiguration2 != null) {
                        this.cleanConfiguration_ = CleanConfiguration.newBuilder(cleanConfiguration2).mergeFrom(cleanConfiguration).buildPartial();
                    } else {
                        this.cleanConfiguration_ = cleanConfiguration;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(cleanConfiguration);
                }
                return this;
            }

            public Builder mergeConnectionConfiguration(ConnectionConfiguration connectionConfiguration) {
                j1 j1Var = this.connectionConfigurationBuilder_;
                if (j1Var == null) {
                    ConnectionConfiguration connectionConfiguration2 = this.connectionConfiguration_;
                    if (connectionConfiguration2 != null) {
                        this.connectionConfiguration_ = ConnectionConfiguration.newBuilder(connectionConfiguration2).mergeFrom(connectionConfiguration).buildPartial();
                    } else {
                        this.connectionConfiguration_ = connectionConfiguration;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(connectionConfiguration);
                }
                return this;
            }

            public Builder mergePolicyConfiguration(PolicyConfiguration policyConfiguration) {
                j1 j1Var = this.policyConfigurationBuilder_;
                if (j1Var == null) {
                    PolicyConfiguration policyConfiguration2 = this.policyConfiguration_;
                    if (policyConfiguration2 != null) {
                        this.policyConfiguration_ = PolicyConfiguration.newBuilder(policyConfiguration2).mergeFrom(policyConfiguration).buildPartial();
                    } else {
                        this.policyConfiguration_ = policyConfiguration;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(policyConfiguration);
                }
                return this;
            }

            public Builder setCleanConfiguration(CleanConfiguration cleanConfiguration) {
                j1 j1Var = this.cleanConfigurationBuilder_;
                if (j1Var == null) {
                    cleanConfiguration.getClass();
                    this.cleanConfiguration_ = cleanConfiguration;
                    onChanged();
                } else {
                    j1Var.setMessage(cleanConfiguration);
                }
                return this;
            }

            public Builder setConnectionConfiguration(ConnectionConfiguration connectionConfiguration) {
                j1 j1Var = this.connectionConfigurationBuilder_;
                if (j1Var == null) {
                    connectionConfiguration.getClass();
                    this.connectionConfiguration_ = connectionConfiguration;
                    onChanged();
                } else {
                    j1Var.setMessage(connectionConfiguration);
                }
                return this;
            }

            public Builder setPolicyConfiguration(PolicyConfiguration policyConfiguration) {
                j1 j1Var = this.policyConfigurationBuilder_;
                if (j1Var == null) {
                    policyConfiguration.getClass();
                    this.policyConfiguration_ = policyConfiguration;
                    onChanged();
                } else {
                    j1Var.setMessage(policyConfiguration);
                }
                return this;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Configuration build() {
                Configuration configurationBuildPartial = buildPartial();
                if (configurationBuildPartial.isInitialized()) {
                    return configurationBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) configurationBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Configuration buildPartial() {
                Configuration configuration = new Configuration(this);
                j1 j1Var = this.cleanConfigurationBuilder_;
                if (j1Var == null) {
                    configuration.cleanConfiguration_ = this.cleanConfiguration_;
                } else {
                    configuration.cleanConfiguration_ = (CleanConfiguration) j1Var.build();
                }
                j1 j1Var2 = this.connectionConfigurationBuilder_;
                if (j1Var2 == null) {
                    configuration.connectionConfiguration_ = this.connectionConfiguration_;
                } else {
                    configuration.connectionConfiguration_ = (ConnectionConfiguration) j1Var2.build();
                }
                j1 j1Var3 = this.policyConfigurationBuilder_;
                if (j1Var3 == null) {
                    configuration.policyConfiguration_ = this.policyConfiguration_;
                } else {
                    configuration.policyConfiguration_ = (PolicyConfiguration) j1Var3.build();
                }
                onBuilt();
                return configuration;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public Configuration getDefaultInstanceForType() {
                return Configuration.getDefaultInstance();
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

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                if (this.cleanConfigurationBuilder_ == null) {
                    this.cleanConfiguration_ = null;
                } else {
                    this.cleanConfiguration_ = null;
                    this.cleanConfigurationBuilder_ = null;
                }
                if (this.connectionConfigurationBuilder_ == null) {
                    this.connectionConfiguration_ = null;
                } else {
                    this.connectionConfiguration_ = null;
                    this.connectionConfigurationBuilder_ = null;
                }
                if (this.policyConfigurationBuilder_ == null) {
                    this.policyConfiguration_ = null;
                } else {
                    this.policyConfiguration_ = null;
                    this.policyConfigurationBuilder_ = null;
                }
                return this;
            }

            public Builder setCleanConfiguration(CleanConfiguration.Builder builder) {
                j1 j1Var = this.cleanConfigurationBuilder_;
                if (j1Var == null) {
                    this.cleanConfiguration_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
                }
                return this;
            }

            public Builder setConnectionConfiguration(ConnectionConfiguration.Builder builder) {
                j1 j1Var = this.connectionConfigurationBuilder_;
                if (j1Var == null) {
                    this.connectionConfiguration_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
                }
                return this;
            }

            public Builder setPolicyConfiguration(PolicyConfiguration.Builder builder) {
                j1 j1Var = this.policyConfigurationBuilder_;
                if (j1Var == null) {
                    this.policyConfiguration_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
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
                if (message instanceof Configuration) {
                    return mergeFrom((Configuration) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Configuration configuration) {
                if (configuration == Configuration.getDefaultInstance()) {
                    return this;
                }
                if (configuration.hasCleanConfiguration()) {
                    mergeCleanConfiguration(configuration.getCleanConfiguration());
                }
                if (configuration.hasConnectionConfiguration()) {
                    mergeConnectionConfiguration(configuration.getConnectionConfiguration());
                }
                if (configuration.hasPolicyConfiguration()) {
                    mergePolicyConfiguration(configuration.getPolicyConfiguration());
                }
                mergeUnknownFields(((GeneratedMessageV3) configuration).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public io.bidmachine.protobuf.sdk.AssetCache.Configuration.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = io.bidmachine.protobuf.sdk.AssetCache.Configuration.access$800()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    io.bidmachine.protobuf.sdk.AssetCache$Configuration r3 = (io.bidmachine.protobuf.sdk.AssetCache.Configuration) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                    io.bidmachine.protobuf.sdk.AssetCache$Configuration r4 = (io.bidmachine.protobuf.sdk.AssetCache.Configuration) r4     // Catch: java.lang.Throwable -> L11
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
                throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.protobuf.sdk.AssetCache.Configuration.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):io.bidmachine.protobuf.sdk.AssetCache$Configuration$Builder");
            }
        }

        public static Builder newBuilder(Configuration configuration) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(configuration);
        }

        public static Configuration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private Configuration(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Configuration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Configuration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Configuration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public Configuration getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static Configuration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private Configuration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Configuration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        public static Configuration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Configuration) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        private Configuration(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    CleanConfiguration cleanConfiguration = this.cleanConfiguration_;
                                    CleanConfiguration.Builder builder = cleanConfiguration != null ? cleanConfiguration.toBuilder() : null;
                                    CleanConfiguration cleanConfiguration2 = (CleanConfiguration) codedInputStream.readMessage(CleanConfiguration.parser(), extensionRegistryLite);
                                    this.cleanConfiguration_ = cleanConfiguration2;
                                    if (builder != null) {
                                        builder.mergeFrom(cleanConfiguration2);
                                        this.cleanConfiguration_ = builder.buildPartial();
                                    }
                                } else if (tag == 18) {
                                    ConnectionConfiguration connectionConfiguration = this.connectionConfiguration_;
                                    ConnectionConfiguration.Builder builder2 = connectionConfiguration != null ? connectionConfiguration.toBuilder() : null;
                                    ConnectionConfiguration connectionConfiguration2 = (ConnectionConfiguration) codedInputStream.readMessage(ConnectionConfiguration.parser(), extensionRegistryLite);
                                    this.connectionConfiguration_ = connectionConfiguration2;
                                    if (builder2 != null) {
                                        builder2.mergeFrom(connectionConfiguration2);
                                        this.connectionConfiguration_ = builder2.buildPartial();
                                    }
                                } else if (tag != 26) {
                                    if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                } else {
                                    PolicyConfiguration policyConfiguration = this.policyConfiguration_;
                                    PolicyConfiguration.Builder builder3 = policyConfiguration != null ? policyConfiguration.toBuilder() : null;
                                    PolicyConfiguration policyConfiguration2 = (PolicyConfiguration) codedInputStream.readMessage(PolicyConfiguration.parser(), extensionRegistryLite);
                                    this.policyConfiguration_ = policyConfiguration2;
                                    if (builder3 != null) {
                                        builder3.mergeFrom(policyConfiguration2);
                                        this.policyConfiguration_ = builder3.buildPartial();
                                    }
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
                    this.unknownFields = bVarNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            this.unknownFields = bVarNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static Configuration parseFrom(InputStream inputStream) throws IOException {
            return (Configuration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Configuration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Configuration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Configuration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Configuration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Configuration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Configuration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ConfigurationOrBuilder extends MessageOrBuilder {
        CleanConfiguration getCleanConfiguration();

        CleanConfigurationOrBuilder getCleanConfigurationOrBuilder();

        ConnectionConfiguration getConnectionConfiguration();

        ConnectionConfigurationOrBuilder getConnectionConfigurationOrBuilder();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        PolicyConfiguration getPolicyConfiguration();

        PolicyConfigurationOrBuilder getPolicyConfigurationOrBuilder();

        boolean hasCleanConfiguration();

        boolean hasConnectionConfiguration();

        boolean hasPolicyConfiguration();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class ConnectionConfiguration extends GeneratedMessageV3 implements ConnectionConfigurationOrBuilder {
        public static final int DOWNLOAD_REQUEST_TIMEOUT_MS_FIELD_NUMBER = 2;
        public static final int HEAD_REQUEST_TIMEOUT_MS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private long downloadRequestTimeoutMs_;
        private long headRequestTimeoutMs_;
        private byte memoizedIsInitialized;
        private static final ConnectionConfiguration DEFAULT_INSTANCE = new ConnectionConfiguration();
        private static final a1 PARSER = new b() { // from class: io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfiguration.1
            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public ConnectionConfiguration parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new ConnectionConfiguration(codedInputStream, extensionRegistryLite);
            }
        };

        public static ConnectionConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_ConnectionConfiguration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static ConnectionConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ConnectionConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ConnectionConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ConnectionConfiguration) PARSER.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ConnectionConfiguration)) {
                return super.equals(obj);
            }
            ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) obj;
            return getHeadRequestTimeoutMs() == connectionConfiguration.getHeadRequestTimeoutMs() && getDownloadRequestTimeoutMs() == connectionConfiguration.getDownloadRequestTimeoutMs() && this.unknownFields.equals(connectionConfiguration.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfigurationOrBuilder
        public long getDownloadRequestTimeoutMs() {
            return this.downloadRequestTimeoutMs_;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfigurationOrBuilder
        public long getHeadRequestTimeoutMs() {
            return this.headRequestTimeoutMs_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            long j10 = this.headRequestTimeoutMs_;
            int iComputeInt64Size = j10 != 0 ? CodedOutputStream.computeInt64Size(1, j10) : 0;
            long j11 = this.downloadRequestTimeoutMs_;
            if (j11 != 0) {
                iComputeInt64Size += CodedOutputStream.computeInt64Size(2, j11);
            }
            int serializedSize = iComputeInt64Size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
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
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashLong(getHeadRequestTimeoutMs())) * 37) + 2) * 53) + Internal.hashLong(getDownloadRequestTimeoutMs())) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_ConnectionConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(ConnectionConfiguration.class, Builder.class);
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
            return new ConnectionConfiguration();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            long j10 = this.headRequestTimeoutMs_;
            if (j10 != 0) {
                codedOutputStream.writeInt64(1, j10);
            }
            long j11 = this.downloadRequestTimeoutMs_;
            if (j11 != 0) {
                codedOutputStream.writeInt64(2, j11);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements ConnectionConfigurationOrBuilder {
            private long downloadRequestTimeoutMs_;
            private long headRequestTimeoutMs_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_ConnectionConfiguration_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public Builder clearDownloadRequestTimeoutMs() {
                this.downloadRequestTimeoutMs_ = 0L;
                onChanged();
                return this;
            }

            public Builder clearHeadRequestTimeoutMs() {
                this.headRequestTimeoutMs_ = 0L;
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_ConnectionConfiguration_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfigurationOrBuilder
            public long getDownloadRequestTimeoutMs() {
                return this.downloadRequestTimeoutMs_;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfigurationOrBuilder
            public long getHeadRequestTimeoutMs() {
                return this.headRequestTimeoutMs_;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_ConnectionConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(ConnectionConfiguration.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setDownloadRequestTimeoutMs(long j10) {
                this.downloadRequestTimeoutMs_ = j10;
                onChanged();
                return this;
            }

            public Builder setHeadRequestTimeoutMs(long j10) {
                this.headRequestTimeoutMs_ = j10;
                onChanged();
                return this;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public ConnectionConfiguration build() {
                ConnectionConfiguration connectionConfigurationBuildPartial = buildPartial();
                if (connectionConfigurationBuildPartial.isInitialized()) {
                    return connectionConfigurationBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) connectionConfigurationBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public ConnectionConfiguration buildPartial() {
                ConnectionConfiguration connectionConfiguration = new ConnectionConfiguration(this);
                connectionConfiguration.headRequestTimeoutMs_ = this.headRequestTimeoutMs_;
                connectionConfiguration.downloadRequestTimeoutMs_ = this.downloadRequestTimeoutMs_;
                onBuilt();
                return connectionConfiguration;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public ConnectionConfiguration getDefaultInstanceForType() {
                return ConnectionConfiguration.getDefaultInstance();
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

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.headRequestTimeoutMs_ = 0L;
                this.downloadRequestTimeoutMs_ = 0L;
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
            /* JADX INFO: renamed from: clone */
            public Builder mo4615clone() {
                return (Builder) super.mo4615clone();
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof ConnectionConfiguration) {
                    return mergeFrom((ConnectionConfiguration) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ConnectionConfiguration connectionConfiguration) {
                if (connectionConfiguration == ConnectionConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (connectionConfiguration.getHeadRequestTimeoutMs() != 0) {
                    setHeadRequestTimeoutMs(connectionConfiguration.getHeadRequestTimeoutMs());
                }
                if (connectionConfiguration.getDownloadRequestTimeoutMs() != 0) {
                    setDownloadRequestTimeoutMs(connectionConfiguration.getDownloadRequestTimeoutMs());
                }
                mergeUnknownFields(((GeneratedMessageV3) connectionConfiguration).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfiguration.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfiguration.access$2700()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    io.bidmachine.protobuf.sdk.AssetCache$ConnectionConfiguration r3 = (io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfiguration) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                    io.bidmachine.protobuf.sdk.AssetCache$ConnectionConfiguration r4 = (io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfiguration) r4     // Catch: java.lang.Throwable -> L11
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
                throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.protobuf.sdk.AssetCache.ConnectionConfiguration.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):io.bidmachine.protobuf.sdk.AssetCache$ConnectionConfiguration$Builder");
            }
        }

        public static Builder newBuilder(ConnectionConfiguration connectionConfiguration) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(connectionConfiguration);
        }

        public static ConnectionConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectionConfiguration) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private ConnectionConfiguration(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ConnectionConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectionConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ConnectionConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ConnectionConfiguration) PARSER.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public ConnectionConfiguration getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static ConnectionConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectionConfiguration) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private ConnectionConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ConnectionConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ConnectionConfiguration) PARSER.parseFrom(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        public static ConnectionConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectionConfiguration) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        private ConnectionConfiguration(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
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
                                this.headRequestTimeoutMs_ = codedInputStream.readInt64();
                            } else if (tag != 16) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.downloadRequestTimeoutMs_ = codedInputStream.readInt64();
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

        public static ConnectionConfiguration parseFrom(InputStream inputStream) throws IOException {
            return (ConnectionConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ConnectionConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectionConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ConnectionConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ConnectionConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ConnectionConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectionConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public interface ConnectionConfigurationOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        long getDownloadRequestTimeoutMs();

        long getHeadRequestTimeoutMs();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class DownloadPolicy extends GeneratedMessageV3 implements DownloadPolicyOrBuilder {
        public static final int MAX_FILE_SIZE_BYTES_FIELD_NUMBER = 2;
        public static final int MAX_PING_TIME_MS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private PolicyLimit maxFileSizeBytes_;
        private PolicyLimit maxPingTimeMs_;
        private byte memoizedIsInitialized;
        private static final DownloadPolicy DEFAULT_INSTANCE = new DownloadPolicy();
        private static final a1 PARSER = new b() { // from class: io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicy.1
            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public DownloadPolicy parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new DownloadPolicy(codedInputStream, extensionRegistryLite);
            }
        };

        public static DownloadPolicy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_DownloadPolicy_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static DownloadPolicy parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DownloadPolicy) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DownloadPolicy parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DownloadPolicy) PARSER.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DownloadPolicy)) {
                return super.equals(obj);
            }
            DownloadPolicy downloadPolicy = (DownloadPolicy) obj;
            if (hasMaxPingTimeMs() != downloadPolicy.hasMaxPingTimeMs()) {
                return false;
            }
            if ((!hasMaxPingTimeMs() || getMaxPingTimeMs().equals(downloadPolicy.getMaxPingTimeMs())) && hasMaxFileSizeBytes() == downloadPolicy.hasMaxFileSizeBytes()) {
                return (!hasMaxFileSizeBytes() || getMaxFileSizeBytes().equals(downloadPolicy.getMaxFileSizeBytes())) && this.unknownFields.equals(downloadPolicy.unknownFields);
            }
            return false;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
        public PolicyLimit getMaxFileSizeBytes() {
            PolicyLimit policyLimit = this.maxFileSizeBytes_;
            return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
        public PolicyLimitOrBuilder getMaxFileSizeBytesOrBuilder() {
            return getMaxFileSizeBytes();
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
        public PolicyLimit getMaxPingTimeMs() {
            PolicyLimit policyLimit = this.maxPingTimeMs_;
            return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
        public PolicyLimitOrBuilder getMaxPingTimeMsOrBuilder() {
            return getMaxPingTimeMs();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeMessageSize = this.maxPingTimeMs_ != null ? CodedOutputStream.computeMessageSize(1, getMaxPingTimeMs()) : 0;
            if (this.maxFileSizeBytes_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getMaxFileSizeBytes());
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
        public boolean hasMaxFileSizeBytes() {
            return this.maxFileSizeBytes_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
        public boolean hasMaxPingTimeMs() {
            return this.maxPingTimeMs_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasMaxPingTimeMs()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getMaxPingTimeMs().hashCode();
            }
            if (hasMaxFileSizeBytes()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMaxFileSizeBytes().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_DownloadPolicy_fieldAccessorTable.ensureFieldAccessorsInitialized(DownloadPolicy.class, Builder.class);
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
            return new DownloadPolicy();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.maxPingTimeMs_ != null) {
                codedOutputStream.writeMessage(1, getMaxPingTimeMs());
            }
            if (this.maxFileSizeBytes_ != null) {
                codedOutputStream.writeMessage(2, getMaxFileSizeBytes());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements DownloadPolicyOrBuilder {
            private j1 maxFileSizeBytesBuilder_;
            private PolicyLimit maxFileSizeBytes_;
            private j1 maxPingTimeMsBuilder_;
            private PolicyLimit maxPingTimeMs_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_DownloadPolicy_descriptor;
            }

            private j1 getMaxFileSizeBytesFieldBuilder() {
                if (this.maxFileSizeBytesBuilder_ == null) {
                    this.maxFileSizeBytesBuilder_ = new j1(getMaxFileSizeBytes(), getParentForChildren(), isClean());
                    this.maxFileSizeBytes_ = null;
                }
                return this.maxFileSizeBytesBuilder_;
            }

            private j1 getMaxPingTimeMsFieldBuilder() {
                if (this.maxPingTimeMsBuilder_ == null) {
                    this.maxPingTimeMsBuilder_ = new j1(getMaxPingTimeMs(), getParentForChildren(), isClean());
                    this.maxPingTimeMs_ = null;
                }
                return this.maxPingTimeMsBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public Builder clearMaxFileSizeBytes() {
                if (this.maxFileSizeBytesBuilder_ == null) {
                    this.maxFileSizeBytes_ = null;
                    onChanged();
                } else {
                    this.maxFileSizeBytes_ = null;
                    this.maxFileSizeBytesBuilder_ = null;
                }
                return this;
            }

            public Builder clearMaxPingTimeMs() {
                if (this.maxPingTimeMsBuilder_ == null) {
                    this.maxPingTimeMs_ = null;
                    onChanged();
                } else {
                    this.maxPingTimeMs_ = null;
                    this.maxPingTimeMsBuilder_ = null;
                }
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_DownloadPolicy_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
            public PolicyLimit getMaxFileSizeBytes() {
                j1 j1Var = this.maxFileSizeBytesBuilder_;
                if (j1Var != null) {
                    return (PolicyLimit) j1Var.getMessage();
                }
                PolicyLimit policyLimit = this.maxFileSizeBytes_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            public PolicyLimit.Builder getMaxFileSizeBytesBuilder() {
                onChanged();
                return (PolicyLimit.Builder) getMaxFileSizeBytesFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
            public PolicyLimitOrBuilder getMaxFileSizeBytesOrBuilder() {
                j1 j1Var = this.maxFileSizeBytesBuilder_;
                if (j1Var != null) {
                    return (PolicyLimitOrBuilder) j1Var.getMessageOrBuilder();
                }
                PolicyLimit policyLimit = this.maxFileSizeBytes_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
            public PolicyLimit getMaxPingTimeMs() {
                j1 j1Var = this.maxPingTimeMsBuilder_;
                if (j1Var != null) {
                    return (PolicyLimit) j1Var.getMessage();
                }
                PolicyLimit policyLimit = this.maxPingTimeMs_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            public PolicyLimit.Builder getMaxPingTimeMsBuilder() {
                onChanged();
                return (PolicyLimit.Builder) getMaxPingTimeMsFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
            public PolicyLimitOrBuilder getMaxPingTimeMsOrBuilder() {
                j1 j1Var = this.maxPingTimeMsBuilder_;
                if (j1Var != null) {
                    return (PolicyLimitOrBuilder) j1Var.getMessageOrBuilder();
                }
                PolicyLimit policyLimit = this.maxPingTimeMs_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
            public boolean hasMaxFileSizeBytes() {
                return (this.maxFileSizeBytesBuilder_ == null && this.maxFileSizeBytes_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicyOrBuilder
            public boolean hasMaxPingTimeMs() {
                return (this.maxPingTimeMsBuilder_ == null && this.maxPingTimeMs_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_DownloadPolicy_fieldAccessorTable.ensureFieldAccessorsInitialized(DownloadPolicy.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeMaxFileSizeBytes(PolicyLimit policyLimit) {
                j1 j1Var = this.maxFileSizeBytesBuilder_;
                if (j1Var == null) {
                    PolicyLimit policyLimit2 = this.maxFileSizeBytes_;
                    if (policyLimit2 != null) {
                        this.maxFileSizeBytes_ = PolicyLimit.newBuilder(policyLimit2).mergeFrom(policyLimit).buildPartial();
                    } else {
                        this.maxFileSizeBytes_ = policyLimit;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(policyLimit);
                }
                return this;
            }

            public Builder mergeMaxPingTimeMs(PolicyLimit policyLimit) {
                j1 j1Var = this.maxPingTimeMsBuilder_;
                if (j1Var == null) {
                    PolicyLimit policyLimit2 = this.maxPingTimeMs_;
                    if (policyLimit2 != null) {
                        this.maxPingTimeMs_ = PolicyLimit.newBuilder(policyLimit2).mergeFrom(policyLimit).buildPartial();
                    } else {
                        this.maxPingTimeMs_ = policyLimit;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(policyLimit);
                }
                return this;
            }

            public Builder setMaxFileSizeBytes(PolicyLimit policyLimit) {
                j1 j1Var = this.maxFileSizeBytesBuilder_;
                if (j1Var == null) {
                    policyLimit.getClass();
                    this.maxFileSizeBytes_ = policyLimit;
                    onChanged();
                } else {
                    j1Var.setMessage(policyLimit);
                }
                return this;
            }

            public Builder setMaxPingTimeMs(PolicyLimit policyLimit) {
                j1 j1Var = this.maxPingTimeMsBuilder_;
                if (j1Var == null) {
                    policyLimit.getClass();
                    this.maxPingTimeMs_ = policyLimit;
                    onChanged();
                } else {
                    j1Var.setMessage(policyLimit);
                }
                return this;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public DownloadPolicy build() {
                DownloadPolicy downloadPolicyBuildPartial = buildPartial();
                if (downloadPolicyBuildPartial.isInitialized()) {
                    return downloadPolicyBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) downloadPolicyBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public DownloadPolicy buildPartial() {
                DownloadPolicy downloadPolicy = new DownloadPolicy(this);
                j1 j1Var = this.maxPingTimeMsBuilder_;
                if (j1Var == null) {
                    downloadPolicy.maxPingTimeMs_ = this.maxPingTimeMs_;
                } else {
                    downloadPolicy.maxPingTimeMs_ = (PolicyLimit) j1Var.build();
                }
                j1 j1Var2 = this.maxFileSizeBytesBuilder_;
                if (j1Var2 == null) {
                    downloadPolicy.maxFileSizeBytes_ = this.maxFileSizeBytes_;
                } else {
                    downloadPolicy.maxFileSizeBytes_ = (PolicyLimit) j1Var2.build();
                }
                onBuilt();
                return downloadPolicy;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public DownloadPolicy getDefaultInstanceForType() {
                return DownloadPolicy.getDefaultInstance();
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

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                if (this.maxPingTimeMsBuilder_ == null) {
                    this.maxPingTimeMs_ = null;
                } else {
                    this.maxPingTimeMs_ = null;
                    this.maxPingTimeMsBuilder_ = null;
                }
                if (this.maxFileSizeBytesBuilder_ == null) {
                    this.maxFileSizeBytes_ = null;
                } else {
                    this.maxFileSizeBytes_ = null;
                    this.maxFileSizeBytesBuilder_ = null;
                }
                return this;
            }

            public Builder setMaxFileSizeBytes(PolicyLimit.Builder builder) {
                j1 j1Var = this.maxFileSizeBytesBuilder_;
                if (j1Var == null) {
                    this.maxFileSizeBytes_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
                }
                return this;
            }

            public Builder setMaxPingTimeMs(PolicyLimit.Builder builder) {
                j1 j1Var = this.maxPingTimeMsBuilder_;
                if (j1Var == null) {
                    this.maxPingTimeMs_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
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
                if (message instanceof DownloadPolicy) {
                    return mergeFrom((DownloadPolicy) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DownloadPolicy downloadPolicy) {
                if (downloadPolicy == DownloadPolicy.getDefaultInstance()) {
                    return this;
                }
                if (downloadPolicy.hasMaxPingTimeMs()) {
                    mergeMaxPingTimeMs(downloadPolicy.getMaxPingTimeMs());
                }
                if (downloadPolicy.hasMaxFileSizeBytes()) {
                    mergeMaxFileSizeBytes(downloadPolicy.getMaxFileSizeBytes());
                }
                mergeUnknownFields(((GeneratedMessageV3) downloadPolicy).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicy.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicy.access$6000()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    io.bidmachine.protobuf.sdk.AssetCache$DownloadPolicy r3 = (io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicy) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                    io.bidmachine.protobuf.sdk.AssetCache$DownloadPolicy r4 = (io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicy) r4     // Catch: java.lang.Throwable -> L11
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
                throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.protobuf.sdk.AssetCache.DownloadPolicy.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):io.bidmachine.protobuf.sdk.AssetCache$DownloadPolicy$Builder");
            }
        }

        public static Builder newBuilder(DownloadPolicy downloadPolicy) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(downloadPolicy);
        }

        public static DownloadPolicy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DownloadPolicy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private DownloadPolicy(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static DownloadPolicy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DownloadPolicy) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DownloadPolicy parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DownloadPolicy) PARSER.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public DownloadPolicy getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static DownloadPolicy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DownloadPolicy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private DownloadPolicy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static DownloadPolicy parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DownloadPolicy) PARSER.parseFrom(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        public static DownloadPolicy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DownloadPolicy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        private DownloadPolicy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            PolicyLimit.Builder builder;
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
                                PolicyLimit policyLimit = this.maxPingTimeMs_;
                                builder = policyLimit != null ? policyLimit.toBuilder() : null;
                                PolicyLimit policyLimit2 = (PolicyLimit) codedInputStream.readMessage(PolicyLimit.parser(), extensionRegistryLite);
                                this.maxPingTimeMs_ = policyLimit2;
                                if (builder != null) {
                                    builder.mergeFrom(policyLimit2);
                                    this.maxPingTimeMs_ = builder.buildPartial();
                                }
                            } else if (tag != 18) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                PolicyLimit policyLimit3 = this.maxFileSizeBytes_;
                                builder = policyLimit3 != null ? policyLimit3.toBuilder() : null;
                                PolicyLimit policyLimit4 = (PolicyLimit) codedInputStream.readMessage(PolicyLimit.parser(), extensionRegistryLite);
                                this.maxFileSizeBytes_ = policyLimit4;
                                if (builder != null) {
                                    builder.mergeFrom(policyLimit4);
                                    this.maxFileSizeBytes_ = builder.buildPartial();
                                }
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

        public static DownloadPolicy parseFrom(InputStream inputStream) throws IOException {
            return (DownloadPolicy) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DownloadPolicy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DownloadPolicy) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DownloadPolicy parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DownloadPolicy) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DownloadPolicy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DownloadPolicy) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public interface DownloadPolicyOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        PolicyLimit getMaxFileSizeBytes();

        PolicyLimitOrBuilder getMaxFileSizeBytesOrBuilder();

        PolicyLimit getMaxPingTimeMs();

        PolicyLimitOrBuilder getMaxPingTimeMsOrBuilder();

        boolean hasMaxFileSizeBytes();

        boolean hasMaxPingTimeMs();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class EvictionPolicy extends GeneratedMessageV3 implements EvictionPolicyOrBuilder {
        public static final int MAX_DISK_APPLIED_PERCENT_FIELD_NUMBER = 3;
        public static final int MAX_IMAGE_SIZE_BYTES_FIELD_NUMBER = 6;
        public static final int MAX_TTL_SECONDS_FIELD_NUMBER = 4;
        public static final int MAX_VIDEO_SIZE_BYTES_FIELD_NUMBER = 7;
        public static final int MIN_DISK_APPLIED_PERCENT_FIELD_NUMBER = 2;
        public static final int MIN_FREQUENCY_FIELD_NUMBER = 5;
        public static final int SCORE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private double maxDiskAppliedPercent_;
        private PolicyLimit maxImageSizeBytes_;
        private PolicyLimit maxTtlSeconds_;
        private PolicyLimit maxVideoSizeBytes_;
        private byte memoizedIsInitialized;
        private double minDiskAppliedPercent_;
        private PolicyLimit minFrequency_;
        private double score_;
        private static final EvictionPolicy DEFAULT_INSTANCE = new EvictionPolicy();
        private static final a1 PARSER = new b() { // from class: io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicy.1
            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public EvictionPolicy parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new EvictionPolicy(codedInputStream, extensionRegistryLite);
            }
        };

        public static EvictionPolicy getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_EvictionPolicy_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static EvictionPolicy parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EvictionPolicy) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EvictionPolicy parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (EvictionPolicy) PARSER.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EvictionPolicy)) {
                return super.equals(obj);
            }
            EvictionPolicy evictionPolicy = (EvictionPolicy) obj;
            if (Double.doubleToLongBits(getScore()) != Double.doubleToLongBits(evictionPolicy.getScore()) || Double.doubleToLongBits(getMinDiskAppliedPercent()) != Double.doubleToLongBits(evictionPolicy.getMinDiskAppliedPercent()) || Double.doubleToLongBits(getMaxDiskAppliedPercent()) != Double.doubleToLongBits(evictionPolicy.getMaxDiskAppliedPercent()) || hasMaxTtlSeconds() != evictionPolicy.hasMaxTtlSeconds()) {
                return false;
            }
            if ((hasMaxTtlSeconds() && !getMaxTtlSeconds().equals(evictionPolicy.getMaxTtlSeconds())) || hasMinFrequency() != evictionPolicy.hasMinFrequency()) {
                return false;
            }
            if ((hasMinFrequency() && !getMinFrequency().equals(evictionPolicy.getMinFrequency())) || hasMaxImageSizeBytes() != evictionPolicy.hasMaxImageSizeBytes()) {
                return false;
            }
            if ((!hasMaxImageSizeBytes() || getMaxImageSizeBytes().equals(evictionPolicy.getMaxImageSizeBytes())) && hasMaxVideoSizeBytes() == evictionPolicy.hasMaxVideoSizeBytes()) {
                return (!hasMaxVideoSizeBytes() || getMaxVideoSizeBytes().equals(evictionPolicy.getMaxVideoSizeBytes())) && this.unknownFields.equals(evictionPolicy.unknownFields);
            }
            return false;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public double getMaxDiskAppliedPercent() {
            return this.maxDiskAppliedPercent_;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public PolicyLimit getMaxImageSizeBytes() {
            PolicyLimit policyLimit = this.maxImageSizeBytes_;
            return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public PolicyLimitOrBuilder getMaxImageSizeBytesOrBuilder() {
            return getMaxImageSizeBytes();
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public PolicyLimit getMaxTtlSeconds() {
            PolicyLimit policyLimit = this.maxTtlSeconds_;
            return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public PolicyLimitOrBuilder getMaxTtlSecondsOrBuilder() {
            return getMaxTtlSeconds();
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public PolicyLimit getMaxVideoSizeBytes() {
            PolicyLimit policyLimit = this.maxVideoSizeBytes_;
            return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public PolicyLimitOrBuilder getMaxVideoSizeBytesOrBuilder() {
            return getMaxVideoSizeBytes();
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public double getMinDiskAppliedPercent() {
            return this.minDiskAppliedPercent_;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public PolicyLimit getMinFrequency() {
            PolicyLimit policyLimit = this.minFrequency_;
            return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public PolicyLimitOrBuilder getMinFrequencyOrBuilder() {
            return getMinFrequency();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return PARSER;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public double getScore() {
            return this.score_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            double d10 = this.score_;
            int iComputeDoubleSize = d10 != 0.0d ? CodedOutputStream.computeDoubleSize(1, d10) : 0;
            double d11 = this.minDiskAppliedPercent_;
            if (d11 != 0.0d) {
                iComputeDoubleSize += CodedOutputStream.computeDoubleSize(2, d11);
            }
            double d12 = this.maxDiskAppliedPercent_;
            if (d12 != 0.0d) {
                iComputeDoubleSize += CodedOutputStream.computeDoubleSize(3, d12);
            }
            if (this.maxTtlSeconds_ != null) {
                iComputeDoubleSize += CodedOutputStream.computeMessageSize(4, getMaxTtlSeconds());
            }
            if (this.minFrequency_ != null) {
                iComputeDoubleSize += CodedOutputStream.computeMessageSize(5, getMinFrequency());
            }
            if (this.maxImageSizeBytes_ != null) {
                iComputeDoubleSize += CodedOutputStream.computeMessageSize(6, getMaxImageSizeBytes());
            }
            if (this.maxVideoSizeBytes_ != null) {
                iComputeDoubleSize += CodedOutputStream.computeMessageSize(7, getMaxVideoSizeBytes());
            }
            int serializedSize = iComputeDoubleSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public boolean hasMaxImageSizeBytes() {
            return this.maxImageSizeBytes_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public boolean hasMaxTtlSeconds() {
            return this.maxTtlSeconds_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public boolean hasMaxVideoSizeBytes() {
            return this.maxVideoSizeBytes_ != null;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
        public boolean hasMinFrequency() {
            return this.minFrequency_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = ((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashLong(Double.doubleToLongBits(getScore()))) * 37) + 2) * 53) + Internal.hashLong(Double.doubleToLongBits(getMinDiskAppliedPercent()))) * 37) + 3) * 53) + Internal.hashLong(Double.doubleToLongBits(getMaxDiskAppliedPercent()));
            if (hasMaxTtlSeconds()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getMaxTtlSeconds().hashCode();
            }
            if (hasMinFrequency()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + getMinFrequency().hashCode();
            }
            if (hasMaxImageSizeBytes()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + getMaxImageSizeBytes().hashCode();
            }
            if (hasMaxVideoSizeBytes()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getMaxVideoSizeBytes().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_EvictionPolicy_fieldAccessorTable.ensureFieldAccessorsInitialized(EvictionPolicy.class, Builder.class);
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
            return new EvictionPolicy();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            double d10 = this.score_;
            if (d10 != 0.0d) {
                codedOutputStream.writeDouble(1, d10);
            }
            double d11 = this.minDiskAppliedPercent_;
            if (d11 != 0.0d) {
                codedOutputStream.writeDouble(2, d11);
            }
            double d12 = this.maxDiskAppliedPercent_;
            if (d12 != 0.0d) {
                codedOutputStream.writeDouble(3, d12);
            }
            if (this.maxTtlSeconds_ != null) {
                codedOutputStream.writeMessage(4, getMaxTtlSeconds());
            }
            if (this.minFrequency_ != null) {
                codedOutputStream.writeMessage(5, getMinFrequency());
            }
            if (this.maxImageSizeBytes_ != null) {
                codedOutputStream.writeMessage(6, getMaxImageSizeBytes());
            }
            if (this.maxVideoSizeBytes_ != null) {
                codedOutputStream.writeMessage(7, getMaxVideoSizeBytes());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements EvictionPolicyOrBuilder {
            private double maxDiskAppliedPercent_;
            private j1 maxImageSizeBytesBuilder_;
            private PolicyLimit maxImageSizeBytes_;
            private j1 maxTtlSecondsBuilder_;
            private PolicyLimit maxTtlSeconds_;
            private j1 maxVideoSizeBytesBuilder_;
            private PolicyLimit maxVideoSizeBytes_;
            private double minDiskAppliedPercent_;
            private j1 minFrequencyBuilder_;
            private PolicyLimit minFrequency_;
            private double score_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_EvictionPolicy_descriptor;
            }

            private j1 getMaxImageSizeBytesFieldBuilder() {
                if (this.maxImageSizeBytesBuilder_ == null) {
                    this.maxImageSizeBytesBuilder_ = new j1(getMaxImageSizeBytes(), getParentForChildren(), isClean());
                    this.maxImageSizeBytes_ = null;
                }
                return this.maxImageSizeBytesBuilder_;
            }

            private j1 getMaxTtlSecondsFieldBuilder() {
                if (this.maxTtlSecondsBuilder_ == null) {
                    this.maxTtlSecondsBuilder_ = new j1(getMaxTtlSeconds(), getParentForChildren(), isClean());
                    this.maxTtlSeconds_ = null;
                }
                return this.maxTtlSecondsBuilder_;
            }

            private j1 getMaxVideoSizeBytesFieldBuilder() {
                if (this.maxVideoSizeBytesBuilder_ == null) {
                    this.maxVideoSizeBytesBuilder_ = new j1(getMaxVideoSizeBytes(), getParentForChildren(), isClean());
                    this.maxVideoSizeBytes_ = null;
                }
                return this.maxVideoSizeBytesBuilder_;
            }

            private j1 getMinFrequencyFieldBuilder() {
                if (this.minFrequencyBuilder_ == null) {
                    this.minFrequencyBuilder_ = new j1(getMinFrequency(), getParentForChildren(), isClean());
                    this.minFrequency_ = null;
                }
                return this.minFrequencyBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public Builder clearMaxDiskAppliedPercent() {
                this.maxDiskAppliedPercent_ = 0.0d;
                onChanged();
                return this;
            }

            public Builder clearMaxImageSizeBytes() {
                if (this.maxImageSizeBytesBuilder_ == null) {
                    this.maxImageSizeBytes_ = null;
                    onChanged();
                } else {
                    this.maxImageSizeBytes_ = null;
                    this.maxImageSizeBytesBuilder_ = null;
                }
                return this;
            }

            public Builder clearMaxTtlSeconds() {
                if (this.maxTtlSecondsBuilder_ == null) {
                    this.maxTtlSeconds_ = null;
                    onChanged();
                } else {
                    this.maxTtlSeconds_ = null;
                    this.maxTtlSecondsBuilder_ = null;
                }
                return this;
            }

            public Builder clearMaxVideoSizeBytes() {
                if (this.maxVideoSizeBytesBuilder_ == null) {
                    this.maxVideoSizeBytes_ = null;
                    onChanged();
                } else {
                    this.maxVideoSizeBytes_ = null;
                    this.maxVideoSizeBytesBuilder_ = null;
                }
                return this;
            }

            public Builder clearMinDiskAppliedPercent() {
                this.minDiskAppliedPercent_ = 0.0d;
                onChanged();
                return this;
            }

            public Builder clearMinFrequency() {
                if (this.minFrequencyBuilder_ == null) {
                    this.minFrequency_ = null;
                    onChanged();
                } else {
                    this.minFrequency_ = null;
                    this.minFrequencyBuilder_ = null;
                }
                return this;
            }

            public Builder clearScore() {
                this.score_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_EvictionPolicy_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public double getMaxDiskAppliedPercent() {
                return this.maxDiskAppliedPercent_;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public PolicyLimit getMaxImageSizeBytes() {
                j1 j1Var = this.maxImageSizeBytesBuilder_;
                if (j1Var != null) {
                    return (PolicyLimit) j1Var.getMessage();
                }
                PolicyLimit policyLimit = this.maxImageSizeBytes_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            public PolicyLimit.Builder getMaxImageSizeBytesBuilder() {
                onChanged();
                return (PolicyLimit.Builder) getMaxImageSizeBytesFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public PolicyLimitOrBuilder getMaxImageSizeBytesOrBuilder() {
                j1 j1Var = this.maxImageSizeBytesBuilder_;
                if (j1Var != null) {
                    return (PolicyLimitOrBuilder) j1Var.getMessageOrBuilder();
                }
                PolicyLimit policyLimit = this.maxImageSizeBytes_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public PolicyLimit getMaxTtlSeconds() {
                j1 j1Var = this.maxTtlSecondsBuilder_;
                if (j1Var != null) {
                    return (PolicyLimit) j1Var.getMessage();
                }
                PolicyLimit policyLimit = this.maxTtlSeconds_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            public PolicyLimit.Builder getMaxTtlSecondsBuilder() {
                onChanged();
                return (PolicyLimit.Builder) getMaxTtlSecondsFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public PolicyLimitOrBuilder getMaxTtlSecondsOrBuilder() {
                j1 j1Var = this.maxTtlSecondsBuilder_;
                if (j1Var != null) {
                    return (PolicyLimitOrBuilder) j1Var.getMessageOrBuilder();
                }
                PolicyLimit policyLimit = this.maxTtlSeconds_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public PolicyLimit getMaxVideoSizeBytes() {
                j1 j1Var = this.maxVideoSizeBytesBuilder_;
                if (j1Var != null) {
                    return (PolicyLimit) j1Var.getMessage();
                }
                PolicyLimit policyLimit = this.maxVideoSizeBytes_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            public PolicyLimit.Builder getMaxVideoSizeBytesBuilder() {
                onChanged();
                return (PolicyLimit.Builder) getMaxVideoSizeBytesFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public PolicyLimitOrBuilder getMaxVideoSizeBytesOrBuilder() {
                j1 j1Var = this.maxVideoSizeBytesBuilder_;
                if (j1Var != null) {
                    return (PolicyLimitOrBuilder) j1Var.getMessageOrBuilder();
                }
                PolicyLimit policyLimit = this.maxVideoSizeBytes_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public double getMinDiskAppliedPercent() {
                return this.minDiskAppliedPercent_;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public PolicyLimit getMinFrequency() {
                j1 j1Var = this.minFrequencyBuilder_;
                if (j1Var != null) {
                    return (PolicyLimit) j1Var.getMessage();
                }
                PolicyLimit policyLimit = this.minFrequency_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            public PolicyLimit.Builder getMinFrequencyBuilder() {
                onChanged();
                return (PolicyLimit.Builder) getMinFrequencyFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public PolicyLimitOrBuilder getMinFrequencyOrBuilder() {
                j1 j1Var = this.minFrequencyBuilder_;
                if (j1Var != null) {
                    return (PolicyLimitOrBuilder) j1Var.getMessageOrBuilder();
                }
                PolicyLimit policyLimit = this.minFrequency_;
                return policyLimit == null ? PolicyLimit.getDefaultInstance() : policyLimit;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public double getScore() {
                return this.score_;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public boolean hasMaxImageSizeBytes() {
                return (this.maxImageSizeBytesBuilder_ == null && this.maxImageSizeBytes_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public boolean hasMaxTtlSeconds() {
                return (this.maxTtlSecondsBuilder_ == null && this.maxTtlSeconds_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public boolean hasMaxVideoSizeBytes() {
                return (this.maxVideoSizeBytesBuilder_ == null && this.maxVideoSizeBytes_ == null) ? false : true;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicyOrBuilder
            public boolean hasMinFrequency() {
                return (this.minFrequencyBuilder_ == null && this.minFrequency_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_EvictionPolicy_fieldAccessorTable.ensureFieldAccessorsInitialized(EvictionPolicy.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeMaxImageSizeBytes(PolicyLimit policyLimit) {
                j1 j1Var = this.maxImageSizeBytesBuilder_;
                if (j1Var == null) {
                    PolicyLimit policyLimit2 = this.maxImageSizeBytes_;
                    if (policyLimit2 != null) {
                        this.maxImageSizeBytes_ = PolicyLimit.newBuilder(policyLimit2).mergeFrom(policyLimit).buildPartial();
                    } else {
                        this.maxImageSizeBytes_ = policyLimit;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(policyLimit);
                }
                return this;
            }

            public Builder mergeMaxTtlSeconds(PolicyLimit policyLimit) {
                j1 j1Var = this.maxTtlSecondsBuilder_;
                if (j1Var == null) {
                    PolicyLimit policyLimit2 = this.maxTtlSeconds_;
                    if (policyLimit2 != null) {
                        this.maxTtlSeconds_ = PolicyLimit.newBuilder(policyLimit2).mergeFrom(policyLimit).buildPartial();
                    } else {
                        this.maxTtlSeconds_ = policyLimit;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(policyLimit);
                }
                return this;
            }

            public Builder mergeMaxVideoSizeBytes(PolicyLimit policyLimit) {
                j1 j1Var = this.maxVideoSizeBytesBuilder_;
                if (j1Var == null) {
                    PolicyLimit policyLimit2 = this.maxVideoSizeBytes_;
                    if (policyLimit2 != null) {
                        this.maxVideoSizeBytes_ = PolicyLimit.newBuilder(policyLimit2).mergeFrom(policyLimit).buildPartial();
                    } else {
                        this.maxVideoSizeBytes_ = policyLimit;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(policyLimit);
                }
                return this;
            }

            public Builder mergeMinFrequency(PolicyLimit policyLimit) {
                j1 j1Var = this.minFrequencyBuilder_;
                if (j1Var == null) {
                    PolicyLimit policyLimit2 = this.minFrequency_;
                    if (policyLimit2 != null) {
                        this.minFrequency_ = PolicyLimit.newBuilder(policyLimit2).mergeFrom(policyLimit).buildPartial();
                    } else {
                        this.minFrequency_ = policyLimit;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(policyLimit);
                }
                return this;
            }

            public Builder setMaxDiskAppliedPercent(double d10) {
                this.maxDiskAppliedPercent_ = d10;
                onChanged();
                return this;
            }

            public Builder setMaxImageSizeBytes(PolicyLimit policyLimit) {
                j1 j1Var = this.maxImageSizeBytesBuilder_;
                if (j1Var == null) {
                    policyLimit.getClass();
                    this.maxImageSizeBytes_ = policyLimit;
                    onChanged();
                } else {
                    j1Var.setMessage(policyLimit);
                }
                return this;
            }

            public Builder setMaxTtlSeconds(PolicyLimit policyLimit) {
                j1 j1Var = this.maxTtlSecondsBuilder_;
                if (j1Var == null) {
                    policyLimit.getClass();
                    this.maxTtlSeconds_ = policyLimit;
                    onChanged();
                } else {
                    j1Var.setMessage(policyLimit);
                }
                return this;
            }

            public Builder setMaxVideoSizeBytes(PolicyLimit policyLimit) {
                j1 j1Var = this.maxVideoSizeBytesBuilder_;
                if (j1Var == null) {
                    policyLimit.getClass();
                    this.maxVideoSizeBytes_ = policyLimit;
                    onChanged();
                } else {
                    j1Var.setMessage(policyLimit);
                }
                return this;
            }

            public Builder setMinDiskAppliedPercent(double d10) {
                this.minDiskAppliedPercent_ = d10;
                onChanged();
                return this;
            }

            public Builder setMinFrequency(PolicyLimit policyLimit) {
                j1 j1Var = this.minFrequencyBuilder_;
                if (j1Var == null) {
                    policyLimit.getClass();
                    this.minFrequency_ = policyLimit;
                    onChanged();
                } else {
                    j1Var.setMessage(policyLimit);
                }
                return this;
            }

            public Builder setScore(double d10) {
                this.score_ = d10;
                onChanged();
                return this;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public EvictionPolicy build() {
                EvictionPolicy evictionPolicyBuildPartial = buildPartial();
                if (evictionPolicyBuildPartial.isInitialized()) {
                    return evictionPolicyBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) evictionPolicyBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public EvictionPolicy buildPartial() {
                EvictionPolicy evictionPolicy = new EvictionPolicy(this);
                evictionPolicy.score_ = this.score_;
                evictionPolicy.minDiskAppliedPercent_ = this.minDiskAppliedPercent_;
                evictionPolicy.maxDiskAppliedPercent_ = this.maxDiskAppliedPercent_;
                j1 j1Var = this.maxTtlSecondsBuilder_;
                if (j1Var == null) {
                    evictionPolicy.maxTtlSeconds_ = this.maxTtlSeconds_;
                } else {
                    evictionPolicy.maxTtlSeconds_ = (PolicyLimit) j1Var.build();
                }
                j1 j1Var2 = this.minFrequencyBuilder_;
                if (j1Var2 == null) {
                    evictionPolicy.minFrequency_ = this.minFrequency_;
                } else {
                    evictionPolicy.minFrequency_ = (PolicyLimit) j1Var2.build();
                }
                j1 j1Var3 = this.maxImageSizeBytesBuilder_;
                if (j1Var3 == null) {
                    evictionPolicy.maxImageSizeBytes_ = this.maxImageSizeBytes_;
                } else {
                    evictionPolicy.maxImageSizeBytes_ = (PolicyLimit) j1Var3.build();
                }
                j1 j1Var4 = this.maxVideoSizeBytesBuilder_;
                if (j1Var4 == null) {
                    evictionPolicy.maxVideoSizeBytes_ = this.maxVideoSizeBytes_;
                } else {
                    evictionPolicy.maxVideoSizeBytes_ = (PolicyLimit) j1Var4.build();
                }
                onBuilt();
                return evictionPolicy;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public EvictionPolicy getDefaultInstanceForType() {
                return EvictionPolicy.getDefaultInstance();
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

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.score_ = 0.0d;
                this.minDiskAppliedPercent_ = 0.0d;
                this.maxDiskAppliedPercent_ = 0.0d;
                if (this.maxTtlSecondsBuilder_ == null) {
                    this.maxTtlSeconds_ = null;
                } else {
                    this.maxTtlSeconds_ = null;
                    this.maxTtlSecondsBuilder_ = null;
                }
                if (this.minFrequencyBuilder_ == null) {
                    this.minFrequency_ = null;
                } else {
                    this.minFrequency_ = null;
                    this.minFrequencyBuilder_ = null;
                }
                if (this.maxImageSizeBytesBuilder_ == null) {
                    this.maxImageSizeBytes_ = null;
                } else {
                    this.maxImageSizeBytes_ = null;
                    this.maxImageSizeBytesBuilder_ = null;
                }
                if (this.maxVideoSizeBytesBuilder_ == null) {
                    this.maxVideoSizeBytes_ = null;
                } else {
                    this.maxVideoSizeBytes_ = null;
                    this.maxVideoSizeBytesBuilder_ = null;
                }
                return this;
            }

            public Builder setMaxImageSizeBytes(PolicyLimit.Builder builder) {
                j1 j1Var = this.maxImageSizeBytesBuilder_;
                if (j1Var == null) {
                    this.maxImageSizeBytes_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
                }
                return this;
            }

            public Builder setMaxTtlSeconds(PolicyLimit.Builder builder) {
                j1 j1Var = this.maxTtlSecondsBuilder_;
                if (j1Var == null) {
                    this.maxTtlSeconds_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
                }
                return this;
            }

            public Builder setMaxVideoSizeBytes(PolicyLimit.Builder builder) {
                j1 j1Var = this.maxVideoSizeBytesBuilder_;
                if (j1Var == null) {
                    this.maxVideoSizeBytes_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
                }
                return this;
            }

            public Builder setMinFrequency(PolicyLimit.Builder builder) {
                j1 j1Var = this.minFrequencyBuilder_;
                if (j1Var == null) {
                    this.minFrequency_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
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
                if (message instanceof EvictionPolicy) {
                    return mergeFrom((EvictionPolicy) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(EvictionPolicy evictionPolicy) {
                if (evictionPolicy == EvictionPolicy.getDefaultInstance()) {
                    return this;
                }
                if (evictionPolicy.getScore() != 0.0d) {
                    setScore(evictionPolicy.getScore());
                }
                if (evictionPolicy.getMinDiskAppliedPercent() != 0.0d) {
                    setMinDiskAppliedPercent(evictionPolicy.getMinDiskAppliedPercent());
                }
                if (evictionPolicy.getMaxDiskAppliedPercent() != 0.0d) {
                    setMaxDiskAppliedPercent(evictionPolicy.getMaxDiskAppliedPercent());
                }
                if (evictionPolicy.hasMaxTtlSeconds()) {
                    mergeMaxTtlSeconds(evictionPolicy.getMaxTtlSeconds());
                }
                if (evictionPolicy.hasMinFrequency()) {
                    mergeMinFrequency(evictionPolicy.getMinFrequency());
                }
                if (evictionPolicy.hasMaxImageSizeBytes()) {
                    mergeMaxImageSizeBytes(evictionPolicy.getMaxImageSizeBytes());
                }
                if (evictionPolicy.hasMaxVideoSizeBytes()) {
                    mergeMaxVideoSizeBytes(evictionPolicy.getMaxVideoSizeBytes());
                }
                mergeUnknownFields(((GeneratedMessageV3) evictionPolicy).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicy.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicy.access$5100()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    io.bidmachine.protobuf.sdk.AssetCache$EvictionPolicy r3 = (io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicy) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                    io.bidmachine.protobuf.sdk.AssetCache$EvictionPolicy r4 = (io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicy) r4     // Catch: java.lang.Throwable -> L11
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
                throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.protobuf.sdk.AssetCache.EvictionPolicy.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):io.bidmachine.protobuf.sdk.AssetCache$EvictionPolicy$Builder");
            }
        }

        public static Builder newBuilder(EvictionPolicy evictionPolicy) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(evictionPolicy);
        }

        public static EvictionPolicy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (EvictionPolicy) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private EvictionPolicy(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static EvictionPolicy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EvictionPolicy) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static EvictionPolicy parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (EvictionPolicy) PARSER.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public EvictionPolicy getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static EvictionPolicy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (EvictionPolicy) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private EvictionPolicy() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static EvictionPolicy parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (EvictionPolicy) PARSER.parseFrom(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        public static EvictionPolicy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (EvictionPolicy) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        private EvictionPolicy(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            PolicyLimit.Builder builder;
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 9) {
                                this.score_ = codedInputStream.readDouble();
                            } else if (tag == 17) {
                                this.minDiskAppliedPercent_ = codedInputStream.readDouble();
                            } else if (tag != 25) {
                                if (tag == 34) {
                                    PolicyLimit policyLimit = this.maxTtlSeconds_;
                                    builder = policyLimit != null ? policyLimit.toBuilder() : null;
                                    PolicyLimit policyLimit2 = (PolicyLimit) codedInputStream.readMessage(PolicyLimit.parser(), extensionRegistryLite);
                                    this.maxTtlSeconds_ = policyLimit2;
                                    if (builder != null) {
                                        builder.mergeFrom(policyLimit2);
                                        this.maxTtlSeconds_ = builder.buildPartial();
                                    }
                                } else if (tag == 42) {
                                    PolicyLimit policyLimit3 = this.minFrequency_;
                                    builder = policyLimit3 != null ? policyLimit3.toBuilder() : null;
                                    PolicyLimit policyLimit4 = (PolicyLimit) codedInputStream.readMessage(PolicyLimit.parser(), extensionRegistryLite);
                                    this.minFrequency_ = policyLimit4;
                                    if (builder != null) {
                                        builder.mergeFrom(policyLimit4);
                                        this.minFrequency_ = builder.buildPartial();
                                    }
                                } else if (tag == 50) {
                                    PolicyLimit policyLimit5 = this.maxImageSizeBytes_;
                                    builder = policyLimit5 != null ? policyLimit5.toBuilder() : null;
                                    PolicyLimit policyLimit6 = (PolicyLimit) codedInputStream.readMessage(PolicyLimit.parser(), extensionRegistryLite);
                                    this.maxImageSizeBytes_ = policyLimit6;
                                    if (builder != null) {
                                        builder.mergeFrom(policyLimit6);
                                        this.maxImageSizeBytes_ = builder.buildPartial();
                                    }
                                } else if (tag != 58) {
                                    if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                } else {
                                    PolicyLimit policyLimit7 = this.maxVideoSizeBytes_;
                                    builder = policyLimit7 != null ? policyLimit7.toBuilder() : null;
                                    PolicyLimit policyLimit8 = (PolicyLimit) codedInputStream.readMessage(PolicyLimit.parser(), extensionRegistryLite);
                                    this.maxVideoSizeBytes_ = policyLimit8;
                                    if (builder != null) {
                                        builder.mergeFrom(policyLimit8);
                                        this.maxVideoSizeBytes_ = builder.buildPartial();
                                    }
                                }
                            } else {
                                this.maxDiskAppliedPercent_ = codedInputStream.readDouble();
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

        public static EvictionPolicy parseFrom(InputStream inputStream) throws IOException {
            return (EvictionPolicy) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static EvictionPolicy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EvictionPolicy) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static EvictionPolicy parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (EvictionPolicy) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static EvictionPolicy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EvictionPolicy) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public interface EvictionPolicyOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        double getMaxDiskAppliedPercent();

        PolicyLimit getMaxImageSizeBytes();

        PolicyLimitOrBuilder getMaxImageSizeBytesOrBuilder();

        PolicyLimit getMaxTtlSeconds();

        PolicyLimitOrBuilder getMaxTtlSecondsOrBuilder();

        PolicyLimit getMaxVideoSizeBytes();

        PolicyLimitOrBuilder getMaxVideoSizeBytesOrBuilder();

        double getMinDiskAppliedPercent();

        PolicyLimit getMinFrequency();

        PolicyLimitOrBuilder getMinFrequencyOrBuilder();

        double getScore();

        boolean hasMaxImageSizeBytes();

        boolean hasMaxTtlSeconds();

        boolean hasMaxVideoSizeBytes();

        boolean hasMinFrequency();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class PolicyConfiguration extends GeneratedMessageV3 implements PolicyConfigurationOrBuilder {
        public static final int DOWNLOAD_POLICY_FIELD_NUMBER = 1;
        public static final int EVICTION_POLICIES_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private DownloadPolicy downloadPolicy_;
        private List<EvictionPolicy> evictionPolicies_;
        private byte memoizedIsInitialized;
        private static final PolicyConfiguration DEFAULT_INSTANCE = new PolicyConfiguration();
        private static final a1 PARSER = new b() { // from class: io.bidmachine.protobuf.sdk.AssetCache.PolicyConfiguration.1
            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public PolicyConfiguration parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new PolicyConfiguration(codedInputStream, extensionRegistryLite);
            }
        };

        public static PolicyConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyConfiguration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static PolicyConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PolicyConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static PolicyConfiguration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PolicyConfiguration) PARSER.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PolicyConfiguration)) {
                return super.equals(obj);
            }
            PolicyConfiguration policyConfiguration = (PolicyConfiguration) obj;
            if (hasDownloadPolicy() != policyConfiguration.hasDownloadPolicy()) {
                return false;
            }
            return (!hasDownloadPolicy() || getDownloadPolicy().equals(policyConfiguration.getDownloadPolicy())) && getEvictionPoliciesList().equals(policyConfiguration.getEvictionPoliciesList()) && this.unknownFields.equals(policyConfiguration.unknownFields);
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
        public DownloadPolicy getDownloadPolicy() {
            DownloadPolicy downloadPolicy = this.downloadPolicy_;
            return downloadPolicy == null ? DownloadPolicy.getDefaultInstance() : downloadPolicy;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
        public DownloadPolicyOrBuilder getDownloadPolicyOrBuilder() {
            return getDownloadPolicy();
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
        public EvictionPolicy getEvictionPolicies(int i10) {
            return this.evictionPolicies_.get(i10);
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
        public int getEvictionPoliciesCount() {
            return this.evictionPolicies_.size();
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
        public List<EvictionPolicy> getEvictionPoliciesList() {
            return this.evictionPolicies_;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
        public EvictionPolicyOrBuilder getEvictionPoliciesOrBuilder(int i10) {
            return this.evictionPolicies_.get(i10);
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
        public List<? extends EvictionPolicyOrBuilder> getEvictionPoliciesOrBuilderList() {
            return this.evictionPolicies_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeMessageSize = this.downloadPolicy_ != null ? CodedOutputStream.computeMessageSize(1, getDownloadPolicy()) : 0;
            for (int i11 = 0; i11 < this.evictionPolicies_.size(); i11++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.evictionPolicies_.get(i11));
            }
            int serializedSize = iComputeMessageSize + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
        public boolean hasDownloadPolicy() {
            return this.downloadPolicy_ != null;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDownloadPolicy()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDownloadPolicy().hashCode();
            }
            if (getEvictionPoliciesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getEvictionPoliciesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(PolicyConfiguration.class, Builder.class);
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
            return new PolicyConfiguration();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.downloadPolicy_ != null) {
                codedOutputStream.writeMessage(1, getDownloadPolicy());
            }
            for (int i10 = 0; i10 < this.evictionPolicies_.size(); i10++) {
                codedOutputStream.writeMessage(2, this.evictionPolicies_.get(i10));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements PolicyConfigurationOrBuilder {
            private int bitField0_;
            private j1 downloadPolicyBuilder_;
            private DownloadPolicy downloadPolicy_;
            private f1 evictionPoliciesBuilder_;
            private List<EvictionPolicy> evictionPolicies_;

            private void ensureEvictionPoliciesIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.evictionPolicies_ = new ArrayList(this.evictionPolicies_);
                    this.bitField0_ |= 1;
                }
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyConfiguration_descriptor;
            }

            private j1 getDownloadPolicyFieldBuilder() {
                if (this.downloadPolicyBuilder_ == null) {
                    this.downloadPolicyBuilder_ = new j1(getDownloadPolicy(), getParentForChildren(), isClean());
                    this.downloadPolicy_ = null;
                }
                return this.downloadPolicyBuilder_;
            }

            private f1 getEvictionPoliciesFieldBuilder() {
                if (this.evictionPoliciesBuilder_ == null) {
                    this.evictionPoliciesBuilder_ = new f1(this.evictionPolicies_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.evictionPolicies_ = null;
                }
                return this.evictionPoliciesBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getEvictionPoliciesFieldBuilder();
                }
            }

            public Builder addAllEvictionPolicies(Iterable<? extends EvictionPolicy> iterable) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    ensureEvictionPoliciesIsMutable();
                    a.AbstractC0274a.addAll((Iterable) iterable, (List) this.evictionPolicies_);
                    onChanged();
                } else {
                    f1Var.addAllMessages(iterable);
                }
                return this;
            }

            public Builder addEvictionPolicies(EvictionPolicy evictionPolicy) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    evictionPolicy.getClass();
                    ensureEvictionPoliciesIsMutable();
                    this.evictionPolicies_.add(evictionPolicy);
                    onChanged();
                } else {
                    f1Var.addMessage(evictionPolicy);
                }
                return this;
            }

            public EvictionPolicy.Builder addEvictionPoliciesBuilder() {
                return (EvictionPolicy.Builder) getEvictionPoliciesFieldBuilder().addBuilder(EvictionPolicy.getDefaultInstance());
            }

            public Builder clearDownloadPolicy() {
                if (this.downloadPolicyBuilder_ == null) {
                    this.downloadPolicy_ = null;
                    onChanged();
                } else {
                    this.downloadPolicy_ = null;
                    this.downloadPolicyBuilder_ = null;
                }
                return this;
            }

            public Builder clearEvictionPolicies() {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    this.evictionPolicies_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                    onChanged();
                } else {
                    f1Var.clear();
                }
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyConfiguration_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
            public DownloadPolicy getDownloadPolicy() {
                j1 j1Var = this.downloadPolicyBuilder_;
                if (j1Var != null) {
                    return (DownloadPolicy) j1Var.getMessage();
                }
                DownloadPolicy downloadPolicy = this.downloadPolicy_;
                return downloadPolicy == null ? DownloadPolicy.getDefaultInstance() : downloadPolicy;
            }

            public DownloadPolicy.Builder getDownloadPolicyBuilder() {
                onChanged();
                return (DownloadPolicy.Builder) getDownloadPolicyFieldBuilder().getBuilder();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
            public DownloadPolicyOrBuilder getDownloadPolicyOrBuilder() {
                j1 j1Var = this.downloadPolicyBuilder_;
                if (j1Var != null) {
                    return (DownloadPolicyOrBuilder) j1Var.getMessageOrBuilder();
                }
                DownloadPolicy downloadPolicy = this.downloadPolicy_;
                return downloadPolicy == null ? DownloadPolicy.getDefaultInstance() : downloadPolicy;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
            public EvictionPolicy getEvictionPolicies(int i10) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                return f1Var == null ? this.evictionPolicies_.get(i10) : (EvictionPolicy) f1Var.getMessage(i10);
            }

            public EvictionPolicy.Builder getEvictionPoliciesBuilder(int i10) {
                return (EvictionPolicy.Builder) getEvictionPoliciesFieldBuilder().getBuilder(i10);
            }

            public List<EvictionPolicy.Builder> getEvictionPoliciesBuilderList() {
                return getEvictionPoliciesFieldBuilder().getBuilderList();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
            public int getEvictionPoliciesCount() {
                f1 f1Var = this.evictionPoliciesBuilder_;
                return f1Var == null ? this.evictionPolicies_.size() : f1Var.getCount();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
            public List<EvictionPolicy> getEvictionPoliciesList() {
                f1 f1Var = this.evictionPoliciesBuilder_;
                return f1Var == null ? Collections.unmodifiableList(this.evictionPolicies_) : f1Var.getMessageList();
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
            public EvictionPolicyOrBuilder getEvictionPoliciesOrBuilder(int i10) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                return f1Var == null ? this.evictionPolicies_.get(i10) : (EvictionPolicyOrBuilder) f1Var.getMessageOrBuilder(i10);
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
            public List<? extends EvictionPolicyOrBuilder> getEvictionPoliciesOrBuilderList() {
                f1 f1Var = this.evictionPoliciesBuilder_;
                return f1Var != null ? f1Var.getMessageOrBuilderList() : Collections.unmodifiableList(this.evictionPolicies_);
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyConfigurationOrBuilder
            public boolean hasDownloadPolicy() {
                return (this.downloadPolicyBuilder_ == null && this.downloadPolicy_ == null) ? false : true;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyConfiguration_fieldAccessorTable.ensureFieldAccessorsInitialized(PolicyConfiguration.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeDownloadPolicy(DownloadPolicy downloadPolicy) {
                j1 j1Var = this.downloadPolicyBuilder_;
                if (j1Var == null) {
                    DownloadPolicy downloadPolicy2 = this.downloadPolicy_;
                    if (downloadPolicy2 != null) {
                        this.downloadPolicy_ = DownloadPolicy.newBuilder(downloadPolicy2).mergeFrom(downloadPolicy).buildPartial();
                    } else {
                        this.downloadPolicy_ = downloadPolicy;
                    }
                    onChanged();
                } else {
                    j1Var.mergeFrom(downloadPolicy);
                }
                return this;
            }

            public Builder removeEvictionPolicies(int i10) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    ensureEvictionPoliciesIsMutable();
                    this.evictionPolicies_.remove(i10);
                    onChanged();
                } else {
                    f1Var.remove(i10);
                }
                return this;
            }

            public Builder setDownloadPolicy(DownloadPolicy downloadPolicy) {
                j1 j1Var = this.downloadPolicyBuilder_;
                if (j1Var == null) {
                    downloadPolicy.getClass();
                    this.downloadPolicy_ = downloadPolicy;
                    onChanged();
                } else {
                    j1Var.setMessage(downloadPolicy);
                }
                return this;
            }

            public Builder setEvictionPolicies(int i10, EvictionPolicy evictionPolicy) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    evictionPolicy.getClass();
                    ensureEvictionPoliciesIsMutable();
                    this.evictionPolicies_.set(i10, evictionPolicy);
                    onChanged();
                } else {
                    f1Var.setMessage(i10, evictionPolicy);
                }
                return this;
            }

            private Builder() {
                this.evictionPolicies_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public PolicyConfiguration build() {
                PolicyConfiguration policyConfigurationBuildPartial = buildPartial();
                if (policyConfigurationBuildPartial.isInitialized()) {
                    return policyConfigurationBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) policyConfigurationBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public PolicyConfiguration buildPartial() {
                PolicyConfiguration policyConfiguration = new PolicyConfiguration(this);
                j1 j1Var = this.downloadPolicyBuilder_;
                if (j1Var == null) {
                    policyConfiguration.downloadPolicy_ = this.downloadPolicy_;
                } else {
                    policyConfiguration.downloadPolicy_ = (DownloadPolicy) j1Var.build();
                }
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var != null) {
                    policyConfiguration.evictionPolicies_ = f1Var.build();
                } else {
                    if ((this.bitField0_ & 1) != 0) {
                        this.evictionPolicies_ = Collections.unmodifiableList(this.evictionPolicies_);
                        this.bitField0_ &= -2;
                    }
                    policyConfiguration.evictionPolicies_ = this.evictionPolicies_;
                }
                onBuilt();
                return policyConfiguration;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public PolicyConfiguration getDefaultInstanceForType() {
                return PolicyConfiguration.getDefaultInstance();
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

            public EvictionPolicy.Builder addEvictionPoliciesBuilder(int i10) {
                return (EvictionPolicy.Builder) getEvictionPoliciesFieldBuilder().addBuilder(i10, EvictionPolicy.getDefaultInstance());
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
                if (this.downloadPolicyBuilder_ == null) {
                    this.downloadPolicy_ = null;
                } else {
                    this.downloadPolicy_ = null;
                    this.downloadPolicyBuilder_ = null;
                }
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    this.evictionPolicies_ = Collections.emptyList();
                    this.bitField0_ &= -2;
                } else {
                    f1Var.clear();
                }
                return this;
            }

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                this.evictionPolicies_ = Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            public Builder setDownloadPolicy(DownloadPolicy.Builder builder) {
                j1 j1Var = this.downloadPolicyBuilder_;
                if (j1Var == null) {
                    this.downloadPolicy_ = builder.build();
                    onChanged();
                } else {
                    j1Var.setMessage(builder.build());
                }
                return this;
            }

            public Builder addEvictionPolicies(int i10, EvictionPolicy evictionPolicy) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    evictionPolicy.getClass();
                    ensureEvictionPoliciesIsMutable();
                    this.evictionPolicies_.add(i10, evictionPolicy);
                    onChanged();
                } else {
                    f1Var.addMessage(i10, evictionPolicy);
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
                if (message instanceof PolicyConfiguration) {
                    return mergeFrom((PolicyConfiguration) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder setEvictionPolicies(int i10, EvictionPolicy.Builder builder) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    ensureEvictionPoliciesIsMutable();
                    this.evictionPolicies_.set(i10, builder.build());
                    onChanged();
                } else {
                    f1Var.setMessage(i10, builder.build());
                }
                return this;
            }

            public Builder mergeFrom(PolicyConfiguration policyConfiguration) {
                if (policyConfiguration == PolicyConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (policyConfiguration.hasDownloadPolicy()) {
                    mergeDownloadPolicy(policyConfiguration.getDownloadPolicy());
                }
                if (this.evictionPoliciesBuilder_ == null) {
                    if (!policyConfiguration.evictionPolicies_.isEmpty()) {
                        if (this.evictionPolicies_.isEmpty()) {
                            this.evictionPolicies_ = policyConfiguration.evictionPolicies_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureEvictionPoliciesIsMutable();
                            this.evictionPolicies_.addAll(policyConfiguration.evictionPolicies_);
                        }
                        onChanged();
                    }
                } else if (!policyConfiguration.evictionPolicies_.isEmpty()) {
                    if (!this.evictionPoliciesBuilder_.isEmpty()) {
                        this.evictionPoliciesBuilder_.addAllMessages(policyConfiguration.evictionPolicies_);
                    } else {
                        this.evictionPoliciesBuilder_.dispose();
                        this.evictionPoliciesBuilder_ = null;
                        this.evictionPolicies_ = policyConfiguration.evictionPolicies_;
                        this.bitField0_ &= -2;
                        this.evictionPoliciesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getEvictionPoliciesFieldBuilder() : null;
                    }
                }
                mergeUnknownFields(((GeneratedMessageV3) policyConfiguration).unknownFields);
                onChanged();
                return this;
            }

            public Builder addEvictionPolicies(EvictionPolicy.Builder builder) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    ensureEvictionPoliciesIsMutable();
                    this.evictionPolicies_.add(builder.build());
                    onChanged();
                } else {
                    f1Var.addMessage(builder.build());
                }
                return this;
            }

            public Builder addEvictionPolicies(int i10, EvictionPolicy.Builder builder) {
                f1 f1Var = this.evictionPoliciesBuilder_;
                if (f1Var == null) {
                    ensureEvictionPoliciesIsMutable();
                    this.evictionPolicies_.add(i10, builder.build());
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
            public io.bidmachine.protobuf.sdk.AssetCache.PolicyConfiguration.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = io.bidmachine.protobuf.sdk.AssetCache.PolicyConfiguration.access$3700()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    io.bidmachine.protobuf.sdk.AssetCache$PolicyConfiguration r3 = (io.bidmachine.protobuf.sdk.AssetCache.PolicyConfiguration) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                    io.bidmachine.protobuf.sdk.AssetCache$PolicyConfiguration r4 = (io.bidmachine.protobuf.sdk.AssetCache.PolicyConfiguration) r4     // Catch: java.lang.Throwable -> L11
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
                throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.protobuf.sdk.AssetCache.PolicyConfiguration.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):io.bidmachine.protobuf.sdk.AssetCache$PolicyConfiguration$Builder");
            }
        }

        public static Builder newBuilder(PolicyConfiguration policyConfiguration) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(policyConfiguration);
        }

        public static PolicyConfiguration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PolicyConfiguration) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private PolicyConfiguration(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static PolicyConfiguration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PolicyConfiguration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PolicyConfiguration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PolicyConfiguration) PARSER.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public PolicyConfiguration getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static PolicyConfiguration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PolicyConfiguration) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private PolicyConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
            this.evictionPolicies_ = Collections.emptyList();
        }

        public static PolicyConfiguration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PolicyConfiguration) PARSER.parseFrom(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        public static PolicyConfiguration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PolicyConfiguration) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static PolicyConfiguration parseFrom(InputStream inputStream) throws IOException {
            return (PolicyConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        private PolicyConfiguration(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
            boolean z10 = false;
            boolean z11 = false;
            while (!z10) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                DownloadPolicy downloadPolicy = this.downloadPolicy_;
                                DownloadPolicy.Builder builder = downloadPolicy != null ? downloadPolicy.toBuilder() : null;
                                DownloadPolicy downloadPolicy2 = (DownloadPolicy) codedInputStream.readMessage(DownloadPolicy.parser(), extensionRegistryLite);
                                this.downloadPolicy_ = downloadPolicy2;
                                if (builder != null) {
                                    builder.mergeFrom(downloadPolicy2);
                                    this.downloadPolicy_ = builder.buildPartial();
                                }
                            } else if (tag != 18) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                if (!z11) {
                                    this.evictionPolicies_ = new ArrayList();
                                    z11 = true;
                                }
                                this.evictionPolicies_.add((EvictionPolicy) codedInputStream.readMessage(EvictionPolicy.parser(), extensionRegistryLite));
                            }
                        }
                        z10 = true;
                    } catch (InvalidProtocolBufferException e10) {
                        throw e10.setUnfinishedMessage(this);
                    } catch (IOException e11) {
                        throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    if (z11) {
                        this.evictionPolicies_ = Collections.unmodifiableList(this.evictionPolicies_);
                    }
                    this.unknownFields = bVarNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z11) {
                this.evictionPolicies_ = Collections.unmodifiableList(this.evictionPolicies_);
            }
            this.unknownFields = bVarNewBuilder.build();
            makeExtensionsImmutable();
        }

        public static PolicyConfiguration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PolicyConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PolicyConfiguration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PolicyConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static PolicyConfiguration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PolicyConfiguration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PolicyConfigurationOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        DownloadPolicy getDownloadPolicy();

        DownloadPolicyOrBuilder getDownloadPolicyOrBuilder();

        EvictionPolicy getEvictionPolicies(int i10);

        int getEvictionPoliciesCount();

        List<EvictionPolicy> getEvictionPoliciesList();

        EvictionPolicyOrBuilder getEvictionPoliciesOrBuilder(int i10);

        List<? extends EvictionPolicyOrBuilder> getEvictionPoliciesOrBuilderList();

        boolean hasDownloadPolicy();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class PolicyLimit extends GeneratedMessageV3 implements PolicyLimitOrBuilder {
        private static final PolicyLimit DEFAULT_INSTANCE = new PolicyLimit();
        private static final a1 PARSER = new b() { // from class: io.bidmachine.protobuf.sdk.AssetCache.PolicyLimit.1
            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public PolicyLimit parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new PolicyLimit(codedInputStream, extensionRegistryLite);
            }
        };
        public static final int THRESHOLD_FIELD_NUMBER = 1;
        public static final int WEIGHT_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private long threshold_;
        private double weight_;

        public static PolicyLimit getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyLimit_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static PolicyLimit parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PolicyLimit) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static PolicyLimit parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PolicyLimit) PARSER.parseFrom(byteBuffer);
        }

        public static a1 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PolicyLimit)) {
                return super.equals(obj);
            }
            PolicyLimit policyLimit = (PolicyLimit) obj;
            return getThreshold() == policyLimit.getThreshold() && Double.doubleToLongBits(getWeight()) == Double.doubleToLongBits(policyLimit.getWeight()) && this.unknownFields.equals(policyLimit.unknownFields);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public a1 getParserForType() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            long j10 = this.threshold_;
            int iComputeInt64Size = j10 != 0 ? CodedOutputStream.computeInt64Size(1, j10) : 0;
            double d10 = this.weight_;
            if (d10 != 0.0d) {
                iComputeInt64Size += CodedOutputStream.computeDoubleSize(2, d10);
            }
            int serializedSize = iComputeInt64Size + this.unknownFields.getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyLimitOrBuilder
        public long getThreshold() {
            return this.threshold_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyLimitOrBuilder
        public double getWeight() {
            return this.weight_;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + Internal.hashLong(getThreshold())) * 37) + 2) * 53) + Internal.hashLong(Double.doubleToLongBits(getWeight()))) * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyLimit_fieldAccessorTable.ensureFieldAccessorsInitialized(PolicyLimit.class, Builder.class);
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
            return new PolicyLimit();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            long j10 = this.threshold_;
            if (j10 != 0) {
                codedOutputStream.writeInt64(1, j10);
            }
            double d10 = this.weight_;
            if (d10 != 0.0d) {
                codedOutputStream.writeDouble(2, d10);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }

        public static final class Builder extends GeneratedMessageV3.b implements PolicyLimitOrBuilder {
            private long threshold_;
            private double weight_;

            public static final Descriptors.Descriptor getDescriptor() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyLimit_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public Builder clearThreshold() {
                this.threshold_ = 0L;
                onChanged();
                return this;
            }

            public Builder clearWeight() {
                this.weight_ = 0.0d;
                onChanged();
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyLimit_descriptor;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyLimitOrBuilder
            public long getThreshold() {
                return this.threshold_;
            }

            @Override // io.bidmachine.protobuf.sdk.AssetCache.PolicyLimitOrBuilder
            public double getWeight() {
                return this.weight_;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b
            protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
                return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_PolicyLimit_fieldAccessorTable.ensureFieldAccessorsInitialized(PolicyLimit.class, Builder.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setThreshold(long j10) {
                this.threshold_ = j10;
                onChanged();
                return this;
            }

            public Builder setWeight(double d10) {
                this.weight_ = d10;
                onChanged();
                return this;
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public PolicyLimit build() {
                PolicyLimit policyLimitBuildPartial = buildPartial();
                if (policyLimitBuildPartial.isInitialized()) {
                    return policyLimitBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) policyLimitBuildPartial);
            }

            @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public PolicyLimit buildPartial() {
                PolicyLimit policyLimit = new PolicyLimit(this);
                policyLimit.threshold_ = this.threshold_;
                policyLimit.weight_ = this.weight_;
                onBuilt();
                return policyLimit;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
            public PolicyLimit getDefaultInstanceForType() {
                return PolicyLimit.getDefaultInstance();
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

            private Builder(GeneratedMessageV3.c cVar) {
                super(cVar);
                maybeForceBuilderInitialization();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            public Builder clear() {
                super.clear();
                this.threshold_ = 0L;
                this.weight_ = 0.0d;
                return this;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
            /* JADX INFO: renamed from: clone */
            public Builder mo4615clone() {
                return (Builder) super.mo4615clone();
            }

            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof PolicyLimit) {
                    return mergeFrom((PolicyLimit) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(PolicyLimit policyLimit) {
                if (policyLimit == PolicyLimit.getDefaultInstance()) {
                    return this;
                }
                if (policyLimit.getThreshold() != 0) {
                    setThreshold(policyLimit.getThreshold());
                }
                if (policyLimit.getWeight() != 0.0d) {
                    setWeight(policyLimit.getWeight());
                }
                mergeUnknownFields(((GeneratedMessageV3) policyLimit).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
            @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public io.bidmachine.protobuf.sdk.AssetCache.PolicyLimit.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    com.explorestack.protobuf.a1 r1 = io.bidmachine.protobuf.sdk.AssetCache.PolicyLimit.access$6900()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                    io.bidmachine.protobuf.sdk.AssetCache$PolicyLimit r3 = (io.bidmachine.protobuf.sdk.AssetCache.PolicyLimit) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                    io.bidmachine.protobuf.sdk.AssetCache$PolicyLimit r4 = (io.bidmachine.protobuf.sdk.AssetCache.PolicyLimit) r4     // Catch: java.lang.Throwable -> L11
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
                throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.protobuf.sdk.AssetCache.PolicyLimit.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):io.bidmachine.protobuf.sdk.AssetCache$PolicyLimit$Builder");
            }
        }

        public static Builder newBuilder(PolicyLimit policyLimit) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(policyLimit);
        }

        public static PolicyLimit parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PolicyLimit) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        private PolicyLimit(GeneratedMessageV3.b bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static PolicyLimit parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PolicyLimit) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PolicyLimit parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PolicyLimit) PARSER.parseFrom(byteString);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public PolicyLimit getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static PolicyLimit parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PolicyLimit) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private PolicyLimit() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static PolicyLimit parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PolicyLimit) PARSER.parseFrom(bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
            return new Builder(cVar);
        }

        public static PolicyLimit parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PolicyLimit) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        private PolicyLimit(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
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
                                this.threshold_ = codedInputStream.readInt64();
                            } else if (tag != 17) {
                                if (!parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.weight_ = codedInputStream.readDouble();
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

        public static PolicyLimit parseFrom(InputStream inputStream) throws IOException {
            return (PolicyLimit) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static PolicyLimit parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PolicyLimit) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PolicyLimit parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PolicyLimit) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static PolicyLimit parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PolicyLimit) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    public interface PolicyLimitOrBuilder extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        long getThreshold();

        double getWeight();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static AssetCache getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static AssetCache parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AssetCache) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AssetCache parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (AssetCache) PARSER.parseFrom(byteBuffer);
    }

    public static a1 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return !(obj instanceof AssetCache) ? super.equals(obj) : this.unknownFields.equals(((AssetCache) obj).unknownFields);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int serializedSize = this.unknownFields.getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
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
        int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
        return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_fieldAccessorTable.ensureFieldAccessorsInitialized(AssetCache.class, Builder.class);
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
        return new AssetCache();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        this.unknownFields.writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.b implements AssetCacheOrBuilder {
        public static final Descriptors.Descriptor getDescriptor() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_descriptor;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b
        protected GeneratedMessageV3.f internalGetFieldAccessorTable() {
            return CacheProto.internal_static_bidmachine_protobuf_sdk_cache_AssetCache_fieldAccessorTable.ensureFieldAccessorsInitialized(AssetCache.class, Builder.class);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public AssetCache build() {
            AssetCache assetCacheBuildPartial = buildPartial();
            if (assetCacheBuildPartial.isInitialized()) {
                return assetCacheBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) assetCacheBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public AssetCache buildPartial() {
            AssetCache assetCache = new AssetCache(this);
            onBuilt();
            return assetCache;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public AssetCache getDefaultInstanceForType() {
            return AssetCache.getDefaultInstance();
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

        private Builder(GeneratedMessageV3.c cVar) {
            super(cVar);
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            return this;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
        /* JADX INFO: renamed from: clone */
        public Builder mo4615clone() {
            return (Builder) super.mo4615clone();
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof AssetCache) {
                return mergeFrom((AssetCache) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(AssetCache assetCache) {
            if (assetCache == AssetCache.getDefaultInstance()) {
                return this;
            }
            mergeUnknownFields(((GeneratedMessageV3) assetCache).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public io.bidmachine.protobuf.sdk.AssetCache.Builder mergeFrom(com.explorestack.protobuf.CodedInputStream r3, com.explorestack.protobuf.ExtensionRegistryLite r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                com.explorestack.protobuf.a1 r1 = io.bidmachine.protobuf.sdk.AssetCache.access$7600()     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
                io.bidmachine.protobuf.sdk.AssetCache r3 = (io.bidmachine.protobuf.sdk.AssetCache) r3     // Catch: java.lang.Throwable -> L11 com.explorestack.protobuf.InvalidProtocolBufferException -> L13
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
                io.bidmachine.protobuf.sdk.AssetCache r4 = (io.bidmachine.protobuf.sdk.AssetCache) r4     // Catch: java.lang.Throwable -> L11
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
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.protobuf.sdk.AssetCache.Builder.mergeFrom(com.explorestack.protobuf.CodedInputStream, com.explorestack.protobuf.ExtensionRegistryLite):io.bidmachine.protobuf.sdk.AssetCache$Builder");
        }
    }

    public static Builder newBuilder(AssetCache assetCache) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(assetCache);
    }

    public static AssetCache parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AssetCache) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    private AssetCache(GeneratedMessageV3.b bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static AssetCache parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AssetCache) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AssetCache parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (AssetCache) PARSER.parseFrom(byteString);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public AssetCache getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static AssetCache parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AssetCache) PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private AssetCache() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static AssetCache parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (AssetCache) PARSER.parseFrom(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.c cVar) {
        return new Builder(cVar);
    }

    public static AssetCache parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AssetCache) PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private AssetCache(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.b bVarNewBuilder = UnknownFieldSet.newBuilder();
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int tag = codedInputStream.readTag();
                    if (tag == 0 || !parseUnknownField(codedInputStream, bVarNewBuilder, extensionRegistryLite, tag)) {
                        z10 = true;
                    }
                } catch (InvalidProtocolBufferException e10) {
                    throw e10.setUnfinishedMessage(this);
                } catch (IOException e11) {
                    throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
                }
            } finally {
                this.unknownFields = bVarNewBuilder.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static AssetCache parseFrom(InputStream inputStream) throws IOException {
        return (AssetCache) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static AssetCache parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AssetCache) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AssetCache parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (AssetCache) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static AssetCache parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AssetCache) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
