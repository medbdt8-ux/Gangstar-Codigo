package com.tapjoy.internal;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.ironsource.A1;
import com.ironsource.C3411b4;
import com.ironsource.Fb;
import com.ironsource.N6;
import com.mbridge.msdk.MBridgeConstans;
import com.singular.sdk.internal.Constants;
import com.tapjoy.TJVerifierKt;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConstants;
import java.util.Collection;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f53420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f53421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f53422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y0 f53423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g1 f53424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l1 f53425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f53426h;

    public t0() {
        p0 app2 = new p0();
        y0 device = new y0();
        g1 regs = new g1();
        l1 user = new l1();
        Intrinsics.checkNotNullParameter("", "id");
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(regs, "regs");
        Intrinsics.checkNotNullParameter(user, "user");
        this.f53419a = "";
        this.f53420b = -1L;
        this.f53421c = null;
        this.f53422d = app2;
        this.f53423e = device;
        this.f53424f = regs;
        this.f53425g = user;
        String hostURL = TapjoyConnectCore.getInstance().getHostURL();
        Intrinsics.checkNotNullExpressionValue(hostURL, "getHostURL(...)");
        this.f53426h = hostURL;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f53419a = string;
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        this.f53420b = jCurrentTimeMillis;
        this.f53421c = new h1(jCurrentTimeMillis);
    }

    public JSONObject a() throws JSONException {
        p0 p0Var = this.f53422d;
        p0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        q.a(jSONObject, "id", p0Var.f53397a);
        q.a(jSONObject, "unityads_idfi", p0Var.f53398b);
        q.a(jSONObject, "auid", p0Var.f53399c);
        q.a(jSONObject, "version", p0Var.f53400d);
        q.a(jSONObject, "pkg_id", p0Var.f53401e);
        q.a(jSONObject, "version_build", p0Var.f53403g);
        q.a(jSONObject, "group_id", p0Var.f53404h);
        q.a(jSONObject, "category", p0Var.f53405i);
        e1 e1Var = p0Var.f53406j;
        e1Var.getClass();
        JSONObject jSONObject2 = new JSONObject();
        q.a(jSONObject2, "cp", e1Var.f53288a);
        q.a(jSONObject, Fb.f34922b, jSONObject2);
        y0 y0Var = this.f53423e;
        y0Var.getClass();
        JSONObject jSONObject3 = new JSONObject();
        q.a(jSONObject3, "name", y0Var.f53477e);
        q.a(jSONObject3, "type", y0Var.f53474b);
        q.a(jSONObject3, "volume", y0Var.f53478f);
        q.a(jSONObject3, "battery", y0Var.f53479g);
        q.a(jSONObject3, "brightness", y0Var.f53480h);
        q.a(jSONObject3, "display_w", y0Var.f53481i);
        q.a(jSONObject3, "display_h", y0Var.f53482j);
        q.a(jSONObject3, "display_d", y0Var.f53483k);
        q.a(jSONObject3, "connection_type", y0Var.f53475c);
        q.a(jSONObject3, "connection_subtype", y0Var.f53476d);
        q.a(jSONObject3, "managed_device_id", y0Var.f53473a);
        z0 z0Var = y0Var.f53484l;
        z0Var.getClass();
        JSONObject jSONObject4 = new JSONObject();
        q.a(jSONObject4, "country_code", z0Var.f53492a);
        q.a(jSONObject3, "geo", jSONObject4);
        b1 b1Var = y0Var.f53486n;
        b1Var.getClass();
        JSONObject jSONObject5 = new JSONObject();
        q.a(jSONObject5, "name", b1Var.f53252f);
        q.a(jSONObject5, "version", b1Var.f53253g);
        q.a(jSONObject5, "language_code", b1Var.f53247a);
        q.a(jSONObject5, "timezone", b1Var.f53254h);
        q.a(jSONObject5, "theme", b1Var.f53255i);
        q.a(jSONObject5, Constants.AMAZON_ADVERTISING_ID, b1Var.f53251e);
        q.a(jSONObject5, "ad_tracking_enabled", Boolean.valueOf(b1Var.f53250d));
        q.a(jSONObject5, C3411b4.i.U, b1Var.f53248b);
        q.a(jSONObject5, "store_view", b1Var.f53249c);
        n0 n0Var = b1Var.f53256j;
        n0Var.getClass();
        JSONObject jSONObject6 = new JSONObject();
        q.a(jSONObject6, "android_id", n0Var.f53376d);
        q.a(jSONObject6, "manufacturer", n0Var.f53377e);
        q.a(jSONObject6, "app_set_id", n0Var.f53375c);
        q.a(jSONObject6, "device_gps_version", n0Var.f53378f);
        q.a(jSONObject6, "packaged_gps_version", n0Var.f53379g);
        q.a(jSONObject6, "ad_id_check_disabled", n0Var.f53381i);
        q.a(jSONObject6, "legacy_id_fallback_allowed", n0Var.f53382j);
        q.a(jSONObject6, "optout_adid", n0Var.f53380h);
        q.a(jSONObject6, "installer", n0Var.f53374b);
        q.a(jSONObject6, "pkg_sign", n0Var.f53383k);
        q.a(jSONObject6, "screen_layout_size", n0Var.f53373a);
        q.a(jSONObject6, "avail_disk", n0Var.f53384l);
        q.a(jSONObject6, "total_disk", n0Var.f53385m);
        q.a(jSONObject6, "target_sdk", n0Var.f53389q);
        q.a(jSONObject6, "min_sdk", n0Var.f53388p);
        q.a(jSONObject6, "ad_unit_theme_changed", n0Var.f53386n);
        q.a(jSONObject6, "web_theme_changed", n0Var.f53387o);
        q.a(jSONObject5, "android", jSONObject6);
        q.a(jSONObject3, N6.F, jSONObject5);
        JSONArray jSONArray = new JSONArray();
        u0 u0Var = y0Var.f53485m;
        u0Var.getClass();
        JSONObject jSONObject7 = new JSONObject();
        q.a(jSONObject7, "carrier_name", u0Var.f53429a);
        q.a(jSONObject7, "carrier_name_sim", u0Var.f53430b);
        q.a(jSONObject7, "country_sim", u0Var.f53434f);
        q.a(jSONObject7, "carrier_country_code", u0Var.f53431c);
        String str = u0Var.f53432d;
        JSONObject jSONObject8 = null;
        q.a(jSONObject7, "mobile_country_code", str != null ? kotlin.text.j.toIntOrNull(str) : null);
        String str2 = u0Var.f53433e;
        q.a(jSONObject7, "mobile_network_code", str2 != null ? kotlin.text.j.toIntOrNull(str2) : null);
        q.a(jSONObject3, "carriers", jSONArray.put(jSONObject7));
        g1 g1Var = this.f53424f;
        g1Var.getClass();
        JSONObject jSONObject9 = new JSONObject();
        q.a(jSONObject9, TapjoyConstants.PREF_BELOW_CONSENT_AGE, g1Var.f53315a);
        q.a(jSONObject9, TapjoyConstants.PREF_SUBJECT_TO_GDPR, g1Var.f53316b);
        q.a(jSONObject9, TapjoyConstants.PREF_USER_CONSENT, g1Var.f53317c);
        q.a(jSONObject9, TapjoyConstants.PREF_US_PRIVACY, g1Var.f53318d);
        h1 h1Var = this.f53421c;
        if (h1Var != null) {
            jSONObject8 = new JSONObject();
            q.a(jSONObject8, "debug", h1Var.f53332b);
            q.a(jSONObject8, TJVerifierKt.TJC_VERIFIER, h1Var.f53331a);
            q.a(jSONObject8, "type", h1Var.f53333c);
            q.a(jSONObject8, "installed", h1Var.f53334d);
            q.a(jSONObject8, N6.L, h1Var.f53335e);
            q.a(jSONObject8, "test_id", h1Var.f53336f);
            q.a(jSONObject8, "install_id", h1Var.f53337g);
            q.a(jSONObject8, "version", h1Var.f53338h);
            q.a(jSONObject8, "revision", h1Var.f53339i);
            q.a(jSONObject8, "bridge_version", h1Var.f53340j);
            i1 i1Var = h1Var.f53341k;
            i1Var.getClass();
            JSONObject jSONObject10 = new JSONObject();
            q.a(jSONObject10, "id", i1Var.f53345a);
            q.a(jSONObject10, "last_length", i1Var.f53346b);
            q.a(jSONObject10, "last_at", i1Var.f53347c);
            q.a(jSONObject10, "total_count", i1Var.f53348d);
            q.a(jSONObject10, "total_length", i1Var.f53349e);
            q.a(jSONObject10, "duration", i1Var.f53350f);
            q.a(jSONObject10, "fq7", i1Var.f53351g);
            q.a(jSONObject10, "fq30", i1Var.f53352h);
            q.a(jSONObject8, "session", jSONObject10);
        }
        l1 l1Var = this.f53425g;
        l1Var.getClass();
        JSONObject jSONObject11 = new JSONObject();
        q.a(jSONObject11, "id", l1Var.f53365a);
        q.a(jSONObject11, A1.f34188i, l1Var.f53367c);
        q.a(jSONObject11, AppLovinEventTypes.USER_COMPLETED_LEVEL, l1Var.f53366b);
        q.a(jSONObject11, "tags", new JSONArray((Collection) l1Var.f53368d));
        m0 m0Var = l1Var.f53369e;
        m0Var.getClass();
        JSONObject jSONObject12 = new JSONObject();
        q.a(jSONObject12, "uptime", m0Var.f53370a);
        f1 f1Var = m0Var.f53371b;
        f1Var.getClass();
        JSONObject jSONObject13 = new JSONObject();
        q.a(jSONObject13, "currency_code", f1Var.f53297a);
        q.a(jSONObject13, "total_price", f1Var.f53298b);
        q.a(jSONObject13, "last_at", f1Var.f53299c);
        q.a(jSONObject13, "last_price", f1Var.f53300d);
        q.a(jSONObject13, "total_count", f1Var.f53301e);
        q.a(jSONObject12, ProductAction.ACTION_PURCHASE, jSONObject13);
        q.a(jSONObject11, "analytics", jSONObject12);
        JSONObject jSONObject14 = new JSONObject();
        jSONObject14.putOpt("id", this.f53419a);
        jSONObject14.putOpt(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject);
        jSONObject14.putOpt("device", jSONObject3);
        jSONObject14.putOpt("regs", jSONObject9);
        jSONObject14.putOpt("sdk", jSONObject8);
        jSONObject14.putOpt("user", jSONObject11);
        jSONObject14.put("timestamp", this.f53420b);
        return jSONObject14;
    }
}
