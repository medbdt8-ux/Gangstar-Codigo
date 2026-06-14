package com.google.common.collect;

import com.google.common.collect.q4;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k3 extends d3 implements q4 {
    protected k3() {
    }

    public int add(Object obj, int i10) {
        return j().add(obj, i10);
    }

    @Override // com.google.common.collect.q4
    public int count(Object obj) {
        return j().count(obj);
    }

    public Set<Object> elementSet() {
        return j().elementSet();
    }

    public Set<q4.a> entrySet() {
        return j().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.q4
    public boolean equals(Object obj) {
        return obj == this || j().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.q4
    public int hashCode() {
        return j().hashCode();
    }

    protected abstract q4 j();

    public int remove(Object obj, int i10) {
        return j().remove(obj, i10);
    }

    public int setCount(Object obj, int i10) {
        return j().setCount(obj, i10);
    }

    public boolean setCount(Object obj, int i10, int i11) {
        return j().setCount(obj, i10, i11);
    }
}
