package com.tapjoy;

import android.animation.Animator;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f53538a;

    public w(x xVar) {
        this.f53538a = xVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        TJCloseButton tJCloseButton = this.f53538a.f53539a;
        tJCloseButton.setClickable(tJCloseButton.f52998a);
        this.f53538a.f53539a.f52999b = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        TJCloseButton tJCloseButton = this.f53538a.f53539a;
        tJCloseButton.setClickable(tJCloseButton.f52998a);
        this.f53538a.f53539a.f52999b = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
