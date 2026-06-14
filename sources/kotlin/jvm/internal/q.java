package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f77943a;

    public q(int i10) {
        this.f77943a = new ArrayList(i10);
    }

    public void add(Object obj) {
        this.f77943a.add(obj);
    }

    public void addSpread(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList arrayList = this.f77943a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f77943a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f77943a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f77943a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f77943a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int size() {
        return this.f77943a.size();
    }

    public Object[] toArray(Object[] objArr) {
        return this.f77943a.toArray(objArr);
    }
}
