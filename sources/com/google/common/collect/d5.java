package com.google.common.collect;

import com.google.common.collect.f4;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes6.dex */
public interface d5 extends f4 {
    @Override // com.google.common.collect.f4
    /* synthetic */ boolean areEqual();

    @Override // com.google.common.collect.f4
    SortedMap<Object, f4.a> entriesDiffering();

    @Override // com.google.common.collect.f4
    SortedMap<Object, Object> entriesInCommon();

    @Override // com.google.common.collect.f4
    SortedMap<Object, Object> entriesOnlyOnLeft();

    @Override // com.google.common.collect.f4
    SortedMap<Object, Object> entriesOnlyOnRight();
}
