package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class y0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f19019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f19020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19022d;

    public y0(x0 x0Var, Context context) {
        this.f19019a = x0Var;
        this.f19022d = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f19019a != null) {
            if (motionEvent.getActionMasked() == 0) {
                ((i) this.f19019a).i();
                this.f19020b = motionEvent.getX();
                this.f19021c = motionEvent.getY();
            } else if (motionEvent.getActionMasked() == 3) {
                ((i) this.f19019a).i();
                this.f19021c = -1.0f;
                this.f19020b = -1.0f;
            } else if (motionEvent.getActionMasked() == 1) {
                float f10 = this.f19020b;
                if (f10 >= 0.0f && this.f19021c >= 0.0f) {
                    float fRound = Math.round(Math.abs(f10 - motionEvent.getX()));
                    float fRound2 = Math.round(Math.abs(this.f19021c - motionEvent.getY()));
                    float f11 = this.f19022d;
                    if (fRound < f11 && fRound2 < f11) {
                        i iVar = (i) this.f19019a;
                        iVar.getClass();
                        IAlog.a("IAWebViewController onClicked()", new Object[0]);
                        if (iVar.f18913l != null) {
                            IAlog.e("Native click detected in time. Processing pending click", new Object[0]);
                            iVar.f18913l.d();
                            d dVar = iVar.f18914m;
                            if (dVar != null) {
                                com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(dVar);
                            }
                            iVar.f18913l = null;
                            iVar.i();
                        } else {
                            if (iVar.f18915n != null) {
                                com.fyber.inneractive.sdk.util.r.f18828b.postDelayed(iVar.f18915n, IAConfigManager.O.f15250u.f15418b.a("click_timeout", 1000, 1000));
                            }
                            iVar.f18911j = true;
                        }
                    }
                    this.f19020b = -1.0f;
                    this.f19021c = -1.0f;
                }
            }
        }
        return false;
    }
}
