package com.fyber.inneractive.sdk.config;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.fyber.inneractive.sdk.util.t1;
import com.fyber.inneractive.sdk.util.v1;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v1 f15279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f15280d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f15282f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f15277a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15278b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f15281e = new Handler(Looper.getMainLooper(), new b(this));

    public e(x0 x0Var) {
        c cVar = new c(this);
        this.f15282f = new d(this);
        this.f15280d = x0Var;
        Application application = com.fyber.inneractive.sdk.util.o.f18820a;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(cVar);
        }
    }

    public final void a() {
        s sVar = IAConfigManager.O.f15250u;
        if (!sVar.f15420d) {
            sVar.f15419c.add(this);
        }
        v1 v1Var = new v1(TimeUnit.MINUTES, r0.f15250u.f15418b.a("session_duration", 30, 1));
        this.f15279c = v1Var;
        v1Var.f18852e = this.f15282f;
    }

    @Override // com.fyber.inneractive.sdk.config.r
    public final void onGlobalConfigChanged(s sVar, o oVar) {
        v1 v1Var = this.f15279c;
        if (v1Var != null) {
            v1Var.f18851d = false;
            v1Var.f18853f = 0L;
            t1 t1Var = v1Var.f18850c;
            if (t1Var != null) {
                t1Var.removeMessages(1932593528);
            }
            v1 v1Var2 = new v1(TimeUnit.MINUTES, oVar.a("session_duration", 30, 1), this.f15279c.f18853f);
            this.f15279c = v1Var2;
            v1Var2.f18852e = this.f15282f;
        }
        sVar.f15419c.remove(this);
    }
}
