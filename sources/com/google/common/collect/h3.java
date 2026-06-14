package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h3 extends m3 implements Map {
    protected h3() {
    }

    public void clear() {
        d().clear();
    }

    public boolean containsKey(Object obj) {
        return d().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return d().containsValue(obj);
    }

    @Override // com.google.common.collect.m3
    /* JADX INFO: renamed from: delegate */
    protected abstract Map d();

    public Set<Map.Entry<Object, Object>> entrySet() {
        return d().entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || d().equals(obj);
    }

    public Object get(Object obj) {
        return d().get(obj);
    }

    public int hashCode() {
        return d().hashCode();
    }

    public boolean isEmpty() {
        return d().isEmpty();
    }

    public Set<Object> keySet() {
        return d().keySet();
    }

    public Object put(Object obj, Object obj2) {
        return d().put(obj, obj2);
    }

    public void putAll(Map<Object, Object> map) {
        d().putAll(map);
    }

    public Object remove(Object obj) {
        return d().remove(obj);
    }

    public int size() {
        return d().size();
    }

    protected void standardClear() {
        Iterators.b(entrySet().iterator());
    }

    protected boolean standardContainsKey(Object obj) {
        return Maps.m(this, obj);
    }

    protected boolean standardContainsValue(Object obj) {
        return Maps.n(this, obj);
    }

    protected boolean standardEquals(Object obj) {
        return Maps.p(this, obj);
    }

    protected int standardHashCode() {
        return Sets.b(entrySet());
    }

    protected boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    protected void standardPutAll(Map<Object, Object> map) {
        Maps.A(this, map);
    }

    protected Object standardRemove(Object obj) {
        Iterator<Map.Entry<Object, Object>> it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, Object> next = it.next();
            if (Objects.equal(next.getKey(), obj)) {
                Object value = next.getValue();
                it.remove();
                return value;
            }
        }
        return null;
    }

    protected String standardToString() {
        return Maps.I(this);
    }

    public Collection<Object> values() {
        return d().values();
    }
}
