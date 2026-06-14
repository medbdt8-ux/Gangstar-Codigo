package com.tapjoy.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.tapjoy.TapjoyLog;
import java.util.Hashtable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes8.dex */
public final class a2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f53241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f53242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f53243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z1 f53244d = new z1(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f53245e;

    public a2(b2 b2Var) {
        this.f53245e = b2Var;
    }

    public final void a() {
        b2 b2Var = this.f53245e;
        if (b2Var.f53262f == this) {
            b2Var.f53262f = null;
        }
        if (b2Var.f53260d == 3) {
            this.f53245e.a(1);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        this.f53245e.a(3);
        this.f53243c = this.f53245e.a().f53469a;
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT >= 33) {
            this.f53243c.registerReceiver(this.f53244d, intentFilter, 4);
        } else {
            this.f53243c.registerReceiver(this.f53244d, intentFilter);
        }
        while (true) {
            try {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                p.f53394b.addObserver(new y1(this, countDownLatch));
                x1 x1VarA = this.f53245e.a();
                b2 b2Var = this.f53245e;
                Context context = x1VarA.f53469a;
                String str = x1VarA.f53470b;
                Hashtable hashtable = x1VarA.f53471c;
                t1 t1Var = ((s1) b2Var).f53418l;
                int i10 = t1Var.f53427e;
                if (i10 > 5) {
                    zA = false;
                } else {
                    t1Var.f53427e = i10 + 1;
                    zA = super/*com.tapjoy.internal.r1*/.a(context, str, hashtable, null);
                }
                if (!zA) {
                    this.f53245e.c(1, "Failed to connect");
                    return;
                }
                try {
                    countDownLatch.await();
                } catch (InterruptedException e10) {
                    TapjoyLog.d(e10.getMessage());
                }
                if (this.f53241a) {
                    this.f53245e.a(5);
                    this.f53245e.c();
                    return;
                }
                String str2 = this.f53242b;
                if (str2 != null && !str2.isEmpty()) {
                    this.f53245e.a(6);
                    this.f53245e.b(-1, this.f53242b);
                    return;
                }
                this.f53245e.c(3, "Failed to connect");
                b2 b2Var2 = this.f53245e;
                long j10 = b2Var2.f53263g * 2;
                b2Var2.f53263g = j10;
                b2Var2.f53263g = Math.max(j10, 1000L);
                b2 b2Var3 = this.f53245e;
                b2Var3.f53263g = Math.min(b2Var3.f53263g, 3600000L);
                b2 b2Var4 = this.f53245e;
                b2Var4.a(b2Var4.f53263g);
            } finally {
                this.f53243c.unregisterReceiver(this.f53244d);
                a();
            }
        }
    }
}
