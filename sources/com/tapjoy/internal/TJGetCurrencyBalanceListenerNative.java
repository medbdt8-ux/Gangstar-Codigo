package com.tapjoy.internal;

import com.tapjoy.TJGetCurrencyBalanceListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJGetCurrencyBalanceListenerNative implements TJGetCurrencyBalanceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53232a;

    public TJGetCurrencyBalanceListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53232a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJGetCurrencyBalanceListenerNative(j10);
    }

    @a0
    private static native void onGetCurrencyBalanceResponseFailureNative(long j10, String str);

    @a0
    private static native void onGetCurrencyBalanceResponseNative(long j10, String str, int i10);

    @Override // com.tapjoy.TJGetCurrencyBalanceListener
    public final void onGetCurrencyBalanceResponse(String str, int i10) {
        onGetCurrencyBalanceResponseNative(this.f53232a, str, i10);
    }

    @Override // com.tapjoy.TJGetCurrencyBalanceListener
    public final void onGetCurrencyBalanceResponseFailure(String str) {
        onGetCurrencyBalanceResponseFailureNative(this.f53232a, str);
    }
}
