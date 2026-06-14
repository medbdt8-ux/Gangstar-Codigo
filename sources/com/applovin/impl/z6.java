package com.applovin.impl;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.Sd;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes3.dex */
public class z6 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f10183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f10184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f10185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f10186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f10187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f10188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f10189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f10190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f10191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f10192j;

    public z6(com.applovin.impl.sdk.k kVar) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.k.o());
        this.f10184b = defaultSharedPreferences;
        this.f10183a = kVar;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.f10185c = a(z4.f10174u.a());
        this.f10186d = a(z4.f10175v.a());
        this.f10187e = h();
        this.f10188f = (String) a5.a(z4.f10177x, (Object) null, defaultSharedPreferences, false);
        this.f10189g = (String) a5.a(z4.f10178y, (Object) null, defaultSharedPreferences, false);
        this.f10190h = (String) a5.a(z4.f10179z, (Object) null, defaultSharedPreferences, false);
        this.f10191i = (String) a5.a(z4.B, (Object) null, defaultSharedPreferences, false);
        this.f10192j = (String) a5.a(z4.D, (Object) null, defaultSharedPreferences, false);
        b(this.f10189g);
    }

    private Integer h() {
        String strA = z4.f10176w.a();
        if (this.f10184b.contains(strA)) {
            Integer num = (Integer) a5.a(strA, null, Integer.class, this.f10184b, false);
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 0) {
                    return num;
                }
                this.f10183a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f10183a.O().b("TcfManager", "Integer value (" + num + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Long l10 = (Long) a5.a(strA, null, Long.class, this.f10184b, false);
            if (l10 != null) {
                if (l10.longValue() == 1 || l10.longValue() == 0) {
                    return Integer.valueOf(l10.intValue());
                }
                this.f10183a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f10183a.O().b("TcfManager", "Long value (" + l10 + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
            Boolean bool = (Boolean) a5.a(strA, null, Boolean.class, this.f10184b, false);
            if (bool != null) {
                return Integer.valueOf(bool.booleanValue() ? 1 : 0);
            }
            String str = (String) a5.a(strA, null, String.class, this.f10184b, false);
            if (str != null) {
                if ("1".equals(str) || "true".equals(str)) {
                    return 1;
                }
                if ("0".equals(str) || TJAdUnitConstants.String.FALSE.equals(str)) {
                    return 0;
                }
                this.f10183a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f10183a.O().b("TcfManager", "String value (" + str + ") for " + strA + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
        }
        return null;
    }

    public Boolean a(int i10) {
        return c7.a(i10, this.f10189g);
    }

    public boolean b() {
        return c7.a(this.f10189g);
    }

    public String c() {
        return this.f10189g;
    }

    public String d() {
        return x6.a(this.f10185c);
    }

    public Integer e() {
        return this.f10185c;
    }

    public Integer f() {
        return this.f10186d;
    }

    public Integer g() {
        return this.f10187e;
    }

    public String i() {
        return a("CMP Name", d()) + a("CMP SDK ID", this.f10185c) + a("CMP SDK Version", this.f10186d) + a(z4.f10176w.a(), this.f10187e) + a(z4.f10177x.a(), this.f10188f) + a(z4.f10178y.a(), this.f10189g);
    }

    public String j() {
        return this.f10188f;
    }

    public String k() {
        return this.f10190h;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            a();
            return;
        }
        if (str.equals(z4.f10174u.a())) {
            this.f10185c = a(str);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f10185c);
            }
            this.f10183a.Q0();
            return;
        }
        if (str.equals(z4.f10175v.a())) {
            this.f10186d = a(str);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f10186d);
                return;
            }
            return;
        }
        if (str.equals(z4.f10176w.a())) {
            this.f10187e = h();
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f10187e);
                return;
            }
            return;
        }
        if (str.equals(z4.f10177x.a())) {
            this.f10188f = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f10188f);
            }
            this.f10183a.Q0();
            return;
        }
        if (str.equals(z4.f10178y.a())) {
            this.f10189g = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f10189g);
            }
            b(this.f10189g);
            return;
        }
        if (str.equals(z4.f10179z.a())) {
            this.f10190h = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f10190h);
                return;
            }
            return;
        }
        if (str.equals(z4.A.a())) {
            String str2 = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str2);
                return;
            }
            return;
        }
        if (str.equals(z4.B.a())) {
            this.f10191i = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f10191i);
                return;
            }
            return;
        }
        if (str.equals(z4.C.a())) {
            String str3 = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str3);
                return;
            }
            return;
        }
        if (str.equals(z4.D.a())) {
            this.f10192j = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + this.f10192j);
                return;
            }
            return;
        }
        if (str.contains("IABTCF_PublisherRestrictions")) {
            String str4 = (String) a5.a(str, (Object) null, String.class, sharedPreferences);
            this.f10183a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f10183a.O().a("TcfManager", "SharedPreferences entry updated - key: " + str + ", value: " + str4);
            }
        }
    }

    private Integer a(String str) {
        if (this.f10184b.contains(str)) {
            Integer num = (Integer) a5.a(str, null, Integer.class, this.f10184b, false);
            if (num != null) {
                return num;
            }
            Long l10 = (Long) a5.a(str, null, Long.class, this.f10184b, false);
            if (l10 != null && l10.longValue() >= -2147483648L && l10.longValue() <= 2147483647L) {
                return Integer.valueOf(l10.intValue());
            }
            String str2 = (String) a5.a(str, null, String.class, this.f10184b, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.f10183a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f10183a.O().b("TcfManager", "String value (" + str2 + ") for " + str + " is not numeric - storing value as null");
                }
            }
        }
        return null;
    }

    public Boolean b(int i10) {
        String str = this.f10191i;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(c7.a(str, i10 - 1));
    }

    public Boolean c(int i10) {
        String str = this.f10192j;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(c7.a(str, i10 - 1));
    }

    public Boolean d(int i10) {
        String str = this.f10190h;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(c7.a(str, i10 - 1));
    }

    private void b(String str) {
        this.f10183a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f10183a.O().a("TcfManager", "Attempting to update consent from Additional Consent string: " + str);
        }
        Boolean boolA = c7.a(Sd.c.f35771e, str);
        if (boolA != null) {
            if (boolA.booleanValue()) {
                this.f10183a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f10183a.O().a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
                }
                p0.b(true, com.applovin.impl.sdk.k.o());
            } else {
                this.f10183a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f10183a.O().a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
                }
                p0.b(false, com.applovin.impl.sdk.k.o());
            }
            this.f10183a.Q0();
            return;
        }
        this.f10183a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f10183a.O().a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
        }
    }

    private void a() {
        this.f10185c = null;
        this.f10187e = null;
        this.f10188f = null;
        this.f10189g = null;
        this.f10190h = null;
    }

    private String a(String str, Object obj) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n");
        sb2.append(str);
        sb2.append(" - ");
        sb2.append(obj != null ? obj.toString() : "No value set");
        return sb2.toString();
    }
}
