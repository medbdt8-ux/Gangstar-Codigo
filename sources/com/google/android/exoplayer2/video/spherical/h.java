package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.BinderThread;
import com.google.android.exoplayer2.video.spherical.c;

/* JADX INFO: loaded from: classes5.dex */
final class h extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, c.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f25623c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f25624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GestureDetector f25625f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f25621a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f25622b = new PointF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile float f25626g = 3.1415927f;

    public interface a {
        void onScrollChange(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public h(Context context, a aVar, float f10) {
        this.f25623c = aVar;
        this.f25624e = f10;
        this.f25625f = new GestureDetector(context, this);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f25621a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // com.google.android.exoplayer2.video.spherical.c.a
    @BinderThread
    public void onOrientationChange(float[] fArr, float f10) {
        this.f25626g = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f25621a.x) / this.f25624e;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f25621a;
        float f12 = (y10 - pointF.y) / this.f25624e;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f25626g;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f25622b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.f25623c.onScrollChange(this.f25622b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f25623c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f25625f.onTouchEvent(motionEvent);
    }
}
