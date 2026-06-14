package v;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f82777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f82778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f82779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82780d;

    public c(Map<d, Integer> map) {
        this.f82777a = map;
        this.f82778b = new ArrayList(map.keySet());
        Iterator<Integer> it = map.values().iterator();
        while (it.hasNext()) {
            this.f82779c += it.next().intValue();
        }
    }

    public int getSize() {
        return this.f82779c;
    }

    public boolean isEmpty() {
        return this.f82779c == 0;
    }

    public d remove() {
        d dVar = (d) this.f82778b.get(this.f82780d);
        Integer num = (Integer) this.f82777a.get(dVar);
        if (num.intValue() == 1) {
            this.f82777a.remove(dVar);
            this.f82778b.remove(this.f82780d);
        } else {
            this.f82777a.put(dVar, Integer.valueOf(num.intValue() - 1));
        }
        this.f82779c--;
        this.f82780d = this.f82778b.isEmpty() ? 0 : (this.f82780d + 1) % this.f82778b.size();
        return dVar;
    }
}
