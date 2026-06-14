package com.explorestack.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class Internal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f14300a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f14301b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f14302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteBuffer f14303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CodedInputStream f14304e;

    public static class MapAdapter<K, V, RealValue> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f14305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f14306b;

        static class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f14307a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f14308b;

            a(d dVar, c cVar) {
                this.f14307a = dVar;
                this.f14308b = cVar;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
            @Override // com.explorestack.protobuf.Internal.MapAdapter.b
            public Integer doBackward(c cVar) {
                return Integer.valueOf(cVar.getNumber());
            }

            /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Integer;)TT; */
            @Override // com.explorestack.protobuf.Internal.MapAdapter.b
            public c doForward(Integer num) {
                c cVarFindValueByNumber = this.f14307a.findValueByNumber(num.intValue());
                return cVarFindValueByNumber == null ? this.f14308b : cVarFindValueByNumber;
            }
        }

        public interface b {
            Object doBackward(Object obj);

            Object doForward(Object obj);
        }

        private class c implements Map.Entry {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Map.Entry f14309a;

            public c(Map.Entry<K, RealValue> entry) {
                this.f14309a = entry;
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof Map.Entry) {
                    return getKey().equals(((Map.Entry) obj).getKey()) && getValue().equals(getValue());
                }
                return false;
            }

            @Override // java.util.Map.Entry
            public K getKey() {
                return (K) this.f14309a.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) MapAdapter.this.f14306b.doForward(this.f14309a.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.f14309a.hashCode();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Map.Entry
            public V setValue(V v10) {
                Object value = this.f14309a.setValue(MapAdapter.this.f14306b.doBackward(v10));
                if (value == null) {
                    return null;
                }
                return (V) MapAdapter.this.f14306b.doForward(value);
            }
        }

        private class d implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator f14311a;

            public d(Iterator<Map.Entry<K, RealValue>> it) {
                this.f14311a = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f14311a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f14311a.remove();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return new c((Map.Entry) this.f14311a.next());
            }
        }

        private class e extends AbstractSet {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Set f14313a;

            public e(Set<Map.Entry<K, RealValue>> set) {
                this.f14313a = set;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new d(this.f14313a.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f14313a.size();
            }
        }

        public MapAdapter(Map<K, RealValue> map, b bVar) {
            this.f14305a = map;
            this.f14306b = bVar;
        }

        public static <T extends c> b newEnumConverter(d dVar, T t10) {
            return new a(dVar, t10);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new e(this.f14305a.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            Object obj2 = this.f14305a.get(obj);
            if (obj2 == null) {
                return null;
            }
            return (V) this.f14306b.doForward(obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k10, V v10) {
            Object objPut = this.f14305a.put(k10, this.f14306b.doBackward(v10));
            if (objPut == null) {
                return null;
            }
            return (V) this.f14306b.doForward(objPut);
        }
    }

    public interface a extends j {
        void addBoolean(boolean z10);

        boolean getBoolean(int i10);

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ boolean isModifiable();

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ void makeImmutable();

        a mutableCopyWithCapacity(int i10);

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        /* synthetic */ j mutableCopyWithCapacity(int i10);

        boolean setBoolean(int i10, boolean z10);
    }

    public interface b extends j {
        void addDouble(double d10);

        double getDouble(int i10);

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ boolean isModifiable();

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ void makeImmutable();

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        b mutableCopyWithCapacity(int i10);

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        /* synthetic */ j mutableCopyWithCapacity(int i10);

        double setDouble(int i10, double d10);
    }

    public interface c {
        int getNumber();
    }

    public interface d {
        c findValueByNumber(int i10);
    }

    public interface e {
        boolean isInRange(int i10);
    }

    public interface f extends j {
        void addFloat(float f10);

        float getFloat(int i10);

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ boolean isModifiable();

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ void makeImmutable();

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        f mutableCopyWithCapacity(int i10);

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        /* synthetic */ j mutableCopyWithCapacity(int i10);

        float setFloat(int i10, float f10);
    }

    public interface g extends j {
        void addInt(int i10);

        int getInt(int i10);

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ boolean isModifiable();

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ void makeImmutable();

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        g mutableCopyWithCapacity(int i10);

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        /* synthetic */ j mutableCopyWithCapacity(int i10);

        int setInt(int i10, int i11);
    }

    public static class h extends AbstractList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f14315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f14316b;

        public interface a {
            Object convert(Object obj);
        }

        public h(List<Object> list, a aVar) {
            this.f14315a = list;
            this.f14316b = aVar;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            return this.f14316b.convert(this.f14315a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f14315a.size();
        }
    }

    public interface i extends j {
        void addLong(long j10);

        long getLong(int i10);

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ boolean isModifiable();

        @Override // com.explorestack.protobuf.Internal.j
        /* synthetic */ void makeImmutable();

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        i mutableCopyWithCapacity(int i10);

        @Override // com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
        /* synthetic */ j mutableCopyWithCapacity(int i10);

        long setLong(int i10, long j10);
    }

    public interface j extends List, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        j mutableCopyWithCapacity(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        f14302c = bArr;
        f14303d = ByteBuffer.wrap(bArr);
        f14304e = CodedInputStream.newInstance(bArr);
    }

    static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    static Object b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static byte[] byteArrayDefaultValue(String str) {
        return str.getBytes(f14301b);
    }

    public static ByteBuffer byteBufferDefaultValue(String str) {
        return ByteBuffer.wrap(byteArrayDefaultValue(str));
    }

    public static ByteString bytesDefaultValue(String str) {
        return ByteString.copyFrom(str.getBytes(f14301b));
    }

    static int c(byte[] bArr, int i10, int i11) {
        int iE = e(i11, bArr, i10, i11);
        if (iE == 0) {
            return 1;
        }
        return iE;
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferDuplicate.capacity());
        byteBufferAllocate.put(byteBufferDuplicate);
        byteBufferAllocate.clear();
        return byteBufferAllocate;
    }

    static Object d(Object obj, Object obj2) {
        return ((MessageLite) obj).toBuilder().mergeFrom((MessageLite) obj2).buildPartial();
    }

    static int e(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static boolean equals(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean equalsByteBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        return byteBuffer.duplicate().clear().equals(byteBuffer2.duplicate().clear());
    }

    public static <T extends MessageLite> T getDefaultInstance(Class<T> cls) {
        try {
            java.lang.reflect.Method method = cls.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (Exception e10) {
            throw new RuntimeException("Failed to get default instance for " + cls, e10);
        }
    }

    public static int hashBoolean(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int hashCode(List<byte[]> list) {
        Iterator<byte[]> it = list.iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + hashCode(it.next());
        }
        return iHashCode;
    }

    public static int hashCodeByteBuffer(List<ByteBuffer> list) {
        Iterator<ByteBuffer> it = list.iterator();
        int iHashCodeByteBuffer = 1;
        while (it.hasNext()) {
            iHashCodeByteBuffer = (iHashCodeByteBuffer * 31) + hashCodeByteBuffer(it.next());
        }
        return iHashCodeByteBuffer;
    }

    public static int hashEnum(c cVar) {
        return cVar.getNumber();
    }

    public static int hashEnumList(List<? extends c> list) {
        Iterator<? extends c> it = list.iterator();
        int iHashEnum = 1;
        while (it.hasNext()) {
            iHashEnum = (iHashEnum * 31) + hashEnum(it.next());
        }
        return iHashEnum;
    }

    public static int hashLong(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static boolean isValidUtf8(ByteString byteString) {
        return byteString.isValidUtf8();
    }

    public static String stringDefaultValue(String str) {
        return new String(str.getBytes(f14301b), f14300a);
    }

    public static byte[] toByteArray(String str) {
        return str.getBytes(f14300a);
    }

    public static String toStringUtf8(byte[] bArr) {
        return new String(bArr, f14300a);
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return Utf8.isValidUtf8(bArr);
    }

    public static boolean equalsByteBuffer(List<ByteBuffer> list, List<ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!equalsByteBuffer(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static int hashCode(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    public static int hashCodeByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int iE = e(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (iE == 0) {
                return 1;
            }
            return iE;
        }
        int iCapacity = byteBuffer.capacity() <= 4096 ? byteBuffer.capacity() : 4096;
        byte[] bArr = new byte[iCapacity];
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        int iCapacity2 = byteBuffer.capacity();
        while (byteBufferDuplicate.remaining() > 0) {
            int iRemaining = byteBufferDuplicate.remaining() <= iCapacity ? byteBufferDuplicate.remaining() : iCapacity;
            byteBufferDuplicate.get(bArr, 0, iRemaining);
            iCapacity2 = e(iCapacity2, bArr, 0, iRemaining);
        }
        if (iCapacity2 == 0) {
            return 1;
        }
        return iCapacity2;
    }
}
