package io.odeeo.internal.u0;

import android.opengl.Matrix;
import io.odeeo.internal.s0.d0;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f75296a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f75297b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0<float[]> f75298c = new d0<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f75299d;

    public static void a(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = -fArr2[1];
        float f12 = -fArr2[2];
        float length = Matrix.length(f10, f11, f12);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    public static void computeRecenterMatrix(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        float f12 = fArr2[10] / fSqrt;
        fArr[0] = f12;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12;
    }

    public boolean pollRotationMatrix(float[] fArr, long j10) {
        float[] fArrPollFloor = this.f75298c.pollFloor(j10);
        if (fArrPollFloor == null) {
            return false;
        }
        a(this.f75297b, fArrPollFloor);
        if (!this.f75299d) {
            computeRecenterMatrix(this.f75296a, this.f75297b);
            this.f75299d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f75296a, 0, this.f75297b, 0);
        return true;
    }

    public void reset() {
        this.f75298c.clear();
        this.f75299d = false;
    }

    public void setRotation(long j10, float[] fArr) {
        this.f75298c.add(j10, fArr);
    }
}
