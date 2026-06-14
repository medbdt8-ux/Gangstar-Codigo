package com.explorestack.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class x1 extends AbstractList implements d0, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f14797a;

    class a implements ListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator f14798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f14799b;

        a(int i10) {
            this.f14799b = i10;
            this.f14798a = x1.this.f14797a.listIterator(i10);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f14798a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f14798a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f14798a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f14798a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public String next() {
            return (String) this.f14798a.next();
        }

        @Override // java.util.ListIterator
        public String previous() {
            return (String) this.f14798a.previous();
        }

        @Override // java.util.ListIterator
        public void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator f14801a;

        b() {
            this.f14801a = x1.this.f14797a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14801a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public String next() {
            return (String) this.f14801a.next();
        }
    }

    public x1(d0 d0Var) {
        this.f14797a = d0Var;
    }

    @Override // com.explorestack.protobuf.d0
    public void add(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // com.explorestack.protobuf.d0
    public boolean addAllByteArray(Collection<byte[]> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.explorestack.protobuf.d0
    public boolean addAllByteString(Collection<? extends ByteString> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.explorestack.protobuf.d0
    public List<byte[]> asByteArrayList() {
        return Collections.unmodifiableList(this.f14797a.asByteArrayList());
    }

    @Override // com.explorestack.protobuf.d0, com.explorestack.protobuf.d1
    public List<ByteString> asByteStringList() {
        return Collections.unmodifiableList(this.f14797a.asByteStringList());
    }

    @Override // com.explorestack.protobuf.d0
    public byte[] getByteArray(int i10) {
        return this.f14797a.getByteArray(i10);
    }

    @Override // com.explorestack.protobuf.d0
    public ByteString getByteString(int i10) {
        return this.f14797a.getByteString(i10);
    }

    @Override // com.explorestack.protobuf.d0
    public Object getRaw(int i10) {
        return this.f14797a.getRaw(i10);
    }

    @Override // com.explorestack.protobuf.d0
    public List<?> getUnderlyingElements() {
        return this.f14797a.getUnderlyingElements();
    }

    @Override // com.explorestack.protobuf.d0
    public d0 getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    @Override // com.explorestack.protobuf.d0
    public void mergeFrom(d0 d0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.explorestack.protobuf.d0
    public void set(int i10, ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14797a.size();
    }

    @Override // com.explorestack.protobuf.d0
    public void add(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i10) {
        return (String) this.f14797a.get(i10);
    }

    @Override // com.explorestack.protobuf.d0
    public void set(int i10, byte[] bArr) {
        throw new UnsupportedOperationException();
    }
}
