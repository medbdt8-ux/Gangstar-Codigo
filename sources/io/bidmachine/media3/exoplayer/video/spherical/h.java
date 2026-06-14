package io.bidmachine.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.BinderThread;
import io.bidmachine.media3.exoplayer.video.spherical.c;

/* JADX INFO: loaded from: classes9.dex */
final class h extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, c.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f61392c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f61393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GestureDetector f61394f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f61390a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f61391b = new PointF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile float f61395g = 3.1415927f;

    public interface a {
        void onScrollChange(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public h(Context context, a aVar, float f10) {
        this.f61392c = aVar;
        this.f61393e = f10;
        this.f61394f = new GestureDetector(context, this);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f61390a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.video.spherical.c.a
    @BinderThread
    public void onOrientationChange(float[] fArr, float f10) {
        this.f61395g = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x10 = (motionEvent2.getX() - this.f61390a.x) / this.f61393e;
        float y10 = motionEvent2.getY();
        PointF pointF = this.f61390a;
        float f12 = (y10 - pointF.y) / this.f61393e;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f61395g;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f61391b;
        pointF2.x -= (fCos * x10) - (fSin * f12);
        float f13 = pointF2.y + (fSin * x10) + (fCos * f12);
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        this.f61392c.onScrollChange(this.f61391b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f61392c.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f61394f.onTouchEvent(motionEvent);
    }
}
