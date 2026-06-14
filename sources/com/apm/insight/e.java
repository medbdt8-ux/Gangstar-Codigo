package com.apm.insight;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.g;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f6281a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Application f6282b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f6283c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f6284d = "default";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f6285e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static com.apm.insight.nativecrash.b f6286f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile ConcurrentHashMap<Integer, String> f6289i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile String f6294n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ConfigManager f6287g = new ConfigManager();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f6288h = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static g f6290j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile String f6291k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Object f6292l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile int f6293m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f6295o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f6296p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static boolean f6297q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f6298r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f6299s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f6300t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f6301u = true;

    public static com.apm.insight.nativecrash.b a() {
        if (f6286f == null) {
            f6286f = g.a(f6281a);
        }
        return f6286f;
    }

    public static a b() {
        return f6288h;
    }

    public static g c() {
        if (f6290j == null) {
            synchronized (e.class) {
                f6290j = new g();
            }
        }
        return f6290j;
    }

    public static void d(boolean z10) {
        f6299s = z10;
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
    }

    public static String f() {
        if (f6291k == null) {
            synchronized (f6292l) {
                try {
                    if (f6291k == null) {
                        f6291k = Long.toHexString(new Random().nextLong()) + "U";
                    }
                } finally {
                }
            }
        }
        return f6291k;
    }

    public static Context g() {
        return f6281a;
    }

    public static Application h() {
        return f6282b;
    }

    public static ConfigManager i() {
        return f6287g;
    }

    public static long j() {
        return f6283c;
    }

    public static String k() {
        return f6284d;
    }

    public static void l() {
        f6295o = 1;
    }

    public static int m() {
        return f6295o;
    }

    public static boolean n() {
        return f6285e;
    }

    static void o() {
        f6285e = true;
    }

    public static ConcurrentHashMap<Integer, String> p() {
        return f6289i;
    }

    public static int q() {
        return f6293m;
    }

    public static String r() {
        return f6294n;
    }

    public static boolean s() {
        return f6296p;
    }

    public static boolean t() {
        return f6297q;
    }

    public static boolean u() {
        return f6298r;
    }

    public static boolean v() {
        return f6299s;
    }

    public static boolean w() {
        return f6301u;
    }

    public static boolean x() {
        return f6300t;
    }

    static void b(int i10, String str) {
        f6293m = i10;
        f6294n = str;
    }

    public static boolean d() {
        if (!f6287g.isDebugMode()) {
            return false;
        }
        Object obj = a().a().get("channel");
        return (obj == null ? "unknown" : String.valueOf(obj)).contains("local_test");
    }

    public static void e(boolean z10) {
        f6301u = z10;
    }

    public static void a(com.apm.insight.nativecrash.b bVar) {
        f6286f = bVar;
    }

    public static void b(boolean z10) {
        f6297q = z10;
    }

    public static void a(Application application) {
        if (application != null) {
            f6282b = application;
        }
    }

    public static void a(Application application, Context context) {
        if (f6282b == null) {
            f6283c = System.currentTimeMillis();
            f6281a = context;
            f6282b = application;
            f6291k = Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        }
    }

    public static void c(boolean z10) {
        f6298r = z10;
    }

    public static void f(boolean z10) {
        f6300t = z10;
    }

    static void a(Application application, Context context, ICommonParams iCommonParams) {
        a(application, context);
        f6286f = new com.apm.insight.nativecrash.b(f6281a, iCommonParams, a());
    }

    public static String a(long j10, CrashType crashType, boolean z10, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j10);
        sb2.append("_");
        sb2.append(crashType.getName());
        sb2.append('_');
        sb2.append(f());
        sb2.append('_');
        sb2.append(z10 ? "oom_" : "normal_");
        sb2.append(f6283c);
        sb2.append('_');
        sb2.append(z11 ? "ignore_" : "normal_");
        sb2.append(Long.toHexString(new Random().nextLong()));
        sb2.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        return sb2.toString();
    }

    static void a(String str) {
        f6284d = str;
    }

    static void a(int i10, String str) {
        if (f6289i == null) {
            synchronized (e.class) {
                try {
                    if (f6289i == null) {
                        f6289i = new ConcurrentHashMap<>();
                    }
                } finally {
                }
            }
        }
        f6289i.put(Integer.valueOf(i10), str);
    }

    public static void a(boolean z10) {
        f6296p = z10;
    }
}
