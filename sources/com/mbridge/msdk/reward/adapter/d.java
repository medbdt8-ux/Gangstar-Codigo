package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f44191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f44192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f44193c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44194d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44195e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f44196f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f44197g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f44198h = 0;

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f44191a = copyOnWriteArrayList;
    }

    public CopyOnWriteArrayList<CampaignEx> b() {
        return this.f44191a;
    }

    public int c() {
        return this.f44197g;
    }

    public int d() {
        return this.f44196f;
    }

    public boolean e() {
        return this.f44193c;
    }

    public void a(boolean z10) {
        this.f44193c = z10;
    }

    public void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            this.f44192b = campaignEx;
            this.f44194d = campaignEx.getSecondRequestIndex();
            this.f44195e = campaignEx.getSecondShowIndex();
            this.f44196f = campaignEx.getFilterCallBackState();
            this.f44198h = campaignEx.getFilterAdsShowCallState();
            this.f44197g = campaignEx.getFilterAdsVideoCallState();
        }
    }

    public boolean a() {
        return this.f44194d == 1 && this.f44193c;
    }
}
