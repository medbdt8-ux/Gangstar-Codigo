package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.d6;
import com.applovin.impl.h6;
import com.applovin.impl.i5;
import com.applovin.impl.n7;
import com.applovin.impl.o7;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.a;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.x4;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b extends i5 implements a.InterfaceC0148a, AppLovinAdLoadListener {
    private final List A;
    private final List B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f9330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONObject f9331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinNativeAdLoadListener f9332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f9333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f9334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f9335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Double f9336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f9337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Uri f9338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Uri f9339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private o7 f9340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Uri f9341r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Uri f9342s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Uri f9343t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Uri f9344u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f9345v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f9346w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List f9347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f9348y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List f9349z;

    public b(JSONObject jSONObject, JSONObject jSONObject2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskRenderNativeAd", kVar);
        this.f9333j = "";
        this.f9334k = "";
        this.f9335l = "";
        this.f9336m = null;
        this.f9337n = "";
        this.f9338o = null;
        this.f9339p = null;
        this.f9341r = null;
        this.f9342s = null;
        this.f9343t = null;
        this.f9344u = null;
        this.f9345v = new ArrayList();
        this.f9346w = new ArrayList();
        this.f9347x = new ArrayList();
        this.f9348y = new ArrayList();
        this.f9349z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.f9330g = jSONObject;
        this.f9331h = jSONObject2;
        this.f9332i = appLovinNativeAdLoadListener;
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String string = JsonUtils.getString(jSONObject, "url", null);
        if (StringUtils.isValidString(string)) {
            this.f9343t = Uri.parse(string);
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Processed click destination URL: " + this.f9343t);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "fallback", null);
        if (StringUtils.isValidString(string2)) {
            this.f9344u = Uri.parse(string2);
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Processed click destination backup URL: " + this.f9344u);
            }
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "clicktrackers", null);
        if (jSONArray != null) {
            if (!JsonUtils.getBoolean(this.f9330g, "use_requests_for_native_ad_click_postbacks", (Boolean) this.f7608a.a(x4.O2)).booleanValue()) {
                try {
                    this.f9345v.addAll(JsonUtils.toList(jSONArray));
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Processed click tracking URLs: " + this.f9345v);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Failed to render click tracking URLs", th);
                        return;
                    }
                    return;
                }
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i10, null);
                if (objectAtIndex instanceof String) {
                    String str = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str)) {
                        this.f9347x.add(new e.a(this.f7608a).b(str).b(false).a(false).h(f()).a());
                    }
                }
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Processed click tracking requests: " + this.f9347x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Preparing native ad view components...");
        }
        try {
            appLovinNativeAdImpl.setUpNativeAdViewComponents();
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Successfully prepared native ad view components");
            }
            appLovinNativeAdImpl.getAdEventTracker().h();
            this.f9332i.onNativeAdLoaded(appLovinNativeAdImpl);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Failed to prepare native ad view components", th);
            }
            b(th.getMessage());
            this.f7608a.D().a(this.f7609b, "prepareNativeComponents", th);
        }
    }

    private void c(final AppLovinNativeAdImpl appLovinNativeAdImpl) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f9363a.b(appLovinNativeAdImpl);
            }
        });
    }

    private boolean f() {
        return JsonUtils.getBoolean(this.f9330g, "fire_native_ad_postbacks_from_webview", (Boolean) this.f7608a.a(x4.N2)).booleanValue();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "VAST ad rendered successfully");
        }
        this.f9340q = (o7) appLovinAd;
        e();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i10) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.b(this.f7609b, "VAST ad failed to render");
        }
        e();
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r32 = 0;
        String string = JsonUtils.getString(this.f9330g, "privacy_icon_url", null);
        if (URLUtil.isValidUrl(string)) {
            this.f9341r = Uri.parse(string);
        }
        String string2 = JsonUtils.getString(this.f9330g, CampaignEx.JSON_KEY_PRIVACY_URL, null);
        if (URLUtil.isValidUrl(string2)) {
            this.f9342s = Uri.parse(string2);
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f9330g, "ortb_response", (JSONObject) null);
        if (jSONObject == null || jSONObject.length() == 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "No oRtb response provided: " + this.f9330g);
            }
            b("No oRtb response provided");
            return;
        }
        String string3 = JsonUtils.getString(jSONObject, "version", null);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "value", (JSONObject) null);
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Rendering native ad for oRTB version: " + string3);
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "native", jSONObject2);
        a(JsonUtils.getJSONObject(jSONObject3, "link", (JSONObject) null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject3, "assets", null);
        if (jSONArray == null || jSONArray.length() == 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Unable to retrieve assets - failing ad load: " + this.f9330g);
            }
            b("Unable to retrieve assets");
            return;
        }
        String str = "";
        int i10 = 0;
        while (i10 < jSONArray.length()) {
            JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONArray, i10, (JSONObject) r32);
            if (jSONObject4.has("title")) {
                this.f9333j = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "title", (JSONObject) r32), "text", r32);
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.a(this.f7609b, "Processed title: " + this.f9333j);
                }
            } else if (jSONObject4.has("link")) {
                a(JsonUtils.getJSONObject(jSONObject4, "link", (JSONObject) r32));
            } else if (jSONObject4.has("img")) {
                int i11 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "img", (JSONObject) r32);
                int i12 = JsonUtils.getInt(jSONObject5, "type", -1);
                String string4 = JsonUtils.getString(jSONObject5, "url", r32);
                if (i12 == 1 || 3 == i11) {
                    this.f9338o = Uri.parse(string4);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Processed icon URL: " + this.f9338o);
                    }
                } else if (i12 == 3 || 2 == i11) {
                    this.f9339p = Uri.parse(string4);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Processed main image URL: " + this.f9339p);
                    }
                } else {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.k(this.f7609b, "Unrecognized image: " + jSONObject4);
                    }
                    int i13 = JsonUtils.getInt(jSONObject5, "w", -1);
                    int i14 = JsonUtils.getInt(jSONObject5, "h", -1);
                    if (i13 <= 0 || i14 <= 0) {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f7610c.k(this.f7609b, "Skipping...");
                        }
                    } else if (i13 / i14 > 1.0d) {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f7610c.a(this.f7609b, "Inferring main image from " + i13 + "x" + i14 + "...");
                        }
                        this.f9339p = Uri.parse(string4);
                    } else {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f7610c.a(this.f7609b, "Inferring icon image from " + i13 + "x" + i14 + "...");
                        }
                        this.f9338o = Uri.parse(string4);
                    }
                }
            } else if (jSONObject4.has("video")) {
                String string5 = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "video", (JSONObject) null), "vasttag", null);
                if (StringUtils.isValidString(string5)) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Processed VAST video");
                    }
                } else if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.k(this.f7609b, "Ignoring invalid \"vasttag\" for video: " + jSONObject4);
                }
                str = string5;
            } else if (jSONObject4.has("data")) {
                int i15 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject4, "data", (JSONObject) null);
                int i16 = JsonUtils.getInt(jSONObject6, "type", -1);
                String string6 = JsonUtils.getString(jSONObject6, "value", null);
                if (i16 == 1 || i15 == 8) {
                    this.f9334k = string6;
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Processed advertiser: " + this.f9334k);
                    }
                } else if (i16 == 2 || i15 == 4) {
                    this.f9335l = string6;
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Processed body: " + this.f9335l);
                    }
                } else if (i16 == 12 || i15 == 5) {
                    this.f9337n = string6;
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Processed cta: " + this.f9337n);
                    }
                } else if (i16 == 3 || i15 == 6) {
                    double dA = n7.a(string6, -1.0d);
                    if (dA != -1.0d) {
                        this.f9336m = Double.valueOf(dA);
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f7610c.a(this.f7609b, "Processed star rating: " + this.f9336m);
                        }
                    } else if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.a(this.f7609b, "Received invalid star rating: " + string6);
                    }
                } else if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.k(this.f7609b, "Skipping unsupported data: " + jSONObject4);
                }
            } else if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Unsupported asset object: " + jSONObject4);
            }
            i10++;
            r32 = 0;
        }
        String string7 = JsonUtils.getString(jSONObject3, "jstracker", null);
        if (StringUtils.isValidString(string7)) {
            this.f9346w.add(string7);
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Processed jstracker: " + string7);
            }
        }
        Object obj = null;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject3, "imptrackers", null);
        if (jSONArray2 != null) {
            int i17 = 0;
            while (i17 < jSONArray2.length()) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray2, i17, obj);
                if (objectAtIndex instanceof String) {
                    String str2 = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str2)) {
                        this.f9348y.add(new e.a(this.f7608a).b(str2).b(false).a(false).h(f()).a());
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f7610c.a(this.f7609b, "Processed imptracker URL: " + str2);
                        }
                    }
                }
                i17++;
                obj = null;
            }
        }
        ?? r33 = 0;
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "eventtrackers", null);
        if (jSONArray3 != null) {
            int i18 = 0;
            while (i18 < jSONArray3.length()) {
                JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONArray3, i18, (JSONObject) r33);
                int i19 = JsonUtils.getInt(jSONObject7, NotificationCompat.CATEGORY_EVENT, -1);
                int i20 = JsonUtils.getInt(jSONObject7, "method", -1);
                String string8 = JsonUtils.getString(jSONObject7, "url", r33);
                if (!TextUtils.isEmpty(string8)) {
                    if (i20 == 1 || i20 == 2) {
                        if (i20 == 2 && string8.startsWith("<script")) {
                            this.f9346w.add(string8);
                        } else {
                            com.applovin.impl.sdk.network.e eVarA = new e.a(this.f7608a).b(string8).b(false).a(false).h(f() || i20 == 2).a();
                            if (i19 == 1) {
                                this.f9348y.add(eVarA);
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f7610c.a(this.f7609b, "Processed impression URL: " + string8);
                                }
                            } else if (i19 == 2) {
                                this.f9349z.add(eVarA);
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f7610c.a(this.f7609b, "Processed viewable MRC50 URL: " + string8);
                                }
                            } else if (i19 == 3) {
                                this.A.add(eVarA);
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f7610c.a(this.f7609b, "Processed viewable MRC100 URL: " + string8);
                                }
                            } else if (i19 == 4) {
                                this.B.add(eVarA);
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f7610c.a(this.f7609b, "Processed viewable video 50 URL: " + string8);
                                }
                            } else if (i19 == 555) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.f7610c.a(this.f7609b, "Ignoring processing of OMID URL: " + string8);
                                }
                            } else if (com.applovin.impl.sdk.o.a()) {
                                this.f7610c.b(this.f7609b, "Unsupported event tracker: " + jSONObject7);
                            }
                        }
                    } else if (com.applovin.impl.sdk.o.a()) {
                        this.f7610c.b(this.f7609b, "Unsupported method for event tracker: " + jSONObject7);
                    }
                }
                i18++;
                r33 = 0;
            }
        }
        if (!StringUtils.isValidString(str)) {
            e();
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Processing VAST video...");
        }
        this.f7608a.q0().a(h6.a(str, JsonUtils.shallowCopy(this.f9330g), JsonUtils.shallowCopy(this.f9331h), this, this.f7608a));
    }

    private void e() {
        AppLovinNativeAdImpl appLovinNativeAdImplBuild = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.f9330g), JsonUtils.shallowCopy(this.f9331h), this.f7608a).setTitle(this.f9333j).setAdvertiser(this.f9334k).setBody(this.f9335l).setCallToAction(this.f9337n).setStarRating(this.f9336m).setIconUri(this.f9338o).setMainImageUri(this.f9339p).setPrivacyIconUri(this.f9341r).setVastAd(this.f9340q).setPrivacyDestinationUri(this.f9342s).setClickDestinationUri(this.f9343t).setClickDestinationBackupUri(this.f9344u).setClickTrackingUrls(this.f9345v).setJsTrackers(this.f9346w).setClickTrackingRequests(this.f9347x).setImpressionRequests(this.f9348y).setViewableMRC50Requests(this.f9349z).setViewableMRC100Requests(this.A).setViewableVideo50Requests(this.B).build();
        appLovinNativeAdImplBuild.getAdEventTracker().e();
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Starting cache task for type: " + appLovinNativeAdImplBuild.getType() + "...");
        }
        this.f7608a.q0().a((i5) new a(appLovinNativeAdImplBuild, this.f7608a, this), d6.b.CORE);
    }

    private void b(String str) {
        this.f9332i.onNativeAdLoadFailed(new AppLovinError(-6, str));
    }

    @Override // com.applovin.impl.sdk.nativeAd.a.InterfaceC0148a
    public void a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Successfully cached and loaded ad");
        }
        c(appLovinNativeAdImpl);
    }
}
