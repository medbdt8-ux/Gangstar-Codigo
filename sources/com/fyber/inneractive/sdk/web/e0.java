package com.fyber.inneractive.sdk.web;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f18890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18891b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0 f18892c;

    public e0(i0 i0Var) {
        this.f18892c = i0Var;
    }

    public final void a() {
        try {
            i0 i0Var = this.f18892c;
            i0Var.getClass();
            IAlog.a("%sunregister screen broadcast receiver called", IAlog.a(i0Var));
            if (this.f18890a != null) {
                i0 i0Var2 = this.f18892c;
                i0Var2.getClass();
                IAlog.a("%sunregistering broadcast receiver", IAlog.a(i0Var2));
                this.f18890a.unregisterReceiver(this);
                this.f18890a = null;
            }
        } catch (Throwable th) {
            IAlog.f("IAmraidWebViewControllerBase: OrientationBroadcastReceiver: unregister: exception: %s", th.toString());
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int iB;
        if (this.f18890a == null || !"android.intent.action.CONFIGURATION_CHANGED".equals(intent.getAction()) || (iB = com.fyber.inneractive.sdk.util.o.b()) == this.f18891b) {
            return;
        }
        this.f18891b = iB;
        i0 i0Var = this.f18892c;
        m mVar = i0Var.f18903b;
        if (mVar != null) {
            mVar.getViewTreeObserver().removeOnPreDrawListener(i0Var.f18936n0);
            i0Var.f18903b.getViewTreeObserver().addOnPreDrawListener(i0Var.f18936n0);
        }
    }
}
