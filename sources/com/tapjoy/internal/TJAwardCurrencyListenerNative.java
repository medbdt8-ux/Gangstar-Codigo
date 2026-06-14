package com.tapjoy.internal;

import com.tapjoy.TJAwardCurrencyListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJAwardCurrencyListenerNative implements TJAwardCurrencyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53229a;

    public TJAwardCurrencyListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53229a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJAwardCurrencyListenerNative(j10);
    }

    @a0
    private static native void onAwardCurrencyResponseFailureNative(long j10, String str);

    @a0
    private static native void onAwardCurrencyResponseNative(long j10, String str, int i10);

    @Override // com.tapjoy.TJAwardCurrencyListener
    public final void onAwardCurrencyResponse(String str, int i10) {
        onAwardCurrencyResponseNative(this.f53229a, str, i10);
    }

    @Override // com.tapjoy.TJAwardCurrencyListener
    public final void onAwardCurrencyResponseFailure(String str) {
        onAwardCurrencyResponseFailureNative(this.f53229a, str);
    }
}
