package com.iab.omid.library.jungroup.processor;

import android.view.View;
import com.hyprmx.android.sdk.analytics.g;
import com.iab.omid.library.jungroup.adsession.l;
import com.iab.omid.library.jungroup.utils.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f33391a;

    public d(e eVar) {
        this.f33391a = eVar;
    }

    @Override // com.iab.omid.library.jungroup.processor.b
    public final JSONObject a(View view) {
        JSONObject jSONObjectA = com.iab.omid.library.jungroup.utils.d.a(0, 0, 0, 0);
        try {
            jSONObjectA.put("noOutputDevice", com.iab.omid.library.jungroup.utils.c.f33405a[g.a(com.iab.omid.library.jungroup.utils.a.a() != 1 ? 2 : com.iab.omid.library.jungroup.utils.g.f33409a)] == 1);
        } catch (JSONException e10) {
            com.iab.omid.library.jungroup.utils.e.a("Error with setting output device status", e10);
        }
        return jSONObjectA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.iab.omid.library.jungroup.processor.b
    public final void a(View view, JSONObject jSONObject, a aVar, boolean z10, boolean z11) {
        View rootView;
        ArrayList arrayList = new ArrayList();
        com.iab.omid.library.jungroup.internal.c cVar = com.iab.omid.library.jungroup.internal.c.f33367c;
        if (cVar != null) {
            Collection collectionUnmodifiableCollection = Collections.unmodifiableCollection(cVar.f33369b);
            IdentityHashMap identityHashMap = new IdentityHashMap((collectionUnmodifiableCollection.size() * 2) + 3);
            Iterator it = collectionUnmodifiableCollection.iterator();
            while (it.hasNext()) {
                View view2 = (View) ((l) it.next()).f33346d.get();
                if (view2 != null && j.c(view2) && (rootView = view2.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float fB = j.b(rootView);
                    int size = arrayList.size();
                    while (size > 0 && j.b((View) arrayList.get(size - 1)) > fB) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((com.iab.omid.library.jungroup.walking.d) aVar).a((View) it2.next(), this.f33391a, jSONObject, z11);
        }
    }
}
