package com.iab.omid.library.odeeoio.walking;

import android.view.View;
import com.iab.omid.library.odeeoio.internal.e;
import com.iab.omid.library.odeeoio.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f33815a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0412a> f33816b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f33817c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f33818d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f33819e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f33820f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f33821g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f33822h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f33823i = new WeakHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33824j;

    /* JADX INFO: renamed from: com.iab.omid.library.odeeoio.walking.a$a, reason: collision with other inner class name */
    public static class C0412a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f33825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f33826b = new ArrayList<>();

        public C0412a(e eVar, String str) {
            this.f33825a = eVar;
            a(str);
        }

        public e a() {
            return this.f33825a;
        }

        public ArrayList<String> b() {
            return this.f33826b;
        }

        public void a(String str) {
            this.f33826b.add(str);
        }
    }

    public View a(String str) {
        return this.f33817c.get(str);
    }

    public C0412a b(View view) {
        C0412a c0412a = this.f33816b.get(view);
        if (c0412a != null) {
            this.f33816b.remove(view);
        }
        return c0412a;
    }

    public String c(View view) {
        if (this.f33815a.size() == 0) {
            return null;
        }
        String str = this.f33815a.get(view);
        if (str != null) {
            this.f33815a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f33818d.contains(view) ? c.PARENT_VIEW : this.f33824j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.odeeoio.internal.c cVarC = com.iab.omid.library.odeeoio.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.odeeoio.adsession.a aVar : cVarC.a()) {
                View viewC = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewC != null) {
                        boolean zE = h.e(viewC);
                        if (zE) {
                            this.f33822h.add(adSessionId);
                        }
                        String strA = a(viewC, zE);
                        if (strA == null) {
                            this.f33819e.add(adSessionId);
                            this.f33815a.put(viewC, adSessionId);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f33820f.add(adSessionId);
                            this.f33817c.put(adSessionId, viewC);
                            this.f33821g.put(adSessionId, strA);
                        }
                    } else {
                        this.f33820f.add(adSessionId);
                        this.f33821g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f33823i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f33823i.containsKey(view)) {
            return this.f33823i.get(view);
        }
        Map<View, Boolean> map = this.f33823i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f33821g.get(str);
    }

    public HashSet<String> c() {
        return this.f33819e;
    }

    public void d() {
        this.f33824j = true;
    }

    public boolean e(View view) {
        if (!this.f33823i.containsKey(view)) {
            return true;
        }
        this.f33823i.put(view, Boolean.TRUE);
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
        this.f33818d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f33820f;
    }

    public boolean c(String str) {
        return this.f33822h.contains(str);
    }

    public void a() {
        this.f33815a.clear();
        this.f33816b.clear();
        this.f33817c.clear();
        this.f33818d.clear();
        this.f33819e.clear();
        this.f33820f.clear();
        this.f33821g.clear();
        this.f33824j = false;
        this.f33822h.clear();
    }

    private void a(com.iab.omid.library.odeeoio.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.odeeoio.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0412a c0412a = this.f33816b.get(view);
        if (c0412a != null) {
            c0412a.a(aVar.getAdSessionId());
        } else {
            this.f33816b.put(view, new C0412a(eVar, aVar.getAdSessionId()));
        }
    }
}
