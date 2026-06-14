package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.b;
import com.apm.insight.k.c;
import com.apm.insight.l.n;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.o;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C3411b4;
import com.ironsource.C3740ua;
import com.unity3d.ads.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f6401b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6402a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0128b f6406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<String, C0128b> f6407g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<File> f6403c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<File> f6404d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6405e = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f6408h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f6409i = new Runnable() { // from class: com.apm.insight.k.b.1
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.f();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f6410j = new Runnable() { // from class: com.apm.insight.k.b.2
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            b.this.d();
        }
    };

    /* JADX INFO: renamed from: com.apm.insight.k.b$b, reason: collision with other inner class name */
    static class C0128b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f6425a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f6428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        a f6429e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f6426b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<a> f6427c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f6430f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f6431g = 0;

        C0128b(String str) {
            this.f6425a = str;
        }
    }

    private b(Context context) {
        this.f6402a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() throws Throwable {
        if (this.f6408h || this.f6407g == null) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.f6402a)) {
            e();
        }
        if (this.f6405e == -1) {
            if (com.apm.insight.runtime.a.a() && com.apm.insight.runtime.a.f()) {
                this.f6405e = 1;
            } else {
                this.f6405e = 0;
            }
        }
        boolean z10 = this.f6405e == 1;
        com.apm.insight.runtime.f fVar = new com.apm.insight.runtime.f(this.f6402a);
        Iterator<C0128b> it = this.f6407g.values().iterator();
        while (it.hasNext()) {
            b(it.next(), z10, fVar);
        }
        Iterator<C0128b> it2 = this.f6407g.values().iterator();
        while (it2.hasNext()) {
            a(it2.next(), z10, fVar);
        }
        Iterator<C0128b> it3 = this.f6407g.values().iterator();
        while (it3.hasNext()) {
            com.apm.insight.l.f.a(com.apm.insight.l.j.a(this.f6402a, it3.next().f6425a));
        }
        fVar.a();
        com.apm.insight.runtime.b.a();
        e();
    }

    private void e() {
        this.f6408h = true;
        this.f6407g = null;
        NativeImpl.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() throws Throwable {
        if (this.f6408h) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.f6402a) || (System.currentTimeMillis() - com.apm.insight.e.j() <= 5000 && com.apm.insight.e.i().isApmExists() && !Npth.hasCrash())) {
            m.a().a(this.f6409i, 5000L);
        } else {
            d();
        }
    }

    private void g() {
        File[] fileArrListFiles = com.apm.insight.l.j.i(this.f6402a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (int i10 = 0; i10 < fileArrListFiles.length && i10 < 5; i10++) {
            File file = fileArrListFiles[i10];
            if (file.getName().endsWith(".atmp")) {
                com.apm.insight.a.a.a();
                file.getAbsolutePath();
            } else {
                try {
                    com.apm.insight.f.b bVarC = com.apm.insight.l.f.c(file.getAbsolutePath());
                    if (bVarC != null) {
                        if (bVarC.b() != null) {
                            bVarC.b().put("upload_scene", "launch_scan");
                        }
                        if (e.a(e.d(), bVarC.e(), bVarC.d(), bVarC.f(), bVarC.g())) {
                            com.apm.insight.l.f.a(file);
                            String strC = bVarC.c();
                            if (!TextUtils.isEmpty(strC)) {
                                com.apm.insight.l.f.a(new File(strC));
                            }
                        }
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
            }
        }
    }

    public static b a() {
        if (f6401b == null) {
            synchronized (b.class) {
                try {
                    if (f6401b == null) {
                        f6401b = new b(com.apm.insight.e.g());
                    }
                } finally {
                }
            }
        }
        return f6401b;
    }

    public final void b() {
        try {
            if (!this.f6408h && com.apm.insight.l.a.b(com.apm.insight.e.g())) {
                m.a().a(this.f6410j);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        return this.f6408h;
    }

    private void b(HashMap<String, C0128b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.d(this.f6402a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i10 = 0; i10 < fileArrListFiles.length && i10 < 5; i10++) {
            File file = fileArrListFiles[i10];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0128b c0128b = map.get(name);
                    if (c0128b == null) {
                        c0128b = new C0128b(name);
                        map.put(name, c0128b);
                    }
                    c0128b.f6427c.add(new a(file, CrashType.NATIVE));
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        File f6420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f6421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f6422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        CrashType f6423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f6424e;

        a(File file, @Nullable CrashType crashType) {
            this.f6421b = -1L;
            this.f6422c = -1L;
            this.f6420a = file;
            this.f6423d = crashType;
            this.f6424e = file.getName();
        }

        a(File file, long j10, @Nullable CrashType crashType) {
            this.f6422c = -1L;
            this.f6420a = file;
            this.f6421b = j10;
            this.f6423d = crashType;
            this.f6424e = file.getName();
        }
    }

    public final void a(boolean z10) throws Throwable {
        if (!Npth.isStopUpload() && z10) {
            if (this.f6406f == null) {
                this.f6406f = new C0128b("old_uuid");
                HashMap<String, C0128b> map = new HashMap<>();
                this.f6407g = map;
                a(map);
                a(this.f6407g, this.f6406f);
                com.apm.insight.l.f.a(com.apm.insight.l.j.b(this.f6402a));
                b(this.f6407g);
                b(this.f6406f, true, null);
                a(this.f6406f, true, null);
                this.f6406f = null;
                if (this.f6407g.isEmpty()) {
                    e();
                } else {
                    f();
                }
            }
            g();
            com.apm.insight.a.c();
        }
    }

    private void b(final C0128b c0128b, boolean z10, @Nullable com.apm.insight.runtime.f fVar) {
        Iterator<a> it;
        boolean z11;
        JSONObject jSONObjectA;
        if (c0128b.f6427c.size() <= 1 && c0128b.f6427c.isEmpty()) {
            c0128b.f6429e = c0128b.f6428d;
            return;
        }
        boolean zB = com.apm.insight.l.k.b(this.f6402a);
        c0128b.f6429e = c0128b.f6428d;
        com.apm.insight.nativecrash.a aVar = new com.apm.insight.nativecrash.a(this.f6402a);
        Iterator<a> it2 = c0128b.f6427c.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            final File file = next.f6420a;
            try {
                aVar.a(file);
                jSONObjectA = a(aVar);
            } catch (Throwable th) {
                th = th;
                it = it2;
            }
            if (jSONObjectA != null && jSONObjectA.length() != 0) {
                if (jSONObjectA.length() != 0) {
                    if (!z10) {
                        long jOptLong = jSONObjectA.optLong("crash_time");
                        try {
                            a aVar2 = c0128b.f6429e;
                            if (aVar2 == null) {
                                c0128b.f6429e = next;
                                c0128b.f6430f = true;
                                if (fVar == null || fVar.a(BuildConfig.FLAVOR)) {
                                    it = it2;
                                    z11 = zB;
                                } else {
                                    aVar.i();
                                }
                            } else {
                                it = it2;
                                try {
                                    if (c0128b.f6430f) {
                                        z11 = zB;
                                    } else {
                                        z11 = zB;
                                        try {
                                            if (jOptLong < aVar2.f6421b) {
                                                c0128b.f6429e = next;
                                                if (fVar != null && !fVar.a(BuildConfig.FLAVOR)) {
                                                    aVar.i();
                                                    zB = z11;
                                                    it2 = it;
                                                } else {
                                                    a(file);
                                                    c0128b.f6430f = true;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            com.apm.insight.c.a();
                                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                            com.apm.insight.l.f.a(file);
                                            zB = z11;
                                            it2 = it;
                                        }
                                    }
                                    com.apm.insight.entity.a.a(jSONObjectA, "filters", C3740ua.f39571b, String.valueOf(jSONObjectA.optJSONObject("header").opt(C3740ua.f39571b)));
                                    jSONObjectA.optJSONObject("header").put(C3740ua.f39571b, 2010);
                                } catch (Throwable th3) {
                                    th = th3;
                                    z11 = zB;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            it = it2;
                            z11 = zB;
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                            com.apm.insight.l.f.a(file);
                            zB = z11;
                            it2 = it;
                        }
                    } else {
                        it = it2;
                        z11 = zB;
                        if (fVar != null && !fVar.a(BuildConfig.FLAVOR)) {
                            aVar.i();
                        }
                    }
                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0128b.f6425a);
                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                    if (z11) {
                        try {
                            c.a aVar3 = new c.a(jSONObjectA, CrashType.NATIVE);
                            com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar3.c(), aVar3.a(), o.a().b(aVar3.b() == -1 ? System.currentTimeMillis() : aVar3.b())), new b.a() { // from class: com.apm.insight.k.b.4
                                @Override // com.apm.insight.entity.b.a
                                public final void a(JSONObject jSONObject) {
                                    d.a();
                                    d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.f6402a, c0128b.f6425a));
                                }
                            });
                            if (!aVar.i()) {
                                aVar.f();
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                            com.apm.insight.l.f.a(file);
                        }
                    }
                    c.a(CrashType.NATIVE, jSONObjectA);
                } else {
                    it = it2;
                    z11 = zB;
                }
                zB = z11;
                it2 = it;
            } else {
                it = it2;
                z11 = zB;
                aVar.i();
                zB = z11;
                it2 = it;
            }
        }
    }

    private void a(HashMap<String, C0128b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.f(this.f6402a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i10 = 0; i10 < fileArrListFiles.length && i10 < 5; i10++) {
            File file = fileArrListFiles[i10];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith(RequestConfiguration.MAX_AD_CONTENT_RATING_G)) {
                    String name = file.getName();
                    C0128b c0128b = map.get(name);
                    if (c0128b == null) {
                        c0128b = new C0128b(name);
                        map.put(name, c0128b);
                    }
                    JSONArray jSONArrayA = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.l(file), com.apm.insight.l.j.m(file));
                    int length = jSONArrayA.length();
                    c0128b.f6431g = length;
                    if (length > 0) {
                        try {
                            com.apm.insight.l.f.a(com.apm.insight.l.j.n(file), jSONArrayA);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d5 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:9:0x0023, B:11:0x0031, B:14:0x0039, B:17:0x0041, B:20:0x0051, B:22:0x0057, B:23:0x005c, B:25:0x0068, B:27:0x0073, B:31:0x008d, B:57:0x00d7, B:59:0x00df, B:60:0x00e7, B:62:0x00f2, B:70:0x010a, B:65:0x00fc, B:67:0x0100, B:69:0x0108, B:54:0x00cf, B:55:0x00d2, B:56:0x00d5, B:38:0x00a6, B:41:0x00b0, B:44:0x00ba, B:71:0x0110, B:72:0x012d, B:29:0x007f), top: B:79:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:9:0x0023, B:11:0x0031, B:14:0x0039, B:17:0x0041, B:20:0x0051, B:22:0x0057, B:23:0x005c, B:25:0x0068, B:27:0x0073, B:31:0x008d, B:57:0x00d7, B:59:0x00df, B:60:0x00e7, B:62:0x00f2, B:70:0x010a, B:65:0x00fc, B:67:0x0100, B:69:0x0108, B:54:0x00cf, B:55:0x00d2, B:56:0x00d5, B:38:0x00a6, B:41:0x00b0, B:44:0x00ba, B:71:0x0110, B:72:0x012d, B:29:0x007f), top: B:79:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f2 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:9:0x0023, B:11:0x0031, B:14:0x0039, B:17:0x0041, B:20:0x0051, B:22:0x0057, B:23:0x005c, B:25:0x0068, B:27:0x0073, B:31:0x008d, B:57:0x00d7, B:59:0x00df, B:60:0x00e7, B:62:0x00f2, B:70:0x010a, B:65:0x00fc, B:67:0x0100, B:69:0x0108, B:54:0x00cf, B:55:0x00d2, B:56:0x00d5, B:38:0x00a6, B:41:0x00b0, B:44:0x00ba, B:71:0x0110, B:72:0x012d, B:29:0x007f), top: B:79:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.util.HashMap<java.lang.String, com.apm.insight.k.b.C0128b> r17, com.apm.insight.k.b.C0128b r18) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.b.a(java.util.HashMap, com.apm.insight.k.b$b):void");
    }

    private static JSONObject a(com.apm.insight.nativecrash.a aVar) {
        JSONObject jSONObjectB = aVar.b();
        if (jSONObjectB != null && jSONObjectB.length() != 0) {
            return jSONObjectB;
        }
        if (com.apm.insight.e.d()) {
            aVar.j();
        }
        if (!aVar.a()) {
            aVar.i();
            return null;
        }
        if (!aVar.d()) {
            aVar.i();
            return null;
        }
        if (aVar.e()) {
            aVar.i();
            return null;
        }
        aVar.c();
        return aVar.h();
    }

    private void a(final C0128b c0128b, boolean z10, @Nullable com.apm.insight.runtime.f fVar) {
        Iterator<a> it;
        final File file;
        CrashType crashType;
        if (c0128b.f6426b.isEmpty()) {
            return;
        }
        if (c0128b.f6429e == null) {
            c0128b.f6429e = c0128b.f6428d;
        }
        for (Iterator<a> it2 = c0128b.f6426b.iterator(); it2.hasNext(); it2 = it) {
            a next = it2.next();
            try {
                File file2 = next.f6420a;
                CrashType crashType2 = next.f6423d;
                it = it2;
                try {
                    final com.apm.insight.f.b bVarA = a(file2, crashType2, c0128b.f6425a, next.f6421b, next.f6422c);
                    if (bVarA == null) {
                        com.apm.insight.l.f.a(file2);
                    } else {
                        JSONObject jSONObjectB = bVarA.b();
                        if (jSONObjectB == null) {
                            com.apm.insight.l.f.a(file2);
                        } else {
                            JSONObject jSONObjectOptJSONObject = jSONObjectB.optJSONObject("header");
                            if (jSONObjectOptJSONObject == null) {
                                com.apm.insight.l.f.a(file2);
                            } else {
                                if (crashType2 == null) {
                                    file = file2;
                                    if (new File(file, file2.getName()).exists() || file.getName().split("_").length < 5) {
                                        if (e.b(bVarA.a(), jSONObjectB.toString()).a()) {
                                            com.apm.insight.l.f.a(file);
                                        }
                                    }
                                } else {
                                    file = file2;
                                }
                                File fileA = com.apm.insight.entity.b.a(file);
                                if (!fileA.exists()) {
                                    com.apm.insight.l.f.a(file);
                                } else {
                                    try {
                                        JSONArray jSONArray = new JSONArray(com.apm.insight.l.f.a(fileA, "\n"));
                                        JSONObject jSONObjectOptJSONObject2 = crashType2 == CrashType.LAUNCH ? ((JSONArray) jSONObjectB.opt("data")).optJSONObject(0) : jSONObjectB;
                                        if ((!z10 && c0128b.f6429e != next) || next.f6424e.contains("ignore")) {
                                            try {
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", C3740ua.f39571b, String.valueOf(jSONObjectOptJSONObject.opt(C3740ua.f39571b)));
                                                crashType = crashType2;
                                                try {
                                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", "has_ignore", String.valueOf(next.f6424e.contains("ignore")));
                                                    jSONObjectOptJSONObject.put(C3740ua.f39571b, 2010);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    com.apm.insight.c.a();
                                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                crashType = crashType2;
                                            }
                                        } else {
                                            crashType = crashType2;
                                            if (fVar != null && !fVar.a(jSONObjectOptJSONObject2.optString("crash_md5", BuildConfig.FLAVOR))) {
                                                com.apm.insight.l.f.a(next.f6420a);
                                            }
                                        }
                                        com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", "start_uuid", c0128b.f6425a);
                                        com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", "leak_threads_count", String.valueOf(c0128b.f6431g));
                                        com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, "filters", "crash_thread_name", jSONObjectOptJSONObject2.optString("crash_thread_name", "unknown"));
                                        try {
                                            com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new b.a() { // from class: com.apm.insight.k.b.3
                                                @Override // com.apm.insight.entity.b.a
                                                public final void a(JSONObject jSONObject) {
                                                    e.a(bVarA.a(), jSONObject.toString(), new File(file, "logZip"), com.apm.insight.l.j.a(b.this.f6402a, c0128b.f6425a));
                                                }
                                            });
                                            if (!com.apm.insight.l.f.a(file)) {
                                                com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file.getAbsolutePath()));
                                            }
                                            c.a(crashType, jSONObjectB);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            com.apm.insight.c.a();
                                            com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                            com.apm.insight.l.f.a(next.f6420a);
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                    com.apm.insight.l.f.a(next.f6420a);
                }
            } catch (Throwable th5) {
                th = th5;
                it = it2;
            }
        }
    }

    private static boolean a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    private com.apm.insight.f.b a(File file, CrashType crashType, String str, long j10, long j11) {
        com.apm.insight.f.b bVar;
        try {
            try {
                if (file.isFile()) {
                    com.apm.insight.l.f.a(file);
                    return null;
                }
                boolean z10 = crashType == CrashType.LAUNCH;
                if (crashType == null) {
                    try {
                        return com.apm.insight.l.f.b(new File(file, file.getName()).getAbsolutePath());
                    } catch (Throwable th) {
                        th = th;
                        bVar = null;
                        com.apm.insight.l.f.a(file);
                        com.apm.insight.c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                        return bVar;
                    }
                }
                com.apm.insight.f.b bVarA = com.apm.insight.l.f.a(file, crashType);
                try {
                    JSONObject jSONObjectB = bVarA.b();
                    try {
                        if (bVarA.b() != null) {
                            if (crashType == CrashType.ANR) {
                                return bVarA;
                            }
                            jSONObjectB.put("crash_time", j10);
                            jSONObjectB.put("app_start_time", j11);
                            JSONObject jSONObjectOptJSONObject = jSONObjectB.optJSONObject("header");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = Header.a(j10).f();
                            } else if (z10) {
                                jSONObjectB.remove("header");
                            }
                            String strOptString = jSONObjectOptJSONObject.optString("sdk_version_name", null);
                            if (strOptString == null) {
                                strOptString = "2008-20250701130429";
                            }
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "sdk_version", strOptString);
                            JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("logcat");
                            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                                jSONObjectB.put("logcat", com.apm.insight.runtime.h.a(str));
                            }
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_dump", "true");
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_logcat", String.valueOf(!com.apm.insight.a.a(jSONObjectB, "logcat")));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "memory_leak", String.valueOf(com.apm.insight.entity.a.a(str)));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "fd_leak", String.valueOf(com.apm.insight.entity.a.b(str)));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "threads_leak", String.valueOf(com.apm.insight.entity.a.c(str)));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_64_devices", String.valueOf(Header.a()));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_64_runtime", String.valueOf(NativeImpl.f()));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_x86_devices", String.valueOf(Header.b()));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(str).exists()));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_root", String.valueOf(com.apm.insight.nativecrash.a.k()));
                            jSONObjectB.put("launch_did", com.apm.insight.i.a.a(this.f6402a));
                            jSONObjectB.put("crash_uuid", file.getName());
                            try {
                                long j12 = Long.parseLong(com.apm.insight.runtime.b.a(j10, str));
                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "lastAliveTime", Math.abs(j12 - j10) < 60000 ? "< 60s" : "> 60s");
                                jSONObjectB.put("lastAliveTime", String.valueOf(j12));
                            } catch (Throwable unused) {
                                jSONObjectB.put("lastAliveTime", "unknown");
                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "lastAliveTime", "unknown");
                            }
                            jSONObjectB.put("has_dump", "true");
                            if (jSONObjectB.opt(C3411b4.a.f36534k) == null) {
                                com.apm.insight.e.g();
                                com.apm.insight.entity.a.a(jSONObjectB, n.a());
                            }
                            if (Header.b(jSONObjectOptJSONObject)) {
                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "unauthentic_version", "unauthentic_version");
                            }
                            com.apm.insight.entity.d.b(jSONObjectB);
                            bVarA.b().put("upload_scene", "launch_scan");
                            if (z10) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObjectB.put("event_type", "start_crash");
                                jSONObjectB.put("stack", jSONObjectB.remove("data"));
                                jSONObject.put("data", new JSONArray().put(jSONObjectB));
                                jSONObject.put("header", jSONObjectOptJSONObject);
                                bVarA.a(jSONObject);
                            } else {
                                jSONObjectB.put("isJava", 1);
                            }
                        } else {
                            com.apm.insight.l.f.a(file);
                        }
                        return bVarA;
                    } catch (Throwable th2) {
                        th = th2;
                        bVar = bVarA;
                        com.apm.insight.l.f.a(file);
                        com.apm.insight.c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                        return bVar;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            bVar = null;
        }
        com.apm.insight.l.f.a(file);
        com.apm.insight.c.a();
        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
        return bVar;
    }
}
