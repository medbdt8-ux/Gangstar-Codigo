package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i3 extends m3 implements Map.Entry {
    protected i3() {
    }

    protected abstract Map.Entry d();

    public boolean equals(Object obj) {
        return d().equals(obj);
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return d().getKey();
    }

    public Object getValue() {
        return d().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return d().hashCode();
    }

    public Object setValue(Object obj) {
        return d().setValue(obj);
    }

    protected boolean standardEquals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equal(getKey(), entry.getKey()) && Objects.equal(getValue(), entry.getValue());
    }
}
