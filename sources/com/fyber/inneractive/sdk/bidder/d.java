package com.fyber.inneractive.sdk.bidder;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveUserConfig;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.z0;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public String A;
    public Boolean B;
    public String C;
    public int D;
    public InneractiveUserConfig.Gender E;
    public boolean F;
    public String G;
    public String H;
    public String I;
    public String J;
    public final boolean K;
    public Boolean L;
    public ArrayList M = new ArrayList();
    public ArrayList N = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.serverapi.c f15116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f15121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f15122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f15124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f15125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f15126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Long f15127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f15129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f15130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f15131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f15132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d0 f15133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f15134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Boolean f15135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Boolean f15136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f15137v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Boolean f15138w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Boolean f15139x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Boolean f15140y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f15141z;

    public d(com.fyber.inneractive.sdk.serverapi.c cVar) {
        String str;
        this.f15116a = cVar;
        if (TextUtils.isEmpty(this.f15117b)) {
            com.fyber.inneractive.sdk.util.r.f18827a.execute(new c(this));
        }
        StringBuilder sb2 = new StringBuilder("2.2.0-Android-8.4.0");
        if (!TextUtils.isEmpty(InneractiveAdManager.getDevPlatform())) {
            sb2.append('-');
            sb2.append(InneractiveAdManager.getDevPlatform());
        }
        this.f15118c = sb2.toString();
        this.f15119d = com.fyber.inneractive.sdk.util.o.f18820a.getPackageName();
        this.f15120e = com.fyber.inneractive.sdk.util.k.j();
        this.f15121f = com.fyber.inneractive.sdk.util.k.l();
        this.f15128m = com.fyber.inneractive.sdk.util.o.c(com.fyber.inneractive.sdk.util.o.e());
        this.f15129n = com.fyber.inneractive.sdk.util.o.c(com.fyber.inneractive.sdk.util.o.d());
        com.fyber.inneractive.sdk.serverapi.a aVar = com.fyber.inneractive.sdk.serverapi.b.f18705a;
        try {
            Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
            str = "unity3d";
        } catch (Throwable unused) {
            str = "native";
        }
        this.f15130o = !str.equals("native") ? !str.equals("unity3d") ? q.UNRECOGNIZED : q.UNITY3D : q.NATIVE;
        this.f15133r = (!com.fyber.inneractive.sdk.util.s.a() || IAConfigManager.O.f15246q) ? d0.SECURE : d0.UNSECURE;
        IAConfigManager iAConfigManager = IAConfigManager.O;
        if (TextUtils.isEmpty(iAConfigManager.f15243n)) {
            this.H = iAConfigManager.f15241l;
        } else {
            this.H = iAConfigManager.f15241l + "_" + iAConfigManager.f15243n;
        }
        this.K = InneractiveAdManager.isCurrentUserAChild();
        a();
        this.f15135t = com.fyber.inneractive.sdk.serverapi.b.g();
        this.B = com.fyber.inneractive.sdk.serverapi.b.i();
        this.f15138w = com.fyber.inneractive.sdk.serverapi.b.f();
        this.f15139x = com.fyber.inneractive.sdk.serverapi.b.l();
        this.f15140y = com.fyber.inneractive.sdk.serverapi.b.k();
    }

    public final void a() {
        this.f15116a.getClass();
        IAConfigManager iAConfigManager = IAConfigManager.O;
        this.f15122g = iAConfigManager.f15244o;
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            this.f15116a.getClass();
            this.f15123h = com.fyber.inneractive.sdk.util.k.i();
            this.f15124i = this.f15116a.a();
            String str = this.f15116a.f18710b;
            this.f15125j = str == null ? "" : str.substring(0, Math.min(3, str.length()));
            String str2 = this.f15116a.f18710b;
            this.f15126k = str2 != null ? str2.substring(Math.min(3, str2.length())) : "";
            this.f15116a.getClass();
            z0 z0VarA = z0.a();
            IAlog.a("ExchangeRequestParamsProvider: getNetwork : type: %s value: %s", z0VarA, z0VarA.b());
            this.f15132q = z0VarA.b();
            int i10 = com.fyber.inneractive.sdk.config.k.f15345a;
            String property = System.getProperty("ia.testEnvironmentConfiguration.device");
            if (TextUtils.isEmpty(property)) {
                com.fyber.inneractive.sdk.config.v vVar = com.fyber.inneractive.sdk.config.u.f15434a.f15442b;
                property = vVar != null ? vVar.f15438a : null;
            }
            this.A = property;
            this.G = iAConfigManager.f15239j.getZipCode();
        }
        this.E = iAConfigManager.f15239j.getGender();
        this.D = iAConfigManager.f15239j.getAge();
        this.f15127l = com.fyber.inneractive.sdk.serverapi.b.e();
        this.f15116a.getClass();
        ArrayList arrayList = iAConfigManager.f15245p;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f15131p = com.fyber.inneractive.sdk.util.o.a(arrayList);
        }
        this.C = com.fyber.inneractive.sdk.serverapi.b.b();
        this.f15137v = com.fyber.inneractive.sdk.serverapi.b.h().booleanValue();
        this.f15141z = com.fyber.inneractive.sdk.serverapi.b.c().intValue();
        this.F = iAConfigManager.f15240k;
        this.f15134s = com.fyber.inneractive.sdk.serverapi.b.m();
        if (TextUtils.isEmpty(iAConfigManager.f15243n)) {
            this.H = iAConfigManager.f15241l;
        } else {
            this.H = iAConfigManager.f15241l + "_" + iAConfigManager.f15243n;
        }
        this.f15136u = com.fyber.inneractive.sdk.serverapi.b.n();
        iAConfigManager.E.n();
        com.fyber.inneractive.sdk.ignite.l lVar = iAConfigManager.E.f16017p;
        this.I = lVar != null ? lVar.f82585a.i() : null;
        com.fyber.inneractive.sdk.ignite.l lVar2 = iAConfigManager.E.f16017p;
        this.J = lVar2 != null ? lVar2.f82585a.d() : null;
        this.f15116a.getClass();
        this.f15128m = com.fyber.inneractive.sdk.util.o.c(com.fyber.inneractive.sdk.util.o.e());
        this.f15116a.getClass();
        this.f15129n = com.fyber.inneractive.sdk.util.o.c(com.fyber.inneractive.sdk.util.o.d());
        this.L = com.fyber.inneractive.sdk.serverapi.b.j();
        com.fyber.inneractive.sdk.topics.b bVar = iAConfigManager.F;
        if (bVar != null && IAConfigManager.f()) {
            this.N = bVar.f18717f;
            this.M = bVar.f18716e;
        }
    }
}
