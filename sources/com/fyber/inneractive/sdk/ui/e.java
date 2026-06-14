package com.fyber.inneractive.sdk.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FyberAdIdentifierLocal f18766a;

    public e(FyberAdIdentifierLocal fyberAdIdentifierLocal) {
        this.f18766a = fyberAdIdentifierLocal;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        FyberAdIdentifierLocal fyberAdIdentifierLocal = this.f18766a;
        fyberAdIdentifierLocal.f18738p = null;
        fyberAdIdentifierLocal.f18737o = !fyberAdIdentifierLocal.f18737o;
    }
}
