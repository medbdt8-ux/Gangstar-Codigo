package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.text.Html;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
class cBilling {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19917a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Hashtable f19918b = new Hashtable();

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
        this.f19918b.put(str, str2);
    }

    public String getAttributeByName(String str) {
        return (this.f19918b.isEmpty() || !this.f19918b.containsKey(str)) ? "" : (String) this.f19918b.get(str);
    }

    public String getBillingType() {
        return this.f19917a;
    }

    public void setBillingType(String str) {
        this.f19917a = str;
    }

    public String toString() {
        return new StringBuilder().toString();
    }
}
