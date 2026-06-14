package com.iab.omid.library.audiomob.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.audiomob.internal.j;
import com.iab.omid.library.audiomob.processor.a;
import com.iab.omid.library.audiomob.utils.f;
import com.iab.omid.library.audiomob.utils.h;
import com.iab.omid.library.audiomob.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class TreeWalker implements a.InterfaceC0382a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static TreeWalker f32736i = new TreeWalker();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Handler f32737j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Handler f32738k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Runnable f32739l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Runnable f32740m = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32742b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f32748h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f32741a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32743c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.iab.omid.library.audiomob.weakreference.a> f32744d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.audiomob.walking.a f32746f = new com.iab.omid.library.audiomob.walking.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.audiomob.processor.b f32745e = new com.iab.omid.library.audiomob.processor.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.iab.omid.library.audiomob.walking.b f32747g = new com.iab.omid.library.audiomob.walking.b(new com.iab.omid.library.audiomob.walking.async.c());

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
            TreeWalker.this.f32747g.b();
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
            if (TreeWalker.f32738k != null) {
                TreeWalker.f32738k.post(TreeWalker.f32739l);
                TreeWalker.f32738k.postDelayed(TreeWalker.f32740m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f32748h);
    }

    private void e() {
        this.f32742b = 0;
        this.f32744d.clear();
        this.f32743c = false;
        Iterator<com.iab.omid.library.audiomob.adsession.a> it = com.iab.omid.library.audiomob.internal.c.c().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().g()) {
                this.f32743c = true;
                break;
            }
        }
        this.f32748h = f.b();
    }

    public static TreeWalker getInstance() {
        return f32736i;
    }

    private void i() {
        if (f32738k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f32738k = handler;
            handler.post(f32739l);
            f32738k.postDelayed(f32740m, 200L);
        }
    }

    private void k() {
        Handler handler = f32738k;
        if (handler != null) {
            handler.removeCallbacks(f32740m);
            f32738k = null;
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
        if (this.f32741a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f32741a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    void f() {
        this.f32746f.e();
        long jB = f.b();
        com.iab.omid.library.audiomob.processor.a aVarA = this.f32745e.a();
        if (this.f32746f.b().size() > 0) {
            for (String str : this.f32746f.b()) {
                JSONObject jSONObjectA = aVarA.a(null);
                a(str, this.f32746f.a(str), jSONObjectA);
                com.iab.omid.library.audiomob.utils.c.b(jSONObjectA);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f32747g.a(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f32746f.c().size() > 0) {
            JSONObject jSONObjectA2 = aVarA.a(null);
            a(null, aVarA, jSONObjectA2, com.iab.omid.library.audiomob.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.audiomob.utils.c.b(jSONObjectA2);
            this.f32747g.b(jSONObjectA2, this.f32746f.c(), jB);
            if (this.f32743c) {
                Iterator<com.iab.omid.library.audiomob.adsession.a> it = com.iab.omid.library.audiomob.internal.c.c().a().iterator();
                while (it.hasNext()) {
                    it.next().a(this.f32744d);
                }
            }
        } else {
            this.f32747g.b();
        }
        this.f32746f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f32741a.clear();
        f32737j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f32741a.contains(treeWalkerTimeLogger)) {
            this.f32741a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f32741a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f32741a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f32742b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f32742b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String strC = this.f32746f.c(view);
        if (strC == null) {
            return false;
        }
        com.iab.omid.library.audiomob.utils.c.a(jSONObject, strC);
        com.iab.omid.library.audiomob.utils.c.a(jSONObject, Boolean.valueOf(this.f32746f.e(view)));
        com.iab.omid.library.audiomob.utils.c.b(jSONObject, Boolean.valueOf(this.f32746f.c(strC)));
        this.f32746f.d();
        return true;
    }

    private void a(View view, com.iab.omid.library.audiomob.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.audiomob.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.audiomob.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.audiomob.processor.a.InterfaceC0382a
    public void a(View view, com.iab.omid.library.audiomob.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.audiomob.walking.c cVarD;
        if (h.f(view) && (cVarD = this.f32746f.d(view)) != com.iab.omid.library.audiomob.walking.c.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = aVar.a(view);
            com.iab.omid.library.audiomob.utils.c.a(jSONObject, jSONObjectA);
            if (!b(view, jSONObjectA)) {
                boolean z11 = z10 || a(view, jSONObjectA);
                if (this.f32743c && cVarD == com.iab.omid.library.audiomob.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f32744d.add(new com.iab.omid.library.audiomob.weakreference.a(view));
                }
                a(view, aVar, jSONObjectA, cVarD, z11);
            }
            this.f32742b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.audiomob.processor.a aVarB = this.f32745e.b();
        String strB = this.f32746f.b(str);
        if (strB != null) {
            JSONObject jSONObjectA = aVarB.a(view);
            com.iab.omid.library.audiomob.utils.c.a(jSONObjectA, str);
            com.iab.omid.library.audiomob.utils.c.b(jSONObjectA, strB);
            com.iab.omid.library.audiomob.utils.c.a(jSONObject, jSONObjectA);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0384a c0384aB = this.f32746f.b(view);
        if (c0384aB == null) {
            return false;
        }
        com.iab.omid.library.audiomob.utils.c.a(jSONObject, c0384aB);
        return true;
    }
}
