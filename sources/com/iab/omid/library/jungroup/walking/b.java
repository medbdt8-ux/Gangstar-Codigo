package com.iab.omid.library.jungroup.walking;

import android.view.View;
import com.iab.omid.library.jungroup.adsession.l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        d dVar = d.f33419g;
        dVar.getClass();
        dVar.f33425b.clear();
        Iterator it = Collections.unmodifiableCollection(com.iab.omid.library.jungroup.internal.c.f33367c.f33369b).iterator();
        while (it.hasNext()) {
            ((l) it.next()).getClass();
        }
        dVar.f33429f = System.nanoTime();
        dVar.f33427d.a();
        long jNanoTime = System.nanoTime();
        com.iab.omid.library.jungroup.processor.d dVar2 = dVar.f33426c.f33390b;
        if (dVar.f33427d.f33437f.size() > 0) {
            for (String str : dVar.f33427d.f33437f) {
                JSONObject jSONObjectA = dVar2.a(null);
                View view = (View) dVar.f33427d.f33434c.get(str);
                com.iab.omid.library.jungroup.processor.e eVar = dVar.f33426c.f33389a;
                String str2 = (String) dVar.f33427d.f33438g.get(str);
                if (str2 != null) {
                    JSONObject jSONObjectA2 = eVar.a(view);
                    try {
                        jSONObjectA2.put("adSessionId", str);
                    } catch (JSONException e10) {
                        com.iab.omid.library.jungroup.utils.e.a("Error with setting ad session id", e10);
                    }
                    try {
                        jSONObjectA2.put("notVisibleReason", str2);
                    } catch (JSONException e11) {
                        com.iab.omid.library.jungroup.utils.e.a("Error with setting not visible reason", e11);
                    }
                    try {
                        JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("childViews");
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = new JSONArray();
                            jSONObjectA.put("childViews", jSONArrayOptJSONArray);
                        }
                        jSONArrayOptJSONArray.put(jSONObjectA2);
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                }
                com.iab.omid.library.jungroup.utils.d.a(jSONObjectA);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                g gVar = dVar.f33428e;
                gVar.f33442b.a(new com.iab.omid.library.jungroup.walking.async.f(gVar, hashSet, jSONObjectA, jNanoTime));
            }
        }
        if (dVar.f33427d.f33436e.size() > 0) {
            JSONObject jSONObjectA3 = dVar2.a(null);
            dVar2.a(null, jSONObjectA3, dVar, true, false);
            com.iab.omid.library.jungroup.utils.d.a(jSONObjectA3);
            g gVar2 = dVar.f33428e;
            gVar2.f33442b.a(new com.iab.omid.library.jungroup.walking.async.g(gVar2, dVar.f33427d.f33436e, jSONObjectA3, jNanoTime));
        } else {
            dVar.f33428e.a();
        }
        f fVar = dVar.f33427d;
        fVar.f33432a.clear();
        fVar.f33433b.clear();
        fVar.f33434c.clear();
        fVar.f33435d.clear();
        fVar.f33436e.clear();
        fVar.f33437f.clear();
        fVar.f33438g.clear();
        fVar.f33440i = false;
        long jNanoTime2 = System.nanoTime() - dVar.f33429f;
        if (dVar.f33424a.size() > 0) {
            Iterator it2 = dVar.f33424a.iterator();
            if (it2.hasNext()) {
                com.iab.omid.library.jungroup.publisher.a.a(it2.next());
                TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                throw null;
            }
        }
    }
}
