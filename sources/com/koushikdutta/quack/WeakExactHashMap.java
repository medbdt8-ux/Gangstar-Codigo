package com.koushikdutta.quack;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class WeakExactHashMap<K, V> {
    private HashMap<Entry<K>, V> map = new HashMap<>();
    private int purgeThreshold = 0;

    public static class Entry<K> {
        int hash;
        WeakReference<K> key;

        public Entry(K k10) {
            if (k10 == null) {
                throw new IllegalArgumentException("key can not be null");
            }
            this.key = new WeakReference<>(k10);
            this.hash = k10.hashCode();
        }

        public boolean equals(Object obj) {
            Entry entry = (Entry) obj;
            K k10 = this.key.get();
            return k10 != null && entry.key.get() == k10;
        }

        public int hashCode() {
            return this.hash;
        }
    }

    private void maybePurge() {
        if (this.map.size() < this.purgeThreshold) {
            return;
        }
        purge();
    }

    public void clear() {
        this.map.clear();
    }

    public V get(K k10) {
        maybePurge();
        return this.map.get(new Entry(k10));
    }

    public int purge() {
        int size = this.map.size();
        Iterator<Entry<K>> it = this.map.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().key.get() == null) {
                it.remove();
            }
        }
        int size2 = this.map.size();
        setPurgeThreshold(size2 * 2);
        return size - size2;
    }

    public V put(K k10, V v10) {
        maybePurge();
        return this.map.put(new Entry<>(k10), v10);
    }

    public void setPurgeThreshold(int i10) {
        this.purgeThreshold = i10;
    }

    public int size() {
        return this.map.size();
    }
}
