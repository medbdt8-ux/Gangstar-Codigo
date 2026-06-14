package com.mbridge.msdk.dycreator.bridge;

import com.mbridge.msdk.dycreator.viewdata.base.a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes7.dex */
public class MBSplashData implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DyOption f41889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f41890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f41891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f41892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f41893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CampaignEx f41894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f41895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f41896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f41897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f41898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f41899k = 0;

    public MBSplashData(DyOption dyOption) {
        this.f41889a = dyOption;
        this.f41894f = dyOption.getCampaignEx();
    }

    public String getAdClickText() {
        return this.f41891c;
    }

    public String getAppInfo() {
        return this.f41890b;
    }

    @Override // com.mbridge.msdk.dycreator.viewdata.base.a
    public CampaignEx getBindData() {
        return this.f41894f;
    }

    public int getClickType() {
        return this.f41899k;
    }

    public String getCountDownText() {
        return this.f41892d;
    }

    public DyOption getDyOption() {
        return this.f41889a;
    }

    @Override // com.mbridge.msdk.dycreator.viewdata.base.a
    public DyOption getEffectData() {
        return this.f41889a;
    }

    public int getLogoImage() {
        return this.f41896h;
    }

    public String getLogoText() {
        return this.f41893e;
    }

    public int getNoticeImage() {
        return this.f41895g;
    }

    public float getxInScreen() {
        return this.f41897i;
    }

    public float getyInScreen() {
        return this.f41898j;
    }

    public void setAdClickText(String str) {
        this.f41891c = str;
    }

    public void setAppInfo(String str) {
        this.f41890b = str;
    }

    public void setClickType(int i10) {
        this.f41899k = i10;
    }

    public void setCountDownText(String str) {
        this.f41892d = str;
    }

    public void setLogoImage(int i10) {
        this.f41896h = i10;
    }

    public void setLogoText(String str) {
        this.f41893e = str;
    }

    public void setNoticeImage(int i10) {
        this.f41895g = i10;
    }

    public void setxInScreen(float f10) {
        this.f41897i = f10;
    }

    public void setyInScreen(float f10) {
        this.f41898j = f10;
    }
}
