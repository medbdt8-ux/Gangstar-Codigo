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
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class MBInterstitialVideoHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f43133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f43135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f43136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f43137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f43138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterstitialVideoListener f43139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f43140i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f43141j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f43142k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f43143l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f43144m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f43145n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f43146o;

    public MBInterstitialVideoHandler(Context context, String str, String str2) {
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
        this.f43134c = str2;
        this.f43132a = str;
        a();
    }

    private void b(String str, String str2) {
        try {
            if (this.f43133b == null) {
                a aVar = new a();
                this.f43133b = aVar;
                aVar.d(true);
                this.f43133b.c(str, str2);
                h.b().g(str2);
            }
        } catch (Throwable th) {
            q0.b("MBRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.f43133b;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.f43133b;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.f43133b;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isReady() {
        a();
        a aVar = this.f43133b;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void load() {
        a();
        if (this.f43133b != null) {
            this.f43133b.a(true, d.b().a(0, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f43134c, true, 2));
        }
    }

    public void loadFormSelfFilling() {
        a();
        if (this.f43133b != null) {
            this.f43133b.a(false, d.b().a(0, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f43134c, true, 1));
        }
    }

    public void playVideoMute(int i10) {
        this.f43140i = i10;
        a aVar = this.f43133b;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.f43135d = str;
        this.f43136e = str2;
        this.f43137f = str3;
        this.f43138g = str4;
        this.f43142k = true;
        MBridgeGlobalCommon.setAlertDialogText(this.f43134c, str, str2, str3, str4);
    }

    public void setIVRewardEnable(int i10, int i11) {
        this.f43144m = i10;
        this.f43145n = i11;
        this.f43146o = com.mbridge.msdk.foundation.same.a.K;
        this.f43143l = true;
        b();
    }

    public void setInterstitialVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f43139h = interstitialVideoListener;
        this.f43141j = true;
        a aVar = this.f43133b;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f43133b.a(new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener));
        this.f43141j = false;
    }

    @Deprecated
    public void setRewardVideoListener(InterstitialVideoListener interstitialVideoListener) {
        this.f43139h = interstitialVideoListener;
        this.f43141j = true;
        a aVar = this.f43133b;
        if (aVar == null || aVar.u()) {
            return;
        }
        this.f43133b.a(new com.mbridge.msdk.interstitialvideo.listener.a(interstitialVideoListener));
        this.f43141j = false;
    }

    public void show() {
        a();
        if (this.f43133b != null) {
            this.f43133b.a((String) null, (String) null, (String) null, d.b().a(0, MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f43134c, false, -1));
        }
    }

    public void setIVRewardEnable(int i10, double d10) {
        this.f43144m = i10;
        this.f43145n = (int) (d10 * 100.0d);
        this.f43146o = com.mbridge.msdk.foundation.same.a.J;
        this.f43143l = true;
        b();
    }

    private void a() {
        a aVar;
        if (this.f43133b == null) {
            b(this.f43132a, this.f43134c);
        }
        if (this.f43141j) {
            this.f43133b.a(new com.mbridge.msdk.interstitialvideo.listener.a(this.f43139h, this.f43134c, false));
            this.f43141j = false;
        }
        if (this.f43142k) {
            this.f43133b.a(this.f43135d, this.f43136e, this.f43137f, this.f43138g);
            this.f43142k = false;
        }
        if (!this.f43143l || (aVar = this.f43133b) == null) {
            return;
        }
        aVar.a(this.f43144m, this.f43146o, this.f43145n);
        this.f43143l = false;
    }

    private void b() {
        a aVar = this.f43133b;
        if (aVar != null) {
            aVar.a(this.f43144m, this.f43146o, this.f43145n);
        }
    }

    public MBInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}
