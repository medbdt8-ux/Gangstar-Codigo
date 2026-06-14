package t;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f82547a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f82548b = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f82549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f82550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f82551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f82552d;

        a() {
            this(null);
        }

        public void add(Object obj) {
            if (this.f82550b == null) {
                this.f82550b = new ArrayList();
            }
            this.f82550b.add(obj);
        }

        @Nullable
        public Object removeLast() {
            int size = size();
            if (size > 0) {
                return this.f82550b.remove(size - 1);
            }
            return null;
        }

        public int size() {
            List list = this.f82550b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(Object obj) {
            this.f82552d = this;
            this.f82551c = this;
            this.f82549a = obj;
        }
    }

    g() {
    }

    private void a(a aVar) {
        c(aVar);
        a aVar2 = this.f82547a;
        aVar.f82552d = aVar2;
        aVar.f82551c = aVar2.f82551c;
        d(aVar);
    }

    private void b(a aVar) {
        c(aVar);
        a aVar2 = this.f82547a;
        aVar.f82552d = aVar2.f82552d;
        aVar.f82551c = aVar2;
        d(aVar);
    }

    private static void c(a aVar) {
        a aVar2 = aVar.f82552d;
        aVar2.f82551c = aVar.f82551c;
        aVar.f82551c.f82552d = aVar2;
    }

    private static void d(a aVar) {
        aVar.f82551c.f82552d = aVar;
        aVar.f82552d.f82551c = aVar;
    }

    @Nullable
    public Object get(l lVar) {
        a aVar = (a) this.f82548b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            this.f82548b.put(lVar, aVar);
        } else {
            lVar.offer();
        }
        a(aVar);
        return aVar.removeLast();
    }

    public void put(l lVar, Object obj) {
        a aVar = (a) this.f82548b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            b(aVar);
            this.f82548b.put(lVar, aVar);
        } else {
            lVar.offer();
        }
        aVar.add(obj);
    }

    @Nullable
    public Object removeLast() {
        for (a aVar = this.f82547a.f82552d; !aVar.equals(this.f82547a); aVar = aVar.f82552d) {
            Object objRemoveLast = aVar.removeLast();
            if (objRemoveLast != null) {
                return objRemoveLast;
            }
            c(aVar);
            this.f82548b.remove(aVar.f82549a);
            ((l) aVar.f82549a).offer();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f82547a.f82551c;
        boolean z10 = false;
        while (!aVar.equals(this.f82547a)) {
            sb2.append('{');
            sb2.append(aVar.f82549a);
            sb2.append(':');
            sb2.append(aVar.size());
            sb2.append("}, ");
            aVar = aVar.f82551c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
