package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface w4 {
    Map<Range<Comparable>, Object> asDescendingMapOfRanges();

    Map<Range<Comparable>, Object> asMapOfRanges();

    void clear();

    boolean equals(Object obj);

    Object get(Comparable comparable);

    Map.Entry<Range<Comparable>, Object> getEntry(Comparable comparable);

    int hashCode();

    void put(Range<Comparable> range, Object obj);

    void putAll(w4 w4Var);

    void putCoalescing(Range<Comparable> range, Object obj);

    void remove(Range<Comparable> range);

    Range<Comparable> span();

    w4 subRangeMap(Range<Comparable> range);

    String toString();
}
