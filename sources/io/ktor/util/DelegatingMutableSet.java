package io.ktor.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class DelegatingMutableSet<From, To> implements Set<To>, pc.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f69810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.l f69811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.l f69812c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f69813e;

    public static final class a implements Iterator, pc.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f69814a;

        a() {
            this.f69814a = DelegatingMutableSet.this.f69810a.iterator();
        }

        public final Iterator<From> getDelegateIterator() {
            return this.f69814a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f69814a.hasNext();
        }

        @Override // java.util.Iterator
        public To next() {
            return (To) DelegatingMutableSet.this.f69811b.invoke(this.f69814a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f69814a.remove();
        }
    }

    public DelegatingMutableSet(@NotNull Set<From> delegate, @NotNull oc.l convertTo, @NotNull oc.l convert) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(convertTo, "convertTo");
        Intrinsics.checkNotNullParameter(convert, "convert");
        this.f69810a = delegate;
        this.f69811b = convertTo;
        this.f69812c = convert;
        this.f69813e = delegate.size();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(To to) {
        return this.f69810a.add(this.f69812c.invoke(to));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(@NotNull Collection<? extends To> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f69810a.addAll(convert(elements));
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f69810a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f69810a.contains(this.f69812c.invoke(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f69810a.containsAll(convert(elements));
    }

    @NotNull
    public Collection<From> convert(@NotNull Collection<? extends To> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<? extends To> collection2 = collection;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f69812c.invoke(it.next()));
        }
        return arrayList;
    }

    @NotNull
    public Collection<To> convertTo(@NotNull Collection<? extends From> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<? extends From> collection2 = collection;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f69811b.invoke(it.next()));
        }
        return arrayList;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof Set)) {
            return false;
        }
        Collection<To> collectionConvertTo = convertTo(this.f69810a);
        return ((Set) obj).containsAll(collectionConvertTo) && collectionConvertTo.containsAll((Collection) obj);
    }

    public int getSize() {
        return this.f69813e;
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f69810a.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f69810a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<To> iterator() {
        return new a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f69810a.remove(this.f69812c.invoke(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f69810a.removeAll(kotlin.collections.b0.toSet(convert(elements)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f69810a.retainAll(kotlin.collections.b0.toSet(convert(elements)));
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @NotNull
    public String toString() {
        return convertTo(this.f69810a).toString();
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }
}
