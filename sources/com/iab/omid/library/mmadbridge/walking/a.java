package com.iab.omid.library.mmadbridge.walking;

import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.mmadbridge.internal.e;
import com.iab.omid.library.mmadbridge.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f33680a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0408a> f33681b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f33682c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f33683d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f33684e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f33685f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f33686g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f33687h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f33688i = new WeakHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33689j;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.a$a, reason: collision with other inner class name */
    public static class C0408a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f33690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f33691b = new ArrayList<>();

        public C0408a(e eVar, String str) {
            this.f33690a = eVar;
            a(str);
        }

        public e a() {
            return this.f33690a;
        }

        public ArrayList<String> b() {
            return this.f33691b;
        }

        public void a(String str) {
            this.f33691b.add(str);
        }
    }

    public View a(String str) {
        return this.f33682c.get(str);
    }

    public C0408a b(View view) {
        C0408a c0408a = this.f33681b.get(view);
        if (c0408a != null) {
            this.f33681b.remove(view);
        }
        return c0408a;
    }

    public String c(View view) {
        if (this.f33680a.size() == 0) {
            return null;
        }
        String str = this.f33680a.get(view);
        if (str != null) {
            this.f33680a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f33683d.contains(view) ? c.PARENT_VIEW : this.f33689j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.mmadbridge.internal.c cVarC = com.iab.omid.library.mmadbridge.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.mmadbridge.adsession.a aVar : cVarC.a()) {
                View viewC = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewC != null) {
                        boolean zE = h.e(viewC);
                        if (zE) {
                            this.f33687h.add(adSessionId);
                        }
                        String strA = a(viewC, zE);
                        if (strA == null) {
                            this.f33684e.add(adSessionId);
                            this.f33680a.put(viewC, adSessionId);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f33685f.add(adSessionId);
                            this.f33682c.put(adSessionId, viewC);
                            this.f33686g.put(adSessionId, strA);
                        }
                    } else {
                        this.f33685f.add(adSessionId);
                        this.f33686g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f33688i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f33688i.containsKey(view)) {
            return this.f33688i.get(view);
        }
        Map<View, Boolean> map = this.f33688i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f33686g.get(str);
    }

    public HashSet<String> c() {
        return this.f33684e;
    }

    public void d() {
        this.f33689j = true;
    }

    public boolean e(View view) {
        if (!this.f33688i.containsKey(view)) {
            return true;
        }
        this.f33688i.put(view, Boolean.TRUE);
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
        this.f33683d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f33685f;
    }

    @VisibleForTesting
    public boolean c(String str) {
        return this.f33687h.contains(str);
    }

    public void a() {
        this.f33680a.clear();
        this.f33681b.clear();
        this.f33682c.clear();
        this.f33683d.clear();
        this.f33684e.clear();
        this.f33685f.clear();
        this.f33686g.clear();
        this.f33689j = false;
        this.f33687h.clear();
    }

    private void a(com.iab.omid.library.mmadbridge.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.mmadbridge.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0408a c0408a = this.f33681b.get(view);
        if (c0408a != null) {
            c0408a.a(aVar.getAdSessionId());
        } else {
            this.f33681b.put(view, new C0408a(eVar, aVar.getAdSessionId()));
        }
    }
}
