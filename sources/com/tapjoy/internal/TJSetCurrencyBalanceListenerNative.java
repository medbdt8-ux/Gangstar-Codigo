package com.tapjoy.internal;

import com.tapjoy.TJSetCurrencyBalanceListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJSetCurrencyBalanceListenerNative implements TJSetCurrencyBalanceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53235a;

    public TJSetCurrencyBalanceListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53235a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJSetCurrencyBalanceListenerNative(j10);
    }

    @a0
    private static native void onSetCurrencyBalanceFailureNative(long j10, int i10, String str);

    @a0
    private static native void onSetCurrencyBalanceSuccessNative(long j10);

    @Override // com.tapjoy.TJSetCurrencyBalanceListener
    public final void onSetCurrencyBalanceFailure(int i10, String str) {
        onSetCurrencyBalanceFailureNative(this.f53235a, i10, str);
    }

    @Override // com.tapjoy.TJSetCurrencyBalanceListener
    public final void onSetCurrencyBalanceSuccess() {
        onSetCurrencyBalanceSuccessNative(this.f53235a);
    }
}
