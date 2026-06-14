package com.fyber.inneractive.sdk.flow.endcard;

import android.view.MotionEvent;
import android.view.View;
import com.fyber.inneractive.sdk.player.controller.z;
import com.fyber.inneractive.sdk.util.g1;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.ui.n f15587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f15588c = new int[2];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g1 f15589d = new g1();

    public e(int i10, com.fyber.inneractive.sdk.player.ui.n nVar) {
        this.f15586a = i10;
        this.f15587b = nVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        view.getRootView().getLocationOnScreen(this.f15588c);
        float rawX = motionEvent.getRawX() - this.f15588c[0];
        float rawY = motionEvent.getRawY() - this.f15588c[1];
        g1 g1Var = this.f15589d;
        g1Var.f18800a = rawX;
        g1Var.f18801b = rawY;
        ((z) this.f15587b).a(this.f15586a, g1Var);
        return true;
    }
}
