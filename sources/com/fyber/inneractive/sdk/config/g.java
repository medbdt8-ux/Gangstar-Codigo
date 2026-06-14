package com.fyber.inneractive.sdk.config;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f15287a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f15288b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f15289c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f15290d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15291e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InneractiveAdManager.GdprConsentSource f15292f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f15293g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15294h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f15295i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f15296j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SharedPreferences f15297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SharedPreferences f15298l;

    public final boolean a(boolean z10, String str) {
        if (com.fyber.inneractive.sdk.util.o.f18820a == null) {
            return false;
        }
        f();
        SharedPreferences sharedPreferences = this.f15297k;
        if (sharedPreferences == null) {
            return false;
        }
        sharedPreferences.edit().putBoolean(str, z10).apply();
        return true;
    }

    public final void b() {
        IAlog.a("Clearing LGPD consent status", new Object[0]);
        if (com.fyber.inneractive.sdk.util.o.f18820a == null) {
            IAlog.f("clearLgpdConsentStatus was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        f();
        this.f15295i = null;
        SharedPreferences sharedPreferences = this.f15297k;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("IALgpdConsentStatus").apply();
        }
    }

    public final void c() {
        IAlog.a("Clearing CCPA Consent String", new Object[0]);
        if (com.fyber.inneractive.sdk.util.o.f18820a == null) {
            IAlog.f("clearUSPrivacyString was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        f();
        this.f15294h = null;
        SharedPreferences sharedPreferences = this.f15297k;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("IACCPAConsentData").apply();
        }
    }

    public final Boolean d() {
        if (this.f15287a == null) {
            this.f15288b = g();
        }
        if (com.fyber.inneractive.sdk.util.o.f18820a == null) {
            return null;
        }
        Boolean bool = this.f15287a;
        return bool == null ? this.f15288b : bool;
    }

    public final boolean e() {
        o oVar;
        SharedPreferences sharedPreferences;
        if (this.f15289c == null) {
            s sVar = IAConfigManager.O.f15250u;
            boolean z10 = false;
            if (sVar != null && (oVar = sVar.f15418b) != null && oVar.a("TcfPurpose1", 1, Integer.MIN_VALUE) == 1 && (sharedPreferences = this.f15298l) != null) {
                try {
                    String string = sharedPreferences.getString("IABTCF_PurposeConsents", null);
                    if (string != null && !string.isEmpty() && string.charAt(0) == '0') {
                        z10 = true;
                    }
                } catch (Exception unused) {
                    IAlog.b("%sException caught when trying to resolveIsIabGdprPurpose1Disabled from prefs", IAlog.a(this));
                }
            }
            this.f15289c = Boolean.valueOf(z10);
        }
        return this.f15289c.booleanValue();
    }

    public final void f() {
        Application application = com.fyber.inneractive.sdk.util.o.f18820a;
        if (application != null) {
            if (this.f15298l == null) {
                this.f15298l = application.getSharedPreferences(application.getPackageName() + "_preferences", 0);
            }
            if (this.f15297k == null) {
                SharedPreferences sharedPreferences = application.getSharedPreferences("IAConfigurationPreferences", 0);
                this.f15297k = sharedPreferences;
                if (sharedPreferences != null) {
                    if (sharedPreferences.contains("IAGDPRBool")) {
                        this.f15287a = Boolean.valueOf(sharedPreferences.getBoolean("IAGDPRBool", false));
                    } else {
                        this.f15288b = g();
                    }
                    if (sharedPreferences.contains("IAGdprConsentData")) {
                        this.f15290d = sharedPreferences.getString("IAGdprConsentData", null);
                    } else {
                        this.f15291e = h();
                    }
                    if (sharedPreferences.contains("IACCPAConsentData")) {
                        this.f15294h = sharedPreferences.getString("IACCPAConsentData", null);
                    }
                    if (sharedPreferences.contains("IAGdprSource")) {
                        try {
                            this.f15292f = InneractiveAdManager.GdprConsentSource.valueOf(sharedPreferences.getString("IAGdprSource", InneractiveAdManager.GdprConsentSource.Internal.toString()));
                        } catch (Exception unused) {
                            this.f15292f = InneractiveAdManager.GdprConsentSource.Internal;
                        }
                    }
                    if (sharedPreferences.contains("IALgpdConsentStatus")) {
                        this.f15295i = Boolean.valueOf(sharedPreferences.getBoolean("IALgpdConsentStatus", false));
                    }
                    if (sharedPreferences.contains("keyUserID")) {
                        this.f15293g = sharedPreferences.getString("keyUserID", null);
                    }
                }
            }
        }
    }

    public final Boolean g() {
        o oVar;
        SharedPreferences sharedPreferences;
        s sVar = IAConfigManager.O.f15250u;
        if (sVar != null && (oVar = sVar.f15418b) != null) {
            int iA = oVar.a("TcfVendorId", 262, Integer.MIN_VALUE);
            if (iA != 0 && (sharedPreferences = this.f15298l) != null) {
                try {
                    String string = sharedPreferences.getString("IABTCF_VendorConsents", null);
                    if (string == null) {
                        return null;
                    }
                    int i10 = (iA >= 0 ? iA : 262) - 1;
                    return Boolean.valueOf(string.length() > i10 && string.charAt(i10) == '1');
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public final String h() {
        SharedPreferences sharedPreferences;
        if (IAConfigManager.O.f15250u.f15418b.a("TcfVendorId", 262, Integer.MIN_VALUE) != 0 && (sharedPreferences = this.f15298l) != null && sharedPreferences.contains(AndroidTcfDataSource.TCF_TCSTRING_KEY)) {
            try {
                return this.f15298l.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, null);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean a(String str, String str2) {
        if (com.fyber.inneractive.sdk.util.o.f18820a == null) {
            return false;
        }
        f();
        if (this.f15297k == null) {
            return false;
        }
        IAlog.a("Saving %s value = %s to sharedPrefs", str, str2);
        this.f15297k.edit().putString(str, str2).apply();
        return true;
    }

    public final void a(String str) {
        if (com.fyber.inneractive.sdk.util.o.f18820a != null) {
            f();
            if (TextUtils.isEmpty(str)) {
                this.f15293g = str;
                SharedPreferences sharedPreferences = this.f15297k;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().remove("keyUserID").apply();
                    return;
                }
                return;
            }
            if (str.length() > 256) {
                str = str.substring(0, 256);
            }
            SharedPreferences sharedPreferences2 = this.f15297k;
            if (sharedPreferences2 != null) {
                this.f15293g = str;
                sharedPreferences2.edit().putString("keyUserID", str).apply();
            }
        }
    }

    public final void a() {
        IAlog.a("Clearing GDPR Consent String and status", new Object[0]);
        if (com.fyber.inneractive.sdk.util.o.f18820a == null) {
            IAlog.f("ClearGdprConsent was invoked, but the Inneractive SDK was not properly initialized, or destroyed.", new Object[0]);
            return;
        }
        f();
        this.f15287a = null;
        this.f15290d = null;
        SharedPreferences sharedPreferences = this.f15297k;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("IAGdprConsentData").remove("IAGDPRBool").remove("IAGdprSource").apply();
        }
    }
}
