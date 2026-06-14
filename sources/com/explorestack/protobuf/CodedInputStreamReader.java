package com.explorestack.protobuf;

import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.WireFormat;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class CodedInputStreamReader implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedInputStream f13635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13638d = 0;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13639a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f13639a = iArr;
            try {
                iArr[WireFormat.FieldType.f14528i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13639a[WireFormat.FieldType.f14532m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13639a[WireFormat.FieldType.f14521a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13639a[WireFormat.FieldType.f14534o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13639a[WireFormat.FieldType.f14527h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13639a[WireFormat.FieldType.f14526g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13639a[WireFormat.FieldType.f14522b.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13639a[WireFormat.FieldType.f14525f.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13639a[WireFormat.FieldType.f14523c.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13639a[WireFormat.FieldType.f14531l.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13639a[WireFormat.FieldType.f14535p.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13639a[WireFormat.FieldType.f14536q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13639a[WireFormat.FieldType.f14537r.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13639a[WireFormat.FieldType.f14538s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13639a[WireFormat.FieldType.f14529j.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13639a[WireFormat.FieldType.f14533n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13639a[WireFormat.FieldType.f14524e.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private CodedInputStreamReader(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal.b(codedInputStream, "input");
        this.f13635a = codedInputStream2;
        codedInputStream2.f13591d = this;
    }

    private Object a(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
        switch (a.f13639a[fieldType.ordinal()]) {
            case 1:
                return Boolean.valueOf(readBool());
            case 2:
                return readBytes();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(readEnum());
            case 5:
                return Integer.valueOf(readFixed32());
            case 6:
                return Long.valueOf(readFixed64());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(readInt32());
            case 9:
                return Long.valueOf(readInt64());
            case 10:
                return readMessage(cls, extensionRegistryLite);
            case 11:
                return Integer.valueOf(readSFixed32());
            case 12:
                return Long.valueOf(readSFixed64());
            case 13:
                return Integer.valueOf(readSInt32());
            case 14:
                return Long.valueOf(readSInt64());
            case 15:
                return readStringRequireUtf8();
            case 16:
                return Integer.valueOf(readUInt32());
            case 17:
                return Long.valueOf(readUInt64());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private Object b(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) {
        int i10 = this.f13637c;
        this.f13637c = WireFormat.a(WireFormat.getTagFieldNumber(this.f13636b), 4);
        try {
            Object objNewInstance = h1Var.newInstance();
            h1Var.mergeFrom(objNewInstance, this, extensionRegistryLite);
            h1Var.makeImmutable(objNewInstance);
            if (this.f13636b == this.f13637c) {
                return objNewInstance;
            }
            throw InvalidProtocolBufferException.parseFailure();
        } finally {
            this.f13637c = i10;
        }
    }

    private Object c(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int uInt32 = this.f13635a.readUInt32();
        CodedInputStream codedInputStream = this.f13635a;
        if (codedInputStream.f13588a >= codedInputStream.f13589b) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iPushLimit = codedInputStream.pushLimit(uInt32);
        Object objNewInstance = h1Var.newInstance();
        this.f13635a.f13588a++;
        h1Var.mergeFrom(objNewInstance, this, extensionRegistryLite);
        h1Var.makeImmutable(objNewInstance);
        this.f13635a.checkLastTagWas(0);
        r5.f13588a--;
        this.f13635a.popLimit(iPushLimit);
        return objNewInstance;
    }

    private void d(int i10) throws InvalidProtocolBufferException {
        if (this.f13635a.getTotalBytesRead() != i10) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private void e(int i10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (WireFormat.getTagWireType(this.f13636b) != i10) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    private void f(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public static CodedInputStreamReader forCodedInput(CodedInputStream codedInputStream) {
        CodedInputStreamReader codedInputStreamReader = codedInputStream.f13591d;
        return codedInputStreamReader != null ? codedInputStreamReader : new CodedInputStreamReader(codedInputStream);
    }

    private void g(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.explorestack.protobuf.e1
    public int getFieldNumber() throws IOException {
        int i10 = this.f13638d;
        if (i10 != 0) {
            this.f13636b = i10;
            this.f13638d = 0;
        } else {
            this.f13636b = this.f13635a.readTag();
        }
        int i11 = this.f13636b;
        if (i11 == 0 || i11 == this.f13637c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.getTagFieldNumber(i11);
    }

    @Override // com.explorestack.protobuf.e1
    public int getTag() {
        return this.f13636b;
    }

    @Override // com.explorestack.protobuf.e1
    public boolean readBool() throws IOException {
        e(0);
        return this.f13635a.readBool();
    }

    @Override // com.explorestack.protobuf.e1
    public void readBoolList(List<Boolean> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof BooleanArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 0) {
                do {
                    list.add(Boolean.valueOf(this.f13635a.readBool()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
            do {
                list.add(Boolean.valueOf(this.f13635a.readBool()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            d(totalBytesRead);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 0) {
            do {
                booleanArrayList.addBoolean(this.f13635a.readBool());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
        do {
            booleanArrayList.addBoolean(this.f13635a.readBool());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
        d(totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public ByteString readBytes() throws IOException {
        e(2);
        return this.f13635a.readBytes();
    }

    @Override // com.explorestack.protobuf.e1
    public void readBytesList(List<ByteString> list) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.f13636b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(readBytes());
            if (this.f13635a.isAtEnd()) {
                return;
            } else {
                tag = this.f13635a.readTag();
            }
        } while (tag == this.f13636b);
        this.f13638d = tag;
    }

    @Override // com.explorestack.protobuf.e1
    public double readDouble() throws IOException {
        e(1);
        return this.f13635a.readDouble();
    }

    @Override // com.explorestack.protobuf.e1
    public void readDoubleList(List<Double> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof DoubleArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 1) {
                do {
                    list.add(Double.valueOf(this.f13635a.readDouble()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.f13635a.readUInt32();
            g(uInt32);
            int totalBytesRead = this.f13635a.getTotalBytesRead() + uInt32;
            do {
                list.add(Double.valueOf(this.f13635a.readDouble()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 1) {
            do {
                doubleArrayList.addDouble(this.f13635a.readDouble());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt322 = this.f13635a.readUInt32();
        g(uInt322);
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + uInt322;
        do {
            doubleArrayList.addDouble(this.f13635a.readDouble());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public int readEnum() throws IOException {
        e(0);
        return this.f13635a.readEnum();
    }

    @Override // com.explorestack.protobuf.e1
    public void readEnumList(List<Integer> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.f13635a.readEnum()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
            do {
                list.add(Integer.valueOf(this.f13635a.readEnum()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            d(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.f13635a.readEnum());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
        do {
            intArrayList.addInt(this.f13635a.readEnum());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
        d(totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public int readFixed32() throws IOException {
        e(5);
        return this.f13635a.readFixed32();
    }

    @Override // com.explorestack.protobuf.e1
    public void readFixed32List(List<Integer> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 2) {
                int uInt32 = this.f13635a.readUInt32();
                f(uInt32);
                int totalBytesRead = this.f13635a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Integer.valueOf(this.f13635a.readFixed32()));
                } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f13635a.readFixed32()));
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag = this.f13635a.readTag();
                }
            } while (tag == this.f13636b);
            this.f13638d = tag;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 2) {
            int uInt322 = this.f13635a.readUInt32();
            f(uInt322);
            int totalBytesRead2 = this.f13635a.getTotalBytesRead() + uInt322;
            do {
                intArrayList.addInt(this.f13635a.readFixed32());
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            intArrayList.addInt(this.f13635a.readFixed32());
            if (this.f13635a.isAtEnd()) {
                return;
            } else {
                tag2 = this.f13635a.readTag();
            }
        } while (tag2 == this.f13636b);
        this.f13638d = tag2;
    }

    @Override // com.explorestack.protobuf.e1
    public long readFixed64() throws IOException {
        e(1);
        return this.f13635a.readFixed64();
    }

    @Override // com.explorestack.protobuf.e1
    public void readFixed64List(List<Long> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 1) {
                do {
                    list.add(Long.valueOf(this.f13635a.readFixed64()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.f13635a.readUInt32();
            g(uInt32);
            int totalBytesRead = this.f13635a.getTotalBytesRead() + uInt32;
            do {
                list.add(Long.valueOf(this.f13635a.readFixed64()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 1) {
            do {
                longArrayList.addLong(this.f13635a.readFixed64());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt322 = this.f13635a.readUInt32();
        g(uInt322);
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + uInt322;
        do {
            longArrayList.addLong(this.f13635a.readFixed64());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public float readFloat() throws IOException {
        e(5);
        return this.f13635a.readFloat();
    }

    @Override // com.explorestack.protobuf.e1
    public void readFloatList(List<Float> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof FloatArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 2) {
                int uInt32 = this.f13635a.readUInt32();
                f(uInt32);
                int totalBytesRead = this.f13635a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Float.valueOf(this.f13635a.readFloat()));
                } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(this.f13635a.readFloat()));
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag = this.f13635a.readTag();
                }
            } while (tag == this.f13636b);
            this.f13638d = tag;
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 2) {
            int uInt322 = this.f13635a.readUInt32();
            f(uInt322);
            int totalBytesRead2 = this.f13635a.getTotalBytesRead() + uInt322;
            do {
                floatArrayList.addFloat(this.f13635a.readFloat());
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            floatArrayList.addFloat(this.f13635a.readFloat());
            if (this.f13635a.isAtEnd()) {
                return;
            } else {
                tag2 = this.f13635a.readTag();
            }
        } while (tag2 == this.f13636b);
        this.f13638d = tag2;
    }

    @Override // com.explorestack.protobuf.e1
    public <T> T readGroup(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        e(3);
        return (T) b(Protobuf.getInstance().schemaFor((Class) cls), extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.e1
    public <T> T readGroupBySchemaWithCheck(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        e(3);
        return (T) b(h1Var, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.e1
    public <T> void readGroupList(List<T> list, Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        readGroupList(list, Protobuf.getInstance().schemaFor((Class) cls), extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.e1
    public int readInt32() throws IOException {
        e(0);
        return this.f13635a.readInt32();
    }

    @Override // com.explorestack.protobuf.e1
    public void readInt32List(List<Integer> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.f13635a.readInt32()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
            do {
                list.add(Integer.valueOf(this.f13635a.readInt32()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            d(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.f13635a.readInt32());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
        do {
            intArrayList.addInt(this.f13635a.readInt32());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
        d(totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public long readInt64() throws IOException {
        e(0);
        return this.f13635a.readInt64();
    }

    @Override // com.explorestack.protobuf.e1
    public void readInt64List(List<Long> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.f13635a.readInt64()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
            do {
                list.add(Long.valueOf(this.f13635a.readInt64()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            d(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.f13635a.readInt64());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
        do {
            longArrayList.addLong(this.f13635a.readInt64());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
        d(totalBytesRead2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.f13635a.popLimit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.explorestack.protobuf.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <K, V> void readMap(java.util.Map<K, V> r8, com.explorestack.protobuf.MapEntryLite.b r9, com.explorestack.protobuf.ExtensionRegistryLite r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.e(r0)
            com.explorestack.protobuf.CodedInputStream r1 = r7.f13635a
            int r1 = r1.readUInt32()
            com.explorestack.protobuf.CodedInputStream r2 = r7.f13635a
            int r1 = r2.pushLimit(r1)
            java.lang.Object r2 = r9.f14353b
            java.lang.Object r3 = r9.f14355d
        L14:
            int r4 = r7.getFieldNumber()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            com.explorestack.protobuf.CodedInputStream r5 = r7.f13635a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.isAtEnd()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            com.explorestack.protobuf.InvalidProtocolBufferException r4 = new com.explorestack.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            com.explorestack.protobuf.WireFormat$FieldType r4 = r9.f14354c     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r5 = r9.f14355d     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r3 = r7.a(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L49:
            com.explorestack.protobuf.WireFormat$FieldType r4 = r9.f14352a     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r5 = 0
            java.lang.Object r2 = r7.a(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a com.explorestack.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L51:
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            com.explorestack.protobuf.InvalidProtocolBufferException r8 = new com.explorestack.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            com.explorestack.protobuf.CodedInputStream r8 = r7.f13635a
            r8.popLimit(r1)
            return
        L67:
            com.explorestack.protobuf.CodedInputStream r9 = r7.f13635a
            r9.popLimit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.CodedInputStreamReader.readMap(java.util.Map, com.explorestack.protobuf.MapEntryLite$b, com.explorestack.protobuf.ExtensionRegistryLite):void");
    }

    @Override // com.explorestack.protobuf.e1
    public <T> T readMessage(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        e(2);
        return (T) c(Protobuf.getInstance().schemaFor((Class) cls), extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.e1
    public <T> T readMessageBySchemaWithCheck(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        e(2);
        return (T) c(h1Var, extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.e1
    public <T> void readMessageList(List<T> list, Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        readMessageList(list, Protobuf.getInstance().schemaFor((Class) cls), extensionRegistryLite);
    }

    @Override // com.explorestack.protobuf.e1
    public int readSFixed32() throws IOException {
        e(5);
        return this.f13635a.readSFixed32();
    }

    @Override // com.explorestack.protobuf.e1
    public void readSFixed32List(List<Integer> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 2) {
                int uInt32 = this.f13635a.readUInt32();
                f(uInt32);
                int totalBytesRead = this.f13635a.getTotalBytesRead() + uInt32;
                do {
                    list.add(Integer.valueOf(this.f13635a.readSFixed32()));
                } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
                return;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f13635a.readSFixed32()));
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag = this.f13635a.readTag();
                }
            } while (tag == this.f13636b);
            this.f13638d = tag;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 2) {
            int uInt322 = this.f13635a.readUInt32();
            f(uInt322);
            int totalBytesRead2 = this.f13635a.getTotalBytesRead() + uInt322;
            do {
                intArrayList.addInt(this.f13635a.readSFixed32());
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
            return;
        }
        if (tagWireType2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            intArrayList.addInt(this.f13635a.readSFixed32());
            if (this.f13635a.isAtEnd()) {
                return;
            } else {
                tag2 = this.f13635a.readTag();
            }
        } while (tag2 == this.f13636b);
        this.f13638d = tag2;
    }

    @Override // com.explorestack.protobuf.e1
    public long readSFixed64() throws IOException {
        e(1);
        return this.f13635a.readSFixed64();
    }

    @Override // com.explorestack.protobuf.e1
    public void readSFixed64List(List<Long> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 1) {
                do {
                    list.add(Long.valueOf(this.f13635a.readSFixed64()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int uInt32 = this.f13635a.readUInt32();
            g(uInt32);
            int totalBytesRead = this.f13635a.getTotalBytesRead() + uInt32;
            do {
                list.add(Long.valueOf(this.f13635a.readSFixed64()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 1) {
            do {
                longArrayList.addLong(this.f13635a.readSFixed64());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt322 = this.f13635a.readUInt32();
        g(uInt322);
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + uInt322;
        do {
            longArrayList.addLong(this.f13635a.readSFixed64());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public int readSInt32() throws IOException {
        e(0);
        return this.f13635a.readSInt32();
    }

    @Override // com.explorestack.protobuf.e1
    public void readSInt32List(List<Integer> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.f13635a.readSInt32()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
            do {
                list.add(Integer.valueOf(this.f13635a.readSInt32()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            d(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.f13635a.readSInt32());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
        do {
            intArrayList.addInt(this.f13635a.readSInt32());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
        d(totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public long readSInt64() throws IOException {
        e(0);
        return this.f13635a.readSInt64();
    }

    @Override // com.explorestack.protobuf.e1
    public void readSInt64List(List<Long> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.f13635a.readSInt64()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
            do {
                list.add(Long.valueOf(this.f13635a.readSInt64()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            d(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.f13635a.readSInt64());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
        do {
            longArrayList.addLong(this.f13635a.readSInt64());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
        d(totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public String readString() throws IOException {
        e(2);
        return this.f13635a.readString();
    }

    @Override // com.explorestack.protobuf.e1
    public void readStringList(List<String> list) throws IOException {
        readStringListInternal(list, false);
    }

    public void readStringListInternal(List<String> list, boolean z10) throws IOException {
        int tag;
        int tag2;
        if (WireFormat.getTagWireType(this.f13636b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        if (!(list instanceof d0) || z10) {
            do {
                list.add(z10 ? readStringRequireUtf8() : readString());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag = this.f13635a.readTag();
                }
            } while (tag == this.f13636b);
            this.f13638d = tag;
            return;
        }
        d0 d0Var = (d0) list;
        do {
            d0Var.add(readBytes());
            if (this.f13635a.isAtEnd()) {
                return;
            } else {
                tag2 = this.f13635a.readTag();
            }
        } while (tag2 == this.f13636b);
        this.f13638d = tag2;
    }

    @Override // com.explorestack.protobuf.e1
    public void readStringListRequireUtf8(List<String> list) throws IOException {
        readStringListInternal(list, true);
    }

    @Override // com.explorestack.protobuf.e1
    public String readStringRequireUtf8() throws IOException {
        e(2);
        return this.f13635a.readStringRequireUtf8();
    }

    @Override // com.explorestack.protobuf.e1
    public int readUInt32() throws IOException {
        e(0);
        return this.f13635a.readUInt32();
    }

    @Override // com.explorestack.protobuf.e1
    public void readUInt32List(List<Integer> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof IntArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 0) {
                do {
                    list.add(Integer.valueOf(this.f13635a.readUInt32()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
            do {
                list.add(Integer.valueOf(this.f13635a.readUInt32()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            d(totalBytesRead);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 0) {
            do {
                intArrayList.addInt(this.f13635a.readUInt32());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
        do {
            intArrayList.addInt(this.f13635a.readUInt32());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
        d(totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public long readUInt64() throws IOException {
        e(0);
        return this.f13635a.readUInt64();
    }

    @Override // com.explorestack.protobuf.e1
    public void readUInt64List(List<Long> list) throws IOException {
        int tag;
        int tag2;
        if (!(list instanceof LongArrayList)) {
            int tagWireType = WireFormat.getTagWireType(this.f13636b);
            if (tagWireType == 0) {
                do {
                    list.add(Long.valueOf(this.f13635a.readUInt64()));
                    if (this.f13635a.isAtEnd()) {
                        return;
                    } else {
                        tag = this.f13635a.readTag();
                    }
                } while (tag == this.f13636b);
                this.f13638d = tag;
                return;
            }
            if (tagWireType != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int totalBytesRead = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
            do {
                list.add(Long.valueOf(this.f13635a.readUInt64()));
            } while (this.f13635a.getTotalBytesRead() < totalBytesRead);
            d(totalBytesRead);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int tagWireType2 = WireFormat.getTagWireType(this.f13636b);
        if (tagWireType2 == 0) {
            do {
                longArrayList.addLong(this.f13635a.readUInt64());
                if (this.f13635a.isAtEnd()) {
                    return;
                } else {
                    tag2 = this.f13635a.readTag();
                }
            } while (tag2 == this.f13636b);
            this.f13638d = tag2;
            return;
        }
        if (tagWireType2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead2 = this.f13635a.getTotalBytesRead() + this.f13635a.readUInt32();
        do {
            longArrayList.addLong(this.f13635a.readUInt64());
        } while (this.f13635a.getTotalBytesRead() < totalBytesRead2);
        d(totalBytesRead2);
    }

    @Override // com.explorestack.protobuf.e1
    public boolean shouldDiscardUnknownFields() {
        return this.f13635a.e();
    }

    @Override // com.explorestack.protobuf.e1
    public boolean skipField() throws IOException {
        int i10;
        if (this.f13635a.isAtEnd() || (i10 = this.f13636b) == this.f13637c) {
            return false;
        }
        return this.f13635a.skipField(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.explorestack.protobuf.e1
    public <T> void readGroupList(List<T> list, h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.f13636b) == 3) {
            int i10 = this.f13636b;
            do {
                list.add(b(h1Var, extensionRegistryLite));
                if (this.f13635a.isAtEnd() || this.f13638d != 0) {
                    return;
                } else {
                    tag = this.f13635a.readTag();
                }
            } while (tag == i10);
            this.f13638d = tag;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.explorestack.protobuf.e1
    public <T> void readMessageList(List<T> list, h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int tag;
        if (WireFormat.getTagWireType(this.f13636b) == 2) {
            int i10 = this.f13636b;
            do {
                list.add(c(h1Var, extensionRegistryLite));
                if (this.f13635a.isAtEnd() || this.f13638d != 0) {
                    return;
                } else {
                    tag = this.f13635a.readTag();
                }
            } while (tag == i10);
            this.f13638d = tag;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }
}
