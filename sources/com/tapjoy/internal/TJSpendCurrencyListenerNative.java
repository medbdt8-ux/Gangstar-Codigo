package com.tapjoy.internal;

import com.tapjoy.TJSpendCurrencyListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJSpendCurrencyListenerNative implements TJSpendCurrencyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53237a;

    public TJSpendCurrencyListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53237a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJSpendCurrencyListenerNative(j10);
    }

    @a0
    private static native void onSpendCurrencyResponseFailureNative(long j10, String str);

    @a0
    private static native void onSpendCurrencyResponseNative(long j10, String str, int i10);

    @Override // com.tapjoy.TJSpendCurrencyListener
    public final void onSpendCurrencyResponse(String str, int i10) {
        onSpendCurrencyResponseNative(this.f53237a, str, i10);
    }

    @Override // com.tapjoy.TJSpendCurrencyListener
    public final void onSpendCurrencyResponseFailure(String str) {
        onSpendCurrencyResponseFailureNative(this.f53237a, str);
    }
}
