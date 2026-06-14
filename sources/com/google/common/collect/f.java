package com.google.common.collect;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class f implements x4 {
    f() {
    }

    @Override // com.google.common.collect.x4
    public void add(Range<Comparable> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.x4
    public void addAll(x4 x4Var) {
        addAll(x4Var.asRanges());
    }

    @Override // com.google.common.collect.x4
    public abstract /* synthetic */ Set asDescendingSetOfRanges();

    @Override // com.google.common.collect.x4
    public abstract /* synthetic */ Set asRanges();

    @Override // com.google.common.collect.x4
    public void clear() {
        remove(Range.all());
    }

    @Override // com.google.common.collect.x4
    public abstract /* synthetic */ x4 complement();

    @Override // com.google.common.collect.x4
    public boolean contains(Comparable comparable) {
        return rangeContaining(comparable) != null;
    }

    @Override // com.google.common.collect.x4
    public abstract boolean encloses(Range<Comparable> range);

    @Override // com.google.common.collect.x4
    public boolean enclosesAll(x4 x4Var) {
        return enclosesAll(x4Var.asRanges());
    }

    @Override // com.google.common.collect.x4
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x4) {
            return asRanges().equals(((x4) obj).asRanges());
        }
        return false;
    }

    @Override // com.google.common.collect.x4
    public final int hashCode() {
        return asRanges().hashCode();
    }

    @Override // com.google.common.collect.x4
    public boolean intersects(Range<Comparable> range) {
        return !subRangeSet(range).isEmpty();
    }

    @Override // com.google.common.collect.x4
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    @Override // com.google.common.collect.x4
    public abstract Range<Comparable> rangeContaining(Comparable comparable);

    @Override // com.google.common.collect.x4
    public void remove(Range<Comparable> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.x4
    public void removeAll(x4 x4Var) {
        removeAll(x4Var.asRanges());
    }

    @Override // com.google.common.collect.x4
    public abstract /* synthetic */ Range span();

    @Override // com.google.common.collect.x4
    public abstract /* synthetic */ x4 subRangeSet(Range range);

    @Override // com.google.common.collect.x4
    public final String toString() {
        return asRanges().toString();
    }

    @Override // com.google.common.collect.x4
    public void addAll(Iterable<Range<Comparable>> iterable) {
        Iterator<Range<Comparable>> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    @Override // com.google.common.collect.x4
    public boolean enclosesAll(Iterable<Range<Comparable>> iterable) {
        Iterator<Range<Comparable>> it = iterable.iterator();
        while (it.hasNext()) {
            if (!encloses(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.collect.x4
    public void removeAll(Iterable<Range<Comparable>> iterable) {
        Iterator<Range<Comparable>> it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }
}
