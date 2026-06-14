package com.iab.omid.library.fyber.walking;

import android.view.View;
import com.iab.omid.library.fyber.internal.e;
import com.iab.omid.library.fyber.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f33015a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0392a> f33016b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f33017c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f33018d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f33019e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f33020f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f33021g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f33022h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f33023i = new WeakHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33024j;

    /* JADX INFO: renamed from: com.iab.omid.library.fyber.walking.a$a, reason: collision with other inner class name */
    public static class C0392a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f33025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f33026b = new ArrayList<>();

        public C0392a(e eVar, String str) {
            this.f33025a = eVar;
            a(str);
        }

        public e a() {
            return this.f33025a;
        }

        public ArrayList<String> b() {
            return this.f33026b;
        }

        public void a(String str) {
            this.f33026b.add(str);
        }
    }

    public View a(String str) {
        return this.f33017c.get(str);
    }

    public C0392a b(View view) {
        C0392a c0392a = this.f33016b.get(view);
        if (c0392a != null) {
            this.f33016b.remove(view);
        }
        return c0392a;
    }

    public String c(View view) {
        if (this.f33015a.size() == 0) {
            return null;
        }
        String str = this.f33015a.get(view);
        if (str != null) {
            this.f33015a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f33018d.contains(view) ? c.PARENT_VIEW : this.f33024j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.fyber.internal.c cVarC = com.iab.omid.library.fyber.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.fyber.adsession.a aVar : cVarC.a()) {
                View viewE = aVar.e();
                if (aVar.h()) {
                    String strC = aVar.c();
                    if (viewE != null) {
                        boolean zE = h.e(viewE);
                        if (zE) {
                            this.f33022h.add(strC);
                        }
                        String strA = a(viewE, zE);
                        if (strA == null) {
                            this.f33019e.add(strC);
                            this.f33015a.put(viewE, strC);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f33020f.add(strC);
                            this.f33017c.put(strC, viewE);
                            this.f33021g.put(strC, strA);
                        }
                    } else {
                        this.f33020f.add(strC);
                        this.f33021g.put(strC, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f33023i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f33023i.containsKey(view)) {
            return this.f33023i.get(view);
        }
        Map<View, Boolean> map = this.f33023i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f33021g.get(str);
    }

    public HashSet<String> c() {
        return this.f33019e;
    }

    public void d() {
        this.f33024j = true;
    }

    public boolean e(View view) {
        if (!this.f33023i.containsKey(view)) {
            return true;
        }
        this.f33023i.put(view, Boolean.TRUE);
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
        this.f33018d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f33020f;
    }

    public boolean c(String str) {
        return this.f33022h.contains(str);
    }

    public void a() {
        this.f33015a.clear();
        this.f33016b.clear();
        this.f33017c.clear();
        this.f33018d.clear();
        this.f33019e.clear();
        this.f33020f.clear();
        this.f33021g.clear();
        this.f33024j = false;
        this.f33022h.clear();
    }

    private void a(com.iab.omid.library.fyber.adsession.a aVar) {
        Iterator<e> it = aVar.f().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.fyber.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0392a c0392a = this.f33016b.get(view);
        if (c0392a != null) {
            c0392a.a(aVar.c());
        } else {
            this.f33016b.put(view, new C0392a(eVar, aVar.c()));
        }
    }
}
