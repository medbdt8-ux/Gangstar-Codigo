package com.explorestack.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class c0 extends c implements d0, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c0 f14643c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f14644e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f14645b;

    private static class a extends AbstractList implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c0 f14646a;

        a(c0 c0Var) {
            this.f14646a = c0Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f14646a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, byte[] bArr) {
            this.f14646a.k(i10, bArr);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] get(int i10) {
            return this.f14646a.getByteArray(i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] remove(int i10) {
            String strRemove = this.f14646a.remove(i10);
            ((AbstractList) this).modCount++;
            return c0.l(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] set(int i10, byte[] bArr) {
            Object objP = this.f14646a.p(i10, bArr);
            ((AbstractList) this).modCount++;
            return c0.l(objP);
        }
    }

    private static class b extends AbstractList implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c0 f14647a;

        b(c0 c0Var) {
            this.f14647a = c0Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f14647a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, ByteString byteString) {
            this.f14647a.j(i10, byteString);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public ByteString get(int i10) {
            return this.f14647a.getByteString(i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public ByteString remove(int i10) {
            String strRemove = this.f14647a.remove(i10);
            ((AbstractList) this).modCount++;
            return c0.m(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        public ByteString set(int i10, ByteString byteString) {
            Object objO = this.f14647a.o(i10, byteString);
            ((AbstractList) this).modCount++;
            return c0.m(objO);
        }
    }

    static {
        c0 c0Var = new c0();
        f14643c = c0Var;
        c0Var.makeImmutable();
        f14644e = c0Var;
    }

    public c0() {
        this(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i10, ByteString byteString) {
        c();
        this.f14645b.add(i10, byteString);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i10, byte[] bArr) {
        c();
        this.f14645b.add(i10, bArr);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] l(Object obj) {
        return obj instanceof byte[] ? (byte[]) obj : obj instanceof String ? Internal.toByteArray((String) obj) : ((ByteString) obj).toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ByteString m(Object obj) {
        return obj instanceof ByteString ? (ByteString) obj : obj instanceof String ? ByteString.copyFromUtf8((String) obj) : ByteString.copyFrom((byte[]) obj);
    }

    private static String n(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof ByteString ? ((ByteString) obj).toStringUtf8() : Internal.toStringUtf8((byte[]) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object o(int i10, ByteString byteString) {
        c();
        return this.f14645b.set(i10, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object p(int i10, byte[] bArr) {
        c();
        return this.f14645b.set(i10, bArr);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.explorestack.protobuf.d0
    public boolean addAllByteArray(Collection<byte[]> collection) {
        c();
        boolean zAddAll = this.f14645b.addAll(collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.explorestack.protobuf.d0
    public boolean addAllByteString(Collection<? extends ByteString> collection) {
        c();
        boolean zAddAll = this.f14645b.addAll(collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.explorestack.protobuf.d0
    public List<byte[]> asByteArrayList() {
        return new a(this);
    }

    @Override // com.explorestack.protobuf.d0, com.explorestack.protobuf.d1
    public List<ByteString> asByteStringList() {
        return new b(this);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        c();
        this.f14645b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.explorestack.protobuf.d0
    public byte[] getByteArray(int i10) {
        Object obj = this.f14645b.get(i10);
        byte[] bArrL = l(obj);
        if (bArrL != obj) {
            this.f14645b.set(i10, bArrL);
        }
        return bArrL;
    }

    @Override // com.explorestack.protobuf.d0
    public ByteString getByteString(int i10) {
        Object obj = this.f14645b.get(i10);
        ByteString byteStringM = m(obj);
        if (byteStringM != obj) {
            this.f14645b.set(i10, byteStringM);
        }
        return byteStringM;
    }

    @Override // com.explorestack.protobuf.d0
    public Object getRaw(int i10) {
        return this.f14645b.get(i10);
    }

    @Override // com.explorestack.protobuf.d0
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.f14645b);
    }

    @Override // com.explorestack.protobuf.d0
    public d0 getUnmodifiableView() {
        return isModifiable() ? new x1(this) : this;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.explorestack.protobuf.c, com.explorestack.protobuf.Internal.j
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.explorestack.protobuf.d0
    public void mergeFrom(d0 d0Var) {
        c();
        for (Object obj : d0Var.getUnderlyingElements()) {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                this.f14645b.add(Arrays.copyOf(bArr, bArr.length));
            } else {
                this.f14645b.add(obj);
            }
        }
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14645b.size();
    }

    public c0(int i10) {
        this(new ArrayList(i10));
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, String str) {
        c();
        this.f14645b.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends String> collection) {
        c();
        if (collection instanceof d0) {
            collection = ((d0) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f14645b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i10) {
        Object obj = this.f14645b.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.f14645b.set(i10, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String stringUtf82 = Internal.toStringUtf8(bArr);
        if (Internal.isValidUtf8(bArr)) {
            this.f14645b.set(i10, stringUtf82);
        }
        return stringUtf82;
    }

    @Override // com.explorestack.protobuf.c, com.explorestack.protobuf.Internal.j, com.explorestack.protobuf.Internal.a
    public c0 mutableCopyWithCapacity(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f14645b);
        return new c0(arrayList);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public String set(int i10, String str) {
        c();
        return n(this.f14645b.set(i10, str));
    }

    public c0(d0 d0Var) {
        this.f14645b = new ArrayList(d0Var.size());
        addAll(d0Var);
    }

    @Override // com.explorestack.protobuf.c, java.util.AbstractList, java.util.List
    public String remove(int i10) {
        c();
        Object objRemove = this.f14645b.remove(i10);
        ((AbstractList) this).modCount++;
        return n(objRemove);
    }

    @Override // com.explorestack.protobuf.d0
    public void add(ByteString byteString) {
        c();
        this.f14645b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // com.explorestack.protobuf.d0
    public void set(int i10, ByteString byteString) {
        o(i10, byteString);
    }

    public c0(List<String> list) {
        this(new ArrayList(list));
    }

    @Override // com.explorestack.protobuf.d0
    public void set(int i10, byte[] bArr) {
        p(i10, bArr);
    }

    private c0(ArrayList arrayList) {
        this.f14645b = arrayList;
    }

    @Override // com.explorestack.protobuf.d0
    public void add(byte[] bArr) {
        c();
        this.f14645b.add(bArr);
        ((AbstractList) this).modCount++;
    }
}
