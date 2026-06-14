package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class TopKSelector<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator f27196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f27197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f27199e;

    private TopKSelector(Comparator comparator, int i10) {
        this.f27196b = (Comparator) Preconditions.checkNotNull(comparator, "comparator");
        this.f27195a = i10;
        Preconditions.checkArgument(i10 >= 0, "k (%s) must be >= 0", i10);
        Preconditions.checkArgument(i10 <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i10);
        this.f27197c = new Object[IntMath.checkedMultiply(i10, 2)];
        this.f27198d = 0;
        this.f27199e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int b(int i10, int i11, int i12) {
        Object objA = r4.a(this.f27197c[i12]);
        Object[] objArr = this.f27197c;
        objArr[i12] = objArr[i11];
        int i13 = i10;
        while (i10 < i11) {
            if (this.f27196b.compare(r4.a(this.f27197c[i10]), objA) < 0) {
                c(i13, i10);
                i13++;
            }
            i10++;
        }
        Object[] objArr2 = this.f27197c;
        objArr2[i11] = objArr2[i13];
        objArr2[i13] = objA;
        return i13;
    }

    private void c(int i10, int i11) {
        Object[] objArr = this.f27197c;
        Object obj = objArr[i10];
        objArr[i10] = objArr[i11];
        objArr[i11] = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d() {
        int i10 = (this.f27195a * 2) - 1;
        int iLog2 = IntMath.log2(i10, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (iMax >= i10) {
                break;
            }
            int iB = b(iMax, i10, ((iMax + i10) + 1) >>> 1);
            int i13 = this.f27195a;
            if (iB <= i13) {
                if (iB >= i13) {
                    break;
                }
                iMax = Math.max(iB, iMax + 1);
                i12 = iB;
            } else {
                i10 = iB - 1;
            }
            i11++;
            if (i11 >= iLog2) {
                Arrays.sort(this.f27197c, iMax, i10 + 1, this.f27196b);
                break;
            }
        }
        this.f27198d = this.f27195a;
        this.f27199e = r4.a(this.f27197c[i12]);
        while (true) {
            i12++;
            if (i12 >= this.f27195a) {
                return;
            }
            if (this.f27196b.compare(r4.a(this.f27197c[i12]), r4.a(this.f27199e)) > 0) {
                this.f27199e = this.f27197c[i12];
            }
        }
    }

    public static <T extends Comparable<? super T>> TopKSelector<T> greatest(int i10) {
        return greatest(i10, Ordering.natural());
    }

    public static <T extends Comparable<? super T>> TopKSelector<T> least(int i10) {
        return least(i10, Ordering.natural());
    }

    /* JADX WARN: Multi-variable type inference failed */
    TopKSelector a(TopKSelector topKSelector) {
        for (int i10 = 0; i10 < topKSelector.f27198d; i10++) {
            offer(r4.a(topKSelector.f27197c[i10]));
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void offer(T t10) {
        int i10 = this.f27195a;
        if (i10 == 0) {
            return;
        }
        int i11 = this.f27198d;
        if (i11 == 0) {
            this.f27197c[0] = t10;
            this.f27199e = t10;
            this.f27198d = 1;
            return;
        }
        if (i11 < i10) {
            Object[] objArr = this.f27197c;
            this.f27198d = i11 + 1;
            objArr[i11] = t10;
            if (this.f27196b.compare(t10, r4.a(this.f27199e)) > 0) {
                this.f27199e = t10;
                return;
            }
            return;
        }
        if (this.f27196b.compare(t10, r4.a(this.f27199e)) < 0) {
            Object[] objArr2 = this.f27197c;
            int i12 = this.f27198d;
            int i13 = i12 + 1;
            this.f27198d = i13;
            objArr2[i12] = t10;
            if (i13 == this.f27195a * 2) {
                d();
            }
        }
    }

    public void offerAll(Iterable<? extends T> iterable) {
        offerAll(iterable.iterator());
    }

    public List<T> topK() {
        Object[] objArr = this.f27197c;
        Arrays.sort(objArr, 0, this.f27198d, this.f27196b);
        int i10 = this.f27198d;
        int i11 = this.f27195a;
        if (i10 > i11) {
            Object[] objArr2 = this.f27197c;
            Arrays.fill(objArr2, i11, objArr2.length, (Object) null);
            int i12 = this.f27195a;
            this.f27198d = i12;
            this.f27199e = this.f27197c[i12 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, this.f27198d)));
    }

    public static <T> TopKSelector<T> greatest(int i10, Comparator<? super T> comparator) {
        return new TopKSelector<>(Ordering.from(comparator).reverse(), i10);
    }

    public static <T> TopKSelector<T> least(int i10, Comparator<? super T> comparator) {
        return new TopKSelector<>(comparator, i10);
    }

    public void offerAll(Iterator<? extends T> it) {
        while (it.hasNext()) {
            offer(it.next());
        }
    }
}
