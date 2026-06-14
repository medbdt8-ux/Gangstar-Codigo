package com.iab.omid.library.unity3d.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.unity3d.processor.a;
import com.iab.omid.library.unity3d.utils.f;
import com.iab.omid.library.unity3d.utils.h;
import com.iab.omid.library.unity3d.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class TreeWalker implements a.InterfaceC0414a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static TreeWalker f33930i = new TreeWalker();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Handler f33931j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Handler f33932k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Runnable f33933l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Runnable f33934m = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33936b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33942h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f33935a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33937c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.iab.omid.library.unity3d.weakreference.a> f33938d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.unity3d.walking.a f33940f = new com.iab.omid.library.unity3d.walking.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.unity3d.processor.b f33939e = new com.iab.omid.library.unity3d.processor.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.iab.omid.library.unity3d.walking.b f33941g = new com.iab.omid.library.unity3d.walking.b(new com.iab.omid.library.unity3d.walking.async.c());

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
            TreeWalker.this.f33941g.b();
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
            if (TreeWalker.f33932k != null) {
                TreeWalker.f33932k.post(TreeWalker.f33933l);
                TreeWalker.f33932k.postDelayed(TreeWalker.f33934m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f33942h);
    }

    private void e() {
        this.f33936b = 0;
        this.f33938d.clear();
        this.f33937c = false;
        Iterator<com.iab.omid.library.unity3d.adsession.a> it = com.iab.omid.library.unity3d.internal.c.c().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().e()) {
                this.f33937c = true;
                break;
            }
        }
        this.f33942h = f.b();
    }

    public static TreeWalker getInstance() {
        return f33930i;
    }

    private void i() {
        if (f33932k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f33932k = handler;
            handler.post(f33933l);
            f33932k.postDelayed(f33934m, 200L);
        }
    }

    private void k() {
        Handler handler = f33932k;
        if (handler != null) {
            handler.removeCallbacks(f33934m);
            f33932k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        e();
        f();
        d();
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f33935a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f33935a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    void f() {
        this.f33940f.e();
        long jB = f.b();
        com.iab.omid.library.unity3d.processor.a aVarA = this.f33939e.a();
        if (this.f33940f.b().size() > 0) {
            for (String str : this.f33940f.b()) {
                JSONObject jSONObjectA = aVarA.a(null);
                a(str, this.f33940f.a(str), jSONObjectA);
                com.iab.omid.library.unity3d.utils.c.b(jSONObjectA);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f33941g.a(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f33940f.c().size() > 0) {
            JSONObject jSONObjectA2 = aVarA.a(null);
            a(null, aVarA, jSONObjectA2, com.iab.omid.library.unity3d.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.unity3d.utils.c.b(jSONObjectA2);
            this.f33941g.b(jSONObjectA2, this.f33940f.c(), jB);
            if (this.f33937c) {
                Iterator<com.iab.omid.library.unity3d.adsession.a> it = com.iab.omid.library.unity3d.internal.c.c().a().iterator();
                while (it.hasNext()) {
                    it.next().a(this.f33938d);
                }
            }
        } else {
            this.f33941g.b();
        }
        this.f33940f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f33935a.clear();
        f33931j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f33935a.contains(treeWalkerTimeLogger)) {
            this.f33935a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f33935a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f33935a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f33936b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f33936b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String strD = this.f33940f.d(view);
        if (strD == null) {
            return false;
        }
        com.iab.omid.library.unity3d.utils.c.a(jSONObject, strD);
        com.iab.omid.library.unity3d.utils.c.a(jSONObject, Boolean.valueOf(this.f33940f.f(view)));
        this.f33940f.d();
        return true;
    }

    private void a(View view, com.iab.omid.library.unity3d.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.unity3d.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.unity3d.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.unity3d.processor.a.InterfaceC0414a
    public void a(View view, com.iab.omid.library.unity3d.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.unity3d.walking.c cVarE;
        if (h.d(view) && (cVarE = this.f33940f.e(view)) != com.iab.omid.library.unity3d.walking.c.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = aVar.a(view);
            com.iab.omid.library.unity3d.utils.c.a(jSONObject, jSONObjectA);
            if (!b(view, jSONObjectA)) {
                boolean z11 = z10 || a(view, jSONObjectA);
                if (this.f33937c && cVarE == com.iab.omid.library.unity3d.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f33938d.add(new com.iab.omid.library.unity3d.weakreference.a(view));
                }
                a(view, aVar, jSONObjectA, cVarE, z11);
            }
            this.f33936b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.unity3d.processor.a aVarB = this.f33939e.b();
        String strB = this.f33940f.b(str);
        if (strB != null) {
            JSONObject jSONObjectA = aVarB.a(view);
            com.iab.omid.library.unity3d.utils.c.a(jSONObjectA, str);
            com.iab.omid.library.unity3d.utils.c.b(jSONObjectA, strB);
            com.iab.omid.library.unity3d.utils.c.a(jSONObject, jSONObjectA);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0416a c0416aC = this.f33940f.c(view);
        if (c0416aC == null) {
            return false;
        }
        com.iab.omid.library.unity3d.utils.c.a(jSONObject, c0416aC);
        return true;
    }
}
