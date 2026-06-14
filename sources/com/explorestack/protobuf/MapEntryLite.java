package com.explorestack.protobuf;

import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.WireFormat;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MapEntryLite<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f14348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f14350c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14351a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f14351a = iArr;
            try {
                iArr[WireFormat.FieldType.f14531l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14351a[WireFormat.FieldType.f14534o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14351a[WireFormat.FieldType.f14530k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f14352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f14353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f14354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f14355d;

        public b(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.f14352a = fieldType;
            this.f14353b = obj;
            this.f14354c = fieldType2;
            this.f14355d = obj2;
        }
    }

    private MapEntryLite(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f14348a = new b(fieldType, obj, fieldType2, obj2);
        this.f14349b = obj;
        this.f14350c = obj2;
    }

    static int a(b bVar, Object obj, Object obj2) {
        return FieldSet.k(bVar.f14352a, 1, obj) + FieldSet.k(bVar.f14354c, 2, obj2);
    }

    static Map.Entry c(CodedInputStream codedInputStream, b bVar, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        Object objD = bVar.f14353b;
        Object objD2 = bVar.f14355d;
        while (true) {
            int tag = codedInputStream.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.a(1, bVar.f14352a.getWireType())) {
                objD = d(codedInputStream, extensionRegistryLite, bVar.f14352a, objD);
            } else if (tag == WireFormat.a(2, bVar.f14354c.getWireType())) {
                objD2 = d(codedInputStream, extensionRegistryLite, bVar.f14354c, objD2);
            } else if (!codedInputStream.skipField(tag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objD, objD2);
    }

    static Object d(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, WireFormat.FieldType fieldType, Object obj) throws IOException {
        int i10 = a.f14351a[fieldType.ordinal()];
        if (i10 == 1) {
            MessageLite.Builder builder = ((MessageLite) obj).toBuilder();
            codedInputStream.readMessage(builder, extensionRegistryLite);
            return builder.buildPartial();
        }
        if (i10 == 2) {
            return Integer.valueOf(codedInputStream.readEnum());
        }
        if (i10 != 3) {
            return FieldSet.readPrimitiveField(codedInputStream, fieldType, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    static void e(CodedOutputStream codedOutputStream, b bVar, Object obj, Object obj2) throws IOException {
        FieldSet.u(codedOutputStream, bVar.f14352a, 1, obj);
        FieldSet.u(codedOutputStream, bVar.f14354c, 2, obj2);
    }

    public static <K, V> MapEntryLite<K, V> newDefaultInstance(WireFormat.FieldType fieldType, K k10, WireFormat.FieldType fieldType2, V v10) {
        return new MapEntryLite<>(fieldType, k10, fieldType2, v10);
    }

    b b() {
        return this.f14348a;
    }

    public int computeMessageSize(int i10, K k10, V v10) {
        return CodedOutputStream.computeTagSize(i10) + CodedOutputStream.d(a(this.f14348a, k10, v10));
    }

    public K getKey() {
        return (K) this.f14349b;
    }

    public V getValue() {
        return (V) this.f14350c;
    }

    public Map.Entry<K, V> parseEntry(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return c(byteString.newCodedInput(), this.f14348a, extensionRegistryLite);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(MapFieldLite<K, V> mapFieldLite, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
        b bVar = this.f14348a;
        Object objD = bVar.f14353b;
        Object objD2 = bVar.f14355d;
        while (true) {
            int tag = codedInputStream.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.a(1, this.f14348a.f14352a.getWireType())) {
                objD = d(codedInputStream, extensionRegistryLite, this.f14348a.f14352a, objD);
            } else if (tag == WireFormat.a(2, this.f14348a.f14354c.getWireType())) {
                objD2 = d(codedInputStream, extensionRegistryLite, this.f14348a.f14354c, objD2);
            } else if (!codedInputStream.skipField(tag)) {
                break;
            }
        }
        codedInputStream.checkLastTagWas(0);
        codedInputStream.popLimit(iPushLimit);
        mapFieldLite.put(objD, objD2);
    }

    public void serializeTo(CodedOutputStream codedOutputStream, int i10, K k10, V v10) throws IOException {
        codedOutputStream.writeTag(i10, 2);
        codedOutputStream.writeUInt32NoTag(a(this.f14348a, k10, v10));
        e(codedOutputStream, this.f14348a, k10, v10);
    }
}
