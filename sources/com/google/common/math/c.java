package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Doubles;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f27890a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f27891b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f27892c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f27893d = Double.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f27894e = Double.NaN;

    static double a(double d10, double d11) {
        if (Doubles.isFinite(d10)) {
            return d11;
        }
        if (Doubles.isFinite(d11) || d10 == d11) {
            return d10;
        }
        return Double.NaN;
    }

    private void b(long j10, double d10, double d11, double d12, double d13) {
        long j11 = this.f27890a;
        if (j11 == 0) {
            this.f27890a = j10;
            this.f27891b = d10;
            this.f27892c = d11;
            this.f27893d = d12;
            this.f27894e = d13;
            return;
        }
        this.f27890a = j11 + j10;
        if (Doubles.isFinite(this.f27891b) && Doubles.isFinite(d10)) {
            double d14 = this.f27891b;
            double d15 = d10 - d14;
            double d16 = j10;
            double d17 = d14 + ((d15 * d16) / this.f27890a);
            this.f27891b = d17;
            this.f27892c += d11 + (d15 * (d10 - d17) * d16);
        } else {
            this.f27891b = a(this.f27891b, d10);
            this.f27892c = Double.NaN;
        }
        this.f27893d = Math.min(this.f27893d, d12);
        this.f27894e = Math.max(this.f27894e, d13);
    }

    public void add(double d10) {
        long j10 = this.f27890a;
        if (j10 == 0) {
            this.f27890a = 1L;
            this.f27891b = d10;
            this.f27893d = d10;
            this.f27894e = d10;
            if (Doubles.isFinite(d10)) {
                return;
            }
            this.f27892c = Double.NaN;
            return;
        }
        this.f27890a = j10 + 1;
        if (Doubles.isFinite(d10) && Doubles.isFinite(this.f27891b)) {
            double d11 = this.f27891b;
            double d12 = d10 - d11;
            double d13 = d11 + (d12 / this.f27890a);
            this.f27891b = d13;
            this.f27892c += d12 * (d10 - d13);
        } else {
            this.f27891b = a(this.f27891b, d10);
            this.f27892c = Double.NaN;
        }
        this.f27893d = Math.min(this.f27893d, d10);
        this.f27894e = Math.max(this.f27894e, d10);
    }

    public void addAll(Iterable<? extends Number> iterable) {
        Iterator<? extends Number> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next().doubleValue());
        }
    }

    double c() {
        return this.f27892c;
    }

    public long count() {
        return this.f27890a;
    }

    public double max() {
        Preconditions.checkState(this.f27890a != 0);
        return this.f27894e;
    }

    public double mean() {
        Preconditions.checkState(this.f27890a != 0);
        return this.f27891b;
    }

    public double min() {
        Preconditions.checkState(this.f27890a != 0);
        return this.f27893d;
    }

    public final double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public final double populationVariance() {
        Preconditions.checkState(this.f27890a != 0);
        if (Double.isNaN(this.f27892c)) {
            return Double.NaN;
        }
        if (this.f27890a == 1) {
            return 0.0d;
        }
        return a.b(this.f27892c) / this.f27890a;
    }

    public final double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public final double sampleVariance() {
        Preconditions.checkState(this.f27890a > 1);
        if (Double.isNaN(this.f27892c)) {
            return Double.NaN;
        }
        return a.b(this.f27892c) / (this.f27890a - 1);
    }

    public Stats snapshot() {
        return new Stats(this.f27890a, this.f27891b, this.f27892c, this.f27893d, this.f27894e);
    }

    public final double sum() {
        return this.f27891b * this.f27890a;
    }

    public void addAll(Iterator<? extends Number> it) {
        while (it.hasNext()) {
            add(it.next().doubleValue());
        }
    }

    public void addAll(double... dArr) {
        for (double d10 : dArr) {
            add(d10);
        }
    }

    public void addAll(int... iArr) {
        for (int i10 : iArr) {
            add(i10);
        }
    }

    public void addAll(long... jArr) {
        for (long j10 : jArr) {
            add(j10);
        }
    }

    public void addAll(Stats stats) {
        if (stats.count() == 0) {
            return;
        }
        b(stats.count(), stats.mean(), stats.d(), stats.min(), stats.max());
    }

    public void addAll(c cVar) {
        if (cVar.count() == 0) {
            return;
        }
        b(cVar.count(), cVar.mean(), cVar.c(), cVar.min(), cVar.max());
    }
}
