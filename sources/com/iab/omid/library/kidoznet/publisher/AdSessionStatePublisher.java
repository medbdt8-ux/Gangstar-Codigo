package com.iab.omid.library.kidoznet.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.kidoznet.adsession.AdEvents;
import com.iab.omid.library.kidoznet.adsession.AdSessionConfiguration;
import com.iab.omid.library.kidoznet.adsession.AdSessionContext;
import com.iab.omid.library.kidoznet.adsession.ErrorType;
import com.iab.omid.library.kidoznet.adsession.VerificationScriptResource;
import com.iab.omid.library.kidoznet.adsession.media.MediaEvents;
import com.iab.omid.library.kidoznet.internal.g;
import com.iab.omid.library.kidoznet.internal.h;
import com.iab.omid.library.kidoznet.utils.c;
import com.iab.omid.library.kidoznet.utils.f;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f33507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.iab.omid.library.kidoznet.weakreference.b f33508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdEvents f33509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaEvents f33510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f33511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f33512f;

    enum a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        a();
        this.f33507a = str;
        this.f33508b = new com.iab.omid.library.kidoznet.weakreference.b(null);
    }

    public void a() {
        this.f33512f = f.b();
        this.f33511e = a.AD_STATE_IDLE;
    }

    public void b() {
        this.f33508b.clear();
    }

    public AdEvents c() {
        return this.f33509c;
    }

    public MediaEvents d() {
        return this.f33510d;
    }

    public boolean e() {
        return this.f33508b.get() != null;
    }

    public void f() {
        h.a().a(getWebView(), this.f33507a);
    }

    public void g() {
        h.a().b(getWebView(), this.f33507a);
    }

    public WebView getWebView() {
        return this.f33508b.get();
    }

    public void h() {
        a((JSONObject) null);
    }

    public void i() {
    }

    public void a(float f10) {
        h.a().a(getWebView(), this.f33507a, f10);
    }

    public void b(String str, long j10) {
        if (j10 >= this.f33512f) {
            this.f33511e = a.AD_STATE_VISIBLE;
            h.a().a(getWebView(), this.f33507a, str);
        }
    }

    void a(WebView webView) {
        this.f33508b = new com.iab.omid.library.kidoznet.weakreference.b(webView);
    }

    public void a(AdEvents adEvents) {
        this.f33509c = adEvents;
    }

    public void a(AdSessionConfiguration adSessionConfiguration) {
        h.a().a(getWebView(), this.f33507a, adSessionConfiguration.toJsonObject());
    }

    public void a(ErrorType errorType, String str) {
        h.a().a(getWebView(), this.f33507a, errorType, str);
    }

    public void a(com.iab.omid.library.kidoznet.adsession.a aVar, AdSessionContext adSessionContext) {
        a(aVar, adSessionContext, null);
    }

    protected void a(com.iab.omid.library.kidoznet.adsession.a aVar, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = aVar.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        c.a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        c.a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        c.a(jSONObject2, "deviceInfo", com.iab.omid.library.kidoznet.utils.b.d());
        c.a(jSONObject2, "deviceCategory", com.iab.omid.library.kidoznet.utils.a.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        c.a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        c.a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        c.a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        c.a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        c.a(jSONObject4, "libraryVersion", "1.4.12-Kidoznet");
        c.a(jSONObject4, "appId", g.b().a().getApplicationContext().getPackageName());
        c.a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            c.a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            c.a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            c.a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        h.a().a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    public void a(MediaEvents mediaEvents) {
        this.f33510d = mediaEvents;
    }

    public void a(String str) {
        a(str, (JSONObject) null);
    }

    public void a(String str, long j10) {
        if (j10 >= this.f33512f) {
            a aVar = this.f33511e;
            a aVar2 = a.AD_STATE_NOTVISIBLE;
            if (aVar != aVar2) {
                this.f33511e = aVar2;
                h.a().a(getWebView(), this.f33507a, str);
            }
        }
    }

    public void a(String str, @Nullable JSONObject jSONObject) {
        h.a().a(getWebView(), this.f33507a, str, jSONObject);
    }

    public void a(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        c.a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        h.a().a(getWebView(), jSONObject);
    }

    public void a(@Nullable JSONObject jSONObject) {
        h.a().b(getWebView(), this.f33507a, jSONObject);
    }

    public void a(boolean z10) {
        if (e()) {
            h.a().b(getWebView(), this.f33507a, z10 ? "foregrounded" : "backgrounded");
        }
    }
}
