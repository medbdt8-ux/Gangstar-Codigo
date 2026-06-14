package io.odeeo.internal.s0;

import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class i<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f74896a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public final Map<E, Integer> f74897b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public Set<E> f74898c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lock")
    public List<E> f74899d = Collections.emptyList();

    public void add(E e10) {
        synchronized (this.f74896a) {
            try {
                ArrayList arrayList = new ArrayList(this.f74899d);
                arrayList.add(e10);
                this.f74899d = Collections.unmodifiableList(arrayList);
                Integer num = this.f74897b.get(e10);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f74898c);
                    hashSet.add(e10);
                    this.f74898c = Collections.unmodifiableSet(hashSet);
                }
                this.f74897b.put(e10, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int count(E e10) {
        int iIntValue;
        synchronized (this.f74896a) {
            try {
                iIntValue = this.f74897b.containsKey(e10) ? this.f74897b.get(e10).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public Set<E> elementSet() {
        Set<E> set;
        synchronized (this.f74896a) {
            set = this.f74898c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f74896a) {
            it = this.f74899d.iterator();
        }
        return it;
    }

    public void remove(E e10) {
        synchronized (this.f74896a) {
            try {
                Integer num = this.f74897b.get(e10);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f74899d);
                arrayList.remove(e10);
                this.f74899d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f74897b.remove(e10);
                    HashSet hashSet = new HashSet(this.f74898c);
                    hashSet.remove(e10);
                    this.f74898c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f74897b.put(e10, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
