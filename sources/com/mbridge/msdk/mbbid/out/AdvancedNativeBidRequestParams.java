package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes7.dex */
public class AdvancedNativeBidRequestParams extends CommonBidRequestParams {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f43350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f43351e;

    public AdvancedNativeBidRequestParams(String str, String str2, int i10, int i11) {
        super(str, str2);
        this.f43350d = i11;
        this.f43351e = i10;
    }

    public int getHeight() {
        return this.f43350d;
    }

    public int getWidth() {
        return this.f43351e;
    }

    public void setHeight(int i10) {
        this.f43350d = i10;
    }

    public void setWidth(int i10) {
        this.f43351e = i10;
    }

    public AdvancedNativeBidRequestParams(String str, String str2, String str3, int i10, int i11) {
        super(str, str2, str3);
        this.f43350d = i11;
        this.f43351e = i10;
    }
}
