package com.ironsource.sdk.controller;

import com.ironsource.C3411b4;
import com.ironsource.C3497g5;
import com.ironsource.C3633o4;
import com.ironsource.C3704s8;
import com.ironsource.C3789x8;
import com.ironsource.C3823z8;
import com.ironsource.D5;
import com.ironsource.Xd;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f39044h = "controllerSourceData";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39045i = "next_";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f39046j = "fallback_";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f39047k = "controllerSourceCode";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f39048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f39050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EnumC0457d f39051d = EnumC0457d.NONE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f39053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C3497g5 f39054g;

    class a extends JSONObject {
        a() throws JSONException {
            putOpt(C3411b4.a.f36533j, Integer.valueOf(d.this.f39049b));
            putOpt(d.f39047k, Integer.valueOf(d.this.f39051d.b()));
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39056a;

        static {
            int[] iArr = new int[c.values().length];
            f39056a = iArr;
            try {
                iArr[c.FETCH_FROM_SERVER_NO_FALLBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39056a[c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39056a[c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum c {
        FETCH_FROM_SERVER_NO_FALLBACK,
        FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK,
        FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.d$d, reason: collision with other inner class name */
    public enum EnumC0457d {
        NONE(0),
        PREPARED_CONTROLLER_LOADED(1),
        CONTROLLER_FROM_SERVER(2),
        MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(3),
        FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(4),
        FALLBACK_CONTROLLER_RECOVERY(5);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f39068a;

        EnumC0457d(int i10) {
            this.f39068a = i10;
        }

        public int b() {
            return this.f39068a;
        }
    }

    d(JSONObject jSONObject, String str, String str2, C3497g5 c3497g5) {
        int iOptInt = jSONObject.optInt(C3411b4.a.f36533j, -1);
        this.f39049b = iOptInt;
        this.f39050c = a(iOptInt);
        this.f39052e = str;
        this.f39053f = str2;
        this.f39054g = c3497g5;
    }

    private void c() {
        try {
            C3823z8 c3823z8G = g();
            if (c3823z8G.exists()) {
                C3823z8 c3823z8H = h();
                if (c3823z8H.exists()) {
                    c3823z8H.delete();
                }
                IronSourceStorageUtils.renameFile(c3823z8G.getPath(), c3823z8H.getPath());
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
        }
    }

    private void d() {
        IronSourceStorageUtils.deleteFile(h());
    }

    private void e() {
        IronSourceStorageUtils.deleteFile(g());
    }

    private C3823z8 h() {
        return new C3823z8(this.f39052e, "fallback_mobileController.html");
    }

    private C3823z8 i() {
        return new C3823z8(this.f39052e, "next_mobileController.html");
    }

    private boolean j() {
        return h().exists();
    }

    private void l() {
        C3704s8 c3704s8A = new C3704s8().a(D5.f34592y, Integer.valueOf(this.f39049b));
        if (this.f39048a > 0) {
            c3704s8A.a(D5.B, Long.valueOf(System.currentTimeMillis() - this.f39048a));
        }
        C3789x8.a(Xd.f36104x, c3704s8A.a());
    }

    JSONObject f() throws JSONException {
        return new a();
    }

    C3823z8 g() {
        return new C3823z8(this.f39052e, C3411b4.f36505f);
    }

    boolean k() {
        int i10 = b.f39056a[this.f39050c.ordinal()];
        if (i10 == 1) {
            e();
            a(new C3823z8(this.f39052e, SDKUtils.getFileName(this.f39053f)));
            return false;
        }
        if (i10 == 2) {
            c();
            a(new C3823z8(this.f39052e, SDKUtils.getFileName(this.f39053f)));
            return false;
        }
        if (i10 == 3) {
            try {
                C3823z8 c3823z8G = g();
                C3823z8 c3823z8I = i();
                if (!c3823z8I.exists() && !c3823z8G.exists()) {
                    a(new C3823z8(this.f39052e, SDKUtils.getFileName(this.f39053f)));
                    return false;
                }
                if (!c3823z8I.exists() && c3823z8G.exists()) {
                    EnumC0457d enumC0457d = EnumC0457d.MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                    this.f39051d = enumC0457d;
                    a(enumC0457d);
                    a(new C3823z8(this.f39052e, c3823z8I.getName()));
                    return true;
                }
                c();
                if (b()) {
                    EnumC0457d enumC0457d2 = EnumC0457d.PREPARED_CONTROLLER_LOADED;
                    this.f39051d = enumC0457d2;
                    a(enumC0457d2);
                    d();
                    a(new C3823z8(this.f39052e, c3823z8I.getName()));
                    return true;
                }
                if (!a()) {
                    a(new C3823z8(this.f39052e, SDKUtils.getFileName(this.f39053f)));
                    return false;
                }
                EnumC0457d enumC0457d3 = EnumC0457d.FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                this.f39051d = enumC0457d3;
                a(enumC0457d3);
                a(new C3823z8(this.f39052e, c3823z8I.getName()));
                return true;
            } catch (Exception e10) {
                C3633o4.d().a(e10);
            }
        }
        return false;
    }

    boolean m() {
        return this.f39051d != EnumC0457d.NONE;
    }

    private c a(int i10) {
        return i10 != 1 ? i10 != 2 ? c.FETCH_FROM_SERVER_NO_FALLBACK : c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL : c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK;
    }

    private boolean b() throws Exception {
        return IronSourceStorageUtils.renameFile(i().getPath(), g().getPath());
    }

    void a(Runnable runnable) {
        if (m()) {
            return;
        }
        if (this.f39050c == c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK) {
            d();
        }
        EnumC0457d enumC0457d = EnumC0457d.CONTROLLER_FROM_SERVER;
        this.f39051d = enumC0457d;
        a(enumC0457d);
        runnable.run();
    }

    void a(Runnable runnable, Runnable runnable2) {
        if (m()) {
            return;
        }
        if (this.f39050c == c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK && a()) {
            EnumC0457d enumC0457d = EnumC0457d.FALLBACK_CONTROLLER_RECOVERY;
            this.f39051d = enumC0457d;
            a(enumC0457d);
            runnable.run();
            return;
        }
        l();
        runnable2.run();
    }

    private void a(C3823z8 c3823z8) {
        if (this.f39054g.c()) {
            return;
        }
        this.f39054g.a(c3823z8, this.f39053f);
    }

    void a(C3704s8 c3704s8) {
        c3704s8.a(D5.f34592y, Integer.valueOf(this.f39049b));
        C3789x8.a(Xd.f36102v, c3704s8.a());
        this.f39048a = System.currentTimeMillis();
    }

    private void a(EnumC0457d enumC0457d) {
        C3704s8 c3704s8A = new C3704s8().a(D5.f34592y, Integer.valueOf(this.f39049b)).a(D5.f34593z, Integer.valueOf(enumC0457d.b()));
        if (this.f39048a > 0) {
            c3704s8A.a(D5.B, Long.valueOf(System.currentTimeMillis() - this.f39048a));
        }
        C3789x8.a(Xd.f36103w, c3704s8A.a());
    }

    private boolean a() {
        try {
            if (j()) {
                return IronSourceStorageUtils.renameFile(h().getPath(), g().getPath());
            }
            return false;
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            return false;
        }
    }
}
