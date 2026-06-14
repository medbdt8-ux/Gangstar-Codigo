package com.iab.omid.library.audiomob.walking;

import android.view.View;
import com.iab.omid.library.audiomob.internal.e;
import com.iab.omid.library.audiomob.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f32750a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0384a> f32751b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f32752c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f32753d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f32754e = new HashSet<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f32755f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f32756g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f32757h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f32758i = new WeakHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f32759j;

    /* JADX INFO: renamed from: com.iab.omid.library.audiomob.walking.a$a, reason: collision with other inner class name */
    public static class C0384a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f32760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f32761b = new ArrayList<>();

        public C0384a(e eVar, String str) {
            this.f32760a = eVar;
            a(str);
        }

        public e a() {
            return this.f32760a;
        }

        public ArrayList<String> b() {
            return this.f32761b;
        }

        public void a(String str) {
            this.f32761b.add(str);
        }
    }

    public View a(String str) {
        return this.f32752c.get(str);
    }

    public C0384a b(View view) {
        C0384a c0384a = this.f32751b.get(view);
        if (c0384a != null) {
            this.f32751b.remove(view);
        }
        return c0384a;
    }

    public String c(View view) {
        if (this.f32750a.size() == 0) {
            return null;
        }
        String str = this.f32750a.get(view);
        if (str != null) {
            this.f32750a.remove(view);
        }
        return str;
    }

    public c d(View view) {
        return this.f32753d.contains(view) ? c.PARENT_VIEW : this.f32759j ? c.OBSTRUCTION_VIEW : c.UNDERLYING_VIEW;
    }

    public void e() {
        com.iab.omid.library.audiomob.internal.c cVarC = com.iab.omid.library.audiomob.internal.c.c();
        if (cVarC != null) {
            for (com.iab.omid.library.audiomob.adsession.a aVar : cVarC.a()) {
                View viewE = aVar.e();
                if (aVar.h()) {
                    String strC = aVar.c();
                    if (viewE != null) {
                        boolean zE = h.e(viewE);
                        if (zE) {
                            this.f32757h.add(strC);
                        }
                        String strA = a(viewE, zE);
                        if (strA == null) {
                            this.f32754e.add(strC);
                            this.f32750a.put(viewE, strC);
                            a(aVar);
                        } else if (strA != "noWindowFocus") {
                            this.f32755f.add(strC);
                            this.f32752c.put(strC, viewE);
                            this.f32756g.put(strC, strA);
                        }
                    } else {
                        this.f32755f.add(strC);
                        this.f32756g.put(strC, "noAdView");
                    }
                }
            }
        }
    }

    private Boolean a(View view) {
        if (view.hasWindowFocus()) {
            this.f32758i.remove(view);
            return Boolean.FALSE;
        }
        if (this.f32758i.containsKey(view)) {
            return this.f32758i.get(view);
        }
        Map<View, Boolean> map = this.f32758i;
        Boolean bool = Boolean.FALSE;
        map.put(view, bool);
        return bool;
    }

    public String b(String str) {
        return this.f32756g.get(str);
    }

    public HashSet<String> c() {
        return this.f32754e;
    }

    public void d() {
        this.f32759j = true;
    }

    public boolean e(View view) {
        if (!this.f32758i.containsKey(view)) {
            return true;
        }
        this.f32758i.put(view, Boolean.TRUE);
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
        this.f32753d.addAll(hashSet);
        return null;
    }

    public HashSet<String> b() {
        return this.f32755f;
    }

    public boolean c(String str) {
        return this.f32757h.contains(str);
    }

    public void a() {
        this.f32750a.clear();
        this.f32751b.clear();
        this.f32752c.clear();
        this.f32753d.clear();
        this.f32754e.clear();
        this.f32755f.clear();
        this.f32756g.clear();
        this.f32759j = false;
        this.f32757h.clear();
    }

    private void a(com.iab.omid.library.audiomob.adsession.a aVar) {
        Iterator<e> it = aVar.f().iterator();
        while (it.hasNext()) {
            a(it.next(), aVar);
        }
    }

    private void a(e eVar, com.iab.omid.library.audiomob.adsession.a aVar) {
        View view = eVar.c().get();
        if (view == null) {
            return;
        }
        C0384a c0384a = this.f32751b.get(view);
        if (c0384a != null) {
            c0384a.a(aVar.c());
        } else {
            this.f32751b.put(view, new C0384a(eVar, aVar.c()));
        }
    }
}
