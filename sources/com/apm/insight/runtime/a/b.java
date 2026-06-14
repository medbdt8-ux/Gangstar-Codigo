package com.apm.insight.runtime.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.ironsource.C3411b4;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f6564a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f6565b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f6566c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f6567d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f6568e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f6569f = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static volatile b f6570z;
    private int B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Application f6571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f6572h;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f6578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f6579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f6580p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f6581q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f6582r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f6583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f6584t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f6585u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f6586v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f6587w;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<String> f6573i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<Long> f6574j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<String> f6575k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Long> f6576l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private LinkedList<a> f6577m = new LinkedList<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6588x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f6589y = -1;
    private int A = 50;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f6591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f6592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f6593c;

        a(String str, String str2, long j10) {
            this.f6592b = str2;
            this.f6593c = j10;
            this.f6591a = str;
        }

        public final String toString() {
            return com.apm.insight.l.b.a().format(new Date(this.f6593c)) + " : " + this.f6591a + ' ' + this.f6592b;
        }
    }

    private b(@NonNull Application application) {
        this.f6572h = application;
        this.f6571g = application;
        if (application != null) {
            try {
                this.f6571g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.apm.insight.runtime.a.b.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        b.this.f6578n = activity.getClass().getName();
                        b.this.f6579o = System.currentTimeMillis();
                        boolean unused = b.f6565b = bundle != null;
                        boolean unused2 = b.f6566c = true;
                        b.this.f6573i.add(b.this.f6578n);
                        b.this.f6574j.add(Long.valueOf(b.this.f6579o));
                        b bVar = b.this;
                        b.a(bVar, bVar.f6578n, b.this.f6579o, "onCreate");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        String name = activity.getClass().getName();
                        int iIndexOf = b.this.f6573i.indexOf(name);
                        if (iIndexOf >= 0 && iIndexOf < b.this.f6573i.size()) {
                            b.this.f6573i.remove(iIndexOf);
                            b.this.f6574j.remove(iIndexOf);
                        }
                        b.this.f6575k.add(name);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        b.this.f6576l.add(Long.valueOf(jCurrentTimeMillis));
                        b.a(b.this, name, jCurrentTimeMillis, "onDestroy");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        b.this.f6584t = activity.getClass().getName();
                        b.this.f6585u = System.currentTimeMillis();
                        b.l(b.this);
                        if (b.this.B == 0) {
                            b.this.f6588x = false;
                            boolean unused = b.f6566c = false;
                            b.this.f6589y = SystemClock.uptimeMillis();
                        } else if (b.this.B < 0) {
                            b.n(b.this);
                            b.this.f6588x = false;
                            boolean unused2 = b.f6566c = false;
                            b.this.f6589y = SystemClock.uptimeMillis();
                        }
                        b bVar = b.this;
                        b.a(bVar, bVar.f6584t, b.this.f6585u, C3411b4.i.f36681t0);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        b.this.f6582r = activity.getClass().getName();
                        b.this.f6583s = System.currentTimeMillis();
                        b.g(b.this);
                        if (!b.this.f6588x) {
                            if (b.f6564a) {
                                b.k();
                                int unused = b.f6567d = 1;
                                long unused2 = b.f6569f = b.this.f6583s;
                            }
                            if (!b.this.f6582r.equals(b.this.f6584t)) {
                                return;
                            }
                            if (b.f6566c && !b.f6565b) {
                                int unused3 = b.f6567d = 4;
                                long unused4 = b.f6569f = b.this.f6583s;
                                return;
                            } else if (!b.f6566c) {
                                int unused5 = b.f6567d = 3;
                                long unused6 = b.f6569f = b.this.f6583s;
                                return;
                            }
                        }
                        b.this.f6588x = true;
                        b bVar = b.this;
                        b.a(bVar, bVar.f6582r, b.this.f6583s, C3411b4.i.f36683u0);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        b.this.f6580p = activity.getClass().getName();
                        b.this.f6581q = System.currentTimeMillis();
                        b bVar = b.this;
                        b.a(bVar, bVar.f6580p, b.this.f6581q, "onStart");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        b.this.f6586v = activity.getClass().getName();
                        b.this.f6587w = System.currentTimeMillis();
                        b bVar = b.this;
                        b.a(bVar, bVar.f6586v, b.this.f6587w, "onStop");
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    static /* synthetic */ int g(b bVar) {
        int i10 = bVar.B;
        bVar.B = i10 + 1;
        return i10;
    }

    static /* synthetic */ int l(b bVar) {
        int i10 = bVar.B;
        bVar.B = i10 - 1;
        return i10;
    }

    static /* synthetic */ int n(b bVar) {
        bVar.B = 0;
        return 0;
    }

    static /* synthetic */ boolean k() {
        f6564a = false;
        return false;
    }

    private JSONArray n() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f6573i;
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < this.f6573i.size(); i10++) {
                try {
                    jSONArray.put(a(this.f6573i.get(i10), this.f6574j.get(i10).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray o() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f6575k;
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < this.f6575k.size(); i10++) {
                try {
                    jSONArray.put(a(this.f6575k.get(i10), this.f6576l.get(i10).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public final JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        if (com.apm.insight.e.w()) {
            try {
                jSONObject.put("last_create_activity", a(this.f6578n, this.f6579o));
                jSONObject.put("last_start_activity", a(this.f6580p, this.f6581q));
                jSONObject.put("last_resume_activity", a(this.f6582r, this.f6583s));
                jSONObject.put("last_pause_activity", a(this.f6584t, this.f6585u));
                jSONObject.put("last_stop_activity", a(this.f6586v, this.f6587w));
                jSONObject.put("alive_activities", n());
                jSONObject.put("finish_activities", o());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    @NonNull
    public final String h() {
        return String.valueOf(this.f6582r);
    }

    public final JSONArray i() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(this.f6577m).iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) it.next()).toString());
        }
        return jSONArray;
    }

    public final boolean f() {
        return this.f6588x;
    }

    public static long c() {
        return f6569f;
    }

    public static b d() {
        if (f6570z == null) {
            synchronized (b.class) {
                try {
                    if (f6570z == null) {
                        f6570z = new b(com.apm.insight.e.h());
                    }
                } finally {
                }
            }
        }
        return f6570z;
    }

    public final long e() {
        return SystemClock.uptimeMillis() - this.f6589y;
    }

    public static int b() {
        int i10 = f6567d;
        return i10 == 1 ? f6568e ? 2 : 1 : i10;
    }

    public static void a() {
        f6568e = true;
    }

    private static JSONObject a(String str, long j10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j10);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    static /* synthetic */ void a(b bVar, String str, long j10, String str2) {
        a aVar;
        if (com.apm.insight.e.w()) {
            try {
                if (bVar.f6577m.size() >= bVar.A) {
                    aVar = bVar.f6577m.poll();
                    if (aVar != null) {
                        bVar.f6577m.add(aVar);
                    }
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    aVar = new a(str, str2, j10);
                    bVar.f6577m.add(aVar);
                }
                aVar.f6592b = str2;
                aVar.f6591a = str;
                aVar.f6593c = j10;
            } catch (Throwable unused) {
            }
        }
    }
}
