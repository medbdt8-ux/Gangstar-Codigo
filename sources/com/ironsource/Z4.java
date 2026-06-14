package com.ironsource;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class Z4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Z4 f36242h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f36243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f36244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f36245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f36246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f36248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC3805y7 f36249g;

    private Z4(Context context) {
        InterfaceC3805y7 interfaceC3805y7I = Ib.U().i();
        this.f36249g = interfaceC3805y7I;
        this.f36243a = interfaceC3805y7I.q();
        this.f36244b = interfaceC3805y7I.l();
        this.f36245c = interfaceC3805y7I.f();
        this.f36246d = interfaceC3805y7I.i();
        this.f36247e = interfaceC3805y7I.e();
        this.f36248f = interfaceC3805y7I.u(context);
    }

    public static Z4 b(Context context) {
        if (f36242h == null) {
            f36242h = new Z4(context);
        }
        return f36242h;
    }

    public static void g() {
        f36242h = null;
    }

    public int a() {
        return this.f36247e;
    }

    public String c() {
        return this.f36244b;
    }

    public String d() {
        return this.f36243a;
    }

    public String e() {
        return this.f36245c;
    }

    public String f() {
        return this.f36246d;
    }

    public float a(Context context) {
        return this.f36249g.E(context);
    }

    public String b() {
        return this.f36248f;
    }
}
