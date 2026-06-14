package com.iab.omid.library.appodeal.walking;

import android.view.View;
import com.iab.omid.library.appodeal.internal.e;
import com.iab.omid.library.appodeal.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f32615a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0380a> f32616b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f32617c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f32618d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f32619e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f32620f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f32621g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f32622h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f32623i = new WeakHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32624j;

    /* JADX INFO: renamed from: com.iab.omid.library.appodeal.walking.a$a, reason: collision with other inner class name */
    public static class C0380a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f32625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f32626b = new ArrayList<>();

        public C0380a(e eVar, String str) {
            this.f32625a = eVar;
            a(str);
        }

        public e a() {
            return this.f32625a;
        }

        public ArrayList<String> b() {
            return this.f32626b;
        }

        public void a(String str) {
            this.f32626b.add(str);
        }
    }

    public View a(String str) {
        return this.f32617c.get(str);
    }

    public C0380a b(View view) {
        C0380a c0380a = this.f32616b.get(view);
        if (c0380a != null) {
            this.f32616b.remove(view);
        }
        return c0380a;
    }

    public String c(View view) {
        if (this.f32615a.size() == 0) {
            return null;
        }
        String str = this.f32615a.get(view);
        if (str != null) {
            this.f32615a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f32618d.contains(view) ? c.PARENT_VIEW : this.f32624j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.appodeal.internal.c cVarC = com.iab.omid.library.appodeal.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.appodeal.adsession.a aVar : cVarC.a()) {
                View viewE = aVar.e();
                if (aVar.h()) {
                    String strC = aVar.c();
                    if (viewE != null) {
                        boolean zE = h.e(viewE);
                        if (zE) {
                            this.f32622h.add(strC);
                        }
                        String strA = a(viewE, zE);
                        if (strA == null) {
                            this.f32619e.add(strC);
                            this.f32615a.put(viewE, strC);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f32620f.add(strC);
                            this.f32617c.put(strC, viewE);
                            this.f32621g.put(strC, strA);
                        }
                    } else {
                        this.f32620f.add(strC);
                        this.f32621g.put(strC, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f32623i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f32623i.containsKey(view)) {
            return this.f32623i.get(view);
        }
        Map<View, Boolean> map = this.f32623i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f32621g.get(str);
    }

    public HashSet<String> c() {
        return this.f32619e;
    }

    public void d() {
        this.f32624j = true;
    }

    public boolean e(View view) {
        if (!this.f32623i.containsKey(view)) {
            return true;
        }
        this.f32623i.put(view, Boolean.TRUE);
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
        this.f32618d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f32620f;
    }

    public boolean c(String str) {
        return this.f32622h.contains(str);
    }

    public void a() {
        this.f32615a.clear();
        this.f32616b.clear();
        this.f32617c.clear();
        this.f32618d.clear();
        this.f32619e.clear();
        this.f32620f.clear();
        this.f32621g.clear();
        this.f32624j = false;
        this.f32622h.clear();
    }

    private void a(com.iab.omid.library.appodeal.adsession.a aVar) {
        Iterator<e> it = aVar.f().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.appodeal.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0380a c0380a = this.f32616b.get(view);
        if (c0380a != null) {
            c0380a.a(aVar.c());
        } else {
            this.f32616b.put(view, new C0380a(eVar, aVar.c()));
        }
    }
}
