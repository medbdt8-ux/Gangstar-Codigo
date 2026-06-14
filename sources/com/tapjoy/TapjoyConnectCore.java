package com.tapjoy;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.ironsource.C3411b4;
import com.ironsource.N6;
import com.singular.sdk.internal.Constants;
import com.tapjoy.internal.b1;
import com.tapjoy.internal.e1;
import com.tapjoy.internal.g1;
import com.tapjoy.internal.h1;
import com.tapjoy.internal.i1;
import com.tapjoy.internal.t0;
import com.tapjoy.internal.u0;
import com.tapjoy.internal.u1;
import com.tapjoy.internal.w0;
import com.tapjoy.internal.y0;
import com.tapjoy.internal.z0;
import java.lang.ref.WeakReference;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class TapjoyConnectCore {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static TapjoyConnectCore f53176j = new TapjoyConnectCore();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PackageManager f53182f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f53177a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TJConnectListener f53178b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f53179c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f53180d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f53181e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Hashtable f53183g = TapjoyConnectFlag.CONNECT_FLAG_DEFAULTS;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentLinkedQueue f53184h = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ExecutorService f53185i = Executors.newSingleThreadExecutor();

    public static TapjoyConnectCore getInstance() {
        if (f53176j == null) {
            f53176j = new TapjoyConnectCore();
        }
        return f53176j;
    }

    public final /* synthetic */ void a(int i10, String str) {
        TJConnectListener tJConnectListener = this.f53178b;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure(i10, str);
        }
    }

    public void addConnectFlag(String str, String str2) {
        if ((str.equals(TapjoyConnectFlag.SERVICE_URL) || str.equals(TapjoyConnectFlag.PLACEMENT_URL)) && !str2.endsWith("/")) {
            str2 = str2.concat("/");
        }
        this.f53183g.put(str, str2);
    }

    public final void b(final int i10, final String str) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81875a.a(i10, str);
            }
        });
    }

    public final /* synthetic */ void c() {
        new TJAppSetId().fetch(this.f53177a, new TJTaskHandler() { // from class: q5.n0
            @Override // com.tapjoy.TJTaskHandler
            public final void onComplete(Object obj) {
                this.f81888a.a((String) obj);
            }
        });
    }

    public final /* synthetic */ void d() {
        TJTracking.INSTANCE.fetchAdvertisingID(getContext());
    }

    public Map<String, String> getBaseURLParams() {
        t0 t0Var = new t0();
        HashMap params = new HashMap();
        g1 g1Var = t0Var.f53424f;
        g1Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Boolean bool = g1Var.f53315a;
        String str = "0";
        TapjoyUtil.safePut(params, TapjoyConstants.PREF_BELOW_CONSENT_AGE, bool != null ? bool.booleanValue() ? "1" : "0" : null, true);
        Boolean bool2 = g1Var.f53316b;
        if (bool2 == null) {
            str = null;
        } else if (bool2.booleanValue()) {
            str = "1";
        }
        TapjoyUtil.safePut(params, TapjoyConstants.PREF_SUBJECT_TO_GDPR, str, true);
        TapjoyUtil.safePut(params, TapjoyConstants.PREF_USER_CONSENT, g1Var.f53317c, true);
        TapjoyUtil.safePut(params, TapjoyConstants.PREF_US_PRIVACY, g1Var.f53318d, true);
        t0Var.f53425g.a(params);
        h1 h1Var = t0Var.f53421c;
        if (h1Var != null) {
            Intrinsics.checkNotNullParameter(params, "params");
            TapjoyUtil.safePut(params, TJVerifierKt.TJC_VERIFIER, h1Var.f53331a, true);
            Boolean bool3 = h1Var.f53332b;
            TapjoyUtil.safePut(params, "debug", bool3 != null ? bool3.toString() : null, true);
            TapjoyUtil.safePut(params, "test_id", h1Var.f53336f, true);
            TapjoyUtil.safePut(params, "install_id", h1Var.f53337g, true);
            TapjoyUtil.safePut(params, N6.L, h1Var.f53335e, true);
            TapjoyUtil.safePut(params, "sdk_type", h1Var.f53333c, true);
            TapjoyUtil.safePut(params, "library_version", h1Var.f53338h, true);
            TapjoyUtil.safePut(params, "library_revision", h1Var.f53339i, true);
            TapjoyUtil.safePut(params, "bridge_version", h1Var.f53340j, true);
            TapjoyUtil.safePut(params, "installed", h1Var.f53334d);
            i1 i1Var = h1Var.f53341k;
            i1Var.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            TapjoyUtil.safePut(params, SDKAnalyticsEvents.PARAMETER_SESSION_ID, i1Var.f53345a, true);
            TapjoyUtil.safePut(params, "fq7", i1Var.f53351g);
            TapjoyUtil.safePut(params, "fq30", i1Var.f53352h);
            TapjoyUtil.safePut(params, "session_total_count", i1Var.f53348d);
            TapjoyUtil.safePut(params, "session_total_length", i1Var.f53349e);
            TapjoyUtil.safePut(params, "session_last_at", i1Var.f53347c);
            TapjoyUtil.safePut(params, "session_last_length", i1Var.f53346b);
            TapjoyUtil.safePut(params, "session_duration", i1Var.f53350f);
        }
        com.tapjoy.internal.p0 p0Var = t0Var.f53422d;
        p0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "app_id", p0Var.f53397a, true);
        TapjoyUtil.safePut(params, "app_version", p0Var.f53400d, true);
        TapjoyUtil.safePut(params, "app_group_id", p0Var.f53404h, true);
        TapjoyUtil.safePut(params, "pkg_ver", p0Var.f53402f, true);
        TapjoyUtil.safePut(params, "pkg_rev", p0Var.f53403g, true);
        TapjoyUtil.safePut(params, "pkg_id", p0Var.f53401e, true);
        TapjoyUtil.safePut(params, "category", p0Var.f53405i, true);
        e1 e1Var = p0Var.f53406j;
        e1Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "cp", e1Var.f53288a, true);
        y0 y0Var = t0Var.f53423e;
        y0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "managed_device_id", y0Var.f53473a, true);
        TapjoyUtil.safePut(params, "device_name", y0Var.f53477e, true);
        TapjoyUtil.safePut(params, "device_type", y0Var.f53474b, true);
        TapjoyUtil.safePut(params, "connection_type", y0Var.f53475c, true);
        TapjoyUtil.safePut(params, "connection_subtype", y0Var.f53476d, true);
        TapjoyUtil.safePut(params, "volume", y0Var.f53478f);
        TapjoyUtil.safePut(params, "brightness", y0Var.f53480h);
        TapjoyUtil.safePut(params, "battery", y0Var.f53479g);
        TapjoyUtil.safePut(params, "display_w", y0Var.f53481i);
        TapjoyUtil.safePut(params, "display_h", y0Var.f53482j);
        TapjoyUtil.safePut(params, "display_d", y0Var.f53483k);
        TapjoyUtil.safePut(params, "screen_density", y0Var.f53483k);
        z0 z0Var = y0Var.f53484l;
        z0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "country_code", z0Var.f53492a, true);
        b1 b1Var = y0Var.f53486n;
        b1Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, Constants.AMAZON_ADVERTISING_ID, b1Var.f53251e, true);
        TapjoyUtil.safePut(params, N6.H, b1Var.f53252f, true);
        TapjoyUtil.safePut(params, "os_version", b1Var.f53253g, true);
        TapjoyUtil.safePut(params, "language_code", b1Var.f53247a, true);
        TapjoyUtil.safePut(params, "theme", b1Var.f53255i, true);
        TapjoyUtil.safePut(params, "timezone", b1Var.f53254h, true);
        TapjoyUtil.safePut(params, C3411b4.i.U, b1Var.f53248b, true);
        TapjoyUtil.safePut(params, "store_view", String.valueOf(b1Var.f53249c), true);
        TapjoyUtil.safePut(params, "ad_tracking_enabled", String.valueOf(b1Var.f53250d), true);
        com.tapjoy.internal.n0 n0Var = b1Var.f53256j;
        n0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "android_id", n0Var.f53376d, true);
        TapjoyUtil.safePut(params, "device_manufacturer", n0Var.f53377e, true);
        TapjoyUtil.safePut(params, "installer", n0Var.f53374b, true);
        TapjoyUtil.safePut(params, "ad_id_check_disabled", String.valueOf(n0Var.f53381i), true);
        TapjoyUtil.safePut(params, "legacy_id_fallback_allowed", String.valueOf(n0Var.f53382j), true);
        TapjoyUtil.safePut(params, "packaged_gps_version", n0Var.f53379g, true);
        TapjoyUtil.safePut(params, "device_gps_version", n0Var.f53378f, true);
        TapjoyUtil.safePut(params, "optout_adid", String.valueOf(n0Var.f53380h), true);
        TapjoyUtil.safePut(params, "app_set_id", n0Var.f53375c, true);
        TapjoyUtil.safePut(params, "pkg_sign", n0Var.f53383k, true);
        TapjoyUtil.safePut(params, "screen_layout_size", n0Var.f53373a);
        TapjoyUtil.safePut(params, "avail_disk", n0Var.f53384l);
        TapjoyUtil.safePut(params, "total_disk", n0Var.f53385m);
        TapjoyUtil.safePut(params, "target_sdk", n0Var.f53389q);
        TapjoyUtil.safePut(params, "min_sdk", n0Var.f53388p);
        TapjoyUtil.safePut(params, "ad_unit_theme_changed", String.valueOf(n0Var.f53386n), true);
        TapjoyUtil.safePut(params, "web_theme_changed", String.valueOf(n0Var.f53387o), true);
        u0 u0Var = y0Var.f53485m;
        u0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "carrier_name", u0Var.f53429a, true);
        TapjoyUtil.safePut(params, "carrier_country_code", u0Var.f53431c, true);
        TapjoyUtil.safePut(params, "mobile_network_code", u0Var.f53433e, true);
        TapjoyUtil.safePut(params, "mobile_country_code", u0Var.f53432d, true);
        TapjoyUtil.safePut(params, "country_sim", u0Var.f53434f, true);
        TapjoyUtil.safePut(params, "timestamp", Long.valueOf(t0Var.f53420b));
        return params;
    }

    public String getConnectFlagValue(String str) {
        Hashtable hashtable = this.f53183g;
        return (hashtable == null || hashtable.get(str) == null) ? "" : this.f53183g.get(str).toString();
    }

    @Nullable
    public Context getContext() {
        if (this.f53177a == null) {
            Context context = com.tapjoy.internal.h.f53323a;
            if (context == null) {
                WeakReference weakReference = com.tapjoy.internal.h.f53325c.f53342a;
                context = (Context) (weakReference != null ? weakReference.get() : null);
            }
            this.f53177a = context;
        }
        return this.f53177a;
    }

    public String getCustomParameter() {
        return this.f53180d;
    }

    public String getHostURL() {
        return getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL);
    }

    public String getPlacementURL() {
        return getConnectFlagValue(TapjoyConnectFlag.PLACEMENT_URL);
    }

    public String getRedirectDomain() {
        return this.f53181e;
    }

    public boolean isConnected() {
        return this.f53179c;
    }

    public boolean isViewOpen() {
        TapjoyLog.d("isViewOpen: " + this.f53184h.size());
        return !this.f53184h.isEmpty();
    }

    public void release() {
        f53176j = null;
        TapjoyLog.d("Releasing core static instance.");
    }

    public void requestTapjoyConnect(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) {
        if (hashtable != null) {
            this.f53183g.putAll(hashtable);
            com.tapjoy.internal.h0 h0Var = u1.f53435c.f53436a;
            h0Var.getClass();
            HashMap map = new HashMap();
            for (Map.Entry<String, ?> entry : hashtable.entrySet()) {
                String key = (String) com.tapjoy.internal.h0.f53326f.get(entry.getKey());
                if (key == null) {
                    key = entry.getKey();
                }
                h0Var.f53328c.f53343a.remove(key);
                map.put(key, entry.getValue());
            }
            h0Var.f53329d.f53343a = map;
            h0Var.setChanged();
        }
        this.f53178b = tJConnectListener;
        try {
            a(context, str);
            a();
        } catch (TapjoyIntegrationException e10) {
            TapjoyLog.e(e10.getMessage());
            b(1, e10.getMessage());
            com.tapjoy.internal.p.f53394b.notifyObservers(Boolean.FALSE);
        } catch (TapjoyException e11) {
            TapjoyLog.e(e11.getMessage());
            b(2, e11.getMessage());
            com.tapjoy.internal.p.f53394b.notifyObservers(Boolean.FALSE);
        }
    }

    public void setConnected(boolean z10) {
        this.f53179c = z10;
    }

    public void setCustomParameter(String str) {
        this.f53180d = str;
    }

    public void viewDidClose(String str) {
        TapjoyLog.d("viewDidClose: " + str);
        this.f53184h.remove(str);
        com.tapjoy.internal.p.f53396d.notifyObservers();
    }

    public void viewWillOpen(String str) {
        TapjoyLog.d("viewWillOpen: " + str);
        this.f53184h.offer(str);
    }

    public final /* synthetic */ void b() {
        new w0().a(this.f53177a, this.f53178b);
    }

    public final void a() {
        this.f53185i.execute(new Runnable() { // from class: q5.l0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81881a.c();
            }
        });
    }

    public final /* synthetic */ void a(String str) {
        TJTracking.INSTANCE.setAppSetID(str);
        this.f53185i.execute(new Runnable() { // from class: q5.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81884a.b();
            }
        });
    }

    public final void a(Context context, String str) {
        this.f53177a = context;
        this.f53182f = context.getPackageManager();
        TJApiDecoded.INSTANCE.decode(str);
        TJTracking.INSTANCE.init();
        u1.f53435c.a();
        TJPrivacyPolicy.getInstance().a(context);
        this.f53185i.submit(new Runnable() { // from class: q5.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81872a.d();
            }
        });
        if (this.f53183g == null) {
            this.f53183g = new Hashtable();
        }
        try {
            PackageManager packageManager = this.f53182f;
            if (packageManager != null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.f53177a.getPackageName(), 128);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    for (String str2 : TapjoyConnectFlag.FLAG_ARRAY) {
                        String string = applicationInfo.metaData.getString("tapjoy." + str2);
                        if (string != null) {
                            TapjoyLog.d("Found manifest flag: " + str2 + ", " + string);
                            addConnectFlag(str2, string);
                        }
                    }
                    TapjoyLog.d("Metadata successfully loaded");
                } else {
                    TapjoyLog.d("No metadata present.");
                }
            }
        } catch (Exception e10) {
            TapjoyLog.e("Error reading manifest meta-data -- " + e10);
        }
        int identifier = this.f53177a.getResources().getIdentifier("raw/tapjoy_config", null, this.f53177a.getPackageName());
        if (identifier != 0) {
            try {
                Properties properties = new Properties();
                properties.load(this.f53177a.getResources().openRawResource(identifier));
                Enumeration enumerationKeys = properties.keys();
                while (enumerationKeys.hasMoreElements()) {
                    try {
                        String str3 = (String) enumerationKeys.nextElement();
                        addConnectFlag(str3, (String) properties.get(str3));
                    } catch (ClassCastException unused) {
                        TapjoyLog.e("Error parsing configuration properties in tapjoy_config.txt");
                    }
                }
            } catch (Exception unused2) {
            }
        }
        TJIntegrationCheck.INSTANCE.integrationCheck();
        this.f53181e = TapjoyUtil.getRedirectDomain(getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL));
        if (this.f53183g != null) {
            TapjoyLog.i("Connect Flags:");
            TapjoyLog.i("--------------------");
            for (Map.Entry entry : this.f53183g.entrySet()) {
                TapjoyLog.i("key: " + ((String) entry.getKey()) + ", value: " + Uri.encode(entry.getValue().toString()));
            }
            TapjoyLog.i("hostURL: [" + getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL) + C3411b4.j.f36702e);
            TapjoyLog.i("redirectDomain: [" + this.f53181e + C3411b4.j.f36702e);
            TapjoyLog.i("--------------------");
        }
    }
}
