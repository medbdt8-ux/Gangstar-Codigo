package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends hc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MapBuilder f77641a;

    public a(@NotNull MapBuilder<Object, Object> backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        this.f77641a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@NotNull Collection<? extends Map.Entry<Object, Object>> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f77641a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f77641a.containsAllEntries$kotlin_stdlib(elements);
    }

    @Override // hc.a
    public boolean containsEntry(@NotNull Map.Entry<Object, Object> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.f77641a.containsEntry$kotlin_stdlib(element);
    }

    @NotNull
    public final MapBuilder<Object, Object> getBacking() {
        return this.f77641a;
    }

    @Override // kotlin.collections.j
    public int getSize() {
        return this.f77641a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f77641a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<Map.Entry<Object, Object>> iterator() {
        return this.f77641a.entriesIterator$kotlin_stdlib();
    }

    @Override // hc.a
    public boolean remove(@NotNull Map.Entry<Object, Object> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.f77641a.removeEntry$kotlin_stdlib(element);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f77641a.checkIsMutable$kotlin_stdlib();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@NotNull Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f77641a.checkIsMutable$kotlin_stdlib();
        return super.retainAll(elements);
    }

    @Override // kotlin.collections.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(@NotNull Map.Entry<Object, Object> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        throw new UnsupportedOperationException();
    }
}
