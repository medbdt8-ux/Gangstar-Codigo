package com.explorestack.protobuf;

import com.explorestack.protobuf.ByteString;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class RopeByteString extends ByteString {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f14412a = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    class a extends ByteString.AbstractByteIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f14413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ByteString.ByteIterator f14414b = a();

        a() {
            this.f14413a = new c(RopeByteString.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.explorestack.protobuf.ByteString$ByteIterator] */
        private ByteString.ByteIterator a() {
            if (this.f14413a.hasNext()) {
                return this.f14413a.next().iterator2();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14414b != null;
        }

        @Override // com.explorestack.protobuf.ByteString.ByteIterator
        public byte nextByte() {
            ByteString.ByteIterator byteIterator = this.f14414b;
            if (byteIterator == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = byteIterator.nextByte();
            if (!this.f14414b.hasNext()) {
                this.f14414b = a();
            }
            return bNextByte;
        }
    }

    private static final class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque f14417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteString.LeafByteString f14418b;

        /* synthetic */ c(ByteString byteString, a aVar) {
            this(byteString);
        }

        private ByteString.LeafByteString a(ByteString byteString) {
            while (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                this.f14417a.push(ropeByteString);
                byteString = ropeByteString.left;
            }
            return (ByteString.LeafByteString) byteString;
        }

        private ByteString.LeafByteString b() {
            ByteString.LeafByteString leafByteStringA;
            do {
                ArrayDeque arrayDeque = this.f14417a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByteStringA = a(((RopeByteString) this.f14417a.pop()).right);
            } while (leafByteStringA.isEmpty());
            return leafByteStringA;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14418b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(ByteString byteString) {
            if (!(byteString instanceof RopeByteString)) {
                this.f14417a = null;
                this.f14418b = (ByteString.LeafByteString) byteString;
                return;
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.getTreeDepth());
            this.f14417a = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.f14418b = a(ropeByteString.left);
        }

        @Override // java.util.Iterator
        public ByteString.LeafByteString next() {
            ByteString.LeafByteString leafByteString = this.f14418b;
            if (leafByteString == null) {
                throw new NoSuchElementException();
            }
            this.f14418b = b();
            return leafByteString;
        }
    }

    /* synthetic */ RopeByteString(ByteString byteString, ByteString byteString2, a aVar) {
        this(byteString, byteString2);
    }

    static ByteString c(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return d(byteString, byteString2);
        }
        if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            if (ropeByteString.right.size() + byteString2.size() < 128) {
                return new RopeByteString(ropeByteString.left, d(ropeByteString.right, byteString2));
            }
            if (ropeByteString.left.getTreeDepth() > ropeByteString.right.getTreeDepth() && ropeByteString.getTreeDepth() > byteString2.getTreeDepth()) {
                return new RopeByteString(ropeByteString.left, new RopeByteString(ropeByteString.right, byteString2));
            }
        }
        return size >= f(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1) ? new RopeByteString(byteString, byteString2) : new b(null).b(byteString, byteString2);
    }

    private static ByteString d(ByteString byteString, ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return ByteString.wrap(bArr);
    }

    private boolean e(ByteString byteString) {
        a aVar = null;
        c cVar = new c(this, aVar);
        ByteString.LeafByteString leafByteString = (ByteString.LeafByteString) cVar.next();
        c cVar2 = new c(byteString, aVar);
        ByteString.LeafByteString leafByteString2 = (ByteString.LeafByteString) cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = leafByteString.size() - i10;
            int size2 = leafByteString2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? leafByteString.equalsRange(leafByteString2, i11, iMin) : leafByteString2.equalsRange(leafByteString, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.totalLength;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i10 = 0;
                leafByteString = (ByteString.LeafByteString) cVar.next();
            } else {
                i10 += iMin;
                leafByteString = leafByteString;
            }
            if (iMin == size2) {
                leafByteString2 = (ByteString.LeafByteString) cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    static int f(int i10) {
        int[] iArr = f14412a;
        if (i10 >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i10];
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.explorestack.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.explorestack.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.explorestack.protobuf.ByteString
    public byte byteAt(int i10) {
        ByteString.checkIndex(i10, this.totalLength);
        return internalByteAt(i10);
    }

    @Override // com.explorestack.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.explorestack.protobuf.ByteString
    protected void copyToInternal(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            this.left.copyToInternal(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.right.copyToInternal(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.left.copyToInternal(bArr, i10, i11, i15);
            this.right.copyToInternal(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // com.explorestack.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (this.totalLength != byteString.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int iPeekCachedHashCode = peekCachedHashCode();
        int iPeekCachedHashCode2 = byteString.peekCachedHashCode();
        if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
            return e(byteString);
        }
        return false;
    }

    @Override // com.explorestack.protobuf.ByteString
    protected int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.explorestack.protobuf.ByteString
    byte internalByteAt(int i10) {
        int i11 = this.leftLength;
        return i10 < i11 ? this.left.internalByteAt(i10) : this.right.internalByteAt(i10 - i11);
    }

    @Override // com.explorestack.protobuf.ByteString
    protected boolean isBalanced() {
        return this.totalLength >= f(this.treeDepth);
    }

    @Override // com.explorestack.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.explorestack.protobuf.ByteString
    public CodedInputStream newCodedInput() {
        return CodedInputStream.b(asReadOnlyByteBufferList(), true);
    }

    @Override // com.explorestack.protobuf.ByteString
    public InputStream newInput() {
        return new d();
    }

    @Override // com.explorestack.protobuf.ByteString
    protected int partialHash(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            return this.left.partialHash(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.right.partialHash(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.right.partialHash(this.left.partialHash(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.explorestack.protobuf.ByteString
    protected int partialIsValidUtf8(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.leftLength;
        if (i13 <= i14) {
            return this.left.partialIsValidUtf8(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.right.partialIsValidUtf8(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.explorestack.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.explorestack.protobuf.ByteString
    public ByteString substring(int i10, int i11) {
        int iCheckRange = ByteString.checkRange(i10, i11, this.totalLength);
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        if (iCheckRange == this.totalLength) {
            return this;
        }
        int i12 = this.leftLength;
        return i11 <= i12 ? this.left.substring(i10, i11) : i10 >= i12 ? this.right.substring(i10 - i12, i11 - i12) : new RopeByteString(this.left.substring(i10), this.right.substring(0, i11 - this.leftLength));
    }

    @Override // com.explorestack.protobuf.ByteString
    protected String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.explorestack.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.explorestack.protobuf.ByteString
    void writeToInternal(OutputStream outputStream, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        int i13 = this.leftLength;
        if (i12 <= i13) {
            this.left.writeToInternal(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.right.writeToInternal(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.left.writeToInternal(outputStream, i10, i14);
            this.right.writeToInternal(outputStream, 0, i11 - i14);
        }
    }

    @Override // com.explorestack.protobuf.ByteString
    void writeToReverse(j jVar) throws IOException {
        this.right.writeToReverse(jVar);
        this.left.writeToReverse(jVar);
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque f14416a;

        private b() {
            this.f14416a = new ArrayDeque();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ByteString b(ByteString byteString, ByteString byteString2) {
            c(byteString);
            c(byteString2);
            ByteString ropeByteString = (ByteString) this.f14416a.pop();
            while (!this.f14416a.isEmpty()) {
                ropeByteString = new RopeByteString((ByteString) this.f14416a.pop(), ropeByteString, null);
            }
            return ropeByteString;
        }

        private void c(ByteString byteString) {
            if (byteString.isBalanced()) {
                e(byteString);
                return;
            }
            if (byteString instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString;
                c(ropeByteString.left);
                c(ropeByteString.right);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        private int d(int i10) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.f14412a, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(ByteString byteString) {
            a aVar;
            int iD = d(byteString.size());
            int iF = RopeByteString.f(iD + 1);
            if (this.f14416a.isEmpty() || ((ByteString) this.f14416a.peek()).size() >= iF) {
                this.f14416a.push(byteString);
                return;
            }
            int iF2 = RopeByteString.f(iD);
            ByteString ropeByteString = (ByteString) this.f14416a.pop();
            while (true) {
                aVar = null;
                if (this.f14416a.isEmpty() || ((ByteString) this.f14416a.peek()).size() >= iF2) {
                    break;
                } else {
                    ropeByteString = new RopeByteString((ByteString) this.f14416a.pop(), ropeByteString, aVar);
                }
            }
            RopeByteString ropeByteString2 = new RopeByteString(ropeByteString, byteString, aVar);
            while (!this.f14416a.isEmpty()) {
                if (((ByteString) this.f14416a.peek()).size() >= RopeByteString.f(d(ropeByteString2.size()) + 1)) {
                    break;
                } else {
                    ropeByteString2 = new RopeByteString((ByteString) this.f14416a.pop(), ropeByteString2, aVar);
                }
            }
            this.f14416a.push(ropeByteString2);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private RopeByteString(ByteString byteString, ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = size + byteString2.size();
        this.treeDepth = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    @Override // com.explorestack.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new a();
    }

    @Override // com.explorestack.protobuf.ByteString
    void writeTo(j jVar) throws IOException {
        this.left.writeTo(jVar);
        this.right.writeTo(jVar);
    }

    private class d extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f14419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteString.LeafByteString f14420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14421c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f14422e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f14423f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f14424g;

        public d() {
            k();
        }

        private void d() {
            if (this.f14420b != null) {
                int i10 = this.f14422e;
                int i11 = this.f14421c;
                if (i10 == i11) {
                    this.f14423f += i11;
                    this.f14422e = 0;
                    if (!this.f14419a.hasNext()) {
                        this.f14420b = null;
                        this.f14421c = 0;
                    } else {
                        ByteString.LeafByteString next = this.f14419a.next();
                        this.f14420b = next;
                        this.f14421c = next.size();
                    }
                }
            }
        }

        private int h() {
            return RopeByteString.this.size() - (this.f14423f + this.f14422e);
        }

        private void k() {
            c cVar = new c(RopeByteString.this, null);
            this.f14419a = cVar;
            ByteString.LeafByteString next = cVar.next();
            this.f14420b = next;
            this.f14421c = next.size();
            this.f14422e = 0;
            this.f14423f = 0;
        }

        private int l(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (i12 > 0) {
                d();
                if (this.f14420b == null) {
                    break;
                }
                int iMin = Math.min(this.f14421c - this.f14422e, i12);
                if (bArr != null) {
                    this.f14420b.copyTo(bArr, this.f14422e, i10, iMin);
                    i10 += iMin;
                }
                this.f14422e += iMin;
                i12 -= iMin;
            }
            return i11 - i12;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return h();
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.f14424g = this.f14423f + this.f14422e;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            int iL = l(bArr, i10, i11);
            if (iL != 0) {
                return iL;
            }
            if (i11 > 0 || h() == 0) {
                return -1;
            }
            return iL;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            k();
            l(null, 0, this.f14424g);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j10 > 2147483647L) {
                j10 = 2147483647L;
            }
            return l(null, 0, (int) j10);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            d();
            ByteString.LeafByteString leafByteString = this.f14420b;
            if (leafByteString == null) {
                return -1;
            }
            int i10 = this.f14422e;
            this.f14422e = i10 + 1;
            return leafByteString.byteAt(i10) & 255;
        }
    }
}
