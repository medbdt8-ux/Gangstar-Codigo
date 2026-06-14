package com.mbridge.msdk.foundation.controller;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.setting.h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f42119q = com.mbridge.msdk.foundation.controller.c.class.getSimpleName();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static HashMap<String, String> f42120r = new HashMap<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static com.mbridge.msdk.config.component.status.b f42121s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f42123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f42124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f42125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<Activity> f42126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f42127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f42128g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f42131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f42132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f42133l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private WeakReference<Context> f42135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private JSONObject f42136o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f42122a = new s();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f42129h = new JSONObject();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f42130i = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f42134m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f42137p = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.a$a, reason: collision with other inner class name */
    class RunnableC0491a implements Runnable {
        RunnableC0491a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.report.crashreport.e.a(a.this.f42124c).a();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.report.crashreport.d.c();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a aVar = a.this;
                aVar.f42123b = (String) y0.a(aVar.f42124c, "sp_appId", "");
            } catch (Throwable th) {
                q0.b(a.f42119q, th.getMessage());
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a aVar = a.this;
                aVar.f42131j = (String) y0.a(aVar.f42124c, "sp_appKey", "");
            } catch (Throwable th) {
                q0.b(a.f42119q, th.getMessage());
            }
        }
    }

    public interface e {
    }

    private void m() {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() && com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                Object objA = y0.a(this.f42124c, MBridgeConstans.SP_GA_ID, "");
                Object objA2 = y0.a(this.f42124c, MBridgeConstans.SP_GA_ID_LIMIT, 0);
                if (objA instanceof String) {
                    String str = (String) objA;
                    if (TextUtils.isEmpty(str)) {
                        g.d();
                    } else {
                        g.a(str);
                    }
                    if (objA2 instanceof Integer) {
                        g.a(((Integer) objA2).intValue());
                    }
                }
            }
        } catch (Exception e10) {
            q0.b(f42119q, e10.getMessage());
        }
    }

    protected abstract void a(e eVar);

    public void b(int i10) {
        this.f42133l = i10;
    }

    public void c(int i10) {
        this.f42137p = i10;
    }

    public Context d() {
        return this.f42124c;
    }

    public s e() {
        return this.f42122a;
    }

    public Context f() {
        WeakReference<Context> weakReference = this.f42135n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int g() {
        return this.f42128g;
    }

    public String h() {
        return !TextUtils.isEmpty(this.f42132k) ? this.f42132k : "";
    }

    public String i() {
        try {
            if (!TextUtils.isEmpty(this.f42125d)) {
                return this.f42125d;
            }
            Context context = this.f42124c;
            if (context == null) {
                return null;
            }
            String packageName = context.getPackageName();
            this.f42125d = packageName;
            return packageName;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String j() {
        if (!TextUtils.isEmpty(this.f42132k)) {
            return this.f42132k;
        }
        Context context = this.f42124c;
        if (context != null) {
            return (String) y0.a(context, "sp_wx_appKey", "");
        }
        return null;
    }

    public JSONObject k() {
        return this.f42136o;
    }

    public int l() {
        return this.f42137p;
    }

    public WeakReference<Activity> a() {
        return this.f42126e;
    }

    public void b(e eVar) {
        try {
            m0.C(this.f42124c);
            a(eVar);
            h.a(this.f42124c, this.f42123b);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                try {
                    try {
                        m0.d(this.f42124c.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled ? 1 : 2);
                    } catch (Throwable th) {
                        q0.b(f42119q, th.getMessage());
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    m0.d(0);
                }
            }
            try {
                com.mbridge.msdk.setting.g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
                if (gVarD == null) {
                    gVarD = h.b().a();
                }
                s sVarE = com.mbridge.msdk.foundation.controller.c.n().e();
                if (sVarE != null && sVarE.b() && gVarD != null && gVarD.E() == 1) {
                    com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0491a());
                }
                if (sVarE == null || !sVarE.a()) {
                    return;
                }
                com.mbridge.msdk.foundation.same.threadpool.a.c().post(new b());
            } catch (Throwable th2) {
                q0.b(f42119q, th2.getMessage());
            }
        } catch (Exception e10) {
            q0.b(f42119q, e10.getMessage());
        }
    }

    public void c(e eVar) {
        if (this.f42130i) {
            return;
        }
        m();
        try {
            JSONObject jSONObject = new JSONObject();
            this.f42136o = jSONObject;
            jSONObject.put("webgl", 0);
        } catch (JSONException e10) {
            q0.b(f42119q, e10.getMessage());
        }
        b(eVar);
    }

    public void d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f42132k = str;
            Context context = this.f42124c;
            if (context != null) {
                y0.b(context, "sp_wx_appKey", str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void e(String str) {
        Context context;
        try {
            this.f42123b = str;
            if (TextUtils.isEmpty(str) || (context = this.f42124c) == null) {
                return;
            }
            y0.b(context, "sp_appId", str);
        } catch (Exception e10) {
            q0.b(f42119q, e10.getMessage());
        }
    }

    public void f(String str) {
        Context context;
        try {
            this.f42131j = str;
            if (TextUtils.isEmpty(str) || (context = this.f42124c) == null) {
                return;
            }
            y0.b(context, "sp_appKey", str);
        } catch (Exception e10) {
            q0.b(f42119q, e10.getMessage());
        }
    }

    public void a(WeakReference<Activity> weakReference) {
        this.f42126e = weakReference;
    }

    public void a(Context context) {
        if (context instanceof Activity) {
            this.f42135n = new WeakReference<>(context);
        }
    }

    public void a(int i10) {
        this.f42128g = i10;
    }

    public BitmapDrawable a(String str, int i10) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.f42134m) == null || !concurrentHashMap.containsKey(str) || !s0.a().a("w_m_r_l", true)) {
            return null;
        }
        String str2 = this.f42134m.get(str);
        BitmapDrawable bitmapDrawableN = v0.n(str2);
        j.a(str, i10, TextUtils.isEmpty(str2) ? 2 : 1, TextUtils.isEmpty(str2) ? "get watermark failed" : bitmapDrawableN != null ? "" : "str to bitmap failed", bitmapDrawableN == null ? 2 : 1, str2);
        return bitmapDrawableN;
    }

    public String c() {
        try {
            if (!TextUtils.isEmpty(this.f42131j)) {
                return this.f42131j;
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new d());
            return "";
        } catch (Throwable th) {
            q0.b(f42119q, th.getMessage());
            return "";
        }
    }

    public void a(JSONObject jSONObject) {
        this.f42136o = jSONObject;
    }

    public void a(String str) {
        try {
            if (this.f42134m != null && !TextUtils.isEmpty(str) && this.f42134m.containsKey(str)) {
                this.f42134m.remove(str);
            }
        } catch (Exception e10) {
            q0.b(f42119q, e10.getMessage());
        }
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f42125d = str;
    }

    public void a(String str, JSONObject jSONObject) {
        if (s0.a().a("w_m_r_l", true)) {
            try {
                if (this.f42129h == null) {
                    this.f42129h = jSONObject;
                } else if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.f42129h.put(next, jSONObject.get(next));
                    }
                }
                if (this.f42129h.has(MBridgeConstans.EXTRA_KEY_WM)) {
                    if (this.f42134m == null) {
                        this.f42134m = new ConcurrentHashMap<>();
                    }
                    this.f42134m.put(str, this.f42129h.getString(MBridgeConstans.EXTRA_KEY_WM));
                }
            } catch (Exception e10) {
                q0.b(f42119q, e10.getMessage());
            }
        }
    }

    public String b() {
        try {
            if (!TextUtils.isEmpty(this.f42123b)) {
                return this.f42123b;
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new c());
            return "";
        } catch (Exception e10) {
            q0.b(f42119q, e10.getMessage());
            return "";
        }
    }

    public void b(String str) {
        Context context;
        try {
            this.f42127f = str;
            if (TextUtils.isEmpty(str) || (context = this.f42124c) == null) {
                return;
            }
            y0.b(context, "applicationIds", str);
        } catch (Exception e10) {
            q0.b(f42119q, e10.getMessage());
        }
    }

    public void b(Context context) {
        this.f42124c = context;
    }
}
