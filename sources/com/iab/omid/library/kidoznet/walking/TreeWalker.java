package com.iab.omid.library.kidoznet.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.kidoznet.processor.a;
import com.iab.omid.library.kidoznet.utils.f;
import com.iab.omid.library.kidoznet.utils.h;
import com.iab.omid.library.kidoznet.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class TreeWalker implements a.InterfaceC0402a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static TreeWalker f33532i = new TreeWalker();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Handler f33533j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Handler f33534k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Runnable f33535l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Runnable f33536m = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33538b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33544h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f33537a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33539c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.iab.omid.library.kidoznet.weakreference.a> f33540d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.kidoznet.walking.a f33542f = new com.iab.omid.library.kidoznet.walking.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.kidoznet.processor.b f33541e = new com.iab.omid.library.kidoznet.processor.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.iab.omid.library.kidoznet.walking.b f33543g = new com.iab.omid.library.kidoznet.walking.b(new com.iab.omid.library.kidoznet.walking.async.c());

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
            TreeWalker.this.f33543g.b();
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
            if (TreeWalker.f33534k != null) {
                TreeWalker.f33534k.post(TreeWalker.f33535l);
                TreeWalker.f33534k.postDelayed(TreeWalker.f33536m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f33544h);
    }

    private void e() {
        this.f33538b = 0;
        this.f33540d.clear();
        this.f33539c = false;
        Iterator<com.iab.omid.library.kidoznet.adsession.a> it = com.iab.omid.library.kidoznet.internal.c.c().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().e()) {
                this.f33539c = true;
                break;
            }
        }
        this.f33544h = f.b();
    }

    public static TreeWalker getInstance() {
        return f33532i;
    }

    private void i() {
        if (f33534k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f33534k = handler;
            handler.post(f33535l);
            f33534k.postDelayed(f33536m, 200L);
        }
    }

    private void k() {
        Handler handler = f33534k;
        if (handler != null) {
            handler.removeCallbacks(f33536m);
            f33534k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        e();
        f();
        d();
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f33537a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f33537a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    void f() {
        this.f33542f.e();
        long jB = f.b();
        com.iab.omid.library.kidoznet.processor.a aVarA = this.f33541e.a();
        if (this.f33542f.b().size() > 0) {
            for (String str : this.f33542f.b()) {
                JSONObject jSONObjectA = aVarA.a(null);
                a(str, this.f33542f.a(str), jSONObjectA);
                com.iab.omid.library.kidoznet.utils.c.b(jSONObjectA);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f33543g.a(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f33542f.c().size() > 0) {
            JSONObject jSONObjectA2 = aVarA.a(null);
            a(null, aVarA, jSONObjectA2, com.iab.omid.library.kidoznet.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.kidoznet.utils.c.b(jSONObjectA2);
            this.f33543g.b(jSONObjectA2, this.f33542f.c(), jB);
            if (this.f33539c) {
                Iterator<com.iab.omid.library.kidoznet.adsession.a> it = com.iab.omid.library.kidoznet.internal.c.c().a().iterator();
                while (it.hasNext()) {
                    it.next().a(this.f33540d);
                }
            }
        } else {
            this.f33543g.b();
        }
        this.f33542f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f33537a.clear();
        f33533j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f33537a.contains(treeWalkerTimeLogger)) {
            this.f33537a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f33537a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f33537a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f33538b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f33538b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String strD = this.f33542f.d(view);
        if (strD == null) {
            return false;
        }
        com.iab.omid.library.kidoznet.utils.c.a(jSONObject, strD);
        com.iab.omid.library.kidoznet.utils.c.a(jSONObject, Boolean.valueOf(this.f33542f.f(view)));
        this.f33542f.d();
        return true;
    }

    private void a(View view, com.iab.omid.library.kidoznet.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.kidoznet.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.kidoznet.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.kidoznet.processor.a.InterfaceC0402a
    public void a(View view, com.iab.omid.library.kidoznet.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.kidoznet.walking.c cVarE;
        if (h.d(view) && (cVarE = this.f33542f.e(view)) != com.iab.omid.library.kidoznet.walking.c.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = aVar.a(view);
            com.iab.omid.library.kidoznet.utils.c.a(jSONObject, jSONObjectA);
            if (!b(view, jSONObjectA)) {
                boolean z11 = z10 || a(view, jSONObjectA);
                if (this.f33539c && cVarE == com.iab.omid.library.kidoznet.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f33540d.add(new com.iab.omid.library.kidoznet.weakreference.a(view));
                }
                a(view, aVar, jSONObjectA, cVarE, z11);
            }
            this.f33538b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.kidoznet.processor.a aVarB = this.f33541e.b();
        String strB = this.f33542f.b(str);
        if (strB != null) {
            JSONObject jSONObjectA = aVarB.a(view);
            com.iab.omid.library.kidoznet.utils.c.a(jSONObjectA, str);
            com.iab.omid.library.kidoznet.utils.c.b(jSONObjectA, strB);
            com.iab.omid.library.kidoznet.utils.c.a(jSONObject, jSONObjectA);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0404a c0404aC = this.f33542f.c(view);
        if (c0404aC == null) {
            return false;
        }
        com.iab.omid.library.kidoznet.utils.c.a(jSONObject, c0404aC);
        return true;
    }
}
