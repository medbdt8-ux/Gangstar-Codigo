package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class IABJSONParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cItem f19836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cBilling f19837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ShopProfile f19838d;

    public IABJSONParser() {
        this.f19835a = "InAppBilling";
        this.f19836b = null;
        this.f19837c = null;
        this.f19838d = null;
    }

    private static void dbg_exception(Exception exc) {
    }

    public ShopProfile getShopProfile() {
        return this.f19838d;
    }

    public void parse(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONObject(str).getJSONArray("items");
            this.f19838d = new ShopProfile();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                Iterator<String> itKeys = jSONObject.keys();
                this.f19836b = new cItem();
                while (itKeys.hasNext()) {
                    String string = itKeys.next().toString();
                    if (string.equals("billing_methods")) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("billing_methods");
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                            Iterator<String> itKeys2 = jSONObject2.keys();
                            this.f19837c = new cBilling();
                            while (itKeys2.hasNext()) {
                                String string2 = itKeys2.next().toString();
                                String string3 = jSONObject2.getString(string2);
                                if (string2.equals("type")) {
                                    this.f19837c.setBillingType(string3);
                                    this.f19836b.setType_pref(string3);
                                } else {
                                    this.f19837c.addAttribute(string2, string3);
                                }
                            }
                            this.f19836b.addBilling(this.f19837c);
                        }
                    } else {
                        String string4 = jSONObject.getString(string);
                        if (string.equals("entry_id")) {
                            this.f19836b.setId(string4);
                        } else if (string.equals("item")) {
                            this.f19836b.setType(string4);
                        } else {
                            this.f19836b.addAttribute(string, string4);
                        }
                    }
                }
                this.f19838d.addItem(this.f19836b);
            }
        } catch (Exception e10) {
            dbg_exception(e10);
        }
    }

    public IABJSONParser(String str) {
        this();
        parse(str);
    }
}
