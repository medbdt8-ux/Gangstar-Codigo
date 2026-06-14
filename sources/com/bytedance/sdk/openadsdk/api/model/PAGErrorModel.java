package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: classes4.dex */
public class PAGErrorModel {
    private final int qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final String f12551ud;

    public PAGErrorModel(int i10, String str) {
        this.qdl = i10;
        this.f12551ud = str;
    }

    public int getErrorCode() {
        return this.qdl;
    }

    public String getErrorMessage() {
        return this.f12551ud;
    }
}
