package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.applovin.impl.sdk.ad.b;

/* JADX INFO: loaded from: classes3.dex */
abstract class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.applovin.impl.sdk.k f9663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Activity f9664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.applovin.impl.sdk.ad.b f9665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ViewGroup f9666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final FrameLayout.LayoutParams f9667e;

    v1(com.applovin.impl.sdk.ad.b bVar, Activity activity, com.applovin.impl.sdk.k kVar) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.f9667e = layoutParams;
        this.f9665c = bVar;
        this.f9663a = kVar;
        this.f9664b = activity;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.f9666d = frameLayout;
        frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        frameLayout.setLayoutParams(layoutParams);
    }

    public void a(View view) {
        this.f9666d.removeView(view);
    }

    public void a(com.applovin.impl.adview.g gVar) {
        if (gVar == null || gVar.getParent() != null) {
            return;
        }
        a(this.f9665c.n(), (this.f9665c.u0() ? 3 : 5) | 48, gVar);
    }

    void a(b.d dVar, int i10, com.applovin.impl.adview.g gVar) {
        gVar.a(dVar.f9070a, dVar.f9074e, dVar.f9073d, i10);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(gVar.getLayoutParams());
        int i11 = dVar.f9072c;
        layoutParams.setMargins(i11, dVar.f9071b, i11, 0);
        layoutParams.gravity = i10;
        this.f9666d.addView(gVar, layoutParams);
    }
}
