package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.k;
import com.applovin.impl.u4;
import com.applovin.impl.x4;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f9366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f9367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f9368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f9369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JSONObject f9370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f9371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f9372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f9375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f9376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f9377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f9378m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f9379n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f9380o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final u4.a f9381p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f9382q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f9383r;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.a$a, reason: collision with other inner class name */
    public static class C0149a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f9384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f9385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f9386c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Map f9388e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        JSONObject f9389f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f9390g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f9392i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9393j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f9394k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f9396m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f9397n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f9398o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f9399p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        u4.a f9400q;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9391h = 1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f9395l = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Map f9387d = new HashMap();

        public C0149a(k kVar) {
            this.f9392i = ((Integer) kVar.a(x4.T2)).intValue();
            this.f9393j = ((Integer) kVar.a(x4.S2)).intValue();
            this.f9396m = ((Boolean) kVar.a(x4.f9930p3)).booleanValue();
            this.f9397n = ((Boolean) kVar.a(x4.f9890k5)).booleanValue();
            this.f9400q = u4.a.a(((Integer) kVar.a(x4.f9899l5)).intValue());
            this.f9399p = ((Boolean) kVar.a(x4.K5)).booleanValue();
        }

        public C0149a a(Map map) {
            this.f9388e = map;
            return this;
        }

        public C0149a b(String str) {
            this.f9385b = str;
            return this;
        }

        public C0149a c(String str) {
            this.f9384a = str;
            return this;
        }

        public C0149a d(boolean z10) {
            this.f9395l = z10;
            return this;
        }

        public C0149a e(boolean z10) {
            this.f9396m = z10;
            return this;
        }

        public C0149a f(boolean z10) {
            this.f9398o = z10;
            return this;
        }

        public C0149a a(JSONObject jSONObject) {
            this.f9389f = jSONObject;
            return this;
        }

        public C0149a b(Map map) {
            this.f9387d = map;
            return this;
        }

        public C0149a c(int i10) {
            this.f9392i = i10;
            return this;
        }

        public C0149a a(String str) {
            this.f9386c = str;
            return this;
        }

        public C0149a b(int i10) {
            this.f9393j = i10;
            return this;
        }

        public C0149a c(boolean z10) {
            this.f9394k = z10;
            return this;
        }

        public C0149a a(Object obj) {
            this.f9390g = obj;
            return this;
        }

        public C0149a b(boolean z10) {
            this.f9399p = z10;
            return this;
        }

        public C0149a a(int i10) {
            this.f9391h = i10;
            return this;
        }

        public C0149a a(boolean z10) {
            this.f9397n = z10;
            return this;
        }

        public C0149a a(u4.a aVar) {
            this.f9400q = aVar;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    protected a(C0149a c0149a) {
        this.f9366a = c0149a.f9385b;
        this.f9367b = c0149a.f9384a;
        this.f9368c = c0149a.f9387d;
        this.f9369d = c0149a.f9388e;
        this.f9370e = c0149a.f9389f;
        this.f9371f = c0149a.f9386c;
        this.f9372g = c0149a.f9390g;
        int i10 = c0149a.f9391h;
        this.f9373h = i10;
        this.f9374i = i10;
        this.f9375j = c0149a.f9392i;
        this.f9376k = c0149a.f9393j;
        this.f9377l = c0149a.f9394k;
        this.f9378m = c0149a.f9395l;
        this.f9379n = c0149a.f9396m;
        this.f9380o = c0149a.f9397n;
        this.f9381p = c0149a.f9400q;
        this.f9382q = c0149a.f9398o;
        this.f9383r = c0149a.f9399p;
    }

    public void a(String str) {
        this.f9366a = str;
    }

    public void b(String str) {
        this.f9367b = str;
    }

    public int c() {
        return this.f9373h - this.f9374i;
    }

    public Object d() {
        return this.f9372g;
    }

    public u4.a e() {
        return this.f9381p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f9366a;
        if (str == null ? aVar.f9366a != null : !str.equals(aVar.f9366a)) {
            return false;
        }
        Map map = this.f9368c;
        if (map == null ? aVar.f9368c != null : !map.equals(aVar.f9368c)) {
            return false;
        }
        Map map2 = this.f9369d;
        if (map2 == null ? aVar.f9369d != null : !map2.equals(aVar.f9369d)) {
            return false;
        }
        String str2 = this.f9371f;
        if (str2 == null ? aVar.f9371f != null : !str2.equals(aVar.f9371f)) {
            return false;
        }
        String str3 = this.f9367b;
        if (str3 == null ? aVar.f9367b != null : !str3.equals(aVar.f9367b)) {
            return false;
        }
        JSONObject jSONObject = this.f9370e;
        if (jSONObject == null ? aVar.f9370e != null : !jSONObject.equals(aVar.f9370e)) {
            return false;
        }
        Object obj2 = this.f9372g;
        if (obj2 == null ? aVar.f9372g == null : obj2.equals(aVar.f9372g)) {
            return this.f9373h == aVar.f9373h && this.f9374i == aVar.f9374i && this.f9375j == aVar.f9375j && this.f9376k == aVar.f9376k && this.f9377l == aVar.f9377l && this.f9378m == aVar.f9378m && this.f9379n == aVar.f9379n && this.f9380o == aVar.f9380o && this.f9381p == aVar.f9381p && this.f9382q == aVar.f9382q && this.f9383r == aVar.f9383r;
        }
        return false;
    }

    public String f() {
        return this.f9366a;
    }

    public Map g() {
        return this.f9369d;
    }

    public String h() {
        return this.f9367b;
    }

    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f9366a;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9371f;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9367b;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Object obj = this.f9372g;
        int iHashCode5 = ((((((((((((((((((((((iHashCode4 + (obj != null ? obj.hashCode() : 0)) * 31) + this.f9373h) * 31) + this.f9374i) * 31) + this.f9375j) * 31) + this.f9376k) * 31) + (this.f9377l ? 1 : 0)) * 31) + (this.f9378m ? 1 : 0)) * 31) + (this.f9379n ? 1 : 0)) * 31) + (this.f9380o ? 1 : 0)) * 31) + this.f9381p.b()) * 31) + (this.f9382q ? 1 : 0)) * 31) + (this.f9383r ? 1 : 0);
        Map map = this.f9368c;
        if (map != null) {
            iHashCode5 = (iHashCode5 * 31) + map.hashCode();
        }
        Map map2 = this.f9369d;
        if (map2 != null) {
            iHashCode5 = (iHashCode5 * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.f9370e;
        if (jSONObject == null) {
            return iHashCode5;
        }
        char[] charArray = jSONObject.toString().toCharArray();
        Arrays.sort(charArray);
        return (iHashCode5 * 31) + new String(charArray).hashCode();
    }

    public Map i() {
        return this.f9368c;
    }

    public int j() {
        return this.f9374i;
    }

    public int k() {
        return this.f9376k;
    }

    public int l() {
        return this.f9375j;
    }

    public boolean m() {
        return this.f9380o;
    }

    public boolean n() {
        return this.f9377l;
    }

    public boolean o() {
        return this.f9383r;
    }

    public boolean p() {
        return this.f9378m;
    }

    public boolean q() {
        return this.f9379n;
    }

    public boolean r() {
        return this.f9382q;
    }

    public String toString() {
        return "HttpRequest {endpoint=" + this.f9366a + ", backupEndpoint=" + this.f9371f + ", httpMethod=" + this.f9367b + ", httpHeaders=" + this.f9369d + ", body=" + this.f9370e + ", emptyResponse=" + this.f9372g + ", initialRetryAttempts=" + this.f9373h + ", retryAttemptsLeft=" + this.f9374i + ", timeoutMillis=" + this.f9375j + ", retryDelayMillis=" + this.f9376k + ", exponentialRetries=" + this.f9377l + ", retryOnAllErrors=" + this.f9378m + ", retryOnNoConnection=" + this.f9379n + ", encodingEnabled=" + this.f9380o + ", encodingType=" + this.f9381p + ", trackConnectionSpeed=" + this.f9382q + ", gzipBodyEncoding=" + this.f9383r + '}';
    }

    public String a() {
        return this.f9371f;
    }

    public JSONObject b() {
        return this.f9370e;
    }

    public void a(int i10) {
        this.f9374i = i10;
    }

    public static C0149a a(k kVar) {
        return new C0149a(kVar);
    }
}
