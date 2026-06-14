package com.apm.insight.b;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.b;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.n;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.C3411b4;
import com.singular.sdk.internal.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static volatile boolean f6152z = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f6153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f6154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f6155c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONObject f6159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f6160h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private JSONArray f6165m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private JSONObject f6166n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private JSONArray f6169q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private JSONArray f6170r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private JSONObject f6171s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6172t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile boolean f6174v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6156d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f6157e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6158f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f6161i = "unknown";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f6162j = "unknown";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6163k = "unknown";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f6164l = "npth_inner_default";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6167o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f6168p = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f6173u = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f6175w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f6176x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Runnable f6177y = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    };
    private int A = 0;
    private List<Pattern> B = null;
    private Pattern C = null;
    private File D = null;

    public b(Context context) {
        this.f6154b = context;
    }

    private static boolean h() {
        boolean zA = com.apm.insight.l.a.a();
        boolean z10 = !zA;
        if (zA || com.apm.insight.runtime.a.b.d().e() > 2000) {
            return z10;
        }
        return false;
    }

    private File i() {
        if (this.D == null) {
            this.D = new File(this.f6154b.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.b().replaceAll(CertificateUtil.DELIMITER, "_"));
        }
        return this.D;
    }

    public final void b() {
        if (this.f6155c) {
            this.f6155c = false;
            c cVar = this.f6153a;
            if (cVar != null) {
                cVar.b();
            }
            this.f6153a = null;
        }
    }

    public final void c() {
        c cVar = this.f6153a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d() {
        synchronized (this.f6173u) {
        }
        this.f6177y.run();
    }

    public final void e() {
        if (NativeImpl.h()) {
            try {
                com.apm.insight.l.f.a(i(), String.valueOf(this.A + 1), false);
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
        this.f6175w = SystemClock.uptimeMillis();
        this.f6174v = true;
    }

    public final void f() {
        File fileI = i();
        try {
            int iIntValue = Integer.decode(com.apm.insight.l.f.a(fileI.getAbsolutePath(), "\n")).intValue();
            this.A = iIntValue;
            if (iIntValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.f.a(fileI);
        }
    }

    final boolean g() {
        String str;
        String str2;
        JSONArray jSONArrayB;
        JSONArray jSONArrayA;
        JSONObject jSONObject;
        boolean z10;
        JSONObject jSONObjectA;
        boolean z11;
        String str3;
        String str4;
        JSONArray jSONArray;
        final long j10;
        JSONObject jSONObjectA2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        boolean zB = com.apm.insight.runtime.i.a().b();
        long jUptimeMillis = SystemClock.uptimeMillis();
        a(jUptimeMillis);
        String strA = d.a(this.f6154b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str5 = Constants.NORMAL;
        TextUtils.isEmpty(strA);
        if (TextUtils.isEmpty(strA)) {
            str = "unknown";
            str2 = "unknown";
            jSONArrayB = null;
            jSONArrayA = null;
            jSONObject = null;
            z10 = false;
            jSONObjectA = null;
            z11 = false;
            str3 = Constants.NORMAL;
            str4 = "unknown";
            jSONArray = null;
            j10 = jCurrentTimeMillis;
            jSONObjectA2 = null;
        } else {
            synchronized (this.f6173u) {
            }
            if (this.f6159g == null || System.currentTimeMillis() - this.f6156d > 20000) {
                if (this.f6174v) {
                    this.f6174v = false;
                    str5 = "trace_after";
                }
                b(jUptimeMillis);
            } else {
                str5 = "trace_last";
            }
            JSONObject jSONObject5 = this.f6159g;
            String str6 = this.f6161i;
            String str7 = this.f6162j;
            String str8 = this.f6163k;
            JSONArray jSONArray2 = this.f6165m;
            JSONArray jSONArray3 = this.f6170r;
            JSONArray jSONArray4 = this.f6169q;
            JSONObject jSONObject6 = this.f6171s;
            JSONObject jSONObject7 = this.f6160h;
            z11 = this.f6172t;
            long j11 = this.f6168p;
            this.f6159g = null;
            this.f6165m = null;
            this.f6169q = null;
            this.f6160h = null;
            this.f6170r = null;
            this.f6161i = "unknown";
            this.f6162j = "unknown";
            this.f6163k = "unknown";
            this.f6167o = 0;
            jSONArrayA = jSONArray4;
            str2 = str8;
            str4 = str6;
            jSONArray = jSONArray2;
            jSONObjectA = jSONObject7;
            jSONObject = jSONObject6;
            jSONArrayB = jSONArray3;
            str = str7;
            str3 = str5;
            j10 = j11;
            jSONObjectA2 = jSONObject5;
            z10 = true;
        }
        if (TextUtils.isEmpty(strA)) {
            if (this.f6159g == null || System.currentTimeMillis() - this.f6156d <= 20000) {
                if (this.f6159g == null || System.currentTimeMillis() - this.f6156d <= 2000 || !NativeImpl.h()) {
                    return false;
                }
                com.apm.insight.l.f.a(i());
                return false;
            }
            this.f6159g = null;
            this.f6165m = null;
            this.f6169q = null;
            this.f6160h = null;
            this.f6170r = null;
            this.f6161i = "unknown";
            this.f6162j = "unknown";
            this.f6163k = "unknown";
            this.f6167o = 0;
            this.f6157e = null;
            return false;
        }
        if (jSONObjectA2 == null) {
            if (jSONArrayA == null) {
                try {
                    jSONArrayB = f.b().b();
                    jSONArrayA = j.a(jUptimeMillis);
                    jSONObject3 = jSONObjectA2;
                    try {
                        jSONObjectA = f.b().a(jUptimeMillis).a();
                        jSONObject4 = new JSONObject();
                    } catch (Throwable unused) {
                    }
                    try {
                        com.apm.insight.l.a.a(this.f6154b, jSONObject4);
                        jSONObject = jSONObject4;
                    } catch (Throwable unused2) {
                        jSONObject = jSONObject4;
                        jSONObjectA2 = jSONObject3;
                    }
                } catch (Throwable unused3) {
                    jSONObject3 = jSONObjectA2;
                }
            } else {
                jSONObject3 = jSONObjectA2;
            }
            jSONObjectA2 = d.a();
        }
        JSONObject jSONObject8 = jSONObjectA;
        if (jSONObjectA2 != null && jSONObjectA2.length() > 0) {
            try {
                jSONObjectA2.put("pid", Process.myPid());
                jSONObjectA2.put("package", this.f6154b.getPackageName());
                jSONObjectA2.put("is_remote_process", 0);
                jSONObjectA2.put("is_new_stack", 10);
                com.apm.insight.entity.a aVar = new com.apm.insight.entity.a(new JSONObject());
                String str9 = str2;
                aVar.a("data", (Object) jSONObjectA2.toString());
                JSONObject jSONObject9 = jSONObjectA2;
                aVar.a("is_anr", (Object) 1);
                aVar.a("anrType", (Object) str3);
                if (com.apm.insight.e.x()) {
                    aVar.a("history_message", (Object) jSONArrayB);
                    aVar.a("current_message", jSONObject8);
                    aVar.a("pending_messages", (Object) jSONArrayA);
                }
                aVar.a("anr_time", Long.valueOf(System.currentTimeMillis()));
                aVar.a("crash_time", Long.valueOf(j10));
                com.apm.insight.c.a.b();
                aVar.c(jSONObject);
                aVar.a("anr_info", (Object) strA);
                if (jSONArray != null) {
                    aVar.a("dump_trace", (Object) jSONArray);
                }
                JSONObject jSONObject10 = this.f6166n;
                aVar.a("all_thread_stacks", (jSONObject10 == null || jSONObject10.length() == 0) ? m.b((String) null) : this.f6166n);
                com.apm.insight.runtime.a.f fVarA = com.apm.insight.runtime.a.f.a();
                CrashType crashType = CrashType.ANR;
                com.apm.insight.entity.a aVarA = fVarA.a(crashType, aVar);
                aVarA.a("is_background", Boolean.valueOf(z11));
                aVarA.a("logcat", (Object) com.apm.insight.runtime.h.a(com.apm.insight.e.f()));
                aVarA.a("has_dump", (Object) "true");
                aVarA.a("crash_uuid", (Object) com.apm.insight.e.a(j10, crashType, false, false));
                JSONObject jSONObjectOptJSONObject = aVarA.c().optJSONObject("filters");
                com.apm.insight.entity.d.b(aVarA.c());
                if (jSONObjectOptJSONObject == null) {
                    try {
                        jSONObject2 = new JSONObject();
                    } catch (Throwable unused4) {
                        jSONObject2 = jSONObjectOptJSONObject;
                    }
                    try {
                        aVarA.a("filters", jSONObject2);
                    } catch (Throwable unused5) {
                        jSONObjectOptJSONObject = jSONObject2;
                        jSONObject2 = jSONObjectOptJSONObject;
                    }
                } else {
                    jSONObject2 = jSONObjectOptJSONObject;
                }
                jSONObject2.put("anrType", str3);
                jSONObject2.put("max_utm_thread", str4);
                jSONObject2.put("max_stm_thread", str);
                jSONObject2.put("max_utm_stm_thread", str9);
                jSONObject2.put("max_utm_thread_version", this.f6164l);
                long j12 = j10 - com.apm.insight.e.j();
                jSONObject2.put("crash_length", j12 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS ? "0 - 30s" : j12 < 60000 ? "30s - 1min" : j12 < UnityAdsConstants.Timeout.INIT_TIMEOUT_MS ? "1min - 2min" : j12 < 300000 ? "2min - 5min" : j12 < 600000 ? "5min - 10min" : j12 < 1800000 ? "10min - 30min" : j12 < 3600000 ? "30min - 1h" : "1h - ");
                jSONObject2.put("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.c()));
                jSONObject2.put("npth_force_apm_crash", String.valueOf(com.apm.insight.c.a.b()));
                jSONObject2.put("sdk_version", "2008-20250701130429");
                jSONObject2.put("has_logcat", String.valueOf(aVarA.a()));
                jSONObject2.put("memory_leak", String.valueOf(com.apm.insight.entity.a.a(com.apm.insight.e.f())));
                jSONObject2.put("fd_leak", String.valueOf(com.apm.insight.entity.a.b(com.apm.insight.e.f())));
                jSONObject2.put("threads_leak", String.valueOf(com.apm.insight.entity.a.c(com.apm.insight.e.f())));
                jSONObject2.put("is_64_devices", String.valueOf(Header.a()));
                jSONObject2.put("is_64_runtime", String.valueOf(NativeImpl.f()));
                jSONObject2.put("is_x86_devices", String.valueOf(Header.b()));
                jSONObject2.put("has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(com.apm.insight.e.f()).exists()));
                jSONObject2.put("is_root", com.apm.insight.nativecrash.a.k() ? "true" : TJAdUnitConstants.String.FALSE);
                jSONObject2.put("anr_normal_trace", String.valueOf(!this.f6174v));
                jSONObject2.put("anr_no_run", String.valueOf(zB));
                jSONObject2.put("crash_after_crash", Npth.hasCrash() ? "true" : TJAdUnitConstants.String.FALSE);
                jSONObject2.put("from_file", String.valueOf(d.b()));
                jSONObject2.put("has_dump", "true");
                jSONObject2.put("from_kill", TJAdUnitConstants.String.FALSE);
                jSONObject2.put("last_resume_activity", com.apm.insight.runtime.a.b.d().h());
                int i10 = this.f6167o;
                if (i10 > 0) {
                    jSONObject2.put("may_have_stack_overflow", String.valueOf(i10));
                }
                try {
                    a(strA, jSONObject2);
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                com.apm.insight.a.a.a();
                CrashType crashType2 = CrashType.LAUNCH;
                com.apm.insight.e.e();
                try {
                    if (com.apm.insight.a.e().length() > 1024) {
                        aVarA.a("has_system_traces", "true");
                    }
                } catch (Throwable unused6) {
                }
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.e(com.apm.insight.e.f()), com.apm.insight.l.j.f(com.apm.insight.e.f()));
                    jSONObject2.put("leak_threads_count", String.valueOf(jSONArrayA2.length()));
                    if (jSONArrayA2.length() > 0) {
                        com.apm.insight.l.f.a(com.apm.insight.l.j.g(com.apm.insight.e.f()), jSONArrayA2);
                    }
                } catch (Throwable unused7) {
                }
                String strOptString = jSONObject9.optString("mainStackFromTrace");
                JSONArray jSONArrayA3 = com.apm.insight.entity.b.a(strOptString);
                com.apm.insight.entity.b.a(aVarA.c(), jSONArrayA3, new b.a() { // from class: com.apm.insight.b.b.2
                    @Override // com.apm.insight.entity.b.a
                    public final void a(JSONObject jSONObject11) {
                        com.apm.insight.k.d.a().a(jSONObject11, j10, b.this.f6158f);
                    }
                });
                b(strOptString, jSONArrayA3);
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
        }
        return z10;
    }

    public final void a() {
        if (this.f6155c) {
            return;
        }
        this.f6153a = new c(this);
        this.f6156d = com.apm.insight.e.j();
        this.f6155c = true;
    }

    private JSONObject c(@NonNull JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.f6167o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < jSONArrayB.length(); i10++) {
                sb2.append(jSONArrayB.getString(i10));
                sb2.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb2.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private boolean a(long j10) {
        if (this.f6174v) {
            this.f6174v = false;
            b(j10);
        }
        return false;
    }

    private void b(long j10) {
        if (this.f6176x != this.f6175w) {
            try {
                this.f6168p = System.currentTimeMillis();
                if (com.apm.insight.e.x()) {
                    this.f6170r = f.b().b();
                    this.f6169q = j.a(j10);
                    this.f6160h = f.b().a(j10).a();
                }
                JSONObject jSONObject = new JSONObject();
                this.f6171s = jSONObject;
                com.apm.insight.l.a.a(this.f6154b, jSONObject);
                this.f6172t = h();
                this.f6158f = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.f6156d = this.f6168p;
                String strB = com.apm.insight.l.j.b();
                File file = new File(new File(com.apm.insight.l.j.f(this.f6154b), strB), "trace_" + com.apm.insight.l.a.b().replace(':', '_') + ".txt");
                file.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB);
                NativeImpl.i(file.getAbsolutePath());
                try {
                    JSONArray jSONArrayA = com.apm.insight.l.f.a(file.getAbsolutePath());
                    this.f6165m = jSONArrayA;
                    a(jSONArrayA);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                if (this.f6159g == null) {
                    this.f6159g = d.a();
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
            com.apm.insight.a.d();
        } else {
            try {
                this.f6156d = this.f6168p;
                String strB2 = com.apm.insight.l.j.b();
                File file2 = new File(new File(com.apm.insight.l.j.f(this.f6154b), strB2), "trace" + com.apm.insight.l.a.b().replace(':', '_') + ".txt");
                file2.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB2);
                NativeImpl.i(file2.getAbsolutePath());
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.l.f.a(file2.getAbsolutePath());
                    this.f6165m = jSONArrayA2;
                    a(jSONArrayA2);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th3, "NPTH_CATCH");
                }
                if (this.f6159g == null) {
                    this.f6159g = d.a();
                }
            } catch (Throwable th4) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th4, "NPTH_CATCH");
            }
        }
        long j11 = this.f6175w;
        this.f6176x = j11;
        this.f6175w = -1L;
        if (j11 == -1) {
            this.f6176x = (-1) - 1;
        }
    }

    private void a(JSONArray jSONArray) {
        char c10;
        int[] iArrB;
        int[] iArrB2;
        if (jSONArray == null) {
            return;
        }
        this.f6159g = null;
        this.f6166n = null;
        this.f6167o = 0;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        this.f6161i = "unknown";
        this.f6162j = "unknown";
        this.f6163k = "unknown";
        int[] iArr = {0, 0, 0};
        JSONArray jSONArray5 = jSONArray4;
        String string = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String strOptString = jSONArray.optString(i10);
            if (TextUtils.isEmpty(strOptString)) {
                if (jSONArray5.length() > 0 && !TextUtils.isEmpty(string)) {
                    if (this.f6159g == null && C3411b4.i.Z.equals(string)) {
                        this.f6159g = c(jSONArray5);
                    } else {
                        jSONArray2.put(a(string, jSONArray5));
                    }
                    try {
                        if (!C3411b4.i.Z.equals(string)) {
                            string = string.substring(0, string.indexOf(40)).trim();
                        }
                    } catch (Throwable unused) {
                    }
                    String str = string;
                    if (!a(str)) {
                        try {
                            iArrB2 = b(jSONArray5);
                        } catch (IllegalArgumentException e10) {
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(e10, "NPTH_CATCH");
                            iArrB2 = null;
                        } catch (Throwable unused2) {
                            iArrB2 = null;
                        }
                        if (iArrB2 != null) {
                            int i11 = iArrB2[0];
                            if (i11 > iArr[0]) {
                                iArr[0] = i11;
                                this.f6161i = str;
                            }
                            int i12 = iArrB2[1];
                            if (i12 > iArr[1]) {
                                iArr[1] = i12;
                                this.f6162j = str;
                            }
                            int i13 = iArrB2[2];
                            if (i13 > iArr[2]) {
                                iArr[2] = i13;
                                this.f6163k = str;
                            }
                        }
                    }
                }
                if (jSONArray5.length() > 0) {
                    jSONArray5 = new JSONArray();
                }
                string = null;
            } else {
                if (!z10) {
                    c10 = 2;
                    if (strOptString.startsWith("DALVIK THREADS") || strOptString.startsWith("suspend") || strOptString.startsWith("\"")) {
                        z10 = true;
                    }
                    jSONArray3.put(strOptString);
                } else if (z10) {
                    if (strOptString.contains(" prio=")) {
                        if (jSONArray5.length() > 0 && !TextUtils.isEmpty(string)) {
                            if (this.f6159g == null && C3411b4.i.Z.equals(string)) {
                                this.f6159g = c(jSONArray5);
                            } else {
                                jSONArray2.put(a(string, jSONArray5));
                            }
                            try {
                                if (!C3411b4.i.Z.equals(string)) {
                                    string = string.substring(0, string.indexOf(40)).trim();
                                }
                            } catch (Throwable unused3) {
                            }
                            String str2 = string;
                            if (!a(str2)) {
                                try {
                                    iArrB = b(jSONArray5);
                                } catch (IllegalArgumentException e11) {
                                    com.apm.insight.c.a();
                                    com.apm.insight.runtime.j.a(e11, "NPTH_CATCH");
                                    iArrB = null;
                                } catch (Throwable unused4) {
                                    iArrB = null;
                                }
                                if (iArrB != null) {
                                    int i14 = iArrB[0];
                                    if (i14 > iArr[0]) {
                                        iArr[0] = i14;
                                        this.f6161i = str2;
                                    }
                                    int i15 = iArrB[1];
                                    if (i15 > iArr[1]) {
                                        iArr[1] = i15;
                                        this.f6162j = str2;
                                    }
                                    int i16 = iArrB[2];
                                    if (i16 > iArr[2]) {
                                        iArr[2] = i16;
                                        this.f6163k = str2;
                                    }
                                }
                            }
                        }
                        String strSubstring = strOptString.substring(1, strOptString.indexOf(34, 1));
                        if (C3411b4.i.Z.equals(strSubstring)) {
                            c10 = 2;
                            string = strSubstring;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(strSubstring);
                            sb2.append("  (");
                            c10 = 2;
                            sb2.append(strOptString.substring(strOptString.indexOf(34, 2) + 1));
                            sb2.append(" )");
                            string = sb2.toString();
                        }
                        if (jSONArray5.length() > 0) {
                            jSONArray5 = new JSONArray();
                        }
                        jSONArray5.put(strOptString);
                    } else {
                        c10 = 2;
                        if (TextUtils.isEmpty(string)) {
                            jSONArray3.put(strOptString);
                        } else {
                            jSONArray5.put(strOptString);
                        }
                    }
                }
            }
            c10 = 2;
        }
        if (jSONArray2.length() > 0) {
            this.f6165m = jSONArray3;
            try {
                JSONObject jSONObject = new JSONObject();
                this.f6166n = jSONObject;
                jSONObject.put("thread_all_count", jSONArray2.length());
                this.f6166n.put("thread_stacks", jSONArray2);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
    }

    @Nullable
    private int[] b(@NonNull JSONArray jSONArray) throws IllegalArgumentException {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String strOptString = jSONArray.optString(i10);
            int iIndexOf = (strOptString == null || strOptString.isEmpty()) ? -1 : strOptString.indexOf("utm=");
            if (iIndexOf > 0) {
                if (this.C == null) {
                    this.C = Pattern.compile("[^0-9]+");
                }
                String[] strArrSplit = this.C.split(strOptString.substring(iIndexOf));
                if (strArrSplit == null || strArrSplit.length < 2) {
                    return null;
                }
                int iIntValue = Integer.decode(strArrSplit[1]).intValue();
                int iIntValue2 = Integer.decode(strArrSplit[2]).intValue();
                return new int[]{iIntValue, iIntValue2, iIntValue + iIntValue2};
            }
        }
        return null;
    }

    private static String b(float f10) {
        return a(f10 / 100.0f);
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : l.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    }

    private boolean a(String str) {
        if (this.B == null) {
            JSONArray jSONArrayB = com.apm.insight.runtime.a.b();
            if (jSONArrayB != null) {
                this.B = new LinkedList();
                this.f6164l = jSONArrayB.optString(0);
                for (int i10 = 1; i10 < jSONArrayB.length(); i10++) {
                    try {
                        this.B.add(Pattern.compile(jSONArrayB.optString(i10)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.B == null) {
                LinkedList linkedList = new LinkedList();
                this.B = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.B.add(Pattern.compile("^default_npth_thread$"));
                this.B.add(Pattern.compile("^RenderThread$"));
                this.B.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.B.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.f6167o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", jSONArrayB);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x01fa, code lost:
    
        if (r3 != 5) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0233 A[PHI: r27
      0x0233: PHI (r27v3 char) = (r27v2 char), (r27v17 char) binds: [B:126:0x022e, B:116:0x0201] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0240 A[PHI: r27
      0x0240: PHI (r27v4 char) = (r27v3 char), (r27v18 char) binds: [B:129:0x023b, B:115:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x024a A[PHI: r27
      0x024a: PHI (r27v14 char) = (r27v4 char), (r27v19 char) binds: [B:132:0x0246, B:113:0x01fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b0 A[LOOP:2: B:100:0x01e4->B:154:0x02b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03cc A[EDGE_INSN: B:240:0x03cc->B:205:0x03cc BREAK  A[LOOP:0: B:3:0x0044->B:207:0x03e2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02b8 A[EDGE_INSN: B:244:0x02b8->B:155:0x02b8 BREAK  A[LOOP:2: B:100:0x01e4->B:154:0x02b0], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r29, org.json.JSONObject r30) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(java.lang.String, org.json.JSONObject):void");
    }

    private static void a(HashMap<String, Float> map, JSONObject jSONObject, String str) throws JSONException {
        String strConcat = "npth_anr_".concat(String.valueOf(str));
        if (map.isEmpty()) {
            jSONObject.put(strConcat + "_total", "not found");
            return;
        }
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("user")) {
                fFloatValue += entry.getValue().floatValue();
            } else if (key.endsWith("kernel")) {
                fFloatValue2 += entry.getValue().floatValue();
            } else if (key.endsWith("iowait")) {
                fFloatValue3 += entry.getValue().floatValue();
            } else if (key.endsWith("irq")) {
                fFloatValue4 += entry.getValue().floatValue();
            } else if (key.endsWith("softirq")) {
                fFloatValue5 += entry.getValue().floatValue();
            }
        }
        float f10 = fFloatValue + fFloatValue2 + fFloatValue3 + fFloatValue4 + fFloatValue5;
        jSONObject.put(strConcat + "_total", b(f10));
        jSONObject.put(strConcat + "_kernel_user_ratio", a(fFloatValue2, f10));
        jSONObject.put(strConcat + "_iowait_user_ratio", a(fFloatValue3, f10));
    }

    private static String a(float f10, float f11) {
        if (f11 > 0.0f) {
            return a(f10 / f11);
        }
        return f10 > 0.0f ? "100%" : "0%";
    }

    private static String a(float f10) {
        if (f10 <= 0.0f) {
            return "0%";
        }
        if (f10 <= 0.1f) {
            return "0% - 10%";
        }
        if (f10 <= 0.3f) {
            return "10% - 30%";
        }
        if (f10 <= 0.6f) {
            return "30% - 60%";
        }
        if (f10 <= 0.9f) {
            return "60% - 90%";
        }
        return "90% - 100%";
    }
}
