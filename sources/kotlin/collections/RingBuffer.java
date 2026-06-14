package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class RingBuffer<T> extends d implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f77605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77607c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f77608e;

    public static final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f77609c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f77610e;

        a() {
            this.f77609c = RingBuffer.this.size();
            this.f77610e = RingBuffer.this.f77607c;
        }

        @Override // kotlin.collections.c
        protected void a() {
            if (this.f77609c == 0) {
                b();
                return;
            }
            c(RingBuffer.this.f77605a[this.f77610e]);
            this.f77610e = (this.f77610e + 1) % RingBuffer.this.f77606b;
            this.f77609c--;
        }
    }

    public RingBuffer(@NotNull Object[] buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f77605a = buffer;
        if (i10 < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i10).toString());
        }
        if (i10 <= buffer.length) {
            this.f77606b = buffer.length;
            this.f77608e = i10;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i10 + " cannot be larger than the buffer size: " + buffer.length).toString());
    }

    @Override // java.util.Collection, java.util.List
    public final void add(T t10) {
        if (isFull()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.f77605a[(this.f77607c + size()) % this.f77606b] = t10;
        this.f77608e = size() + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final RingBuffer<T> expanded(int i10) {
        Object[] array;
        int i11 = this.f77606b;
        int iCoerceAtMost = kotlin.ranges.m.coerceAtMost(i11 + (i11 >> 1) + 1, i10);
        if (this.f77607c == 0) {
            array = Arrays.copyOf(this.f77605a, iCoerceAtMost);
            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iCoerceAtMost]);
        }
        return new RingBuffer<>(array, size());
    }

    @Override // kotlin.collections.d, java.util.List
    public T get(int i10) {
        d.Companion.checkElementIndex$kotlin_stdlib(i10, size());
        return (T) this.f77605a[(this.f77607c + i10) % this.f77606b];
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public int getSize() {
        return this.f77608e;
    }

    public final boolean isFull() {
        return size() == this.f77606b;
    }

    @Override // kotlin.collections.d, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<T> iterator() {
        return new a();
    }

    public final void removeFirst(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i10).toString());
        }
        if (i10 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i10 + ", size = " + size()).toString());
        }
        if (i10 > 0) {
            int i11 = this.f77607c;
            int i12 = (i11 + i10) % this.f77606b;
            if (i11 > i12) {
                n.fill(this.f77605a, (Object) null, i11, this.f77606b);
                n.fill(this.f77605a, (Object) null, 0, i12);
            } else {
                n.fill(this.f77605a, (Object) null, i11, i12);
            }
            this.f77607c = i12;
            this.f77608e = size() - i10;
        }
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        Object[] objArr = array;
        if (length < size()) {
            Object[] objArr2 = (T[]) Arrays.copyOf(array, size());
            Intrinsics.checkNotNullExpressionValue(objArr2, "copyOf(...)");
            objArr = objArr2;
        }
        int size = size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = this.f77607c; i11 < size && i12 < this.f77606b; i12++) {
            objArr[i11] = this.f77605a[i12];
            i11++;
        }
        while (i11 < size) {
            objArr[i11] = this.f77605a[i10];
            i11++;
            i10++;
        }
        return (T[]) b0.terminateCollectionToArray(size, objArr);
    }

    public RingBuffer(int i10) {
        this(new Object[i10], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
