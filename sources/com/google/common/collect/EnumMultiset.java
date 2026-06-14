package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multisets;
import com.google.common.collect.q4;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class EnumMultiset<E extends Enum<E>> extends d implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Class f26532c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Enum[] f26533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int[] f26534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int f26535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient long f26536h;

    class a extends c {
        a() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.EnumMultiset.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Enum a(int i10) {
            return EnumMultiset.this.f26533e[i10];
        }
    }

    class b extends c {

        class a extends Multisets.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f26539a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f26540b;

            a(b bVar, int i10) {
                this.f26539a = i10;
                this.f26540b = bVar;
            }

            @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
            public int getCount() {
                return EnumMultiset.this.f26534f[this.f26539a];
            }

            @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
            public E getElement() {
                return (E) EnumMultiset.this.f26533e[this.f26539a];
            }
        }

        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.EnumMultiset.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q4.a a(int i10) {
            return new a(this, i10);
        }
    }

    abstract class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26541a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26542b = -1;

        c() {
        }

        abstract Object a(int i10);

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f26541a < EnumMultiset.this.f26533e.length) {
                int[] iArr = EnumMultiset.this.f26534f;
                int i10 = this.f26541a;
                if (iArr[i10] > 0) {
                    return true;
                }
                this.f26541a = i10 + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objA = a(this.f26541a);
            int i10 = this.f26541a;
            this.f26542b = i10;
            this.f26541a = i10 + 1;
            return objA;
        }

        @Override // java.util.Iterator
        public void remove() {
            l2.e(this.f26542b >= 0);
            if (EnumMultiset.this.f26534f[this.f26542b] > 0) {
                EnumMultiset.l(EnumMultiset.this);
                EnumMultiset.m(EnumMultiset.this, r0.f26534f[this.f26542b]);
                EnumMultiset.this.f26534f[this.f26542b] = 0;
            }
            this.f26542b = -1;
        }
    }

    private EnumMultiset(Class cls) {
        this.f26532c = cls;
        Preconditions.checkArgument(cls.isEnum());
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.f26533e = enumArr;
        this.f26534f = new int[enumArr.length];
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Class<E> cls) {
        return new EnumMultiset<>(cls);
    }

    static /* synthetic */ int l(EnumMultiset enumMultiset) {
        int i10 = enumMultiset.f26535g;
        enumMultiset.f26535g = i10 - 1;
        return i10;
    }

    static /* synthetic */ long m(EnumMultiset enumMultiset, long j10) {
        long j11 = enumMultiset.f26536h - j10;
        enumMultiset.f26536h = j11;
        return j11;
    }

    private void n(Object obj) {
        Preconditions.checkNotNull(obj);
        if (o(obj)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.f26532c + " but got " + obj);
    }

    private boolean o(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r52 = (Enum) obj;
        int iOrdinal = r52.ordinal();
        Enum[] enumArr = this.f26533e;
        return iOrdinal < enumArr.length && enumArr[iOrdinal] == r52;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Class cls = (Class) object;
        this.f26532c = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.f26533e = enumArr;
        this.f26534f = new int[enumArr.length];
        a5.f(this, objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f26532c);
        a5.k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.f26534f, 0);
        this.f26536h = 0L;
        this.f26535g = 0;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int count(Object obj) {
        if (obj == null || !o(obj)) {
            return 0;
        }
        return this.f26534f[((Enum) obj).ordinal()];
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.d
    int g() {
        return this.f26535g;
    }

    @Override // com.google.common.collect.d
    Iterator h() {
        return new a();
    }

    @Override // com.google.common.collect.d
    Iterator i() {
        return new b();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.q4
    public Iterator<E> iterator() {
        return Multisets.h(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int remove(Object obj, int i10) {
        if (obj == null || !o(obj)) {
            return 0;
        }
        Enum r12 = (Enum) obj;
        l2.b(i10, "occurrences");
        if (i10 == 0) {
            return count(obj);
        }
        int iOrdinal = r12.ordinal();
        int[] iArr = this.f26534f;
        int i11 = iArr[iOrdinal];
        if (i11 == 0) {
            return 0;
        }
        if (i11 <= i10) {
            iArr[iOrdinal] = 0;
            this.f26535g--;
            this.f26536h -= (long) i11;
        } else {
            iArr[iOrdinal] = i11 - i10;
            this.f26536h -= (long) i10;
        }
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public int size() {
        return Ints.saturatedCast(this.f26536h);
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        Preconditions.checkArgument(it.hasNext(), "EnumMultiset constructor passed empty Iterable");
        EnumMultiset<E> enumMultiset = new EnumMultiset<>(it.next().getDeclaringClass());
        Iterables.addAll(enumMultiset, iterable);
        return enumMultiset;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int add(E e10, int i10) {
        n(e10);
        l2.b(i10, "occurrences");
        if (i10 == 0) {
            return count(e10);
        }
        int iOrdinal = e10.ordinal();
        int i11 = this.f26534f[iOrdinal];
        long j10 = i10;
        long j11 = ((long) i11) + j10;
        Preconditions.checkArgument(j11 <= 2147483647L, "too many occurrences: %s", j11);
        this.f26534f[iOrdinal] = (int) j11;
        if (i11 == 0) {
            this.f26535g++;
        }
        this.f26536h += j10;
        return i11;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ boolean setCount(Object obj, int i10, int i11) {
        return super.setCount(obj, i10, i11);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int setCount(E e10, int i10) {
        n(e10);
        l2.b(i10, "count");
        int iOrdinal = e10.ordinal();
        int[] iArr = this.f26534f;
        int i11 = iArr[iOrdinal];
        iArr[iOrdinal] = i10;
        this.f26536h += (long) (i10 - i11);
        if (i11 == 0 && i10 > 0) {
            this.f26535g++;
        } else if (i11 > 0 && i10 == 0) {
            this.f26535g--;
        }
        return i11;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable, Class<E> cls) {
        EnumMultiset<E> enumMultisetCreate = create(cls);
        Iterables.addAll(enumMultisetCreate, iterable);
        return enumMultisetCreate;
    }
}
