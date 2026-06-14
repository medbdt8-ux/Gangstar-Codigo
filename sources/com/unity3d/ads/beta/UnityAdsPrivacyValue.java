package com.unity3d.ads.beta;

/* JADX INFO: loaded from: classes8.dex */
public enum UnityAdsPrivacyValue {
    NOT_SET(0),
    TRUE(1),
    FALSE(2);

    private final int value;

    UnityAdsPrivacyValue(int i10) {
        this.value = i10;
    }

    public final int getValue() {
        return this.value;
    }
}
