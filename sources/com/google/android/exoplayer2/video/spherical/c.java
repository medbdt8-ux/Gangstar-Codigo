package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.annotation.BinderThread;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes5.dex */
final class c implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f25597a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f25598b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f25599c = new float[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f25600e = new float[3];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Display f25601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a[] f25602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25603h;

    public interface a {
        void onOrientationChange(float[] fArr, float f10);
    }

    public c(Display display, a... aVarArr) {
        this.f25601f = display;
        this.f25602g = aVarArr;
    }

    private float a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, this.f25598b);
        SensorManager.getOrientation(this.f25598b, this.f25600e);
        return this.f25600e[2];
    }

    private void b(float[] fArr, float f10) {
        for (a aVar : this.f25602g) {
            aVar.onOrientationChange(fArr, f10);
        }
    }

    private void c(float[] fArr) {
        if (!this.f25603h) {
            FrameRotationQueue.computeRecenterMatrix(this.f25599c, fArr);
            this.f25603h = true;
        }
        float[] fArr2 = this.f25598b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f25598b, 0, this.f25599c, 0);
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
            float[] fArr2 = this.f25598b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f25598b, i11, i12, fArr);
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
        SensorManager.getRotationMatrixFromVector(this.f25597a, sensorEvent.values);
        d(this.f25597a, this.f25601f.getRotation());
        float fA = a(this.f25597a);
        e(this.f25597a);
        c(this.f25597a);
        b(this.f25597a, fA);
    }
}
