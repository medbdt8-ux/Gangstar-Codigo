package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3595m2 {
    public static final String A = "nurl";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f37653o = "adMarkup";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f37654p = "instance";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f37655q = "adData";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f37656r = "price";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f37657s = "serverData";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f37658t = "loadTimeout";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f37659u = "order";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f37660v = "show";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f37661w = "price";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f37662x = "notifications";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f37663y = "burl";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f37664z = "lurl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f37665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f37666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f37667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f37668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Integer f37669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f37670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f37671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f37672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<String> f37673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<String> f37674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<String> f37675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JSONObject f37676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C3809yb f37677m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f37678n;

    public C3595m2(String str) {
        this.f37665a = null;
        this.f37666b = "";
        this.f37667c = null;
        this.f37668d = "";
        this.f37669e = null;
        this.f37670f = -1;
        this.f37671g = -1;
        this.f37672h = -1;
        this.f37673i = new ArrayList();
        this.f37674j = new ArrayList();
        this.f37675k = new ArrayList();
        this.f37676l = null;
        this.f37677m = null;
        this.f37678n = true;
        this.f37665a = str;
    }

    public W8 a(String str) {
        return null;
    }

    public List<String> b() {
        return this.f37673i;
    }

    public String c() {
        return this.f37665a;
    }

    public C3809yb d() {
        return this.f37677m;
    }

    public int e() {
        return this.f37670f;
    }

    @Nullable
    public Integer f() {
        return this.f37669e;
    }

    public List<String> g() {
        return this.f37674j;
    }

    public List<String> h() {
        return this.f37675k;
    }

    public String i() {
        return this.f37668d;
    }

    public int j() {
        return this.f37672h;
    }

    public String k() {
        return this.f37666b;
    }

    public int l() {
        return this.f37671g;
    }

    public JSONObject m() {
        return this.f37676l;
    }

    public boolean n() {
        return this.f37678n;
    }

    private void a(@Nullable JSONObject jSONObject, int i10) {
        this.f37670f = i10;
        this.f37671g = i10;
        this.f37672h = i10;
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("show", i10);
            this.f37671g = iOptInt;
            this.f37672h = jSONObject.optInt("price", iOptInt);
        }
    }

    @Nullable
    public JSONObject a() {
        return this.f37667c;
    }

    private void a(JSONObject jSONObject, String str, List<String> list) throws JSONException {
        if (jSONObject.has(str)) {
            list.addAll(C3536ia.b(jSONObject.getJSONArray(str)));
        }
    }

    public C3595m2(JSONObject jSONObject) {
        this(jSONObject, -1, null);
    }

    public C3595m2(JSONObject jSONObject, int i10, JSONObject jSONObject2) {
        this.f37665a = null;
        this.f37666b = "";
        this.f37667c = null;
        this.f37668d = "";
        this.f37669e = null;
        this.f37670f = -1;
        this.f37671g = -1;
        this.f37672h = -1;
        ArrayList arrayList = new ArrayList();
        this.f37673i = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f37674j = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f37675k = arrayList3;
        this.f37676l = null;
        this.f37677m = null;
        this.f37678n = true;
        try {
            if (jSONObject.has(f37654p)) {
                this.f37665a = jSONObject.getString(f37654p);
            }
            if (jSONObject.has("adMarkup")) {
                this.f37666b = jSONObject.getString("adMarkup");
            } else if (jSONObject.has(f37657s)) {
                this.f37666b = jSONObject.getJSONObject(f37657s).toString();
            }
            this.f37667c = jSONObject.optJSONObject("adData");
            this.f37668d = jSONObject.optString("price", "0");
            if (jSONObject.has(f37662x)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(f37662x);
                a(jSONObject3, f37663y, arrayList);
                a(jSONObject3, f37664z, arrayList2);
                a(jSONObject3, A, arrayList3);
            }
            this.f37676l = C3536ia.a(jSONObject2, jSONObject.optJSONObject(com.ironsource.mediationsdk.d.f37852d));
            this.f37677m = jSONObject.has(com.ironsource.mediationsdk.d.f37853e) ? C3809yb.a(jSONObject.getJSONObject(com.ironsource.mediationsdk.d.f37853e)) : null;
            this.f37669e = jSONObject.has(f37658t) ? Integer.valueOf((int) TimeUnit.MILLISECONDS.toSeconds(jSONObject.getLong(f37658t))) : null;
            a(jSONObject.optJSONObject(f37659u), i10);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            this.f37678n = false;
            IronLog.INTERNAL.error("exception " + e10.getMessage());
        }
    }
}
