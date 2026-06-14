package com.hyprmx.android.sdk.om;

import android.view.View;
import android.webkit.WebView;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.m0;
import com.iab.omid.library.jungroup.adsession.d;
import com.iab.omid.library.jungroup.adsession.f;
import com.iab.omid.library.jungroup.adsession.j;
import com.iab.omid.library.jungroup.adsession.k;
import com.iab.omid.library.jungroup.adsession.l;
import com.iab.omid.library.jungroup.utils.i;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f32019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.iab.omid.library.jungroup.adsession.b f32021c;

    public c(k omPartner, String sessionData) {
        Intrinsics.checkNotNullParameter(omPartner, "omPartner");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        this.f32019a = omPartner;
        this.f32020b = sessionData;
    }

    public final void a(WebView adView) throws JSONException {
        d dVar;
        com.iab.omid.library.jungroup.adsession.c cVarA;
        Intrinsics.checkNotNullParameter(adView, "adView");
        String jsonString = this.f32020b;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        JSONObject jSONObject = new JSONObject(jsonString);
        boolean z10 = jSONObject.getBoolean("forVideo");
        String strA = m0.a(jSONObject, "customData");
        j jVar = j.NONE;
        if (z10) {
            jVar = j.JAVASCRIPT;
        }
        try {
            k kVar = this.f32019a;
            i.a("Partner is null", kVar);
            i.a("WebView is null", adView);
            if (strA != null && strA.length() > 256) {
                throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
            }
            dVar = new d(kVar, adView, null, strA);
            cVarA = com.iab.omid.library.jungroup.adsession.c.a(f.DEFINED_BY_JAVASCRIPT, com.iab.omid.library.jungroup.adsession.i.DEFINED_BY_JAVASCRIPT, j.JAVASCRIPT, jVar);
        } catch (IllegalArgumentException e10) {
            HyprMXLog.e("Error creating or configuring open measurement ad session: " + e10.getLocalizedMessage());
        }
        if (!com.iab.omid.library.jungroup.a.f33306a.f33354a) {
            throw new IllegalStateException("Method called before OM SDK activation");
        }
        this.f32021c = new l(cVarA, dVar);
        Intrinsics.checkNotNullParameter(adView, "adView");
        com.iab.omid.library.jungroup.adsession.b bVar = this.f32021c;
        if (bVar != null) {
            bVar.a(adView);
        }
        com.iab.omid.library.jungroup.adsession.b bVar2 = this.f32021c;
        if (bVar2 != null) {
            bVar2.b();
        }
    }

    public final void a(View friendlyObstruction) {
        com.iab.omid.library.jungroup.internal.f fVar;
        Intrinsics.checkNotNullParameter(friendlyObstruction, "friendlyObstruction");
        try {
            com.iab.omid.library.jungroup.adsession.b bVar = this.f32021c;
            if (bVar != null) {
                l lVar = (l) bVar;
                if (lVar.f33349g) {
                    return;
                }
                int i10 = l.f33342k;
                Iterator it = lVar.f33345c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        fVar = null;
                        break;
                    } else {
                        fVar = (com.iab.omid.library.jungroup.internal.f) it.next();
                        if (fVar.f33373a.get() == friendlyObstruction) {
                            break;
                        }
                    }
                }
                if (fVar != null) {
                    lVar.f33345c.remove(fVar);
                }
            }
        } catch (IllegalArgumentException e10) {
            HyprMXLog.e("Error removing registered obstruction with error msg - " + e10.getLocalizedMessage());
        }
    }
}
