package com.fyber.inneractive.sdk.flow.storepromo.ui;

import android.content.Context;
import android.content.IntentFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.o;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f15906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f15907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Animation f15908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Animation f15909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f15910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.fyber.inneractive.sdk.flow.storepromo.b f15911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f15912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15913h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f15914i = new a(this);

    public c(Context context, View view, com.fyber.inneractive.sdk.flow.storepromo.b bVar) {
        float f10;
        this.f15906a = view;
        this.f15908c = AnimationUtils.loadAnimation(context, R.anim.store_promo_appear_anim);
        this.f15909d = AnimationUtils.loadAnimation(context, R.anim.store_promo_disappear_anim);
        o oVar = IAConfigManager.O.f15250u.f15418b;
        oVar.getClass();
        try {
            f10 = Float.parseFloat(oVar.a("dtx_store_promo_height", Float.toString(0.7f)));
        } catch (Throwable unused) {
            f10 = 0.7f;
        }
        this.f15912g = Math.max(f10, 0.7f);
        this.f15911f = bVar;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.dt_store_promo_layout, (ViewGroup) null);
        this.f15907b = viewGroup;
        viewGroup.setOnClickListener(null);
        this.f15907b.setBackgroundColor(context.getResources().getColor(R.color.dtx_store_promo_bg_fade));
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        this.f15906a.setLayoutParams(layoutParams2);
        this.f15907b.setVisibility(8);
        ViewGroup viewGroup2 = this.f15907b;
        if (viewGroup2 != null) {
            viewGroup2.setLayoutParams(layoutParams);
            this.f15907b.addView(this.f15906a);
        }
        if (this.f15910e == null) {
            b bVar2 = new b(this);
            this.f15910e = bVar2;
            com.fyber.inneractive.sdk.util.o.f18820a.registerReceiver(bVar2, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
        }
    }

    public final void a() {
        View view;
        int iC = com.fyber.inneractive.sdk.util.o.c();
        if (iC == this.f15913h || (view = this.f15906a) == null || view.getLayoutParams() == null) {
            return;
        }
        this.f15913h = iC;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f15906a.getLayoutParams();
        layoutParams.height = iC == 2 ? com.fyber.inneractive.sdk.util.o.e() : (int) (com.fyber.inneractive.sdk.util.o.d() * this.f15912g);
        this.f15906a.setLayoutParams(layoutParams);
    }
}
