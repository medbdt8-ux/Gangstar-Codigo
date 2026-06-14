package io.bidmachine.media3.exoplayer.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.annotation.BinderThread;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes9.dex */
final class c implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f61366a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f61367b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f61368c = new float[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f61369e = new float[3];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Display f61370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a[] f61371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f61372h;

    public interface a {
        void onOrientationChange(float[] fArr, float f10);
    }

    public c(Display display, a... aVarArr) {
        this.f61370f = display;
        this.f61371g = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, this.f61367b);
        SensorManager.getOrientation(this.f61367b, this.f61369e);
        return this.f61369e[2];
    }

    private void b(float[] fArr, float f10) {
        for (a aVar : this.f61371g) {
            aVar.onOrientationChange(fArr, f10);
        }
    }

    private void c(float[] fArr) {
        if (!this.f61372h) {
            FrameRotationQueue.computeRecenterMatrix(this.f61368c, fArr);
            this.f61372h = true;
        }
        float[] fArr2 = this.f61367b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f61367b, 0, this.f61368c, 0);
    }

    private void d(float[] fArr, int i10) {
        if (i10 != 0) {
            int i11 = 129;
            int i12 = 1;
            if (i10 == 1) {
                i12 = 129;
                i11 = 2;
            } else if (i10 == 2) {
                i12 = 130;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                i11 = 130;
            }
            float[] fArr2 = this.f61367b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f61367b, i11, i12, fArr);
        }
    }

    private static void e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    @BinderThread
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f61366a, sensorEvent.values);
        d(this.f61366a, this.f61370f.getRotation());
        float fA = a(this.f61366a);
        e(this.f61366a);
        c(this.f61366a);
        b(this.f61366a, fA);
    }
}
