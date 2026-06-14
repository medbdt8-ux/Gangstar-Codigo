package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* JADX INFO: loaded from: classes7.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f30775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f30776b;

    f(c cVar) {
        this.f30775a = new c(cVar);
        this.f30776b = new d[(cVar.e() - cVar.g()) + 1];
    }

    final c a() {
        return this.f30775a;
    }

    final d b(int i10) {
        return this.f30776b[e(i10)];
    }

    final d c(int i10) {
        d dVar;
        d dVar2;
        d dVarB = b(i10);
        if (dVarB != null) {
            return dVarB;
        }
        for (int i11 = 1; i11 < 5; i11++) {
            int iE = e(i10) - i11;
            if (iE >= 0 && (dVar2 = this.f30776b[iE]) != null) {
                return dVar2;
            }
            int iE2 = e(i10) + i11;
            d[] dVarArr = this.f30776b;
            if (iE2 < dVarArr.length && (dVar = dVarArr[iE2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    final d[] d() {
        return this.f30776b;
    }

    final int e(int i10) {
        return i10 - this.f30775a.g();
    }

    final void f(int i10, d dVar) {
        this.f30776b[e(i10)] = dVar;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i10 = 0;
            for (d dVar : this.f30776b) {
                if (dVar == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i10));
                    i10++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i10), Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
                    i10++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th) {
            try {
                formatter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
