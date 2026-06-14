package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.utils.StringUtils;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f7689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7690b;

    public enum a {
        UNSPECIFIED("UNSPECIFIED"),
        REGULAR("REGULAR"),
        AD_RESPONSE_JSON("AD_RESPONSE_JSON");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7695a;

        a(String str) {
            this.f7695a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f7695a;
        }
    }

    public k(String str, com.applovin.impl.sdk.k kVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Identifier is empty");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f7690b = str;
        this.f7689a = kVar;
    }

    public JSONObject a() {
        if (c() != a.AD_RESPONSE_JSON) {
            return null;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(this.f7690b.substring(d().length()), 0), "UTF-8"));
                this.f7689a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7689a.O().a("AdToken", "Decoded token into ad response: " + jSONObject);
                }
                return jSONObject;
            } catch (JSONException e10) {
                this.f7689a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7689a.O().a("AdToken", "Unable to decode token '" + this.f7690b + "' into JSON", e10);
                }
                this.f7689a.D().a("AdToken", "decodeFullAdResponseStr", e10);
                return null;
            }
        } catch (UnsupportedEncodingException e11) {
            this.f7689a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f7689a.O().a("AdToken", "Unable to process ad response from token '" + this.f7690b + "'", e11);
            }
            this.f7689a.D().a("AdToken", "decodeFullAdResponse", e11);
            return null;
        }
    }

    public String b() {
        return this.f7690b;
    }

    public a c() {
        return a(x4.f9991x0) != null ? a.REGULAR : a(x4.f9999y0) != null ? a.AD_RESPONSE_JSON : a.UNSPECIFIED;
    }

    public String d() {
        String strA = a(x4.f9991x0);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strA2 = a(x4.f9999y0);
        if (TextUtils.isEmpty(strA2)) {
            return null;
        }
        return strA2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        String str = this.f7690b;
        String str2 = ((k) obj).f7690b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        String str = this.f7690b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "AdToken{id=" + StringUtils.prefixToIndex(32, this.f7690b) + ", type=" + c() + '}';
    }

    private String a(x4 x4Var) {
        for (String str : this.f7689a.c(x4Var)) {
            if (this.f7690b.startsWith(str)) {
                return str;
            }
        }
        return null;
    }
}
