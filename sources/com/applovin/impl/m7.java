package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f7873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7875c = a(z4.f10165l);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7876d = a(z4.f10166m);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7877e = (String) a5.a(z4.f10167n, (Object) null, com.applovin.impl.sdk.k.o());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7878f = (String) a5.a(z4.f10168o, (Object) null, com.applovin.impl.sdk.k.o());

    public m7(com.applovin.impl.sdk.k kVar) {
        this.f7873a = kVar;
        a(f());
    }

    private String f() {
        if (!((Boolean) this.f7873a.a(x4.K3)).booleanValue()) {
            this.f7873a.c(z4.f10164k);
        }
        String str = (String) this.f7873a.a(z4.f10164k);
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        this.f7873a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f7873a.O().a("AppLovinSdk", "Using identifier (" + str + ") from previous session");
        }
        return str;
    }

    public String a() {
        return this.f7876d;
    }

    public String b() {
        return this.f7877e;
    }

    public String c() {
        return this.f7875c;
    }

    public String d() {
        return this.f7878f;
    }

    public String e() {
        return this.f7874b;
    }

    private String a(z4 z4Var) {
        String str = (String) a5.a(z4Var, (Object) null, com.applovin.impl.sdk.k.o());
        if (StringUtils.isValidString(str)) {
            return str;
        }
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        a5.b(z4Var, lowerCase, com.applovin.impl.sdk.k.o());
        return lowerCase;
    }

    public void b(String str) {
        this.f7877e = str;
        a5.b(z4.f10167n, str, com.applovin.impl.sdk.k.o());
    }

    public void c(String str) {
        this.f7878f = str;
        a5.b(z4.f10168o, str, com.applovin.impl.sdk.k.o());
    }

    public void a(String str) {
        if (((Boolean) this.f7873a.a(x4.K3)).booleanValue()) {
            this.f7873a.b(z4.f10164k, str);
        }
        this.f7874b = str;
        this.f7873a.t().b(str, a());
    }

    public static String a(com.applovin.impl.sdk.k kVar) {
        z4 z4Var = z4.f10169p;
        String str = (String) kVar.a(z4Var);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strValueOf = String.valueOf(((int) (Math.random() * 100.0d)) + 1);
        kVar.b(z4Var, strValueOf);
        return strValueOf;
    }
}
