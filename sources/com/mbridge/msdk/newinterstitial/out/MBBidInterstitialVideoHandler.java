package com.mbridge.msdk.newinterstitial.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.reward.controller.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class MBBidInterstitialVideoHandler implements BaseExtraInterfaceForHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f43858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f43859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f43860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NewInterstitialListener f43861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f43862h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f43863i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f43864j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f43865k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f43866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f43867m;
    public String mUnitId;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f43868n;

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
        this.mUnitId = str2;
        this.f43855a = str;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f43860f == null) {
                a aVar = new a();
                this.f43860f = aVar;
                aVar.d(true);
                this.f43860f.e(true);
                this.f43860f.c(str, str2);
            }
        } catch (Throwable th) {
            q0.b("MBBidInterstitialVideoHandler", th.getMessage(), th);
        }
    }

    private void c() {
        a aVar = this.f43860f;
        if (aVar != null) {
            aVar.a(this.f43866l, this.f43868n, this.f43867m);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f43860f;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f43860f;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f43860f;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isBidReady() {
        a();
        a aVar = this.f43860f;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f43860f != null) {
            this.f43860f.a(false, d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.mUnitId, true, 1));
        }
    }

    public void loadFromBid(String str) {
        a();
        if (this.f43860f != null) {
            this.f43860f.a(true, str, d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.mUnitId, true, 2));
        }
    }

    public void playVideoMute(int i10) {
        this.f43862h = i10;
        a aVar = this.f43860f;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f43857c = str;
        this.f43856b = str2;
        this.f43858d = str3;
        this.f43859e = str4;
        this.f43864j = true;
        MBridgeGlobalCommon.setAlertDialogText(this.mUnitId, str, str2, str3, str4);
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        c.n().a(this.mUnitId, jSONObject);
    }

    public void setIVRewardEnable(int i10, int i11) {
        this.f43866l = i10;
        this.f43867m = i11;
        this.f43868n = com.mbridge.msdk.foundation.same.a.K;
        this.f43865k = true;
        c();
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f43861g = newInterstitialListener;
        this.f43863i = true;
        a aVar = this.f43860f;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f43860f.a(new com.mbridge.msdk.newinterstitial.listener.a(newInterstitialListener));
        this.f43863i = false;
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        this.f43861g = newInterstitialListener;
        this.f43863i = true;
        a aVar = this.f43860f;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f43860f.a(new com.mbridge.msdk.newinterstitial.listener.a(newInterstitialListener));
        this.f43863i = false;
    }

    public void showFromBid() {
        a();
        if (this.f43860f != null) {
            this.f43860f.a((String) null, (String) null, (String) null, d.b().a(1, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.mUnitId, false, -1));
        }
    }

    public void setIVRewardEnable(int i10, double d10) {
        this.f43866l = i10;
        this.f43867m = (int) (d10 * 100.0d);
        this.f43868n = com.mbridge.msdk.foundation.same.a.J;
        this.f43865k = true;
        c();
    }

    private void a() {
        if (this.f43860f == null) {
            b(this.f43855a, this.mUnitId);
        }
        b();
    }

    private void b() {
        a aVar;
        if (this.f43863i) {
            a aVar2 = this.f43860f;
            if (aVar2 != null) {
                aVar2.a(new com.mbridge.msdk.newinterstitial.listener.a(this.f43861g));
            }
            this.f43863i = false;
        }
        if (this.f43864j) {
            a aVar3 = this.f43860f;
            if (aVar3 != null) {
                aVar3.a(this.f43857c, this.f43856b, this.f43858d, this.f43859e);
            }
            this.f43864j = false;
        }
        if (!this.f43865k || (aVar = this.f43860f) == null) {
            return;
        }
        aVar.a(this.f43866l, this.f43868n, this.f43867m);
        this.f43865k = false;
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}
