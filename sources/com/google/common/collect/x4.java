package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface x4 {
    void add(Range<Comparable> range);

    void addAll(x4 x4Var);

    void addAll(Iterable<Range<Comparable>> iterable);

    Set<Range<Comparable>> asDescendingSetOfRanges();

    Set<Range<Comparable>> asRanges();

    void clear();

    x4 complement();

    boolean contains(Comparable comparable);

    boolean encloses(Range<Comparable> range);

    boolean enclosesAll(x4 x4Var);

    boolean enclosesAll(Iterable<Range<Comparable>> iterable);

    boolean equals(Object obj);

    int hashCode();

    boolean intersects(Range<Comparable> range);

    boolean isEmpty();

    Range<Comparable> rangeContaining(Comparable comparable);

    void remove(Range<Comparable> range);

    void removeAll(x4 x4Var);

    void removeAll(Iterable<Range<Comparable>> iterable);

    Range<Comparable> span();

    x4 subRangeSet(Range<Comparable> range);

    String toString();
}
