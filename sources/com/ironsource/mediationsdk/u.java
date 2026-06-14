package com.ironsource.mediationsdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Handler;
import com.ironsource.A5;
import com.ironsource.C3633o4;
import com.ironsource.C3744ue;
import com.ironsource.C3816z1;
import com.ironsource.C3820z5;
import com.ironsource.Ee;
import com.ironsource.EnumC3727te;
import com.ironsource.Ib;
import com.ironsource.Ic;
import com.ironsource.Ie;
import com.ironsource.InterfaceC3583l7;
import com.ironsource.InterfaceC3827zc;
import com.ironsource.J1;
import com.ironsource.U9;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.r;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class u implements InterfaceC3827zc {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static u f38299z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Ie f38300a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private NetworkStateReceiver f38315p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CountDownTimer f38316q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f38319t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Ee f38320u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f38322w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38301b = e.f38339f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3583l7 f38302c = Ib.U().k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f38303d = "appKey";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f38304e = getClass().getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f38311l = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f38313n = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<Ic> f38317r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f38318s = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private f f38324y = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Handler f38312m = IronSourceThreadManager.INSTANCE.getInitHandler();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38305f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38306g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38307h = 62;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38308i = 12;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38309j = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AtomicBoolean f38314o = new AtomicBoolean(true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38310k = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f38321v = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private U9 f38323x = new U9();

    class a extends f {
        a() {
            super();
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x02a7 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:2:0x0000, B:4:0x0010, B:7:0x0023, B:9:0x002f, B:10:0x003e, B:12:0x0082, B:14:0x0095, B:16:0x00d2, B:17:0x00fb, B:19:0x012b, B:21:0x0131, B:22:0x0158, B:24:0x0183, B:26:0x018d, B:27:0x019a, B:28:0x01ae, B:30:0x01b4, B:31:0x01ce, B:33:0x01ee, B:68:0x02f6, B:34:0x0213, B:36:0x021b, B:37:0x022d, B:39:0x0233, B:40:0x023f, B:42:0x0246, B:43:0x0251, B:45:0x0257, B:46:0x0261, B:48:0x0265, B:50:0x0271, B:52:0x028e, B:53:0x0297, B:55:0x029b, B:67:0x02ec, B:57:0x02a7, B:59:0x02af, B:61:0x02ba, B:62:0x02be, B:63:0x02c8, B:65:0x02ce, B:66:0x02da), top: B:72:0x0000 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 781
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.u.a.run():void");
        }
    }

    class b implements Runnable {

        class a extends CountDownTimer {
            a(long j10, long j11) {
                super(j10, j11);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                u uVar = u.this;
                if (uVar.f38311l) {
                    return;
                }
                uVar.f38311l = true;
                Iterator it = uVar.f38317r.iterator();
                while (it.hasNext()) {
                    ((Ic) it.next()).h("noInternetConnection");
                }
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No internet connection", 1);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j10) {
                if (j10 <= 45000) {
                    u uVar = u.this;
                    uVar.f38321v = true;
                    Iterator it = uVar.f38317r.iterator();
                    while (it.hasNext()) {
                        ((Ic) it.next()).a();
                    }
                }
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.f38316q = new a(60000L, 15000L).start();
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f38328a;

        static {
            int[] iArr = new int[d.values().length];
            f38328a = iArr;
            try {
                iArr[d.INIT_IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38328a[d.INIT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38328a[d.INITIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    enum d {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_FAILED,
        INITIATED
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static int f38334a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static int f38335b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static int f38336c = 2;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static int f38337d = 3;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static int f38338e = 4;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static int f38339f = 5;
    }

    abstract class f implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f38341b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f38340a = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected r.b f38342c = new a();

        class a implements r.b {
            a() {
            }

            @Override // com.ironsource.mediationsdk.r.b
            public void a(String str) {
                f fVar = f.this;
                fVar.f38340a = false;
                fVar.f38341b = str;
            }
        }

        f() {
        }
    }

    private u() {
    }

    public static synchronized u c() {
        try {
            if (f38299z == null) {
                f38299z = new u();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f38299z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (Ib.U().g().f()) {
            Ib.U().q().a(new C3820z5(A5.EP_CONFIG_RECEIVED, (JSONObject) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        return this.f38310k;
    }

    public void a(Context context, Ee ee) {
        this.f38323x.i(ee.g().h());
        this.f38323x.c(ee.g().d());
        C3816z1 c3816z1B = ee.c().b();
        this.f38323x.a(c3816z1B.a());
        this.f38323x.d(c3816z1B.c().b());
        this.f38323x.b(c3816z1B.k().b());
        this.f38323x.a(Boolean.valueOf(IronSourceUtils.c(context)));
        J1 j1F = ee.c().b().f();
        this.f38323x.b(j1F.b());
        Ib.O().o().a(j1F.c());
    }

    public int b() {
        return this.f38301b;
    }

    public synchronized boolean d() {
        return this.f38321v;
    }

    void f() {
        b(d.INIT_FAILED);
    }

    public synchronized void g() {
        int iA = a(a());
        this.f38301b = iA;
        this.f38323x.c(iA);
    }

    public synchronized void b(d dVar) {
        IronLog.INTERNAL.verbose("old status: " + a() + ", new status: " + dVar + ")");
        C3744ue.f39589a.a(EnumC3727te.values()[dVar.ordinal()]);
    }

    private static int a(d dVar) {
        int i10 = c.f38328a[dVar.ordinal()];
        if (i10 == 1) {
            return e.f38337d;
        }
        if (i10 == 2) {
            return e.f38338e;
        }
        if (i10 != 3) {
            return e.f38334a;
        }
        return e.f38335b;
    }

    public synchronized void a(Context context, String str, String str2, IronSource.a... aVarArr) {
        try {
            try {
                AtomicBoolean atomicBoolean = this.f38314o;
                if (atomicBoolean != null && atomicBoolean.compareAndSet(true, false)) {
                    b(d.INIT_IN_PROGRESS);
                    this.f38318s = str2;
                    this.f38319t = str;
                    if (IronSourceUtils.g(context)) {
                        this.f38312m.post(this.f38324y);
                    } else {
                        this.f38313n = true;
                        if (this.f38315p == null) {
                            this.f38315p = new NetworkStateReceiver(context, this);
                        }
                        context.registerReceiver(this.f38315p, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b());
                    }
                } else {
                    IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, this.f38304e + ": Multiple calls to init are not allowed", 2);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ironsource.InterfaceC3827zc
    public void a(boolean z10) {
        if (this.f38313n && z10) {
            CountDownTimer countDownTimer = this.f38316q;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f38313n = false;
            this.f38310k = true;
            Ib.U().q().a(new C3820z5(A5.INIT_AFTER_REACHABILITY_CHANGE, IronSourceUtils.b(false)));
            this.f38312m.post(this.f38324y);
        }
    }

    public synchronized d a() {
        return d.values()[C3744ue.f39589a.a().ordinal()];
    }
}
