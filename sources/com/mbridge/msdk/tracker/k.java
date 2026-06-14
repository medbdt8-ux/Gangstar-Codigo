package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.tracker.x;
import com.unity3d.ads.BuildConfig;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
class k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile String f45694o = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f45696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f45697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x f45698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f45699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f45700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f45701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile c f45702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile l f45703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile d f45704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile j f45705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile s f45706l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f45707m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile o f45708n;

    k(String str, m mVar) {
        this.f45695a = str;
        this.f45696b = mVar;
    }

    void a(Context context) {
        this.f45697c = context;
    }

    x b() {
        x xVar = this.f45698d;
        if (xVar != null) {
            return xVar;
        }
        x xVarA = new x.b().a();
        this.f45698d = xVarA;
        return xVarA;
    }

    Context c() {
        return this.f45697c;
    }

    c d() {
        if (y.b(this.f45702h)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f45702h)) {
                        String strT = t();
                        this.f45702h = new c(new b(c(), e(), strT), strT);
                    }
                } finally {
                }
            }
        }
        return this.f45702h;
    }

    String e() {
        return TextUtils.isEmpty(v()) ? String.format("track_manager_%s.db", BuildConfig.FLAVOR) : String.format("track_manager_%s.db", v());
    }

    d f() {
        if (y.b(this.f45704j)) {
            this.f45704j = b().f45912h;
        }
        return this.f45704j;
    }

    l g() {
        if (y.b(this.f45703i)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f45703i)) {
                        this.f45703i = new q(new g(d(), p()));
                    }
                } finally {
                }
            }
        }
        return this.f45703i;
    }

    j h() {
        if (y.b(this.f45705k)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f45705k)) {
                        this.f45705k = new j();
                    }
                } finally {
                }
            }
        }
        return this.f45705k;
    }

    int i() {
        if (b().f45905a < 0) {
            return 50;
        }
        return b().f45905a;
    }

    int j() {
        return Math.max(b().f45909e, 0);
    }

    int k() {
        if (b().f45908d <= 0) {
            return 2;
        }
        return b().f45908d;
    }

    int l() {
        return Math.max(b().f45906b, 0);
    }

    o m() {
        if (y.b(this.f45708n)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f45708n)) {
                        this.f45708n = new o(k(), n(), r(), q());
                    }
                } finally {
                }
            }
        }
        return this.f45708n;
    }

    p n() {
        return b().f45911g;
    }

    JSONObject o() {
        JSONObject jSONObject = this.f45699e;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.f45699e = jSONObject2;
        return jSONObject2;
    }

    s p() {
        if (y.b(this.f45706l)) {
            synchronized (k.class) {
                try {
                    if (y.b(this.f45706l)) {
                        this.f45706l = new s(this);
                    }
                } finally {
                }
            }
        }
        return this.f45706l;
    }

    int q() {
        return b().f45907c;
    }

    w r() {
        return b().f45913i;
    }

    String s() {
        if (!TextUtils.isEmpty(f45694o)) {
            return f45694o;
        }
        String string = UUID.randomUUID().toString();
        f45694o = string;
        return string;
    }

    String t() {
        return "event_table";
    }

    m u() {
        return this.f45696b;
    }

    String v() {
        return this.f45695a;
    }

    boolean w() {
        return this.f45707m;
    }

    String x() {
        if (!y.b(this.f45697c) && !y.b(this.f45698d)) {
            try {
                p().j();
                this.f45707m = false;
                if (TextUtils.isEmpty(f45694o)) {
                    f45694o = UUID.randomUUID().toString();
                }
                return f45694o;
            } catch (Exception e10) {
                if (a.f45661a) {
                    Log.e("TrackManager", "start error", e10);
                }
                this.f45707m = true;
            }
        }
        return "";
    }

    void a(x xVar) {
        this.f45698d = xVar;
    }

    void a(JSONObject jSONObject) {
        this.f45699e = jSONObject;
    }

    boolean a(e eVar) {
        if (y.b(eVar)) {
            return false;
        }
        f fVar = b().f45914j;
        if (y.a(fVar)) {
            try {
                return fVar.a(eVar);
            } catch (Exception e10) {
                if (a.f45661a) {
                    Log.e("TrackManager", "event filter apply exception", e10);
                }
            }
        }
        String strG = eVar.g();
        if (TextUtils.isEmpty(strG)) {
            return false;
        }
        if (this.f45701g != null) {
            try {
                return !r0.contains(strG);
            } catch (Exception e11) {
                if (a.f45661a) {
                    Log.e("TrackManager", "disallowTrackEventNames contains exception", e11);
                }
            }
        }
        List<String> list = this.f45700f;
        if (list != null) {
            try {
                return list.contains(strG);
            } catch (Exception e12) {
                if (a.f45661a) {
                    Log.e("TrackManager", "allowTrackEventNames contains exception", e12);
                }
            }
        }
        return true;
    }

    boolean a() throws IllegalStateException {
        if (!y.b(b())) {
            if (!y.b(f())) {
                if (!y.b(r())) {
                    if (!y.b(n()) && !y.b(n().b())) {
                        if (TextUtils.isEmpty(n().c())) {
                            throw new IllegalStateException("report url is null");
                        }
                        return true;
                    }
                    throw new IllegalStateException("networkStackConfig or stack can not be null");
                }
                throw new IllegalStateException("responseHandler can not be null");
            }
            throw new IllegalStateException("decorate can not be null");
        }
        throw new IllegalStateException("config can not be null");
    }
}
