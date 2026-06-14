package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f25313a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f25314b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f25315c = Collections.emptySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f25316e = Collections.emptyList();

    public void add(Object obj) {
        synchronized (this.f25313a) {
            try {
                ArrayList arrayList = new ArrayList(this.f25316e);
                arrayList.add(obj);
                this.f25316e = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f25314b.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f25315c);
                    hashSet.add(obj);
                    this.f25315c = Collections.unmodifiableSet(hashSet);
                }
                this.f25314b.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int count(Object obj) {
        int iIntValue;
        synchronized (this.f25313a) {
            try {
                iIntValue = this.f25314b.containsKey(obj) ? ((Integer) this.f25314b.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public Set<Object> elementSet() {
        Set<Object> set;
        synchronized (this.f25313a) {
            set = this.f25315c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        Iterator<Object> it;
        synchronized (this.f25313a) {
            it = this.f25316e.iterator();
        }
        return it;
    }

    public void remove(Object obj) {
        synchronized (this.f25313a) {
            try {
                Integer num = (Integer) this.f25314b.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f25316e);
                arrayList.remove(obj);
                this.f25316e = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f25314b.remove(obj);
                    HashSet hashSet = new HashSet(this.f25315c);
                    hashSet.remove(obj);
                    this.f25315c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f25314b.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
