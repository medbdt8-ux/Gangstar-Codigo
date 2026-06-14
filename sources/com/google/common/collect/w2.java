package com.google.common.collect;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class w2 extends x2 implements e4 {
    w2(e4 e4Var, com.google.common.base.i iVar) {
        super(e4Var, iVar);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public List<Object> get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public List<Object> removeAll(Object obj) {
        return (List) super.removeAll(obj);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public List<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        return (List) super.replaceValues(obj, iterable);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.z2
    public e4 unfiltered() {
        return (e4) super.unfiltered();
    }
}
