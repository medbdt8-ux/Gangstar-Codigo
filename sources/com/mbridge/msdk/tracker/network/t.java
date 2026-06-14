package com.mbridge.msdk.tracker.network;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.ironsource.D5;
import com.mbridge.msdk.tracker.network.b;
import com.mbridge.msdk.tracker.network.v;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class t<T> implements Comparable<t<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f45786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile p f45788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f45789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f45790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f45791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f45792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f45793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f45794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f45795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f45796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private v.a f45797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Integer f45798m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private u f45799n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f45800o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f45801p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f45802q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f45803r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f45804s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x f45805t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b.a f45806u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f45807v;

    public enum a {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    public t(int i10, String str) {
        this(i10, str, 0);
    }

    private static int b(String str) {
        Uri uri;
        String host;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (host = uri.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    public final boolean A() {
        return this.f45804s;
    }

    public final boolean B() {
        return this.f45803r;
    }

    protected abstract v<T> a(q qVar);

    protected abstract void a(T t10);

    public void a(String str) {
    }

    protected b0 c(b0 b0Var) {
        return b0Var;
    }

    public b.a d() {
        return this.f45806u;
    }

    public String e() {
        if (!TextUtils.isEmpty(this.f45787b)) {
            return this.f45787b;
        }
        if (this.f45786a == null) {
            this.f45786a = new com.mbridge.msdk.tracker.network.toolbox.e();
        }
        String strA = this.f45786a.a(this);
        this.f45787b = strA;
        return strA;
    }

    public Map<String, String> f() {
        return Collections.emptyMap();
    }

    public int g() {
        return this.f45791f;
    }

    public p h() {
        return this.f45788c;
    }

    protected Map<String, String> i() {
        return null;
    }

    protected String j() {
        return "UTF-8";
    }

    public int k() {
        return this.f45793h;
    }

    public a l() {
        return a.NORMAL;
    }

    public long m() {
        return this.f45807v;
    }

    public long n() {
        return SystemClock.elapsedRealtime() - this.f45789d;
    }

    public x o() {
        return this.f45805t;
    }

    public String p() {
        return this.f45794i;
    }

    public final int q() {
        x xVarO = o();
        if (xVarO == null) {
            return 30000;
        }
        return xVarO.b();
    }

    public final long r() {
        x xVarO = o();
        if (xVarO == null) {
            return WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        }
        long jA = xVarO.a();
        return jA < 0 ? WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS : jA;
    }

    public int s() {
        return this.f45795j;
    }

    public String t() {
        return this.f45792g;
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(s());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(v() ? "[X] " : "[ ] ");
        sb2.append(t());
        sb2.append(" ");
        sb2.append(str);
        sb2.append(" ");
        sb2.append(l());
        sb2.append(" ");
        sb2.append(this.f45798m);
        return sb2.toString();
    }

    public boolean u() {
        boolean z10;
        synchronized (this.f45796k) {
            z10 = this.f45802q;
        }
        return z10;
    }

    public boolean v() {
        boolean z10;
        synchronized (this.f45796k) {
            z10 = this.f45801p;
        }
        return z10;
    }

    public void w() {
        synchronized (this.f45796k) {
            this.f45802q = true;
        }
    }

    void x() {
        synchronized (this.f45796k) {
        }
    }

    public boolean y() {
        return true;
    }

    public final boolean z() {
        return this.f45800o;
    }

    public t(int i10, String str, int i11) {
        this(i10, str, i11, "un_known");
    }

    public boolean a() {
        return false;
    }

    void c(String str) {
        u uVar = this.f45799n;
        if (uVar != null) {
            uVar.c(this);
        }
    }

    public String d(String str) {
        if (this.f45790e != null && !TextUtils.isEmpty(str)) {
            try {
                return this.f45790e.get(str);
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public t(int i10, String str, int i11, String str2) {
        this.f45796k = new Object();
        this.f45800o = false;
        this.f45801p = false;
        this.f45802q = false;
        this.f45803r = false;
        this.f45804s = false;
        this.f45806u = null;
        this.f45807v = 0L;
        this.f45791f = i10;
        this.f45792g = str;
        this.f45793h = i11;
        this.f45794i = str2;
        a((x) new e());
        this.f45795j = b(str);
        this.f45789d = SystemClock.elapsedRealtime();
    }

    public void a(v.a aVar) {
        this.f45797l = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t<?> a(x xVar) {
        this.f45805t = xVar;
        return this;
    }

    public String c() {
        return "application/x-www-form-urlencoded; charset=" + j();
    }

    void a(int i10) {
        u uVar = this.f45799n;
        if (uVar != null) {
            uVar.a(this, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> b(int i10) {
        this.f45798m = Integer.valueOf(i10);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> c(boolean z10) {
        this.f45803r = z10;
        return this;
    }

    public byte[] b() {
        Map<String, String> mapI = i();
        if (mapI != null && mapI.size() > 0) {
            byte[] bArrA = a(mapI, j());
            this.f45807v = bArrA.length;
            return bArrA;
        }
        this.f45807v = 0L;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t<?> a(u uVar) {
        this.f45799n = uVar;
        return this;
    }

    private byte[] a(Map<String, String> map, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            int i10 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                i10++;
                if (entry.getKey() != null) {
                    sb2.append(URLEncoder.encode(entry.getKey(), str));
                    sb2.append(D5.T);
                    sb2.append(URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), str));
                    if (i10 <= map.size() - 1) {
                        sb2.append('&');
                    }
                }
            }
            return sb2.toString().getBytes(str);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("Encoding not supported: " + str, e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> b(boolean z10) {
        this.f45804s = z10;
        return this;
    }

    public void b(b0 b0Var) {
        v.a aVar;
        synchronized (this.f45796k) {
            aVar = this.f45797l;
        }
        if (aVar != null) {
            aVar.a(b0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> a(boolean z10) {
        this.f45800o = z10;
        return this;
    }

    void a(v<?> vVar) {
        synchronized (this.f45796k) {
        }
    }

    public void a(p pVar) {
        this.f45788c = pVar;
    }

    public void a(String str, String str2) {
        if (this.f45790e == null) {
            this.f45790e = new HashMap();
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            this.f45790e.put(str, str2);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(t<T> tVar) {
        a aVarL = l();
        a aVarL2 = tVar.l();
        return aVarL == aVarL2 ? this.f45798m.intValue() - tVar.f45798m.intValue() : aVarL2.ordinal() - aVarL.ordinal();
    }
}
