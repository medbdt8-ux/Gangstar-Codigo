package io.odeeo.internal.u0;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.BinderThread;
import io.odeeo.internal.u0.d;

/* JADX INFO: loaded from: classes10.dex */
public final class j extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f75374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f75375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GestureDetector f75376e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f75372a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f75373b = new PointF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile float f75377f = 3.1415927f;

    public interface a {
        void onScrollChange(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public j(Context context, a aVar, float f10) {
        this.f75374c = aVar;
        this.f75375d = f10;
        this.f75376e = new GestureDetector(context, this);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f75372a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // io.odeeo.internal.u0.d.a
    @BinderThread
    public void onOrientationChange(float[] fArr, float f10) {
        this.f75377f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f75372a.x) / this.f75375d;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f75372a;
        float f12 = (y10 - pointF.y) / this.f75375d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f75377f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f75373b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.f75374c.onScrollChange(this.f75373b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f75374c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f75376e.onTouchEvent(motionEvent);
    }
}
