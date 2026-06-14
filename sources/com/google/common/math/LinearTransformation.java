package com.google.common.math;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LinearTransformation {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f27866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f27867b;

        public LinearTransformation and(double d10, double d11) {
            Preconditions.checkArgument(com.google.common.math.a.d(d10) && com.google.common.math.a.d(d11));
            double d12 = this.f27866a;
            if (d10 != d12) {
                return withSlope((d11 - this.f27867b) / (d10 - d12));
            }
            Preconditions.checkArgument(d11 != this.f27867b);
            return new e(this.f27866a);
        }

        public LinearTransformation withSlope(double d10) {
            Preconditions.checkArgument(!Double.isNaN(d10));
            return com.google.common.math.a.d(d10) ? new d(d10, this.f27867b - (this.f27866a * d10)) : new e(this.f27866a);
        }

        private b(double d10, double d11) {
            this.f27866a = d10;
            this.f27867b = d11;
        }
    }

    private static final class c extends LinearTransformation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f27868a = new c();

        private c() {
        }

        @Override // com.google.common.math.LinearTransformation
        public LinearTransformation inverse() {
            return this;
        }

        @Override // com.google.common.math.LinearTransformation
        public boolean isHorizontal() {
            return false;
        }

        @Override // com.google.common.math.LinearTransformation
        public boolean isVertical() {
            return false;
        }

        @Override // com.google.common.math.LinearTransformation
        public double slope() {
            return Double.NaN;
        }

        public String toString() {
            return "NaN";
        }

        @Override // com.google.common.math.LinearTransformation
        public double transform(double d10) {
            return Double.NaN;
        }
    }

    public static LinearTransformation forNaN() {
        return c.f27868a;
    }

    public static LinearTransformation horizontal(double d10) {
        Preconditions.checkArgument(com.google.common.math.a.d(d10));
        return new d(0.0d, d10);
    }

    public static b mapping(double d10, double d11) {
        Preconditions.checkArgument(com.google.common.math.a.d(d10) && com.google.common.math.a.d(d11));
        return new b(d10, d11);
    }

    public static LinearTransformation vertical(double d10) {
        Preconditions.checkArgument(com.google.common.math.a.d(d10));
        return new e(d10);
    }

    public abstract LinearTransformation inverse();

    public abstract boolean isHorizontal();

    public abstract boolean isVertical();

    public abstract double slope();

    public abstract double transform(double d10);

    private static final class e extends LinearTransformation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f27872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LinearTransformation f27873b;

        e(double d10) {
            this.f27872a = d10;
            this.f27873b = null;
        }

        private LinearTransformation a() {
            return new d(0.0d, this.f27872a, this);
        }

        @Override // com.google.common.math.LinearTransformation
        public LinearTransformation inverse() {
            LinearTransformation linearTransformation = this.f27873b;
            if (linearTransformation != null) {
                return linearTransformation;
            }
            LinearTransformation linearTransformationA = a();
            this.f27873b = linearTransformationA;
            return linearTransformationA;
        }

        @Override // com.google.common.math.LinearTransformation
        public boolean isHorizontal() {
            return false;
        }

        @Override // com.google.common.math.LinearTransformation
        public boolean isVertical() {
            return true;
        }

        @Override // com.google.common.math.LinearTransformation
        public double slope() {
            throw new IllegalStateException();
        }

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f27872a));
        }

        @Override // com.google.common.math.LinearTransformation
        public double transform(double d10) {
            throw new IllegalStateException();
        }

        e(double d10, LinearTransformation linearTransformation) {
            this.f27872a = d10;
            this.f27873b = linearTransformation;
        }
    }

    private static final class d extends LinearTransformation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double f27869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final double f27870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        LinearTransformation f27871c;

        d(double d10, double d11) {
            this.f27869a = d10;
            this.f27870b = d11;
            this.f27871c = null;
        }

        private LinearTransformation a() {
            double d10 = this.f27869a;
            return d10 != 0.0d ? new d(1.0d / d10, (this.f27870b * (-1.0d)) / d10, this) : new e(this.f27870b, this);
        }

        @Override // com.google.common.math.LinearTransformation
        public LinearTransformation inverse() {
            LinearTransformation linearTransformation = this.f27871c;
            if (linearTransformation != null) {
                return linearTransformation;
            }
            LinearTransformation linearTransformationA = a();
            this.f27871c = linearTransformationA;
            return linearTransformationA;
        }

        @Override // com.google.common.math.LinearTransformation
        public boolean isHorizontal() {
            return this.f27869a == 0.0d;
        }

        @Override // com.google.common.math.LinearTransformation
        public boolean isVertical() {
            return false;
        }

        @Override // com.google.common.math.LinearTransformation
        public double slope() {
            return this.f27869a;
        }

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.f27869a), Double.valueOf(this.f27870b));
        }

        @Override // com.google.common.math.LinearTransformation
        public double transform(double d10) {
            return (d10 * this.f27869a) + this.f27870b;
        }

        d(double d10, double d11, LinearTransformation linearTransformation) {
            this.f27869a = d10;
            this.f27870b = d11;
            this.f27871c = linearTransformation;
        }
    }
}
