package com.tapjoy.internal;

import com.tapjoy.TJSetCurrencyAmountRequiredListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJSetCurrencyAmountRequiredListenerNative implements TJSetCurrencyAmountRequiredListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53234a;

    public TJSetCurrencyAmountRequiredListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53234a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJSetCurrencyAmountRequiredListenerNative(j10);
    }

    @a0
    private static native void onSetCurrencyAmountRequiredFailureNative(long j10, int i10, String str);

    @a0
    private static native void onSetCurrencyAmountRequiredSuccessNative(long j10);

    @Override // com.tapjoy.TJSetCurrencyAmountRequiredListener
    public final void onSetCurrencyAmountRequiredFailure(int i10, String str) {
        onSetCurrencyAmountRequiredFailureNative(this.f53234a, i10, str);
    }

    @Override // com.tapjoy.TJSetCurrencyAmountRequiredListener
    public final void onSetCurrencyAmountRequiredSuccess() {
        onSetCurrencyAmountRequiredSuccessNative(this.f53234a);
    }
}
