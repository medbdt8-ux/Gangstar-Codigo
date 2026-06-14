package com.iab.omid.library.jungroup.walking;

import android.view.View;
import com.iab.omid.library.jungroup.adsession.l;
import com.iab.omid.library.jungroup.utils.j;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f33432a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f33433b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f33434c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f33435d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f33436e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f33437f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f33438g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WeakHashMap f33439h = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33440i;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        Boolean bool;
        String str;
        com.iab.omid.library.jungroup.internal.c cVar = com.iab.omid.library.jungroup.internal.c.f33367c;
        if (cVar != null) {
            for (l lVar : Collections.unmodifiableCollection(cVar.f33369b)) {
                View view = (View) lVar.f33346d.get();
                if (lVar.f33348f && !lVar.f33349g) {
                    String str2 = lVar.f33350h;
                    if (view != null) {
                        if (view.isAttachedToWindow()) {
                            if (view.hasWindowFocus()) {
                                this.f33439h.remove(view);
                                bool = Boolean.FALSE;
                            } else if (this.f33439h.containsKey(view)) {
                                bool = (Boolean) this.f33439h.get(view);
                            } else {
                                WeakHashMap weakHashMap = this.f33439h;
                                Boolean bool2 = Boolean.FALSE;
                                weakHashMap.put(view, bool2);
                                bool = bool2;
                            }
                            if (!bool.booleanValue()) {
                                HashSet hashSet = new HashSet();
                                View view2 = view;
                                while (true) {
                                    if (view2 == null) {
                                        this.f33435d.addAll(hashSet);
                                        str = null;
                                        break;
                                    }
                                    String strA = j.a(view2);
                                    if (strA != null) {
                                        str = strA;
                                        break;
                                    } else {
                                        hashSet.add(view2);
                                        Object parent = view2.getParent();
                                        view2 = parent instanceof View ? (View) parent : null;
                                    }
                                }
                            } else {
                                str = "noWindowFocus";
                            }
                        } else {
                            str = "notAttached";
                        }
                        if (str == null) {
                            this.f33436e.add(str2);
                            this.f33432a.put(view, str2);
                            for (com.iab.omid.library.jungroup.internal.f fVar : lVar.f33345c) {
                                View view3 = (View) fVar.f33373a.get();
                                if (view3 != null) {
                                    e eVar = (e) this.f33433b.get(view3);
                                    if (eVar != null) {
                                        eVar.f33431b.add(lVar.f33350h);
                                    } else {
                                        this.f33433b.put(view3, new e(fVar, lVar.f33350h));
                                    }
                                }
                            }
                        } else if (str != "noWindowFocus") {
                            this.f33437f.add(str2);
                            this.f33434c.put(str2, view);
                            this.f33438g.put(str2, str);
                        }
                    } else {
                        this.f33437f.add(str2);
                        this.f33438g.put(str2, "noAdView");
                    }
                }
            }
        }
    }
}
