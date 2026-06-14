package com.iab.omid.library.vungle.walking;

import android.view.View;
import com.iab.omid.library.vungle.internal.e;
import com.iab.omid.library.vungle.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f34084a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0421a> f34085b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f34086c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f34087d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f34088e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f34089f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f34090g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f34091h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f34092i = new WeakHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f34093j;

    /* JADX INFO: renamed from: com.iab.omid.library.vungle.walking.a$a, reason: collision with other inner class name */
    public static class C0421a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f34094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f34095b = new ArrayList<>();

        public C0421a(e eVar, String str) {
            this.f34094a = eVar;
            a(str);
        }

        public e a() {
            return this.f34094a;
        }

        public ArrayList<String> b() {
            return this.f34095b;
        }

        public void a(String str) {
            this.f34095b.add(str);
        }
    }

    public View a(String str) {
        return this.f34086c.get(str);
    }

    public C0421a b(View view) {
        C0421a c0421a = this.f34085b.get(view);
        if (c0421a != null) {
            this.f34085b.remove(view);
        }
        return c0421a;
    }

    public String c(View view) {
        if (this.f34084a.size() == 0) {
            return null;
        }
        String str = this.f34084a.get(view);
        if (str != null) {
            this.f34084a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f34087d.contains(view) ? c.PARENT_VIEW : this.f34093j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.vungle.internal.c cVarC = com.iab.omid.library.vungle.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.vungle.adsession.a aVar : cVarC.a()) {
                View viewE = aVar.e();
                if (aVar.h()) {
                    String strC = aVar.c();
                    if (viewE != null) {
                        boolean zE = h.e(viewE);
                        if (zE) {
                            this.f34091h.add(strC);
                        }
                        String strA = a(viewE, zE);
                        if (strA == null) {
                            this.f34088e.add(strC);
                            this.f34084a.put(viewE, strC);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f34089f.add(strC);
                            this.f34086c.put(strC, viewE);
                            this.f34090g.put(strC, strA);
                        }
                    } else {
                        this.f34089f.add(strC);
                        this.f34090g.put(strC, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f34092i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f34092i.containsKey(view)) {
            return this.f34092i.get(view);
        }
        Map<View, Boolean> map = this.f34092i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f34090g.get(str);
    }

    public HashSet<String> c() {
        return this.f34088e;
    }

    public void d() {
        this.f34093j = true;
    }

    public boolean e(View view) {
        if (!this.f34092i.containsKey(view)) {
            return true;
        }
        this.f34092i.put(view, Boolean.TRUE);
        return false;
    }

    private String a(View view, boolean z10) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (a(view).booleanValue() && !z10) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String strA = h.a(view);
            if (strA != null) {
                return strA;
            }
            hashSet.add(view);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.f34087d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f34089f;
    }

    public boolean c(String str) {
        return this.f34091h.contains(str);
    }

    public void a() {
        this.f34084a.clear();
        this.f34085b.clear();
        this.f34086c.clear();
        this.f34087d.clear();
        this.f34088e.clear();
        this.f34089f.clear();
        this.f34090g.clear();
        this.f34093j = false;
        this.f34091h.clear();
    }

    private void a(com.iab.omid.library.vungle.adsession.a aVar) {
        Iterator<e> it = aVar.f().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.vungle.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0421a c0421a = this.f34085b.get(view);
        if (c0421a != null) {
            c0421a.a(aVar.c());
        } else {
            this.f34085b.put(view, new C0421a(eVar, aVar.c()));
        }
    }
}
