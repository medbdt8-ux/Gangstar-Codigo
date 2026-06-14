package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface f4 {

    public interface a {
        boolean equals(Object obj);

        int hashCode();

        Object leftValue();

        Object rightValue();
    }

    boolean areEqual();

    Map<Object, a> entriesDiffering();

    Map<Object, Object> entriesInCommon();

    Map<Object, Object> entriesOnlyOnLeft();

    Map<Object, Object> entriesOnlyOnRight();

    boolean equals(Object obj);

    int hashCode();
}
