package com.iab.omid.library.odeeoio.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.odeeoio.internal.j;
import com.iab.omid.library.odeeoio.processor.a;
import com.iab.omid.library.odeeoio.utils.f;
import com.iab.omid.library.odeeoio.utils.h;
import com.iab.omid.library.odeeoio.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class TreeWalker implements a.InterfaceC0410a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static TreeWalker f33801i = new TreeWalker();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Handler f33802j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Handler f33803k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Runnable f33804l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Runnable f33805m = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33807b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33813h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f33806a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33808c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.iab.omid.library.odeeoio.weakreference.a> f33809d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.odeeoio.walking.a f33811f = new com.iab.omid.library.odeeoio.walking.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.odeeoio.processor.b f33810e = new com.iab.omid.library.odeeoio.processor.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.iab.omid.library.odeeoio.walking.b f33812g = new com.iab.omid.library.odeeoio.walking.b(new com.iab.omid.library.odeeoio.walking.async.c());

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i10, long j10);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i10, long j10);
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f33812g.b();
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().l();
        }
    }

    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f33803k != null) {
                TreeWalker.f33803k.post(TreeWalker.f33804l);
                TreeWalker.f33803k.postDelayed(TreeWalker.f33805m, 200L);
            }
        }
    }

    private void d() {
        a(f.b() - this.f33813h);
    }

    private void e() {
        this.f33807b = 0;
        this.f33809d.clear();
        this.f33808c = false;
        Iterator<com.iab.omid.library.odeeoio.adsession.a> it = com.iab.omid.library.odeeoio.internal.c.c().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().e()) {
                this.f33808c = true;
                break;
            }
        }
        this.f33813h = f.b();
    }

    public static TreeWalker getInstance() {
        return f33801i;
    }

    private void i() {
        if (f33803k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f33803k = handler;
            handler.post(f33804l);
            f33803k.postDelayed(f33805m, 200L);
        }
    }

    private void k() {
        Handler handler = f33803k;
        if (handler != null) {
            handler.removeCallbacks(f33805m);
            f33803k = null;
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
        if (this.f33806a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f33806a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    public void f() {
        this.f33811f.e();
        long jB = f.b();
        com.iab.omid.library.odeeoio.processor.a aVarA = this.f33810e.a();
        if (this.f33811f.b().size() > 0) {
            for (String str : this.f33811f.b()) {
                JSONObject jSONObjectA = aVarA.a(null);
                a(str, this.f33811f.a(str), jSONObjectA);
                com.iab.omid.library.odeeoio.utils.c.b(jSONObjectA);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f33812g.a(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f33811f.c().size() > 0) {
            JSONObject jSONObjectA2 = aVarA.a(null);
            a(null, aVarA, jSONObjectA2, com.iab.omid.library.odeeoio.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.odeeoio.utils.c.b(jSONObjectA2);
            this.f33812g.b(jSONObjectA2, this.f33811f.c(), jB);
            if (this.f33808c) {
                Iterator<com.iab.omid.library.odeeoio.adsession.a> it = com.iab.omid.library.odeeoio.internal.c.c().a().iterator();
                while (it.hasNext()) {
                    it.next().a(this.f33809d);
                }
            }
        } else {
            this.f33812g.b();
        }
        this.f33811f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f33806a.clear();
        f33802j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f33806a.contains(treeWalkerTimeLogger)) {
            this.f33806a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f33806a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f33806a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f33807b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f33807b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String strC = this.f33811f.c(view);
        if (strC == null) {
            return false;
        }
        com.iab.omid.library.odeeoio.utils.c.a(jSONObject, strC);
        com.iab.omid.library.odeeoio.utils.c.a(jSONObject, Boolean.valueOf(this.f33811f.e(view)));
        com.iab.omid.library.odeeoio.utils.c.b(jSONObject, Boolean.valueOf(this.f33811f.c(strC)));
        this.f33811f.d();
        return true;
    }

    private void a(View view, com.iab.omid.library.odeeoio.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.odeeoio.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.odeeoio.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.odeeoio.processor.a.InterfaceC0410a
    public void a(View view, com.iab.omid.library.odeeoio.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.odeeoio.walking.c cVarD;
        if (h.f(view) && (cVarD = this.f33811f.d(view)) != com.iab.omid.library.odeeoio.walking.c.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = aVar.a(view);
            com.iab.omid.library.odeeoio.utils.c.a(jSONObject, jSONObjectA);
            if (!b(view, jSONObjectA)) {
                boolean z11 = z10 || a(view, jSONObjectA);
                if (this.f33808c && cVarD == com.iab.omid.library.odeeoio.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f33809d.add(new com.iab.omid.library.odeeoio.weakreference.a(view));
                }
                a(view, aVar, jSONObjectA, cVarD, z11);
            }
            this.f33807b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.odeeoio.processor.a aVarB = this.f33810e.b();
        String strB = this.f33811f.b(str);
        if (strB != null) {
            JSONObject jSONObjectA = aVarB.a(view);
            com.iab.omid.library.odeeoio.utils.c.a(jSONObjectA, str);
            com.iab.omid.library.odeeoio.utils.c.b(jSONObjectA, strB);
            com.iab.omid.library.odeeoio.utils.c.a(jSONObject, jSONObjectA);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0412a c0412aB = this.f33811f.b(view);
        if (c0412aB == null) {
            return false;
        }
        com.iab.omid.library.odeeoio.utils.c.a(jSONObject, c0412aB);
        return true;
    }
}
