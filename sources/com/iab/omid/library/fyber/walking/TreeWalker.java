package com.iab.omid.library.fyber.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.fyber.internal.j;
import com.iab.omid.library.fyber.processor.a;
import com.iab.omid.library.fyber.utils.f;
import com.iab.omid.library.fyber.utils.h;
import com.iab.omid.library.fyber.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class TreeWalker implements a.InterfaceC0390a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static TreeWalker f33001i = new TreeWalker();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Handler f33002j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Handler f33003k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Runnable f33004l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Runnable f33005m = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33007b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f33013h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f33006a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33008c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<com.iab.omid.library.fyber.weakreference.a> f33009d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.iab.omid.library.fyber.walking.a f33011f = new com.iab.omid.library.fyber.walking.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.fyber.processor.b f33010e = new com.iab.omid.library.fyber.processor.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.iab.omid.library.fyber.walking.b f33012g = new com.iab.omid.library.fyber.walking.b(new com.iab.omid.library.fyber.walking.async.c());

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
            TreeWalker.this.f33012g.b();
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
            if (TreeWalker.f33003k != null) {
                TreeWalker.f33003k.post(TreeWalker.f33004l);
                TreeWalker.f33003k.postDelayed(TreeWalker.f33005m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f33013h);
    }

    private void e() {
        this.f33007b = 0;
        this.f33009d.clear();
        this.f33008c = false;
        Iterator<com.iab.omid.library.fyber.adsession.a> it = com.iab.omid.library.fyber.internal.c.c().a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().g()) {
                this.f33008c = true;
                break;
            }
        }
        this.f33013h = f.b();
    }

    public static TreeWalker getInstance() {
        return f33001i;
    }

    private void i() {
        if (f33003k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f33003k = handler;
            handler.post(f33004l);
            f33003k.postDelayed(f33005m, 200L);
        }
    }

    private void k() {
        Handler handler = f33003k;
        if (handler != null) {
            handler.removeCallbacks(f33005m);
            f33003k = null;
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
        if (this.f33006a.contains(treeWalkerTimeLogger)) {
            return;
        }
        this.f33006a.add(treeWalkerTimeLogger);
    }

    @VisibleForTesting
    void f() {
        this.f33011f.e();
        long jB = f.b();
        com.iab.omid.library.fyber.processor.a aVarA = this.f33010e.a();
        if (this.f33011f.b().size() > 0) {
            for (String str : this.f33011f.b()) {
                JSONObject jSONObjectA = aVarA.a(null);
                a(str, this.f33011f.a(str), jSONObjectA);
                com.iab.omid.library.fyber.utils.c.b(jSONObjectA);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(str);
                this.f33012g.a(jSONObjectA, hashSet, jB);
            }
        }
        if (this.f33011f.c().size() > 0) {
            JSONObject jSONObjectA2 = aVarA.a(null);
            a(null, aVarA, jSONObjectA2, com.iab.omid.library.fyber.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.fyber.utils.c.b(jSONObjectA2);
            this.f33012g.b(jSONObjectA2, this.f33011f.c(), jB);
            if (this.f33008c) {
                Iterator<com.iab.omid.library.fyber.adsession.a> it = com.iab.omid.library.fyber.internal.c.c().a().iterator();
                while (it.hasNext()) {
                    it.next().a(this.f33009d);
                }
            }
        } else {
            this.f33012g.b();
        }
        this.f33011f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f33006a.clear();
        f33002j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f33006a.contains(treeWalkerTimeLogger)) {
            this.f33006a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f33006a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f33006a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f33007b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f33007b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String strC = this.f33011f.c(view);
        if (strC == null) {
            return false;
        }
        com.iab.omid.library.fyber.utils.c.a(jSONObject, strC);
        com.iab.omid.library.fyber.utils.c.a(jSONObject, Boolean.valueOf(this.f33011f.e(view)));
        com.iab.omid.library.fyber.utils.c.b(jSONObject, Boolean.valueOf(this.f33011f.c(strC)));
        this.f33011f.d();
        return true;
    }

    private void a(View view, com.iab.omid.library.fyber.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.fyber.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.fyber.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.fyber.processor.a.InterfaceC0390a
    public void a(View view, com.iab.omid.library.fyber.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.fyber.walking.c cVarD;
        if (h.f(view) && (cVarD = this.f33011f.d(view)) != com.iab.omid.library.fyber.walking.c.UNDERLYING_VIEW) {
            JSONObject jSONObjectA = aVar.a(view);
            com.iab.omid.library.fyber.utils.c.a(jSONObject, jSONObjectA);
            if (!b(view, jSONObjectA)) {
                boolean z11 = z10 || a(view, jSONObjectA);
                if (this.f33008c && cVarD == com.iab.omid.library.fyber.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f33009d.add(new com.iab.omid.library.fyber.weakreference.a(view));
                }
                a(view, aVar, jSONObjectA, cVarD, z11);
            }
            this.f33007b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.fyber.processor.a aVarB = this.f33010e.b();
        String strB = this.f33011f.b(str);
        if (strB != null) {
            JSONObject jSONObjectA = aVarB.a(view);
            com.iab.omid.library.fyber.utils.c.a(jSONObjectA, str);
            com.iab.omid.library.fyber.utils.c.b(jSONObjectA, strB);
            com.iab.omid.library.fyber.utils.c.a(jSONObject, jSONObjectA);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0392a c0392aB = this.f33011f.b(view);
        if (c0392aB == null) {
            return false;
        }
        com.iab.omid.library.fyber.utils.c.a(jSONObject, c0392aB);
        return true;
    }
}
