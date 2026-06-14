package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f8596a = new a("Age Restricted User", z4.f10171r);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f8597b = new a("Has User Consent", z4.f10170q);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f8598c = new a("\"Do Not Sell\"", z4.f10172s);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z4 f8600b;

        a(String str, z4 z4Var) {
            this.f8599a = str;
            this.f8600b = z4Var;
        }

        public Boolean b(Context context) {
            if (context != null) {
                return (Boolean) a5.a(this.f8600b, (Object) null, context);
            }
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Failed to get value for key: " + this.f8600b);
            return null;
        }

        public String a() {
            return this.f8599a;
        }

        public String a(Context context) {
            Boolean boolB = b(context);
            return boolB != null ? boolB.toString() : "No value set";
        }
    }

    public static a a() {
        return f8598c;
    }

    public static a b() {
        return f8597b;
    }

    public static a c() {
        return f8596a;
    }

    public static boolean a(boolean z10, Context context) {
        return a(z4.f10172s, Boolean.valueOf(z10), context);
    }

    public static boolean b(boolean z10, Context context) {
        return a(z4.f10170q, Boolean.valueOf(z10), context);
    }

    public static String a(Context context) {
        return a(f8597b, context) + a(f8598c, context);
    }

    private static boolean a(z4 z4Var, Boolean bool, Context context) {
        if (context == null) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Failed to update compliance value for key: " + z4Var);
            return false;
        }
        try {
            Boolean bool2 = (Boolean) a5.a(z4Var, (Object) null, context);
            a5.b(z4Var, bool, context);
            return bool2 == null || bool2 != bool;
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("ComplianceManager", "Unable to update compliance", th);
            com.applovin.impl.sdk.k kVar = com.applovin.impl.sdk.k.C0;
            if (kVar != null) {
                kVar.D().a("ComplianceManager", "updateCompliance", th);
            }
            return false;
        }
    }

    private static String a(a aVar, Context context) {
        return "\n" + aVar.f8599a + " - " + aVar.a(context);
    }
}
