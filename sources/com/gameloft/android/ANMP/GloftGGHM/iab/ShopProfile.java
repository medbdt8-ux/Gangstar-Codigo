package com.gameloft.android.ANMP.GloftGGHM.iab;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public class ShopProfile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19900a = "InAppBilling";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Hashtable f19901b = new Hashtable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Hashtable f19902c = new Hashtable();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19903d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19904e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19905f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19906g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f19907h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f19908i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f19909j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f19910k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f19911l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f19912m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f19913n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f19914o = "";

    private static String GET_STR_CONST(int i10) {
        return InAppBilling.a(0, i10);
    }

    public void addItem(cItem citem) {
        if (citem != null) {
            String type = citem.getType();
            if (this.f19901b.containsKey(type)) {
                ((ArrayList) this.f19901b.get(type)).add(citem);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(citem);
                this.f19901b.put(type, arrayList);
            }
            this.f19902c.put(citem.getId(), citem);
        }
    }

    public String getCountryId() {
        return this.f19903d;
    }

    public String getCountryValue() {
        return this.f19904e;
    }

    public cItem getItemById(String str) {
        if (this.f19902c.containsKey(str)) {
            return (cItem) this.f19902c.get(str);
        }
        return null;
    }

    public String getItemIdByUID(String str) {
        if (str == null) {
            return null;
        }
        Enumeration enumerationKeys = this.f19902c.keys();
        while (enumerationKeys.hasMoreElements()) {
            cItem citem = (cItem) this.f19902c.get(enumerationKeys.nextElement());
            if (str.equals(citem.getBillingByType(GET_STR_CONST(45)).getAttributeByName(GET_STR_CONST(29)))) {
                return citem.getId();
            }
        }
        return null;
    }

    public ArrayList<cItem> getItemList(String str) {
        if (str.equals("")) {
            return getItemList();
        }
        if (this.f19901b.containsKey(str)) {
            return (ArrayList) this.f19901b.get(str);
        }
        return null;
    }

    public String getLangValue() {
        return this.f19911l;
    }

    public String getOperatorId() {
        return this.f19905f;
    }

    public String getOperatorValue() {
        return this.f19906g;
    }

    public String getProductId() {
        return this.f19907h;
    }

    public String getProductValue() {
        return this.f19908i;
    }

    public String getPromoDescription() {
        return this.f19912m;
    }

    public String getPromoEndTime() {
        return this.f19913n;
    }

    public String getPromoServerTime() {
        return this.f19914o;
    }

    public int getTotalItems() {
        Hashtable hashtable = this.f19902c;
        if (hashtable != null) {
            return hashtable.size();
        }
        return 0;
    }

    public void replaceItemAtributeValue(String str, String str2, String str3) {
        ((cItem) this.f19902c.get(str)).addAttribute(str2, str3);
    }

    public void setCountryId(String str) {
        this.f19903d = str;
    }

    public void setCountryValue(String str) {
        this.f19904e = str;
    }

    public void setLangId(String str) {
        this.f19910k = str;
    }

    public void setLangValue(String str) {
        this.f19911l = str;
    }

    public void setOperatorId(String str) {
        this.f19905f = str;
    }

    public void setOperatorValue(String str) {
        this.f19906g = str;
    }

    public void setPlatformId(String str) {
        this.f19909j = str;
    }

    public void setProductId(String str) {
        this.f19907h = str;
    }

    public void setProductValue(String str) {
        this.f19908i = str;
    }

    public void setPromoDescription(String str) {
        this.f19912m = str;
    }

    public void setPromoEndTime(String str) {
        this.f19913n = str;
    }

    public void setPromoServerTime(String str) {
        this.f19914o = str;
    }

    public String toString() {
        return new StringBuilder().toString();
    }

    public ArrayList<cItem> getItemList() {
        Hashtable hashtable = this.f19902c;
        if (hashtable == null || hashtable.size() <= 0) {
            return null;
        }
        ArrayList<cItem> arrayList = new ArrayList<>();
        Enumeration enumerationKeys = this.f19901b.keys();
        while (enumerationKeys.hasMoreElements()) {
            arrayList.addAll((Collection) this.f19901b.get((String) enumerationKeys.nextElement()));
        }
        return arrayList;
    }
}
