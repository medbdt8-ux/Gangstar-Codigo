package com.iab.omid.library.audiomob.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.audiomob.adsession.AdEvents;
import com.iab.omid.library.audiomob.adsession.AdSessionConfiguration;
import com.iab.omid.library.audiomob.adsession.AdSessionContext;
import com.iab.omid.library.audiomob.adsession.ErrorType;
import com.iab.omid.library.audiomob.adsession.VerificationScriptResource;
import com.iab.omid.library.audiomob.adsession.media.MediaEvents;
import com.iab.omid.library.audiomob.internal.g;
import com.iab.omid.library.audiomob.internal.h;
import com.iab.omid.library.audiomob.utils.c;
import com.iab.omid.library.audiomob.utils.f;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f32711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.iab.omid.library.audiomob.weakreference.b f32712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdEvents f32713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaEvents f32714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f32715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32716f;

    enum a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        a();
        this.f32711a = str;
        this.f32712b = new com.iab.omid.library.audiomob.weakreference.b(null);
    }

    public void a() {
        this.f32716f = f.b();
        this.f32715e = a.AD_STATE_IDLE;
    }

    public void b() {
        this.f32712b.clear();
    }

    public AdEvents c() {
        return this.f32713c;
    }

    public MediaEvents d() {
        return this.f32714d;
    }

    public boolean e() {
        return this.f32712b.get() != null;
    }

    public void f() {
        h.a().a(getWebView(), this.f32711a);
    }

    public void g() {
        h.a().b(getWebView(), this.f32711a);
    }

    public WebView getWebView() {
        return this.f32712b.get();
    }

    public void h() {
        a((JSONObject) null);
    }

    public void i() {
    }

    public void a(float f10) {
        h.a().a(getWebView(), this.f32711a, f10);
    }

    public void b(String str, long j10) {
        if (j10 >= this.f32716f) {
            this.f32715e = a.AD_STATE_VISIBLE;
            h.a().b(getWebView(), this.f32711a, str);
        }
    }

    void a(WebView webView) {
        this.f32712b = new com.iab.omid.library.audiomob.weakreference.b(webView);
    }

    public void b(boolean z10) {
        if (e()) {
            h.a().a(getWebView(), this.f32711a, z10 ? "locked" : "unlocked");
        }
    }

    public void a(AdEvents adEvents) {
        this.f32713c = adEvents;
    }

    public void a(AdSessionConfiguration adSessionConfiguration) {
        h.a().a(getWebView(), this.f32711a, adSessionConfiguration.toJsonObject());
    }

    public void a(ErrorType errorType, String str) {
        h.a().a(getWebView(), this.f32711a, errorType, str);
    }

    public void a(com.iab.omid.library.audiomob.adsession.a aVar, AdSessionContext adSessionContext) {
        a(aVar, adSessionContext, null);
    }

    protected void a(com.iab.omid.library.audiomob.adsession.a aVar, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String strC = aVar.c();
        JSONObject jSONObject2 = new JSONObject();
        c.a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        c.a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        c.a(jSONObject2, "deviceInfo", com.iab.omid.library.audiomob.utils.b.d());
        c.a(jSONObject2, "deviceCategory", com.iab.omid.library.audiomob.utils.a.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        c.a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        c.a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        c.a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        c.a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        c.a(jSONObject4, "libraryVersion", "1.5.4-Audiomob");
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
        h.a().a(getWebView(), strC, jSONObject2, jSONObject5, jSONObject);
    }

    public void a(MediaEvents mediaEvents) {
        this.f32714d = mediaEvents;
    }

    public void a(String str) {
        a(str, (JSONObject) null);
    }

    public void a(String str, long j10) {
        if (j10 >= this.f32716f) {
            a aVar = this.f32715e;
            a aVar2 = a.AD_STATE_NOTVISIBLE;
            if (aVar != aVar2) {
                this.f32715e = aVar2;
                h.a().b(getWebView(), this.f32711a, str);
            }
        }
    }

    public void a(String str, @Nullable JSONObject jSONObject) {
        h.a().a(getWebView(), this.f32711a, str, jSONObject);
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
        h.a().b(getWebView(), this.f32711a, jSONObject);
    }

    public void a(boolean z10) {
        if (e()) {
            h.a().c(getWebView(), this.f32711a, z10 ? "foregrounded" : "backgrounded");
        }
    }
}
