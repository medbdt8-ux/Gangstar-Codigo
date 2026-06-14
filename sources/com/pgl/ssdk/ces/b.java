package com.pgl.ssdk.ces;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.work.WorkRequest;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.pgl.ssdk.a5;
import com.pgl.ssdk.aa;
import com.pgl.ssdk.ab;
import com.pgl.ssdk.ac;
import com.pgl.ssdk.ad;
import com.pgl.ssdk.ae;
import com.pgl.ssdk.af;
import com.pgl.ssdk.ag;
import com.pgl.ssdk.ah;
import com.pgl.ssdk.aj;
import com.pgl.ssdk.ak;
import com.pgl.ssdk.al;
import com.pgl.ssdk.an;
import com.pgl.ssdk.ao;
import com.pgl.ssdk.ar;
import com.pgl.ssdk.aw;
import com.pgl.ssdk.ax;
import com.pgl.ssdk.ay;
import com.pgl.ssdk.az;
import com.pgl.ssdk.f;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.w;
import com.pgl.ssdk.x;
import com.pgl.ssdk.y;
import com.pgl.ssdk.z;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f52867a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f52868b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<String, Object> f52869c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f52870d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static aw.a f52871e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f52873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f52874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f52875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f52876j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f52880n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f52872f = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f52877k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f52878l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f52879m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f52881o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f52882p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f52883q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f52884r = true;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.b$b, reason: collision with other inner class name */
    class RunnableC0736b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f52886a;

        RunnableC0736b(String str) {
            this.f52886a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(this.f52886a) && this.f52886a.equals("AdShow")) {
                ab.b(b.this.f52873g);
            }
            al.a(b.this.f52873g).a();
            aa.b(b.this.f52873g);
        }
    }

    private b(Context context, String str) {
        this.f52873g = context;
        this.f52874h = str;
    }

    public static b a(Context context, String str, int i10, int i11, String str2) {
        if (f52867a == null) {
            synchronized (b.class) {
                try {
                    if (f52867a == null) {
                        if (context == null) {
                            context = ab.a().getApplicationContext();
                        }
                        if (context == null) {
                            f52870d = 4;
                            return null;
                        }
                        a(i10);
                        aw.a aVarB = aw.b(context, "nms");
                        if (aVarB != null) {
                            f52870d = aVarB.f52864a;
                            f52871e = aVarB;
                            return null;
                        }
                        b bVar = new b(context, str);
                        f52867a = bVar;
                        bVar.f52875i = i11;
                        f52867a.f52876j = str2;
                        f52867a.b(context);
                        f52867a.e(a(context));
                        z.a(context);
                        f52870d = 0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52867a;
    }

    public static String b() {
        if (e() != null) {
            return e().f52877k;
        }
        return null;
    }

    public static String c() {
        b bVarE = e();
        if (bVarE == null || !bVarE.f52879m || TextUtils.isEmpty(bVarE.f52878l)) {
            return null;
        }
        return bVarE.f52878l;
    }

    public static int d() {
        return f52870d;
    }

    public static b e() {
        return f52867a;
    }

    public static aw.a f() {
        return f52871e;
    }

    public String g() {
        return a5.a();
    }

    public void h() {
        this.f52881o = true;
        a5.a(this.f52873g, this.f52874h);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (az.a(ax.a(this.f52873g, "pgl_init_report", 0L), jCurrentTimeMillis)) {
            int i10 = f52867a.f52883q;
            if ((i10 > 0 && i10 < 100 && Math.random() * 100.0d < i10) || i10 == 100) {
                a("Start", (Map<String, Object>) null);
            }
        } else {
            a("Start", (Map<String, Object>) null);
            ax.b(this.f52873g, "pgl_init_report", jCurrentTimeMillis);
        }
        a("Start");
        if (this.f52884r) {
            ar.a(new a(), 20000L);
        }
    }

    private void b(Context context) {
        if (context == null || f52868b) {
            return;
        }
        try {
            com.pgl.ssdk.ces.a.meta(101, null, "1");
            com.pgl.ssdk.ces.a.meta(102, null, this.f52874h);
            com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, null, Integer.valueOf(this.f52875i));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ab.h(context));
            com.pgl.ssdk.ces.a.meta(105, null, sb2.toString());
            com.pgl.ssdk.ces.a.meta(152, null, ab.i(context));
            com.pgl.ssdk.ces.a.meta(153, null, ab.d(context));
            com.pgl.ssdk.ces.a.meta(106, null, ab.f(context));
            com.pgl.ssdk.ces.a.meta(ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, null, ab.e(context));
            com.pgl.ssdk.ces.a.meta(108, null, ab.c(context));
            com.pgl.ssdk.ces.a.meta(109, null, ab.d());
            com.pgl.ssdk.ces.a.meta(110, null, ab.c());
            com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, null, this.f52876j);
            f52868b = true;
        } catch (Throwable unused) {
        }
    }

    private void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f52880n = str;
        com.pgl.ssdk.ces.a.meta(104, null, str);
    }

    public synchronized void d(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f52878l)) {
            com.pgl.ssdk.ces.a.meta(111, null, str);
            this.f52878l = str;
            a5.b();
        }
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f52877k)) {
            this.f52877k = str;
            com.pgl.ssdk.ces.a.meta(103, null, str);
            a5.b();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.ces.b.b(java.lang.String):void");
    }

    private static String a(Context context) {
        String strA = ax.a(context, "iid");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String string = UUID.randomUUID().toString();
        ax.b(context, "iid", string);
        return string;
    }

    public static void a(int i10) {
        an.a(i10);
    }

    public static String a() {
        if (e() != null) {
            return e().f52874h;
        }
        return null;
    }

    public void a(String str, String str2, String str3, String str4) {
        c(str2);
        d(str4);
        try {
            h();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) com.pgl.ssdk.ces.a.meta(224, this.f52873g, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            map.put("X-Armors", str2);
        }
        return map;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            ar.a(new ao(this.f52873g, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, new Object[]{str, map}), "Start".equals(str) ? WorkRequest.MIN_BACKOFF_MILLIS : 0L);
        } catch (Throwable unused) {
        }
    }

    public Object a(int i10, Object obj) {
        Object objB;
        if (i10 == 123) {
            objB = af.a(this.f52873g);
        } else if (i10 == 121) {
            objB = ad.a();
        } else if (i10 == 122) {
            objB = ad.b();
        } else if (i10 == 126) {
            objB = ad.b(this.f52873g);
        } else if (i10 == 128) {
            objB = ad.c(this.f52873g);
        } else if (i10 == 120) {
            objB = ac.c();
        } else if (i10 == 124) {
            objB = ag.c(this.f52873g);
        } else if (i10 == 130) {
            objB = ag.a(this.f52873g);
        } else if (i10 == 145) {
            objB = ah.c(this.f52873g);
        } else if (i10 == 125) {
            objB = ag.b(this.f52873g);
        } else if (i10 == 129) {
            objB = ae.f(this.f52873g);
        } else if (i10 == 141) {
            objB = ae.e(this.f52873g);
        } else if (i10 == 134) {
            objB = ak.a(this.f52873g).b();
        } else if (i10 == 140) {
            objB = al.a(this.f52873g).e();
        } else if (i10 == 144) {
            objB = al.a(this.f52873g).d();
        } else if (i10 == 133) {
            objB = a(obj);
        } else {
            if (i10 == 135) {
                return v.e();
            }
            if (i10 == 201) {
                objB = ad.a(this.f52873g);
            } else if (i10 == 202) {
                objB = ad.c();
            } else {
                if (i10 == 236) {
                    return ay.a((String) obj);
                }
                if (i10 == 142) {
                    objB = ab.g(this.f52873g);
                } else if (i10 == 143) {
                    objB = ah.a(this.f52873g);
                } else {
                    if (i10 == 146) {
                        try {
                            return v.b();
                        } catch (Throwable unused) {
                            return null;
                        }
                    }
                    if (i10 == 147) {
                        objB = Boolean.valueOf(ab.j(this.f52873g));
                    } else if (i10 == 148) {
                        objB = u.b(this.f52873g);
                    } else if (i10 == 149) {
                        objB = w.a(this.f52873g);
                    } else if (i10 == 150) {
                        objB = Integer.valueOf(x.a());
                    } else if (i10 == 151) {
                        objB = w.c();
                    } else if (i10 == 161) {
                        objB = Boolean.valueOf(v.f());
                    } else if (i10 == 163) {
                        objB = aj.a();
                    } else if (i10 == 169) {
                        objB = Boolean.valueOf(aa.a(this.f52873g));
                    } else if (i10 == 170) {
                        objB = Integer.valueOf(y.b((String) obj));
                    } else if (i10 == 203) {
                        objB = ab.b();
                    } else if (i10 == 205) {
                        objB = Integer.valueOf(ab.k(this.f52873g));
                    } else if (i10 == 204) {
                        objB = Integer.valueOf(ae.a(this.f52873g));
                    } else {
                        if (i10 != 206) {
                            return null;
                        }
                        objB = ah.b(this.f52873g);
                    }
                }
            }
        }
        return objB;
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.f52873g);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.ces.b.a(java.util.Map):void");
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = f52869c) == null || map.isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        try {
            return new JSONObject(f52869c).toString();
        } catch (Exception unused) {
            return JsonUtils.EMPTY_JSON;
        }
    }

    public void a(String str) {
        ar.b(new RunnableC0736b(str));
    }
}
