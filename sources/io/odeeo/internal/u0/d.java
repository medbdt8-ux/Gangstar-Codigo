package io.odeeo.internal.u0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.annotation.BinderThread;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f75300a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f75301b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f75302c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f75303d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Display f75304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a[] f75305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f75306g;

    public interface a {
        void onOrientationChange(float[] fArr, float f10);
    }

    public d(Display display, a... aVarArr) {
        this.f75304e = display;
        this.f75305f = aVarArr;
    }

    public static void c(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    public final void a(float[] fArr, float f10) {
        for (a aVar : this.f75305f) {
            aVar.onOrientationChange(fArr, f10);
        }
    }

    public final void b(float[] fArr) {
        if (!this.f75306g) {
            c.computeRecenterMatrix(this.f75302c, fArr);
            this.f75306g = true;
        }
        float[] fArr2 = this.f75301b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f75301b, 0, this.f75302c, 0);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    @BinderThread
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f75300a, sensorEvent.values);
        a(this.f75300a, this.f75304e.getRotation());
        float fA = a(this.f75300a);
        c(this.f75300a);
        b(this.f75300a);
        a(this.f75300a, fA);
    }

    public final float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, this.f75301b);
        SensorManager.getOrientation(this.f75301b, this.f75303d);
        return this.f75303d[2];
    }

    public final void a(float[] fArr, int i10) {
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
            float[] fArr2 = this.f75301b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f75301b, i11, i12, fArr);
        }
    }
}
