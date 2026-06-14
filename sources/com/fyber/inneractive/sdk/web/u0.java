package com.fyber.inneractive.sdk.web;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import com.fyber.inneractive.sdk.activities.InternalStoreWebpageActivity;
import com.fyber.inneractive.sdk.util.IAlog;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f18980a;

    public u0(v0 v0Var) {
        this.f18980a = v0Var;
    }

    @JavascriptInterface
    public void onBackButtonPressed() {
        WeakReference weakReference = this.f18980a.f18998q;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((InternalStoreWebpageActivity) this.f18980a.f18998q.get()).finish();
    }

    @JavascriptInterface
    public void onCancelButtonPressed() {
        com.fyber.inneractive.sdk.ignite.m mVar;
        com.fyber.inneractive.sdk.ignite.m mVar2;
        v0 v0Var = this.f18980a;
        v0Var.f18985d = v0Var.B ? com.fyber.inneractive.sdk.ignite.m.TRUE_SINGLE_TAP : com.fyber.inneractive.sdk.ignite.m.SINGLE_TAP;
        String str = v0Var.f18991j;
        if (str != null) {
            v0Var.f19003v.set(true);
            v0Var.f19002u.set(false);
            com.fyber.inneractive.sdk.ignite.h hVar = v0Var.f18983b;
            r0 r0Var = new r0(v0Var);
            if (!hVar.n() || hVar.o()) {
                for (com.fyber.inneractive.sdk.ignite.r rVar : hVar.f16009h) {
                    if (rVar != null) {
                        rVar.c((hVar.o() ? com.fyber.inneractive.sdk.ignite.j.SESSION_EXPIRED : com.fyber.inneractive.sdk.ignite.j.NOT_CONNECTED).a());
                    }
                }
            } else {
                try {
                    IIgniteServiceAPI iIgniteServiceAPI = hVar.f16003b;
                    Bundle bundle = hVar.f16004c;
                    hVar.f16005d.getClass();
                    iIgniteServiceAPI.cancel(str, bundle, new com.fyber.inneractive.sdk.ignite.a(r0Var));
                } catch (Exception unused) {
                    IAlog.a("Failed to cancel task", new Object[0]);
                    r0Var.a(false);
                }
            }
            com.fyber.inneractive.sdk.util.r.f18828b.postDelayed(new s0(v0Var), 2500L);
            com.fyber.inneractive.sdk.flow.v vVar = v0Var.f18989h;
            if (vVar != null && !v0Var.f18999r && (mVar2 = v0Var.f18985d) != null) {
                v0Var.f18999r = true;
                vVar.a(com.fyber.inneractive.sdk.network.u.IGNITE_FLOW_CANCEL_INSTALL_CLICKED, mVar2);
            }
        }
        v0 v0Var2 = this.f18980a;
        com.fyber.inneractive.sdk.flow.v vVar2 = v0Var2.f18989h;
        if (vVar2 == null || v0Var2.f18999r || (mVar = v0Var2.f18985d) == null) {
            return;
        }
        v0Var2.f18999r = true;
        vVar2.a(com.fyber.inneractive.sdk.network.u.IGNITE_FLOW_CANCEL_INSTALL_CLICKED, mVar);
    }

    @JavascriptInterface
    public void onInstallButtonPressed() {
        com.fyber.inneractive.sdk.ignite.m mVar;
        v0 v0Var = this.f18980a;
        com.fyber.inneractive.sdk.ignite.m mVar2 = v0Var.B ? com.fyber.inneractive.sdk.ignite.m.TRUE_SINGLE_TAP : com.fyber.inneractive.sdk.ignite.m.SINGLE_TAP;
        v0Var.f18985d = mVar2;
        v0Var.f18983b.a(v0Var.f18984c, new com.fyber.inneractive.sdk.ignite.g(v0Var.f18987f, mVar2, v0Var.f18989h.f15921a));
        v0 v0Var2 = this.f18980a;
        com.fyber.inneractive.sdk.flow.v vVar = v0Var2.f18989h;
        if (vVar == null || v0Var2.f19000s || (mVar = v0Var2.f18985d) == null) {
            return;
        }
        v0Var2.f19000s = true;
        vVar.a(com.fyber.inneractive.sdk.network.u.IGNITE_FLOW_INSTALL_CLICKED, mVar);
    }

    @JavascriptInterface
    public void onNavigatedInsideStorePage() {
        this.f18980a.f19004w = true;
    }

    @JavascriptInterface
    public void onNavigatedToMainPage() {
        this.f18980a.f19004w = false;
    }

    @JavascriptInterface
    public void onOpenButtonPressed() {
        Intent launchIntentForPackage;
        if (TextUtils.isEmpty(this.f18980a.f18984c)) {
            v0 v0Var = this.f18980a;
            v0Var.getClass();
            IAlog.f("%smPackageName is null", IAlog.a(v0Var));
            return;
        }
        if (TextUtils.isEmpty(this.f18980a.f18988g)) {
            launchIntentForPackage = com.fyber.inneractive.sdk.util.o.f18820a.getPackageManager().getLaunchIntentForPackage(this.f18980a.f18984c);
        } else {
            launchIntentForPackage = new Intent("android.intent.action.MAIN");
            v0 v0Var2 = this.f18980a;
            launchIntentForPackage.setClassName(v0Var2.f18984c, v0Var2.f18988g);
        }
        if (launchIntentForPackage == null) {
            v0 v0Var3 = this.f18980a;
            v0Var3.getClass();
            IAlog.f("%sPackage %s not found", IAlog.a(v0Var3), this.f18980a.f18984c);
            return;
        }
        launchIntentForPackage.setFlags(268435456);
        try {
            com.fyber.inneractive.sdk.util.o.f18820a.startActivity(launchIntentForPackage);
        } catch (Throwable th) {
            com.fyber.inneractive.sdk.flow.v vVar = this.f18980a.f18989h;
            if (vVar != null) {
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                com.fyber.inneractive.sdk.flow.w wVar = vVar.f15921a;
                com.fyber.inneractive.sdk.network.z.a(simpleName, message, wVar.f15968a, wVar.f15969b);
            }
        }
    }

    @JavascriptInterface
    public void onTransitionEnded() {
        this.f18980a.f19005x = false;
    }

    @JavascriptInterface
    public void onTransitionStarting() {
        this.f18980a.f19005x = true;
    }
}
