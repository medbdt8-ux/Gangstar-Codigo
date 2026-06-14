package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes7.dex */
public class BannerBidRequestParams extends CommonBidRequestParams {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f43352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f43353e;

    public BannerBidRequestParams(String str, String str2, int i10, int i11) {
        super(str, str2);
        this.f43352d = i11;
        this.f43353e = i10;
    }

    public int getHeight() {
        return this.f43352d;
    }

    public int getWidth() {
        return this.f43353e;
    }

    public void setHeight(int i10) {
        this.f43352d = i10;
    }

    public void setWidth(int i10) {
        this.f43353e = i10;
    }

    public BannerBidRequestParams(String str, String str2, String str3, int i10, int i11) {
        super(str, str2, str3);
        this.f43352d = i11;
        this.f43353e = i10;
    }
}
