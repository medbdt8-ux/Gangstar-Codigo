package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.MapEntryLite;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.WireFormat;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class MapEntry<K, V> extends AbstractMessage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f14338c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile int f14339e;

    public static class b extends AbstractMessage.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f14340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f14341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f14342c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f14343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f14344f;

        private void c(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.getContainingType() == this.f14340a.f14345e) {
                return;
            }
            throw new RuntimeException("Wrong FieldDescriptor \"" + fieldDescriptor.getFullName() + "\" used in message \"" + this.f14340a.f14345e.getFullName());
        }

        public b clearKey() {
            this.f14341b = this.f14340a.f14353b;
            this.f14343e = false;
            return this;
        }

        public b clearValue() {
            this.f14342c = this.f14340a.f14355d;
            this.f14344f = false;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.explorestack.protobuf.MessageOrBuilder
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            TreeMap treeMap = new TreeMap();
            for (Descriptors.FieldDescriptor fieldDescriptor : this.f14340a.f14345e.getFields()) {
                if (hasField(fieldDescriptor)) {
                    treeMap.put(fieldDescriptor, getField(fieldDescriptor));
                }
            }
            return Collections.unmodifiableMap(treeMap);
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return this.f14340a.f14345e;
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            c(fieldDescriptor);
            Object key = fieldDescriptor.getNumber() == 1 ? getKey() : getValue();
            return fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.ENUM ? fieldDescriptor.getEnumType().findValueByNumberCreatingIfUnknown(((Integer) key).intValue()) : key;
        }

        public Object getKey() {
            return this.f14341b;
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        public Object getValue() {
            return this.f14342c;
        }

        @Override // com.explorestack.protobuf.MessageOrBuilder
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            c(fieldDescriptor);
            return fieldDescriptor.getNumber() == 1 ? this.f14343e : this.f14344f;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public boolean isInitialized() {
            return MapEntry.h(this.f14340a, this.f14342c);
        }

        @Override // com.explorestack.protobuf.Message.Builder
        public Message.Builder newBuilderForField(Descriptors.FieldDescriptor fieldDescriptor) {
            c(fieldDescriptor);
            if (fieldDescriptor.getNumber() == 2 && fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                return ((Message) this.f14342c).newBuilderForType();
            }
            throw new RuntimeException("\"" + fieldDescriptor.getFullName() + "\" is not a message value field.");
        }

        public b setKey(Object obj) {
            this.f14341b = obj;
            this.f14343e = true;
            return this;
        }

        @Override // com.explorestack.protobuf.Message.Builder
        public b setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this;
        }

        public b setValue(Object obj) {
            this.f14342c = obj;
            this.f14344f = true;
            return this;
        }

        @Override // com.explorestack.protobuf.Message.Builder
        public b addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.explorestack.protobuf.Message.Builder
        public b clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            c(fieldDescriptor);
            if (fieldDescriptor.getNumber() == 1) {
                clearKey();
            } else {
                clearValue();
            }
            return this;
        }

        @Override // com.explorestack.protobuf.Message.Builder
        public b setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            c(fieldDescriptor);
            if (fieldDescriptor.getNumber() == 1) {
                setKey(obj);
            } else {
                if (fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.ENUM) {
                    obj = Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber());
                } else if (fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && obj != null && !this.f14340a.f14355d.getClass().isInstance(obj)) {
                    obj = ((Message) this.f14340a.f14355d).toBuilder().mergeFrom((Message) obj).build();
                }
                setValue(obj);
            }
            return this;
        }

        @Override // com.explorestack.protobuf.Message.Builder
        public b setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10, Object obj) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        private b(c cVar) {
            this(cVar, cVar.f14353b, cVar.f14355d, false, false);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public MapEntry<Object, Object> build() {
            MapEntry<Object, Object> mapEntryBuildPartial = buildPartial();
            if (mapEntryBuildPartial.isInitialized()) {
                return mapEntryBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) mapEntryBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public MapEntry<Object, Object> buildPartial() {
            return new MapEntry<>(this.f14340a, this.f14341b, this.f14342c);
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public MapEntry<Object, Object> getDefaultInstanceForType() {
            c cVar = this.f14340a;
            return new MapEntry<>(cVar, cVar.f14353b, cVar.f14355d);
        }

        private b(c cVar, Object obj, Object obj2, boolean z10, boolean z11) {
            this.f14340a = cVar;
            this.f14341b = obj;
            this.f14342c = obj2;
            this.f14343e = z10;
            this.f14344f = z11;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.a.AbstractC0274a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public b mo4615clone() {
            return new b(this.f14340a, this.f14341b, this.f14342c, this.f14343e, this.f14344f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends MapEntryLite.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Descriptors.Descriptor f14345e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final a1 f14346f;

        class a extends com.explorestack.protobuf.b {
            a() {
            }

            @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
            public MapEntry<Object, Object> parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new MapEntry<>(c.this, codedInputStream, extensionRegistryLite);
            }
        }

        public c(Descriptors.Descriptor descriptor, MapEntry<Object, Object> mapEntry, WireFormat.FieldType fieldType, WireFormat.FieldType fieldType2) {
            super(fieldType, ((MapEntry) mapEntry).f14336a, fieldType2, ((MapEntry) mapEntry).f14337b);
            this.f14345e = descriptor;
            this.f14346f = new a();
        }
    }

    private void e(Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.getContainingType() == this.f14338c.f14345e) {
            return;
        }
        throw new RuntimeException("Wrong FieldDescriptor \"" + fieldDescriptor.getFullName() + "\" used in message \"" + this.f14338c.f14345e.getFullName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(c cVar, Object obj) {
        if (cVar.f14354c.getJavaType() == WireFormat.JavaType.MESSAGE) {
            return ((MessageLite) obj).isInitialized();
        }
        return true;
    }

    public static <K, V> MapEntry<K, V> newDefaultInstance(Descriptors.Descriptor descriptor, WireFormat.FieldType fieldType, K k10, WireFormat.FieldType fieldType2, V v10) {
        return new MapEntry<>(descriptor, fieldType, k10, fieldType2, v10);
    }

    final c g() {
        return this.f14338c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        TreeMap treeMap = new TreeMap();
        for (Descriptors.FieldDescriptor fieldDescriptor : this.f14338c.f14345e.getFields()) {
            if (hasField(fieldDescriptor)) {
                treeMap.put(fieldDescriptor, getField(fieldDescriptor));
            }
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        return this.f14338c.f14345e;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        e(fieldDescriptor);
        Object key = fieldDescriptor.getNumber() == 1 ? getKey() : getValue();
        return fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.ENUM ? fieldDescriptor.getEnumType().findValueByNumberCreatingIfUnknown(((Integer) key).intValue()) : key;
    }

    public K getKey() {
        return (K) this.f14336a;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a1 getParserForType() {
        return this.f14338c.f14346f;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i10) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        if (this.f14339e != -1) {
            return this.f14339e;
        }
        int iA = MapEntryLite.a(this.f14338c, this.f14336a, this.f14337b);
        this.f14339e = iA;
        return iA;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public UnknownFieldSet getUnknownFields() {
        return UnknownFieldSet.getDefaultInstance();
    }

    public V getValue() {
        return (V) this.f14337b;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        e(fieldDescriptor);
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public boolean isInitialized() {
        return h(this.f14338c, this.f14337b);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        MapEntryLite.e(codedOutputStream, this.f14338c, this.f14336a, this.f14337b);
    }

    private MapEntry(Descriptors.Descriptor descriptor, WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f14339e = -1;
        this.f14336a = obj;
        this.f14337b = obj2;
        this.f14338c = new c(descriptor, this, fieldType, fieldType2);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.a, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public MapEntry<K, V> getDefaultInstanceForType() {
        c cVar = this.f14338c;
        return new MapEntry<>(cVar, cVar.f14353b, cVar.f14355d);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public b newBuilderForType() {
        return new b(this.f14338c);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public b toBuilder() {
        return new b(this.f14338c, this.f14336a, this.f14337b, true, true);
    }

    private MapEntry(c cVar, Object obj, Object obj2) {
        this.f14339e = -1;
        this.f14336a = obj;
        this.f14337b = obj2;
        this.f14338c = cVar;
    }

    private MapEntry(c cVar, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        this.f14339e = -1;
        try {
            this.f14338c = cVar;
            Map.Entry entryC = MapEntryLite.c(codedInputStream, cVar, extensionRegistryLite);
            this.f14336a = entryC.getKey();
            this.f14337b = entryC.getValue();
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(this);
        } catch (IOException e11) {
            throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(this);
        }
    }
}
