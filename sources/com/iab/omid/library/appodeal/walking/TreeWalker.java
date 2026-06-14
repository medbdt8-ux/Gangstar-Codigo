package com.iab.omid.library.appodeal.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.appodeal.internal.j;
import com.iab.omid.library.appodeal.processor.a;
import com.iab.omid.library.appodeal.utils.f;
import com.iab.omid.library.appodeal.utils.h;
import com.iab.omid.library.appodeal.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class TreeWalker implements a.InterfaceC0378a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static TreeWalker f32601i = new TreeWalker();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Handler f32602j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Handler f32603k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Runnable f32604l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Runnable f32605m = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32607b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f32613h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f32606a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32608c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.iab.omid.library.appodeal.weakreference.a> f32609d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.appodeal.walking.a f32611f = new com.iab.omid.library.appodeal.walking.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.appodeal.processor.b f32610e = new com.iab.omid.library.appodeal.processor.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.iab.omid.library.appodeal.walking.b f32612g = new com.iab.omid.library.appodeal.walking.b(new com.iab.omid.library.appodeal.walking.async.c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i10, long j10);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i10, long j10);
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f32612g.b();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().l();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f32603k != null) {
                TreeWalker.f32603k.post(TreeWalker.f32604l);
                TreeWalker.f32603k.postDelayed(TreeWalker.f32605m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f32613h);
    }

    private void e() {
        this.f32607b = 0;
        this.f32609d.clear();
        this.f32608c = false;
        Iterator<com.iab.omid.library.appodeal.adsession.a> it = com.iab.omid.library.appodeal.internal.c.c().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().g()) {
                this.f32608c = true;
                break;
            }
        }
        this.f32613h = f.b();
    }

    public static TreeWalker getInstance() {
        return f32601i;
    }

    private void i() {
        if (f32603k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f32603k = handler;
            handler.post(f32604l);
            f32603k.postDelayed(f32605m, 200L);
        }
    }

    private void k() {
        Handler handler = f32603k;
        if (handler != null) {
            handler.removeCallbacks(f32605m);
            f32603k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        e();
        f();
        d();
        j.b().a();
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f32606a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f32606a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    void f() {
        this.f32611f.e();
        long jB = f.b();
        com.iab.omid.library.appodeal.processor.a aVarA = this.f32610e.a();
        if (this.f32611f.b().size() > 0) {
            for (String str : this.f32611f.b()) {
                JSONObject jSONObjectA = aVarA.a(null);
                a(str, this.f32611f.a(str), jSONObjectA);
                com.iab.omid.library.appodeal.utils.c.b(jSONObjectA);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f32612g.a(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f32611f.c().size() > 0) {
            JSONObject jSONObjectA2 = aVarA.a(null);
            a(null, aVarA, jSONObjectA2, com.iab.omid.library.appodeal.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.appodeal.utils.c.b(jSONObjectA2);
            this.f32612g.b(jSONObjectA2, this.f32611f.c(), jB);
            if (this.f32608c) {
                Iterator<com.iab.omid.library.appodeal.adsession.a> it = com.iab.omid.library.appodeal.internal.c.c().a().iterator();
                while (it.hasNext()) {
                    it.next().a(this.f32609d);
                }
            }
        } else {
            this.f32612g.b();
        }
        this.f32611f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f32606a.clear();
        f32602j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f32606a.contains(treeWalkerTimeLogger)) {
            this.f32606a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f32606a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f32606a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f32607b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f32607b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String strC = this.f32611f.c(view);
        if (strC == null) {
            return false;
        }
        com.iab.omid.library.appodeal.utils.c.a(jSONObject, strC);
        com.iab.omid.library.appodeal.utils.c.a(jSONObject, Boolean.valueOf(this.f32611f.e(view)));
        com.iab.omid.library.appodeal.utils.c.b(jSONObject, Boolean.valueOf(this.f32611f.c(strC)));
        this.f32611f.d();
        return true;
    }

    private void a(View view, com.iab.omid.library.appodeal.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.appodeal.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.appodeal.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.appodeal.processor.a.InterfaceC0378a
    public void a(View view, com.iab.omid.library.appodeal.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.appodeal.walking.c cVarD;
        if (h.f(view) && (cVarD = this.f32611f.d(view)) != com.iab.omid.library.appodeal.walking.c.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = aVar.a(view);
            com.iab.omid.library.appodeal.utils.c.a(jSONObject, jSONObjectA);
            if (!b(view, jSONObjectA)) {
                boolean z11 = z10 || a(view, jSONObjectA);
                if (this.f32608c && cVarD == com.iab.omid.library.appodeal.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f32609d.add(new com.iab.omid.library.appodeal.weakreference.a(view));
                }
                a(view, aVar, jSONObjectA, cVarD, z11);
            }
            this.f32607b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.appodeal.processor.a aVarB = this.f32610e.b();
        String strB = this.f32611f.b(str);
        if (strB != null) {
            JSONObject jSONObjectA = aVarB.a(view);
            com.iab.omid.library.appodeal.utils.c.a(jSONObjectA, str);
            com.iab.omid.library.appodeal.utils.c.b(jSONObjectA, strB);
            com.iab.omid.library.appodeal.utils.c.a(jSONObject, jSONObjectA);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0380a c0380aB = this.f32611f.b(view);
        if (c0380aB == null) {
            return false;
        }
        com.iab.omid.library.appodeal.utils.c.a(jSONObject, c0380aB);
        return true;
    }
}
