package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.o3;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
final class InvalidatableSet<E> extends o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.k f27476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f27477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.common.base.k f27478c;

    private InvalidatableSet(Set set, com.google.common.base.k kVar, com.google.common.base.k kVar2) {
        this.f27477b = set;
        this.f27476a = kVar;
        this.f27478c = kVar2;
    }

    private void l() {
        if (!((Boolean) this.f27476a.get()).booleanValue()) {
            throw new IllegalStateException((String) this.f27478c.get());
        }
    }

    public static final <E> InvalidatableSet<E> of(Set<E> set, com.google.common.base.k kVar, com.google.common.base.k kVar2) {
        return new InvalidatableSet<>((Set) Preconditions.checkNotNull(set), (com.google.common.base.k) Preconditions.checkNotNull(kVar), (com.google.common.base.k) Preconditions.checkNotNull(kVar2));
    }

    @Override // com.google.common.collect.o3, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f27477b.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m3
    /* JADX INFO: renamed from: j */
    public Set d() {
        l();
        return this.f27477b;
    }
}
