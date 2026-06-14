package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.text.Html;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
class cItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19919a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19920b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19921c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19922d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Hashtable f19923e = new Hashtable();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Hashtable f19924f = new Hashtable();

    private static String GET_STR_CONST(int i10) {
        return InAppBilling.a(0, i10);
    }

    public void addAttribute(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        if (str2.equals(GET_STR_CONST(37)) || str2.equals(GET_STR_CONST(27)) || str2.equals(GET_STR_CONST(26))) {
            str2 = Html.fromHtml(str2).toString();
        }
        this.f19923e.put(str, str2);
    }

    public void addBilling(cBilling cbilling) {
        if (cbilling != null) {
            this.f19924f.put(cbilling.getBillingType(), cbilling);
        }
    }

    public String getAttributeByName(String str) {
        return (this.f19923e.isEmpty() || !this.f19923e.containsKey(str)) ? "" : (String) this.f19923e.get(str);
    }

    public cBilling getBillingByType(String str) {
        if (this.f19924f.isEmpty()) {
            return null;
        }
        return (cBilling) this.f19924f.get(str);
    }

    public int getBillingOptsCount() {
        Hashtable hashtable = this.f19924f;
        if (hashtable == null) {
            return 0;
        }
        return hashtable.size();
    }

    public cBilling getDefaultBilling() {
        return getBillingByType(this.f19919a);
    }

    public String getId() {
        return this.f19921c;
    }

    public String getTrackingId() {
        return this.f19922d;
    }

    public String getType() {
        return this.f19920b;
    }

    public String getType_pref() {
        return this.f19919a;
    }

    public void setId(String str) {
        this.f19921c = str;
    }

    public void setTrackingId(String str) {
        this.f19922d = str;
    }

    public void setType(String str) {
        this.f19920b = str;
    }

    public void setType_pref(String str) {
        this.f19919a = str;
    }

    public String toString() {
        return new StringBuilder().toString();
    }
}
