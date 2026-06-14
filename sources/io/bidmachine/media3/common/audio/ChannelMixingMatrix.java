package io.bidmachine.media3.common.audio;

import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class ChannelMixingMatrix {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f57809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f57810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f57811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f57812f;

    public ChannelMixingMatrix(int i10, int i11, float[] fArr) {
        boolean z10 = false;
        Assertions.checkArgument(i10 > 0, "Input channel count must be positive.");
        Assertions.checkArgument(i11 > 0, "Output channel count must be positive.");
        Assertions.checkArgument(fArr.length == i10 * i11, "Coefficient array length is invalid.");
        this.f57807a = i10;
        this.f57808b = i11;
        this.f57809c = a(fArr);
        int i12 = 0;
        boolean z11 = true;
        boolean z12 = true;
        boolean z13 = true;
        while (i12 < i10) {
            int i13 = 0;
            while (i13 < i11) {
                float mixingCoefficient = getMixingCoefficient(i12, i13);
                boolean z14 = i12 == i13;
                if (mixingCoefficient != 1.0f && z14) {
                    z13 = false;
                }
                if (mixingCoefficient != 0.0f) {
                    z11 = false;
                    if (!z14) {
                        z12 = false;
                    }
                }
                i13++;
            }
            i12++;
        }
        this.f57810d = z11;
        boolean z15 = isSquare() && z12;
        this.f57811e = z15;
        if (z15 && z13) {
            z10 = true;
        }
        this.f57812f = z10;
    }

    private static float[] a(float[] fArr) {
        for (int i10 = 0; i10 < fArr.length; i10++) {
            if (fArr[i10] < 0.0f) {
                throw new IllegalArgumentException("Coefficient at index " + i10 + " is negative.");
            }
        }
        return fArr;
    }

    private static float[] b(int i10, int i11) {
        if (i10 == i11) {
            return f(i11);
        }
        if (i10 == 1 && i11 == 2) {
            return new float[]{1.0f, 1.0f};
        }
        if (i10 == 2 && i11 == 1) {
            return new float[]{0.5f, 0.5f};
        }
        throw new UnsupportedOperationException("Default channel mixing coefficients for " + i10 + "->" + i11 + " are not yet implemented.");
    }

    private static float[] c(int i10, int i11) {
        if (i11 == 1) {
            return d(i10);
        }
        if (i11 == 2) {
            return e(i10);
        }
        if (i10 == i11) {
            return f(i11);
        }
        throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + i10 + "->" + i11 + " are not implemented.");
    }

    public static ChannelMixingMatrix create(int i10, int i11) {
        return new ChannelMixingMatrix(i10, i11, b(i10, i11));
    }

    public static ChannelMixingMatrix createForConstantPower(int i10, int i11) {
        return new ChannelMixingMatrix(i10, i11, c(i10, i11));
    }

    private static float[] d(int i10) {
        switch (i10) {
            case 1:
                return new float[]{1.0f};
            case 2:
                return new float[]{0.7071f, 0.7071f};
            case 3:
                return new float[]{0.7071f, 0.7071f, 1.0f};
            case 4:
                return new float[]{0.7071f, 0.7071f, 0.5f, 0.5f};
            case 5:
                return new float[]{0.7071f, 0.7071f, 1.0f, 0.5f, 0.5f};
            case 6:
                return new float[]{0.7071f, 0.7071f, 1.0f, 0.7071f, 0.5f, 0.5f};
            default:
                throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + i10 + "->1 are not implemented.");
        }
    }

    private static float[] e(int i10) {
        switch (i10) {
            case 1:
                return new float[]{0.7071f, 0.7071f};
            case 2:
                return new float[]{1.0f, 0.0f, 0.0f, 1.0f};
            case 3:
                return new float[]{1.0f, 0.0f, 0.7071f, 0.0f, 1.0f, 0.7071f};
            case 4:
                return new float[]{1.0f, 0.0f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.0f, 0.7071f};
            case 5:
                return new float[]{1.0f, 0.0f, 0.7071f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.7071f, 0.0f, 0.7071f};
            case 6:
                return new float[]{1.0f, 0.0f, 0.7071f, 0.5f, 0.7071f, 0.0f, 0.0f, 1.0f, 0.7071f, 0.5f, 0.0f, 0.7071f};
            default:
                throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + i10 + "->2 are not implemented.");
        }
    }

    private static float[] f(int i10) {
        float[] fArr = new float[i10 * i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fArr[(i10 * i11) + i11] = 1.0f;
        }
        return fArr;
    }

    public int getInputChannelCount() {
        return this.f57807a;
    }

    public float getMixingCoefficient(int i10, int i11) {
        return this.f57809c[(i10 * this.f57808b) + i11];
    }

    public int getOutputChannelCount() {
        return this.f57808b;
    }

    public boolean isDiagonal() {
        return this.f57811e;
    }

    public boolean isIdentity() {
        return this.f57812f;
    }

    public boolean isSquare() {
        return this.f57807a == this.f57808b;
    }

    public boolean isZero() {
        return this.f57810d;
    }

    public ChannelMixingMatrix scaleBy(float f10) {
        float[] fArr = new float[this.f57809c.length];
        int i10 = 0;
        while (true) {
            float[] fArr2 = this.f57809c;
            if (i10 >= fArr2.length) {
                return new ChannelMixingMatrix(this.f57807a, this.f57808b, fArr);
            }
            fArr[i10] = fArr2[i10] * f10;
            i10++;
        }
    }
}
