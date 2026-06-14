package com.google.common.collect;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
class EmptyImmutableListMultimap extends ImmutableListMultimap<Object, Object> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final EmptyImmutableListMultimap f26527j = new EmptyImmutableListMultimap();
    private static final long serialVersionUID = 0;

    private EmptyImmutableListMultimap() {
        super(ImmutableMap.of(), 0);
    }

    private Object readResolve() {
        return f26527j;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public ImmutableMap<Object, Collection<Object>> asMap() {
        return super.asMap();
    }
}
