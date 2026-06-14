package io.bidmachine.media3.common.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f58076a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f58077b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f58078c = Collections.emptySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f58079e = Collections.emptyList();

    public void add(Object obj) {
        synchronized (this.f58076a) {
            try {
                ArrayList arrayList = new ArrayList(this.f58079e);
                arrayList.add(obj);
                this.f58079e = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f58077b.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f58078c);
                    hashSet.add(obj);
                    this.f58078c = Collections.unmodifiableSet(hashSet);
                }
                this.f58077b.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int count(Object obj) {
        int iIntValue;
        synchronized (this.f58076a) {
            try {
                iIntValue = this.f58077b.containsKey(obj) ? ((Integer) this.f58077b.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public Set<Object> elementSet() {
        Set<Object> set;
        synchronized (this.f58076a) {
            set = this.f58078c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        Iterator<Object> it;
        synchronized (this.f58076a) {
            it = this.f58079e.iterator();
        }
        return it;
    }

    public void remove(Object obj) {
        synchronized (this.f58076a) {
            try {
                Integer num = (Integer) this.f58077b.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f58079e);
                arrayList.remove(obj);
                this.f58079e = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f58077b.remove(obj);
                    HashSet hashSet = new HashSet(this.f58078c);
                    hashSet.remove(obj);
                    this.f58078c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f58077b.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
