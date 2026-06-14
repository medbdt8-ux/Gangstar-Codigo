package io.odeeo.internal.d;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes10.dex */
public interface q0 {
    @SuppressLint({"WrongConstant"})
    static int create(int i10, int i11, int i12) {
        return i10 | i11 | i12;
    }

    @SuppressLint({"WrongConstant"})
    static int getAdaptiveSupport(int i10) {
        return i10 & 24;
    }

    @SuppressLint({"WrongConstant"})
    static int getFormatSupport(int i10) {
        return i10 & 7;
    }

    @SuppressLint({"WrongConstant"})
    static int getTunnelingSupport(int i10) {
        return i10 & 32;
    }

    String getName();

    int getTrackType();

    int supportsFormat(t tVar) throws n;

    int supportsMixedMimeTypeAdaptation() throws n;

    static int create(int i10) {
        return create(i10, 0, 0);
    }
}
