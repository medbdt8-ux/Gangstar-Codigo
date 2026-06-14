package com.iab.omid.library.unity3d.walking;

import android.view.View;
import com.iab.omid.library.unity3d.internal.e;
import com.iab.omid.library.unity3d.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f33944a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0416a> f33945b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f33946c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f33947d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f33948e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f33949f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f33950g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f33951h = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33952i;

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.a$a, reason: collision with other inner class name */
    public static class C0416a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f33953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f33954b = new ArrayList<>();

        public C0416a(e eVar, String str) {
            this.f33953a = eVar;
            a(str);
        }

        public e a() {
            return this.f33953a;
        }

        public ArrayList<String> b() {
            return this.f33954b;
        }

        public void a(String str) {
            this.f33954b.add(str);
        }
    }

    private Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.f33951h.remove(view);
            return Boolean.FALSE;
        }
        if (this.f33951h.containsKey(view)) {
            return this.f33951h.get(view);
        }
        Map<View, Boolean> map = this.f33951h;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public View a(String str) {
        return this.f33946c.get(str);
    }

    public C0416a c(View view) {
        C0416a c0416a = this.f33945b.get(view);
        if (c0416a != null) {
            this.f33945b.remove(view);
        }
        return c0416a;
    }

    public String d(View view) {
        if (this.f33944a.size() == 0) {
            return null;
        }
        String str = this.f33944a.get(view);
        if (str != null) {
            this.f33944a.remove(view);
        }
        return str;
    }

    public c e(View view) {
        return this.f33947d.contains(view) ? c.PARENT_VIEW : this.f33952i ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public boolean f(View view) {
        if (!this.f33951h.containsKey(view)) {
            return true;
        }
        this.f33951h.put(view, Boolean.TRUE);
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
        this.f33947d.addAll(hashSet);
        return null;
    }

    public String b(String str) {
        return this.f33950g.get(str);
    }

    public HashSet<String> c() {
        return this.f33948e;
    }

    public void d() {
        this.f33952i = true;
    }

    public void e() {
        com.iab.omid.library.unity3d.internal.c cVarC = com.iab.omid.library.unity3d.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.unity3d.adsession.a aVar : cVarC.a()) {
                View viewC = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewC != null) {
                        String strA = a(viewC);
                        if (strA == null) {
                            this.f33948e.add(adSessionId);
                            this.f33944a.put(viewC, adSessionId);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f33949f.add(adSessionId);
                            this.f33946c.put(adSessionId, viewC);
                            this.f33950g.put(adSessionId, strA);
                        }
                    } else {
                        this.f33949f.add(adSessionId);
                        this.f33950g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    public void a() {
        this.f33944a.clear();
        this.f33945b.clear();
        this.f33946c.clear();
        this.f33947d.clear();
        this.f33948e.clear();
        this.f33949f.clear();
        this.f33950g.clear();
        this.f33952i = false;
    }

    public HashSet<String> b() {
        return this.f33949f;
    }

    private void a(com.iab.omid.library.unity3d.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.unity3d.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0416a c0416a = this.f33945b.get(view);
        if (c0416a != null) {
            c0416a.a(aVar.getAdSessionId());
        } else {
            this.f33945b.put(view, new C0416a(eVar, aVar.getAdSessionId()));
        }
    }
}
