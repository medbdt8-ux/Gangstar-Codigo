package com.iab.omid.library.jungroup.publisher;

import android.webkit.WebView;
import com.iab.omid.library.jungroup.adsession.g;
import com.iab.omid.library.jungroup.adsession.l;
import com.iab.omid.library.jungroup.internal.i;
import com.ironsource.C3411b4;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.iab.omid.library.jungroup.weakreference.b f33394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.iab.omid.library.jungroup.adsession.a f33395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f33397e;

    public b(String str) {
        a();
        this.f33393a = str;
        this.f33394b = new com.iab.omid.library.jungroup.weakreference.b(null);
    }

    public final void a(WebView webView) {
        this.f33394b = new com.iab.omid.library.jungroup.weakreference.b(webView);
    }

    public void b() {
        this.f33394b.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView c() {
        return (WebView) this.f33394b.get();
    }

    public void d() {
    }

    public final void a(com.iab.omid.library.jungroup.adsession.c cVar) {
        i iVar = i.f33382a;
        WebView webViewC = c();
        String str = this.f33393a;
        JSONObject jSONObject = new JSONObject();
        com.iab.omid.library.jungroup.utils.d.a(jSONObject, "impressionOwner", cVar.f33308a);
        com.iab.omid.library.jungroup.utils.d.a(jSONObject, "mediaEventsOwner", cVar.f33309b);
        com.iab.omid.library.jungroup.utils.d.a(jSONObject, "creativeType", cVar.f33311d);
        com.iab.omid.library.jungroup.utils.d.a(jSONObject, "impressionType", cVar.f33312e);
        com.iab.omid.library.jungroup.utils.d.a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(cVar.f33310c));
        iVar.a(webViewC, C3411b4.a.f36529f, jSONObject, str);
    }

    public void a(l lVar, com.iab.omid.library.jungroup.adsession.d dVar) {
        a(lVar, dVar, null);
    }

    public final void a(l lVar, com.iab.omid.library.jungroup.adsession.d dVar, JSONObject jSONObject) {
        String str = lVar.f33350h;
        JSONObject jSONObject2 = new JSONObject();
        com.iab.omid.library.jungroup.utils.d.a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        com.iab.omid.library.jungroup.utils.d.a(jSONObject2, "adSessionType", dVar.f33320h);
        com.iab.omid.library.jungroup.utils.d.a(jSONObject2, "deviceInfo", com.iab.omid.library.jungroup.utils.b.a());
        com.iab.omid.library.jungroup.utils.d.a(jSONObject2, "deviceCategory", g.a(com.iab.omid.library.jungroup.utils.a.a()));
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        com.iab.omid.library.jungroup.utils.d.a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        com.iab.omid.library.jungroup.utils.d.a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, dVar.f33313a.f33340a);
        com.iab.omid.library.jungroup.utils.d.a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, dVar.f33313a.f33341b);
        com.iab.omid.library.jungroup.utils.d.a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        com.iab.omid.library.jungroup.utils.d.a(jSONObject4, "libraryVersion", "1.4.9-Jungroup");
        com.iab.omid.library.jungroup.utils.d.a(jSONObject4, "appId", com.iab.omid.library.jungroup.internal.g.f33377b.f33378a.getApplicationContext().getPackageName());
        com.iab.omid.library.jungroup.utils.d.a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        String str2 = dVar.f33319g;
        if (str2 != null) {
            com.iab.omid.library.jungroup.utils.d.a(jSONObject2, "contentUrl", str2);
        }
        String str3 = dVar.f33318f;
        if (str3 != null) {
            com.iab.omid.library.jungroup.utils.d.a(jSONObject2, "customReferenceData", str3);
        }
        JSONObject jSONObject5 = new JSONObject();
        Iterator it = Collections.unmodifiableList(dVar.f33315c).iterator();
        if (!it.hasNext()) {
            i.f33382a.a(c(), "startSession", str, jSONObject2, jSONObject5, jSONObject);
        } else {
            a.a(it.next());
            throw null;
        }
    }

    public final void a() {
        this.f33397e = System.nanoTime();
        this.f33396d = 1;
    }
}
