package com.tapjoy.internal;

import com.tapjoy.TJEarnedCurrencyListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJEarnedCurrencyListenerNative implements TJEarnedCurrencyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53231a;

    public TJEarnedCurrencyListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53231a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJEarnedCurrencyListenerNative(j10);
    }

    @a0
    private static native void onEarnedCurrencyNative(long j10, String str, int i10);

    @Override // com.tapjoy.TJEarnedCurrencyListener
    public final void onEarnedCurrency(String str, int i10) {
        onEarnedCurrencyNative(this.f53231a, str, i10);
    }
}
