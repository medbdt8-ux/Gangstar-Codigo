package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.DynamicMessage;
import com.explorestack.protobuf.FieldSet;
import com.explorestack.protobuf.GeneratedMessage;
import com.explorestack.protobuf.GeneratedMessageLite;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.MessageReflection;
import com.explorestack.protobuf.UnknownFieldSet;
import com.explorestack.protobuf.WireFormat;
import com.explorestack.protobuf.b0;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class GeneratedMessageV3 extends AbstractMessage implements Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected UnknownFieldSet unknownFields;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractMessage.BuilderParent f14228a;

        a(AbstractMessage.BuilderParent builderParent) {
            this.f14228a = builderParent;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
        public void markDirty() {
            this.f14228a.markDirty();
        }
    }

    public static abstract class b extends AbstractMessage.Builder {
        private c builderParent;
        private boolean isClean;
        private com.explorestack.protobuf.GeneratedMessageV3$b.a meAsParent;
        private UnknownFieldSet unknownFields;

        private class a implements c {
            private a() {
            }

            @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
            public void markDirty() {
                b.this.onChanged();
            }

            /* synthetic */ a(b bVar, a aVar) {
                this();
            }
        }

        protected b() {
            this(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map c() {
            TreeMap treeMap = new TreeMap();
            List<Descriptors.FieldDescriptor> fields = internalGetFieldAccessorTable().f14232a.getFields();
            int fieldCount = 0;
            while (fieldCount < fields.size()) {
                Descriptors.FieldDescriptor oneofFieldDescriptor = fields.get(fieldCount);
                Descriptors.OneofDescriptor containingOneof = oneofFieldDescriptor.getContainingOneof();
                if (containingOneof != null) {
                    fieldCount += containingOneof.getFieldCount() - 1;
                    if (hasOneof(containingOneof)) {
                        oneofFieldDescriptor = getOneofFieldDescriptor(containingOneof);
                        treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                    }
                } else if (oneofFieldDescriptor.isRepeated()) {
                    List list = (List) getField(oneofFieldDescriptor);
                    if (!list.isEmpty()) {
                        treeMap.put(oneofFieldDescriptor, list);
                    }
                } else if (hasField(oneofFieldDescriptor)) {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                }
                fieldCount++;
            }
            return treeMap;
        }

        private b d(UnknownFieldSet unknownFieldSet) {
            this.unknownFields = unknownFieldSet;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        void dispose() {
            this.builderParent = null;
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            return Collections.unmodifiableMap(c());
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public abstract /* synthetic */ MessageLite getDefaultInstanceForType();

        public Descriptors.Descriptor getDescriptorForType() {
            return internalGetFieldAccessorTable().f14232a;
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            Object obj = internalGetFieldAccessorTable().d(fieldDescriptor).get(this);
            return fieldDescriptor.isRepeated() ? Collections.unmodifiableList((List) obj) : obj;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor) {
            return internalGetFieldAccessorTable().d(fieldDescriptor).getBuilder(this);
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
            return internalGetFieldAccessorTable().e(oneofDescriptor).get(this);
        }

        protected c getParentForChildren() {
            if (this.meAsParent == null) {
                this.meAsParent = new a(this, null);
            }
            return this.meAsParent;
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
            return internalGetFieldAccessorTable().d(fieldDescriptor).getRepeated(this, i10);
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
            return internalGetFieldAccessorTable().d(fieldDescriptor).getRepeatedBuilder(this, i10);
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
            return internalGetFieldAccessorTable().d(fieldDescriptor).getRepeatedCount(this);
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            return internalGetFieldAccessorTable().d(fieldDescriptor).has(this);
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageOrBuilder
        public boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return internalGetFieldAccessorTable().e(oneofDescriptor).has(this);
        }

        protected abstract f internalGetFieldAccessorTable();

        protected MapField internalGetMapField(int i10) {
            throw new RuntimeException("No map fields found in " + getClass().getName());
        }

        protected MapField internalGetMutableMapField(int i10) {
            throw new RuntimeException("No map fields found in " + getClass().getName());
        }

        protected boolean isClean() {
            return this.isClean;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public boolean isInitialized() {
            for (Descriptors.FieldDescriptor fieldDescriptor : getDescriptorForType().getFields()) {
                if (fieldDescriptor.isRequired() && !hasField(fieldDescriptor)) {
                    return false;
                }
                if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    if (fieldDescriptor.isRepeated()) {
                        Iterator it = ((List) getField(fieldDescriptor)).iterator();
                        while (it.hasNext()) {
                            if (!((Message) it.next()).isInitialized()) {
                                return false;
                            }
                        }
                    } else if (hasField(fieldDescriptor) && !((Message) getField(fieldDescriptor)).isInitialized()) {
                        return false;
                    }
                }
            }
            return true;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        protected void markClean() {
            this.isClean = true;
        }

        @Override // com.explorestack.protobuf.Message.Builder
        public Message.Builder newBuilderForField(Descriptors.FieldDescriptor fieldDescriptor) {
            return internalGetFieldAccessorTable().d(fieldDescriptor).newBuilder();
        }

        protected void onBuilt() {
            if (this.builderParent != null) {
                markClean();
            }
        }

        protected final void onChanged() {
            c cVar;
            if (!this.isClean || (cVar = this.builderParent) == null) {
                return;
            }
            cVar.markDirty();
            this.isClean = false;
        }

        protected b setUnknownFieldsProto3(UnknownFieldSet unknownFieldSet) {
            return d(unknownFieldSet);
        }

        protected b(c cVar) {
            this.unknownFields = UnknownFieldSet.getDefaultInstance();
            this.builderParent = cVar;
        }

        public b addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            internalGetFieldAccessorTable().d(fieldDescriptor).addRepeated(this, obj);
            return this;
        }

        public b clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            internalGetFieldAccessorTable().d(fieldDescriptor).clear(this);
            return this;
        }

        public b setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            internalGetFieldAccessorTable().d(fieldDescriptor).set(this, obj);
            return this;
        }

        public b setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10, Object obj) {
            internalGetFieldAccessorTable().d(fieldDescriptor).setRepeated(this, i10, obj);
            return this;
        }

        public b setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return d(unknownFieldSet);
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public b clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            internalGetFieldAccessorTable().e(oneofDescriptor).clear(this);
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return setUnknownFields(UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(unknownFieldSet).build());
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b clear() {
            this.unknownFields = UnknownFieldSet.getDefaultInstance();
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public b mo4615clone() {
            b bVar = (b) getDefaultInstanceForType().newBuilderForType();
            bVar.mergeFrom(buildPartial());
            return bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface c extends AbstractMessage.BuilderParent {
    }

    public static abstract class d extends b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private FieldSet.Builder f14231a;

        protected d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public FieldSet f() {
            FieldSet.Builder builder = this.f14231a;
            return builder == null ? FieldSet.emptySet() : builder.build();
        }

        private void g() {
            if (this.f14231a == null) {
                this.f14231a = FieldSet.newBuilder();
            }
        }

        private void k(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.getContainingType() != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        private void l(Extension extension) {
            if (extension.getDescriptor().getContainingType() == getDescriptorForType()) {
                return;
            }
            throw new IllegalArgumentException("Extension is for type \"" + extension.getDescriptor().getContainingType().getFullName() + "\" which does not match message type \"" + getDescriptorForType().getFullName() + "\".");
        }

        public final <Type> d addExtension(q qVar, Type type) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            l(extensionB);
            g();
            this.f14231a.addRepeatedField(extensionB.getDescriptor(), extensionB.e(type));
            onChanged();
            return this;
        }

        public final d clearExtension(q qVar) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            l(extensionB);
            g();
            this.f14231a.clearField(extensionB.getDescriptor());
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.MessageOrBuilder
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            Map mapC = c();
            FieldSet.Builder builder = this.f14231a;
            if (builder != null) {
                mapC.putAll(builder.getAllFields());
            }
            return Collections.unmodifiableMap(mapC);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public abstract /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public abstract /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(q qVar) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            l(extensionB);
            Descriptors.FieldDescriptor descriptor = extensionB.getDescriptor();
            FieldSet.Builder builder = this.f14231a;
            Object field = builder == null ? null : builder.getField(descriptor);
            return field == null ? descriptor.isRepeated() ? (Type) Collections.emptyList() : descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? (Type) extensionB.getMessageDefaultInstance() : (Type) extensionB.b(descriptor.getDefaultValue()) : (Type) extensionB.b(field);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> int getExtensionCount(q qVar) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            l(extensionB);
            Descriptors.FieldDescriptor descriptor = extensionB.getDescriptor();
            FieldSet.Builder builder = this.f14231a;
            if (builder == null) {
                return 0;
            }
            return builder.getRepeatedFieldCount(descriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.MessageOrBuilder
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.getField(fieldDescriptor);
            }
            k(fieldDescriptor);
            FieldSet.Builder builder = this.f14231a;
            Object field = builder == null ? null : builder.getField(fieldDescriptor);
            return field == null ? fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? DynamicMessage.getDefaultInstance(fieldDescriptor.getMessageType()) : fieldDescriptor.getDefaultValue() : field;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.getFieldBuilder(fieldDescriptor);
            }
            k(fieldDescriptor);
            if (fieldDescriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }
            g();
            Object objB = this.f14231a.b(fieldDescriptor);
            if (objB == null) {
                DynamicMessage.b bVarNewBuilder = DynamicMessage.newBuilder(fieldDescriptor.getMessageType());
                this.f14231a.setField(fieldDescriptor, bVarNewBuilder);
                onChanged();
                return bVarNewBuilder;
            }
            if (objB instanceof Message.Builder) {
                return (Message.Builder) objB;
            }
            if (!(objB instanceof Message)) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            Message.Builder builder = ((Message) objB).toBuilder();
            this.f14231a.setField(fieldDescriptor, builder);
            onChanged();
            return builder;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.MessageOrBuilder
        public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedField(fieldDescriptor, i10);
            }
            k(fieldDescriptor);
            FieldSet.Builder builder = this.f14231a;
            if (builder != null) {
                return builder.getRepeatedField(fieldDescriptor, i10);
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedFieldBuilder(fieldDescriptor, i10);
            }
            k(fieldDescriptor);
            g();
            if (fieldDescriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            Object objC = this.f14231a.c(fieldDescriptor, i10);
            if (objC instanceof Message.Builder) {
                return (Message.Builder) objC;
            }
            if (!(objC instanceof Message)) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            Message.Builder builder = ((Message) objC).toBuilder();
            this.f14231a.setRepeatedField(fieldDescriptor, i10, builder);
            onChanged();
            return builder;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedFieldCount(fieldDescriptor);
            }
            k(fieldDescriptor);
            FieldSet.Builder builder = this.f14231a;
            if (builder == null) {
                return 0;
            }
            return builder.getRepeatedFieldCount(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> boolean hasExtension(q qVar) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            l(extensionB);
            FieldSet.Builder builder = this.f14231a;
            if (builder == null) {
                return false;
            }
            return builder.hasField(extensionB.getDescriptor());
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.MessageOrBuilder
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.hasField(fieldDescriptor);
            }
            k(fieldDescriptor);
            FieldSet.Builder builder = this.f14231a;
            if (builder == null) {
                return false;
            }
            return builder.hasField(fieldDescriptor);
        }

        protected boolean i() {
            FieldSet.Builder builder = this.f14231a;
            if (builder == null) {
                return true;
            }
            return builder.isInitialized();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && i();
        }

        protected final void j(ExtendableMessage extendableMessage) {
            if (extendableMessage.extensions != null) {
                g();
                this.f14231a.mergeFrom(extendableMessage.extensions);
                onChanged();
            }
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public Message.Builder newBuilderForField(Descriptors.FieldDescriptor fieldDescriptor) {
            return fieldDescriptor.isExtension() ? DynamicMessage.newBuilder(fieldDescriptor.getMessageType()) : super.newBuilderForField(fieldDescriptor);
        }

        public final <Type> d setExtension(q qVar, Type type) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            l(extensionB);
            g();
            this.f14231a.setField(extensionB.getDescriptor(), extensionB.f(type));
            onChanged();
            return this;
        }

        protected d(c cVar) {
            super(cVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public d addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            if (fieldDescriptor.isExtension()) {
                k(fieldDescriptor);
                g();
                this.f14231a.addRepeatedField(fieldDescriptor, obj);
                onChanged();
                return this;
            }
            return (d) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public d clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.isExtension()) {
                k(fieldDescriptor);
                g();
                this.f14231a.clearField(fieldDescriptor);
                onChanged();
                return this;
            }
            return (d) super.clearField(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public d setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            if (fieldDescriptor.isExtension()) {
                k(fieldDescriptor);
                g();
                this.f14231a.setField(fieldDescriptor, obj);
                onChanged();
                return this;
            }
            return (d) super.setField(fieldDescriptor, obj);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.Message.Builder
        public d setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10, Object obj) {
            if (fieldDescriptor.isExtension()) {
                k(fieldDescriptor);
                g();
                this.f14231a.setRepeatedField(fieldDescriptor, i10, obj);
                onChanged();
                return this;
            }
            return (d) super.setRepeatedField(fieldDescriptor, i10, obj);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> boolean hasExtension(Extension extension) {
            return hasExtension((q) extension);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.b, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public d clear() {
            this.f14231a = null;
            return (d) super.clear();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> int getExtensionCount(Extension extension) {
            return getExtensionCount((q) extension);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> boolean hasExtension(GeneratedMessage.k kVar) {
            return hasExtension((q) kVar);
        }

        public final <Type> d clearExtension(Extension extension) {
            return clearExtension((q) extension);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> int getExtensionCount(GeneratedMessage.k kVar) {
            return getExtensionCount((q) kVar);
        }

        public <Type> d clearExtension(GeneratedMessage.k kVar) {
            return clearExtension((q) kVar);
        }

        public final <Type> d setExtension(q qVar, int i10, Type type) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            l(extensionB);
            g();
            this.f14231a.setRepeatedField(extensionB.getDescriptor(), i10, extensionB.e(type));
            onChanged();
            return this;
        }

        public final <Type> d addExtension(Extension extension, Type type) {
            return addExtension((q) extension, (Object) type);
        }

        public <Type> d addExtension(GeneratedMessage.k kVar, Type type) {
            return addExtension((q) kVar, (Object) type);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(q qVar, int i10) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            l(extensionB);
            Descriptors.FieldDescriptor descriptor = extensionB.getDescriptor();
            FieldSet.Builder builder = this.f14231a;
            if (builder != null) {
                return (Type) extensionB.d(builder.getRepeatedField(descriptor, i10));
            }
            throw new IndexOutOfBoundsException();
        }

        public final <Type> d setExtension(Extension extension, Type type) {
            return setExtension((q) extension, (Object) type);
        }

        public <Type> d setExtension(GeneratedMessage.k kVar, Type type) {
            return setExtension((q) kVar, (Object) type);
        }

        public final <Type> d setExtension(Extension extension, int i10, Type type) {
            return setExtension((q) extension, i10, (Object) type);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(Extension extension) {
            return (Type) getExtension((q) extension);
        }

        public <Type> d setExtension(GeneratedMessage.k kVar, int i10, Type type) {
            return setExtension((q) kVar, i10, (Object) type);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(GeneratedMessage.k kVar) {
            return (Type) getExtension((q) kVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(Extension extension, int i10) {
            return (Type) getExtension((q) extension, i10);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(GeneratedMessage.k kVar, int i10) {
            return (Type) getExtension((q) kVar, i10);
        }
    }

    public interface e extends MessageOrBuilder {
        @Override // com.explorestack.protobuf.MessageOrBuilder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        Message getDefaultInstanceForType();

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        <Type> Type getExtension(Extension extension);

        <Type> Type getExtension(Extension extension, int i10);

        <Type> Type getExtension(GeneratedMessage.k kVar);

        <Type> Type getExtension(GeneratedMessage.k kVar, int i10);

        <Type> Type getExtension(q qVar);

        <Type> Type getExtension(q qVar, int i10);

        <Type> int getExtensionCount(Extension extension);

        <Type> int getExtensionCount(GeneratedMessage.k kVar);

        <Type> int getExtensionCount(q qVar);

        <Type> boolean hasExtension(Extension extension);

        <Type> boolean hasExtension(GeneratedMessage.k kVar);

        <Type> boolean hasExtension(q qVar);

        @Override // com.explorestack.protobuf.MessageOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f14290a = new g();

        private g() {
        }
    }

    protected GeneratedMessageV3() {
        this.unknownFields = UnknownFieldSet.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Extension b(q qVar) {
        if (qVar.a()) {
            throw new IllegalArgumentException("Expected non-lite extension.");
        }
        return (Extension) qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map c(boolean r7) {
        /*
            r6 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            com.explorestack.protobuf.GeneratedMessageV3$f r1 = r6.internalGetFieldAccessorTable()
            com.explorestack.protobuf.Descriptors$Descriptor r1 = com.explorestack.protobuf.GeneratedMessageV3.f.a(r1)
            java.util.List r1 = r1.getFields()
            r2 = 0
        L12:
            int r3 = r1.size()
            if (r2 >= r3) goto L70
            java.lang.Object r3 = r1.get(r2)
            com.explorestack.protobuf.Descriptors$FieldDescriptor r3 = (com.explorestack.protobuf.Descriptors.FieldDescriptor) r3
            com.explorestack.protobuf.Descriptors$OneofDescriptor r4 = r3.getContainingOneof()
            if (r4 == 0) goto L37
            int r3 = r4.getFieldCount()
            int r3 = r3 + (-1)
            int r2 = r2 + r3
            boolean r3 = r6.hasOneof(r4)
            if (r3 != 0) goto L32
            goto L6d
        L32:
            com.explorestack.protobuf.Descriptors$FieldDescriptor r3 = r6.getOneofFieldDescriptor(r4)
            goto L54
        L37:
            boolean r4 = r3.isRepeated()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r6.getField(r3)
            java.util.List r4 = (java.util.List) r4
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L6d
            r0.put(r3, r4)
            goto L6d
        L4d:
            boolean r4 = r6.hasField(r3)
            if (r4 != 0) goto L54
            goto L6d
        L54:
            if (r7 == 0) goto L66
            com.explorestack.protobuf.Descriptors$FieldDescriptor$JavaType r4 = r3.getJavaType()
            com.explorestack.protobuf.Descriptors$FieldDescriptor$JavaType r5 = com.explorestack.protobuf.Descriptors.FieldDescriptor.JavaType.STRING
            if (r4 != r5) goto L66
            java.lang.Object r4 = r6.getFieldRaw(r3)
            r0.put(r3, r4)
            goto L6d
        L66:
            java.lang.Object r4 = r6.getField(r3)
            r0.put(r3, r4)
        L6d:
            int r2 = r2 + 1
            goto L12
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.GeneratedMessageV3.c(boolean):java.util.Map");
    }

    protected static boolean canUseUnsafe() {
        return y1.K() && y1.L();
    }

    protected static int computeStringSize(int i10, Object obj) {
        return obj instanceof String ? CodedOutputStream.computeStringSize(i10, (String) obj) : CodedOutputStream.computeBytesSize(i10, (ByteString) obj);
    }

    protected static int computeStringSizeNoTag(Object obj) {
        return obj instanceof String ? CodedOutputStream.computeStringSizeNoTag((String) obj) : CodedOutputStream.computeBytesSizeNoTag((ByteString) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Method d(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object e(java.lang.reflect.Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Internal.a emptyBooleanList() {
        return BooleanArrayList.emptyList();
    }

    protected static Internal.b emptyDoubleList() {
        return DoubleArrayList.emptyList();
    }

    protected static Internal.f emptyFloatList() {
        return FloatArrayList.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Internal.g emptyIntList() {
        return IntArrayList.emptyList();
    }

    protected static Internal.i emptyLongList() {
        return LongArrayList.emptyList();
    }

    static void enableAlwaysUseFieldBuildersForTesting() {
        setAlwaysUseFieldBuildersForTesting(true);
    }

    private static void f(CodedOutputStream codedOutputStream, Map map, MapEntry mapEntry, int i10, boolean z10) throws IOException {
        if (map.containsKey(Boolean.valueOf(z10))) {
            codedOutputStream.writeMessage(i10, mapEntry.newBuilderForType().setKey(Boolean.valueOf(z10)).setValue(map.get(Boolean.valueOf(z10))).build());
        }
    }

    private static void g(CodedOutputStream codedOutputStream, Map map, MapEntry mapEntry, int i10) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            codedOutputStream.writeMessage(i10, mapEntry.newBuilderForType().setKey(entry.getKey()).setValue(entry.getValue()).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Internal.g mutableCopy(Internal.g gVar) {
        int size = gVar.size();
        return gVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static Internal.a newBooleanList() {
        return new BooleanArrayList();
    }

    protected static Internal.b newDoubleList() {
        return new DoubleArrayList();
    }

    protected static Internal.f newFloatList() {
        return new FloatArrayList();
    }

    protected static Internal.g newIntList() {
        return new IntArrayList();
    }

    protected static Internal.i newLongList() {
        return new LongArrayList();
    }

    protected static <M extends Message> M parseDelimitedWithIOException(a1 a1Var, InputStream inputStream) throws IOException {
        try {
            return (M) a1Var.parseDelimitedFrom(inputStream);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.unwrapIOException();
        }
    }

    protected static <M extends Message> M parseWithIOException(a1 a1Var, InputStream inputStream) throws IOException {
        try {
            return (M) a1Var.parseFrom(inputStream);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.unwrapIOException();
        }
    }

    protected static <V> void serializeBooleanMapTo(CodedOutputStream codedOutputStream, MapField<Boolean, V> mapField, MapEntry<Boolean, V> mapEntry, int i10) throws IOException {
        Map<Boolean, V> map = mapField.getMap();
        if (!codedOutputStream.i()) {
            g(codedOutputStream, map, mapEntry, i10);
        } else {
            f(codedOutputStream, map, mapEntry, i10, false);
            f(codedOutputStream, map, mapEntry, i10, true);
        }
    }

    protected static <V> void serializeIntegerMapTo(CodedOutputStream codedOutputStream, MapField<Integer, V> mapField, MapEntry<Integer, V> mapEntry, int i10) throws IOException {
        Map<Integer, V> map = mapField.getMap();
        if (!codedOutputStream.i()) {
            g(codedOutputStream, map, mapEntry, i10);
            return;
        }
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            codedOutputStream.writeMessage(i10, mapEntry.newBuilderForType().setKey(Integer.valueOf(i13)).setValue(map.get(Integer.valueOf(i13))).build());
        }
    }

    protected static <V> void serializeLongMapTo(CodedOutputStream codedOutputStream, MapField<Long, V> mapField, MapEntry<Long, V> mapEntry, int i10) throws IOException {
        Map<Long, V> map = mapField.getMap();
        if (!codedOutputStream.i()) {
            g(codedOutputStream, map, mapEntry, i10);
            return;
        }
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = it.next().longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            codedOutputStream.writeMessage(i10, mapEntry.newBuilderForType().setKey(Long.valueOf(j10)).setValue(map.get(Long.valueOf(j10))).build());
        }
    }

    protected static <V> void serializeStringMapTo(CodedOutputStream codedOutputStream, MapField<String, V> mapField, MapEntry<String, V> mapEntry, int i10) throws IOException {
        Map<String, V> map = mapField.getMap();
        if (!codedOutputStream.i()) {
            g(codedOutputStream, map, mapEntry, i10);
            return;
        }
        String[] strArr = (String[]) map.keySet().toArray(new String[map.size()]);
        Arrays.sort(strArr);
        for (String str : strArr) {
            codedOutputStream.writeMessage(i10, mapEntry.newBuilderForType().setKey(str).setValue(map.get(str)).build());
        }
    }

    static void setAlwaysUseFieldBuildersForTesting(boolean z10) {
        alwaysUseFieldBuilders = z10;
    }

    protected static void writeString(CodedOutputStream codedOutputStream, int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            codedOutputStream.writeString(i10, (String) obj);
        } else {
            codedOutputStream.writeBytes(i10, (ByteString) obj);
        }
    }

    protected static void writeStringNoTag(CodedOutputStream codedOutputStream, Object obj) throws IOException {
        if (obj instanceof String) {
            codedOutputStream.writeStringNoTag((String) obj);
        } else {
            codedOutputStream.writeBytesNoTag((ByteString) obj);
        }
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        return Collections.unmodifiableMap(c(false));
    }

    Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
        return Collections.unmodifiableMap(c(true));
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public abstract /* synthetic */ MessageLite getDefaultInstanceForType();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return internalGetFieldAccessorTable().f14232a;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        return internalGetFieldAccessorTable().d(fieldDescriptor).get(this);
    }

    Object getFieldRaw(Descriptors.FieldDescriptor fieldDescriptor) {
        return internalGetFieldAccessorTable().d(fieldDescriptor).getRaw(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        return internalGetFieldAccessorTable().e(oneofDescriptor).get(this);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
        return internalGetFieldAccessorTable().d(fieldDescriptor).getRepeated(this, i10);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        return internalGetFieldAccessorTable().d(fieldDescriptor).getRepeatedCount(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iE = MessageReflection.e(this, getAllFieldsRaw());
        this.memoizedSize = iE;
        return iE;
    }

    public UnknownFieldSet getUnknownFields() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        return internalGetFieldAccessorTable().d(fieldDescriptor).has(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        return internalGetFieldAccessorTable().e(oneofDescriptor).has(this);
    }

    protected abstract f internalGetFieldAccessorTable();

    protected MapField internalGetMapField(int i10) {
        throw new RuntimeException("No map fields found in " + getClass().getName());
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public boolean isInitialized() {
        for (Descriptors.FieldDescriptor fieldDescriptor : getDescriptorForType().getFields()) {
            if (fieldDescriptor.isRequired() && !hasField(fieldDescriptor)) {
                return false;
            }
            if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (fieldDescriptor.isRepeated()) {
                    Iterator it = ((List) getField(fieldDescriptor)).iterator();
                    while (it.hasNext()) {
                        if (!((Message) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(fieldDescriptor) && !((Message) getField(fieldDescriptor)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    protected void makeExtensionsImmutable() {
    }

    protected void mergeFromAndMakeImmutableInternal(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        h1 h1VarSchemaFor = Protobuf.getInstance().schemaFor(this);
        try {
            h1VarSchemaFor.mergeFrom(this, CodedInputStreamReader.forCodedInput(codedInputStream), extensionRegistryLite);
            h1VarSchemaFor.makeImmutable(this);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(this);
        } catch (IOException e11) {
            throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage
    protected Message.Builder newBuilderForType(AbstractMessage.BuilderParent builderParent) {
        return newBuilderForType((c) new a(builderParent));
    }

    protected abstract Message.Builder newBuilderForType(c cVar);

    protected abstract Object newInstance(g gVar);

    protected boolean parseUnknownField(CodedInputStream codedInputStream, UnknownFieldSet.b bVar, ExtensionRegistryLite extensionRegistryLite, int i10) throws IOException {
        return codedInputStream.e() ? codedInputStream.skipField(i10) : bVar.mergeFieldFrom(i10, codedInputStream);
    }

    protected boolean parseUnknownFieldProto3(CodedInputStream codedInputStream, UnknownFieldSet.b bVar, ExtensionRegistryLite extensionRegistryLite, int i10) throws IOException {
        return parseUnknownField(codedInputStream, bVar, extensionRegistryLite, i10);
    }

    protected Object writeReplace() throws ObjectStreamException {
        return new GeneratedMessageLite.SerializedForm(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        MessageReflection.k(this, getAllFieldsRaw(), codedOutputStream, false);
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage> extends GeneratedMessageV3 implements e {
        private static final long serialVersionUID = 1;
        private final FieldSet<Descriptors.FieldDescriptor> extensions;

        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator f14224a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Map.Entry f14225b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final boolean f14226c;

            /* synthetic */ a(ExtendableMessage extendableMessage, boolean z10, a aVar) {
                this(z10);
            }

            public void writeUntil(int i10, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry entry = this.f14225b;
                    if (entry == null || ((Descriptors.FieldDescriptor) entry.getKey()).getNumber() >= i10) {
                        return;
                    }
                    Descriptors.FieldDescriptor fieldDescriptor = (Descriptors.FieldDescriptor) this.f14225b.getKey();
                    if (!this.f14226c || fieldDescriptor.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldDescriptor.isRepeated()) {
                        FieldSet.writeField(fieldDescriptor, this.f14225b.getValue(), codedOutputStream);
                    } else if (this.f14225b instanceof b0.b) {
                        codedOutputStream.writeRawMessageSetExtension(fieldDescriptor.getNumber(), ((b0.b) this.f14225b).getField().toByteString());
                    } else {
                        codedOutputStream.writeMessageSetExtension(fieldDescriptor.getNumber(), (Message) this.f14225b.getValue());
                    }
                    if (this.f14224a.hasNext()) {
                        this.f14225b = (Map.Entry) this.f14224a.next();
                    } else {
                        this.f14225b = null;
                    }
                }
            }

            private a(boolean z10) {
                Iterator it = ExtendableMessage.this.extensions.iterator();
                this.f14224a = it;
                if (it.hasNext()) {
                    this.f14225b = (Map.Entry) it.next();
                }
                this.f14226c = z10;
            }
        }

        protected ExtendableMessage() {
            this.extensions = FieldSet.newFieldSet();
        }

        private void m(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.getContainingType() != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        private void n(Extension extension) {
            if (extension.getDescriptor().getContainingType() == getDescriptorForType()) {
                return;
            }
            throw new IllegalArgumentException("Extension is for type \"" + extension.getDescriptor().getContainingType().getFullName() + "\" which does not match message type \"" + getDescriptorForType().getFullName() + "\".");
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            Map mapC = c(false);
            mapC.putAll(k());
            return Collections.unmodifiableMap(mapC);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
            Map mapC = c(false);
            mapC.putAll(k());
            return Collections.unmodifiableMap(mapC);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public abstract /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public abstract /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(q qVar) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            n(extensionB);
            Descriptors.FieldDescriptor descriptor = extensionB.getDescriptor();
            Object field = this.extensions.getField(descriptor);
            return field == null ? descriptor.isRepeated() ? (Type) Collections.emptyList() : descriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? (Type) extensionB.getMessageDefaultInstance() : (Type) extensionB.b(descriptor.getDefaultValue()) : (Type) extensionB.b(field);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> int getExtensionCount(q qVar) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            n(extensionB);
            return this.extensions.getRepeatedFieldCount(extensionB.getDescriptor());
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.getField(fieldDescriptor);
            }
            m(fieldDescriptor);
            Object field = this.extensions.getField(fieldDescriptor);
            return field == null ? fieldDescriptor.isRepeated() ? Collections.emptyList() : fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? DynamicMessage.getDefaultInstance(fieldDescriptor.getMessageType()) : fieldDescriptor.getDefaultValue() : field;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedField(fieldDescriptor, i10);
            }
            m(fieldDescriptor);
            return this.extensions.getRepeatedField(fieldDescriptor, i10);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedFieldCount(fieldDescriptor);
            }
            m(fieldDescriptor);
            return this.extensions.getRepeatedFieldCount(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> boolean hasExtension(q qVar) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            n(extensionB);
            return this.extensions.hasField(extensionB.getDescriptor());
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.hasField(fieldDescriptor);
            }
            m(fieldDescriptor);
            return this.extensions.hasField(fieldDescriptor);
        }

        protected boolean i() {
            return this.extensions.isInitialized();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && i();
        }

        protected int j() {
            return this.extensions.getSerializedSize();
        }

        protected Map k() {
            return this.extensions.getAllFields();
        }

        protected a l() {
            return new a(this, false, null);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected void makeExtensionsImmutable() {
            this.extensions.makeImmutable();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected boolean parseUnknownField(CodedInputStream codedInputStream, UnknownFieldSet.b bVar, ExtensionRegistryLite extensionRegistryLite, int i10) {
            if (codedInputStream.e()) {
                bVar = null;
            }
            return MessageReflection.g(codedInputStream, bVar, extensionRegistryLite, getDescriptorForType(), new MessageReflection.c(this.extensions), i10);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        protected boolean parseUnknownFieldProto3(CodedInputStream codedInputStream, UnknownFieldSet.b bVar, ExtensionRegistryLite extensionRegistryLite, int i10) {
            return parseUnknownField(codedInputStream, bVar, extensionRegistryLite, i10);
        }

        protected ExtendableMessage(d dVar) {
            super(dVar);
            this.extensions = dVar.f();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> boolean hasExtension(Extension extension) {
            return hasExtension((q) extension);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> int getExtensionCount(Extension extension) {
            return getExtensionCount((q) extension);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> boolean hasExtension(GeneratedMessage.k kVar) {
            return hasExtension((q) kVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> int getExtensionCount(GeneratedMessage.k kVar) {
            return getExtensionCount((q) kVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(q qVar, int i10) {
            Extension extensionB = GeneratedMessageV3.b(qVar);
            n(extensionB);
            return (Type) extensionB.d(this.extensions.getRepeatedField(extensionB.getDescriptor(), i10));
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(Extension extension) {
            return (Type) getExtension((q) extension);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(GeneratedMessage.k kVar) {
            return (Type) getExtension((q) kVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(Extension extension, int i10) {
            return (Type) getExtension((q) extension, i10);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3.e
        public final <Type> Type getExtension(GeneratedMessage.k kVar, int i10) {
            return (Type) getExtension((q) kVar, i10);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Descriptors.Descriptor f14232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a[] f14233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f14234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c[] f14235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile boolean f14236e;

        private interface a {
            void addRepeated(b bVar, Object obj);

            void clear(b bVar);

            Object get(b bVar);

            Object get(GeneratedMessageV3 generatedMessageV3);

            Message.Builder getBuilder(b bVar);

            Object getRaw(b bVar);

            Object getRaw(GeneratedMessageV3 generatedMessageV3);

            Object getRepeated(b bVar, int i10);

            Object getRepeated(GeneratedMessageV3 generatedMessageV3, int i10);

            Message.Builder getRepeatedBuilder(b bVar, int i10);

            int getRepeatedCount(b bVar);

            int getRepeatedCount(GeneratedMessageV3 generatedMessageV3);

            Object getRepeatedRaw(b bVar, int i10);

            Object getRepeatedRaw(GeneratedMessageV3 generatedMessageV3, int i10);

            boolean has(b bVar);

            boolean has(GeneratedMessageV3 generatedMessageV3);

            Message.Builder newBuilder();

            void set(b bVar, Object obj);

            void setRepeated(b bVar, int i10, Object obj);
        }

        private static class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Descriptors.FieldDescriptor f14237a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Message f14238b;

            b(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                this.f14237a = fieldDescriptor;
                this.f14238b = c((GeneratedMessageV3) GeneratedMessageV3.e(GeneratedMessageV3.d(cls, "getDefaultInstance", new Class[0]), null, new Object[0])).f();
            }

            private Message a(Message message) {
                if (message == null) {
                    return null;
                }
                return this.f14238b.getClass().isInstance(message) ? message : this.f14238b.toBuilder().mergeFrom(message).build();
            }

            private MapField b(b bVar) {
                return bVar.internalGetMapField(this.f14237a.getNumber());
            }

            private MapField c(GeneratedMessageV3 generatedMessageV3) {
                return generatedMessageV3.internalGetMapField(this.f14237a.getNumber());
            }

            private MapField d(b bVar) {
                return bVar.internalGetMutableMapField(this.f14237a.getNumber());
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void addRepeated(b bVar, Object obj) {
                d(bVar).g().add(a((Message) obj));
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void clear(b bVar) {
                d(bVar).g().clear();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(GeneratedMessageV3 generatedMessageV3) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < getRepeatedCount(generatedMessageV3); i10++) {
                    arrayList.add(getRepeated(generatedMessageV3, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder getBuilder(b bVar) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRaw(GeneratedMessageV3 generatedMessageV3) {
                return get(generatedMessageV3);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeated(GeneratedMessageV3 generatedMessageV3, int i10) {
                return c(generatedMessageV3).e().get(i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder getRepeatedBuilder(b bVar, int i10) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public int getRepeatedCount(GeneratedMessageV3 generatedMessageV3) {
                return c(generatedMessageV3).e().size();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeatedRaw(GeneratedMessageV3 generatedMessageV3, int i10) {
                return getRepeated(generatedMessageV3, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public boolean has(GeneratedMessageV3 generatedMessageV3) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder newBuilder() {
                return this.f14238b.newBuilderForType();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void set(b bVar, Object obj) {
                clear(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    addRepeated(bVar, it.next());
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void setRepeated(b bVar, int i10, Object obj) {
                d(bVar).g().set(i10, a((Message) obj));
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRaw(b bVar) {
                return get(bVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeated(b bVar, int i10) {
                return b(bVar).e().get(i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public int getRepeatedCount(b bVar) {
                return b(bVar).e().size();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeatedRaw(b bVar, int i10) {
                return getRepeated(bVar, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public boolean has(b bVar) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(b bVar) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < getRepeatedCount(bVar); i10++) {
                    arrayList.add(getRepeated(bVar, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }
        }

        private static class e implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected final Class f14252a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected final a f14253b;

            interface a {
                void addRepeated(b bVar, Object obj);

                void clear(b bVar);

                Object get(b bVar);

                Object get(GeneratedMessageV3 generatedMessageV3);

                Object getRepeated(b bVar, int i10);

                Object getRepeated(GeneratedMessageV3 generatedMessageV3, int i10);

                int getRepeatedCount(b bVar);

                int getRepeatedCount(GeneratedMessageV3 generatedMessageV3);

                void setRepeated(b bVar, int i10, Object obj);
            }

            private static final class b implements a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                protected final java.lang.reflect.Method f14254a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                protected final java.lang.reflect.Method f14255b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                protected final java.lang.reflect.Method f14256c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                protected final java.lang.reflect.Method f14257d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                protected final java.lang.reflect.Method f14258e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                protected final java.lang.reflect.Method f14259f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                protected final java.lang.reflect.Method f14260g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                protected final java.lang.reflect.Method f14261h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                protected final java.lang.reflect.Method f14262i;

                b(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                    this.f14254a = GeneratedMessageV3.d(cls, "get" + str + "List", new Class[0]);
                    this.f14255b = GeneratedMessageV3.d(cls2, "get" + str + "List", new Class[0]);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("get");
                    sb2.append(str);
                    String string = sb2.toString();
                    Class cls3 = Integer.TYPE;
                    java.lang.reflect.Method methodD = GeneratedMessageV3.d(cls, string, cls3);
                    this.f14256c = methodD;
                    this.f14257d = GeneratedMessageV3.d(cls2, "get" + str, cls3);
                    Class<?> returnType = methodD.getReturnType();
                    this.f14258e = GeneratedMessageV3.d(cls2, "set" + str, cls3, returnType);
                    this.f14259f = GeneratedMessageV3.d(cls2, ProductAction.ACTION_ADD + str, returnType);
                    this.f14260g = GeneratedMessageV3.d(cls, "get" + str + "Count", new Class[0]);
                    this.f14261h = GeneratedMessageV3.d(cls2, "get" + str + "Count", new Class[0]);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("clear");
                    sb3.append(str);
                    this.f14262i = GeneratedMessageV3.d(cls2, sb3.toString(), new Class[0]);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public void addRepeated(b bVar, Object obj) {
                    GeneratedMessageV3.e(this.f14259f, bVar, obj);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public void clear(b bVar) {
                    GeneratedMessageV3.e(this.f14262i, bVar, new Object[0]);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public Object get(GeneratedMessageV3 generatedMessageV3) {
                    return GeneratedMessageV3.e(this.f14254a, generatedMessageV3, new Object[0]);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public Object getRepeated(GeneratedMessageV3 generatedMessageV3, int i10) {
                    return GeneratedMessageV3.e(this.f14256c, generatedMessageV3, Integer.valueOf(i10));
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public int getRepeatedCount(GeneratedMessageV3 generatedMessageV3) {
                    return ((Integer) GeneratedMessageV3.e(this.f14260g, generatedMessageV3, new Object[0])).intValue();
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public void setRepeated(b bVar, int i10, Object obj) {
                    GeneratedMessageV3.e(this.f14258e, bVar, Integer.valueOf(i10), obj);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public Object get(b bVar) {
                    return GeneratedMessageV3.e(this.f14255b, bVar, new Object[0]);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public Object getRepeated(b bVar, int i10) {
                    return GeneratedMessageV3.e(this.f14257d, bVar, Integer.valueOf(i10));
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e.a
                public int getRepeatedCount(b bVar) {
                    return ((Integer) GeneratedMessageV3.e(this.f14261h, bVar, new Object[0])).intValue();
                }
            }

            e(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                b bVar = new b(fieldDescriptor, str, cls, cls2);
                this.f14252a = bVar.f14256c.getReturnType();
                this.f14253b = a(bVar);
            }

            static a a(b bVar) {
                return bVar;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void addRepeated(b bVar, Object obj) {
                this.f14253b.addRepeated(bVar, obj);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void clear(b bVar) {
                this.f14253b.clear(bVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(GeneratedMessageV3 generatedMessageV3) {
                return this.f14253b.get(generatedMessageV3);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder getBuilder(b bVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRaw(GeneratedMessageV3 generatedMessageV3) {
                return get(generatedMessageV3);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeated(GeneratedMessageV3 generatedMessageV3, int i10) {
                return this.f14253b.getRepeated(generatedMessageV3, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder getRepeatedBuilder(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public int getRepeatedCount(GeneratedMessageV3 generatedMessageV3) {
                return this.f14253b.getRepeatedCount(generatedMessageV3);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeatedRaw(GeneratedMessageV3 generatedMessageV3, int i10) {
                return getRepeated(generatedMessageV3, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public boolean has(GeneratedMessageV3 generatedMessageV3) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder newBuilder() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void set(b bVar, Object obj) {
                clear(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    addRepeated(bVar, it.next());
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void setRepeated(b bVar, int i10, Object obj) {
                this.f14253b.setRepeated(bVar, i10, obj);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(b bVar) {
                return this.f14253b.get(bVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRaw(b bVar) {
                return get(bVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeated(b bVar, int i10) {
                return this.f14253b.getRepeated(bVar, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public int getRepeatedCount(b bVar) {
                return this.f14253b.getRepeatedCount(bVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeatedRaw(b bVar, int i10) {
                return getRepeated(bVar, i10);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public boolean has(b bVar) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }
        }

        /* JADX INFO: renamed from: com.explorestack.protobuf.GeneratedMessageV3$f$f, reason: collision with other inner class name */
        private static final class C0272f extends e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final java.lang.reflect.Method f14263c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final java.lang.reflect.Method f14264d;

            C0272f(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                super(fieldDescriptor, str, cls, cls2);
                this.f14263c = GeneratedMessageV3.d(this.f14252a, "newBuilder", new Class[0]);
                this.f14264d = GeneratedMessageV3.d(cls2, "get" + str + "Builder", Integer.TYPE);
            }

            private Object b(Object obj) {
                return this.f14252a.isInstance(obj) ? obj : ((Message.Builder) GeneratedMessageV3.e(this.f14263c, null, new Object[0])).mergeFrom((Message) obj).build();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void addRepeated(b bVar, Object obj) {
                super.addRepeated(bVar, b(obj));
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder getRepeatedBuilder(b bVar, int i10) {
                return (Message.Builder) GeneratedMessageV3.e(this.f14264d, bVar, Integer.valueOf(i10));
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder newBuilder() {
                return (Message.Builder) GeneratedMessageV3.e(this.f14263c, null, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void setRepeated(b bVar, int i10, Object obj) {
                super.setRepeated(bVar, i10, b(obj));
            }
        }

        private static class h implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected final Class f14272a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected final Descriptors.FieldDescriptor f14273b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            protected final boolean f14274c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            protected final boolean f14275d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            protected final a f14276e;

            private interface a {
                void clear(b bVar);

                Object get(b bVar);

                Object get(GeneratedMessageV3 generatedMessageV3);

                int getOneofFieldNumber(b bVar);

                int getOneofFieldNumber(GeneratedMessageV3 generatedMessageV3);

                boolean has(b bVar);

                boolean has(GeneratedMessageV3 generatedMessageV3);

                void set(b bVar, Object obj);
            }

            private static final class b implements a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                protected final java.lang.reflect.Method f14277a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                protected final java.lang.reflect.Method f14278b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                protected final java.lang.reflect.Method f14279c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                protected final java.lang.reflect.Method f14280d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                protected final java.lang.reflect.Method f14281e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                protected final java.lang.reflect.Method f14282f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                protected final java.lang.reflect.Method f14283g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                protected final java.lang.reflect.Method f14284h;

                b(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2, boolean z10, boolean z11) {
                    java.lang.reflect.Method methodD;
                    java.lang.reflect.Method methodD2;
                    java.lang.reflect.Method methodD3;
                    java.lang.reflect.Method methodD4 = GeneratedMessageV3.d(cls, "get" + str, new Class[0]);
                    this.f14277a = methodD4;
                    this.f14278b = GeneratedMessageV3.d(cls2, "get" + str, new Class[0]);
                    this.f14279c = GeneratedMessageV3.d(cls2, "set" + str, methodD4.getReturnType());
                    java.lang.reflect.Method methodD5 = null;
                    if (z11) {
                        methodD = GeneratedMessageV3.d(cls, "has" + str, new Class[0]);
                    } else {
                        methodD = null;
                    }
                    this.f14280d = methodD;
                    if (z11) {
                        methodD2 = GeneratedMessageV3.d(cls2, "has" + str, new Class[0]);
                    } else {
                        methodD2 = null;
                    }
                    this.f14281e = methodD2;
                    this.f14282f = GeneratedMessageV3.d(cls2, "clear" + str, new Class[0]);
                    if (z10) {
                        methodD3 = GeneratedMessageV3.d(cls, "get" + str2 + "Case", new Class[0]);
                    } else {
                        methodD3 = null;
                    }
                    this.f14283g = methodD3;
                    if (z10) {
                        methodD5 = GeneratedMessageV3.d(cls2, "get" + str2 + "Case", new Class[0]);
                    }
                    this.f14284h = methodD5;
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h.a
                public void clear(b bVar) {
                    GeneratedMessageV3.e(this.f14282f, bVar, new Object[0]);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h.a
                public Object get(GeneratedMessageV3 generatedMessageV3) {
                    return GeneratedMessageV3.e(this.f14277a, generatedMessageV3, new Object[0]);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h.a
                public int getOneofFieldNumber(GeneratedMessageV3 generatedMessageV3) {
                    return ((Internal.c) GeneratedMessageV3.e(this.f14283g, generatedMessageV3, new Object[0])).getNumber();
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h.a
                public boolean has(GeneratedMessageV3 generatedMessageV3) {
                    return ((Boolean) GeneratedMessageV3.e(this.f14280d, generatedMessageV3, new Object[0])).booleanValue();
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h.a
                public void set(b bVar, Object obj) {
                    GeneratedMessageV3.e(this.f14279c, bVar, obj);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h.a
                public Object get(b bVar) {
                    return GeneratedMessageV3.e(this.f14278b, bVar, new Object[0]);
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h.a
                public int getOneofFieldNumber(b bVar) {
                    return ((Internal.c) GeneratedMessageV3.e(this.f14284h, bVar, new Object[0])).getNumber();
                }

                @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h.a
                public boolean has(b bVar) {
                    return ((Boolean) GeneratedMessageV3.e(this.f14281e, bVar, new Object[0])).booleanValue();
                }
            }

            h(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
                boolean z10 = (fieldDescriptor.getContainingOneof() == null || fieldDescriptor.getContainingOneof().isSynthetic()) ? false : true;
                this.f14274c = z10;
                boolean z11 = fieldDescriptor.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2 || fieldDescriptor.hasOptionalKeyword() || (!z10 && fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE);
                this.f14275d = z11;
                b bVar = new b(fieldDescriptor, str, cls, cls2, str2, z10, z11);
                this.f14273b = fieldDescriptor;
                this.f14272a = bVar.f14277a.getReturnType();
                this.f14276e = a(bVar);
            }

            static a a(b bVar) {
                return bVar;
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void addRepeated(b bVar, Object obj) {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void clear(b bVar) {
                this.f14276e.clear(bVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(GeneratedMessageV3 generatedMessageV3) {
                return this.f14276e.get(generatedMessageV3);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder getBuilder(b bVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRaw(GeneratedMessageV3 generatedMessageV3) {
                return get(generatedMessageV3);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeated(GeneratedMessageV3 generatedMessageV3, int i10) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder getRepeatedBuilder(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public int getRepeatedCount(GeneratedMessageV3 generatedMessageV3) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeatedRaw(GeneratedMessageV3 generatedMessageV3, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public boolean has(GeneratedMessageV3 generatedMessageV3) {
                return !this.f14275d ? this.f14274c ? this.f14276e.getOneofFieldNumber(generatedMessageV3) == this.f14273b.getNumber() : !get(generatedMessageV3).equals(this.f14273b.getDefaultValue()) : this.f14276e.has(generatedMessageV3);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder newBuilder() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void set(b bVar, Object obj) {
                this.f14276e.set(bVar, obj);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void setRepeated(b bVar, int i10, Object obj) {
                throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(b bVar) {
                return this.f14276e.get(bVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRaw(b bVar) {
                return get(bVar);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeated(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public int getRepeatedCount(b bVar) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeatedRaw(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.a
            public boolean has(b bVar) {
                if (!this.f14275d) {
                    if (this.f14274c) {
                        return this.f14276e.getOneofFieldNumber(bVar) == this.f14273b.getNumber();
                    }
                    return !get(bVar).equals(this.f14273b.getDefaultValue());
                }
                return this.f14276e.has(bVar);
            }
        }

        private static final class i extends h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final java.lang.reflect.Method f14285f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final java.lang.reflect.Method f14286g;

            i(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f14285f = GeneratedMessageV3.d(this.f14272a, "newBuilder", new Class[0]);
                this.f14286g = GeneratedMessageV3.d(cls2, "get" + str + "Builder", new Class[0]);
            }

            private Object b(Object obj) {
                return this.f14272a.isInstance(obj) ? obj : ((Message.Builder) GeneratedMessageV3.e(this.f14285f, null, new Object[0])).mergeFrom((Message) obj).buildPartial();
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder getBuilder(b bVar) {
                return (Message.Builder) GeneratedMessageV3.e(this.f14286g, bVar, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Message.Builder newBuilder() {
                return (Message.Builder) GeneratedMessageV3.e(this.f14285f, null, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void set(b bVar, Object obj) {
                super.set(bVar, b(obj));
            }
        }

        private static final class j extends h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final java.lang.reflect.Method f14287f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private final java.lang.reflect.Method f14288g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final java.lang.reflect.Method f14289h;

            j(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f14287f = GeneratedMessageV3.d(cls, "get" + str + "Bytes", new Class[0]);
                this.f14288g = GeneratedMessageV3.d(cls2, "get" + str + "Bytes", new Class[0]);
                this.f14289h = GeneratedMessageV3.d(cls2, "set" + str + "Bytes", ByteString.class);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRaw(GeneratedMessageV3 generatedMessageV3) {
                return GeneratedMessageV3.e(this.f14287f, generatedMessageV3, new Object[0]);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void set(b bVar, Object obj) {
                if (obj instanceof ByteString) {
                    GeneratedMessageV3.e(this.f14289h, bVar, obj);
                } else {
                    super.set(bVar, obj);
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRaw(b bVar) {
                return GeneratedMessageV3.e(this.f14288g, bVar, new Object[0]);
            }
        }

        public f(Descriptors.Descriptor descriptor, String[] strArr, Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2) {
            this(descriptor, strArr);
            ensureFieldAccessorsInitialized(cls, cls2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a d(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.getContainingType() != this.f14232a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
            if (fieldDescriptor.isExtension()) {
                throw new IllegalArgumentException("This type does not have extensions.");
            }
            return this.f14233b[fieldDescriptor.getIndex()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c e(Descriptors.OneofDescriptor oneofDescriptor) {
            if (oneofDescriptor.getContainingType() == this.f14232a) {
                return this.f14235d[oneofDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        public f ensureFieldAccessorsInitialized(Class<? extends GeneratedMessageV3> cls, Class<? extends b> cls2) {
            if (this.f14236e) {
                return this;
            }
            synchronized (this) {
                try {
                    if (this.f14236e) {
                        return this;
                    }
                    int length = this.f14233b.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        Descriptors.FieldDescriptor fieldDescriptor = this.f14232a.getFields().get(i10);
                        String str = fieldDescriptor.getContainingOneof() != null ? this.f14234c[fieldDescriptor.getContainingOneof().getIndex() + length] : null;
                        if (fieldDescriptor.isRepeated()) {
                            if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                                if (fieldDescriptor.isMapField()) {
                                    this.f14233b[i10] = new b(fieldDescriptor, this.f14234c[i10], cls, cls2);
                                } else {
                                    this.f14233b[i10] = new C0272f(fieldDescriptor, this.f14234c[i10], cls, cls2);
                                }
                            } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                                this.f14233b[i10] = new d(fieldDescriptor, this.f14234c[i10], cls, cls2);
                            } else {
                                this.f14233b[i10] = new e(fieldDescriptor, this.f14234c[i10], cls, cls2);
                            }
                        } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                            this.f14233b[i10] = new i(fieldDescriptor, this.f14234c[i10], cls, cls2, str);
                        } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                            this.f14233b[i10] = new g(fieldDescriptor, this.f14234c[i10], cls, cls2, str);
                        } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.STRING) {
                            this.f14233b[i10] = new j(fieldDescriptor, this.f14234c[i10], cls, cls2, str);
                        } else {
                            this.f14233b[i10] = new h(fieldDescriptor, this.f14234c[i10], cls, cls2, str);
                        }
                        i10++;
                    }
                    int length2 = this.f14235d.length;
                    for (int i11 = 0; i11 < length2; i11++) {
                        this.f14235d[i11] = new c(this.f14232a, i11, this.f14234c[i11 + length], cls, cls2);
                    }
                    this.f14236e = true;
                    this.f14234c = null;
                    return this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Descriptors.Descriptor f14239a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final java.lang.reflect.Method f14240b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final java.lang.reflect.Method f14241c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final java.lang.reflect.Method f14242d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Descriptors.FieldDescriptor f14243e;

            c(Descriptors.Descriptor descriptor, int i10, String str, Class cls, Class cls2) {
                this.f14239a = descriptor;
                Descriptors.OneofDescriptor oneofDescriptor = descriptor.getOneofs().get(i10);
                if (oneofDescriptor.isSynthetic()) {
                    this.f14240b = null;
                    this.f14241c = null;
                    this.f14243e = oneofDescriptor.getFields().get(0);
                } else {
                    this.f14240b = GeneratedMessageV3.d(cls, "get" + str + "Case", new Class[0]);
                    this.f14241c = GeneratedMessageV3.d(cls2, "get" + str + "Case", new Class[0]);
                    this.f14243e = null;
                }
                this.f14242d = GeneratedMessageV3.d(cls2, "clear" + str, new Class[0]);
            }

            public void clear(b bVar) {
                GeneratedMessageV3.e(this.f14242d, bVar, new Object[0]);
            }

            public Descriptors.FieldDescriptor get(GeneratedMessageV3 generatedMessageV3) {
                Descriptors.FieldDescriptor fieldDescriptor = this.f14243e;
                if (fieldDescriptor != null) {
                    if (generatedMessageV3.hasField(fieldDescriptor)) {
                        return this.f14243e;
                    }
                    return null;
                }
                int number = ((Internal.c) GeneratedMessageV3.e(this.f14240b, generatedMessageV3, new Object[0])).getNumber();
                if (number > 0) {
                    return this.f14239a.findFieldByNumber(number);
                }
                return null;
            }

            public boolean has(GeneratedMessageV3 generatedMessageV3) {
                Descriptors.FieldDescriptor fieldDescriptor = this.f14243e;
                return fieldDescriptor != null ? generatedMessageV3.hasField(fieldDescriptor) : ((Internal.c) GeneratedMessageV3.e(this.f14240b, generatedMessageV3, new Object[0])).getNumber() != 0;
            }

            public boolean has(b bVar) {
                Descriptors.FieldDescriptor fieldDescriptor = this.f14243e;
                if (fieldDescriptor != null) {
                    return bVar.hasField(fieldDescriptor);
                }
                return ((Internal.c) GeneratedMessageV3.e(this.f14241c, bVar, new Object[0])).getNumber() != 0;
            }

            public Descriptors.FieldDescriptor get(b bVar) {
                Descriptors.FieldDescriptor fieldDescriptor = this.f14243e;
                if (fieldDescriptor == null) {
                    int number = ((Internal.c) GeneratedMessageV3.e(this.f14241c, bVar, new Object[0])).getNumber();
                    if (number > 0) {
                        return this.f14239a.findFieldByNumber(number);
                    }
                    return null;
                }
                if (bVar.hasField(fieldDescriptor)) {
                    return this.f14243e;
                }
                return null;
            }
        }

        public f(Descriptors.Descriptor descriptor, String[] strArr) {
            this.f14232a = descriptor;
            this.f14234c = strArr;
            this.f14233b = new a[descriptor.getFields().size()];
            this.f14235d = new c[descriptor.getOneofs().size()];
            this.f14236e = false;
        }

        private static final class d extends e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Descriptors.EnumDescriptor f14244c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final java.lang.reflect.Method f14245d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final java.lang.reflect.Method f14246e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f14247f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private java.lang.reflect.Method f14248g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private java.lang.reflect.Method f14249h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private java.lang.reflect.Method f14250i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private java.lang.reflect.Method f14251j;

            d(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2) {
                super(fieldDescriptor, str, cls, cls2);
                this.f14244c = fieldDescriptor.getEnumType();
                this.f14245d = GeneratedMessageV3.d(this.f14252a, "valueOf", Descriptors.EnumValueDescriptor.class);
                this.f14246e = GeneratedMessageV3.d(this.f14252a, "getValueDescriptor", new Class[0]);
                boolean zSupportsUnknownEnumValue = fieldDescriptor.getFile().supportsUnknownEnumValue();
                this.f14247f = zSupportsUnknownEnumValue;
                if (zSupportsUnknownEnumValue) {
                    Class cls3 = Integer.TYPE;
                    this.f14248g = GeneratedMessageV3.d(cls, "get" + str + "Value", cls3);
                    this.f14249h = GeneratedMessageV3.d(cls2, "get" + str + "Value", cls3);
                    this.f14250i = GeneratedMessageV3.d(cls2, "set" + str + "Value", cls3, cls3);
                    this.f14251j = GeneratedMessageV3.d(cls2, ProductAction.ACTION_ADD + str + "Value", cls3);
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void addRepeated(b bVar, Object obj) {
                if (this.f14247f) {
                    GeneratedMessageV3.e(this.f14251j, bVar, Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
                } else {
                    super.addRepeated(bVar, GeneratedMessageV3.e(this.f14245d, null, obj));
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(GeneratedMessageV3 generatedMessageV3) {
                ArrayList arrayList = new ArrayList();
                int repeatedCount = getRepeatedCount(generatedMessageV3);
                for (int i10 = 0; i10 < repeatedCount; i10++) {
                    arrayList.add(getRepeated(generatedMessageV3, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeated(GeneratedMessageV3 generatedMessageV3, int i10) {
                if (!this.f14247f) {
                    return GeneratedMessageV3.e(this.f14246e, super.getRepeated(generatedMessageV3, i10), new Object[0]);
                }
                return this.f14244c.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessageV3.e(this.f14248g, generatedMessageV3, Integer.valueOf(i10))).intValue());
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void setRepeated(b bVar, int i10, Object obj) {
                if (this.f14247f) {
                    GeneratedMessageV3.e(this.f14250i, bVar, Integer.valueOf(i10), Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
                } else {
                    super.setRepeated(bVar, i10, GeneratedMessageV3.e(this.f14245d, null, obj));
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(b bVar) {
                ArrayList arrayList = new ArrayList();
                int repeatedCount = getRepeatedCount(bVar);
                for (int i10 = 0; i10 < repeatedCount; i10++) {
                    arrayList.add(getRepeated(bVar, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.e, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object getRepeated(b bVar, int i10) {
                if (this.f14247f) {
                    return this.f14244c.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessageV3.e(this.f14249h, bVar, Integer.valueOf(i10))).intValue());
                }
                return GeneratedMessageV3.e(this.f14246e, super.getRepeated(bVar, i10), new Object[0]);
            }
        }

        private static final class g extends h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Descriptors.EnumDescriptor f14265f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private java.lang.reflect.Method f14266g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private java.lang.reflect.Method f14267h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f14268i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private java.lang.reflect.Method f14269j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private java.lang.reflect.Method f14270k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private java.lang.reflect.Method f14271l;

            g(Descriptors.FieldDescriptor fieldDescriptor, String str, Class cls, Class cls2, String str2) {
                super(fieldDescriptor, str, cls, cls2, str2);
                this.f14265f = fieldDescriptor.getEnumType();
                this.f14266g = GeneratedMessageV3.d(this.f14272a, "valueOf", Descriptors.EnumValueDescriptor.class);
                this.f14267h = GeneratedMessageV3.d(this.f14272a, "getValueDescriptor", new Class[0]);
                boolean zSupportsUnknownEnumValue = fieldDescriptor.getFile().supportsUnknownEnumValue();
                this.f14268i = zSupportsUnknownEnumValue;
                if (zSupportsUnknownEnumValue) {
                    this.f14269j = GeneratedMessageV3.d(cls, "get" + str + "Value", new Class[0]);
                    this.f14270k = GeneratedMessageV3.d(cls2, "get" + str + "Value", new Class[0]);
                    this.f14271l = GeneratedMessageV3.d(cls2, "set" + str + "Value", Integer.TYPE);
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(GeneratedMessageV3 generatedMessageV3) {
                if (!this.f14268i) {
                    return GeneratedMessageV3.e(this.f14267h, super.get(generatedMessageV3), new Object[0]);
                }
                return this.f14265f.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessageV3.e(this.f14269j, generatedMessageV3, new Object[0])).intValue());
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public void set(b bVar, Object obj) {
                if (this.f14268i) {
                    GeneratedMessageV3.e(this.f14271l, bVar, Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber()));
                } else {
                    super.set(bVar, GeneratedMessageV3.e(this.f14266g, null, obj));
                }
            }

            @Override // com.explorestack.protobuf.GeneratedMessageV3.f.h, com.explorestack.protobuf.GeneratedMessageV3.f.a
            public Object get(b bVar) {
                if (this.f14268i) {
                    return this.f14265f.findValueByNumberCreatingIfUnknown(((Integer) GeneratedMessageV3.e(this.f14270k, bVar, new Object[0])).intValue());
                }
                return GeneratedMessageV3.e(this.f14267h, super.get(bVar), new Object[0]);
            }
        }
    }

    protected GeneratedMessageV3(b bVar) {
        this.unknownFields = bVar.getUnknownFields();
    }

    protected static Internal.i mutableCopy(Internal.i iVar) {
        int size = iVar.size();
        return iVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static <M extends Message> M parseDelimitedWithIOException(a1 a1Var, InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        try {
            return (M) a1Var.parseDelimitedFrom(inputStream, extensionRegistryLite);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.unwrapIOException();
        }
    }

    protected static <M extends Message> M parseWithIOException(a1 a1Var, InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        try {
            return (M) a1Var.parseFrom(inputStream, extensionRegistryLite);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.unwrapIOException();
        }
    }

    protected static Internal.f mutableCopy(Internal.f fVar) {
        int size = fVar.size();
        return fVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static <M extends Message> M parseWithIOException(a1 a1Var, CodedInputStream codedInputStream) throws IOException {
        try {
            return (M) a1Var.parseFrom(codedInputStream);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.unwrapIOException();
        }
    }

    protected static Internal.b mutableCopy(Internal.b bVar) {
        int size = bVar.size();
        return bVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static <M extends Message> M parseWithIOException(a1 a1Var, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        try {
            return (M) a1Var.parseFrom(codedInputStream, extensionRegistryLite);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.unwrapIOException();
        }
    }

    protected static Internal.a mutableCopy(Internal.a aVar) {
        int size = aVar.size();
        return aVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }
}
