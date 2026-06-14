package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: loaded from: classes4.dex */
public class PAGRewardItem {
    private final int qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final String f12555ud;

    public PAGRewardItem(int i10, String str) {
        this.qdl = i10;
        this.f12555ud = str;
    }

    public int getRewardAmount() {
        return this.qdl;
    }

    public String getRewardName() {
        return this.f12555ud;
    }
}
