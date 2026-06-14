package com.mbridge.msdk.config.component.info.provider.subprovider;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.ironsource.sdk.controller.f;
import com.mbridge.msdk.foundation.tools.c;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.q0;
import com.singular.sdk.internal.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f40744a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40745b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40746c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40747d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f40748e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f40749f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.config.component.info.provider.listener.a f40750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f40751h;

    public a(Context context, com.mbridge.msdk.config.component.info.provider.listener.a aVar) {
        this.f40751h = context;
        this.f40750g = aVar;
        a(context);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f40745b = com.mbridge.msdk.config.component.common.util.b.a(this.f40751h).a(f.b.f39140c, "");
        this.f40747d = com.mbridge.msdk.config.component.common.util.b.a(this.f40751h).a("isLimitAdId", -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Context context) {
        try {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                this.f40744a = advertisingIdInfo.getId();
                this.f40746c = advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0;
            } catch (Exception unused) {
                q0.d("ADIDProvider", "GET ADID FROM GOOGLE PLAY APP ERROR");
            }
        } catch (Exception unused2) {
            c.b bVarA = new com.mbridge.msdk.foundation.tools.c().a(context);
            this.f40744a = bVarA.a();
            this.f40746c = bVarA.b() ? 1 : 0;
        } catch (Throwable th) {
            q0.b("ADIDProvider", th.getMessage());
        }
        a(this.f40744a, this.f40746c);
        if (this.f40750g != null) {
            HashMap map = new HashMap();
            map.put(f.b.f39140c, this.f40744a);
            map.put("adIdB64", k0.b(this.f40744a));
            map.put("adIdLimit", String.valueOf(this.f40746c));
            this.f40750g.a(map);
        }
    }

    public Map<String, Object> a() {
        HashMap map = new HashMap();
        String str = TextUtils.isEmpty(this.f40744a) ? TextUtils.isEmpty(this.f40745b) ? "" : this.f40745b : this.f40744a;
        int i10 = this.f40746c;
        if (i10 == -1 && (i10 = this.f40747d) == -1) {
            i10 = 0;
        }
        map.put(f.b.f39140c, str);
        map.put("adIdB64", TextUtils.isEmpty(str) ? "" : k0.b(str));
        map.put("adIdLimit", String.valueOf(i10));
        map.put("amazonIdInfo", this.f40748e);
        map.put("amazonIdInfoB64", this.f40749f);
        return map;
    }

    private void a(String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f40751h == null) {
            this.f40751h = com.mbridge.msdk.foundation.controller.c.n().d();
        }
        if (str.equals(this.f40745b) && i10 == this.f40747d) {
            return;
        }
        com.mbridge.msdk.config.component.common.util.b.a(this.f40751h).b(f.b.f39140c, str);
        com.mbridge.msdk.config.component.common.util.b.a(this.f40751h).b("isLimitAdId", i10);
    }

    private void a(final Context context) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new Runnable() { // from class: com.mbridge.msdk.config.component.info.provider.subprovider.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f40763a.c();
            }
        });
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new Runnable() { // from class: com.mbridge.msdk.config.component.info.provider.subprovider.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f40764a.b(context);
            }
        });
    }

    private void b() {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                ContentResolver contentResolver = com.mbridge.msdk.foundation.controller.c.n().d().getContentResolver();
                int i10 = Settings.Secure.getInt(contentResolver, Constants.AMAZON_LIMIT_AD_TRACKING);
                String string = Settings.Secure.getString(contentResolver, Constants.AMAZON_ADVERTISING_ID);
                jSONObject.put("status", i10);
                jSONObject.put("amazonId", string);
                String string2 = jSONObject.toString();
                if (TextUtils.isEmpty(string2)) {
                    return;
                }
                this.f40748e = string2;
                this.f40749f = k0.b(string2);
                if (this.f40750g != null) {
                    HashMap map = new HashMap();
                    map.put("amazonIdInfo", this.f40748e);
                    map.put("amazonIdInfoB64", this.f40749f);
                    this.f40750g.a(map);
                    return;
                }
                return;
            } catch (Settings.SettingNotFoundException e10) {
                q0.b("ADIDProvider", e10.getMessage());
                return;
            }
        } catch (Throwable th) {
            q0.b("ADIDProvider", th.getMessage());
        }
        q0.b("ADIDProvider", th.getMessage());
    }
}
