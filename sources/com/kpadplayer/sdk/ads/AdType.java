package com.kpadplayer.sdk.ads;

/* JADX INFO: loaded from: classes7.dex */
public enum AdType {
    Interstitial(0),
    Rewarded(1),
    Banner(2);

    private final int value;

    AdType(int i10) {
        this.value = i10;
    }

    public final int getValue() {
        return this.value;
    }
}
