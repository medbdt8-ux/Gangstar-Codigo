package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.core.qdl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class to {
    private AnimatorSet lnr = new AnimatorSet();
    private View mml;
    private int mo;
    private int mzz;
    Paint qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private qdl f11814ud;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private String f11815wd;

    public to(View view, qdl qdlVar) {
        this.mml = view;
        this.f11814ud = qdlVar;
        Paint paint = new Paint();
        this.qdl = paint;
        paint.setAntiAlias(true);
    }

    public void ud() {
        AnimatorSet animatorSet = this.lnr;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void qdl() {
        ObjectAnimator objectAnimator;
        ArrayList arrayList = new ArrayList();
        List<qdl.C0172qdl> listLnr = this.f11814ud.lnr();
        if (listLnr == null || listLnr.size() <= 0) {
            return;
        }
        for (qdl.C0172qdl c0172qdl : listLnr) {
            if (c0172qdl != null) {
                objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c0172qdl.qdl());
                if (TextUtils.equals(c0172qdl.mzz(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c0172qdl.mzz(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c0172qdl.mzz());
                }
                objectAnimator.setStartDelay(c0172qdl.mml());
                objectAnimator.setTarget(this.mml);
                if (TextUtils.equals(c0172qdl.mzz(), "backgroundColor")) {
                    objectAnimator.setIntValues((int) c0172qdl.mo(), (int) c0172qdl.wd());
                    Log.d("UGenAnimation", "playAnimation: from = " + c0172qdl.mo() + "; to=" + c0172qdl.wd());
                } else {
                    objectAnimator.setFloatValues(c0172qdl.mo(), c0172qdl.wd());
                }
                int iUd = (int) this.f11814ud.ud();
                if (iUd != 0) {
                    objectAnimator.setRepeatCount(iUd);
                } else {
                    objectAnimator.setRepeatCount((int) c0172qdl.ud());
                }
                if (TextUtils.equals(c0172qdl.mzz(), "backgroundColor")) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strMo = this.f11814ud.mo();
                if (TextUtils.isEmpty(strMo)) {
                    strMo = c0172qdl.lnr();
                }
                if (TextUtils.equals(strMo, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c0172qdl.jpc() != null && c0172qdl.jpc().length > 0) {
                    objectAnimator.setFloatValues(c0172qdl.jpc());
                }
                if (TextUtils.equals(c0172qdl.mzz(), "rotationX")) {
                    this.mml.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.to.1
                        @Override // java.lang.Runnable
                        public void run() {
                            to.this.mml.setPivotX(to.this.mml.getWidth() / 2.0f);
                            to.this.mml.setPivotY(to.this.mml.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c0172qdl.mzz(), "ripple")) {
                    this.f11815wd = c0172qdl.to();
                }
                String strTvp = c0172qdl.tvp();
                strTvp.hashCode();
                switch (strTvp) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.f11814ud.mml() != 0) {
            this.lnr.setDuration(this.f11814ud.mml());
        }
        this.lnr.setStartDelay(this.f11814ud.mzz());
        if (TextUtils.equals(this.f11814ud.qdl(), "sequentially")) {
            this.lnr.playSequentially(arrayList);
        } else {
            this.lnr.playTogether(arrayList);
        }
        this.lnr.start();
    }

    public void qdl(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.f11815wd)) {
                return;
            }
            this.qdl.setColor(com.bytedance.adsdk.ugeno.wd.qdl.qdl(this.f11815wd));
            this.qdl.setAlpha(90);
            ((ViewGroup) this.mml.getParent()).setClipChildren(true);
            canvas.drawCircle(this.mzz, this.mo, Math.min(r0, r2) * 2 * iAnimation.getRipple(), this.qdl);
        } catch (Throwable th) {
            Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        }
    }

    public void qdl(int i10, int i11) {
        this.mzz = i10 / 2;
        this.mo = i11 / 2;
    }
}
