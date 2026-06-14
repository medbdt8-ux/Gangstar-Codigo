package com.explorestack.protobuf;

import com.explorestack.protobuf.FieldSet.b;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.WireFormat;
import com.explorestack.protobuf.b0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class FieldSet<T extends b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FieldSet f14076d = new FieldSet(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k1 f14077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14079c;

    static final class Builder<T extends b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k1 f14080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f14081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f14083d;

        /* synthetic */ Builder(a aVar) {
            this();
        }

        private void a() {
            if (this.f14082c) {
                return;
            }
            this.f14080a = FieldSet.h(this.f14080a, true);
            this.f14082c = true;
        }

        private void d(Map.Entry entry) {
            b bVar = (b) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof b0) {
                value = ((b0) value).getValue();
            }
            if (bVar.isRepeated()) {
                Object field = getField(bVar);
                if (field == null) {
                    field = new ArrayList();
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    ((List) field).add(FieldSet.j(it.next()));
                }
                this.f14080a.put((Comparable<Object>) bVar, field);
                return;
            }
            if (bVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
                this.f14080a.put((Comparable<Object>) bVar, FieldSet.j(value));
                return;
            }
            Object field2 = getField(bVar);
            if (field2 == null) {
                this.f14080a.put((Comparable<Object>) bVar, FieldSet.j(value));
            } else if (field2 instanceof MessageLite.Builder) {
                bVar.internalMergeFrom((MessageLite.Builder) field2, (MessageLite) value);
            } else {
                this.f14080a.put((Comparable<Object>) bVar, (Object) bVar.internalMergeFrom(((MessageLite) field2).toBuilder(), (MessageLite) value).build());
            }
        }

        private static Object e(Object obj) {
            return obj instanceof MessageLite.Builder ? ((MessageLite.Builder) obj).build() : obj;
        }

        private static Object f(b bVar, Object obj) {
            if (obj == null || bVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
                return obj;
            }
            if (!bVar.isRepeated()) {
                return e(obj);
            }
            if (!(obj instanceof List)) {
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            List arrayList = (List) obj;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj2 = arrayList.get(i10);
                Object objE = e(obj2);
                if (objE != obj2) {
                    if (arrayList == obj) {
                        arrayList = new ArrayList(arrayList);
                    }
                    arrayList.set(i10, objE);
                }
            }
            return arrayList;
        }

        public static <T extends b> Builder<T> fromFieldSet(FieldSet<T> fieldSet) {
            Builder<T> builder = new Builder<>(FieldSet.h(((FieldSet) fieldSet).f14077a, true));
            ((Builder) builder).f14081b = ((FieldSet) fieldSet).f14079c;
            return builder;
        }

        private static void g(k1 k1Var) {
            for (int i10 = 0; i10 < k1Var.getNumArrayEntries(); i10++) {
                h(k1Var.getArrayEntryAt(i10));
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = k1Var.getOverflowEntries().iterator();
            while (it.hasNext()) {
                h(it.next());
            }
        }

        private static void h(Map.Entry entry) {
            entry.setValue(f((b) entry.getKey(), entry.getValue()));
        }

        private void i(b bVar, Object obj) {
            if (FieldSet.r(bVar.getLiteType(), obj)) {
                return;
            }
            if (bVar.getLiteType().getJavaType() != WireFormat.JavaType.MESSAGE || !(obj instanceof MessageLite.Builder)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.getLiteType().getJavaType(), obj.getClass().getName()));
            }
        }

        public void addRepeatedField(T t10, Object obj) {
            List arrayList;
            a();
            if (!t10.isRepeated()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.f14083d = this.f14083d || (obj instanceof MessageLite.Builder);
            i(t10, obj);
            Object field = getField(t10);
            if (field == null) {
                arrayList = new ArrayList();
                this.f14080a.put((Comparable<Object>) t10, (Object) arrayList);
            } else {
                arrayList = (List) field;
            }
            arrayList.add(obj);
        }

        Object b(b bVar) {
            Object obj = this.f14080a.get(bVar);
            return obj instanceof b0 ? ((b0) obj).getValue() : obj;
        }

        public FieldSet<T> build() {
            if (this.f14080a.isEmpty()) {
                return FieldSet.emptySet();
            }
            this.f14082c = false;
            k1 k1VarH = this.f14080a;
            if (this.f14083d) {
                k1VarH = FieldSet.h(k1VarH, false);
                g(k1VarH);
            }
            FieldSet<T> fieldSet = new FieldSet<>(k1VarH, null);
            ((FieldSet) fieldSet).f14079c = this.f14081b;
            return fieldSet;
        }

        Object c(b bVar, int i10) {
            if (!bVar.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objB = b(bVar);
            if (objB != null) {
                return ((List) objB).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }

        public void clearField(T t10) {
            a();
            this.f14080a.remove(t10);
            if (this.f14080a.isEmpty()) {
                this.f14081b = false;
            }
        }

        public Map<T, Object> getAllFields() {
            if (!this.f14081b) {
                return this.f14080a.isImmutable() ? this.f14080a : Collections.unmodifiableMap(this.f14080a);
            }
            k1 k1VarH = FieldSet.h(this.f14080a, false);
            if (this.f14080a.isImmutable()) {
                k1VarH.makeImmutable();
            } else {
                g(k1VarH);
            }
            return k1VarH;
        }

        public Object getField(T t10) {
            return f(t10, b(t10));
        }

        public Object getRepeatedField(T t10, int i10) {
            if (this.f14083d) {
                a();
            }
            return e(c(t10, i10));
        }

        public int getRepeatedFieldCount(T t10) {
            if (!t10.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object field = getField(t10);
            if (field == null) {
                return 0;
            }
            return ((List) field).size();
        }

        public boolean hasField(T t10) {
            if (t10.isRepeated()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.f14080a.get(t10) != null;
        }

        public boolean isInitialized() {
            for (int i10 = 0; i10 < this.f14080a.getNumArrayEntries(); i10++) {
                if (!FieldSet.q(this.f14080a.getArrayEntryAt(i10))) {
                    return false;
                }
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = this.f14080a.getOverflowEntries().iterator();
            while (it.hasNext()) {
                if (!FieldSet.q(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void mergeFrom(FieldSet<T> fieldSet) {
            a();
            for (int i10 = 0; i10 < ((FieldSet) fieldSet).f14077a.getNumArrayEntries(); i10++) {
                d(((FieldSet) fieldSet).f14077a.getArrayEntryAt(i10));
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = ((FieldSet) fieldSet).f14077a.getOverflowEntries().iterator();
            while (it.hasNext()) {
                d(it.next());
            }
        }

        public void setField(T t10, Object obj) {
            a();
            if (!t10.isRepeated()) {
                i(t10, obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                for (Object obj2 : arrayList) {
                    i(t10, obj2);
                    this.f14083d = this.f14083d || (obj2 instanceof MessageLite.Builder);
                }
                obj = arrayList;
            }
            if (obj instanceof b0) {
                this.f14081b = true;
            }
            this.f14083d = this.f14083d || (obj instanceof MessageLite.Builder);
            this.f14080a.put((Comparable<Object>) t10, obj);
        }

        public void setRepeatedField(T t10, int i10, Object obj) {
            a();
            if (!t10.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.f14083d = this.f14083d || (obj instanceof MessageLite.Builder);
            Object field = getField(t10);
            if (field == null) {
                throw new IndexOutOfBoundsException();
            }
            i(t10, obj);
            ((List) field).set(i10, obj);
        }

        private Builder() {
            this(k1.k(16));
        }

        private Builder(k1 k1Var) {
            this.f14080a = k1Var;
            this.f14082c = true;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14085b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f14085b = iArr;
            try {
                iArr[WireFormat.FieldType.f14521a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14085b[WireFormat.FieldType.f14522b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14085b[WireFormat.FieldType.f14523c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14085b[WireFormat.FieldType.f14524e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14085b[WireFormat.FieldType.f14525f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14085b[WireFormat.FieldType.f14526g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14085b[WireFormat.FieldType.f14527h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14085b[WireFormat.FieldType.f14528i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14085b[WireFormat.FieldType.f14530k.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14085b[WireFormat.FieldType.f14531l.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14085b[WireFormat.FieldType.f14529j.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14085b[WireFormat.FieldType.f14532m.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14085b[WireFormat.FieldType.f14533n.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14085b[WireFormat.FieldType.f14535p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14085b[WireFormat.FieldType.f14536q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14085b[WireFormat.FieldType.f14537r.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14085b[WireFormat.FieldType.f14538s.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14085b[WireFormat.FieldType.f14534o.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f14084a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f14084a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f14084a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f14084a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f14084a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f14084a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f14084a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f14084a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f14084a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public interface b extends Comparable {
        Internal.d getEnumType();

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        MessageLite.Builder internalMergeFrom(MessageLite.Builder builder, MessageLite messageLite);

        boolean isPacked();

        boolean isRepeated();
    }

    /* synthetic */ FieldSet(k1 k1Var, a aVar) {
        this(k1Var);
    }

    public static int computeFieldSize(b bVar, Object obj) {
        WireFormat.FieldType liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return k(liteType, number, obj);
        }
        int iK = 0;
        if (bVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iK += l(liteType, it.next());
            }
            return CodedOutputStream.computeTagSize(number) + iK + CodedOutputStream.computeRawVarint32Size(iK);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iK += k(liteType, number, it2.next());
        }
        return iK;
    }

    public static <T extends b> FieldSet<T> emptySet() {
        return f14076d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static k1 h(k1 k1Var, boolean z10) {
        k1 k1VarK = k1.k(16);
        for (int i10 = 0; i10 < k1Var.getNumArrayEntries(); i10++) {
            i(k1VarK, k1Var.getArrayEntryAt(i10), z10);
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = k1Var.getOverflowEntries().iterator();
        while (it.hasNext()) {
            i(k1VarK, it.next(), z10);
        }
        return k1VarK;
    }

    private static void i(Map map, Map.Entry entry, boolean z10) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof b0) {
            map.put(bVar, ((b0) value).getValue());
        } else if (z10 && (value instanceof List)) {
            map.put(bVar, new ArrayList((List) value));
        } else {
            map.put(bVar, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object j(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int k(WireFormat.FieldType fieldType, int i10, Object obj) {
        int iComputeTagSize = CodedOutputStream.computeTagSize(i10);
        if (fieldType == WireFormat.FieldType.f14530k) {
            iComputeTagSize *= 2;
        }
        return iComputeTagSize + l(fieldType, obj);
    }

    static int l(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f14085b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.computeDoubleSizeNoTag(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.computeFloatSizeNoTag(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.computeInt64SizeNoTag(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.computeUInt64SizeNoTag(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.computeInt32SizeNoTag(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.computeFixed64SizeNoTag(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.computeFixed32SizeNoTag(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.computeBoolSizeNoTag(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.computeGroupSizeNoTag((MessageLite) obj);
            case 10:
                return obj instanceof b0 ? CodedOutputStream.computeLazyFieldSizeNoTag((b0) obj) : CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeByteArraySizeNoTag((byte[]) obj);
            case 13:
                return CodedOutputStream.computeUInt32SizeNoTag(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.computeSFixed32SizeNoTag(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.computeSFixed64SizeNoTag(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.computeSInt32SizeNoTag(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.computeSInt64SizeNoTag(((Long) obj).longValue());
            case 18:
                return obj instanceof Internal.c ? CodedOutputStream.computeEnumSizeNoTag(((Internal.c) obj).getNumber()) : CodedOutputStream.computeEnumSizeNoTag(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private int n(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        return (bVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE || bVar.isRepeated() || bVar.isPacked()) ? computeFieldSize(bVar, value) : value instanceof b0 ? CodedOutputStream.computeLazyFieldMessageSetExtensionSize(((b) entry.getKey()).getNumber(), (b0) value) : CodedOutputStream.computeMessageSetExtensionSize(((b) entry.getKey()).getNumber(), (MessageLite) value);
    }

    public static <T extends b> Builder<T> newBuilder() {
        return new Builder<>((a) null);
    }

    public static <T extends b> FieldSet<T> newFieldSet() {
        return new FieldSet<>();
    }

    static int o(WireFormat.FieldType fieldType, boolean z10) {
        if (z10) {
            return 2;
        }
        return fieldType.getWireType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        if (bVar.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
            if (bVar.isRepeated()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((MessageLite) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof MessageLite)) {
                    if (value instanceof b0) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((MessageLite) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(WireFormat.FieldType fieldType, Object obj) {
        Internal.a(obj);
        switch (a.f14084a[fieldType.getJavaType().ordinal()]) {
            case 7:
                if (!(obj instanceof ByteString) && !(obj instanceof byte[])) {
                    break;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof Internal.c)) {
                    break;
                }
                break;
            case 9:
                if (!(obj instanceof MessageLite) && !(obj instanceof b0)) {
                    break;
                }
                break;
        }
        return false;
    }

    public static Object readPrimitiveField(CodedInputStream codedInputStream, WireFormat.FieldType fieldType, boolean z10) throws IOException {
        return z10 ? WireFormat.b(codedInputStream, fieldType, WireFormat.Utf8Validation.STRICT) : WireFormat.b(codedInputStream, fieldType, WireFormat.Utf8Validation.LOOSE);
    }

    private void s(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof b0) {
            value = ((b0) value).getValue();
        }
        if (bVar.isRepeated()) {
            Object field = getField(bVar);
            if (field == null) {
                field = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) field).add(j(it.next()));
            }
            this.f14077a.put((Comparable<Object>) bVar, field);
            return;
        }
        if (bVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            this.f14077a.put((Comparable<Object>) bVar, j(value));
            return;
        }
        Object field2 = getField(bVar);
        if (field2 == null) {
            this.f14077a.put((Comparable<Object>) bVar, j(value));
        } else {
            this.f14077a.put((Comparable<Object>) bVar, (Object) bVar.internalMergeFrom(((MessageLite) field2).toBuilder(), (MessageLite) value).build());
        }
    }

    private void t(b bVar, Object obj) {
        if (!r(bVar.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    static void u(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i10, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.f14530k) {
            codedOutputStream.writeGroup(i10, (MessageLite) obj);
        } else {
            codedOutputStream.writeTag(i10, o(fieldType, false));
            v(codedOutputStream, fieldType, obj);
        }
    }

    static void v(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (a.f14085b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.writeDoubleNoTag(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.writeFloatNoTag(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.writeInt64NoTag(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.writeBoolNoTag(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.writeGroupNoTag((MessageLite) obj);
                break;
            case 10:
                codedOutputStream.writeMessageNoTag((MessageLite) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeStringNoTag((String) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeByteArrayNoTag((byte[]) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.writeUInt32NoTag(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.writeSFixed32NoTag(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.writeSFixed64NoTag(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.writeSInt32NoTag(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.writeSInt64NoTag(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof Internal.c)) {
                    codedOutputStream.writeEnumNoTag(((Integer) obj).intValue());
                } else {
                    codedOutputStream.writeEnumNoTag(((Internal.c) obj).getNumber());
                }
                break;
        }
    }

    private void w(Map.Entry entry, CodedOutputStream codedOutputStream) throws IOException {
        b bVar = (b) entry.getKey();
        if (bVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
            writeField(bVar, entry.getValue(), codedOutputStream);
            return;
        }
        Object value = entry.getValue();
        if (value instanceof b0) {
            value = ((b0) value).getValue();
        }
        codedOutputStream.writeMessageSetExtension(((b) entry.getKey()).getNumber(), (MessageLite) value);
    }

    public static void writeField(b bVar, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        WireFormat.FieldType liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            if (obj instanceof b0) {
                u(codedOutputStream, liteType, number, ((b0) obj).getValue());
                return;
            } else {
                u(codedOutputStream, liteType, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!bVar.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                u(codedOutputStream, liteType, number, it.next());
            }
            return;
        }
        codedOutputStream.writeTag(number, 2);
        Iterator it2 = list.iterator();
        int iL = 0;
        while (it2.hasNext()) {
            iL += l(liteType, it2.next());
        }
        codedOutputStream.writeRawVarint32(iL);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            v(codedOutputStream, liteType, it3.next());
        }
    }

    public void addRepeatedField(T t10, Object obj) {
        List arrayList;
        if (!t10.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        t(t10, obj);
        Object field = getField(t10);
        if (field == null) {
            arrayList = new ArrayList();
            this.f14077a.put((Comparable<Object>) t10, (Object) arrayList);
        } else {
            arrayList = (List) field;
        }
        arrayList.add(obj);
    }

    public void clear() {
        this.f14077a.clear();
        this.f14079c = false;
    }

    public void clearField(T t10) {
        this.f14077a.remove(t10);
        if (this.f14077a.isEmpty()) {
            this.f14079c = false;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.f14077a.equals(((FieldSet) obj).f14077a);
        }
        return false;
    }

    public Map<T, Object> getAllFields() {
        if (!this.f14079c) {
            return this.f14077a.isImmutable() ? this.f14077a : Collections.unmodifiableMap(this.f14077a);
        }
        k1 k1VarH = h(this.f14077a, false);
        if (this.f14077a.isImmutable()) {
            k1VarH.makeImmutable();
        }
        return k1VarH;
    }

    public Object getField(T t10) {
        Object obj = this.f14077a.get(t10);
        return obj instanceof b0 ? ((b0) obj).getValue() : obj;
    }

    public int getMessageSetSerializedSize() {
        int iN = 0;
        for (int i10 = 0; i10 < this.f14077a.getNumArrayEntries(); i10++) {
            iN += n(this.f14077a.getArrayEntryAt(i10));
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.f14077a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            iN += n(it.next());
        }
        return iN;
    }

    public Object getRepeatedField(T t10, int i10) {
        if (!t10.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(t10);
        if (field != null) {
            return ((List) field).get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getRepeatedFieldCount(T t10) {
        if (!t10.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(t10);
        if (field == null) {
            return 0;
        }
        return ((List) field).size();
    }

    public int getSerializedSize() {
        int iComputeFieldSize = 0;
        for (int i10 = 0; i10 < this.f14077a.getNumArrayEntries(); i10++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.f14077a.getArrayEntryAt(i10);
            iComputeFieldSize += computeFieldSize((b) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.f14077a.getOverflowEntries()) {
            iComputeFieldSize += computeFieldSize((b) entry.getKey(), entry.getValue());
        }
        return iComputeFieldSize;
    }

    public boolean hasField(T t10) {
        if (t10.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f14077a.get(t10) != null;
    }

    public int hashCode() {
        return this.f14077a.hashCode();
    }

    public boolean isImmutable() {
        return this.f14078b;
    }

    public boolean isInitialized() {
        for (int i10 = 0; i10 < this.f14077a.getNumArrayEntries(); i10++) {
            if (!q(this.f14077a.getArrayEntryAt(i10))) {
                return false;
            }
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.f14077a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            if (!q(it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> iterator() {
        return this.f14079c ? new b0.c(this.f14077a.entrySet().iterator()) : (Iterator<Map.Entry<T, Object>>) this.f14077a.entrySet().iterator();
    }

    Iterator m() {
        return this.f14079c ? new b0.c(this.f14077a.h().iterator()) : this.f14077a.h().iterator();
    }

    public void makeImmutable() {
        if (this.f14078b) {
            return;
        }
        this.f14077a.makeImmutable();
        this.f14078b = true;
    }

    public void mergeFrom(FieldSet<T> fieldSet) {
        for (int i10 = 0; i10 < fieldSet.f14077a.getNumArrayEntries(); i10++) {
            s(fieldSet.f14077a.getArrayEntryAt(i10));
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = fieldSet.f14077a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            s(it.next());
        }
    }

    boolean p() {
        return this.f14077a.isEmpty();
    }

    public void setField(T t10, Object obj) {
        if (!t10.isRepeated()) {
            t(t10, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                t(t10, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof b0) {
            this.f14079c = true;
        }
        this.f14077a.put((Comparable<Object>) t10, obj);
    }

    public void setRepeatedField(T t10, int i10, Object obj) {
        if (!t10.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(t10);
        if (field == null) {
            throw new IndexOutOfBoundsException();
        }
        t(t10, obj);
        ((List) field).set(i10, obj);
    }

    public void writeMessageSetTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f14077a.getNumArrayEntries(); i10++) {
            w(this.f14077a.getArrayEntryAt(i10), codedOutputStream);
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.f14077a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            w(it.next(), codedOutputStream);
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f14077a.getNumArrayEntries(); i10++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.f14077a.getArrayEntryAt(i10);
            writeField((b) arrayEntryAt.getKey(), arrayEntryAt.getValue(), codedOutputStream);
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.f14077a.getOverflowEntries()) {
            writeField((b) entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    private FieldSet() {
        this.f14077a = k1.k(16);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public FieldSet<T> m4616clone() {
        FieldSet<T> fieldSetNewFieldSet = newFieldSet();
        for (int i10 = 0; i10 < this.f14077a.getNumArrayEntries(); i10++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.f14077a.getArrayEntryAt(i10);
            fieldSetNewFieldSet.setField((b) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.f14077a.getOverflowEntries()) {
            fieldSetNewFieldSet.setField((b) entry.getKey(), entry.getValue());
        }
        fieldSetNewFieldSet.f14079c = this.f14079c;
        return fieldSetNewFieldSet;
    }

    private FieldSet(boolean z10) {
        this(k1.k(0));
        makeImmutable();
    }

    private FieldSet(k1 k1Var) {
        this.f14077a = k1Var;
        makeImmutable();
    }
}
