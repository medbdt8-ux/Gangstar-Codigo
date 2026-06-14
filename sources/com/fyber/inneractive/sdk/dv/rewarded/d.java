package com.fyber.inneractive.sdk.dv.rewarded;

import android.app.Activity;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.config.s0;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.util.o;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends com.fyber.inneractive.sdk.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f15485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f15486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f15487m;

    public d(s0 s0Var, r rVar, i iVar) {
        super(s0Var, rVar, iVar);
        this.f15485k = new a(this);
        this.f15486l = new b(this);
        this.f15487m = new c(this);
    }

    @Override // com.fyber.inneractive.sdk.dv.a
    public final void a(AdRequest adRequest, com.fyber.inneractive.sdk.dv.c cVar) {
        this.f15452g = cVar;
        RewardedAd.load(o.f18820a, "FyberRewarded", adRequest, this.f15485k);
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean c() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean e() {
        return this.f15454i != null;
    }

    @Override // com.fyber.inneractive.sdk.a
    public final void a(com.fyber.inneractive.sdk.dv.interstitial.a aVar, Activity activity) {
        this.f15044j = aVar;
        Object obj = this.f15454i;
        if (obj != null) {
            ((RewardedAd) obj).setFullScreenContentCallback(this.f15486l);
            ((RewardedAd) this.f15454i).show(activity, this.f15487m);
        }
    }
}
