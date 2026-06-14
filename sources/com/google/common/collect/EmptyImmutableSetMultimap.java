package com.google.common.collect;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
class EmptyImmutableSetMultimap extends ImmutableSetMultimap<Object, Object> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final EmptyImmutableSetMultimap f26528l = new EmptyImmutableSetMultimap();
    private static final long serialVersionUID = 0;

    private EmptyImmutableSetMultimap() {
        super(ImmutableMap.of(), 0, null);
    }

    private Object readResolve() {
        return f26528l;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public ImmutableMap<Object, Collection<Object>> asMap() {
        return super.asMap();
    }
}
