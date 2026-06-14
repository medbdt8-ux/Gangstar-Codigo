package com.tapjoy.internal;

import android.app.Activity;
import com.tapjoy.TJSession;

/* JADX INFO: loaded from: classes8.dex */
public final class n1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f53390a;

    public n1(Activity activity) {
        this.f53390a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t1 t1Var = p1.f53407a;
        Activity activity = this.f53390a;
        t1Var.getClass();
        c.a();
        TJSession tJSession = t1Var.f53413c;
        if (tJSession != null) {
            tJSession.setSemiAutoSessionTrackingStarted(true);
            t1Var.f53413c.onActivityStart(activity);
        }
    }
}
