package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import java.util.Hashtable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f53257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Condition f53258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f53259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f53260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TJConnectListener f53261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a2 f53262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f53263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x1 f53264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x1 f53265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f53266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f53267k;

    public b2() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f53257a = reentrantLock;
        this.f53258b = reentrantLock.newCondition();
        this.f53259c = Executors.newSingleThreadExecutor();
        this.f53260d = 1;
        this.f53263g = 1000L;
    }

    public final boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        boolean zA;
        this.f53257a.lock();
        this.f53267k = false;
        try {
            if (this.f53261e == null) {
                this.f53261e = tJConnectListener;
            }
            x1 x1Var = new x1((s1) this, context, str, hashtable);
            int iA = y.a(this.f53260d);
            if (iA == 0) {
                this.f53264h = x1Var;
                p.f53394b.addObserver(new v1((s1) this));
                Context context2 = x1Var.f53469a;
                w1 w1Var = new w1((s1) this);
                t1 t1Var = ((s1) this).f53418l;
                int i10 = t1Var.f53427e;
                if (i10 > 5) {
                    zA = false;
                } else {
                    t1Var.f53427e = i10 + 1;
                    zA = super/*com.tapjoy.internal.r1*/.a(context2, str, hashtable, w1Var);
                }
                if (!zA) {
                    return false;
                }
                a(2);
                return true;
            }
            if (iA == 1 || iA == 2) {
                this.f53265i = x1Var;
                return true;
            }
            if (iA == 3) {
                this.f53265i = x1Var;
                this.f53257a.lock();
                try {
                    this.f53263g = 1000L;
                    this.f53258b.signal();
                    this.f53257a.unlock();
                    return true;
                } finally {
                    this.f53257a.unlock();
                }
            }
            if (iA == 4) {
                c();
                return true;
            }
            if (iA != 5) {
                a(1);
                return false;
            }
            String str2 = this.f53266j;
            if (str2 == null || str2.isEmpty()) {
                c();
            } else {
                b(-1, this.f53266j);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ void b() {
        TJConnectListener tJConnectListener = this.f53261e;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectSuccess();
            this.f53261e = null;
        }
    }

    public final void c() {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: r5.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f82140a.b();
            }
        });
    }

    public final void c(final int i10, final String str) {
        if (this.f53260d == 3 && this.f53267k) {
            return;
        }
        this.f53267k = true;
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: r5.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f82144a.a(i10, str);
            }
        });
    }

    public final void b(final int i10, final String str) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: r5.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f82141a.a(str, i10);
            }
        });
    }

    public final void a(int i10) {
        this.f53257a.lock();
        try {
            this.f53260d = i10;
        } finally {
            this.f53257a.unlock();
        }
    }

    public final x1 a() {
        this.f53257a.lock();
        try {
            x1 x1Var = this.f53265i;
            if (x1Var != null) {
                this.f53264h = x1Var;
                this.f53265i = null;
            }
            x1 x1Var2 = this.f53264h;
            this.f53257a.unlock();
            return x1Var2;
        } catch (Throwable th) {
            this.f53257a.unlock();
            throw th;
        }
    }

    public final /* synthetic */ void a(int i10, String str) {
        TJConnectListener tJConnectListener = this.f53261e;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure(i10, str);
        }
    }

    public final /* synthetic */ void a(String str, int i10) {
        if (this.f53261e != null && str != null && !str.isEmpty()) {
            this.f53261e.onConnectSuccess();
            this.f53261e.onConnectWarning(i10, str);
        } else {
            TJConnectListener tJConnectListener = this.f53261e;
            if (tJConnectListener != null) {
                tJConnectListener.onConnectSuccess();
            }
        }
    }

    public final void a(long j10) {
        this.f53257a.lock();
        try {
            a(4);
            if (this.f53258b.await(j10, TimeUnit.MILLISECONDS)) {
                this.f53263g = 1000L;
            }
        } catch (InterruptedException e10) {
            TapjoyLog.d(e10.getMessage());
        } finally {
            a(3);
            this.f53257a.unlock();
        }
    }
}
