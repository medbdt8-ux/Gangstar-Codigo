package com.mbridge.msdk.mbnative.listener;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class a implements NativeListener.NativeAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeListener.NativeAdListener f43530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43531b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f43533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f43534e;

    public a() {
    }

    public void a(boolean z10) {
        this.f43534e = z10;
    }

    public void b() {
        this.f43531b = true;
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdClick(Campaign campaign) {
        NativeListener.NativeAdListener nativeAdListener = this.f43530a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick(campaign);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdFramesLoaded(List<Frame> list) {
        NativeListener.NativeAdListener nativeAdListener = this.f43530a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFramesLoaded(list);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoadError(String str) {
        this.f43531b = false;
        NativeListener.NativeAdListener nativeAdListener = this.f43530a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.f43533d == null) {
                this.f43533d = c.n().d();
            }
            if (TextUtils.isEmpty(this.f43532c)) {
                return;
            }
            com.mbridge.msdk.mbnative.report.a.a(this.f43533d, str, this.f43532c, this.f43534e, (CampaignEx) null);
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoaded(List<Campaign> list, int i10) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        try {
            this.f43531b = false;
            synchronized (list) {
                copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            }
            if (this.f43530a != null) {
                if (copyOnWriteArrayList.size() > 0) {
                    this.f43530a.onAdLoaded(copyOnWriteArrayList, i10);
                } else {
                    this.f43530a.onAdLoaded(list, i10);
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onLoggingImpression(int i10) {
        NativeListener.NativeAdListener nativeAdListener = this.f43530a;
        if (nativeAdListener != null) {
            nativeAdListener.onLoggingImpression(i10);
        }
    }

    public void a(String str) {
        this.f43532c = str;
    }

    public a(NativeListener.NativeAdListener nativeAdListener) {
        this.f43530a = nativeAdListener;
    }

    public boolean a() {
        return this.f43531b;
    }

    public void a(CampaignEx campaignEx, String str) {
        this.f43531b = false;
        NativeListener.NativeAdListener nativeAdListener = this.f43530a;
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoadError(str);
            if (this.f43533d == null) {
                this.f43533d = c.n().d();
            }
            if (TextUtils.isEmpty(this.f43532c)) {
                return;
            }
            com.mbridge.msdk.mbnative.report.a.a(this.f43533d, str, this.f43532c, this.f43534e, campaignEx);
        }
    }
}
