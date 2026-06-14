package io.odeeo.internal.u0;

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
import androidx.annotation.AnyThread;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.u0.d;
import io.odeeo.internal.u0.j;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes10.dex */
public final class i extends GLSurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f75349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SensorManager f75350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Sensor f75351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f75352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f75353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f75354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f75355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public SurfaceTexture f75356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public Surface f75357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f75358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f75359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f75360l;

    public interface b {
        void onVideoSurfaceCreated(Surface surface);

        void onVideoSurfaceDestroyed(Surface surface);
    }

    public i(Context context) {
        this(context, null);
    }

    public void addVideoSurfaceListener(b bVar) {
        this.f75349a.add(bVar);
    }

    public io.odeeo.internal.u0.a getCameraMotionListener() {
        return this.f75355g;
    }

    public io.odeeo.internal.t0.j getVideoFrameMetadataListener() {
        return this.f75355g;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f75357i;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f75353e.post(new Runnable() { // from class: cc.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f5268a.a();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f75359k = false;
        b();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f75359k = true;
        b();
    }

    public void removeVideoSurfaceListener(b bVar) {
        this.f75349a.remove(bVar);
    }

    public void setDefaultStereoMode(int i10) {
        this.f75355g.setDefaultStereoMode(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.f75358j = z10;
        b();
    }

    public i(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f75349a = new CopyOnWriteArrayList<>();
        this.f75353e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) io.odeeo.internal.s0.a.checkNotNull(context.getSystemService("sensor"));
        this.f75350b = sensorManager;
        Sensor defaultSensor = g0.f74881a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f75351c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        h hVar = new h();
        this.f75355g = hVar;
        a aVar = new a(hVar);
        j jVar = new j(context, aVar, 25.0f);
        this.f75354f = jVar;
        this.f75352d = new d(((WindowManager) io.odeeo.internal.s0.a.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), jVar, aVar);
        this.f75358j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        Surface surface = this.f75357i;
        if (surface != null) {
            Iterator<b> it = this.f75349a.iterator();
            while (it.hasNext()) {
                it.next().onVideoSurfaceDestroyed(surface);
            }
        }
        a(this.f75356h, surface);
        this.f75356h = null;
        this.f75357i = null;
    }

    public final void b() {
        boolean z10 = this.f75358j && this.f75359k;
        Sensor sensor = this.f75351c;
        if (sensor == null || z10 == this.f75360l) {
            return;
        }
        if (z10) {
            this.f75350b.registerListener(this.f75352d, sensor, 0);
        } else {
            this.f75350b.unregisterListener(this.f75352d);
        }
        this.f75360l = z10;
    }

    @VisibleForTesting
    public final class a implements GLSurfaceView.Renderer, j.a, d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f75361a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f75364d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float[] f75365e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float[] f75366f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f75367g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f75368h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f75362b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f75363c = new float[16];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float[] f75369i = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f75370j = new float[16];

        public a(h hVar) {
            float[] fArr = new float[16];
            this.f75364d = fArr;
            float[] fArr2 = new float[16];
            this.f75365e = fArr2;
            float[] fArr3 = new float[16];
            this.f75366f = fArr3;
            this.f75361a = hVar;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f75368h = 3.1415927f;
        }

        @AnyThread
        public final void a() {
            Matrix.setRotateM(this.f75365e, 0, -this.f75367g, (float) Math.cos(this.f75368h), (float) Math.sin(this.f75368h), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f75370j, 0, this.f75364d, 0, this.f75366f, 0);
                Matrix.multiplyMM(this.f75369i, 0, this.f75365e, 0, this.f75370j, 0);
            }
            Matrix.multiplyMM(this.f75363c, 0, this.f75362b, 0, this.f75369i, 0);
            this.f75361a.drawFrame(this.f75363c, false);
        }

        @Override // io.odeeo.internal.u0.d.a
        @BinderThread
        public synchronized void onOrientationChange(float[] fArr, float f10) {
            float[] fArr2 = this.f75364d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f75368h = -f10;
            a();
        }

        @Override // io.odeeo.internal.u0.j.a
        @UiThread
        public synchronized void onScrollChange(PointF pointF) {
            this.f75367g = pointF.y;
            a();
            Matrix.setRotateM(this.f75366f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // io.odeeo.internal.u0.j.a
        @UiThread
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return i.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f75362b, 0, a(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            i.this.b(this.f75361a.init());
        }

        public final float a(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }
    }

    public final void b(final SurfaceTexture surfaceTexture) {
        this.f75353e.post(new Runnable() { // from class: cc.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f5266a.a(surfaceTexture);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f75356h;
        Surface surface = this.f75357i;
        Surface surface2 = new Surface(surfaceTexture);
        this.f75356h = surfaceTexture;
        this.f75357i = surface2;
        Iterator<b> it = this.f75349a.iterator();
        while (it.hasNext()) {
            it.next().onVideoSurfaceCreated(surface2);
        }
        a(surfaceTexture2, surface);
    }

    public static void a(@Nullable SurfaceTexture surfaceTexture, @Nullable Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }
}
