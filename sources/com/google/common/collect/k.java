package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface k extends Map {
    Object forcePut(Object obj, Object obj2);

    k inverse();

    Object put(Object obj, Object obj2);

    void putAll(Map<Object, Object> map);

    @Override // com.google.common.collect.k
    Set<Object> values();
}
