package com.iab.omid.library.bytedance2.walking;

import android.view.View;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f32880a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0388a> f32881b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f32882c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f32883d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f32884e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f32885f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f32886g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f32887h = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32888i;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.a$a, reason: collision with other inner class name */
    public static class C0388a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f32889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f32890b = new ArrayList<>();

        public C0388a(e eVar, String str) {
            this.f32889a = eVar;
            a(str);
        }

        public e a() {
            return this.f32889a;
        }

        public ArrayList<String> b() {
            return this.f32890b;
        }

        public void a(String str) {
            this.f32890b.add(str);
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f32887h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f32887h.containsKey(view)) {
            return this.f32887h.get(view);
        }
        Map<View, Boolean> map = this.f32887h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f32882c.get(str);
    }

    public C0388a c(View view) {
        C0388a c0388a = this.f32881b.get(view);
        if (c0388a != null) {
            this.f32881b.remove(view);
        }
        return c0388a;
    }

    public String d(View view) {
        if (this.f32880a.size() == 0) {
            return null;
        }
        String str = this.f32880a.get(view);
        if (str != null) {
            this.f32880a.remove(view);
        }
        return str;
    }

    public c e(View view) {
        return this.f32883d.contains(view) ? c.PARENT_VIEW : this.f32888i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public boolean f(View view) {
        if (!this.f32887h.containsKey(view)) {
            return true;
        }
        this.f32887h.put(view, Boolean.TRUE);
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
        this.f32883d.addAll(hashSet);
        return null;
    }

    public String b(String str) {
        return this.f32886g.get(str);
    }

    public HashSet<String> c() {
        return this.f32884e;
    }

    public void d() {
        this.f32888i = true;
    }

    public void e() {
        com.iab.omid.library.bytedance2.internal.c cVarC = com.iab.omid.library.bytedance2.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.bytedance2.adsession.a aVar : cVarC.a()) {
                View viewC = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewC != null) {
                        String strA = a(viewC);
                        if (strA == null) {
                            this.f32884e.add(adSessionId);
                            this.f32880a.put(viewC, adSessionId);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f32885f.add(adSessionId);
                            this.f32882c.put(adSessionId, viewC);
                            this.f32886g.put(adSessionId, strA);
                        }
                    } else {
                        this.f32885f.add(adSessionId);
                        this.f32886g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public void a() {
        this.f32880a.clear();
        this.f32881b.clear();
        this.f32882c.clear();
        this.f32883d.clear();
        this.f32884e.clear();
        this.f32885f.clear();
        this.f32886g.clear();
        this.f32888i = false;
    }

    public HashSet<String> b() {
        return this.f32885f;
    }

    private void a(com.iab.omid.library.bytedance2.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.bytedance2.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0388a c0388a = this.f32881b.get(view);
        if (c0388a != null) {
            c0388a.a(aVar.getAdSessionId());
        } else {
            this.f32881b.put(view, new C0388a(eVar, aVar.getAdSessionId()));
        }
    }
}
