package com.explorestack.protobuf;

import androidx.work.WorkInfo;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.MapEntryLite;
import com.explorestack.protobuf.WireFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class BinaryReader implements e1 {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13550a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f13550a = iArr;
            try {
                iArr[WireFormat.FieldType.f14528i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13550a[WireFormat.FieldType.f14532m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13550a[WireFormat.FieldType.f14521a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13550a[WireFormat.FieldType.f14534o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13550a[WireFormat.FieldType.f14527h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13550a[WireFormat.FieldType.f14526g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13550a[WireFormat.FieldType.f14522b.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13550a[WireFormat.FieldType.f14525f.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13550a[WireFormat.FieldType.f14523c.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13550a[WireFormat.FieldType.f14531l.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13550a[WireFormat.FieldType.f14535p.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13550a[WireFormat.FieldType.f14536q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13550a[WireFormat.FieldType.f14537r.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13550a[WireFormat.FieldType.f14538s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13550a[WireFormat.FieldType.f14529j.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13550a[WireFormat.FieldType.f14533n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13550a[WireFormat.FieldType.f14524e.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* synthetic */ BinaryReader(a aVar) {
        this();
    }

    public static BinaryReader newInstance(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z10);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ int getFieldNumber() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ int getTag();

    public abstract int getTotalBytesRead();

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ boolean readBool() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readBoolList(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ ByteString readBytes() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readBytesList(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ double readDouble() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readDoubleList(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ int readEnum() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readEnumList(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ int readFixed32() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readFixed32List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ long readFixed64() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readFixed64List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ float readFloat() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readFloatList(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    @Deprecated
    public abstract /* synthetic */ Object readGroup(Class cls, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    @Deprecated
    public abstract /* synthetic */ Object readGroupBySchemaWithCheck(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    @Deprecated
    public abstract /* synthetic */ void readGroupList(List list, h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    @Deprecated
    public abstract /* synthetic */ void readGroupList(List list, Class cls, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ int readInt32() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readInt32List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ long readInt64() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readInt64List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readMap(Map map, MapEntryLite.b bVar, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ Object readMessage(Class cls, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ Object readMessageBySchemaWithCheck(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readMessageList(List list, h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readMessageList(List list, Class cls, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ int readSFixed32() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readSFixed32List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ long readSFixed64() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readSFixed64List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ int readSInt32() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readSInt32List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ long readSInt64() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readSInt64List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ String readString() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readStringList(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readStringListRequireUtf8(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ String readStringRequireUtf8() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ int readUInt32() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readUInt32List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ long readUInt64() throws IOException;

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ void readUInt64List(List list) throws IOException;

    @Override // com.explorestack.protobuf.e1
    public boolean shouldDiscardUnknownFields() {
        return false;
    }

    @Override // com.explorestack.protobuf.e1
    public abstract /* synthetic */ boolean skipField() throws IOException;

    private static final class b extends BinaryReader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f13551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f13552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f13553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f13554d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f13555e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f13556f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f13557g;

        public b(ByteBuffer byteBuffer, boolean z10) {
            super(null);
            this.f13551a = z10;
            this.f13552b = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f13553c = iArrayOffset;
            this.f13554d = iArrayOffset;
            this.f13555e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        private boolean a() {
            return this.f13553c == this.f13555e;
        }

        private byte b() throws InvalidProtocolBufferException {
            int i10 = this.f13553c;
            if (i10 == this.f13555e) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13552b;
            this.f13553c = i10 + 1;
            return bArr[i10];
        }

        private Object c(WireFormat.FieldType fieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) {
            switch (a.f13550a[fieldType.ordinal()]) {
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

        private Object d(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) {
            int i10 = this.f13557g;
            this.f13557g = WireFormat.a(WireFormat.getTagFieldNumber(this.f13556f), 4);
            try {
                Object objNewInstance = h1Var.newInstance();
                h1Var.mergeFrom(objNewInstance, this, extensionRegistryLite);
                h1Var.makeImmutable(objNewInstance);
                if (this.f13556f == this.f13557g) {
                    return objNewInstance;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } finally {
                this.f13557g = i10;
            }
        }

        private int e() throws InvalidProtocolBufferException {
            l(4);
            return f();
        }

        private int f() {
            int i10 = this.f13553c;
            byte[] bArr = this.f13552b;
            this.f13553c = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        private long g() throws InvalidProtocolBufferException {
            l(8);
            return h();
        }

        private long h() {
            int i10 = this.f13553c;
            byte[] bArr = this.f13552b;
            this.f13553c = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        private Object i(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            int iJ = j();
            l(iJ);
            int i10 = this.f13555e;
            int i11 = this.f13553c + iJ;
            this.f13555e = i11;
            try {
                Object objNewInstance = h1Var.newInstance();
                h1Var.mergeFrom(objNewInstance, this, extensionRegistryLite);
                h1Var.makeImmutable(objNewInstance);
                if (this.f13553c == i11) {
                    return objNewInstance;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } finally {
                this.f13555e = i10;
            }
        }

        private int j() throws InvalidProtocolBufferException {
            int i10;
            int i11 = this.f13553c;
            int i12 = this.f13555e;
            if (i12 == i11) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13552b;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f13553c = i13;
                return b10;
            }
            if (i12 - i13 < 9) {
                return (int) k();
            }
            int i14 = i11 + 2;
            int i15 = (bArr[i13] << 7) ^ b10;
            if (i15 < 0) {
                i10 = i15 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
            } else {
                int i16 = i11 + 3;
                int i17 = (bArr[i14] << 14) ^ i15;
                if (i17 >= 0) {
                    i10 = i17 ^ 16256;
                } else {
                    int i18 = i11 + 4;
                    int i19 = i17 ^ (bArr[i16] << 21);
                    if (i19 < 0) {
                        i10 = (-2080896) ^ i19;
                    } else {
                        i16 = i11 + 5;
                        byte b11 = bArr[i18];
                        int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                        if (b11 < 0) {
                            i18 = i11 + 6;
                            if (bArr[i16] < 0) {
                                i16 = i11 + 7;
                                if (bArr[i18] < 0) {
                                    i18 = i11 + 8;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 9;
                                        if (bArr[i18] < 0) {
                                            int i21 = i11 + 10;
                                            if (bArr[i16] < 0) {
                                                throw InvalidProtocolBufferException.malformedVarint();
                                            }
                                            i14 = i21;
                                            i10 = i20;
                                        }
                                    }
                                }
                            }
                            i10 = i20;
                        }
                        i10 = i20;
                    }
                    i14 = i18;
                }
                i14 = i16;
            }
            this.f13553c = i14;
            return i10;
        }

        private long k() throws InvalidProtocolBufferException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte b10 = b();
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void l(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0 || i10 > this.f13555e - this.f13553c) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void m(int i10) throws InvalidProtocolBufferException {
            if (this.f13553c != i10) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void n(int i10) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if (WireFormat.getTagWireType(this.f13556f) != i10) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        private void o(int i10) throws InvalidProtocolBufferException {
            l(i10);
            this.f13553c += i10;
        }

        private void p() throws InvalidProtocolBufferException {
            int i10 = this.f13557g;
            this.f13557g = WireFormat.a(WireFormat.getTagFieldNumber(this.f13556f), 4);
            while (getFieldNumber() != Integer.MAX_VALUE && skipField()) {
            }
            if (this.f13556f != this.f13557g) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.f13557g = i10;
        }

        private void q() throws InvalidProtocolBufferException {
            int i10 = this.f13555e;
            int i11 = this.f13553c;
            if (i10 - i11 >= 10) {
                byte[] bArr = this.f13552b;
                int i12 = 0;
                while (i12 < 10) {
                    int i13 = i11 + 1;
                    if (bArr[i11] >= 0) {
                        this.f13553c = i13;
                        return;
                    } else {
                        i12++;
                        i11 = i13;
                    }
                }
            }
            r();
        }

        private void r() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (b() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void s(int i10) throws InvalidProtocolBufferException {
            l(i10);
            if ((i10 & 3) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        private void t(int i10) throws InvalidProtocolBufferException {
            l(i10);
            if ((i10 & 7) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public int getFieldNumber() throws IOException {
            if (a()) {
                return Integer.MAX_VALUE;
            }
            int iJ = j();
            this.f13556f = iJ;
            if (iJ == this.f13557g) {
                return Integer.MAX_VALUE;
            }
            return WireFormat.getTagFieldNumber(iJ);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public int getTag() {
            return this.f13556f;
        }

        @Override // com.explorestack.protobuf.BinaryReader
        public int getTotalBytesRead() {
            return this.f13553c - this.f13554d;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public boolean readBool() throws IOException {
            n(0);
            return j() != 0;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readBoolList(List<Boolean> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof BooleanArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iJ = this.f13553c + j();
                    while (this.f13553c < iJ) {
                        list.add(Boolean.valueOf(j() != 0));
                    }
                    m(iJ);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(readBool()));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            BooleanArrayList booleanArrayList = (BooleanArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ2 = this.f13553c + j();
                while (this.f13553c < iJ2) {
                    booleanArrayList.addBoolean(j() != 0);
                }
                m(iJ2);
                return;
            }
            do {
                booleanArrayList.addBoolean(readBool());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public ByteString readBytes() throws IOException {
            n(2);
            int iJ = j();
            if (iJ == 0) {
                return ByteString.EMPTY;
            }
            l(iJ);
            ByteString byteStringWrap = this.f13551a ? ByteString.wrap(this.f13552b, this.f13553c, iJ) : ByteString.copyFrom(this.f13552b, this.f13553c, iJ);
            this.f13553c += iJ;
            return byteStringWrap;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readBytesList(List<ByteString> list) throws IOException {
            int i10;
            if (WireFormat.getTagWireType(this.f13556f) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(readBytes());
                if (a()) {
                    return;
                } else {
                    i10 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i10;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public double readDouble() throws IOException {
            n(1);
            return Double.longBitsToDouble(g());
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readDoubleList(List<Double> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof DoubleArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (a()) {
                            return;
                        } else {
                            i10 = this.f13553c;
                        }
                    } while (j() == this.f13556f);
                    this.f13553c = i10;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ = j();
                t(iJ);
                int i12 = this.f13553c + iJ;
                while (this.f13553c < i12) {
                    list.add(Double.valueOf(Double.longBitsToDouble(h())));
                }
                return;
            }
            DoubleArrayList doubleArrayList = (DoubleArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 1) {
                do {
                    doubleArrayList.addDouble(readDouble());
                    if (a()) {
                        return;
                    } else {
                        i11 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i11;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iJ2 = j();
            t(iJ2);
            int i13 = this.f13553c + iJ2;
            while (this.f13553c < i13) {
                doubleArrayList.addDouble(Double.longBitsToDouble(h()));
            }
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public int readEnum() throws IOException {
            n(0);
            return j();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readEnumList(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iJ = this.f13553c + j();
                    while (this.f13553c < iJ) {
                        list.add(Integer.valueOf(j()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readEnum()));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ2 = this.f13553c + j();
                while (this.f13553c < iJ2) {
                    intArrayList.addInt(j());
                }
                return;
            }
            do {
                intArrayList.addInt(readEnum());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public int readFixed32() throws IOException {
            n(5);
            return e();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readFixed32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 2) {
                    int iJ = j();
                    s(iJ);
                    int i12 = this.f13553c + iJ;
                    while (this.f13553c < i12) {
                        list.add(Integer.valueOf(f()));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Integer.valueOf(readFixed32()));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 2) {
                int iJ2 = j();
                s(iJ2);
                int i13 = this.f13553c + iJ2;
                while (this.f13553c < i13) {
                    intArrayList.addInt(f());
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                intArrayList.addInt(readFixed32());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public long readFixed64() throws IOException {
            n(1);
            return g();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readFixed64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 1) {
                    do {
                        list.add(Long.valueOf(readFixed64()));
                        if (a()) {
                            return;
                        } else {
                            i10 = this.f13553c;
                        }
                    } while (j() == this.f13556f);
                    this.f13553c = i10;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ = j();
                t(iJ);
                int i12 = this.f13553c + iJ;
                while (this.f13553c < i12) {
                    list.add(Long.valueOf(h()));
                }
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 1) {
                do {
                    longArrayList.addLong(readFixed64());
                    if (a()) {
                        return;
                    } else {
                        i11 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i11;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iJ2 = j();
            t(iJ2);
            int i13 = this.f13553c + iJ2;
            while (this.f13553c < i13) {
                longArrayList.addLong(h());
            }
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public float readFloat() throws IOException {
            n(5);
            return Float.intBitsToFloat(e());
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readFloatList(List<Float> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof FloatArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 2) {
                    int iJ = j();
                    s(iJ);
                    int i12 = this.f13553c + iJ;
                    while (this.f13553c < i12) {
                        list.add(Float.valueOf(Float.intBitsToFloat(f())));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            FloatArrayList floatArrayList = (FloatArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 2) {
                int iJ2 = j();
                s(iJ2);
                int i13 = this.f13553c + iJ2;
                while (this.f13553c < i13) {
                    floatArrayList.addFloat(Float.intBitsToFloat(f()));
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                floatArrayList.addFloat(readFloat());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <T> T readGroup(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            n(3);
            return (T) d(Protobuf.getInstance().schemaFor((Class) cls), extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <T> T readGroupBySchemaWithCheck(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            n(3);
            return (T) d(h1Var, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <T> void readGroupList(List<T> list, Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            readGroupList(list, Protobuf.getInstance().schemaFor((Class) cls), extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public int readInt32() throws IOException {
            n(0);
            return j();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readInt32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 0) {
                    do {
                        list.add(Integer.valueOf(readInt32()));
                        if (a()) {
                            return;
                        } else {
                            i10 = this.f13553c;
                        }
                    } while (j() == this.f13556f);
                    this.f13553c = i10;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ = this.f13553c + j();
                while (this.f13553c < iJ) {
                    list.add(Integer.valueOf(j()));
                }
                m(iJ);
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 0) {
                do {
                    intArrayList.addInt(readInt32());
                    if (a()) {
                        return;
                    } else {
                        i11 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i11;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iJ2 = this.f13553c + j();
            while (this.f13553c < iJ2) {
                intArrayList.addInt(j());
            }
            m(iJ2);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public long readInt64() throws IOException {
            n(0);
            return readVarint64();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readInt64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 0) {
                    do {
                        list.add(Long.valueOf(readInt64()));
                        if (a()) {
                            return;
                        } else {
                            i10 = this.f13553c;
                        }
                    } while (j() == this.f13556f);
                    this.f13553c = i10;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ = this.f13553c + j();
                while (this.f13553c < iJ) {
                    list.add(Long.valueOf(readVarint64()));
                }
                m(iJ);
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 0) {
                do {
                    longArrayList.addLong(readInt64());
                    if (a()) {
                        return;
                    } else {
                        i11 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i11;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iJ2 = this.f13553c + j();
            while (this.f13553c < iJ2) {
                longArrayList.addLong(readVarint64());
            }
            m(iJ2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <K, V> void readMap(Map<K, V> map, MapEntryLite.b bVar, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            n(2);
            int iJ = j();
            l(iJ);
            int i10 = this.f13555e;
            this.f13555e = this.f13553c + iJ;
            try {
                Object objC = bVar.f14353b;
                Object objC2 = bVar.f14355d;
                while (true) {
                    int fieldNumber = getFieldNumber();
                    if (fieldNumber == Integer.MAX_VALUE) {
                        map.put(objC, objC2);
                        return;
                    }
                    if (fieldNumber == 1) {
                        objC = c(bVar.f14352a, null, null);
                    } else if (fieldNumber != 2) {
                        try {
                            if (!skipField()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!skipField()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objC2 = c(bVar.f14354c, bVar.f14355d.getClass(), extensionRegistryLite);
                    }
                }
            } finally {
                this.f13555e = i10;
            }
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <T> T readMessage(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            n(2);
            return (T) i(Protobuf.getInstance().schemaFor((Class) cls), extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <T> T readMessageBySchemaWithCheck(h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            n(2);
            return (T) i(h1Var, extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <T> void readMessageList(List<T> list, Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            readMessageList(list, Protobuf.getInstance().schemaFor((Class) cls), extensionRegistryLite);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public int readSFixed32() throws IOException {
            n(5);
            return e();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readSFixed32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 2) {
                    int iJ = j();
                    s(iJ);
                    int i12 = this.f13553c + iJ;
                    while (this.f13553c < i12) {
                        list.add(Integer.valueOf(f()));
                    }
                    return;
                }
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Integer.valueOf(readSFixed32()));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 2) {
                int iJ2 = j();
                s(iJ2);
                int i13 = this.f13553c + iJ2;
                while (this.f13553c < i13) {
                    intArrayList.addInt(f());
                }
                return;
            }
            if (tagWireType2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                intArrayList.addInt(readSFixed32());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public long readSFixed64() throws IOException {
            n(1);
            return g();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readSFixed64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 1) {
                    do {
                        list.add(Long.valueOf(readSFixed64()));
                        if (a()) {
                            return;
                        } else {
                            i10 = this.f13553c;
                        }
                    } while (j() == this.f13556f);
                    this.f13553c = i10;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ = j();
                t(iJ);
                int i12 = this.f13553c + iJ;
                while (this.f13553c < i12) {
                    list.add(Long.valueOf(h()));
                }
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 1) {
                do {
                    longArrayList.addLong(readSFixed64());
                    if (a()) {
                        return;
                    } else {
                        i11 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i11;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iJ2 = j();
            t(iJ2);
            int i13 = this.f13553c + iJ2;
            while (this.f13553c < i13) {
                longArrayList.addLong(h());
            }
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public int readSInt32() throws IOException {
            n(0);
            return CodedInputStream.decodeZigZag32(j());
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readSInt32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iJ = this.f13553c + j();
                    while (this.f13553c < iJ) {
                        list.add(Integer.valueOf(CodedInputStream.decodeZigZag32(j())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readSInt32()));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ2 = this.f13553c + j();
                while (this.f13553c < iJ2) {
                    intArrayList.addInt(CodedInputStream.decodeZigZag32(j()));
                }
                return;
            }
            do {
                intArrayList.addInt(readSInt32());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public long readSInt64() throws IOException {
            n(0);
            return CodedInputStream.decodeZigZag64(readVarint64());
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readSInt64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iJ = this.f13553c + j();
                    while (this.f13553c < iJ) {
                        list.add(Long.valueOf(CodedInputStream.decodeZigZag64(readVarint64())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(readSInt64()));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ2 = this.f13553c + j();
                while (this.f13553c < iJ2) {
                    longArrayList.addLong(CodedInputStream.decodeZigZag64(readVarint64()));
                }
                return;
            }
            do {
                longArrayList.addLong(readSInt64());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public String readString() throws IOException {
            return readStringInternal(false);
        }

        public String readStringInternal(boolean z10) throws IOException {
            n(2);
            int iJ = j();
            if (iJ == 0) {
                return "";
            }
            l(iJ);
            if (z10) {
                byte[] bArr = this.f13552b;
                int i10 = this.f13553c;
                if (!Utf8.isValidUtf8(bArr, i10, i10 + iJ)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            String str = new String(this.f13552b, this.f13553c, iJ, Internal.f14300a);
            this.f13553c += iJ;
            return str;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readStringList(List<String> list) throws IOException {
            readStringListInternal(list, false);
        }

        public void readStringListInternal(List<String> list, boolean z10) throws IOException {
            int i10;
            int i11;
            if (WireFormat.getTagWireType(this.f13556f) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            if (!(list instanceof d0) || z10) {
                do {
                    list.add(readStringInternal(z10));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            d0 d0Var = (d0) list;
            do {
                d0Var.add(readBytes());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readStringListRequireUtf8(List<String> list) throws IOException {
            readStringListInternal(list, true);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public String readStringRequireUtf8() throws IOException {
            return readStringInternal(true);
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public int readUInt32() throws IOException {
            n(0);
            return j();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readUInt32List(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof IntArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType != 0) {
                    if (tagWireType != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iJ = this.f13553c + j();
                    while (this.f13553c < iJ) {
                        list.add(Integer.valueOf(j()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(readUInt32()));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i10;
                return;
            }
            IntArrayList intArrayList = (IntArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 != 0) {
                if (tagWireType2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ2 = this.f13553c + j();
                while (this.f13553c < iJ2) {
                    intArrayList.addInt(j());
                }
                return;
            }
            do {
                intArrayList.addInt(readUInt32());
                if (a()) {
                    return;
                } else {
                    i11 = this.f13553c;
                }
            } while (j() == this.f13556f);
            this.f13553c = i11;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public long readUInt64() throws IOException {
            n(0);
            return readVarint64();
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public void readUInt64List(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof LongArrayList)) {
                int tagWireType = WireFormat.getTagWireType(this.f13556f);
                if (tagWireType == 0) {
                    do {
                        list.add(Long.valueOf(readUInt64()));
                        if (a()) {
                            return;
                        } else {
                            i10 = this.f13553c;
                        }
                    } while (j() == this.f13556f);
                    this.f13553c = i10;
                    return;
                }
                if (tagWireType != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iJ = this.f13553c + j();
                while (this.f13553c < iJ) {
                    list.add(Long.valueOf(readVarint64()));
                }
                m(iJ);
                return;
            }
            LongArrayList longArrayList = (LongArrayList) list;
            int tagWireType2 = WireFormat.getTagWireType(this.f13556f);
            if (tagWireType2 == 0) {
                do {
                    longArrayList.addLong(readUInt64());
                    if (a()) {
                        return;
                    } else {
                        i11 = this.f13553c;
                    }
                } while (j() == this.f13556f);
                this.f13553c = i11;
                return;
            }
            if (tagWireType2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iJ2 = this.f13553c + j();
            while (this.f13553c < iJ2) {
                longArrayList.addLong(readVarint64());
            }
            m(iJ2);
        }

        public long readVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f13553c;
            int i11 = this.f13555e;
            if (i11 == i10) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13552b;
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f13553c = i12;
                return b10;
            }
            if (i11 - i12 < 9) {
                return k();
            }
            int i13 = i10 + 2;
            int i14 = (bArr[i12] << 7) ^ b10;
            if (i14 < 0) {
                j10 = i14 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
            } else {
                int i15 = i10 + 3;
                int i16 = (bArr[i13] << 14) ^ i14;
                if (i16 >= 0) {
                    j10 = i16 ^ 16256;
                    i13 = i15;
                } else {
                    int i17 = i10 + 4;
                    int i18 = i16 ^ (bArr[i15] << 21);
                    if (i18 < 0) {
                        long j13 = (-2080896) ^ i18;
                        i13 = i17;
                        j10 = j13;
                    } else {
                        long j14 = i18;
                        i13 = i10 + 5;
                        long j15 = j14 ^ (((long) bArr[i17]) << 28);
                        if (j15 >= 0) {
                            j12 = 266354560;
                        } else {
                            int i19 = i10 + 6;
                            long j16 = j15 ^ (((long) bArr[i13]) << 35);
                            if (j16 < 0) {
                                j11 = -34093383808L;
                            } else {
                                i13 = i10 + 7;
                                j15 = j16 ^ (((long) bArr[i19]) << 42);
                                if (j15 >= 0) {
                                    j12 = 4363953127296L;
                                } else {
                                    i19 = i10 + 8;
                                    j16 = j15 ^ (((long) bArr[i13]) << 49);
                                    if (j16 < 0) {
                                        j11 = -558586000294016L;
                                    } else {
                                        i13 = i10 + 9;
                                        long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                        if (j17 < 0) {
                                            int i20 = i10 + 10;
                                            if (bArr[i13] < 0) {
                                                throw InvalidProtocolBufferException.malformedVarint();
                                            }
                                            i13 = i20;
                                        }
                                        j10 = j17;
                                    }
                                }
                            }
                            j10 = j16 ^ j11;
                            i13 = i19;
                        }
                        j10 = j15 ^ j12;
                    }
                }
            }
            this.f13553c = i13;
            return j10;
        }

        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public boolean skipField() throws IOException {
            int i10;
            if (a() || (i10 = this.f13556f) == this.f13557g) {
                return false;
            }
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                q();
                return true;
            }
            if (tagWireType == 1) {
                o(8);
                return true;
            }
            if (tagWireType == 2) {
                o(j());
                return true;
            }
            if (tagWireType == 3) {
                p();
                return true;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            o(4);
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <T> void readGroupList(List<T> list, h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i10;
            if (WireFormat.getTagWireType(this.f13556f) == 3) {
                int i11 = this.f13556f;
                do {
                    list.add(d(h1Var, extensionRegistryLite));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == i11);
                this.f13553c = i10;
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.explorestack.protobuf.BinaryReader, com.explorestack.protobuf.e1
        public <T> void readMessageList(List<T> list, h1 h1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i10;
            if (WireFormat.getTagWireType(this.f13556f) == 2) {
                int i11 = this.f13556f;
                do {
                    list.add(i(h1Var, extensionRegistryLite));
                    if (a()) {
                        return;
                    } else {
                        i10 = this.f13553c;
                    }
                } while (j() == i11);
                this.f13553c = i10;
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    private BinaryReader() {
    }
}
