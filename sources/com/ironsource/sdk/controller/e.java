package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.ironsource.C3411b4;
import com.ironsource.C3462e4;
import com.ironsource.C3497g5;
import com.ironsource.C3588lc;
import com.ironsource.C3633o4;
import com.ironsource.C3671q8;
import com.ironsource.C3680r1;
import com.ironsource.C3687r8;
import com.ironsource.C3704s8;
import com.ironsource.C3785x4;
import com.ironsource.C3789x8;
import com.ironsource.C3802y4;
import com.ironsource.C3806y8;
import com.ironsource.D5;
import com.ironsource.EnumC3396a7;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3717t4;
import com.ironsource.InterfaceC3734u4;
import com.ironsource.InterfaceC3751v4;
import com.ironsource.Kb;
import com.ironsource.L;
import com.ironsource.Lb;
import com.ironsource.Q3;
import com.ironsource.S7;
import com.ironsource.V4;
import com.ironsource.W4;
import com.ironsource.W5;
import com.ironsource.X5;
import com.ironsource.Xd;
import com.ironsource.Y6;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.yg;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class e implements com.ironsource.sdk.controller.c, com.ironsource.sdk.controller.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.ironsource.sdk.controller.l f39070b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CountDownTimer f39072d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final S7 f39075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final yg f39076h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C3588lc f39079k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39069a = e.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C3671q8.b f39071c = C3671q8.b.None;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Q3 f39073e = new Q3("NativeCommandExecutor");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Q3 f39074f = new Q3("ControllerCommandsExecutor");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, l.a> f39077i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<String, l.b> f39078j = new HashMap();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f39080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39081b;

        a(JSONObject jSONObject, InterfaceC3734u4 interfaceC3734u4) {
            this.f39080a = jSONObject;
            this.f39081b = interfaceC3734u4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39080a, this.f39081b);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V4 f39083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f39084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39085c;

        b(V4 v42, Map map, InterfaceC3734u4 interfaceC3734u4) {
            this.f39083a = v42;
            this.f39084b = map;
            this.f39085c = interfaceC3734u4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39083a, this.f39084b, this.f39085c);
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ V4 f39089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3717t4 f39090d;

        c(String str, String str2, V4 v42, InterfaceC3717t4 interfaceC3717t4) {
            this.f39087a = str;
            this.f39088b = str2;
            this.f39089c = v42;
            this.f39090d = interfaceC3717t4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39087a, this.f39088b, this.f39089c, this.f39090d);
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f39092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3717t4 f39093b;

        d(JSONObject jSONObject, InterfaceC3717t4 interfaceC3717t4) {
            this.f39092a = jSONObject;
            this.f39093b = interfaceC3717t4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39092a, this.f39093b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$e, reason: collision with other inner class name */
    class RunnableC0458e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V4 f39095a;

        RunnableC0458e(V4 v42) {
            this.f39095a = v42;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39095a);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V4 f39097a;

        f(V4 v42) {
            this.f39097a = v42;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.b(this.f39097a);
            }
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V4 f39099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f39100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3717t4 f39101c;

        g(V4 v42, Map map, InterfaceC3717t4 interfaceC3717t4) {
            this.f39099a = v42;
            this.f39100b = map;
            this.f39101c = interfaceC3717t4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39099a, this.f39100b, this.f39101c);
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l.a f39103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f.c f39104b;

        h(l.a aVar, f.c cVar) {
            this.f39103a = aVar;
            this.f39104b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            if (eVar.f39070b != null) {
                if (this.f39103a != null) {
                    eVar.f39077i.put(this.f39104b.f(), this.f39103a);
                }
                e.this.f39070b.a(this.f39104b, this.f39103a);
            }
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f39106a;

        i(JSONObject jSONObject) {
            this.f39106a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.b(this.f39106a);
            }
        }
    }

    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a();
                e.this.f39070b = null;
            }
        }
    }

    class k extends CountDownTimer {
        k(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(e.this.f39069a, "Global Controller Timer Finish");
            e.this.d(C3411b4.c.f36560k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            Logger.i(e.this.f39069a, "Global Controller Timer Tick " + j10);
        }
    }

    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.d();
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39112b;

        m(String str, String str2) {
            this.f39111a = str;
            this.f39112b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e eVar = e.this;
                eVar.f39070b = eVar.b(eVar.f39076h.b(), e.this.f39076h.d(), e.this.f39076h.f(), e.this.f39076h.e(), e.this.f39076h.g(), e.this.f39076h.c(), this.f39111a, this.f39112b);
                e.this.f39070b.b();
            } catch (Throwable th) {
                C3633o4.d().a(th);
                e.this.d(Log.getStackTraceString(th));
            }
        }
    }

    class n extends CountDownTimer {
        n(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(e.this.f39069a, "Recovered Controller | Global Controller Timer Finish");
            e.this.d(C3411b4.c.f36560k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            Logger.i(e.this.f39069a, "Recovered Controller | Global Controller Timer Tick " + j10);
        }
    }

    class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ V4 f39117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3751v4 f39118d;

        o(String str, String str2, V4 v42, InterfaceC3751v4 interfaceC3751v4) {
            this.f39115a = str;
            this.f39116b = str2;
            this.f39117c = v42;
            this.f39118d = interfaceC3751v4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39115a, this.f39116b, this.f39117c, this.f39118d);
            }
        }
    }

    class p implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f39120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3751v4 f39121b;

        p(JSONObject jSONObject, InterfaceC3751v4 interfaceC3751v4) {
            this.f39120a = jSONObject;
            this.f39121b = interfaceC3751v4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39120a, this.f39121b);
            }
        }
    }

    class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ V4 f39125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39126d;

        q(String str, String str2, V4 v42, InterfaceC3734u4 interfaceC3734u4) {
            this.f39123a = str;
            this.f39124b = str2;
            this.f39125c = v42;
            this.f39126d = interfaceC3734u4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39123a, this.f39124b, this.f39125c, this.f39126d);
            }
        }
    }

    class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f39128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39129b;

        r(String str, InterfaceC3734u4 interfaceC3734u4) {
            this.f39128a = str;
            this.f39129b = interfaceC3734u4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.a(this.f39128a, this.f39129b);
            }
        }
    }

    class s implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ V4 f39131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f39132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3734u4 f39133c;

        s(V4 v42, Map map, InterfaceC3734u4 interfaceC3734u4) {
            this.f39131a = v42;
            this.f39132b = map;
            this.f39133c = interfaceC3734u4;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3789x8.a(Xd.f36090j, new C3704s8().a(D5.f34589v, this.f39131a.f()).a(D5.f34590w, C3806y8.a(this.f39131a, C3671q8.e.Interstitial)).a(D5.f34591x, Boolean.valueOf(C3806y8.a(this.f39131a))).a(D5.I, Long.valueOf(L.f35233a.b(this.f39131a.h()))).a());
            com.ironsource.sdk.controller.l lVar = e.this.f39070b;
            if (lVar != null) {
                lVar.b(this.f39131a, this.f39132b, this.f39133c);
            }
        }
    }

    public e(Context context, C3462e4 c3462e4, W4 w42, S7 s72, int i10, JSONObject jSONObject, String str, String str2, C3588lc c3588lc) {
        this.f39079k = c3588lc;
        this.f39075g = s72;
        String networkStorageDir = IronSourceStorageUtils.getNetworkStorageDir(context);
        C3497g5 c3497g5A = C3497g5.a(networkStorageDir, s72, jSONObject);
        this.f39076h = new yg(context, c3462e4, w42, i10, c3497g5A, networkStorageDir);
        a(context, c3462e4, w42, i10, c3497g5A, networkStorageDir, str, str2);
    }

    private void l() {
        Logger.i(this.f39069a, "handleReadyState");
        this.f39071c = C3671q8.b.Ready;
        CountDownTimer countDownTimer = this.f39072d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        n();
        this.f39074f.c();
        this.f39074f.a();
        com.ironsource.sdk.controller.l lVar = this.f39070b;
        if (lVar != null) {
            lVar.f();
        }
    }

    private boolean m() {
        return C3671q8.b.Ready.equals(this.f39071c);
    }

    private void n() {
        this.f39076h.a(true);
        com.ironsource.sdk.controller.l lVar = this.f39070b;
        if (lVar != null) {
            lVar.a(this.f39076h.i());
        }
    }

    public com.ironsource.sdk.controller.l k() {
        return this.f39070b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Context context, C3462e4 c3462e4, W4 w42, int i10, C3497g5 c3497g5, String str, String str2, String str3) {
        try {
            v vVarB = b(context, c3462e4, w42, i10, c3497g5, str, str2, str3);
            this.f39070b = vVarB;
            vVarB.b();
        } catch (Throwable th) {
            C3633o4.d().a(th);
            d(Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        C3789x8.a(Xd.f36084d, new C3704s8().a(D5.A, str).a());
        this.f39071c = C3671q8.b.Loading;
        this.f39070b = new com.ironsource.sdk.controller.n(str, this.f39075g);
        this.f39073e.c();
        this.f39073e.a();
        S7 s72 = this.f39075g;
        if (s72 != null) {
            s72.c(new l());
        }
    }

    private void e(String str) {
        IronSourceNetwork.updateInitFailed(new C3687r8(1001, str));
    }

    private l.a i() {
        return new l.a() { // from class: com.ironsource.sdk.controller.z
            @Override // com.ironsource.sdk.controller.l.a
            public final void a(f.a aVar) {
                this.f39424a.a(aVar);
            }
        };
    }

    private l.b j() {
        return new l.b() { // from class: com.ironsource.sdk.controller.a0
            @Override // com.ironsource.sdk.controller.l.b
            public final void a(Kb kb2) {
                this.f39032a.a(kb2);
            }
        };
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.l
    public void b() {
    }

    @Override // com.ironsource.sdk.controller.l
    @Deprecated
    public void f() {
    }

    @Override // com.ironsource.sdk.controller.l
    public void g() {
        com.ironsource.sdk.controller.l lVar;
        if (!m() || (lVar = this.f39070b) == null) {
            return;
        }
        lVar.g();
    }

    @Override // com.ironsource.sdk.controller.l
    public C3671q8.c h() {
        com.ironsource.sdk.controller.l lVar = this.f39070b;
        return lVar != null ? lVar.h() : C3671q8.c.None;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(f.a aVar) {
        l.a aVarRemove = this.f39077i.remove(aVar.c());
        if (aVarRemove != null) {
            aVarRemove.a(aVar);
        }
    }

    private void b(Runnable runnable) {
        a(runnable, 0L);
    }

    @Override // com.ironsource.sdk.controller.l
    public void e() {
        com.ironsource.sdk.controller.l lVar;
        if (!m() || (lVar = this.f39070b) == null) {
            return;
        }
        lVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public v b(Context context, C3462e4 c3462e4, W4 w42, int i10, C3497g5 c3497g5, String str, String str2, String str3) throws Throwable {
        C3789x8.a(Xd.f36083c);
        v vVar = new v(context, w42, c3462e4, this, this.f39075g, i10, c3497g5, str, i(), j(), str2, str3);
        X5 x52 = new X5(context, c3497g5, new W5(this.f39075g.a()), new Lb(c3497g5.a()));
        vVar.a(new u(context));
        vVar.a(new com.ironsource.sdk.controller.o(context));
        vVar.a(new com.ironsource.sdk.controller.q(context));
        vVar.a(new com.ironsource.sdk.controller.i(context));
        vVar.a(new com.ironsource.sdk.controller.a(context));
        vVar.a(new com.ironsource.sdk.controller.j(c3497g5.a(), x52));
        vVar.a(new C3680r1());
        vVar.a(new C3802y4(context, new C3785x4()));
        return vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Kb kb2) {
        l.b bVar = this.f39078j.get(kb2.d());
        if (bVar != null) {
            bVar.a(kb2);
        }
    }

    @Override // com.ironsource.sdk.controller.c
    public void c() {
        Logger.i(this.f39069a, "handleControllerLoaded");
        this.f39071c = C3671q8.b.Loaded;
        this.f39073e.c();
        this.f39073e.a();
    }

    private void a(Runnable runnable, long j10) {
        S7 s72 = this.f39075g;
        if (s72 != null) {
            s72.d(runnable, j10);
        } else {
            Logger.e(this.f39069a, "mThreadManager = null");
        }
    }

    private void a(final Context context, final C3462e4 c3462e4, final W4 w42, final int i10, final C3497g5 c3497g5, final String str, final String str2, final String str3) {
        int iG = Ib.U().g().g();
        if (iG > 0) {
            C3789x8.a(Xd.B, new C3704s8().a(D5.f34592y, String.valueOf(iG)).a());
        }
        a(new Runnable() { // from class: com.ironsource.sdk.controller.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f39035a.c(context, c3462e4, w42, i10, c3497g5, str, str2, str3);
            }
        }, iG);
        this.f39072d = new k(200000L, 1000L).start();
    }

    @Override // com.ironsource.sdk.controller.c
    public void c(String str) {
        Logger.i(this.f39069a, "handleControllerFailed ");
        C3704s8 c3704s8 = new C3704s8();
        c3704s8.a(D5.A, str);
        c3704s8.a(D5.f34592y, String.valueOf(this.f39076h.l()));
        C3789x8.a(Xd.f36095o, c3704s8.a());
        this.f39076h.a(false);
        e(str);
        if (this.f39072d != null) {
            Logger.i(this.f39069a, "cancel timer mControllerReadyTimer");
            this.f39072d.cancel();
        }
        d(str);
    }

    @Override // com.ironsource.sdk.controller.c
    public void d() {
        Logger.i(this.f39069a, "handleControllerReady ");
        this.f39079k.a(h());
        if (C3671q8.c.Web.equals(h())) {
            C3789x8.a(Xd.f36085e, new C3704s8().a(D5.f34592y, String.valueOf(this.f39076h.l())).a());
            IronSourceNetwork.updateInitSucceeded();
        }
        l();
    }

    public void a(Runnable runnable) {
        this.f39073e.a(runnable);
    }

    @Override // com.ironsource.InterfaceC3431c7
    public void a(@NotNull Y6 y62) {
        EnumC3396a7 enumC3396a7B = y62.b();
        if (enumC3396a7B == EnumC3396a7.SendEvent) {
            C3789x8.a(Xd.A, new C3704s8().a(D5.f34592y, y62.a() + " : strategy: " + enumC3396a7B).a());
            return;
        }
        if (enumC3396a7B == EnumC3396a7.NativeController) {
            com.ironsource.sdk.controller.n nVar = new com.ironsource.sdk.controller.n(y62.a(), this.f39075g);
            this.f39070b = nVar;
            this.f39079k.a(nVar.h());
            C3789x8.a(Xd.f36084d, new C3704s8().a(D5.A, y62.a() + " : strategy: " + enumC3396a7B).a());
            C3789x8.a(Xd.A, new C3704s8().a(D5.f34592y, y62.a() + " : strategy: " + enumC3396a7B).a());
        }
    }

    @Override // com.ironsource.sdk.controller.c
    public void b(String str) {
        C3789x8.a(Xd.f36105y, new C3704s8().a(D5.f34592y, str).a());
        CountDownTimer countDownTimer = this.f39072d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        d(str);
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(V4 v42, Map<String, String> map, InterfaceC3734u4 interfaceC3734u4) {
        this.f39074f.a(new s(v42, map, interfaceC3734u4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(V4 v42) {
        this.f39074f.a(new f(v42));
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(JSONObject jSONObject) {
        this.f39074f.a(new i(jSONObject));
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(Context context) {
        com.ironsource.sdk.controller.l lVar;
        if (!m() || (lVar = this.f39070b) == null) {
            return;
        }
        lVar.b(context);
    }

    private void a(C3671q8.e eVar, V4 v42, String str, String str2) {
        Logger.i(this.f39069a, "recoverWebController for product: " + eVar.toString());
        C3704s8 c3704s8 = new C3704s8();
        c3704s8.a(D5.f34590w, eVar.toString());
        c3704s8.a(D5.f34589v, v42.f());
        C3789x8.a(Xd.f36082b, c3704s8.a());
        this.f39076h.n();
        a();
        b(new m(str, str2));
        this.f39072d = new n(200000L, 1000L).start();
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3751v4 interfaceC3751v4) {
        if (this.f39076h.a(h(), this.f39071c)) {
            a(C3671q8.e.RewardedVideo, v42, str, str2);
        }
        this.f39074f.a(new o(str, str2, v42, interfaceC3751v4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3751v4 interfaceC3751v4) {
        this.f39074f.a(new p(jSONObject, interfaceC3751v4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3734u4 interfaceC3734u4) {
        if (this.f39076h.a(h(), this.f39071c)) {
            a(C3671q8.e.Interstitial, v42, str, str2);
        }
        this.f39074f.a(new q(str, str2, v42, interfaceC3734u4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, InterfaceC3734u4 interfaceC3734u4) {
        Logger.i(this.f39069a, "load interstitial");
        this.f39074f.a(new r(str, interfaceC3734u4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3734u4 interfaceC3734u4) {
        this.f39074f.a(new a(jSONObject, interfaceC3734u4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42, Map<String, String> map, InterfaceC3734u4 interfaceC3734u4) {
        this.f39074f.a(new b(v42, map, interfaceC3734u4));
    }

    @Override // com.ironsource.sdk.controller.l
    public boolean a(String str) {
        if (this.f39070b == null || !m()) {
            return false;
        }
        return this.f39070b.a(str);
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3717t4 interfaceC3717t4) {
        if (this.f39076h.a(h(), this.f39071c)) {
            a(C3671q8.e.Banner, v42, str, str2);
        }
        this.f39074f.a(new c(str, str2, v42, interfaceC3717t4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3717t4 interfaceC3717t4) {
        this.f39074f.a(new d(jSONObject, interfaceC3717t4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42) {
        this.f39074f.a(new RunnableC0458e(v42));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42, Map<String, String> map, InterfaceC3717t4 interfaceC3717t4) {
        this.f39074f.a(new g(v42, map, interfaceC3717t4));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(f.c cVar, @Nullable l.a aVar) {
        this.f39074f.a(new h(aVar, cVar));
    }

    public void a(String str, l.b bVar) {
        this.f39078j.put(str, bVar);
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Context context) {
        com.ironsource.sdk.controller.l lVar;
        if (!m() || (lVar = this.f39070b) == null) {
            return;
        }
        lVar.a(context);
    }

    @Override // com.ironsource.sdk.controller.l
    public void a() {
        Logger.i(this.f39069a, "destroy controller");
        CountDownTimer countDownTimer = this.f39072d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        Q3 q32 = this.f39074f;
        if (q32 != null) {
            q32.b();
        }
        this.f39072d = null;
        b(new j());
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Activity activity) {
        this.f39070b.a(activity);
    }
}
