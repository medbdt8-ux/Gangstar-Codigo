package com.iab.omid.library.jungroup.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import com.iab.omid.library.jungroup.utils.j;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements com.iab.omid.library.jungroup.processor.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f33419g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f33420h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f33421i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f33422j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f33423k = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f33429f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33424a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f33425b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f33427d = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.iab.omid.library.jungroup.processor.c f33426c = new com.iab.omid.library.jungroup.processor.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f33428e = new g(new com.iab.omid.library.jungroup.walking.async.d());

    public final void a(View view, com.iab.omid.library.jungroup.processor.b bVar, JSONObject jSONObject, boolean z10) {
        Object obj;
        boolean z11;
        if (j.a(view) == null) {
            f fVar = this.f33427d;
            char c10 = fVar.f33435d.contains(view) ? (char) 1 : fVar.f33440i ? (char) 2 : (char) 3;
            if (c10 == 3) {
                return;
            }
            JSONObject jSONObjectA = bVar.a(view);
            WindowManager windowManager = com.iab.omid.library.jungroup.utils.d.f33406a;
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                    jSONObject.put("childViews", jSONArrayOptJSONArray);
                }
                jSONArrayOptJSONArray.put(jSONObjectA);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            f fVar2 = this.f33427d;
            if (fVar2.f33432a.size() == 0) {
                obj = null;
            } else {
                Object obj2 = (String) fVar2.f33432a.get(view);
                if (obj2 != null) {
                    fVar2.f33432a.remove(view);
                }
                obj = obj2;
            }
            boolean z12 = false;
            if (obj != null) {
                try {
                    jSONObjectA.put("adSessionId", obj);
                } catch (JSONException e11) {
                    com.iab.omid.library.jungroup.utils.e.a("Error with setting ad session id", e11);
                }
                f fVar3 = this.f33427d;
                if (fVar3.f33439h.containsKey(view)) {
                    fVar3.f33439h.put(view, Boolean.TRUE);
                } else {
                    z12 = true;
                }
                try {
                    jSONObjectA.put("hasWindowFocus", Boolean.valueOf(z12));
                } catch (JSONException e12) {
                    com.iab.omid.library.jungroup.utils.e.a("Error with setting has window focus", e12);
                }
                this.f33427d.f33440i = true;
                return;
            }
            f fVar4 = this.f33427d;
            e eVar = (e) fVar4.f33433b.get(view);
            if (eVar != null) {
                fVar4.f33433b.remove(view);
            }
            if (eVar != null) {
                WindowManager windowManager2 = com.iab.omid.library.jungroup.utils.d.f33406a;
                com.iab.omid.library.jungroup.internal.f fVar5 = eVar.f33430a;
                JSONArray jSONArray = new JSONArray();
                Iterator it = eVar.f33431b.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                try {
                    jSONObjectA.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectA.put("friendlyObstructionClass", fVar5.f33374b);
                    jSONObjectA.put("friendlyObstructionPurpose", fVar5.f33375c);
                    jSONObjectA.put("friendlyObstructionReason", fVar5.f33376d);
                } catch (JSONException e13) {
                    com.iab.omid.library.jungroup.utils.e.a("Error with setting friendly obstruction", e13);
                }
                z11 = true;
            } else {
                z11 = false;
            }
            bVar.a(view, jSONObjectA, this, c10 == 1, z10 || z11);
        }
    }
}
