package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.runtime.p;
import com.facebook.internal.security.CertificateUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f6199r = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f6200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f6202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f6205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f6206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f6207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f6209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f6211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.apm.insight.b.e f6212m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f6213n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p f6215p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f6216q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f6217s;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f6226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f6227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f6228c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f6229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6230e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        StackTraceElement[] f6231f;

        private a() {
        }

        /* synthetic */ a(byte b10) {
            this();
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f6232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6233b;

        final void a(a aVar) {
            throw null;
        }
    }

    public interface c {
    }

    public static class d {
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f6234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f6235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f6236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f6237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6238e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f6239f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f6240g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f6241h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f6242i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f6243j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private d f6244k;

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", g.a(this.f6241h));
                jSONObject.put("cpuDuration", this.f6240g);
                jSONObject.put("duration", this.f6239f);
                jSONObject.put("type", this.f6237d);
                jSONObject.put("count", this.f6238e);
                jSONObject.put("messageCount", this.f6238e);
                jSONObject.put("lastDuration", this.f6235b - this.f6236c);
                jSONObject.put("start", this.f6234a);
                jSONObject.put("end", this.f6235b);
                jSONObject.put("block_uuid", (Object) null);
                jSONObject.put("sblock_uuid", (Object) null);
                jSONObject.put("belong_frame", false);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            return jSONObject;
        }

        final void b() {
            this.f6237d = -1;
            this.f6238e = -1;
            this.f6239f = -1L;
            this.f6241h = null;
            this.f6243j = null;
            this.f6244k = null;
            this.f6242i = null;
        }
    }

    public g() {
        this((byte) 0);
    }

    static /* synthetic */ b c() {
        return null;
    }

    static /* synthetic */ p e() {
        return null;
    }

    private g(byte b10) {
        this.f6201b = 0;
        this.f6202c = 0;
        this.f6203d = 100;
        this.f6204e = 200;
        this.f6206g = -1L;
        this.f6207h = -1L;
        this.f6208i = -1;
        this.f6209j = -1L;
        this.f6213n = false;
        this.f6214o = false;
        this.f6216q = false;
        this.f6217s = new Runnable() { // from class: com.apm.insight.b.g.2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f6220b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f6219a = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f6221c = -1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f6222d = 0;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f6223e = 0;

            @Override // java.lang.Runnable
            public final void run() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (g.c().f6232a != null) {
                    throw null;
                }
                a aVar = new a((byte) 0);
                if (this.f6221c == g.this.f6202c) {
                    this.f6222d++;
                } else {
                    this.f6222d = 0;
                    this.f6223e = 0;
                    this.f6220b = jUptimeMillis;
                }
                this.f6221c = g.this.f6202c;
                int i10 = this.f6222d;
                if (i10 > 0 && i10 - this.f6223e >= g.f6199r && this.f6219a != 0 && jUptimeMillis - this.f6220b > 700 && g.this.f6216q) {
                    aVar.f6231f = Looper.getMainLooper().getThread().getStackTrace();
                    this.f6223e = this.f6222d;
                }
                aVar.f6229d = g.this.f6216q;
                aVar.f6228c = (jUptimeMillis - this.f6219a) - 300;
                aVar.f6226a = jUptimeMillis;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                this.f6219a = jUptimeMillis2;
                aVar.f6227b = jUptimeMillis2 - jUptimeMillis;
                aVar.f6230e = g.this.f6202c;
                g.e().a(g.this.f6217s, 300L);
                g.c().a(aVar);
            }
        };
        this.f6200a = new c() { // from class: com.apm.insight.b.g.1
        };
        this.f6215p = null;
    }

    static /* synthetic */ int d(g gVar) {
        int i10 = gVar.f6201b;
        gVar.f6201b = i10 + 1;
        return i10;
    }

    public final JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        try {
            int i10 = 0;
            for (e eVar : this.f6205f.a()) {
                if (eVar != null) {
                    i10++;
                    jSONArray.put(eVar.a().put("id", i10));
                }
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    public final void a() {
        if (this.f6213n) {
            return;
        }
        this.f6213n = true;
        this.f6203d = 100;
        this.f6204e = 300;
        this.f6205f = new f(100);
        this.f6212m = new com.apm.insight.b.e() { // from class: com.apm.insight.b.g.3
            @Override // com.apm.insight.b.e
            public final boolean a() {
                return true;
            }

            @Override // com.apm.insight.b.e
            public final void b(String str) {
                super.b(str);
                g.d(g.this);
                g.a(g.this, false, com.apm.insight.b.e.f6193a);
                g gVar = g.this;
                gVar.f6210k = gVar.f6211l;
                g.this.f6211l = "no message running";
                g.this.f6216q = false;
            }

            @Override // com.apm.insight.b.e
            public final void a(String str) {
                g.this.f6216q = true;
                g.this.f6211l = str;
                super.a(str);
                g.a(g.this, true, com.apm.insight.b.e.f6193a);
            }
        };
        h.a();
        h.a(this.f6212m);
        j.a(j.a());
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f6247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<e> f6248d = new ArrayList();

        f(int i10) {
            this.f6245a = i10;
        }

        final e a(int i10) {
            e eVar = this.f6247c;
            if (eVar != null) {
                eVar.f6237d = i10;
                this.f6247c = null;
                return eVar;
            }
            e eVar2 = new e();
            eVar2.f6237d = i10;
            return eVar2;
        }

        final void a(e eVar) {
            int size = this.f6248d.size();
            int i10 = this.f6245a;
            if (size < i10) {
                this.f6248d.add(eVar);
                this.f6246b = this.f6248d.size();
                return;
            }
            int i11 = this.f6246b % i10;
            this.f6246b = i11;
            e eVar2 = this.f6248d.set(i11, eVar);
            eVar2.b();
            this.f6247c = eVar2;
            this.f6246b++;
        }

        final List<e> a() {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            if (this.f6248d.size() == this.f6245a) {
                for (int i11 = this.f6246b; i11 < this.f6248d.size(); i11++) {
                    arrayList.add(this.f6248d.get(i11));
                }
                while (i10 < this.f6246b - 1) {
                    arrayList.add(this.f6248d.get(i10));
                    i10++;
                }
            } else {
                while (i10 < this.f6248d.size()) {
                    arrayList.add(this.f6248d.get(i10));
                    i10++;
                }
            }
            return arrayList;
        }
    }

    private void a(int i10, long j10, String str) {
        a(i10, j10, str, true);
    }

    private void a(int i10, long j10, String str, boolean z10) {
        this.f6214o = true;
        e eVarA = this.f6205f.a(i10);
        eVarA.f6239f = j10 - this.f6206g;
        if (z10) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            eVarA.f6240g = jCurrentThreadTimeMillis - this.f6209j;
            this.f6209j = jCurrentThreadTimeMillis;
        } else {
            eVarA.f6240g = -1L;
        }
        eVarA.f6238e = this.f6201b;
        eVarA.f6241h = str;
        eVarA.f6242i = this.f6210k;
        eVarA.f6234a = this.f6206g;
        eVarA.f6235b = j10;
        eVarA.f6236c = this.f6207h;
        this.f6205f.a(eVarA);
        this.f6201b = 0;
        this.f6206g = j10;
    }

    public final e a(long j10) {
        e eVar = new e();
        eVar.f6241h = this.f6211l;
        eVar.f6242i = this.f6210k;
        eVar.f6239f = j10 - this.f6207h;
        eVar.f6240g = 0 - this.f6209j;
        eVar.f6238e = this.f6201b;
        return eVar;
    }

    public static String a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] strArrSplit = str.split(CertificateUtil.DELIMITER);
            String str3 = strArrSplit.length == 2 ? strArrSplit[1] : "";
            if (str.contains("{") && str.contains("}")) {
                str2 = str.split("\\{")[0];
                try {
                    str = str2 + str.split("\\}")[1];
                } catch (Throwable unused) {
                    return str2;
                }
            } else {
                str2 = str;
            }
            if (str.contains("@")) {
                String[] strArrSplit2 = str.split("@");
                if (strArrSplit2.length > 1) {
                    str = strArrSplit2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] strArrSplit3 = str.split("\\(");
                if (strArrSplit3.length > 1) {
                    str = strArrSplit3[1];
                }
                str = str.replace(")", "");
            }
            if (str.startsWith(" ")) {
                str = str.replace(" ", "");
            }
            return str + str3;
        } catch (Throwable unused2) {
            return str;
        }
    }

    static /* synthetic */ void a(g gVar, boolean z10, long j10) {
        int i10 = gVar.f6202c + 1;
        gVar.f6202c = i10;
        gVar.f6202c = i10 & 65535;
        gVar.f6214o = false;
        if (gVar.f6206g < 0) {
            gVar.f6206g = j10;
        }
        if (gVar.f6207h < 0) {
            gVar.f6207h = j10;
        }
        if (gVar.f6208i < 0) {
            gVar.f6208i = Process.myTid();
            gVar.f6209j = SystemClock.currentThreadTimeMillis();
        }
        long j11 = j10 - gVar.f6206g;
        int i11 = gVar.f6204e;
        if (j11 > i11) {
            long j12 = gVar.f6207h;
            if (j10 - j12 <= i11) {
                gVar.a(9, j10, gVar.f6211l);
            } else if (z10) {
                if (gVar.f6201b == 0) {
                    gVar.a(1, j10, "no message running");
                } else {
                    gVar.a(9, j12, gVar.f6210k);
                    gVar.a(1, j10, "no message running", false);
                }
            } else if (gVar.f6201b == 0) {
                gVar.a(8, j10, gVar.f6211l, true);
            } else {
                gVar.a(9, j12, gVar.f6210k, false);
                gVar.a(8, j10, gVar.f6211l, true);
            }
        }
        gVar.f6207h = j10;
    }
}
