package com.tapjoy.internal;

import android.app.Application;
import android.content.Context;
import com.tapjoy.TJSession;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f53268e = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Application f53269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f53270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJSession f53271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f53272d = new HashSet();

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        c cVar = f53268e;
        Context applicationContext = context.getApplicationContext();
        if (cVar.f53269a == null) {
            try {
                if (applicationContext instanceof Application) {
                    TapjoyLog.d("updateApplication: by casting");
                    cVar.f53269a = (Application) applicationContext;
                } else {
                    TapjoyLog.d("updateApplication: by using reflection");
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    TapjoyUtil.runOnMainThread(new a(cVar, countDownLatch));
                    countDownLatch.await();
                }
            } catch (Exception e10) {
                TapjoyLog.w(e10.getMessage());
            }
            if (cVar.f53269a == null) {
                return;
            }
        }
        synchronized (cVar) {
            try {
                if (cVar.f53270b == null) {
                    b bVar = new b(cVar);
                    cVar.f53270b = bVar;
                    cVar.f53269a.registerActivityLifecycleCallbacks(bVar);
                    cVar.f53271c.initSession();
                    TapjoyLog.d("Automatic session tracking is enabled.");
                } else {
                    TapjoyLog.d("Automatic session tracking is already enabled.");
                }
            } finally {
            }
        }
    }

    public static void a() {
        c cVar = f53268e;
        if (cVar.f53269a == null) {
            return;
        }
        synchronized (cVar) {
            try {
                b bVar = cVar.f53270b;
                if (bVar != null) {
                    cVar.f53269a.unregisterActivityLifecycleCallbacks(bVar);
                    cVar.f53270b = null;
                    TapjoyLog.d("Automatic session tracking is disabled.");
                } else {
                    TapjoyLog.d("Automatic session tracking is already disabled.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
