package com.applovin.impl.adview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.o0;
import com.applovin.impl.x4;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinTouchToClickListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f6782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClickRecognitionState f6785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f6786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PointF f6787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f6789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final OnClickListener f6790i;

    public enum ClickRecognitionState {
        DISABLED,
        ACTION_DOWN,
        ACTION_POINTER_UP,
        ACTION_UP
    }

    public interface OnClickListener {
        void onClick(View view, MotionEvent motionEvent);
    }

    public AppLovinTouchToClickListener(com.applovin.impl.sdk.k kVar, x4 x4Var, Context context, OnClickListener onClickListener) {
        this.f6782a = ((Long) kVar.a(x4.f9813c0)).longValue();
        this.f6783b = ((Integer) kVar.a(x4.f9822d0)).intValue();
        this.f6784c = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(x4.f9858h0)).intValue());
        this.f6785d = ClickRecognitionState.values()[((Integer) kVar.a(x4Var)).intValue()];
        this.f6789h = context;
        this.f6790i = onClickListener;
    }

    private void a(View view, MotionEvent motionEvent) {
        this.f6790i.onClick(view, motionEvent);
        this.f6788g = true;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 6 && !this.f6788g && this.f6785d == ClickRecognitionState.ACTION_POINTER_UP) {
                    a(view, motionEvent);
                }
            } else if (!this.f6788g && this.f6785d == ClickRecognitionState.ACTION_UP) {
                a(view, motionEvent);
            } else if (this.f6785d == ClickRecognitionState.DISABLED) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f6786e;
                float fA = a(this.f6787f, new PointF(motionEvent.getX(), motionEvent.getY()));
                if (!this.f6788g) {
                    long j10 = this.f6782a;
                    if ((j10 < 0 || jElapsedRealtime < j10) && ((i10 = this.f6783b) < 0 || fA < i10)) {
                        a(view, motionEvent);
                    }
                }
            }
        } else if (this.f6785d != ClickRecognitionState.ACTION_DOWN) {
            this.f6786e = SystemClock.elapsedRealtime();
            this.f6787f = new PointF(motionEvent.getX(), motionEvent.getY());
            this.f6788g = false;
        } else if (a(motionEvent)) {
            a(view, motionEvent);
        }
        return true;
    }

    private float a(PointF pointF, PointF pointF2) {
        float f10 = pointF.x - pointF2.x;
        float f11 = pointF.y - pointF2.y;
        return a((float) Math.sqrt((f10 * f10) + (f11 * f11)));
    }

    private float a(float f10) {
        return f10 / this.f6789h.getResources().getDisplayMetrics().density;
    }

    private boolean a(MotionEvent motionEvent) {
        if (this.f6784c <= 0) {
            return true;
        }
        Point pointB = o0.b(this.f6789h);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i10 = this.f6784c;
        float f10 = i10;
        return rawX >= f10 && rawY >= f10 && rawX <= ((float) (pointB.x - i10)) && rawY <= ((float) (pointB.y - i10));
    }
}
