package com.iab.omid.library.gameloft.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.gameloft.processor.a;
import com.iab.omid.library.gameloft.utils.f;
import com.iab.omid.library.gameloft.utils.h;
import com.iab.omid.library.gameloft.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class TreeWalker implements a.InterfaceC0394a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static TreeWalker f33131i = new TreeWalker();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Handler f33132j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Handler f33133k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Runnable f33134l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Runnable f33135m = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33137b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33143h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f33136a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33138c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.iab.omid.library.gameloft.weakreference.a> f33139d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.gameloft.walking.a f33141f = new com.iab.omid.library.gameloft.walking.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.gameloft.processor.b f33140e = new com.iab.omid.library.gameloft.processor.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.iab.omid.library.gameloft.walking.b f33142g = new com.iab.omid.library.gameloft.walking.b(new com.iab.omid.library.gameloft.walking.async.c());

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
            TreeWalker.this.f33142g.b();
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
            if (TreeWalker.f33133k != null) {
                TreeWalker.f33133k.post(TreeWalker.f33134l);
                TreeWalker.f33133k.postDelayed(TreeWalker.f33135m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f33143h);
    }

    private void e() {
        this.f33137b = 0;
        this.f33139d.clear();
        this.f33138c = false;
        Iterator<com.iab.omid.library.gameloft.adsession.a> it = com.iab.omid.library.gameloft.internal.c.c().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().e()) {
                this.f33138c = true;
                break;
            }
        }
        this.f33143h = f.b();
    }

    public static TreeWalker getInstance() {
        return f33131i;
    }

    private void i() {
        if (f33133k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f33133k = handler;
            handler.post(f33134l);
            f33133k.postDelayed(f33135m, 200L);
        }
    }

    private void k() {
        Handler handler = f33133k;
        if (handler != null) {
            handler.removeCallbacks(f33135m);
            f33133k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        e();
        f();
        d();
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f33136a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f33136a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    void f() {
        this.f33141f.e();
        long jB = f.b();
        com.iab.omid.library.gameloft.processor.a aVarA = this.f33140e.a();
        if (this.f33141f.b().size() > 0) {
            for (String str : this.f33141f.b()) {
                JSONObject jSONObjectA = aVarA.a(null);
                a(str, this.f33141f.a(str), jSONObjectA);
                com.iab.omid.library.gameloft.utils.c.b(jSONObjectA);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f33142g.a(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f33141f.c().size() > 0) {
            JSONObject jSONObjectA2 = aVarA.a(null);
            a(null, aVarA, jSONObjectA2, com.iab.omid.library.gameloft.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.gameloft.utils.c.b(jSONObjectA2);
            this.f33142g.b(jSONObjectA2, this.f33141f.c(), jB);
            if (this.f33138c) {
                Iterator<com.iab.omid.library.gameloft.adsession.a> it = com.iab.omid.library.gameloft.internal.c.c().a().iterator();
                while (it.hasNext()) {
                    it.next().a(this.f33139d);
                }
            }
        } else {
            this.f33142g.b();
        }
        this.f33141f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f33136a.clear();
        f33132j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f33136a.contains(treeWalkerTimeLogger)) {
            this.f33136a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f33136a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f33136a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f33137b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f33137b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String strD = this.f33141f.d(view);
        if (strD == null) {
            return false;
        }
        com.iab.omid.library.gameloft.utils.c.a(jSONObject, strD);
        com.iab.omid.library.gameloft.utils.c.a(jSONObject, Boolean.valueOf(this.f33141f.f(view)));
        this.f33141f.d();
        return true;
    }

    private void a(View view, com.iab.omid.library.gameloft.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.gameloft.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.gameloft.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.gameloft.processor.a.InterfaceC0394a
    public void a(View view, com.iab.omid.library.gameloft.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.gameloft.walking.c cVarE;
        if (h.d(view) && (cVarE = this.f33141f.e(view)) != com.iab.omid.library.gameloft.walking.c.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = aVar.a(view);
            com.iab.omid.library.gameloft.utils.c.a(jSONObject, jSONObjectA);
            if (!b(view, jSONObjectA)) {
                boolean z11 = z10 || a(view, jSONObjectA);
                if (this.f33138c && cVarE == com.iab.omid.library.gameloft.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f33139d.add(new com.iab.omid.library.gameloft.weakreference.a(view));
                }
                a(view, aVar, jSONObjectA, cVarE, z11);
            }
            this.f33137b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.gameloft.processor.a aVarB = this.f33140e.b();
        String strB = this.f33141f.b(str);
        if (strB != null) {
            JSONObject jSONObjectA = aVarB.a(view);
            com.iab.omid.library.gameloft.utils.c.a(jSONObjectA, str);
            com.iab.omid.library.gameloft.utils.c.b(jSONObjectA, strB);
            com.iab.omid.library.gameloft.utils.c.a(jSONObject, jSONObjectA);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0396a c0396aC = this.f33141f.c(view);
        if (c0396aC == null) {
            return false;
        }
        com.iab.omid.library.gameloft.utils.c.a(jSONObject, c0396aC);
        return true;
    }
}
