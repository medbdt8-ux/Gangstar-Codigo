package com.applovin.impl;

import android.app.Activity;
import android.text.TextUtils;
import com.applovin.impl.d6;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class k5 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f7712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Activity f7713h;

    public k5(List list, Activity activity, com.applovin.impl.sdk.k kVar) {
        super("TaskAutoInitAdapters", kVar, true);
        this.f7712g = list;
        this.f7713h = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(k3 k3Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Auto-initing adapter: " + k3Var);
        }
        this.f7608a.S().a(k3Var, this.f7713h);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f7712g.size() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVar = this.f7610c;
                String str = this.f7609b;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Auto-initing ");
                sb2.append(this.f7712g.size());
                sb2.append(" adapters");
                sb2.append(this.f7608a.s0().c() ? " in test mode" : "");
                sb2.append("...");
                oVar.a(str, sb2.toString());
            }
            if (TextUtils.isEmpty(this.f7608a.V())) {
                this.f7608a.O0();
            } else if (!this.f7608a.G0()) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.f7608a.V());
            }
            if (this.f7713h == null) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            for (final k3 k3Var : this.f7712g) {
                if (k3Var.s()) {
                    this.f7608a.q0().a(new Runnable() { // from class: com.applovin.impl.lb
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7817a.a(k3Var);
                        }
                    }, d6.b.MEDIATION);
                } else {
                    this.f7608a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.f7608a.O().a(this.f7609b, "Skipping eager auto-init for adapter " + k3Var);
                    }
                }
            }
        }
    }
}
