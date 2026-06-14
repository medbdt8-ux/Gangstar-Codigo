package com.iab.omid.library.applovin.walking;

import android.view.View;
import com.iab.omid.library.applovin.internal.e;
import com.iab.omid.library.applovin.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f32479a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0376a> f32480b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f32481c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f32482d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f32483e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f32484f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f32485g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f32486h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f32487i = new WeakHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32488j;

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.a$a, reason: collision with other inner class name */
    public static class C0376a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f32489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f32490b = new ArrayList<>();

        public C0376a(e eVar, String str) {
            this.f32489a = eVar;
            a(str);
        }

        public e a() {
            return this.f32489a;
        }

        public ArrayList<String> b() {
            return this.f32490b;
        }

        public void a(String str) {
            this.f32490b.add(str);
        }
    }

    public View a(String str) {
        return this.f32481c.get(str);
    }

    public C0376a b(View view) {
        C0376a c0376a = this.f32480b.get(view);
        if (c0376a != null) {
            this.f32480b.remove(view);
        }
        return c0376a;
    }

    public String c(View view) {
        if (this.f32479a.size() == 0) {
            return null;
        }
        String str = this.f32479a.get(view);
        if (str != null) {
            this.f32479a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f32482d.contains(view) ? c.PARENT_VIEW : this.f32488j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.applovin.internal.c cVarC = com.iab.omid.library.applovin.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.applovin.adsession.a aVar : cVarC.a()) {
                View viewE = aVar.e();
                if (aVar.h()) {
                    String strC = aVar.c();
                    if (viewE != null) {
                        boolean zE = h.e(viewE);
                        if (zE) {
                            this.f32486h.add(strC);
                        }
                        String strA = a(viewE, zE);
                        if (strA == null) {
                            this.f32483e.add(strC);
                            this.f32479a.put(viewE, strC);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f32484f.add(strC);
                            this.f32481c.put(strC, viewE);
                            this.f32485g.put(strC, strA);
                        }
                    } else {
                        this.f32484f.add(strC);
                        this.f32485g.put(strC, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f32487i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f32487i.containsKey(view)) {
            return this.f32487i.get(view);
        }
        Map<View, Boolean> map = this.f32487i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f32485g.get(str);
    }

    public HashSet<String> c() {
        return this.f32483e;
    }

    public void d() {
        this.f32488j = true;
    }

    public boolean e(View view) {
        if (!this.f32487i.containsKey(view)) {
            return true;
        }
        this.f32487i.put(view, Boolean.TRUE);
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
        this.f32482d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f32484f;
    }

    public boolean c(String str) {
        return this.f32486h.contains(str);
    }

    public void a() {
        this.f32479a.clear();
        this.f32480b.clear();
        this.f32481c.clear();
        this.f32482d.clear();
        this.f32483e.clear();
        this.f32484f.clear();
        this.f32485g.clear();
        this.f32488j = false;
        this.f32486h.clear();
    }

    private void a(com.iab.omid.library.applovin.adsession.a aVar) {
        Iterator<e> it = aVar.f().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.applovin.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0376a c0376a = this.f32480b.get(view);
        if (c0376a != null) {
            c0376a.a(aVar.c());
        } else {
            this.f32480b.put(view, new C0376a(eVar, aVar.c()));
        }
    }
}
