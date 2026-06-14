package com.explorestack.protobuf;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.Writer;
import com.explorestack.protobuf.a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class UnknownFieldSet implements MessageLite {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final UnknownFieldSet f14496c = new UnknownFieldSet(Collections.emptyMap(), Collections.emptyMap());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f14497e = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f14499b;

    public static final class Field {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Field f14500f = newBuilder().build();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f14501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f14502b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f14503c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f14504d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f14505e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Field f14506a;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static a b() {
                a aVar = new a();
                aVar.f14506a = new Field();
                return aVar;
            }

            public a addFixed32(int i10) {
                if (this.f14506a.f14502b == null) {
                    this.f14506a.f14502b = new ArrayList();
                }
                this.f14506a.f14502b.add(Integer.valueOf(i10));
                return this;
            }

            public a addFixed64(long j10) {
                if (this.f14506a.f14503c == null) {
                    this.f14506a.f14503c = new ArrayList();
                }
                this.f14506a.f14503c.add(Long.valueOf(j10));
                return this;
            }

            public a addGroup(UnknownFieldSet unknownFieldSet) {
                if (this.f14506a.f14505e == null) {
                    this.f14506a.f14505e = new ArrayList();
                }
                this.f14506a.f14505e.add(unknownFieldSet);
                return this;
            }

            public a addLengthDelimited(ByteString byteString) {
                if (this.f14506a.f14504d == null) {
                    this.f14506a.f14504d = new ArrayList();
                }
                this.f14506a.f14504d.add(byteString);
                return this;
            }

            public a addVarint(long j10) {
                if (this.f14506a.f14501a == null) {
                    this.f14506a.f14501a = new ArrayList();
                }
                this.f14506a.f14501a.add(Long.valueOf(j10));
                return this;
            }

            public Field build() {
                if (this.f14506a.f14501a == null) {
                    this.f14506a.f14501a = Collections.emptyList();
                } else {
                    Field field = this.f14506a;
                    field.f14501a = Collections.unmodifiableList(field.f14501a);
                }
                if (this.f14506a.f14502b == null) {
                    this.f14506a.f14502b = Collections.emptyList();
                } else {
                    Field field2 = this.f14506a;
                    field2.f14502b = Collections.unmodifiableList(field2.f14502b);
                }
                if (this.f14506a.f14503c == null) {
                    this.f14506a.f14503c = Collections.emptyList();
                } else {
                    Field field3 = this.f14506a;
                    field3.f14503c = Collections.unmodifiableList(field3.f14503c);
                }
                if (this.f14506a.f14504d == null) {
                    this.f14506a.f14504d = Collections.emptyList();
                } else {
                    Field field4 = this.f14506a;
                    field4.f14504d = Collections.unmodifiableList(field4.f14504d);
                }
                if (this.f14506a.f14505e == null) {
                    this.f14506a.f14505e = Collections.emptyList();
                } else {
                    Field field5 = this.f14506a;
                    field5.f14505e = Collections.unmodifiableList(field5.f14505e);
                }
                Field field6 = this.f14506a;
                this.f14506a = null;
                return field6;
            }

            public a clear() {
                this.f14506a = new Field();
                return this;
            }

            public a mergeFrom(Field field) {
                if (!field.f14501a.isEmpty()) {
                    if (this.f14506a.f14501a == null) {
                        this.f14506a.f14501a = new ArrayList();
                    }
                    this.f14506a.f14501a.addAll(field.f14501a);
                }
                if (!field.f14502b.isEmpty()) {
                    if (this.f14506a.f14502b == null) {
                        this.f14506a.f14502b = new ArrayList();
                    }
                    this.f14506a.f14502b.addAll(field.f14502b);
                }
                if (!field.f14503c.isEmpty()) {
                    if (this.f14506a.f14503c == null) {
                        this.f14506a.f14503c = new ArrayList();
                    }
                    this.f14506a.f14503c.addAll(field.f14503c);
                }
                if (!field.f14504d.isEmpty()) {
                    if (this.f14506a.f14504d == null) {
                        this.f14506a.f14504d = new ArrayList();
                    }
                    this.f14506a.f14504d.addAll(field.f14504d);
                }
                if (!field.f14505e.isEmpty()) {
                    if (this.f14506a.f14505e == null) {
                        this.f14506a.f14505e = new ArrayList();
                    }
                    this.f14506a.f14505e.addAll(field.f14505e);
                }
                return this;
            }
        }

        public static Field getDefaultInstance() {
            return f14500f;
        }

        private Object[] l() {
            return new Object[]{this.f14501a, this.f14502b, this.f14503c, this.f14504d, this.f14505e};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(int i10, Writer writer) throws IOException {
            if (writer.fieldOrder() != Writer.FieldOrder.DESCENDING) {
                Iterator it = this.f14504d.iterator();
                while (it.hasNext()) {
                    writer.writeMessageSetItem(i10, (ByteString) it.next());
                }
            } else {
                List list = this.f14504d;
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    writer.writeMessageSetItem(i10, listIterator.previous());
                }
            }
        }

        public static a newBuilder() {
            return a.b();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Field) {
                return Arrays.equals(l(), ((Field) obj).l());
            }
            return false;
        }

        public List<Integer> getFixed32List() {
            return this.f14502b;
        }

        public List<Long> getFixed64List() {
            return this.f14503c;
        }

        public List<UnknownFieldSet> getGroupList() {
            return this.f14505e;
        }

        public List<ByteString> getLengthDelimitedList() {
            return this.f14504d;
        }

        public int getSerializedSize(int i10) {
            Iterator it = this.f14501a.iterator();
            int iComputeGroupSize = 0;
            while (it.hasNext()) {
                iComputeGroupSize += CodedOutputStream.computeUInt64Size(i10, ((Long) it.next()).longValue());
            }
            Iterator it2 = this.f14502b.iterator();
            while (it2.hasNext()) {
                iComputeGroupSize += CodedOutputStream.computeFixed32Size(i10, ((Integer) it2.next()).intValue());
            }
            Iterator it3 = this.f14503c.iterator();
            while (it3.hasNext()) {
                iComputeGroupSize += CodedOutputStream.computeFixed64Size(i10, ((Long) it3.next()).longValue());
            }
            Iterator it4 = this.f14504d.iterator();
            while (it4.hasNext()) {
                iComputeGroupSize += CodedOutputStream.computeBytesSize(i10, (ByteString) it4.next());
            }
            Iterator it5 = this.f14505e.iterator();
            while (it5.hasNext()) {
                iComputeGroupSize += CodedOutputStream.computeGroupSize(i10, (UnknownFieldSet) it5.next());
            }
            return iComputeGroupSize;
        }

        public int getSerializedSizeAsMessageSetExtension(int i10) {
            Iterator it = this.f14504d.iterator();
            int iComputeRawMessageSetExtensionSize = 0;
            while (it.hasNext()) {
                iComputeRawMessageSetExtensionSize += CodedOutputStream.computeRawMessageSetExtensionSize(i10, (ByteString) it.next());
            }
            return iComputeRawMessageSetExtensionSize;
        }

        public List<Long> getVarintList() {
            return this.f14501a;
        }

        public int hashCode() {
            return Arrays.hashCode(l());
        }

        void n(int i10, Writer writer) throws IOException {
            writer.writeInt64List(i10, this.f14501a, false);
            writer.writeFixed32List(i10, this.f14502b, false);
            writer.writeFixed64List(i10, this.f14503c, false);
            writer.writeBytesList(i10, this.f14504d);
            if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
                for (int i11 = 0; i11 < this.f14505e.size(); i11++) {
                    writer.writeStartGroup(i10);
                    ((UnknownFieldSet) this.f14505e.get(i11)).c(writer);
                    writer.writeEndGroup(i10);
                }
                return;
            }
            for (int size = this.f14505e.size() - 1; size >= 0; size--) {
                writer.writeEndGroup(i10);
                ((UnknownFieldSet) this.f14505e.get(size)).c(writer);
                writer.writeStartGroup(i10);
            }
        }

        public ByteString toByteString(int i10) {
            try {
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(getSerializedSize(i10));
                writeTo(i10, codedBuilderNewCodedBuilder.getCodedOutput());
                return codedBuilderNewCodedBuilder.build();
            } catch (IOException e10) {
                throw new RuntimeException("Serializing to a ByteString should never fail with an IOException", e10);
            }
        }

        public void writeAsMessageSetExtensionTo(int i10, CodedOutputStream codedOutputStream) throws IOException {
            Iterator it = this.f14504d.iterator();
            while (it.hasNext()) {
                codedOutputStream.writeRawMessageSetExtension(i10, (ByteString) it.next());
            }
        }

        public void writeTo(int i10, CodedOutputStream codedOutputStream) throws IOException {
            Iterator it = this.f14501a.iterator();
            while (it.hasNext()) {
                codedOutputStream.writeUInt64(i10, ((Long) it.next()).longValue());
            }
            Iterator it2 = this.f14502b.iterator();
            while (it2.hasNext()) {
                codedOutputStream.writeFixed32(i10, ((Integer) it2.next()).intValue());
            }
            Iterator it3 = this.f14503c.iterator();
            while (it3.hasNext()) {
                codedOutputStream.writeFixed64(i10, ((Long) it3.next()).longValue());
            }
            Iterator it4 = this.f14504d.iterator();
            while (it4.hasNext()) {
                codedOutputStream.writeBytes(i10, (ByteString) it4.next());
            }
            Iterator it5 = this.f14505e.iterator();
            while (it5.hasNext()) {
                codedOutputStream.writeGroup(i10, (UnknownFieldSet) it5.next());
            }
        }

        private Field() {
        }

        public static a newBuilder(Field field) {
            return newBuilder().mergeFrom(field);
        }
    }

    public static final class b implements MessageLite.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map f14507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Field.a f14509c;

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b b() {
            b bVar = new b();
            bVar.e();
            return bVar;
        }

        private Field.a c(int i10) {
            Field.a aVar = this.f14509c;
            if (aVar != null) {
                int i11 = this.f14508b;
                if (i10 == i11) {
                    return aVar;
                }
                addField(i11, aVar.build());
            }
            if (i10 == 0) {
                return null;
            }
            Field field = (Field) this.f14507a.get(Integer.valueOf(i10));
            this.f14508b = i10;
            Field.a aVarNewBuilder = Field.newBuilder();
            this.f14509c = aVarNewBuilder;
            if (field != null) {
                aVarNewBuilder.mergeFrom(field);
            }
            return this.f14509c;
        }

        private void e() {
            this.f14507a = Collections.emptyMap();
            this.f14508b = 0;
            this.f14509c = null;
        }

        public b addField(int i10, Field field) {
            if (i10 == 0) {
                throw new IllegalArgumentException("Zero is not a valid field number.");
            }
            if (this.f14509c != null && this.f14508b == i10) {
                this.f14509c = null;
                this.f14508b = 0;
            }
            if (this.f14507a.isEmpty()) {
                this.f14507a = new TreeMap();
            }
            this.f14507a.put(Integer.valueOf(i10), field);
            return this;
        }

        public Map<Integer, Field> asMap() {
            c(0);
            return Collections.unmodifiableMap(this.f14507a);
        }

        public b clearField(int i10) {
            if (i10 == 0) {
                throw new IllegalArgumentException("Zero is not a valid field number.");
            }
            if (this.f14509c != null && this.f14508b == i10) {
                this.f14509c = null;
                this.f14508b = 0;
            }
            if (this.f14507a.containsKey(Integer.valueOf(i10))) {
                this.f14507a.remove(Integer.valueOf(i10));
            }
            return this;
        }

        public boolean hasField(int i10) {
            if (i10 != 0) {
                return i10 == this.f14508b || this.f14507a.containsKey(Integer.valueOf(i10));
            }
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public boolean isInitialized() {
            return true;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return false;
            }
            mergeFrom((InputStream) new a.AbstractC0274a.C0275a(inputStream, CodedInputStream.readRawVarint32(i10, inputStream)));
            return true;
        }

        public b mergeField(int i10, Field field) {
            if (i10 == 0) {
                throw new IllegalArgumentException("Zero is not a valid field number.");
            }
            if (hasField(i10)) {
                c(i10).mergeFrom(field);
            } else {
                addField(i10, field);
            }
            return this;
        }

        public boolean mergeFieldFrom(int i10, CodedInputStream codedInputStream) throws IOException {
            int tagFieldNumber = WireFormat.getTagFieldNumber(i10);
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                c(tagFieldNumber).addVarint(codedInputStream.readInt64());
                return true;
            }
            if (tagWireType == 1) {
                c(tagFieldNumber).addFixed64(codedInputStream.readFixed64());
                return true;
            }
            if (tagWireType == 2) {
                c(tagFieldNumber).addLengthDelimited(codedInputStream.readBytes());
                return true;
            }
            if (tagWireType == 3) {
                b bVarNewBuilder = UnknownFieldSet.newBuilder();
                codedInputStream.readGroup(tagFieldNumber, bVarNewBuilder, ExtensionRegistry.getEmptyRegistry());
                c(tagFieldNumber).addGroup(bVarNewBuilder.build());
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            c(tagFieldNumber).addFixed32(codedInputStream.readFixed32());
            return true;
        }

        public b mergeLengthDelimitedField(int i10, ByteString byteString) {
            if (i10 == 0) {
                throw new IllegalArgumentException("Zero is not a valid field number.");
            }
            c(i10).addLengthDelimited(byteString);
            return this;
        }

        public b mergeVarintField(int i10, int i11) {
            if (i10 == 0) {
                throw new IllegalArgumentException("Zero is not a valid field number.");
            }
            c(i10).addVarint(i11);
            return this;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public UnknownFieldSet build() {
            UnknownFieldSet unknownFieldSet;
            c(0);
            if (this.f14507a.isEmpty()) {
                unknownFieldSet = UnknownFieldSet.getDefaultInstance();
            } else {
                unknownFieldSet = new UnknownFieldSet(Collections.unmodifiableMap(this.f14507a), Collections.unmodifiableMap(((TreeMap) this.f14507a).descendingMap()));
            }
            this.f14507a = null;
            return unknownFieldSet;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public UnknownFieldSet buildPartial() {
            return build();
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b clear() {
            e();
            return this;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public UnknownFieldSet getDefaultInstanceForType() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public b m4617clone() {
            c(0);
            return UnknownFieldSet.newBuilder().mergeFrom(new UnknownFieldSet(this.f14507a, Collections.unmodifiableMap(((TreeMap) this.f14507a).descendingMap())));
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public boolean mergeDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return mergeDelimitedFrom(inputStream);
        }

        public b mergeFrom(UnknownFieldSet unknownFieldSet) {
            if (unknownFieldSet != UnknownFieldSet.getDefaultInstance()) {
                for (Map.Entry entry : unknownFieldSet.f14498a.entrySet()) {
                    mergeField(((Integer) entry.getKey()).intValue(), (Field) entry.getValue());
                }
            }
            return this;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(CodedInputStream codedInputStream) throws IOException {
            int tag;
            do {
                tag = codedInputStream.readTag();
                if (tag == 0) {
                    break;
                }
            } while (mergeFieldFrom(tag, codedInputStream));
            return this;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(ByteString byteString) throws InvalidProtocolBufferException {
            try {
                CodedInputStream codedInputStreamNewCodedInput = byteString.newCodedInput();
                mergeFrom(codedInputStreamNewCodedInput);
                codedInputStreamNewCodedInput.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from a ByteString threw an IOException (should never happen).", e11);
            }
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(byte[] bArr) throws InvalidProtocolBufferException {
            try {
                CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(bArr);
                mergeFrom(codedInputStreamNewInstance);
                codedInputStreamNewInstance.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e11);
            }
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(InputStream inputStream) throws IOException {
            CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(inputStream);
            mergeFrom(codedInputStreamNewInstance);
            codedInputStreamNewInstance.checkLastTagWas(0);
            return this;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return mergeFrom(codedInputStream);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return mergeFrom(byteString);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                CodedInputStream codedInputStreamNewInstance = CodedInputStream.newInstance(bArr, i10, i11);
                mergeFrom(codedInputStreamNewInstance);
                codedInputStreamNewInstance.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e11);
            }
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return mergeFrom(bArr);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(byte[] bArr, int i10, int i11, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return mergeFrom(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public b mergeFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return mergeFrom(inputStream);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder
        public b mergeFrom(MessageLite messageLite) {
            if (messageLite instanceof UnknownFieldSet) {
                return mergeFrom((UnknownFieldSet) messageLite);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    public static final class c extends com.explorestack.protobuf.b {
        @Override // com.explorestack.protobuf.b, com.explorestack.protobuf.a1
        public UnknownFieldSet parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            b bVarNewBuilder = UnknownFieldSet.newBuilder();
            try {
                bVarNewBuilder.mergeFrom(codedInputStream);
                return bVarNewBuilder.buildPartial();
            } catch (InvalidProtocolBufferException e10) {
                throw e10.setUnfinishedMessage(bVarNewBuilder.buildPartial());
            } catch (IOException e11) {
                throw new InvalidProtocolBufferException(e11).setUnfinishedMessage(bVarNewBuilder.buildPartial());
            }
        }
    }

    UnknownFieldSet(Map map, Map map2) {
        this.f14498a = map;
        this.f14499b = map2;
    }

    public static UnknownFieldSet getDefaultInstance() {
        return f14496c;
    }

    public static b newBuilder() {
        return b.b();
    }

    public static UnknownFieldSet parseFrom(CodedInputStream codedInputStream) throws IOException {
        return newBuilder().mergeFrom(codedInputStream).build();
    }

    public Map<Integer, Field> asMap() {
        return this.f14498a;
    }

    void b(Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            for (Map.Entry entry : this.f14499b.entrySet()) {
                ((Field) entry.getValue()).m(((Integer) entry.getKey()).intValue(), writer);
            }
            return;
        }
        for (Map.Entry entry2 : this.f14498a.entrySet()) {
            ((Field) entry2.getValue()).m(((Integer) entry2.getKey()).intValue(), writer);
        }
    }

    void c(Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            for (Map.Entry entry : this.f14499b.entrySet()) {
                ((Field) entry.getValue()).n(((Integer) entry.getKey()).intValue(), writer);
            }
            return;
        }
        for (Map.Entry entry2 : this.f14498a.entrySet()) {
            ((Field) entry2.getValue()).n(((Integer) entry2.getKey()).intValue(), writer);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UnknownFieldSet) && this.f14498a.equals(((UnknownFieldSet) obj).f14498a);
    }

    public Field getField(int i10) {
        Field field = (Field) this.f14498a.get(Integer.valueOf(i10));
        return field == null ? Field.getDefaultInstance() : field;
    }

    @Override // com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int serializedSize = 0;
        for (Map.Entry entry : this.f14498a.entrySet()) {
            serializedSize += ((Field) entry.getValue()).getSerializedSize(((Integer) entry.getKey()).intValue());
        }
        return serializedSize;
    }

    public int getSerializedSizeAsMessageSet() {
        int serializedSizeAsMessageSetExtension = 0;
        for (Map.Entry entry : this.f14498a.entrySet()) {
            serializedSizeAsMessageSetExtension += ((Field) entry.getValue()).getSerializedSizeAsMessageSetExtension(((Integer) entry.getKey()).intValue());
        }
        return serializedSizeAsMessageSetExtension;
    }

    public boolean hasField(int i10) {
        return this.f14498a.containsKey(Integer.valueOf(i10));
    }

    public int hashCode() {
        return this.f14498a.hashCode();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.MessageLite
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamNewInstance = CodedOutputStream.newInstance(bArr);
            writeTo(codedOutputStreamNewInstance);
            codedOutputStreamNewInstance.checkNoSpaceLeft();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e10);
        }
    }

    @Override // com.explorestack.protobuf.MessageLite
    public ByteString toByteString() {
        try {
            ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(getSerializedSize());
            writeTo(codedBuilderNewCodedBuilder.getCodedOutput());
            return codedBuilderNewCodedBuilder.build();
        } catch (IOException e10) {
            throw new RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    public String toString() {
        return TextFormat.printer().printToString(this);
    }

    public void writeAsMessageSetTo(CodedOutputStream codedOutputStream) throws IOException {
        for (Map.Entry entry : this.f14498a.entrySet()) {
            ((Field) entry.getValue()).writeAsMessageSetExtensionTo(((Integer) entry.getKey()).intValue(), codedOutputStream);
        }
    }

    @Override // com.explorestack.protobuf.MessageLite
    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamNewInstance = CodedOutputStream.newInstance(outputStream);
        codedOutputStreamNewInstance.writeRawVarint32(getSerializedSize());
        writeTo(codedOutputStreamNewInstance);
        codedOutputStreamNewInstance.flush();
    }

    @Override // com.explorestack.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (Map.Entry entry : this.f14498a.entrySet()) {
            ((Field) entry.getValue()).writeTo(((Integer) entry.getKey()).intValue(), codedOutputStream);
        }
    }

    public static b newBuilder(UnknownFieldSet unknownFieldSet) {
        return newBuilder().mergeFrom(unknownFieldSet);
    }

    public static UnknownFieldSet parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return newBuilder().mergeFrom(byteString).build();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.n0, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public UnknownFieldSet getDefaultInstanceForType() {
        return f14496c;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final c getParserForType() {
        return f14497e;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public b newBuilderForType() {
        return newBuilder();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public b toBuilder() {
        return newBuilder().mergeFrom(this);
    }

    public static UnknownFieldSet parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return newBuilder().mergeFrom(bArr).build();
    }

    public static UnknownFieldSet parseFrom(InputStream inputStream) throws IOException {
        return newBuilder().mergeFrom(inputStream).build();
    }

    @Override // com.explorestack.protobuf.MessageLite
    public void writeTo(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamNewInstance = CodedOutputStream.newInstance(outputStream);
        writeTo(codedOutputStreamNewInstance);
        codedOutputStreamNewInstance.flush();
    }
}
