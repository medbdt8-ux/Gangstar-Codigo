package com.mbridge.msdk.splash.middle;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.out.MBSplashLoadListener;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MBSplashLoadListener f44677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f44678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f44679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f44680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MBridgeIds f44681e;

    public b(c cVar, MBridgeIds mBridgeIds) {
        this.f44678b = cVar;
        this.f44681e = mBridgeIds;
        if (mBridgeIds != null) {
            this.f44679c = mBridgeIds.getUnitId();
        }
    }

    public void a(MBSplashLoadListener mBSplashLoadListener) {
        this.f44677a = mBSplashLoadListener;
    }

    public void a(String str) {
        this.f44680d = str;
    }

    public void a(CampaignEx campaignEx, int i10) {
        c cVar;
        c cVar2 = this.f44678b;
        if (cVar2 == null || !cVar2.g() || campaignEx == null) {
            return;
        }
        MBSplashLoadListener mBSplashLoadListener = this.f44677a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadSuccessed(this.f44681e, i10);
            this.f44677a.isSupportZoomOut(this.f44681e, campaignEx.getFlb() == 1);
        }
        this.f44678b.b(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        j.a(com.mbridge.msdk.foundation.controller.c.n().d(), arrayList, this.f44679c, campaignEx.isBidCampaign());
        if (i10 != 2 || (cVar = this.f44678b) == null) {
            return;
        }
        cVar.b(campaignEx, 0, true);
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar, int i10) {
        c cVar = this.f44678b;
        if (cVar == null || !cVar.g()) {
            return;
        }
        String str = "";
        if (bVar != null) {
            String strL = bVar.l();
            if (!TextUtils.isEmpty(strL)) {
                str = strL;
            }
        }
        MBSplashLoadListener mBSplashLoadListener = this.f44677a;
        if (mBSplashLoadListener != null) {
            mBSplashLoadListener.onLoadFailed(this.f44681e, str, i10);
        }
        this.f44678b.b(false);
        j.a(com.mbridge.msdk.foundation.controller.c.n().d(), str, this.f44679c, !TextUtils.isEmpty(this.f44680d), bVar != null ? bVar.d() : null);
    }
}
