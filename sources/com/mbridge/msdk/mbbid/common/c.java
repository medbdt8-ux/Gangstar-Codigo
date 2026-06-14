package com.mbridge.msdk.mbbid.common;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43334c;

    public c(String str, String str2) {
        this.f43332a = str;
        this.f43333b = str2;
    }

    public String getmFloorPrice() {
        return this.f43334c;
    }

    public String getmPlacementId() {
        return this.f43332a;
    }

    public String getmUnitId() {
        return this.f43333b;
    }

    public void setmFloorPrice(String str) {
        this.f43334c = str;
    }

    public void setmPlacementId(String str) {
        this.f43332a = str;
    }

    public void setmUnitId(String str) {
        this.f43333b = str;
    }

    public c(String str, String str2, String str3) {
        this.f43332a = str;
        this.f43333b = str2;
        this.f43334c = str3;
    }
}
