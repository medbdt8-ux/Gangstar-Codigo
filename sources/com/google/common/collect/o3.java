package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o3 extends d3 implements Set {
    protected o3() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || d().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return d().hashCode();
    }

    /* JADX INFO: renamed from: j */
    protected abstract Set d();

    protected boolean k(Collection collection) {
        return Sets.d(this, (Collection) Preconditions.checkNotNull(collection));
    }
}
