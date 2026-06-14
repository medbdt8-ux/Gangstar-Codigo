package com.explorestack.protobuf;

import com.explorestack.protobuf.MapEntryLite;
import com.explorestack.protobuf.WireFormat;
import com.explorestack.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class CodedOutputStreamWriter implements Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f13665a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13666a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f13666a = iArr;
            try {
                iArr[WireFormat.FieldType.f14528i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13666a[WireFormat.FieldType.f14527h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13666a[WireFormat.FieldType.f14525f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13666a[WireFormat.FieldType.f14535p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13666a[WireFormat.FieldType.f14537r.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13666a[WireFormat.FieldType.f14533n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13666a[WireFormat.FieldType.f14526g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13666a[WireFormat.FieldType.f14523c.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13666a[WireFormat.FieldType.f14536q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13666a[WireFormat.FieldType.f14538s.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13666a[WireFormat.FieldType.f14524e.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13666a[WireFormat.FieldType.f14529j.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.b(codedOutputStream, "output");
        this.f13665a = codedOutputStream2;
        codedOutputStream2.f13642a = this;
    }

    private void a(int i10, boolean z10, Object obj, MapEntryLite.b bVar) throws IOException {
        this.f13665a.writeTag(i10, 2);
        this.f13665a.writeUInt32NoTag(MapEntryLite.a(bVar, Boolean.valueOf(z10), obj));
        MapEntryLite.e(this.f13665a, bVar, Boolean.valueOf(z10), obj);
    }

    private void b(int i10, MapEntryLite.b bVar, Map map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = ((Integer) it.next()).intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            Object obj = map.get(Integer.valueOf(i13));
            this.f13665a.writeTag(i10, 2);
            this.f13665a.writeUInt32NoTag(MapEntryLite.a(bVar, Integer.valueOf(i13), obj));
            MapEntryLite.e(this.f13665a, bVar, Integer.valueOf(i13), obj);
        }
    }

    private void c(int i10, MapEntryLite.b bVar, Map map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = ((Long) it.next()).longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            Object obj = map.get(Long.valueOf(j10));
            this.f13665a.writeTag(i10, 2);
            this.f13665a.writeUInt32NoTag(MapEntryLite.a(bVar, Long.valueOf(j10), obj));
            MapEntryLite.e(this.f13665a, bVar, Long.valueOf(j10), obj);
        }
    }

    private void d(int i10, MapEntryLite.b bVar, Map map) throws IOException {
        switch (a.f13666a[bVar.f14352a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    a(i10, false, obj, bVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    a(i10, true, obj2, bVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                b(i10, bVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                c(i10, bVar, map);
                return;
            case 12:
                e(i10, bVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + bVar.f14352a);
        }
    }

    private void e(int i10, MapEntryLite.b bVar, Map map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            strArr[i11] = (String) it.next();
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str = strArr[i12];
            Object obj = map.get(str);
            this.f13665a.writeTag(i10, 2);
            this.f13665a.writeUInt32NoTag(MapEntryLite.a(bVar, str, obj));
            MapEntryLite.e(this.f13665a, bVar, str, obj);
        }
    }

    private void f(int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f13665a.writeString(i10, (String) obj);
        } else {
            this.f13665a.writeBytes(i10, (ByteString) obj);
        }
    }

    public static CodedOutputStreamWriter forCodedOutput(CodedOutputStream codedOutputStream) {
        CodedOutputStreamWriter codedOutputStreamWriter = codedOutputStream.f13642a;
        return codedOutputStreamWriter != null ? codedOutputStreamWriter : new CodedOutputStreamWriter(codedOutputStream);
    }

    @Override // com.explorestack.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    public int getTotalBytesWritten() {
        return this.f13665a.getTotalBytesWritten();
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeBool(int i10, boolean z10) throws IOException {
        this.f13665a.writeBool(i10, z10);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeBoolList(int i10, List<Boolean> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeBool(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeBoolSizeNoTag += CodedOutputStream.computeBoolSizeNoTag(list.get(i12).booleanValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeBoolNoTag(list.get(i11).booleanValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeBytes(int i10, ByteString byteString) throws IOException {
        this.f13665a.writeBytes(i10, byteString);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeBytesList(int i10, List<ByteString> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f13665a.writeBytes(i10, list.get(i11));
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeDouble(int i10, double d10) throws IOException {
        this.f13665a.writeDouble(i10, d10);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeDoubleList(int i10, List<Double> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeDouble(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeDoubleSizeNoTag += CodedOutputStream.computeDoubleSizeNoTag(list.get(i12).doubleValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeDoubleNoTag(list.get(i11).doubleValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeEndGroup(int i10) throws IOException {
        this.f13665a.writeTag(i10, 4);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeEnum(int i10, int i11) throws IOException {
        this.f13665a.writeEnum(i10, i11);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeEnumList(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeEnum(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(list.get(i12).intValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeEnumNoTag(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeFixed32(int i10, int i11) throws IOException {
        this.f13665a.writeFixed32(i10, i11);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeFixed32List(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeFixed32(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeFixed32SizeNoTag += CodedOutputStream.computeFixed32SizeNoTag(list.get(i12).intValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeFixed32NoTag(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeFixed64(int i10, long j10) throws IOException {
        this.f13665a.writeFixed64(i10, j10);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeFixed64List(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeFixed64(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeFixed64SizeNoTag += CodedOutputStream.computeFixed64SizeNoTag(list.get(i12).longValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeFixed64NoTag(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeFloat(int i10, float f10) throws IOException {
        this.f13665a.writeFloat(i10, f10);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeFloatList(int i10, List<Float> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeFloat(i10, list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeFloatSizeNoTag += CodedOutputStream.computeFloatSizeNoTag(list.get(i12).floatValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeFloatNoTag(list.get(i11).floatValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeGroup(int i10, Object obj) throws IOException {
        this.f13665a.writeGroup(i10, (MessageLite) obj);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeGroupList(int i10, List<?> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            writeGroup(i10, list.get(i11));
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeInt32(int i10, int i11) throws IOException {
        this.f13665a.writeInt32(i10, i11);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeInt32List(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeInt32(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(list.get(i12).intValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeInt32NoTag(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeInt64(int i10, long j10) throws IOException {
        this.f13665a.writeInt64(i10, j10);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeInt64List(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeInt64(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(list.get(i12).longValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeInt64NoTag(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public <K, V> void writeMap(int i10, MapEntryLite.b bVar, Map<K, V> map) throws IOException {
        if (this.f13665a.i()) {
            d(i10, bVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f13665a.writeTag(i10, 2);
            this.f13665a.writeUInt32NoTag(MapEntryLite.a(bVar, entry.getKey(), entry.getValue()));
            MapEntryLite.e(this.f13665a, bVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeMessage(int i10, Object obj) throws IOException {
        this.f13665a.writeMessage(i10, (MessageLite) obj);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeMessageList(int i10, List<?> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            writeMessage(i10, list.get(i11));
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeMessageSetItem(int i10, Object obj) throws IOException {
        if (obj instanceof ByteString) {
            this.f13665a.writeRawMessageSetExtension(i10, (ByteString) obj);
        } else {
            this.f13665a.writeMessageSetExtension(i10, (MessageLite) obj);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeSFixed32(int i10, int i11) throws IOException {
        this.f13665a.writeSFixed32(i10, i11);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeSFixed32List(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeSFixed32(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeSFixed32SizeNoTag += CodedOutputStream.computeSFixed32SizeNoTag(list.get(i12).intValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeSFixed32NoTag(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeSFixed64(int i10, long j10) throws IOException {
        this.f13665a.writeSFixed64(i10, j10);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeSFixed64List(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeSFixed64(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeSFixed64SizeNoTag += CodedOutputStream.computeSFixed64SizeNoTag(list.get(i12).longValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeSFixed64NoTag(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeSInt32(int i10, int i11) throws IOException {
        this.f13665a.writeSInt32(i10, i11);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeSInt32List(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeSInt32(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(list.get(i12).intValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeSInt32NoTag(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeSInt64(int i10, long j10) throws IOException {
        this.f13665a.writeSInt64(i10, j10);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeSInt64List(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeSInt64(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(list.get(i12).longValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeSInt64NoTag(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeStartGroup(int i10) throws IOException {
        this.f13665a.writeTag(i10, 3);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeString(int i10, String str) throws IOException {
        this.f13665a.writeString(i10, str);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeStringList(int i10, List<String> list) throws IOException {
        int i11 = 0;
        if (!(list instanceof d0)) {
            while (i11 < list.size()) {
                this.f13665a.writeString(i10, list.get(i11));
                i11++;
            }
        } else {
            d0 d0Var = (d0) list;
            while (i11 < list.size()) {
                f(i10, d0Var.getRaw(i11));
                i11++;
            }
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeUInt32(int i10, int i11) throws IOException {
        this.f13665a.writeUInt32(i10, i11);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeUInt32List(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeUInt32(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(list.get(i12).intValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeUInt32NoTag(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeUInt64(int i10, long j10) throws IOException {
        this.f13665a.writeUInt64(i10, j10);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeUInt64List(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13665a.writeUInt64(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f13665a.writeTag(i10, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(list.get(i12).longValue());
        }
        this.f13665a.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i11 < list.size()) {
            this.f13665a.writeUInt64NoTag(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeGroup(int i10, Object obj, h1 h1Var) throws IOException {
        this.f13665a.l(i10, (MessageLite) obj, h1Var);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeMessage(int i10, Object obj, h1 h1Var) throws IOException {
        this.f13665a.n(i10, (MessageLite) obj, h1Var);
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeGroupList(int i10, List<?> list, h1 h1Var) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            writeGroup(i10, list.get(i11), h1Var);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public void writeMessageList(int i10, List<?> list, h1 h1Var) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            writeMessage(i10, list.get(i11), h1Var);
        }
    }
}
