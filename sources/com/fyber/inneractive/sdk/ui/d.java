package com.fyber.inneractive.sdk.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import com.fyber.inneractive.sdk.R;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f18764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FyberAdIdentifierLocal f18765b;

    public d(FyberAdIdentifierLocal fyberAdIdentifierLocal, AnimatorSet animatorSet) {
        this.f18765b = fyberAdIdentifierLocal;
        this.f18764a = animatorSet;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        FyberAdIdentifierLocal fyberAdIdentifierLocal = this.f18765b;
        if (fyberAdIdentifierLocal.f18737o) {
            fyberAdIdentifierLocal.f18735m.setImageResource(R.drawable.ia_fyber_info_button);
            FyberAdIdentifierLocal fyberAdIdentifierLocal2 = this.f18765b;
            FyberAdIdentifierLocal.a(fyberAdIdentifierLocal2.f18735m, fyberAdIdentifierLocal2.f18753g);
        } else {
            Bitmap bitmap = fyberAdIdentifierLocal.f18740r;
            if (bitmap != null) {
                fyberAdIdentifierLocal.f18735m.setImageBitmap(bitmap);
            } else {
                fyberAdIdentifierLocal.f18735m.setImageResource(R.drawable.ia_digital_turbine_logo);
            }
            FyberAdIdentifierLocal.a(this.f18765b.f18735m, null);
        }
        this.f18764a.start();
        this.f18765b.f18738p = this.f18764a;
    }
}
