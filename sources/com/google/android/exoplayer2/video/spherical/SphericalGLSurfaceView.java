package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.spherical.c;
import com.google.android.exoplayer2.video.spherical.h;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes5.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f25568n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f25569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SensorManager f25570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Sensor f25571c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f25572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f25573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f25574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f25575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SurfaceTexture f25576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Surface f25577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f25578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f25579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f25580m;

    final class a implements GLSurfaceView.Renderer, h.a, c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f25581a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float[] f25584e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float[] f25585f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float[] f25586g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f25587h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f25588i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f25582b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f25583c = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f25589j = new float[16];

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final float[] f25590k = new float[16];

        public a(e eVar) {
            float[] fArr = new float[16];
            this.f25584e = fArr;
            float[] fArr2 = new float[16];
            this.f25585f = fArr2;
            float[] fArr3 = new float[16];
            this.f25586g = fArr3;
            this.f25581a = eVar;
            GlUtil.setToIdentity(fArr);
            GlUtil.setToIdentity(fArr2);
            GlUtil.setToIdentity(fArr3);
            this.f25588i = 3.1415927f;
        }

        private float a(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        private void b() {
            Matrix.setRotateM(this.f25585f, 0, -this.f25587h, (float) Math.cos(this.f25588i), (float) Math.sin(this.f25588i), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f25590k, 0, this.f25584e, 0, this.f25586g, 0);
                Matrix.multiplyMM(this.f25589j, 0, this.f25585f, 0, this.f25590k, 0);
            }
            Matrix.multiplyMM(this.f25583c, 0, this.f25582b, 0, this.f25589j, 0);
            this.f25581a.drawFrame(this.f25583c, false);
        }

        @Override // com.google.android.exoplayer2.video.spherical.c.a
        @BinderThread
        public synchronized void onOrientationChange(float[] fArr, float f10) {
            float[] fArr2 = this.f25584e;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f25588i = -f10;
            b();
        }

        @Override // com.google.android.exoplayer2.video.spherical.h.a
        @UiThread
        public synchronized void onScrollChange(PointF pointF) {
            this.f25587h = pointF.y;
            b();
            Matrix.setRotateM(this.f25586g, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // com.google.android.exoplayer2.video.spherical.h.a
        @UiThread
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f25582b, 0, a(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.f(this.f25581a.init());
        }
    }

    public interface b {
        void onVideoSurfaceCreated(Surface surface);

        void onVideoSurfaceDestroyed(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        Surface surface = this.f25577j;
        if (surface != null) {
            Iterator it = this.f25569a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onVideoSurfaceDestroyed(surface);
            }
        }
        g(this.f25576i, surface);
        this.f25576i = null;
        this.f25577j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f25576i;
        Surface surface = this.f25577j;
        Surface surface2 = new Surface(surfaceTexture);
        this.f25576i = surfaceTexture;
        this.f25577j = surface2;
        Iterator it = this.f25569a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onVideoSurfaceCreated(surface2);
        }
        g(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(final SurfaceTexture surfaceTexture) {
        this.f25573f.post(new Runnable() { // from class: com.google.android.exoplayer2.video.spherical.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f25618a.e(surfaceTexture);
            }
        });
    }

    private static void g(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void h() {
        boolean z10 = this.f25578k && this.f25579l;
        Sensor sensor = this.f25571c;
        if (sensor == null || z10 == this.f25580m) {
            return;
        }
        if (z10) {
            this.f25570b.registerListener(this.f25572e, sensor, 0);
        } else {
            this.f25570b.unregisterListener(this.f25572e);
        }
        this.f25580m = z10;
    }

    public void addVideoSurfaceListener(b bVar) {
        this.f25569a.add(bVar);
    }

    public com.google.android.exoplayer2.video.spherical.a getCameraMotionListener() {
        return this.f25575h;
    }

    public com.google.android.exoplayer2.video.d getVideoFrameMetadataListener() {
        return this.f25575h;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f25577j;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25573f.post(new Runnable() { // from class: com.google.android.exoplayer2.video.spherical.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f25620a.d();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f25579l = false;
        h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f25579l = true;
        h();
    }

    public void removeVideoSurfaceListener(b bVar) {
        this.f25569a.remove(bVar);
    }

    public void setDefaultStereoMode(int i10) {
        this.f25575h.setDefaultStereoMode(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.f25578k = z10;
        h();
    }

    public SphericalGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25569a = new CopyOnWriteArrayList();
        this.f25573f = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) Assertions.checkNotNull(context.getSystemService("sensor"));
        this.f25570b = sensorManager;
        Sensor defaultSensor = Util.f25287a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f25571c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        e eVar = new e();
        this.f25575h = eVar;
        a aVar = new a(eVar);
        h hVar = new h(context, aVar, 25.0f);
        this.f25574g = hVar;
        this.f25572e = new c(((WindowManager) Assertions.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), hVar, aVar);
        this.f25578k = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(hVar);
    }
}
