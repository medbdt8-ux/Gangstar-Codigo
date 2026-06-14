package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ironsource.C3411b4;
import com.ironsource.D5;
import com.mbridge.msdk.foundation.tools.m0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class n {
    public static int N = 1;
    public static int O;
    private String A;
    private String B;
    private int C;
    private String D;
    private String E;
    private String G;
    private String H;
    private String I;
    private int J;
    private long K;
    private String L;
    private int M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42370c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f42373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f42374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f42375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f42376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f42377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f42378k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f42379l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f42380m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f42381n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f42382o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f42383p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f42384q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f42385r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f42386s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f42388u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f42389v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f42390w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f42391x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f42392y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f42393z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f42368a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42371d = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f42387t = 0;
    private int F = 0;

    public n(String str, int i10, int i11, int i12, int i13, String str2, String str3, int i14, String str4, int i15, String str5) {
        this.f42384q = str;
        this.f42388u = i10;
        this.f42389v = str5;
        this.f42383p = i11;
        this.M = i12;
        this.J = i13;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f42390w = URLEncoder.encode(str2, D5.N);
            }
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        this.f42391x = str3;
        this.C = i14;
        this.f42376i = str4;
        this.K = i15;
    }

    public String A() {
        return this.H;
    }

    public String B() {
        return this.I;
    }

    public int C() {
        return this.J;
    }

    public long D() {
        return this.K;
    }

    public String E() {
        return this.L;
    }

    public int F() {
        return this.M;
    }

    public String a() {
        return this.f42369b;
    }

    public void b(String str) {
        this.f42373f = str;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f42374g = URLEncoder.encode(str);
    }

    public String d() {
        return this.f42373f;
    }

    public String e() {
        return this.f42374g;
    }

    public String f() {
        return this.f42375h;
    }

    public String g() {
        return this.f42376i;
    }

    public String h() {
        return this.f42377j;
    }

    public String i() {
        return this.f42378k;
    }

    public void j(String str) {
        this.f42384q = str;
    }

    public String k() {
        return this.f42380m;
    }

    public void l(String str) {
        this.f42389v = str;
    }

    public void m(String str) {
        this.f42391x = str;
    }

    public String n() {
        return this.f42384q;
    }

    public void o(String str) {
        this.f42393z = str;
    }

    public void p(String str) {
        this.A = str;
    }

    public int q() {
        return this.f42388u;
    }

    public String r() {
        return this.f42389v;
    }

    public String s() {
        return this.f42390w;
    }

    public String t() {
        return TextUtils.isEmpty(this.f42391x) ? "" : this.f42391x;
    }

    @NonNull
    public String toString() {
        return "RewardReportData [key=" + this.f42384q + ", networkType=" + this.f42388u + ", isCompleteView=" + this.f42383p + ", watchedMillis=" + this.M + ", videoLength=" + this.J + ", offerUrl=" + this.f42390w + ", reason=" + this.f42391x + ", result=" + this.C + ", duration=" + this.f42376i + ", videoSize=" + this.K + C3411b4.j.f36702e;
    }

    public void u(String str) {
        this.I = str;
    }

    public String v() {
        return this.f42393z;
    }

    public String w() {
        return this.A;
    }

    public int x() {
        return this.C;
    }

    public int y() {
        return this.F;
    }

    public String z() {
        return this.G;
    }

    public void a(String str) {
        this.f42369b = str;
    }

    public int b() {
        return this.f42370c;
    }

    public void d(String str) {
        this.f42375h = str;
    }

    public void e(String str) {
        this.f42376i = str;
    }

    public void f(String str) {
        this.f42377j = str;
    }

    public void g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f42378k = URLEncoder.encode(str, D5.N);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void h(String str) {
        this.f42379l = str;
    }

    public void i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f42382o = URLEncoder.encode(str, D5.N);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public String j() {
        return this.f42379l;
    }

    public void k(String str) {
        this.f42386s = str;
    }

    public String l() {
        return this.f42382o;
    }

    public int m() {
        return this.f42383p;
    }

    public void n(String str) {
        this.f42392y = str;
    }

    public String o() {
        return this.f42385r;
    }

    public int p() {
        return this.f42387t;
    }

    public void q(String str) {
        this.B = str;
    }

    public void r(String str) {
        this.D = str;
    }

    public void s(String str) {
        this.E = str;
    }

    public void t(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.G = URLEncoder.encode(str, D5.N);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
    }

    public String u() {
        return this.f42392y;
    }

    public void v(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.L = URLEncoder.encode(str, D5.N);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void a(int i10) {
        this.f42370c = i10;
    }

    public void b(int i10) {
        this.f42387t = i10;
    }

    public void c(int i10) {
        this.f42388u = i10;
    }

    public void d(int i10) {
        this.C = i10;
    }

    public void e(int i10) {
        this.F = i10;
    }

    public String a(String str, String str2) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || (map = this.f42368a) == null) {
            return str2;
        }
        try {
            String str3 = map.get(str);
            return TextUtils.isEmpty(str3) ? str2 : str3;
        } catch (Exception unused) {
            return str2;
        }
    }

    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.f42368a == null) {
            this.f42368a = new HashMap();
        }
        try {
            this.f42368a.put(str, str2);
        } catch (Exception unused) {
        }
    }

    public int c() {
        return this.f42372e;
    }

    public n() {
    }

    public n(String str, int i10, String str2, String str3, String str4) {
        this.f42384q = str;
        this.f42389v = str4;
        this.f42388u = i10;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f42390w = URLEncoder.encode(str2, D5.N);
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        this.f42391x = str3;
    }

    public n(String str, int i10, int i11, String str2, int i12, String str3, int i13, String str4) {
        this.f42384q = str;
        this.f42388u = i10;
        this.f42389v = str4;
        this.J = i11;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f42390w = URLEncoder.encode(str2, D5.N);
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        this.C = i12;
        this.f42376i = str3;
        this.K = i13;
    }

    public n(Context context, CampaignEx campaignEx, int i10, String str, long j10, int i11) {
        if (i11 == 1 || i11 == 287 || i11 == 94) {
            this.f42384q = "m_download_end";
        } else if (i11 == 95) {
            this.f42384q = "2000025";
        }
        int iS = m0.s(context);
        this.f42388u = iS;
        this.f42389v = m0.a(context, iS);
        this.J = campaignEx.getVideoLength();
        this.f42392y = campaignEx.getRequestId();
        this.f42393z = campaignEx.getRequestIdNotice();
        if (!TextUtils.isEmpty(this.f42390w)) {
            try {
                this.f42390w = URLEncoder.encode(campaignEx.getNoticeUrl() == null ? campaignEx.getClickURL() : campaignEx.getNoticeUrl(), D5.N);
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        this.C = i10;
        this.f42376i = str;
        this.K = j10 == 0 ? campaignEx.getVideoSize() : j10;
    }

    public n(String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7) {
        this.f42384q = str;
        this.f42380m = str2;
        this.H = str3;
        this.f42385r = str4;
        this.I = str5;
        this.f42373f = str6;
        this.f42388u = i10;
        this.f42389v = str7;
    }

    public n(String str) {
        this.f42381n = str;
    }

    public n(String str, int i10, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f42384q = str;
        this.C = i10;
        this.f42376i = str2;
        try {
            if (!TextUtils.isEmpty(str3)) {
                this.f42378k = URLEncoder.encode(str3, D5.N);
            }
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        this.f42373f = str4;
        this.I = str5;
        this.f42391x = str6;
        this.f42377j = str7;
        if (Integer.valueOf(str2).intValue() > com.mbridge.msdk.foundation.same.a.L) {
            this.C = 2;
        }
    }

    public n(String str, String str2, String str3, String str4, String str5, int i10) {
        this.f42384q = str;
        this.f42373f = str2;
        this.f42392y = str3;
        this.f42393z = str4;
        this.I = str5;
        this.f42388u = i10;
    }

    public n(String str, String str2, String str3, String str4, String str5, int i10, int i11, String str6) {
        this.f42384q = str;
        this.f42373f = str2;
        this.f42392y = str3;
        this.f42393z = str4;
        this.I = str5;
        this.f42388u = i10;
        this.f42391x = str6;
        this.f42372e = i11;
    }
}
