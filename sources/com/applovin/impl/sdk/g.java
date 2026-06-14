package com.applovin.impl.sdk;

import com.applovin.impl.y2;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f9150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f9151b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9152c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f9153d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f9154e = new Object();

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f9156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f9157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f9158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f9159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f9160f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f9161g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f9162h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ArrayDeque f9163i;

        public String b() {
            return this.f9158d;
        }

        public String c() {
            return this.f9157c;
        }

        public String d() {
            return this.f9159e;
        }

        public String e() {
            return this.f9160f;
        }

        public String f() {
            return this.f9161g;
        }

        public String g() {
            return this.f9156b;
        }

        public String h() {
            return this.f9160f;
        }

        public c i() {
            return (c) this.f9163i.getLast();
        }

        public String toString() {
            return "AdInfo{state='" + i() + "', adUnitId='" + this.f9155a + "', format='" + this.f9156b + "', adapterName='" + this.f9157c + "', adapterClass='" + this.f9158d + "', adapterVersion='" + this.f9159e + "', bCode='" + this.f9160f + "', creativeId='" + this.f9161g + "', updated=" + this.f9162h + '}';
        }

        private b(y2 y2Var, c cVar) {
            this.f9163i = new ArrayDeque();
            this.f9155a = y2Var.getAdUnitId();
            this.f9156b = y2Var.getFormat().getLabel();
            this.f9157c = y2Var.c();
            this.f9158d = y2Var.b();
            this.f9159e = y2Var.z();
            this.f9160f = y2Var.B();
            this.f9161g = y2Var.getCreativeId();
            a(cVar);
        }

        public String a() {
            return this.f9155a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(c cVar) {
            this.f9162h = System.currentTimeMillis();
            this.f9163i.add(cVar);
        }
    }

    public enum c {
        LOADING("loading"),
        LOAD("load"),
        SHOW("show"),
        HIDE("hide"),
        CLICK("click"),
        DESTROY("destroy"),
        SHOW_ERROR("show_error");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9172a;

        c(String str) {
            this.f9172a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f9172a;
        }
    }

    public interface d {
        void a(b bVar);
    }

    g(k kVar) {
        this.f9150a = kVar;
        a();
    }

    public void a(y2 y2Var, c cVar) {
        synchronized (this.f9154e) {
            try {
                String strB = y2Var.B();
                b bVar = (b) this.f9153d.get(strB);
                if (bVar == null) {
                    if (cVar == c.DESTROY) {
                        return;
                    }
                    bVar = new b(y2Var, cVar);
                    this.f9153d.put(strB, bVar);
                } else if (bVar.i() == cVar) {
                    return;
                } else {
                    bVar.a(cVar);
                }
                if (cVar == c.DESTROY) {
                    this.f9153d.remove(strB);
                }
                a(bVar, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        synchronized (this.f9152c) {
            try {
                for (c cVar : c.values()) {
                    this.f9151b.put(cVar, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(d dVar, Set set) {
        synchronized (this.f9152c) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    a((c) it.next()).add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(d dVar) {
        synchronized (this.f9152c) {
            try {
                Iterator it = this.f9151b.keySet().iterator();
                while (it.hasNext()) {
                    a((c) it.next()).remove(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Set a(c cVar) {
        synchronized (this.f9152c) {
            try {
                Set set = (Set) this.f9151b.get(cVar);
                if (com.applovin.impl.l1.a(set)) {
                    return set;
                }
                return new HashSet();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(b bVar, c cVar) {
        synchronized (this.f9152c) {
            try {
                Iterator it = a(cVar).iterator();
                while (it.hasNext()) {
                    ((d) it.next()).a(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
