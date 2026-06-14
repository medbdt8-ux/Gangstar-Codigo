package com.google.common.primitives;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class ImmutableIntArray implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ImmutableIntArray f28016b = new ImmutableIntArray(new int[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f28017a;
    private final int[] array;
    private final int end;

    static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        private final ImmutableIntArray parent;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.parent.equals(((AsList) obj).parent);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i10 = this.parent.f28017a;
            for (Object obj2 : list) {
                if (obj2 instanceof Integer) {
                    int i11 = i10 + 1;
                    if (this.parent.array[i10] == ((Integer) obj2).intValue()) {
                        i10 = i11;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.parent.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.parent.indexOf(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.parent.lastIndexOf(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i10, int i11) {
            return this.parent.subArray(i10, i11).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableIntArray immutableIntArray) {
            this.parent = immutableIntArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i10) {
            return Integer.valueOf(this.parent.get(i10));
        }
    }

    public static b builder(int i10) {
        Preconditions.checkArgument(i10 >= 0, "Invalid initialCapacity: %s", i10);
        return new b(i10);
    }

    public static ImmutableIntArray copyOf(int[] iArr) {
        return iArr.length == 0 ? f28016b : new ImmutableIntArray(Arrays.copyOf(iArr, iArr.length));
    }

    private boolean g() {
        return this.f28017a > 0 || this.end < this.array.length;
    }

    public static ImmutableIntArray of() {
        return f28016b;
    }

    public List<Integer> asList() {
        return new AsList();
    }

    public boolean contains(int i10) {
        return indexOf(i10) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableIntArray)) {
            return false;
        }
        ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
        if (length() != immutableIntArray.length()) {
            return false;
        }
        for (int i10 = 0; i10 < length(); i10++) {
            if (get(i10) != immutableIntArray.get(i10)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i10) {
        Preconditions.checkElementIndex(i10, length());
        return this.array[this.f28017a + i10];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i10 = this.f28017a; i10 < this.end; i10++) {
            iHashCode = (iHashCode * 31) + Ints.hashCode(this.array[i10]);
        }
        return iHashCode;
    }

    public int indexOf(int i10) {
        for (int i11 = this.f28017a; i11 < this.end; i11++) {
            if (this.array[i11] == i10) {
                return i11 - this.f28017a;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.f28017a;
    }

    public int lastIndexOf(int i10) {
        int i11;
        int i12 = this.end;
        do {
            i12--;
            i11 = this.f28017a;
            if (i12 < i11) {
                return -1;
            }
        } while (this.array[i12] != i10);
        return i12 - i11;
    }

    public int length() {
        return this.end - this.f28017a;
    }

    Object readResolve() {
        return isEmpty() ? f28016b : this;
    }

    public ImmutableIntArray subArray(int i10, int i11) {
        Preconditions.checkPositionIndexes(i10, i11, length());
        if (i10 == i11) {
            return f28016b;
        }
        int[] iArr = this.array;
        int i12 = this.f28017a;
        return new ImmutableIntArray(iArr, i10 + i12, i12 + i11);
    }

    public int[] toArray() {
        return Arrays.copyOfRange(this.array, this.f28017a, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(length() * 5);
        sb2.append('[');
        sb2.append(this.array[this.f28017a]);
        int i10 = this.f28017a;
        while (true) {
            i10++;
            if (i10 >= this.end) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.array[i10]);
        }
    }

    public ImmutableIntArray trimmed() {
        return g() ? new ImmutableIntArray(toArray()) : this;
    }

    Object writeReplace() {
        return trimmed();
    }

    private ImmutableIntArray(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static ImmutableIntArray copyOf(Collection<Integer> collection) {
        return collection.isEmpty() ? f28016b : new ImmutableIntArray(Ints.toArray(collection));
    }

    public static ImmutableIntArray of(int i10) {
        return new ImmutableIntArray(new int[]{i10});
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f28018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f28019b = 0;

        b(int i10) {
            this.f28018a = new int[i10];
        }

        private void a(int i10) {
            int i11 = this.f28019b + i10;
            int[] iArr = this.f28018a;
            if (i11 > iArr.length) {
                this.f28018a = Arrays.copyOf(iArr, b(iArr.length, i11));
            }
        }

        private static int b(int i10, int i11) {
            if (i11 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public b add(int i10) {
            a(1);
            int[] iArr = this.f28018a;
            int i11 = this.f28019b;
            iArr[i11] = i10;
            this.f28019b = i11 + 1;
            return this;
        }

        public b addAll(int[] iArr) {
            a(iArr.length);
            System.arraycopy(iArr, 0, this.f28018a, this.f28019b, iArr.length);
            this.f28019b += iArr.length;
            return this;
        }

        public ImmutableIntArray build() {
            if (this.f28019b == 0) {
                return ImmutableIntArray.f28016b;
            }
            return new ImmutableIntArray(this.f28018a, 0, this.f28019b);
        }

        public b addAll(Iterable<Integer> iterable) {
            if (iterable instanceof Collection) {
                return addAll((Collection<Integer>) iterable);
            }
            Iterator<Integer> it = iterable.iterator();
            while (it.hasNext()) {
                add(it.next().intValue());
            }
            return this;
        }

        public b addAll(Collection<Integer> collection) {
            a(collection.size());
            for (Integer num : collection) {
                int[] iArr = this.f28018a;
                int i10 = this.f28019b;
                this.f28019b = i10 + 1;
                iArr[i10] = num.intValue();
            }
            return this;
        }

        public b addAll(ImmutableIntArray immutableIntArray) {
            a(immutableIntArray.length());
            System.arraycopy(immutableIntArray.array, immutableIntArray.f28017a, this.f28018a, this.f28019b, immutableIntArray.length());
            this.f28019b += immutableIntArray.length();
            return this;
        }
    }

    private ImmutableIntArray(int[] iArr, int i10, int i11) {
        this.array = iArr;
        this.f28017a = i10;
        this.end = i11;
    }

    public static b builder() {
        return new b(10);
    }

    public static ImmutableIntArray copyOf(Iterable<Integer> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection<Integer>) iterable);
        }
        return builder().addAll(iterable).build();
    }

    public static ImmutableIntArray of(int i10, int i11) {
        return new ImmutableIntArray(new int[]{i10, i11});
    }

    public static ImmutableIntArray of(int i10, int i11, int i12) {
        return new ImmutableIntArray(new int[]{i10, i11, i12});
    }

    public static ImmutableIntArray of(int i10, int i11, int i12, int i13) {
        return new ImmutableIntArray(new int[]{i10, i11, i12, i13});
    }

    public static ImmutableIntArray of(int i10, int i11, int i12, int i13, int i14) {
        return new ImmutableIntArray(new int[]{i10, i11, i12, i13, i14});
    }

    public static ImmutableIntArray of(int i10, int i11, int i12, int i13, int i14, int i15) {
        return new ImmutableIntArray(new int[]{i10, i11, i12, i13, i14, i15});
    }

    public static ImmutableIntArray of(int i10, int... iArr) {
        Preconditions.checkArgument(iArr.length <= 2147483646, "the total number of elements must fit in an int");
        int[] iArr2 = new int[iArr.length + 1];
        iArr2[0] = i10;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new ImmutableIntArray(iArr2);
    }
}
