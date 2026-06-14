package com.ironsource;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.C3411b4;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import java.lang.Thread;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.o4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3633o4 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f38558k = "1.0.6";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f38559l = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3805y7 f38560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f38562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f38563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ContextProvider f38565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f38566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f38567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f38568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38569j;

    /* JADX INFO: renamed from: com.ironsource.o4$a */
    class a implements InterfaceC3406b {
        a() {
        }

        @Override // com.ironsource.InterfaceC3406b
        public void a() {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            StringBuilder sb2 = new StringBuilder(128);
            for (Thread thread : allStackTraces.keySet()) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    sb2.append("*** Thread Name ");
                    sb2.append(thread.getName());
                    sb2.append(" Thread ID ");
                    sb2.append(thread.getId());
                    sb2.append(" ");
                    sb2.append("(");
                    sb2.append(thread.getState().toString());
                    sb2.append(")");
                    sb2.append(" ***\n");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb2.append(stackTraceElement.toString());
                        sb2.append(" ");
                        sb2.append(thread.getState().toString());
                        sb2.append("\n");
                    }
                }
            }
            C3633o4.f38559l = sb2.toString();
        }

        @Override // com.ironsource.InterfaceC3406b
        public void b() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.o4$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f38571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f38572b;

        b(Context context, String str) {
            this.f38571a = context;
            this.f38572b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strI = C3633o4.this.f38560a.I(this.f38571a);
                if (!TextUtils.isEmpty(strI)) {
                    C3633o4.this.f38562c = strI;
                }
                String strB = C3633o4.this.f38560a.b(this.f38571a);
                if (!TextUtils.isEmpty(strB)) {
                    C3633o4.this.f38564e = strB;
                }
                SharedPreferences.Editor editorEdit = this.f38571a.getSharedPreferences("CRep", 0).edit();
                editorEdit.putString("String1", C3633o4.this.f38562c);
                editorEdit.putString("sId", this.f38572b);
                editorEdit.apply();
            } catch (Exception e10) {
                IronLog.INTERNAL.error(e10.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.o4$c */
    class c extends RunnableC3650p4 {
        c(JSONObject jSONObject) {
            super(jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.o4$d */
    @SuppressLint({"StaticFieldLeak"})
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static volatile C3633o4 f38575a = new C3633o4();

        private d() {
        }
    }

    String e() {
        return this.f38568i;
    }

    private C3633o4() {
        this.f38569j = false;
        this.f38560a = Ib.U().i();
        this.f38565f = ContextProvider.getInstance();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.f38566g = defaultUncaughtExceptionHandler;
        this.f38568i = " ";
        this.f38567h = "https://o-crash.mediation.unity3d.com/reporter";
        Thread.setDefaultUncaughtExceptionHandler(new C3597m4(defaultUncaughtExceptionHandler));
    }

    static List<M5> c() {
        return null;
    }

    public static C3633o4 d() {
        return d.f38575a;
    }

    public void a(HashSet<String> hashSet, String str, String str2, boolean z10, String str3, int i10, boolean z11) {
        Context applicationContext = this.f38565f.getApplicationContext();
        if (applicationContext != null) {
            Log.d("automation_log", "init ISCrashReporter");
            if (!TextUtils.isEmpty(str2)) {
                this.f38568i = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                this.f38567h = str;
            }
            this.f38563d = str3;
            if (z10) {
                new C3388a(i10).a(z11).b(true).a(new a()).start();
            }
            a(applicationContext, hashSet);
            new Thread(new b(applicationContext, str3)).start();
        }
        this.f38569j = true;
        IronLog.INTERNAL.verbose("initialized");
    }

    public String b() {
        return f38558k;
    }

    public void a(Throwable th) {
        IronLog.INTERNAL.verbose("isInitialized=" + this.f38569j);
        if (!this.f38569j || th == null) {
            return;
        }
        new M5(new C3616n4(th).b(), "" + System.currentTimeMillis(), "Caught_IS_Crash").a();
    }

    private void a(Context context, HashSet<String> hashSet) {
        String strA = a(a());
        if (strA.equals("none")) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("CRep", 0);
        String string = sharedPreferences.getString("String1", this.f38562c);
        String string2 = sharedPreferences.getString("sId", this.f38563d);
        List<M5> listB = F4.b();
        IronLog.INTERNAL.verbose("reportList size " + listB.size());
        for (M5 m52 : listB) {
            JSONObject jSONObject = new JSONObject();
            String strB = m52.b();
            String strE = m52.e();
            String strD = m52.d();
            String packageName = context.getPackageName();
            JSONObject jSONObject2 = new JSONObject();
            try {
                ActivityManager.MemoryInfo memoryInfoN = this.f38560a.n(context);
                if (memoryInfoN != null) {
                    jSONObject2.put("availRam", this.f38560a.c(memoryInfoN));
                    jSONObject2.put(N6.f35448x, this.f38560a.b(memoryInfoN));
                    jSONObject2.put("mThreshold", this.f38560a.a(memoryInfoN));
                }
                String strT = this.f38560a.t();
                if (strT != null) {
                    jSONObject2.put(N6.f35454z, strT);
                }
                jSONObject2.put("crashDate", strB);
                jSONObject2.put("stacktraceCrash", strE);
                jSONObject2.put("crashType", strD);
                jSONObject2.put("CrashReporterVersion", f38558k);
                jSONObject2.put(C3411b4.j.f36726q, "9.1.0");
                jSONObject2.put(C3411b4.j.f36736x, this.f38560a.c(context));
                jSONObject2.put(C3411b4.j.W, B1.b(context, packageName));
                jSONObject2.put(C3411b4.j.f36720n, this.f38560a.i());
                jSONObject2.put("network", strA);
                jSONObject2.put(C3411b4.j.f36724p, this.f38560a.e());
                jSONObject2.put("deviceModel", this.f38560a.l());
                jSONObject2.put("totalRam", this.f38560a.q(context));
                jSONObject2.put(Ya.f36183o, this.f38560a.f());
                jSONObject2.put("advertisingId", string);
                jSONObject2.put("deviceOEM", this.f38560a.q());
                jSONObject2.put("systemProperties", System.getProperties());
                jSONObject2.put("bundleId", packageName);
                jSONObject2.put("sId", string2);
                if (!TextUtils.isEmpty(this.f38564e)) {
                    jSONObject2.put(C3411b4.j.M, Boolean.parseBoolean(this.f38564e));
                }
                if (hashSet == null || hashSet.isEmpty()) {
                    jSONObject = jSONObject2;
                } else {
                    for (String str : hashSet) {
                        try {
                            if (jSONObject2.has(str)) {
                                jSONObject.put(str, jSONObject2.opt(str));
                            }
                        } catch (Exception e10) {
                            IronLog.INTERNAL.error(e10.toString());
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (jSONObject.length() == 0) {
                Log.d("ISCrashReport", " Is Empty");
            } else {
                new Thread(new c(jSONObject)).start();
            }
        }
        F4.a();
    }

    Context a() {
        return this.f38565f.getApplicationContext();
    }

    private String a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return "none";
            }
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            return networkCapabilities.hasTransport(0) ? X3.f36037g : "none";
        } catch (Exception e10) {
            IronLog.INTERNAL.error(e10.toString());
            return "none";
        }
    }
}
