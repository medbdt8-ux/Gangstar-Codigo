package io.bidmachine.media3.exoplayer.video.spherical;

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
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.GlUtil;
import io.bidmachine.media3.exoplayer.video.s;
import io.bidmachine.media3.exoplayer.video.spherical.c;
import io.bidmachine.media3.exoplayer.video.spherical.h;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes9.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f61338n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f61339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SensorManager f61340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Sensor f61341c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f61342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f61343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f61344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f61345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SurfaceTexture f61346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Surface f61347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f61348k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f61349l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f61350m;

    final class a implements GLSurfaceView.Renderer, h.a, c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f61351a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float[] f61354e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float[] f61355f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float[] f61356g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f61357h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f61358i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f61352b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f61353c = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f61359j = new float[16];

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final float[] f61360k = new float[16];

        public a(e eVar) {
            float[] fArr = new float[16];
            this.f61354e = fArr;
            float[] fArr2 = new float[16];
            this.f61355f = fArr2;
            float[] fArr3 = new float[16];
            this.f61356g = fArr3;
            this.f61351a = eVar;
            GlUtil.setToIdentity(fArr);
            GlUtil.setToIdentity(fArr2);
            GlUtil.setToIdentity(fArr3);
            this.f61358i = 3.1415927f;
        }

        private float a(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        private void b() {
            Matrix.setRotateM(this.f61355f, 0, -this.f61357h, (float) Math.cos(this.f61358i), (float) Math.sin(this.f61358i), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f61360k, 0, this.f61354e, 0, this.f61356g, 0);
                Matrix.multiplyMM(this.f61359j, 0, this.f61355f, 0, this.f61360k, 0);
            }
            Matrix.multiplyMM(this.f61353c, 0, this.f61352b, 0, this.f61359j, 0);
            this.f61351a.drawFrame(this.f61353c, false);
        }

        @Override // io.bidmachine.media3.exoplayer.video.spherical.c.a
        @BinderThread
        public synchronized void onOrientationChange(float[] fArr, float f10) {
            float[] fArr2 = this.f61354e;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f61358i = -f10;
            b();
        }

        @Override // io.bidmachine.media3.exoplayer.video.spherical.h.a
        @UiThread
        public synchronized void onScrollChange(PointF pointF) {
            this.f61357h = pointF.y;
            b();
            Matrix.setRotateM(this.f61356g, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // io.bidmachine.media3.exoplayer.video.spherical.h.a
        @UiThread
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f61352b, 0, a(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.f(this.f61351a.init());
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
        Surface surface = this.f61347j;
        if (surface != null) {
            Iterator it = this.f61339a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onVideoSurfaceDestroyed(surface);
            }
        }
        g(this.f61346i, surface);
        this.f61346i = null;
        this.f61347j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f61346i;
        Surface surface = this.f61347j;
        Surface surface2 = new Surface(surfaceTexture);
        this.f61346i = surfaceTexture;
        this.f61347j = surface2;
        Iterator it = this.f61339a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onVideoSurfaceCreated(surface2);
        }
        g(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(final SurfaceTexture surfaceTexture) {
        this.f61343f.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.spherical.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f61388a.e(surfaceTexture);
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
        boolean z10 = this.f61348k && this.f61349l;
        Sensor sensor = this.f61341c;
        if (sensor == null || z10 == this.f61350m) {
            return;
        }
        if (z10) {
            this.f61340b.registerListener(this.f61342e, sensor, 0);
        } else {
            this.f61340b.unregisterListener(this.f61342e);
        }
        this.f61350m = z10;
    }

    public void addVideoSurfaceListener(b bVar) {
        this.f61339a.add(bVar);
    }

    public io.bidmachine.media3.exoplayer.video.spherical.a getCameraMotionListener() {
        return this.f61345h;
    }

    public s getVideoFrameMetadataListener() {
        return this.f61345h;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f61347j;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f61343f.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.spherical.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f61387a.d();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f61349l = false;
        h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f61349l = true;
        h();
    }

    public void removeVideoSurfaceListener(b bVar) {
        this.f61339a.remove(bVar);
    }

    public void setDefaultStereoMode(int i10) {
        this.f61345h.setDefaultStereoMode(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.f61348k = z10;
        h();
    }

    public SphericalGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61339a = new CopyOnWriteArrayList();
        this.f61343f = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) Assertions.checkNotNull(context.getSystemService("sensor"));
        this.f61340b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f61341c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        e eVar = new e();
        this.f61345h = eVar;
        a aVar = new a(eVar);
        h hVar = new h(context, aVar, 25.0f);
        this.f61344g = hVar;
        this.f61342e = new c(((WindowManager) Assertions.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), hVar, aVar);
        this.f61348k = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(hVar);
    }
}
