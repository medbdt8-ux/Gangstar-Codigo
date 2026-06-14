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
public final class ImmutableDoubleArray implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ImmutableDoubleArray f28012b = new ImmutableDoubleArray(new double[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f28013a;
    private final double[] array;
    private final int end;

    static class AsList extends AbstractList<Double> implements RandomAccess, Serializable {
        private final ImmutableDoubleArray parent;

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
            int i10 = this.parent.f28013a;
            for (Object obj2 : list) {
                if (obj2 instanceof Double) {
                    int i11 = i10 + 1;
                    if (ImmutableDoubleArray.f(this.parent.array[i10], ((Double) obj2).doubleValue())) {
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
            if (obj instanceof Double) {
                return this.parent.indexOf(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Double) {
                return this.parent.lastIndexOf(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int i10, int i11) {
            return this.parent.subArray(i10, i11).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableDoubleArray immutableDoubleArray) {
            this.parent = immutableDoubleArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int i10) {
            return Double.valueOf(this.parent.get(i10));
        }
    }

    public static b builder(int i10) {
        Preconditions.checkArgument(i10 >= 0, "Invalid initialCapacity: %s", i10);
        return new b(i10);
    }

    public static ImmutableDoubleArray copyOf(double[] dArr) {
        return dArr.length == 0 ? f28012b : new ImmutableDoubleArray(Arrays.copyOf(dArr, dArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(double d10, double d11) {
        return Double.doubleToLongBits(d10) == Double.doubleToLongBits(d11);
    }

    private boolean g() {
        return this.f28013a > 0 || this.end < this.array.length;
    }

    public static ImmutableDoubleArray of() {
        return f28012b;
    }

    public List<Double> asList() {
        return new AsList();
    }

    public boolean contains(double d10) {
        return indexOf(d10) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableDoubleArray)) {
            return false;
        }
        ImmutableDoubleArray immutableDoubleArray = (ImmutableDoubleArray) obj;
        if (length() != immutableDoubleArray.length()) {
            return false;
        }
        for (int i10 = 0; i10 < length(); i10++) {
            if (!f(get(i10), immutableDoubleArray.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public double get(int i10) {
        Preconditions.checkElementIndex(i10, length());
        return this.array[this.f28013a + i10];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i10 = this.f28013a; i10 < this.end; i10++) {
            iHashCode = (iHashCode * 31) + Doubles.hashCode(this.array[i10]);
        }
        return iHashCode;
    }

    public int indexOf(double d10) {
        for (int i10 = this.f28013a; i10 < this.end; i10++) {
            if (f(this.array[i10], d10)) {
                return i10 - this.f28013a;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.f28013a;
    }

    public int lastIndexOf(double d10) {
        int i10 = this.end;
        do {
            i10--;
            if (i10 < this.f28013a) {
                return -1;
            }
        } while (!f(this.array[i10], d10));
        return i10 - this.f28013a;
    }

    public int length() {
        return this.end - this.f28013a;
    }

    Object readResolve() {
        return isEmpty() ? f28012b : this;
    }

    public ImmutableDoubleArray subArray(int i10, int i11) {
        Preconditions.checkPositionIndexes(i10, i11, length());
        if (i10 == i11) {
            return f28012b;
        }
        double[] dArr = this.array;
        int i12 = this.f28013a;
        return new ImmutableDoubleArray(dArr, i10 + i12, i12 + i11);
    }

    public double[] toArray() {
        return Arrays.copyOfRange(this.array, this.f28013a, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(length() * 5);
        sb2.append('[');
        sb2.append(this.array[this.f28013a]);
        int i10 = this.f28013a;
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

    public ImmutableDoubleArray trimmed() {
        return g() ? new ImmutableDoubleArray(toArray()) : this;
    }

    Object writeReplace() {
        return trimmed();
    }

    private ImmutableDoubleArray(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    public static ImmutableDoubleArray of(double d10) {
        return new ImmutableDoubleArray(new double[]{d10});
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double[] f28014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f28015b = 0;

        b(int i10) {
            this.f28014a = new double[i10];
        }

        private void a(int i10) {
            int i11 = this.f28015b + i10;
            double[] dArr = this.f28014a;
            if (i11 > dArr.length) {
                this.f28014a = Arrays.copyOf(dArr, b(dArr.length, i11));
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

        public b add(double d10) {
            a(1);
            double[] dArr = this.f28014a;
            int i10 = this.f28015b;
            dArr[i10] = d10;
            this.f28015b = i10 + 1;
            return this;
        }

        public b addAll(double[] dArr) {
            a(dArr.length);
            System.arraycopy(dArr, 0, this.f28014a, this.f28015b, dArr.length);
            this.f28015b += dArr.length;
            return this;
        }

        public ImmutableDoubleArray build() {
            if (this.f28015b == 0) {
                return ImmutableDoubleArray.f28012b;
            }
            return new ImmutableDoubleArray(this.f28014a, 0, this.f28015b);
        }

        public b addAll(Iterable<Double> iterable) {
            if (iterable instanceof Collection) {
                return addAll((Collection<Double>) iterable);
            }
            Iterator<Double> it = iterable.iterator();
            while (it.hasNext()) {
                add(it.next().doubleValue());
            }
            return this;
        }

        public b addAll(Collection<Double> collection) {
            a(collection.size());
            for (Double d10 : collection) {
                double[] dArr = this.f28014a;
                int i10 = this.f28015b;
                this.f28015b = i10 + 1;
                dArr[i10] = d10.doubleValue();
            }
            return this;
        }

        public b addAll(ImmutableDoubleArray immutableDoubleArray) {
            a(immutableDoubleArray.length());
            System.arraycopy(immutableDoubleArray.array, immutableDoubleArray.f28013a, this.f28014a, this.f28015b, immutableDoubleArray.length());
            this.f28015b += immutableDoubleArray.length();
            return this;
        }
    }

    private ImmutableDoubleArray(double[] dArr, int i10, int i11) {
        this.array = dArr;
        this.f28013a = i10;
        this.end = i11;
    }

    public static b builder() {
        return new b(10);
    }

    public static ImmutableDoubleArray of(double d10, double d11) {
        return new ImmutableDoubleArray(new double[]{d10, d11});
    }

    public static ImmutableDoubleArray copyOf(Collection<Double> collection) {
        return collection.isEmpty() ? f28012b : new ImmutableDoubleArray(Doubles.toArray(collection));
    }

    public static ImmutableDoubleArray of(double d10, double d11, double d12) {
        return new ImmutableDoubleArray(new double[]{d10, d11, d12});
    }

    public static ImmutableDoubleArray copyOf(Iterable<Double> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection<Double>) iterable);
        }
        return builder().addAll(iterable).build();
    }

    public static ImmutableDoubleArray of(double d10, double d11, double d12, double d13) {
        return new ImmutableDoubleArray(new double[]{d10, d11, d12, d13});
    }

    public static ImmutableDoubleArray of(double d10, double d11, double d12, double d13, double d14) {
        return new ImmutableDoubleArray(new double[]{d10, d11, d12, d13, d14});
    }

    public static ImmutableDoubleArray of(double d10, double d11, double d12, double d13, double d14, double d15) {
        return new ImmutableDoubleArray(new double[]{d10, d11, d12, d13, d14, d15});
    }

    public static ImmutableDoubleArray of(double d10, double... dArr) {
        Preconditions.checkArgument(dArr.length <= 2147483646, "the total number of elements must fit in an int");
        double[] dArr2 = new double[dArr.length + 1];
        dArr2[0] = d10;
        System.arraycopy(dArr, 0, dArr2, 1, dArr.length);
        return new ImmutableDoubleArray(dArr2);
    }
}
