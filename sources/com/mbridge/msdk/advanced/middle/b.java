package com.mbridge.msdk.advanced.middle;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeAdvancedAdListener f40218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f40219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MBridgeIds f40220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f40221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f40222e;

    public b(c cVar, MBridgeIds mBridgeIds) {
        this.f40219b = cVar;
        this.f40220c = mBridgeIds;
        this.f40221d = mBridgeIds.getUnitId();
    }

    public void a(NativeAdvancedAdListener nativeAdvancedAdListener) {
        this.f40218a = nativeAdvancedAdListener;
    }

    public void a(String str) {
        this.f40222e = str;
    }

    public void a(CampaignEx campaignEx, int i10) {
        c cVar;
        q0.b("NativeAdvancedLoadManager", "onLoadSuccessed: " + i10);
        c cVar2 = this.f40219b;
        if (cVar2 == null || !cVar2.g() || campaignEx == null) {
            return;
        }
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f40218a;
        if (nativeAdvancedAdListener != null && this.f40219b != null) {
            nativeAdvancedAdListener.onLoadSuccessed(this.f40220c);
        }
        this.f40219b.a(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        j.a(com.mbridge.msdk.foundation.controller.c.n().d(), arrayList, this.f40221d, campaignEx.isBidCampaign());
        if (i10 != 2 || (cVar = this.f40219b) == null) {
            return;
        }
        cVar.a(campaignEx, true);
    }

    public void a(com.mbridge.msdk.foundation.error.b bVar, int i10) {
        c cVar = this.f40219b;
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
        NativeAdvancedAdListener nativeAdvancedAdListener = this.f40218a;
        if (nativeAdvancedAdListener != null) {
            nativeAdvancedAdListener.onLoadFailed(this.f40220c, str);
        }
        this.f40219b.a(false);
        j.a(com.mbridge.msdk.foundation.controller.c.n().d(), str, this.f40221d, !TextUtils.isEmpty(this.f40222e), bVar != null ? bVar.d() : null);
    }
}
