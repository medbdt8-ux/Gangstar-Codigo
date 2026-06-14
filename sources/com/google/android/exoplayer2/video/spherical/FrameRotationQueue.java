package com.google.android.exoplayer2.video.spherical;

import android.opengl.Matrix;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes5.dex */
final class FrameRotationQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f25537a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f25538b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f25539c = new x();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25540d;

    private static void a(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = -fArr2[1];
        float f12 = -fArr2[2];
        float length = Matrix.length(f10, f11, f12);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
        } else {
            GlUtil.setToIdentity(fArr);
        }
    }

    public static void computeRecenterMatrix(float[] fArr, float[] fArr2) {
        GlUtil.setToIdentity(fArr);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        float f12 = fArr2[10];
        fArr[0] = f12 / fSqrt;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12 / fSqrt;
    }

    public boolean pollRotationMatrix(float[] fArr, long j10) {
        float[] fArr2 = (float[]) this.f25539c.pollFloor(j10);
        if (fArr2 == null) {
            return false;
        }
        a(this.f25538b, fArr2);
        if (!this.f25540d) {
            computeRecenterMatrix(this.f25537a, this.f25538b);
            this.f25540d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f25537a, 0, this.f25538b, 0);
        return true;
    }

    public void reset() {
        this.f25539c.clear();
        this.f25540d = false;
    }

    public void setRotation(long j10, float[] fArr) {
        this.f25539c.add(j10, fArr);
    }
}
