package com.iab.omid.library.kidoznet.walking;

import android.view.View;
import com.iab.omid.library.kidoznet.internal.e;
import com.iab.omid.library.kidoznet.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f33546a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0404a> f33547b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f33548c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f33549d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f33550e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f33551f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f33552g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f33553h = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33554i;

    /* JADX INFO: renamed from: com.iab.omid.library.kidoznet.walking.a$a, reason: collision with other inner class name */
    public static class C0404a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f33555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f33556b = new ArrayList<>();

        public C0404a(e eVar, String str) {
            this.f33555a = eVar;
            a(str);
        }

        public e a() {
            return this.f33555a;
        }

        public ArrayList<String> b() {
            return this.f33556b;
        }

        public void a(String str) {
            this.f33556b.add(str);
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f33553h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f33553h.containsKey(view)) {
            return this.f33553h.get(view);
        }
        Map<View, Boolean> map = this.f33553h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f33548c.get(str);
    }

    public C0404a c(View view) {
        C0404a c0404a = this.f33547b.get(view);
        if (c0404a != null) {
            this.f33547b.remove(view);
        }
        return c0404a;
    }

    public String d(View view) {
        if (this.f33546a.size() == 0) {
            return null;
        }
        String str = this.f33546a.get(view);
        if (str != null) {
            this.f33546a.remove(view);
        }
        return str;
    }

    public c e(View view) {
        return this.f33549d.contains(view) ? c.PARENT_VIEW : this.f33554i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public boolean f(View view) {
        if (!this.f33553h.containsKey(view)) {
            return true;
        }
        this.f33553h.put(view, Boolean.TRUE);
        return false;
    }

    private String a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (b(view).booleanValue()) {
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
        this.f33549d.addAll(hashSet);
        return null;
    }

    public String b(String str) {
        return this.f33552g.get(str);
    }

    public HashSet<String> c() {
        return this.f33550e;
    }

    public void d() {
        this.f33554i = true;
    }

    public void e() {
        com.iab.omid.library.kidoznet.internal.c cVarC = com.iab.omid.library.kidoznet.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.kidoznet.adsession.a aVar : cVarC.a()) {
                View viewC = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewC != null) {
                        String strA = a(viewC);
                        if (strA == null) {
                            this.f33550e.add(adSessionId);
                            this.f33546a.put(viewC, adSessionId);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f33551f.add(adSessionId);
                            this.f33548c.put(adSessionId, viewC);
                            this.f33552g.put(adSessionId, strA);
                        }
                    } else {
                        this.f33551f.add(adSessionId);
                        this.f33552g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public void a() {
        this.f33546a.clear();
        this.f33547b.clear();
        this.f33548c.clear();
        this.f33549d.clear();
        this.f33550e.clear();
        this.f33551f.clear();
        this.f33552g.clear();
        this.f33554i = false;
    }

    public HashSet<String> b() {
        return this.f33551f;
    }

    private void a(com.iab.omid.library.kidoznet.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.kidoznet.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0404a c0404a = this.f33547b.get(view);
        if (c0404a != null) {
            c0404a.a(aVar.getAdSessionId());
        } else {
            this.f33547b.put(view, new C0404a(eVar, aVar.getAdSessionId()));
        }
    }
}
