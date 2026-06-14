package com.explorestack.protobuf;

import com.explorestack.protobuf.Writer;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class UnknownFieldSetLite {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final UnknownFieldSetLite f14510f = new UnknownFieldSetLite(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f14512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f14513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14515e;

    private UnknownFieldSetLite() {
        this(0, new int[8], new Object[8], true);
    }

    private void b() {
        int i10 = this.f14511a;
        int[] iArr = this.f14512b;
        if (i10 == iArr.length) {
            int i11 = i10 + (i10 < 4 ? 8 : i10 >> 1);
            this.f14512b = Arrays.copyOf(iArr, i11);
            this.f14513c = Arrays.copyOf(this.f14513c, i11);
        }
    }

    private static int c(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    private static int d(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    static UnknownFieldSetLite e(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        int i10 = unknownFieldSetLite.f14511a + unknownFieldSetLite2.f14511a;
        int[] iArrCopyOf = Arrays.copyOf(unknownFieldSetLite.f14512b, i10);
        System.arraycopy(unknownFieldSetLite2.f14512b, 0, iArrCopyOf, unknownFieldSetLite.f14511a, unknownFieldSetLite2.f14511a);
        Object[] objArrCopyOf = Arrays.copyOf(unknownFieldSetLite.f14513c, i10);
        System.arraycopy(unknownFieldSetLite2.f14513c, 0, objArrCopyOf, unknownFieldSetLite.f14511a, unknownFieldSetLite2.f14511a);
        return new UnknownFieldSetLite(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static UnknownFieldSetLite f() {
        return new UnknownFieldSetLite();
    }

    private static boolean g(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static UnknownFieldSetLite getDefaultInstance() {
        return f14510f;
    }

    private static boolean j(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static void l(int i10, Object obj, Writer writer) throws IOException {
        int tagFieldNumber = WireFormat.getTagFieldNumber(i10);
        int tagWireType = WireFormat.getTagWireType(i10);
        if (tagWireType == 0) {
            writer.writeInt64(tagFieldNumber, ((Long) obj).longValue());
            return;
        }
        if (tagWireType == 1) {
            writer.writeFixed64(tagFieldNumber, ((Long) obj).longValue());
            return;
        }
        if (tagWireType == 2) {
            writer.writeBytes(tagFieldNumber, (ByteString) obj);
            return;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
            }
            writer.writeFixed32(tagFieldNumber, ((Integer) obj).intValue());
        } else if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            writer.writeStartGroup(tagFieldNumber);
            ((UnknownFieldSetLite) obj).writeTo(writer);
            writer.writeEndGroup(tagFieldNumber);
        } else {
            writer.writeEndGroup(tagFieldNumber);
            ((UnknownFieldSetLite) obj).writeTo(writer);
            writer.writeStartGroup(tagFieldNumber);
        }
    }

    void a() {
        if (!this.f14515e) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnknownFieldSetLite)) {
            return false;
        }
        UnknownFieldSetLite unknownFieldSetLite = (UnknownFieldSetLite) obj;
        int i10 = this.f14511a;
        return i10 == unknownFieldSetLite.f14511a && j(this.f14512b, unknownFieldSetLite.f14512b, i10) && g(this.f14513c, unknownFieldSetLite.f14513c, this.f14511a);
    }

    public int getSerializedSize() {
        int iComputeUInt64Size;
        int i10 = this.f14514d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f14511a; i12++) {
            int i13 = this.f14512b[i12];
            int tagFieldNumber = WireFormat.getTagFieldNumber(i13);
            int tagWireType = WireFormat.getTagWireType(i13);
            if (tagWireType == 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt64Size(tagFieldNumber, ((Long) this.f14513c[i12]).longValue());
            } else if (tagWireType == 1) {
                iComputeUInt64Size = CodedOutputStream.computeFixed64Size(tagFieldNumber, ((Long) this.f14513c[i12]).longValue());
            } else if (tagWireType == 2) {
                iComputeUInt64Size = CodedOutputStream.computeBytesSize(tagFieldNumber, (ByteString) this.f14513c[i12]);
            } else if (tagWireType == 3) {
                iComputeUInt64Size = (CodedOutputStream.computeTagSize(tagFieldNumber) * 2) + ((UnknownFieldSetLite) this.f14513c[i12]).getSerializedSize();
            } else {
                if (tagWireType != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                }
                iComputeUInt64Size = CodedOutputStream.computeFixed32Size(tagFieldNumber, ((Integer) this.f14513c[i12]).intValue());
            }
            i11 += iComputeUInt64Size;
        }
        this.f14514d = i11;
        return i11;
    }

    public int getSerializedSizeAsMessageSet() {
        int i10 = this.f14514d;
        if (i10 != -1) {
            return i10;
        }
        int iComputeRawMessageSetExtensionSize = 0;
        for (int i11 = 0; i11 < this.f14511a; i11++) {
            iComputeRawMessageSetExtensionSize += CodedOutputStream.computeRawMessageSetExtensionSize(WireFormat.getTagFieldNumber(this.f14512b[i11]), (ByteString) this.f14513c[i11]);
        }
        this.f14514d = iComputeRawMessageSetExtensionSize;
        return iComputeRawMessageSetExtensionSize;
    }

    final void h(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f14511a; i11++) {
            o0.c(sb2, i10, String.valueOf(WireFormat.getTagFieldNumber(this.f14512b[i11])), this.f14513c[i11]);
        }
    }

    public int hashCode() {
        int i10 = this.f14511a;
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + i10) * 31) + c(this.f14512b, i10)) * 31) + d(this.f14513c, this.f14511a);
    }

    void i(int i10, Object obj) {
        a();
        b();
        int[] iArr = this.f14512b;
        int i11 = this.f14511a;
        iArr[i11] = i10;
        this.f14513c[i11] = obj;
        this.f14511a = i11 + 1;
    }

    void k(Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            for (int i10 = this.f14511a - 1; i10 >= 0; i10--) {
                writer.writeMessageSetItem(WireFormat.getTagFieldNumber(this.f14512b[i10]), this.f14513c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f14511a; i11++) {
            writer.writeMessageSetItem(WireFormat.getTagFieldNumber(this.f14512b[i11]), this.f14513c[i11]);
        }
    }

    public void makeImmutable() {
        this.f14515e = false;
    }

    public void writeAsMessageSetTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f14511a; i10++) {
            codedOutputStream.writeRawMessageSetExtension(WireFormat.getTagFieldNumber(this.f14512b[i10]), (ByteString) this.f14513c[i10]);
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f14511a; i10++) {
            int i11 = this.f14512b[i10];
            int tagFieldNumber = WireFormat.getTagFieldNumber(i11);
            int tagWireType = WireFormat.getTagWireType(i11);
            if (tagWireType == 0) {
                codedOutputStream.writeUInt64(tagFieldNumber, ((Long) this.f14513c[i10]).longValue());
            } else if (tagWireType == 1) {
                codedOutputStream.writeFixed64(tagFieldNumber, ((Long) this.f14513c[i10]).longValue());
            } else if (tagWireType == 2) {
                codedOutputStream.writeBytes(tagFieldNumber, (ByteString) this.f14513c[i10]);
            } else if (tagWireType == 3) {
                codedOutputStream.writeTag(tagFieldNumber, 3);
                ((UnknownFieldSetLite) this.f14513c[i10]).writeTo(codedOutputStream);
                codedOutputStream.writeTag(tagFieldNumber, 4);
            } else {
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                codedOutputStream.writeFixed32(tagFieldNumber, ((Integer) this.f14513c[i10]).intValue());
            }
        }
    }

    private UnknownFieldSetLite(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f14514d = -1;
        this.f14511a = i10;
        this.f14512b = iArr;
        this.f14513c = objArr;
        this.f14515e = z10;
    }

    public void writeTo(Writer writer) throws IOException {
        if (this.f14511a == 0) {
            return;
        }
        if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            for (int i10 = 0; i10 < this.f14511a; i10++) {
                l(this.f14512b[i10], this.f14513c[i10], writer);
            }
            return;
        }
        for (int i11 = this.f14511a - 1; i11 >= 0; i11--) {
            l(this.f14512b[i11], this.f14513c[i11], writer);
        }
    }
}
