package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h6 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AppLovinAdLoadListener f7522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f7523h;

    private static final class a extends s7 {
        a(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
            super(jSONObject, jSONObject2, kVar);
        }

        void a(p8 p8Var) {
            if (p8Var == null) {
                throw new IllegalArgumentException("No aggregated vast response specified");
            }
            this.f8949b.add(p8Var);
        }
    }

    private static final class b extends h6 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f7524i;

        b(String str, s7 s7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
            super(s7Var, appLovinAdLoadListener, kVar);
            this.f7524i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            p8 p8VarB = b(this.f7524i);
            if (p8VarB != null) {
                a(p8VarB);
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Unable to process XML: " + this.f7524i);
            }
            c(this.f7524i);
            a(t7.XML_PARSING);
        }
    }

    private static final class c extends h6 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final JSONObject f7525i;

        c(s7 s7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
            super(s7Var, appLovinAdLoadListener, kVar);
            this.f7525i = s7Var.b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Processing SDK JSON response...");
            }
            String string = JsonUtils.getString(this.f7525i, "xml", null);
            if (!StringUtils.isValidString(string)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.b(this.f7609b, "No VAST response received.");
                }
                a(t7.NO_WRAPPER_RESPONSE);
                return;
            }
            if (string.length() >= ((Integer) this.f7608a.a(x4.P4)).intValue()) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.b(this.f7609b, "VAST response is over max length");
                }
                a(t7.XML_PARSING);
                return;
            }
            p8 p8VarB = b(string);
            if (p8VarB != null) {
                a(p8VarB);
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Unable to process XML: " + string);
            }
            c(string);
            a(t7.XML_PARSING);
        }
    }

    private static final class d extends h6 {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final p8 f7526i;

        d(p8 p8Var, s7 s7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
            super(s7Var, appLovinAdLoadListener, kVar);
            if (p8Var == null) {
                throw new IllegalArgumentException("No response specified.");
            }
            if (s7Var == null) {
                throw new IllegalArgumentException("No context specified.");
            }
            if (appLovinAdLoadListener == null) {
                throw new IllegalArgumentException("No callback specified.");
            }
            this.f7526i = p8Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Processing VAST Wrapper response...");
            }
            a(this.f7526i);
        }
    }

    h6(s7 s7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskProcessVastResponse", kVar);
        if (s7Var == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        this.f7522g = appLovinAdLoadListener;
        this.f7523h = (a) s7Var;
    }

    public static h6 a(JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        return new c(new a(jSONObject, jSONObject2, kVar), appLovinAdLoadListener, kVar);
    }

    protected p8 b(String str) {
        try {
            return q8.a(str, this.f7608a);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Failed to process VAST response", th);
            }
            a(t7.XML_PARSING);
            this.f7608a.D().a(this.f7609b, th);
            return null;
        }
    }

    protected void c(String str) {
        if (str == null) {
            return;
        }
        Iterator<String> it = StringUtils.getRegexMatches(StringUtils.match(str, (String) this.f7608a.a(x4.f9872i5)), 1).iterator();
        while (it.hasNext()) {
            p8 p8VarB = b("<VAST>" + it.next() + "</VAST>");
            if (p8VarB != null) {
                this.f7523h.a(p8VarB);
            }
        }
    }

    public static h6 a(String str, JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        return new b(str, new a(jSONObject, jSONObject2, kVar), appLovinAdLoadListener, kVar);
    }

    public static h6 a(p8 p8Var, s7 s7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        return new d(p8Var, s7Var, appLovinAdLoadListener, kVar);
    }

    void a(p8 p8Var) {
        int iD = this.f7523h.d();
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Finished parsing XML at depth " + iD);
        }
        this.f7523h.a(p8Var);
        if (a8.b(p8Var)) {
            int iIntValue = ((Integer) this.f7608a.a(x4.Q4)).intValue();
            if (iD < iIntValue) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7610c.a(this.f7609b, "VAST response is wrapper. Resolving...");
                }
                this.f7608a.q0().a(new p6(this.f7523h, this.f7522g, this.f7608a));
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.b(this.f7609b, "Reached beyond max wrapper depth of " + iIntValue);
            }
            a(t7.WRAPPER_LIMIT_REACHED);
            return;
        }
        if (a8.a(p8Var)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "VAST response is inline. Rendering ad...");
            }
            this.f7608a.q0().a(new k6(this.f7523h, this.f7522g, this.f7608a));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.b(this.f7609b, "VAST response is an error");
        }
        a(t7.NO_WRAPPER_RESPONSE);
    }

    void a(t7 t7Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.b(this.f7609b, "Failed to process VAST response due to VAST error code " + t7Var);
        }
        a8.a(this.f7523h, this.f7522g, t7Var, -6, this.f7608a);
    }
}
