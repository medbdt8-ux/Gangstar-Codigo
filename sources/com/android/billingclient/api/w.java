package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes3.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PurchasesUpdatedListener f6114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzb f6115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final UserChoiceBillingListener f6116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f6117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f6118f = new v(this, true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v f6119g = new v(this, false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6120h;

    w(Context context, PurchasesUpdatedListener purchasesUpdatedListener, zzco zzcoVar, zzb zzbVar, UserChoiceBillingListener userChoiceBillingListener, q qVar) {
        this.f6113a = context;
        this.f6114b = purchasesUpdatedListener;
        this.f6115c = zzbVar;
        this.f6116d = userChoiceBillingListener;
        this.f6117e = qVar;
    }

    final PurchasesUpdatedListener d() {
        return this.f6114b;
    }

    final void f() {
        v vVar = this.f6118f;
        Context context = this.f6113a;
        vVar.zzc(context);
        this.f6119g.zzc(context);
    }

    final void g(boolean z10) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f6120h = z10;
        v vVar = this.f6119g;
        Context context = this.f6113a;
        vVar.zza(context, intentFilter2);
        if (this.f6120h) {
            this.f6118f.zzb(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f6118f.zza(context, intentFilter);
        }
    }
}
