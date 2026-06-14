package com.mbridge.msdk.interstitialvideo.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.reward.controller.a;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class MBBidInterstitialVideoHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f43116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f43119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f43120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f43121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f43122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterstitialVideoListener f43123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f43124i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f43125j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f43126k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f43127l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f43128m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f43129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f43130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f43131p;

    public MBBidInterstitialVideoHandler(Context context, String str, String str2) {
        if (c.n().d() == null && context != null) {
            c.n().b(context);
        }
        a(str, str2);
    }

    private void a(String str, String str2) {
        String strE = v0.e(str2);
        if (!TextUtils.isEmpty(strE)) {
            v0.c(str2, strE);
        }
        this.f43117b = str2;
        this.f43118c = str;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f43116a == null) {
                a aVar = new a();
                this.f43116a = aVar;
                aVar.d(true);
                this.f43116a.e(true);
                this.f43116a.c(str, str2);
            }
        } catch (Throwable th) {
            q0.b("MBBidRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f43116a;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f43116a;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f43116a;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isBidReady() {
        a();
        a aVar = this.f43116a;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f43116a != null) {
            this.f43116a.a(false, d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f43117b, true, 1));
        }
    }

    public void loadFromBid(String str) {
        a();
        if (this.f43116a != null) {
            this.f43116a.a(true, str, d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f43117b, true, 2));
        }
    }

    public void playVideoMute(int i10) {
        this.f43124i = i10;
        a aVar = this.f43116a;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f43119d = str;
        this.f43120e = str2;
        this.f43121f = str3;
        this.f43122g = str4;
        this.f43126k = true;
        this.f43127l = true;
        MBridgeGlobalCommon.setAlertDialogText(this.f43117b, str, str2, str3, str4);
    }

    public void setIVRewardEnable(int i10, int i11) {
        this.f43129n = i10;
        this.f43130o = i11;
        this.f43131p = com.mbridge.msdk.foundation.same.a.K;
        this.f43128m = true;
        b();
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f43123h = interstitialVideoListener;
        this.f43125j = true;
        a aVar = this.f43116a;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f43116a.a(new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener, this.f43117b, true));
        this.f43125j = false;
    }

    @Deprecated
    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f43123h = interstitialVideoListener;
        this.f43125j = true;
        a aVar = this.f43116a;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f43116a.a(new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener, this.f43117b, true));
        this.f43125j = false;
    }

    public void showFromBid() {
        a();
        if (this.f43116a != null) {
            this.f43116a.a((String) null, (String) null, (String) null, d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f43117b, false, -1));
        }
    }

    public void setIVRewardEnable(int i10, double d10) {
        this.f43129n = i10;
        this.f43130o = (int) (d10 * 100.0d);
        this.f43131p = com.mbridge.msdk.foundation.same.a.J;
        this.f43128m = true;
        b();
    }

    private void a() {
        a aVar;
        if (this.f43116a == null) {
            b(this.f43118c, this.f43117b);
        }
        if (this.f43125j) {
            a aVar2 = this.f43116a;
            if (aVar2 != null) {
                aVar2.a(new com.mbridge.msdk.interstitialvideo.listener.a(this.f43123h, this.f43117b, true));
            }
            this.f43125j = false;
        }
        if (this.f43126k) {
            a aVar3 = this.f43116a;
            if (aVar3 != null) {
                aVar3.a(this.f43119d, this.f43120e, this.f43121f, this.f43122g);
            }
            this.f43126k = false;
        }
        if (!this.f43128m || (aVar = this.f43116a) == null) {
            return;
        }
        aVar.a(this.f43129n, this.f43131p, this.f43130o);
        this.f43128m = false;
    }

    private void b() {
        a aVar = this.f43116a;
        if (aVar != null) {
            aVar.a(this.f43129n, this.f43131p, this.f43130o);
        }
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}
