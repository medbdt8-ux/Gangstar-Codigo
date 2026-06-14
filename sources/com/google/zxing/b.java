package com.google.zxing;

import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BitMatrix f30465a;

    public b(a aVar) {
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public b crop(int i10, int i11, int i12, int i13) {
        throw null;
    }

    public BitMatrix getBlackMatrix() throws NotFoundException {
        this.f30465a.getClass();
        return this.f30465a;
    }

    public r3.a getBlackRow(int i10, r3.a aVar) throws NotFoundException {
        throw null;
    }

    public int getHeight() {
        throw null;
    }

    public int getWidth() {
        throw null;
    }

    public boolean isCropSupported() {
        throw null;
    }

    public boolean isRotateSupported() {
        throw null;
    }

    public b rotateCounterClockwise() {
        throw null;
    }

    public b rotateCounterClockwise45() {
        throw null;
    }

    public String toString() {
        try {
            return getBlackMatrix().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
