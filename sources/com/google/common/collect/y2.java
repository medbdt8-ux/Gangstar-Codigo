package com.google.common.collect;

import com.google.common.collect.x2;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
final class y2 extends x2 implements b3 {

    class a extends x2.c implements Set {
        a() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.b(this);
        }
    }

    y2(b5 b5Var, com.google.common.base.i iVar) {
        super(b5Var, iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.x2, com.google.common.collect.c
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Set g() {
        return new a();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public Set<Map.Entry<Object, Object>> entries() {
        return (Set) super.entries();
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Set<Object> get(Object obj) {
        return (Set) super.get(obj);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Set<Object> removeAll(Object obj) {
        return (Set) super.removeAll(obj);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Set<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        return (Set) super.replaceValues(obj, iterable);
    }

    @Override // com.google.common.collect.x2, com.google.common.collect.z2
    public b5 unfiltered() {
        return (b5) this.f27422g;
    }
}
