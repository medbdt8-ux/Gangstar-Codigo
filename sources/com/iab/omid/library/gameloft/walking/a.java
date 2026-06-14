package com.iab.omid.library.gameloft.walking;

import android.view.View;
import com.iab.omid.library.gameloft.internal.e;
import com.iab.omid.library.gameloft.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f33145a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0396a> f33146b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f33147c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f33148d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f33149e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f33150f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f33151g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f33152h = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33153i;

    /* JADX INFO: renamed from: com.iab.omid.library.gameloft.walking.a$a, reason: collision with other inner class name */
    public static class C0396a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f33154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f33155b = new ArrayList<>();

        public C0396a(e eVar, String str) {
            this.f33154a = eVar;
            a(str);
        }

        public e a() {
            return this.f33154a;
        }

        public ArrayList<String> b() {
            return this.f33155b;
        }

        public void a(String str) {
            this.f33155b.add(str);
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f33152h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f33152h.containsKey(view)) {
            return this.f33152h.get(view);
        }
        Map<View, Boolean> map = this.f33152h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f33147c.get(str);
    }

    public C0396a c(View view) {
        C0396a c0396a = this.f33146b.get(view);
        if (c0396a != null) {
            this.f33146b.remove(view);
        }
        return c0396a;
    }

    public String d(View view) {
        if (this.f33145a.size() == 0) {
            return null;
        }
        String str = this.f33145a.get(view);
        if (str != null) {
            this.f33145a.remove(view);
        }
        return str;
    }

    public c e(View view) {
        return this.f33148d.contains(view) ? c.PARENT_VIEW : this.f33153i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public boolean f(View view) {
        if (!this.f33152h.containsKey(view)) {
            return true;
        }
        this.f33152h.put(view, Boolean.TRUE);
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
        this.f33148d.addAll(hashSet);
        return null;
    }

    public String b(String str) {
        return this.f33151g.get(str);
    }

    public HashSet<String> c() {
        return this.f33149e;
    }

    public void d() {
        this.f33153i = true;
    }

    public void e() {
        com.iab.omid.library.gameloft.internal.c cVarC = com.iab.omid.library.gameloft.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.gameloft.adsession.a aVar : cVarC.a()) {
                View viewC = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewC != null) {
                        String strA = a(viewC);
                        if (strA == null) {
                            this.f33149e.add(adSessionId);
                            this.f33145a.put(viewC, adSessionId);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f33150f.add(adSessionId);
                            this.f33147c.put(adSessionId, viewC);
                            this.f33151g.put(adSessionId, strA);
                        }
                    } else {
                        this.f33150f.add(adSessionId);
                        this.f33151g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public void a() {
        this.f33145a.clear();
        this.f33146b.clear();
        this.f33147c.clear();
        this.f33148d.clear();
        this.f33149e.clear();
        this.f33150f.clear();
        this.f33151g.clear();
        this.f33153i = false;
    }

    public HashSet<String> b() {
        return this.f33150f;
    }

    private void a(com.iab.omid.library.gameloft.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.gameloft.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0396a c0396a = this.f33146b.get(view);
        if (c0396a != null) {
            c0396a.a(aVar.getAdSessionId());
        } else {
            this.f33146b.put(view, new C0396a(eVar, aVar.getAdSessionId()));
        }
    }
}
