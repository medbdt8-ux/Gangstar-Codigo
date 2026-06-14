package com.iab.omid.library.ironsrc.walking;

import android.view.View;
import com.iab.omid.library.ironsrc.internal.e;
import com.iab.omid.library.ironsrc.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f33279a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0400a> f33280b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f33281c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f33282d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f33283e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f33284f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f33285g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f33286h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f33287i = new WeakHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33288j;

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.a$a, reason: collision with other inner class name */
    public static class C0400a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f33289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f33290b = new ArrayList<>();

        public C0400a(e eVar, String str) {
            this.f33289a = eVar;
            a(str);
        }

        public e a() {
            return this.f33289a;
        }

        public ArrayList<String> b() {
            return this.f33290b;
        }

        public void a(String str) {
            this.f33290b.add(str);
        }
    }

    public View a(String str) {
        return this.f33281c.get(str);
    }

    public C0400a b(View view) {
        C0400a c0400a = this.f33280b.get(view);
        if (c0400a != null) {
            this.f33280b.remove(view);
        }
        return c0400a;
    }

    public String c(View view) {
        if (this.f33279a.size() == 0) {
            return null;
        }
        String str = this.f33279a.get(view);
        if (str != null) {
            this.f33279a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f33282d.contains(view) ? c.PARENT_VIEW : this.f33288j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.ironsrc.internal.c cVarC = com.iab.omid.library.ironsrc.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.ironsrc.adsession.a aVar : cVarC.a()) {
                View viewC = aVar.c();
                if (aVar.f()) {
                    String adSessionId = aVar.getAdSessionId();
                    if (viewC != null) {
                        boolean zE = h.e(viewC);
                        if (zE) {
                            this.f33286h.add(adSessionId);
                        }
                        String strA = a(viewC, zE);
                        if (strA == null) {
                            this.f33283e.add(adSessionId);
                            this.f33279a.put(viewC, adSessionId);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f33284f.add(adSessionId);
                            this.f33281c.put(adSessionId, viewC);
                            this.f33285g.put(adSessionId, strA);
                        }
                    } else {
                        this.f33284f.add(adSessionId);
                        this.f33285g.put(adSessionId, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f33287i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f33287i.containsKey(view)) {
            return this.f33287i.get(view);
        }
        Map<View, Boolean> map = this.f33287i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f33285g.get(str);
    }

    public HashSet<String> c() {
        return this.f33283e;
    }

    public void d() {
        this.f33288j = true;
    }

    public boolean e(View view) {
        if (!this.f33287i.containsKey(view)) {
            return true;
        }
        this.f33287i.put(view, Boolean.TRUE);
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
        this.f33282d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f33284f;
    }

    public boolean c(String str) {
        return this.f33286h.contains(str);
    }

    public void a() {
        this.f33279a.clear();
        this.f33280b.clear();
        this.f33281c.clear();
        this.f33282d.clear();
        this.f33283e.clear();
        this.f33284f.clear();
        this.f33285g.clear();
        this.f33288j = false;
        this.f33286h.clear();
    }

    private void a(com.iab.omid.library.ironsrc.adsession.a aVar) {
        Iterator<e> it = aVar.d().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.ironsrc.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0400a c0400a = this.f33280b.get(view);
        if (c0400a != null) {
            c0400a.a(aVar.getAdSessionId());
        } else {
            this.f33280b.put(view, new C0400a(eVar, aVar.getAdSessionId()));
        }
    }
}
